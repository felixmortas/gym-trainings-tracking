package F4;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.AbstractActivityC1191u;
import com.facebook.C1378a;
import com.facebook.C1512z;
import com.facebook.EnumC1420l;
import io.sentry.protocol.SentryThread;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p286v4.Y;

/* JADX INFO: loaded from: classes.dex */
public abstract class U extends F {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f2430e = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2431d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
    }

    private final String L() {
        Context contextB = v().B();
        if (contextB == null) {
            contextB = com.facebook.M.m();
        }
        return contextB.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", "");
    }

    private final void N(String str) {
        Context contextB = v().B();
        if (contextB == null) {
            contextB = com.facebook.M.m();
        }
        contextB.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str).apply();
    }

    protected Bundle H(Bundle parameters, C0767v.e request) {
        kotlin.jvm.internal.q.g(parameters, "parameters");
        kotlin.jvm.internal.q.g(request, "request");
        String strJ = request.J();
        parameters.putString("redirect_uri", (strJ == null || strJ.length() == 0) ? y() : request.J());
        if (request.N()) {
            parameters.putString("app_id", request.j());
        } else {
            parameters.putString("client_id", request.j());
        }
        parameters.putString("e2e", C0767v.f2546m.a());
        if (request.N()) {
            parameters.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.I().contains("openid")) {
                parameters.putString("nonce", request.H());
            }
            parameters.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        parameters.putString("code_challenge", request.w());
        EnumC0747a enumC0747aX = request.x();
        parameters.putString("code_challenge_method", enumC0747aX != null ? enumC0747aX.name() : null);
        parameters.putString("return_scopes", com.amazon.a.a.o.b.af);
        parameters.putString("auth_type", request.v());
        parameters.putString("login_behavior", request.E().name());
        parameters.putString("sdk", "android-" + com.facebook.M.E());
        if (J() != null) {
            parameters.putString("sso", J());
        }
        parameters.putString("cct_prefetching", com.facebook.M.f19268s ? "1" : "0");
        if (request.M()) {
            parameters.putString("fx_app", request.F().toString());
        }
        if (request.X()) {
            parameters.putString("skip_dedupe", com.amazon.a.a.o.b.af);
        }
        if (request.C()) {
            parameters.putString("force_confirmation", com.amazon.a.a.o.b.af);
        }
        String strD = request.d();
        if (strD != null && strD.length() != 0) {
            parameters.putString("android_sso_context", request.d());
        }
        if (request.G() != null) {
            parameters.putString("messenger_page_id", request.G());
            parameters.putString("reset_messenger_state", request.K() ? "1" : "0");
        }
        return parameters;
    }

    protected Bundle I(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        Bundle bundle = new Bundle();
        if (!Y.f0(request.I())) {
            String strJoin = TextUtils.join(com.amazon.a.a.o.b.f.f17904a, request.I());
            bundle.putString("scope", strJoin);
            d("scope", strJoin);
        }
        EnumC0751e enumC0751eZ = request.z();
        if (enumC0751eZ == null) {
            enumC0751eZ = EnumC0751e.NONE;
        }
        bundle.putString("default_audience", enumC0751eZ.b());
        bundle.putString(SentryThread.JsonKeys.STATE, o(request.o()));
        C1378a c1378aE = C1378a.f19351l.e();
        String strE = c1378aE != null ? c1378aE.E() : null;
        if (strE == null || !kotlin.jvm.internal.q.b(strE, L())) {
            AbstractActivityC1191u abstractActivityC1191uB = v().B();
            if (abstractActivityC1191uB != null) {
                Y.i(abstractActivityC1191uB);
            }
            d("access_token", "0");
        } else {
            bundle.putString("access_token", strE);
            d("access_token", "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        bundle.putString("ies", com.facebook.M.q() ? "1" : "0");
        return bundle;
    }

    protected String J() {
        return null;
    }

    public abstract EnumC1420l K();

    public void M(C0767v.e request, Bundle bundle, C1512z c1512z) {
        String strValueOf;
        C0767v.f fVarC;
        String strValueOf2;
        kotlin.jvm.internal.q.g(request, "request");
        C0767v c0767vV = v();
        this.f2431d = null;
        String strJ = request.J();
        if (strJ != null && strJ.length() != 0 && !kotlin.jvm.internal.q.b(request.J(), y())) {
            if (c1512z instanceof com.facebook.B) {
                c0767vV.z(C0767v.f.f2583i.a(c0767vV.H(), "User canceled log in."));
                return;
            }
            if (c1512z != null) {
                this.f2431d = null;
                String message = c1512z.getMessage();
                if (c1512z instanceof com.facebook.O) {
                    com.facebook.C c10 = ((com.facebook.O) c1512z).c();
                    strValueOf2 = String.valueOf(c10.o());
                    message = c10.toString();
                } else {
                    strValueOf2 = null;
                }
                c0767vV.z(C0767v.f.f2583i.c(c0767vV.H(), null, message, strValueOf2));
                return;
            }
            return;
        }
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f2431d = bundle.getString("e2e");
            }
            try {
                F.a aVar = F.f2333c;
                C1378a c1378aB = aVar.b(request.I(), bundle, K(), request.j());
                fVarC = C0767v.f.f2583i.b(c0767vV.H(), c1378aB, aVar.d(bundle, request.H()));
                if (c0767vV.B() != null) {
                    try {
                        CookieSyncManager.createInstance(c0767vV.B()).sync();
                    } catch (Exception unused) {
                    }
                    if (c1378aB != null) {
                        N(c1378aB.E());
                    }
                }
            } catch (C1512z e10) {
                fVarC = C0767v.f.c.d(C0767v.f.f2583i, c0767vV.H(), null, e10.getMessage(), null, 8, null);
            }
        } else if (c1512z instanceof com.facebook.B) {
            fVarC = C0767v.f.f2583i.a(c0767vV.H(), "User canceled log in.");
        } else {
            this.f2431d = null;
            String message2 = c1512z != null ? c1512z.getMessage() : null;
            if (c1512z instanceof com.facebook.O) {
                com.facebook.C c11 = ((com.facebook.O) c1512z).c();
                strValueOf = String.valueOf(c11.o());
                message2 = c11.toString();
            } else {
                strValueOf = null;
            }
            fVarC = C0767v.f.f2583i.c(c0767vV.H(), null, message2, strValueOf);
        }
        if (!Y.e0(this.f2431d)) {
            z(this.f2431d);
        }
        c0767vV.z(fVarC);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U(Parcel source) {
        super(source);
        kotlin.jvm.internal.q.g(source, "source");
    }
}
