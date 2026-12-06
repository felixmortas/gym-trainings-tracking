package R4;

import android.os.Bundle;
import com.facebook.C1512z;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f6386a = new f();

    private f() {
    }

    private final Bundle a(S4.d dVar, Bundle bundle, boolean z10) {
        Bundle bundleH = h(dVar, z10);
        Y.t0(bundleH, "effect_id", dVar.A());
        if (bundle != null) {
            bundleH.putBundle("effect_textures", bundle);
        }
        try {
            JSONObject jSONObjectA = b.a(dVar.z());
            if (jSONObjectA == null) {
                return bundleH;
            }
            Y.t0(bundleH, "effect_arguments", jSONObjectA.toString());
            return bundleH;
        } catch (JSONException e10) {
            throw new C1512z("Unable to create a JSON Object from the provided CameraEffectArguments: " + e10.getMessage());
        }
    }

    private final Bundle b(S4.g gVar, boolean z10) {
        Bundle bundleH = h(gVar, z10);
        Y.t0(bundleH, "QUOTE", gVar.z());
        Y.u0(bundleH, "MESSENGER_LINK", gVar.d());
        Y.u0(bundleH, "TARGET_DISPLAY", gVar.d());
        return bundleH;
    }

    private final Bundle c(S4.i iVar, List list, boolean z10) {
        Bundle bundleH = h(iVar, z10);
        bundleH.putParcelableArrayList("MEDIA", new ArrayList<>(list));
        return bundleH;
    }

    private final Bundle d(S4.k kVar, List list, boolean z10) {
        Bundle bundleH = h(kVar, z10);
        bundleH.putStringArrayList("PHOTOS", new ArrayList<>(list));
        return bundleH;
    }

    private final Bundle e(S4.l lVar, Bundle bundle, Bundle bundle2, boolean z10) {
        Bundle bundleH = h(lVar, z10);
        if (bundle != null) {
            bundleH.putParcelable("bg_asset", bundle);
        }
        if (bundle2 != null) {
            bundleH.putParcelable("interactive_asset_uri", bundle2);
        }
        List listB = lVar.B();
        if (listB != null && !listB.isEmpty()) {
            bundleH.putStringArrayList("top_background_color_list", new ArrayList<>(listB));
        }
        Y.t0(bundleH, "content_url", lVar.z());
        return bundleH;
    }

    private final Bundle f(S4.n nVar, String str, boolean z10) {
        Bundle bundleH = h(nVar, z10);
        Y.t0(bundleH, "TITLE", nVar.A());
        Y.t0(bundleH, "DESCRIPTION", nVar.z());
        Y.t0(bundleH, "VIDEO", str);
        return bundleH;
    }

    public static final Bundle g(UUID callId, S4.e shareContent, boolean z10) {
        q.g(callId, "callId");
        q.g(shareContent, "shareContent");
        if (shareContent instanceof S4.g) {
            return f6386a.b((S4.g) shareContent, z10);
        }
        if (shareContent instanceof S4.k) {
            S4.k kVar = (S4.k) shareContent;
            List listI = m.i(kVar, callId);
            if (listI == null) {
                listI = AbstractC2399p.k();
            }
            return f6386a.d(kVar, listI, z10);
        }
        if (shareContent instanceof S4.n) {
            S4.n nVar = (S4.n) shareContent;
            return f6386a.f(nVar, m.o(nVar, callId), z10);
        }
        if (shareContent instanceof S4.i) {
            S4.i iVar = (S4.i) shareContent;
            List listG = m.g(iVar, callId);
            if (listG == null) {
                listG = AbstractC2399p.k();
            }
            return f6386a.c(iVar, listG, z10);
        }
        if (shareContent instanceof S4.d) {
            S4.d dVar = (S4.d) shareContent;
            return f6386a.a(dVar, m.m(dVar, callId), z10);
        }
        if (!(shareContent instanceof S4.l)) {
            return null;
        }
        S4.l lVar = (S4.l) shareContent;
        return f6386a.e(lVar, m.f(lVar, callId), m.l(lVar, callId), z10);
    }

    private final Bundle h(S4.e eVar, boolean z10) {
        Bundle bundle = new Bundle();
        Y.u0(bundle, "LINK", eVar.d());
        Y.t0(bundle, "PLACE", eVar.v());
        Y.t0(bundle, "PAGE", eVar.j());
        Y.t0(bundle, "REF", eVar.w());
        Y.t0(bundle, "REF", eVar.w());
        bundle.putBoolean("DATA_FAILURES_FATAL", z10);
        List listO = eVar.o();
        if (listO != null && !listO.isEmpty()) {
            bundle.putStringArrayList("FRIENDS", new ArrayList<>(listO));
        }
        S4.f fVarX = eVar.x();
        Y.t0(bundle, "HASHTAG", fVarX != null ? fVarX.d() : null);
        return bundle;
    }
}
