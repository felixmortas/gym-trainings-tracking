package com.facebook.imagepipeline.backends.okhttp3;

import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import com.facebook.imagepipeline.producers.AbstractC1396d;
import com.facebook.imagepipeline.producers.AbstractC1398f;
import com.facebook.imagepipeline.producers.C;
import com.facebook.imagepipeline.producers.InterfaceC1406n;
import com.facebook.imagepipeline.producers.X;
import com.facebook.imagepipeline.producers.e0;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.B;
import nc.C2234d;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import nc.z;
import p293vb.H;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public class b extends AbstractC1396d {
    private static final a Companion = new a(null);
    private static final String FETCH_TIME = "fetch_time";
    private static final String IMAGE_SIZE = "image_size";
    private static final String QUEUE_TIME = "queue_time";
    private static final String TOTAL_TIME = "total_time";
    private final C2234d cacheControl;
    private final InterfaceC2235e.a callFactory;
    private final Executor cancellationExecutor;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.backends.okhttp3.b$b, reason: collision with other inner class name */
    public static final class C0351b extends C {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f19585f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f19586g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public long f19587h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0351b(InterfaceC1406n consumer, e0 producerContext) {
            super(consumer, producerContext);
            q.g(consumer, "consumer");
            q.g(producerContext, "producerContext");
        }
    }

    public static final class c extends AbstractC1398f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC2235e f19588a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f19589b;

        c(InterfaceC2235e interfaceC2235e, b bVar) {
            this.f19588a = interfaceC2235e;
            this.f19589b = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void f(InterfaceC2235e interfaceC2235e) {
            interfaceC2235e.cancel();
        }

        @Override // com.facebook.imagepipeline.producers.f0
        public void b() {
            if (!q.b(Looper.myLooper(), Looper.getMainLooper())) {
                this.f19588a.cancel();
                return;
            }
            Executor executor = this.f19589b.cancellationExecutor;
            final InterfaceC2235e interfaceC2235e = this.f19588a;
            executor.execute(new Runnable() { // from class: com.facebook.imagepipeline.backends.okhttp3.c
                @Override // java.lang.Runnable
                public final void run() {
                    b.c.f(interfaceC2235e);
                }
            });
        }
    }

    public static final class d implements InterfaceC2236f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0351b f19590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f19591b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ X.a f19592c;

        d(C0351b c0351b, b bVar, X.a aVar) {
            this.f19590a = c0351b;
            this.f19591b = bVar;
            this.f19592c = aVar;
        }

        @Override // nc.InterfaceC2236f
        public void onFailure(InterfaceC2235e call, IOException e10) {
            q.g(call, "call");
            q.g(e10, "e");
            this.f19591b.a(call, e10, this.f19592c);
        }

        @Override // nc.InterfaceC2236f
        public void onResponse(InterfaceC2235e call, D response) throws IOException {
            q.g(call, "call");
            q.g(response, "response");
            this.f19590a.f19586g = SystemClock.elapsedRealtime();
            E eA = response.a();
            if (eA == null) {
                b bVar = this.f19591b;
                bVar.a(call, bVar.b("Response body null: " + response, response), this.f19592c);
                return;
            }
            b bVar2 = this.f19591b;
            X.a aVar = this.f19592c;
            C0351b c0351b = this.f19590a;
            try {
                try {
                    if (response.isSuccessful()) {
                        p075f4.b bVarC = p075f4.b.f28024c.c(response.v("Content-Range"));
                        if (bVarC != null && (bVarC.f28026a != 0 || bVarC.f28027b != Integer.MAX_VALUE)) {
                            c0351b.j(bVarC);
                            c0351b.i(8);
                        }
                        aVar.b(eA.byteStream(), eA.contentLength() < 0 ? 0 : (int) eA.contentLength());
                    } else {
                        bVar2.a(call, bVar2.b("Unexpected HTTP code " + response, response), aVar);
                    }
                } catch (Exception e10) {
                    bVar2.a(call, e10, aVar);
                }
                H h10 = H.f36859a;
                Gb.c.a(eA, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    Gb.c.a(eA, th);
                    throw th2;
                }
            }
        }
    }

    public /* synthetic */ b(InterfaceC2235e.a aVar, Executor executor, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, executor, (i10 & 4) != 0 ? true : z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(InterfaceC2235e interfaceC2235e, Exception exc, X.a aVar) {
        if (interfaceC2235e.f0()) {
            aVar.a();
        } else {
            aVar.onFailure(exc);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IOException b(String str, D d10) {
        return new IOException(str, com.facebook.imagepipeline.backends.okhttp3.d.f19594c.a(d10));
    }

    protected void fetchWithRequest(C0351b fetchState, X.a callback, B request) {
        q.g(fetchState, "fetchState");
        q.g(callback, "callback");
        q.g(request, "request");
        InterfaceC2235e interfaceC2235eA = this.callFactory.a(request);
        fetchState.b().d(new c(interfaceC2235eA, this));
        interfaceC2235eA.Y(new d(fetchState, this, callback));
    }

    public b(InterfaceC2235e.a callFactory, Executor cancellationExecutor, boolean z10) {
        q.g(callFactory, "callFactory");
        q.g(cancellationExecutor, "cancellationExecutor");
        this.callFactory = callFactory;
        this.cancellationExecutor = cancellationExecutor;
        this.cacheControl = z10 ? new C2234d.a().e().a() : null;
    }

    @Override // com.facebook.imagepipeline.producers.X
    public C0351b createFetchState(InterfaceC1406n consumer, e0 context) {
        q.g(consumer, "consumer");
        q.g(context, "context");
        return new C0351b(consumer, context);
    }

    @Override // com.facebook.imagepipeline.producers.X
    public void fetch(C0351b fetchState, X.a callback) {
        q.g(fetchState, "fetchState");
        q.g(callback, "callback");
        fetchState.f19585f = SystemClock.elapsedRealtime();
        Uri uriG = fetchState.g();
        q.f(uriG, "getUri(...)");
        try {
            B.a aVarD = new B.a().m(uriG.toString()).d();
            C2234d c2234d = this.cacheControl;
            if (c2234d != null) {
                aVarD.c(c2234d);
            }
            p075f4.b bytesRange = fetchState.b().V().getBytesRange();
            if (bytesRange != null) {
                aVarD.a("Range", bytesRange.f());
            }
            B b10 = aVarD.b();
            q.f(b10, "build(...)");
            fetchWithRequest(fetchState, callback, b10);
        } catch (Exception e10) {
            callback.onFailure(e10);
        }
    }

    @Override // com.facebook.imagepipeline.producers.X
    public Map<String, String> getExtraMap(C0351b fetchState, int i10) {
        q.g(fetchState, "fetchState");
        return L.k(w.a(QUEUE_TIME, String.valueOf(fetchState.f19586g - fetchState.f19585f)), w.a(FETCH_TIME, String.valueOf(fetchState.f19587h - fetchState.f19586g)), w.a(TOTAL_TIME, String.valueOf(fetchState.f19587h - fetchState.f19585f)), w.a("image_size", String.valueOf(i10)));
    }

    @Override // com.facebook.imagepipeline.producers.X
    public void onFetchCompletion(C0351b fetchState, int i10) {
        q.g(fetchState, "fetchState");
        fetchState.f19587h = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b(z okHttpClient) {
        q.g(okHttpClient, "okHttpClient");
        ExecutorService executorServiceD = okHttpClient.p().d();
        q.f(executorServiceD, "executorService(...)");
        this(okHttpClient, executorServiceD, false, 4, null);
    }
}
