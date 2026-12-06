package Tb;

import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
final class d1 implements Ab.g.b, Ab.g.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d1 f7733a = new d1();

    private d1() {
    }

    @Override // Ab.g
    public Ab.g N0(Ab.g.c cVar) {
        return Ab.g.b.a.c(this, cVar);
    }

    @Override // Ab.g.b, Ab.g
    public Ab.g.b d(Ab.g.c cVar) {
        return Ab.g.b.a.b(this, cVar);
    }

    @Override // Ab.g
    public Object g1(Object obj, Function2 function2) {
        return Ab.g.b.a.a(this, obj, function2);
    }

    @Override // Ab.g
    public Ab.g i0(Ab.g gVar) {
        return Ab.g.b.a.d(this, gVar);
    }

    @Override // Ab.g.b
    public Ab.g.c getKey() {
        return this;
    }
}
