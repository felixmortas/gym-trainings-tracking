package com.facebook.react.modules.fresco;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.imagepipeline.backends.okhttp3.b;
import com.facebook.imagepipeline.producers.X;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.modules.network.OkHttpCompat;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C2234d;
import nc.t;
import nc.z;
import p293vb.o;

/* JADX INFO: loaded from: classes.dex */
public final class ReactOkHttpNetworkFetcher extends b {
    private final z okHttpClient;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageCacheControl.values().length];
            try {
                iArr[ImageCacheControl.RELOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageCacheControl.FORCE_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageCacheControl.ONLY_IF_CACHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageCacheControl.DEFAULT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactOkHttpNetworkFetcher(z okHttpClient) {
        super(okHttpClient);
        q.g(okHttpClient, "okHttpClient");
        this.okHttpClient = okHttpClient;
    }

    private final Map<String, String> getHeaders(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        HashMap map = new HashMap();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            String string = readableMap.getString(strNextKey);
            if (string != null) {
                map.put(strNextKey, string);
            }
        }
        return map;
    }

    @Override // com.facebook.imagepipeline.backends.okhttp3.b, com.facebook.imagepipeline.producers.X
    public void fetch(b.C0351b fetchState, X.a callback) {
        Map<String, String> headers;
        q.g(fetchState, "fetchState");
        q.g(callback, "callback");
        fetchState.f19585f = SystemClock.elapsedRealtime();
        Uri uriG = fetchState.g();
        q.f(uriG, "getUri(...)");
        C2234d.a aVar = new C2234d.a();
        if (fetchState.b().V() instanceof ReactNetworkImageRequest) {
            com.facebook.imagepipeline.request.b bVarV = fetchState.b().V();
            q.e(bVarV, "null cannot be cast to non-null type com.facebook.react.modules.fresco.ReactNetworkImageRequest");
            ReactNetworkImageRequest reactNetworkImageRequest = (ReactNetworkImageRequest) bVarV;
            headers = getHeaders(reactNetworkImageRequest.getHeaders$ReactAndroid_release());
            int i10 = WhenMappings.$EnumSwitchMapping$0[reactNetworkImageRequest.getCacheControl$ReactAndroid_release().ordinal()];
            if (i10 == 1) {
                aVar.e().d();
            } else if (i10 == 2) {
                aVar.c(ViewDefaults.NUMBER_OF_LINES, TimeUnit.SECONDS);
            } else if (i10 == 3) {
                aVar.f().c(ViewDefaults.NUMBER_OF_LINES, TimeUnit.SECONDS);
            } else {
                if (i10 != 4) {
                    throw new o();
                }
                aVar.e();
            }
        } else {
            aVar.e();
            headers = null;
        }
        t headersFromMap = OkHttpCompat.getHeadersFromMap(headers);
        B.a aVarC = new B.a().c(aVar.a());
        String string = uriG.toString();
        q.f(string, "toString(...)");
        B.a aVarM = aVarC.m(string);
        q.d(headersFromMap);
        fetchWithRequest(fetchState, callback, aVarM.f(headersFromMap).d().b());
    }
}
