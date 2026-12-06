package R4;

import V2.P;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import app.notifee.core.event.LogEvent;
import com.facebook.B;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.InterfaceC1508v;
import com.facebook.Q;
import com.facebook.X;
import com.facebook.r;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.q;
import p286v4.C2298a;
import p286v4.C2302e;
import p286v4.K;
import p286v4.M;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f6412a = new m();

    public static final class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ InterfaceC1508v f6413b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC1508v interfaceC1508v) {
            super(interfaceC1508v);
            this.f6413b = interfaceC1508v;
        }

        @Override // R4.g
        public void a(C2298a appCall) {
            q.g(appCall, "appCall");
            m.q(this.f6413b);
        }

        @Override // R4.g
        public void b(C2298a appCall, C1512z error) {
            q.g(appCall, "appCall");
            q.g(error, "error");
            m.r(this.f6413b, error);
        }

        @Override // R4.g
        public void c(C2298a appCall, Bundle bundle) {
            q.g(appCall, "appCall");
            if (bundle != null) {
                String strH = m.h(bundle);
                if (strH == null || Rb.m.x("post", strH, true)) {
                    m.s(this.f6413b, m.j(bundle));
                } else if (Rb.m.x("cancel", strH, true)) {
                    m.q(this.f6413b);
                } else {
                    m.r(this.f6413b, new C1512z("UnknownError"));
                }
            }
        }
    }

    private m() {
    }

    private final C2298a c(int i10, int i11, Intent intent) {
        UUID uuidT = M.t(intent);
        if (uuidT == null) {
            return null;
        }
        return C2298a.f36527d.b(uuidT, i10);
    }

    private final K.a d(UUID uuid, S4.h hVar) {
        Uri uriO;
        Bitmap bitmapO;
        if (hVar instanceof S4.j) {
            S4.j jVar = (S4.j) hVar;
            bitmapO = jVar.o();
            uriO = jVar.w();
        } else if (hVar instanceof S4.m) {
            uriO = ((S4.m) hVar).o();
            bitmapO = null;
        } else {
            uriO = null;
            bitmapO = null;
        }
        return e(uuid, uriO, bitmapO);
    }

    private final K.a e(UUID uuid, Uri uri, Bitmap bitmap) {
        if (bitmap != null) {
            return K.d(uuid, bitmap);
        }
        if (uri != null) {
            return K.e(uuid, uri);
        }
        return null;
    }

    public static final Bundle f(S4.l lVar, UUID appCallId) {
        q.g(appCallId, "appCallId");
        Bundle bundle = null;
        if (lVar != null && lVar.A() != null) {
            S4.h hVarA = lVar.A();
            K.a aVarD = f6412a.d(appCallId, hVarA);
            if (aVarD == null) {
                return null;
            }
            bundle = new Bundle();
            bundle.putString("type", hVarA.j().name());
            bundle.putString("uri", aVarD.b());
            String strN = n(aVarD.e());
            if (strN != null) {
                Y.t0(bundle, "extension", strN);
            }
            K.a(AbstractC2399p.e(aVarD));
        }
        return bundle;
    }

    public static final List g(S4.i iVar, UUID appCallId) {
        List<S4.h> listZ;
        Bundle bundle;
        q.g(appCallId, "appCallId");
        if (iVar == null || (listZ = iVar.z()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (S4.h hVar : listZ) {
            K.a aVarD = f6412a.d(appCallId, hVar);
            if (aVarD == null) {
                bundle = null;
            } else {
                arrayList.add(aVarD);
                bundle = new Bundle();
                bundle.putString("type", hVar.j().name());
                bundle.putString("uri", aVarD.b());
            }
            if (bundle != null) {
                arrayList2.add(bundle);
            }
        }
        K.a(arrayList);
        return arrayList2;
    }

    public static final String h(Bundle result) {
        q.g(result, "result");
        return result.containsKey("completionGesture") ? result.getString("completionGesture") : result.getString("com.facebook.platform.extra.COMPLETION_GESTURE");
    }

    public static final List i(S4.k kVar, UUID appCallId) {
        List listZ;
        q.g(appCallId, "appCallId");
        if (kVar == null || (listZ = kVar.z()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = listZ.iterator();
        while (it.hasNext()) {
            K.a aVarD = f6412a.d(appCallId, (S4.j) it.next());
            if (aVarD != null) {
                arrayList.add(aVarD);
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((K.a) it2.next()).b());
        }
        K.a(arrayList);
        return arrayList2;
    }

    public static final String j(Bundle result) {
        q.g(result, "result");
        if (result.containsKey("postId")) {
            return result.getString("postId");
        }
        return result.containsKey("com.facebook.platform.extra.POST_ID") ? result.getString("com.facebook.platform.extra.POST_ID") : result.getString("post_id");
    }

    public static final g k(InterfaceC1508v interfaceC1508v) {
        return new a(interfaceC1508v);
    }

    public static final Bundle l(S4.l lVar, UUID appCallId) {
        q.g(appCallId, "appCallId");
        if (lVar == null || lVar.C() == null) {
            return null;
        }
        new ArrayList().add(lVar.C());
        K.a aVarD = f6412a.d(appCallId, lVar.C());
        if (aVarD == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("uri", aVarD.b());
        String strN = n(aVarD.e());
        if (strN != null) {
            Y.t0(bundle, "extension", strN);
        }
        K.a(AbstractC2399p.e(aVarD));
        return bundle;
    }

    public static final Bundle m(S4.d dVar, UUID appCallId) {
        S4.b bVarB;
        q.g(appCallId, "appCallId");
        if (dVar == null || (bVarB = dVar.B()) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        for (String str : bVarB.v()) {
            K.a aVarE = f6412a.e(appCallId, bVarB.o(str), bVarB.j(str));
            if (aVarE != null) {
                arrayList.add(aVarE);
                bundle.putString(str, aVarE.b());
            }
        }
        K.a(arrayList);
        return bundle;
    }

    public static final String n(Uri uri) {
        if (uri == null) {
            return null;
        }
        String string = uri.toString();
        q.f(string, "uri.toString()");
        int iE0 = Rb.m.e0(string, com.amazon.a.a.o.c.a.b.f17916a, 0, false, 6, null);
        if (iE0 == -1) {
            return null;
        }
        String strSubstring = string.substring(iE0);
        q.f(strSubstring, "this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final String o(S4.n nVar, UUID appCallId) {
        S4.m mVarC;
        Uri uriO;
        q.g(appCallId, "appCallId");
        if (nVar == null || (mVarC = nVar.C()) == null || (uriO = mVarC.o()) == null) {
            return null;
        }
        K.a aVarE = K.e(appCallId, uriO);
        K.a(AbstractC2399p.e(aVarE));
        return aVarE.b();
    }

    public static final boolean p(int i10, int i11, Intent intent, g gVar) {
        C2298a c2298aC = f6412a.c(i10, i11, intent);
        if (c2298aC == null) {
            return false;
        }
        K.c(c2298aC.c());
        if (gVar == null) {
            return true;
        }
        C1512z c1512zV = intent != null ? M.v(M.u(intent)) : null;
        if (c1512zV == null) {
            gVar.c(c2298aC, intent != null ? M.C(intent) : null);
        } else if (c1512zV instanceof B) {
            gVar.a(c2298aC);
        } else {
            gVar.b(c2298aC, c1512zV);
        }
        return true;
    }

    public static final void q(InterfaceC1508v interfaceC1508v) {
        f6412a.t("cancelled", null);
        if (interfaceC1508v != null) {
            interfaceC1508v.a();
        }
    }

    public static final void r(InterfaceC1508v interfaceC1508v, C1512z ex) {
        q.g(ex, "ex");
        f6412a.t(LogEvent.LEVEL_ERROR, ex.getMessage());
        if (interfaceC1508v != null) {
            interfaceC1508v.b(ex);
        }
    }

    public static final void s(InterfaceC1508v interfaceC1508v, String str) {
        f6412a.t("succeeded", null);
        if (interfaceC1508v != null) {
            interfaceC1508v.onSuccess(new Q4.b(str));
        }
    }

    private final void t(String str, String str2) {
        P p10 = new P(com.facebook.M.m());
        Bundle bundle = new Bundle();
        bundle.putString("fb_share_dialog_outcome", str);
        if (str2 != null) {
            bundle.putString(DiagnosticsTracker.ERROR_MESSAGE_KEY, str2);
        }
        p10.g("fb_share_dialog_result", bundle);
    }

    public static final Q u(C1378a c1378a, Uri imageUri, Q.b bVar) {
        q.g(imageUri, "imageUri");
        String path = imageUri.getPath();
        if (Y.c0(imageUri) && path != null) {
            return v(c1378a, new File(path), bVar);
        }
        if (!Y.Z(imageUri)) {
            throw new C1512z("The image Uri must be either a file:// or content:// Uri");
        }
        Q.f fVar = new Q.f(imageUri, "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", fVar);
        return new Q(c1378a, "me/staging_resources", bundle, X.POST, bVar, null, 32, null);
    }

    public static final Q v(C1378a c1378a, File file, Q.b bVar) {
        Q.f fVar = new Q.f(ParcelFileDescriptor.open(file, 268435456), "image/png");
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("file", fVar);
        return new Q(c1378a, "me/staging_resources", bundle, X.POST, bVar, null, 32, null);
    }

    public static final void w(final int i10, r rVar, final InterfaceC1508v interfaceC1508v) {
        if (!(rVar instanceof C2302e)) {
            throw new C1512z("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((C2302e) rVar).c(i10, new C2302e.a() { // from class: R4.k
            @Override // p286v4.C2302e.a
            public final boolean a(int i11, Intent intent) {
                return m.x(i10, interfaceC1508v, i11, intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean x(int i10, InterfaceC1508v interfaceC1508v, int i11, Intent intent) {
        return p(i10, i11, intent, k(interfaceC1508v));
    }

    public static final void y(final int i10) {
        C2302e.f36580b.c(i10, new C2302e.a() { // from class: R4.l
            @Override // p286v4.C2302e.a
            public final boolean a(int i11, Intent intent) {
                return m.z(i10, i11, intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean z(int i10, int i11, Intent intent) {
        return p(i10, i11, intent, k(null));
    }
}
