package p096gb;

import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import p012ab.C;
import p081fa.g;
import p081fa.h;
import p123ia.c;
import p137jb.d;
import p163lb.e;
import p202ob.m;

/* JADX INFO: loaded from: classes2.dex */
class x extends AbstractC2018a implements g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f28786e = Logger.getLogger(x.class.getName());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f28787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final E f28788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final m f28789d;

    static class a implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p f28790a;

        a(E e10, String str) {
            this.f28790a = new p(str, s.HISTOGRAM, t.DOUBLE, e10);
        }

        @Override // p081fa.h
        public h b(String str) {
            this.f28790a.i(str);
            return this;
        }

        @Override // p081fa.h
        public h c(List list) {
            try {
                Objects.requireNonNull(list, "bucketBoundaries must not be null");
                d.c(list);
                this.f28790a.h(list);
                return this;
            } catch (IllegalArgumentException | NullPointerException e10) {
                x.f28786e.warning("Error setting explicit bucket boundaries advice: " + e10.getMessage());
                return this;
            }
        }

        @Override // p081fa.h
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public x a() {
            return (x) this.f28790a.d(new p.b() { // from class: gb.w
                @Override // gb.p.b
                public final AbstractC2018a a(e eVar, E e10, m mVar) {
                    return new x(eVar, e10, mVar);
                }
            });
        }

        @Override // p081fa.h
        public h setDescription(String str) {
            this.f28790a.g(str);
            return this;
        }

        public String toString() {
            return this.f28790a.k(getClass().getSimpleName());
        }
    }

    x(e eVar, E e10, m mVar) {
        super(eVar);
        this.f28787b = new C(f28786e);
        this.f28788c = e10;
        this.f28789d = mVar;
    }

    @Override // p081fa.g
    public void b(double d10, X9.g gVar) {
        e(d10, gVar, c.a());
    }

    public void e(double d10, X9.g gVar, c cVar) {
        if (d10 >= 0.0d) {
            this.f28789d.c(d10, gVar, cVar);
            return;
        }
        this.f28787b.c(Level.WARNING, "Histograms can only record non-negative values. Instrument " + c().d() + " has recorded a negative value.");
    }
}
