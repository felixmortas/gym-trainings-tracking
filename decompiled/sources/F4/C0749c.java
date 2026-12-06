package F4;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC1191u;
import androidx.fragment.app.Fragment;
import app.notifee.core.event.LogEvent;
import com.facebook.C1512z;
import com.facebook.CustomTabMainActivity;
import com.facebook.EnumC1420l;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import io.sentry.protocol.SentryThread;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.C2303f;
import p286v4.C2304g;
import p286v4.Y;

/* JADX INFO: renamed from: F4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0749c extends U {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f2458l;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2459f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2460g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f2461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f2462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final EnumC1420l f2463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f2457k = new b(null);
    public static final Parcelable.Creator<C0749c> CREATOR = new a();

    /* JADX INFO: renamed from: F4.c$a */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0749c createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new C0749c(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0749c[] newArray(int i10) {
            return new C0749c[i10];
        }
    }

    /* JADX INFO: renamed from: F4.c$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0749c(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        this.f2462i = "custom_tab";
        this.f2463j = EnumC1420l.CHROME_CUSTOM_TAB;
        this.f2460g = Y.t(20);
        f2458l = false;
        this.f2461h = C2304g.c(R());
    }

    private final String P(String str) {
        return "intent://" + str;
    }

    private final String Q() {
        String str = this.f2459f;
        if (str != null) {
            return str;
        }
        String strA = C2304g.a();
        this.f2459f = strA;
        return strA;
    }

    private final String R() {
        return super.y();
    }

    private final void S(String str, final C0767v.e eVar) {
        int i10;
        if (str != null) {
            if (Rb.m.I(str, "fbconnect://cct.", false, 2, null) || Rb.m.I(str, super.y(), false, 2, null)) {
                Uri uri = Uri.parse(str);
                final Bundle bundleQ0 = Y.q0(uri.getQuery());
                bundleQ0.putAll(Y.q0(uri.getFragment()));
                if (!U(bundleQ0)) {
                    super.M(eVar, null, new C1512z("Invalid state parameter"));
                    return;
                }
                String string = bundleQ0.getString(LogEvent.LEVEL_ERROR);
                if (string == null) {
                    string = bundleQ0.getString("error_type");
                }
                String string2 = bundleQ0.getString("error_msg");
                if (string2 == null) {
                    string2 = bundleQ0.getString(DiagnosticsTracker.ERROR_MESSAGE_KEY);
                }
                if (string2 == null) {
                    string2 = bundleQ0.getString("error_description");
                }
                String string3 = bundleQ0.getString(DiagnosticsTracker.ERROR_CODE_KEY);
                if (string3 != null) {
                    try {
                        i10 = Integer.parseInt(string3);
                    } catch (NumberFormatException unused) {
                        i10 = -1;
                    }
                } else {
                    i10 = -1;
                }
                if (Y.e0(string) && Y.e0(string2) && i10 == -1) {
                    if (bundleQ0.containsKey("access_token")) {
                        super.M(eVar, bundleQ0, null);
                        return;
                    } else {
                        com.facebook.M.u().execute(new Runnable() { // from class: F4.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                C0749c.T(this.f2454a, eVar, bundleQ0);
                            }
                        });
                        return;
                    }
                }
                if (string != null && (kotlin.jvm.internal.q.b(string, "access_denied") || kotlin.jvm.internal.q.b(string, "OAuthAccessDeniedException"))) {
                    super.M(eVar, null, new com.facebook.B());
                } else if (i10 == 4201) {
                    super.M(eVar, null, new com.facebook.B());
                } else {
                    super.M(eVar, null, new com.facebook.O(new com.facebook.C(i10, string, string2), string2));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void T(C0749c this$0, C0767v.e request, Bundle values) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        kotlin.jvm.internal.q.g(request, "$request");
        kotlin.jvm.internal.q.g(values, "$values");
        try {
            this$0.M(request, this$0.C(request, values), null);
        } catch (C1512z e10) {
            this$0.M(request, null, e10);
        }
    }

    private final boolean U(Bundle bundle) {
        try {
            String string = bundle.getString(SentryThread.JsonKeys.STATE);
            if (string == null) {
                return false;
            }
            return kotlin.jvm.internal.q.b(new JSONObject(string).getString("7_challenge"), this.f2460g);
        } catch (JSONException unused) {
            return false;
        }
    }

    @Override // F4.F
    public boolean B(int i10, int i11, Intent intent) {
        if (intent != null && intent.getBooleanExtra(CustomTabMainActivity.f19240j, false)) {
            return super.B(i10, i11, intent);
        }
        if (i10 != 1) {
            return super.B(i10, i11, intent);
        }
        C0767v.e eVarH = v().H();
        if (eVarH == null) {
            return false;
        }
        if (i11 == -1) {
            S(intent != null ? intent.getStringExtra(CustomTabMainActivity.f19237g) : null, eVarH);
            return true;
        }
        super.M(eVarH, null, new com.facebook.B());
        return false;
    }

    @Override // F4.F
    public void D(JSONObject param) throws JSONException {
        kotlin.jvm.internal.q.g(param, "param");
        param.put("7_challenge", this.f2460g);
    }

    @Override // F4.F
    public int G(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        C0767v c0767vV = v();
        if (y().length() == 0) {
            return 0;
        }
        Bundle bundleH = H(I(request), request);
        if (f2458l) {
            bundleH.putString("cct_over_app_switch", "1");
        }
        if (com.facebook.M.f19268s) {
            if (request.N()) {
                C0750d.f2464a.c(p286v4.E.f36452c.a("oauth", bundleH));
            } else {
                C0750d.f2464a.c(C2303f.f36606b.a("oauth", bundleH));
            }
        }
        AbstractActivityC1191u abstractActivityC1191uB = c0767vV.B();
        if (abstractActivityC1191uB == null) {
            return 0;
        }
        Intent intent = new Intent(abstractActivityC1191uB, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f19234d, "oauth");
        intent.putExtra(CustomTabMainActivity.f19235e, bundleH);
        intent.putExtra(CustomTabMainActivity.f19236f, Q());
        intent.putExtra(CustomTabMainActivity.f19238h, request.F().toString());
        Fragment fragmentD = c0767vV.D();
        if (fragmentD != null) {
            fragmentD.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // F4.U
    protected Bundle H(Bundle parameters, C0767v.e request) {
        String strY;
        kotlin.jvm.internal.q.g(parameters, "parameters");
        kotlin.jvm.internal.q.g(request, "request");
        Bundle bundleH = super.H(parameters, request);
        String strJ = request.J();
        if (strJ == null || strJ.length() == 0) {
            String strD = request.D();
            if (strD == null || strD.length() == 0) {
                strY = y();
            } else {
                String strD2 = request.D();
                kotlin.jvm.internal.q.d(strD2);
                strY = P(strD2);
            }
        } else {
            strY = request.J();
        }
        bundleH.putString("redirect_uri", strY);
        return bundleH;
    }

    @Override // F4.U
    protected String J() {
        return "chrome_custom_tab";
    }

    @Override // F4.U
    public EnumC1420l K() {
        return this.f2463j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // F4.F, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f2460g);
    }

    @Override // F4.F
    public String x() {
        return this.f2462i;
    }

    @Override // F4.F
    protected String y() {
        return this.f2461h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0749c(Parcel source) {
        super(source);
        kotlin.jvm.internal.q.g(source, "source");
        this.f2462i = "custom_tab";
        this.f2463j = EnumC1420l.CHROME_CUSTOM_TAB;
        this.f2460g = source.readString();
        this.f2461h = C2304g.c(R());
    }
}
