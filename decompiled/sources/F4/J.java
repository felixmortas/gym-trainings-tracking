package F4;

import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.Fragment;
import app.notifee.core.event.LogEvent;
import com.facebook.C1512z;
import com.facebook.EnumC1420l;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import java.util.List;
import p286v4.Y;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public abstract class J extends F {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final EnumC1420l f2348d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        this.f2348d = EnumC1420l.FACEBOOK_APPLICATION_WEB;
    }

    private final void I(C0767v.f fVar) {
        if (fVar != null) {
            v().z(fVar);
        } else {
            v().T();
        }
    }

    private final boolean P(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = com.facebook.M.m().getPackageManager().queryIntentActivities(intent, 65536);
        kotlin.jvm.internal.q.f(listQueryIntentActivities, "getApplicationContext()\n…nager.MATCH_DEFAULT_ONLY)");
        return !listQueryIntentActivities.isEmpty();
    }

    private final void Q(final C0767v.e eVar, final Bundle bundle) {
        if (!bundle.containsKey("code") || Y.e0(bundle.getString("code"))) {
            O(eVar, bundle);
        } else {
            com.facebook.M.u().execute(new Runnable() { // from class: F4.I
                @Override // java.lang.Runnable
                public final void run() {
                    J.R(this.f2345a, eVar, bundle);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(J this$0, C0767v.e request, Bundle extras) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(request, "$request");
        kotlin.jvm.internal.q.g(extras, "$extras");
        try {
            this$0.O(request, this$0.C(request, extras));
        } catch (com.facebook.O e10) {
            com.facebook.C c10 = e10.c();
            this$0.N(request, c10.w(), c10.v(), String.valueOf(c10.o()));
        } catch (C1512z e11) {
            this$0.N(request, null, e11.getMessage(), null);
        }
    }

    @Override // F4.F
    public boolean B(int i10, int i11, Intent intent) {
        C0767v.e eVarH = v().H();
        if (intent == null) {
            I(C0767v.f.f2583i.a(eVarH, "Operation canceled"));
        } else if (i11 == 0) {
            M(eVarH, intent);
        } else if (i11 != -1) {
            I(C0767v.f.c.d(C0767v.f.f2583i, eVarH, "Unexpected resultCode from authorization.", null, null, 8, null));
        } else {
            Bundle extras = intent.getExtras();
            if (extras == null) {
                I(C0767v.f.c.d(C0767v.f.f2583i, eVarH, "Unexpected null from returned authorization data.", null, null, 8, null));
                return true;
            }
            String strJ = J(extras);
            Object obj = extras.get(DiagnosticsTracker.ERROR_CODE_KEY);
            String string = obj != null ? obj.toString() : null;
            String strK = K(extras);
            String string2 = extras.getString("e2e");
            if (!Y.e0(string2)) {
                z(string2);
            }
            if (strJ == null && string == null && strK == null && eVarH != null) {
                Q(eVarH, extras);
            } else {
                N(eVarH, strJ, strK, string);
            }
        }
        return true;
    }

    protected String J(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString(LogEvent.LEVEL_ERROR)) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_type");
        }
        return null;
    }

    protected String K(Bundle bundle) {
        String string;
        if (bundle != null && (string = bundle.getString(DiagnosticsTracker.ERROR_MESSAGE_KEY)) != null) {
            return string;
        }
        if (bundle != null) {
            return bundle.getString("error_description");
        }
        return null;
    }

    public EnumC1420l L() {
        return this.f2348d;
    }

    protected void M(C0767v.e eVar, Intent data) {
        Object obj;
        kotlin.jvm.internal.q.g(data, "data");
        Bundle extras = data.getExtras();
        String strJ = J(extras);
        String string = (extras == null || (obj = extras.get(DiagnosticsTracker.ERROR_CODE_KEY)) == null) ? null : obj.toString();
        if (kotlin.jvm.internal.q.b(p286v4.P.c(), string)) {
            I(C0767v.f.f2583i.c(eVar, strJ, K(extras), string));
        } else {
            I(C0767v.f.f2583i.a(eVar, strJ));
        }
    }

    protected void N(C0767v.e eVar, String str, String str2, String str3) {
        if (str != null && kotlin.jvm.internal.q.b(str, "logged_out")) {
            C0749c.f2458l = true;
            I(null);
        } else if (AbstractC2399p.V(p286v4.P.d(), str)) {
            I(null);
        } else if (AbstractC2399p.V(p286v4.P.e(), str)) {
            I(C0767v.f.f2583i.a(eVar, null));
        } else {
            I(C0767v.f.f2583i.c(eVar, str, str2, str3));
        }
    }

    protected void O(C0767v.e request, Bundle extras) {
        kotlin.jvm.internal.q.g(request, "request");
        kotlin.jvm.internal.q.g(extras, "extras");
        try {
            F.a aVar = F.f2333c;
            I(C0767v.f.f2583i.b(request, aVar.b(request.I(), extras, L(), request.j()), aVar.d(extras, request.H())));
        } catch (C1512z e10) {
            I(C0767v.f.c.d(C0767v.f.f2583i, request, null, e10.getMessage(), null, 8, null));
        }
    }

    protected boolean S(Intent intent, int i10) {
        p070f.c cVarA;
        if (intent == null || !P(intent)) {
            return false;
        }
        Fragment fragmentD = v().D();
        p293vb.H h10 = null;
        z zVar = fragmentD instanceof z ? (z) fragmentD : null;
        if (zVar != null && (cVarA = zVar.A()) != null) {
            cVarA.b(intent);
            h10 = p293vb.H.f36859a;
        }
        return h10 != null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(Parcel source) {
        super(source);
        kotlin.jvm.internal.q.g(source, "source");
        this.f2348d = EnumC1420l.FACEBOOK_APPLICATION_WEB;
    }
}
