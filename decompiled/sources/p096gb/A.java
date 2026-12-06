package p096gb;

import java.util.function.Consumer;
import p081fa.m;
import p081fa.z;
import p163lb.a;

/* JADX INFO: loaded from: classes2.dex */
class A implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final p f28694a;

    A(E e10, String str, String str2, String str3, a.AbstractC0579a abstractC0579a) {
        this.f28694a = new p(str, s.GAUGE, t.LONG, e10).g(str2).i(str3).f(abstractC0579a);
    }

    @Override // p081fa.m
    public z a(Consumer consumer) {
        return this.f28694a.b(s.OBSERVABLE_GAUGE, consumer);
    }

    @Override // p081fa.m
    public m b(String str) {
        this.f28694a.i(str);
        return this;
    }

    @Override // p081fa.m
    public m setDescription(String str) {
        this.f28694a.g(str);
        return this;
    }

    public String toString() {
        return this.f28694a.k(getClass().getSimpleName());
    }
}
