package com.facebook.imagepipeline.producers;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import io.sentry.protocol.DebugImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class D extends AbstractC1396d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f19682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f19683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f19684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C3.b f19685e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f19686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ X.a f19687b;

        a(c cVar, X.a aVar) {
            this.f19686a = cVar;
            this.f19687b = aVar;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            D.this.e(this.f19686a, this.f19687b);
        }
    }

    class b extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Future f19689a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ X.a f19690b;

        b(Future future, X.a aVar) {
            this.f19689a = future;
            this.f19690b = aVar;
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            if (this.f19689a.cancel(false)) {
                this.f19690b.a();
            }
        }
    }

    public static class c extends C {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f19692f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private long f19693g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f19694h;

        public c(InterfaceC1406n interfaceC1406n, e0 e0Var) {
            super(interfaceC1406n, e0Var);
        }
    }

    public D(int i10) {
        this(null, null, RealtimeSinceBootClock.get());
        this.f19681a = i10;
    }

    private HttpURLConnection b(Uri uri, int i10) throws IOException {
        HttpURLConnection httpURLConnectionJ = j(uri);
        String str = this.f19682b;
        if (str != null) {
            httpURLConnectionJ.setRequestProperty("User-Agent", str);
        }
        Map map = this.f19683c;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnectionJ.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnectionJ.setConnectTimeout(this.f19681a);
        int responseCode = httpURLConnectionJ.getResponseCode();
        if (h(responseCode)) {
            return httpURLConnectionJ;
        }
        if (!g(responseCode)) {
            httpURLConnectionJ.disconnect();
            throw new IOException(String.format("Image URL %s returned HTTP code %d", uri.toString(), Integer.valueOf(responseCode)));
        }
        String headerField = httpURLConnectionJ.getHeaderField("Location");
        httpURLConnectionJ.disconnect();
        Uri uri2 = headerField == null ? null : Uri.parse(headerField);
        String scheme = uri.getScheme();
        if (i10 <= 0 || uri2 == null || p285v3.i.a(uri2.getScheme(), scheme)) {
            throw new IOException(i10 == 0 ? c("URL %s follows too many redirects", uri.toString()) : c("URL %s returned %d without a valid redirect", uri.toString(), Integer.valueOf(responseCode)));
        }
        return b(uri2, i10 - 1);
    }

    private static String c(String str, Object... objArr) {
        return String.format(Locale.getDefault(), str, objArr);
    }

    private static boolean g(int i10) {
        if (i10 == 307 || i10 == 308) {
            return true;
        }
        switch (i10) {
            case 300:
            case 301:
            case 302:
            case 303:
                return true;
            default:
                return false;
        }
    }

    private static boolean h(int i10) {
        return i10 >= 200 && i10 < 300;
    }

    static HttpURLConnection j(Uri uri) {
        return (HttpURLConnection) D3.f.q(uri).openConnection();
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public c createFetchState(InterfaceC1406n interfaceC1406n, e0 e0Var) {
        return new c(interfaceC1406n, e0Var);
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void fetch(c cVar, X.a aVar) {
        cVar.f19692f = this.f19685e.now();
        cVar.b().d(new b(this.f19684d.submit(new a(cVar, aVar)), aVar));
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0045  */
    /* JADX WARN: Code duplicated, block: B:38:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[SYNTHETIC] */
    void e(c cVar, X.a aVar) throws Throwable {
        HttpURLConnection httpURLConnectionB;
        InputStream inputStream = null;
        try {
            httpURLConnectionB = b(cVar.g(), 5);
            try {
                try {
                    cVar.f19693g = this.f19685e.now();
                    if (httpURLConnectionB != null) {
                        inputStream = httpURLConnectionB.getInputStream();
                        aVar.b(inputStream, -1);
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                    if (httpURLConnectionB == null) {
                        return;
                    }
                } catch (IOException e10) {
                    e = e10;
                    aVar.onFailure(e);
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (httpURLConnectionB == null) {
                        return;
                    }
                }
            } catch (Throwable th) {
                th = th;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused3) {
                    }
                }
                if (httpURLConnectionB != null) {
                    throw th;
                }
                httpURLConnectionB.disconnect();
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            httpURLConnectionB = null;
        } catch (Throwable th2) {
            th = th2;
            httpURLConnectionB = null;
            if (inputStream != null) {
                inputStream.close();
            }
            if (httpURLConnectionB != null) {
                throw th;
            }
            httpURLConnectionB.disconnect();
            throw th;
        }
        httpURLConnectionB.disconnect();
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map getExtraMap(c cVar, int i10) {
        HashMap map = new HashMap(4);
        map.put("queue_time", Long.toString(cVar.f19693g - cVar.f19692f));
        map.put("fetch_time", Long.toString(cVar.f19694h - cVar.f19693g));
        map.put("total_time", Long.toString(cVar.f19694h - cVar.f19692f));
        map.put(DebugImage.JsonKeys.IMAGE_SIZE, Integer.toString(i10));
        return map;
    }

    @Override // com.facebook.imagepipeline.producers.X
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public void onFetchCompletion(c cVar, int i10) {
        cVar.f19694h = this.f19685e.now();
    }

    D(String str, Map map, C3.b bVar) {
        this.f19684d = Executors.newFixedThreadPool(3);
        this.f19685e = bVar;
        this.f19683c = map;
        this.f19682b = str;
    }
}
