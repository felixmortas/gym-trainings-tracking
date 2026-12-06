package R4;

import p286v4.Z;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {
    public static void a(S4.c cVar) {
        Z.m(cVar.w(), "message");
        if ((cVar.x() != null) ^ (cVar.d() == S4.c.a.ASKFOR || cVar.d() == S4.c.a.SEND)) {
            throw new IllegalArgumentException("Object id should be provided if and only if action type is send or askfor");
        }
        int i10 = cVar.y() != null ? 1 : 0;
        if (cVar.z() != null) {
            i10++;
        }
        if (cVar.v() != null) {
            i10++;
        }
        if (i10 > 1) {
            throw new IllegalArgumentException("Parameters to, filters and suggestions are mutually exclusive");
        }
    }
}
