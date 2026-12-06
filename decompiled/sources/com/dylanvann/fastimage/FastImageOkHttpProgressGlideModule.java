package com.dylanvann.fastimage;

import Cc.AbstractC0723n;
import Cc.C0714e;
import Cc.H;
import Cc.InterfaceC0716g;
import Cc.X;
import E2.h;
import N2.c;
import android.content.Context;
import com.bumptech.glide.j;
import com.facebook.react.modules.network.OkHttpClientProvider;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import nc.B;
import nc.D;
import nc.E;
import nc.v;
import nc.x;

/* JADX INFO: loaded from: classes.dex */
public class FastImageOkHttpProgressGlideModule extends c {
    private static final DispatchingProgressListener progressListener = new DispatchingProgressListener();

    private static class DispatchingProgressListener implements ResponseProgressListener {
        private final Map<String, FastImageProgressListener> LISTENERS;
        private final Map<String, Long> PROGRESSES;

        private boolean needsDispatch(String str, long j10, long j11, float f10) {
            if (f10 != 0.0f && j10 != 0 && j11 != j10) {
                long j12 = (long) (((j10 * 100.0f) / j11) / f10);
                Long l10 = this.PROGRESSES.get(str);
                if (l10 != null && j12 == l10.longValue()) {
                    return false;
                }
                this.PROGRESSES.put(str, Long.valueOf(j12));
            }
            return true;
        }

        void expect(String str, FastImageProgressListener fastImageProgressListener) {
            this.LISTENERS.put(str, fastImageProgressListener);
        }

        void forget(String str) {
            this.LISTENERS.remove(str);
            this.PROGRESSES.remove(str);
        }

        @Override // com.dylanvann.fastimage.FastImageOkHttpProgressGlideModule.ResponseProgressListener
        public void update(String str, long j10, long j11) {
            FastImageProgressListener fastImageProgressListener = this.LISTENERS.get(str);
            if (fastImageProgressListener == null) {
                return;
            }
            if (j11 <= j10) {
                forget(str);
            }
            if (needsDispatch(str, j10, j11, fastImageProgressListener.getGranularityPercentage())) {
                fastImageProgressListener.onProgress(str, j10, j11);
            }
        }

        private DispatchingProgressListener() {
            this.LISTENERS = new WeakHashMap();
            this.PROGRESSES = new HashMap();
        }
    }

    private interface ResponseProgressListener {
        void update(String str, long j10, long j11);
    }

    private static v createInterceptor(final ResponseProgressListener responseProgressListener) {
        return new v() { // from class: com.dylanvann.fastimage.FastImageOkHttpProgressGlideModule.1
            @Override // nc.v
            public D intercept(v.a aVar) {
                B bI = aVar.i();
                D dA = aVar.a(bI);
                return dA.b0().b(new OkHttpProgressResponseBody(bI.l().toString(), dA.a(), responseProgressListener)).c();
            }
        };
    }

    static void expect(String str, FastImageProgressListener fastImageProgressListener) {
        progressListener.expect(str, fastImageProgressListener);
    }

    static void forget(String str) {
        progressListener.forget(str);
    }

    @Override // N2.c
    public void registerComponents(Context context, com.bumptech.glide.c cVar, j jVar) {
        jVar.u(h.class, InputStream.class, new com.bumptech.glide.integration.okhttp3.b.a(OkHttpClientProvider.getOkHttpClient().z().a(createInterceptor(progressListener)).c()));
    }

    private static class OkHttpProgressResponseBody extends E {
        private InterfaceC0716g bufferedSource;
        private final String key;
        private final ResponseProgressListener progressListener;
        private final E responseBody;

        OkHttpProgressResponseBody(String str, E e10, ResponseProgressListener responseProgressListener) {
            this.key = str;
            this.responseBody = e10;
            this.progressListener = responseProgressListener;
        }

        @Override // nc.E
        public long contentLength() {
            return this.responseBody.contentLength();
        }

        @Override // nc.E
        public x contentType() {
            return this.responseBody.contentType();
        }

        @Override // nc.E
        public InterfaceC0716g source() {
            if (this.bufferedSource == null) {
                this.bufferedSource = H.d(source(this.responseBody.source()));
            }
            return this.bufferedSource;
        }

        private X source(X x10) {
            return new AbstractC0723n(x10) { // from class: com.dylanvann.fastimage.FastImageOkHttpProgressGlideModule.OkHttpProgressResponseBody.1
                long totalBytesRead = 0;

                @Override // Cc.AbstractC0723n, Cc.X
                public long read(C0714e c0714e, long j10) {
                    long j11 = super.read(c0714e, j10);
                    long jContentLength = OkHttpProgressResponseBody.this.responseBody.contentLength();
                    if (j11 == -1) {
                        this.totalBytesRead = jContentLength;
                    } else {
                        this.totalBytesRead += j11;
                    }
                    OkHttpProgressResponseBody.this.progressListener.update(OkHttpProgressResponseBody.this.key, this.totalBytesRead, jContentLength);
                    return j11;
                }
            };
        }
    }
}
