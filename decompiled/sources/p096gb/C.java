package p096gb;

import X9.g;
import p081fa.p;
import p081fa.q;
import p123ia.c;
import p163lb.e;
import p202ob.m;

/* JADX INFO: loaded from: classes2.dex */
class C extends AbstractC2018a implements p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final E f28695b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final m f28696c;

    static class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final p f28697a;

        a(E e10, String str) {
            this.f28697a = new p(str, s.UP_DOWN_COUNTER, t.LONG, e10);
        }

        @Override // p081fa.q
        public p a() {
            return (p) this.f28697a.d(new p.b() { // from class: gb.B
                @Override // gb.p.b
                public final AbstractC2018a a(e eVar, E e10, m mVar) {
                    return new C(eVar, e10, mVar);
                }
            });
        }

        @Override // p081fa.q
        public q b(String str) {
            this.f28697a.i(str);
            return this;
        }

        @Override // p081fa.q
        public q setDescription(String str) {
            this.f28697a.g(str);
            return this;
        }

        public String toString() {
            return this.f28697a.k(getClass().getSimpleName());
        }
    }

    C(e eVar, E e10, m mVar) {
        super(eVar);
        this.f28695b = e10;
        this.f28696c = mVar;
    }

    @Override // p081fa.p
    public void a(long j10, g gVar) {
        d(j10, gVar, c.a());
    }

    public void d(long j10, g gVar, c cVar) {
        this.f28696c.d(j10, gVar, cVar);
    }
}
