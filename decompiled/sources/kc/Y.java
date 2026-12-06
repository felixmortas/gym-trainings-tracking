package kc;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Set f30938a = p306wb.U.i(p083fc.a.B(p293vb.z.f36903b).getDescriptor(), p083fc.a.C(p293vb.B.f36848b).getDescriptor(), p083fc.a.A(p293vb.x.f36898b).getDescriptor(), p083fc.a.D(p293vb.E.f36854b).getDescriptor());

    public static final boolean a(p097gc.e eVar) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        return eVar.isInline() && kotlin.jvm.internal.q.b(eVar, jc.j.p());
    }

    public static final boolean b(p097gc.e eVar) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        return eVar.isInline() && f30938a.contains(eVar);
    }
}
