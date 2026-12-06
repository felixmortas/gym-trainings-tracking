package Q5;

import R5.C0857j;
import R5.C0861n;
import S5.AbstractC0905q;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i {
    public static h a(k kVar, f fVar) {
        AbstractC0905q.m(kVar, "Result must not be null");
        AbstractC0905q.b(!kVar.getStatus().x(), "Status code must not be SUCCESS");
        o oVar = new o(fVar, kVar);
        oVar.i(kVar);
        return oVar;
    }

    public static g b(k kVar, f fVar) {
        AbstractC0905q.m(kVar, "Result must not be null");
        p pVar = new p(fVar);
        pVar.i(kVar);
        return new C0857j(pVar);
    }

    public static h c(Status status, f fVar) {
        AbstractC0905q.m(status, "Result must not be null");
        C0861n c0861n = new C0861n(fVar);
        c0861n.i(status);
        return c0861n;
    }
}
