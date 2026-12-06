package p096gb;

import p081fa.f;
import p081fa.m;
import p163lb.a;

/* JADX INFO: loaded from: classes2.dex */
class v implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final p f28785a;

    v(E e10, String str) {
        this.f28785a = new p(str, s.GAUGE, t.DOUBLE, e10);
    }

    @Override // p081fa.f
    public m a() {
        return (m) this.f28785a.j(new p.a() { // from class: gb.u
            @Override // gb.p.a
            public final Object a(E e10, String str, String str2, String str3, a.AbstractC0579a abstractC0579a) {
                return new A(e10, str, str2, str3, abstractC0579a);
            }
        });
    }

    public String toString() {
        return this.f28785a.k(getClass().getSimpleName());
    }
}
