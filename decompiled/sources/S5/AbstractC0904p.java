package S5;

import p197o6.AbstractC2263i;

/* JADX INFO: renamed from: S5.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0904p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final S f7207a = new O();

    /* JADX INFO: renamed from: S5.p$a */
    public interface a {
        Object a(Q5.k kVar);
    }

    public static AbstractC2263i a(Q5.h hVar, a aVar) {
        S s10 = f7207a;
        p197o6.j jVar = new p197o6.j();
        hVar.b(new P(hVar, jVar, aVar, s10));
        return jVar.a();
    }

    public static AbstractC2263i b(Q5.h hVar) {
        return a(hVar, new Q());
    }
}
