package p096gb;

import X9.g;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.C;
import p081fa.k;
import p081fa.l;
import p123ia.c;
import p163lb.e;
import p202ob.m;

/* JADX INFO: loaded from: classes2.dex */
class z extends AbstractC2018a implements k {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f28791e = Logger.getLogger(z.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f28792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final E f28793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final m f28794d;

    static class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p f28795a;

        a(E e10, String str) {
            this.f28795a = new p(str, s.COUNTER, t.LONG, e10);
        }

        @Override // p081fa.l
        public l b(String str) {
            this.f28795a.i(str);
            return this;
        }

        @Override // p081fa.l
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public z a() {
            return (z) this.f28795a.d(new p.b() { // from class: gb.y
                @Override // gb.p.b
                public final AbstractC2018a a(e eVar, E e10, m mVar) {
                    return new z(eVar, e10, mVar);
                }
            });
        }

        @Override // p081fa.l
        public l setDescription(String str) {
            this.f28795a.g(str);
            return this;
        }

        public String toString() {
            return this.f28795a.k(getClass().getSimpleName());
        }
    }

    z(e eVar, E e10, m mVar) {
        super(eVar);
        this.f28792b = new C(f28791e);
        this.f28793c = e10;
        this.f28794d = mVar;
    }

    @Override // p081fa.k
    public void a(long j10, g gVar) {
        d(j10, gVar, c.a());
    }

    public void d(long j10, g gVar, c cVar) {
        if (j10 >= 0) {
            this.f28794d.d(j10, gVar, cVar);
            return;
        }
        this.f28792b.c(Level.WARNING, "Counters can only increase. Instrument " + c().d() + " has recorded a negative value.");
    }
}
