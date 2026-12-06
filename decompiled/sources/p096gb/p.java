package p096gb;

import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import p163lb.e;
import p202ob.k;
import p202ob.m;

/* JADX INFO: loaded from: classes2.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f28762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f28763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private s f28764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p163lb.a.AbstractC0579a f28765e = p163lb.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f28766f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f28767g = "";

    interface a {
        Object a(E e10, String str, String str2, String str3, p163lb.a.AbstractC0579a abstractC0579a);
    }

    interface b {
        AbstractC2018a a(e eVar, E e10, m mVar);
    }

    p(String str, s sVar, t tVar, E e10) {
        this.f28761a = str;
        this.f28764d = sVar;
        this.f28763c = tVar;
        this.f28762b = e10;
    }

    private e e() {
        return e.a(this.f28761a, this.f28766f, this.f28767g, this.f28764d, this.f28763c, this.f28765e.a());
    }

    L b(s sVar, final Consumer consumer) {
        final k kVarC = c(sVar);
        p202ob.e eVarB = p202ob.e.b(Collections.singletonList(kVarC), new Runnable() { // from class: gb.o
            @Override // java.lang.Runnable
            public final void run() {
                consumer.accept(kVarC);
            }
        });
        this.f28762b.h(eVarB);
        return new L(this.f28762b, eVarB);
    }

    k c(s sVar) {
        this.f28764d = sVar;
        return this.f28762b.i(e());
    }

    AbstractC2018a d(b bVar) {
        e eVarE = e();
        return bVar.a(eVarE, this.f28762b, this.f28762b.j(eVarE));
    }

    p f(p163lb.a.AbstractC0579a abstractC0579a) {
        this.f28765e = abstractC0579a;
        return this;
    }

    p g(String str) {
        this.f28766f = str;
        return this;
    }

    void h(List list) {
        this.f28765e.c(list);
    }

    p i(String str) {
        this.f28767g = str;
        return this;
    }

    Object j(a aVar) {
        return aVar.a(this.f28762b, this.f28761a, this.f28766f, this.f28767g, this.f28765e);
    }

    String k(String str) {
        return str + "{descriptor=" + e() + "}";
    }

    public String toString() {
        return k(p.class.getSimpleName());
    }
}
