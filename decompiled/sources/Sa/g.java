package Sa;

import Cc.InterfaceC0715f;
import Ma.AbstractC0818f;
import Sa.g.a;
import java.io.IOException;
import java.time.Duration;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.X509TrustManager;
import nc.B;
import nc.C;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import nc.p;
import nc.u;
import nc.x;
import nc.z;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements La.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z f7271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u f7272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Supplier f7274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x f7275f;

    class a implements InterfaceC2236f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Consumer f7276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Consumer f7277b;

        /* JADX INFO: renamed from: Sa.g$a$a, reason: collision with other inner class name */
        class C0151a implements La.o.a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private byte[] f7279a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ D f7280b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ E f7281c;

            C0151a(D d10, E e10) {
                this.f7280b = d10;
                this.f7281c = e10;
            }

            @Override // La.o.a
            public byte[] a() {
                if (this.f7279a == null) {
                    this.f7279a = this.f7281c.bytes();
                }
                return this.f7279a;
            }

            @Override // La.o.a
            public int b() {
                return this.f7280b.j();
            }

            @Override // La.o.a
            public String c() {
                return this.f7280b.Y();
            }
        }

        a(Consumer consumer, Consumer consumer2) {
            this.f7276a = consumer;
            this.f7277b = consumer2;
        }

        @Override // nc.InterfaceC2236f
        public void onFailure(InterfaceC2235e interfaceC2235e, IOException iOException) {
            this.f7276a.accept(iOException);
        }

        @Override // nc.InterfaceC2236f
        public void onResponse(InterfaceC2235e interfaceC2235e, D d10) {
            E eA = d10.a();
            try {
                this.f7277b.accept(new C0151a(d10, eA));
                if (eA != null) {
                    eA.close();
                }
            } catch (Throwable th) {
                if (eA != null) {
                    try {
                        eA.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    private static class b extends C {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AbstractC0818f f7283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f7284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7285c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final x f7286d;

        /* synthetic */ b(AbstractC0818f abstractC0818f, boolean z10, int i10, x xVar, a aVar) {
            this(abstractC0818f, z10, i10, xVar);
        }

        @Override // nc.C
        public long contentLength() {
            return this.f7285c;
        }

        @Override // nc.C
        public x contentType() {
            return this.f7286d;
        }

        @Override // nc.C
        public void writeTo(InterfaceC0715f interfaceC0715f) {
            if (this.f7284b) {
                this.f7283a.c(interfaceC0715f.k1());
            } else {
                this.f7283a.b(interfaceC0715f.k1());
            }
        }

        private b(AbstractC0818f abstractC0818f, boolean z10, int i10, x xVar) {
            this.f7283a = abstractC0818f;
            this.f7284b = z10;
            this.f7285c = i10;
            this.f7286d = xVar;
        }
    }

    public g(String str, Ja.a aVar, boolean z10, String str2, long j10, long j11, Supplier supplier, Za.e eVar, Za.f fVar, SSLContext sSLContext, X509TrustManager x509TrustManager, ExecutorService executorService) {
        p pVarC;
        int iMin = (int) Math.min(Duration.ofNanos(j10).toMillis(), 2147483647L);
        int iMin2 = (int) Math.min(Duration.ofNanos(j11).toMillis(), 2147483647L);
        if (executorService == null) {
            pVarC = j.c();
            this.f7270a = true;
        } else {
            p pVar = new p(executorService);
            this.f7270a = false;
            pVarC = pVar;
        }
        z.a aVarF = new z.a().k(pVarC).h(Duration.ofMillis(iMin2)).f(Duration.ofMillis(iMin));
        if (fVar != null) {
            aVarF.a(new o(fVar, new Function() { // from class: Sa.c
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return Boolean.valueOf(g.e((D) obj));
                }
            }));
        }
        if (str.startsWith("http://")) {
            aVarF.i(Collections.singletonList(nc.l.f32911k));
        } else if (sSLContext != null && x509TrustManager != null) {
            aVarF.V(sSLContext.getSocketFactory(), x509TrustManager);
        }
        this.f7271b = aVarF.c();
        this.f7272c = u.h(str);
        this.f7273d = z10;
        this.f7275f = x.f(str2);
        this.f7274e = supplier;
    }

    static boolean e(D d10) {
        return Ia.d.a().contains(Integer.valueOf(d10.j()));
    }

    @Override // La.o
    public void a(AbstractC0818f abstractC0818f, int i10, final Consumer consumer, final Consumer consumer2) {
        final B.a aVarN = new B.a().n(this.f7272c);
        Map map = (Map) this.f7274e.get();
        if (map != null) {
            map.forEach(new BiConsumer() { // from class: Sa.d
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    ((List) obj2).forEach(new Consumer() { // from class: Sa.f
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj3) {
                            aVar.a(str, (String) obj3);
                        }
                    });
                }
            });
        }
        aVarN.h(new b(abstractC0818f, this.f7273d, i10, this.f7275f, null));
        p053da.k.a(new Runnable() { // from class: Sa.e
            @Override // java.lang.Runnable
            public final void run() {
                g gVar = this.f7264a;
                gVar.f7271b.a(aVarN.b()).Y(gVar.new a(consumer2, consumer));
            }
        });
    }

    @Override // La.o
    public Ya.e shutdown() {
        this.f7271b.p().a();
        if (this.f7270a) {
            this.f7271b.p().d().shutdownNow();
        }
        this.f7271b.m().a();
        return Ya.e.l();
    }
}
