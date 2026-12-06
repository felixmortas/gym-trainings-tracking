package R4;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.q;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f6377a = new d();

    private d() {
    }

    private final Bundle a(S4.g gVar, boolean z10) {
        return d(gVar, z10);
    }

    private final Bundle b(S4.k kVar, List list, boolean z10) {
        Bundle bundleD = d(kVar, z10);
        bundleD.putStringArrayList("com.facebook.platform.extra.PHOTOS", new ArrayList<>(list));
        return bundleD;
    }

    public static final Bundle c(UUID callId, S4.e shareContent, boolean z10) {
        q.g(callId, "callId");
        q.g(shareContent, "shareContent");
        if (shareContent instanceof S4.g) {
            return f6377a.a((S4.g) shareContent, z10);
        }
        if (!(shareContent instanceof S4.k)) {
            boolean z11 = shareContent instanceof S4.n;
            return null;
        }
        S4.k kVar = (S4.k) shareContent;
        List listI = m.i(kVar, callId);
        if (listI == null) {
            listI = AbstractC2399p.k();
        }
        return f6377a.b(kVar, listI, z10);
    }

    private final Bundle d(S4.e eVar, boolean z10) {
        Bundle bundle = new Bundle();
        Y.u0(bundle, "com.facebook.platform.extra.LINK", eVar.d());
        Y.t0(bundle, "com.facebook.platform.extra.PLACE", eVar.v());
        Y.t0(bundle, "com.facebook.platform.extra.REF", eVar.w());
        bundle.putBoolean("com.facebook.platform.extra.DATA_FAILURES_FATAL", z10);
        List listO = eVar.o();
        if (listO != null && !listO.isEmpty()) {
            bundle.putStringArrayList("com.facebook.platform.extra.FRIENDS", new ArrayList<>(listO));
        }
        return bundle;
    }
}
