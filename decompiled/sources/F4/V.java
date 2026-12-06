package F4;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.AbstractActivityC1191u;
import com.facebook.C1510x;
import com.facebook.C1512z;
import com.facebook.EnumC1420l;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p286v4.C2311n;
import p286v4.Y;
import p286v4.d0;

/* JADX INFO: loaded from: classes.dex */
public class V extends U {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d0 f2433f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f2434g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f2435h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final EnumC1420l f2436i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f2432j = new c(null);
    public static final Parcelable.Creator<V> CREATOR = new b();

    public final class a extends d0.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private String f2437h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private EnumC0766u f2438i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private H f2439j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f2440k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f2441l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private C0767v.e f2442m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f2443n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public String f2444o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ V f2445p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(V v10, Context context, String applicationId, Bundle parameters, C0767v.e request) {
            super(context, applicationId, "oauth", parameters);
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(applicationId, "applicationId");
            kotlin.jvm.internal.q.g(parameters, "parameters");
            kotlin.jvm.internal.q.g(request, "request");
            this.f2445p = v10;
            this.f2437h = "fbconnect://success";
            this.f2438i = EnumC0766u.NATIVE_WITH_FALLBACK;
            this.f2439j = H.FACEBOOK;
            this.f2442m = request;
        }

        @Override // v4.d0.a
        public d0 a() {
            Bundle bundleF = f();
            kotlin.jvm.internal.q.e(bundleF, "null cannot be cast to non-null type android.os.Bundle");
            String strJ = this.f2442m.J();
            boolean z10 = strJ == null || strJ.length() == 0;
            if (!bundleF.containsKey("redirect_uri")) {
                bundleF.putString("redirect_uri", this.f2437h);
            }
            bundleF.putString("client_id", c());
            bundleF.putString("e2e", j());
            bundleF.putString("response_type", this.f2439j == H.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
            bundleF.putString("return_scopes", com.amazon.a.a.o.b.af);
            bundleF.putString("auth_type", i());
            bundleF.putString("login_behavior", this.f2438i.name());
            if (this.f2440k) {
                bundleF.putString("fx_app", this.f2439j.toString());
            }
            if (this.f2441l) {
                bundleF.putString("skip_dedupe", com.amazon.a.a.o.b.af);
            }
            if (z10) {
                d0.b bVar = d0.f36552m;
                Context contextD = d();
                kotlin.jvm.internal.q.e(contextD, "null cannot be cast to non-null type android.content.Context");
                return bVar.c(contextD, "oauth", bundleF, g(), this.f2439j, e());
            }
            d.a aVar = d.f2446q;
            Context contextD2 = d();
            kotlin.jvm.internal.q.e(contextD2, "null cannot be cast to non-null type android.content.Context");
            int iG = g();
            H h10 = this.f2439j;
            d0.d dVarE = e();
            String strJ2 = this.f2442m.J();
            kotlin.jvm.internal.q.d(strJ2);
            return aVar.a(contextD2, "oauth", bundleF, iG, h10, dVarE, strJ2);
        }

        public final String i() {
            String str = this.f2444o;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.q.v("authType");
            return null;
        }

        public final String j() {
            String str = this.f2443n;
            if (str != null) {
                return str;
            }
            kotlin.jvm.internal.q.v("e2e");
            return null;
        }

        public final a k(String authType) {
            kotlin.jvm.internal.q.g(authType, "authType");
            l(authType);
            return this;
        }

        public final void l(String str) {
            kotlin.jvm.internal.q.g(str, "<set-?>");
            this.f2444o = str;
        }

        public final a m(String e2e) {
            kotlin.jvm.internal.q.g(e2e, "e2e");
            n(e2e);
            return this;
        }

        public final void n(String str) {
            kotlin.jvm.internal.q.g(str, "<set-?>");
            this.f2443n = str;
        }

        public final a o(boolean z10) {
            this.f2440k = z10;
            return this;
        }

        public final a p(boolean z10) {
            this.f2437h = z10 ? "fbconnect://chrome_os_success" : "fbconnect://success";
            return this;
        }

        public final a q(EnumC0766u loginBehavior) {
            kotlin.jvm.internal.q.g(loginBehavior, "loginBehavior");
            this.f2438i = loginBehavior;
            return this;
        }

        public final a r(H targetApp) {
            kotlin.jvm.internal.q.g(targetApp, "targetApp");
            this.f2439j = targetApp;
            return this;
        }

        public final a s(boolean z10) {
            this.f2441l = z10;
            return this;
        }
    }

    public static final class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public V createFromParcel(Parcel source) {
            kotlin.jvm.internal.q.g(source, "source");
            return new V(source);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public V[] newArray(int i10) {
            return new V[i10];
        }
    }

    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private c() {
        }
    }

    private static final class d extends d0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f2446q = new a(null);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final String f2447p;

        public static final class a {

            /* JADX INFO: renamed from: F4.V$d$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0058a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f2448a;

                static {
                    int[] iArr = new int[H.values().length];
                    try {
                        iArr[H.INSTAGRAM.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    f2448a = iArr;
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final d0 a(Context context, String str, Bundle bundle, int i10, H targetApp, d0.d dVar, String customRedirectUri) {
                Uri uriG;
                kotlin.jvm.internal.q.g(context, "context");
                kotlin.jvm.internal.q.g(targetApp, "targetApp");
                kotlin.jvm.internal.q.g(customRedirectUri, "customRedirectUri");
                if (bundle == null) {
                    bundle = new Bundle();
                }
                Bundle bundle2 = new Bundle(bundle);
                bundle2.putString("display", PointerEventHelper.POINTER_TYPE_TOUCH);
                bundle2.putString("client_id", com.facebook.M.n());
                bundle2.putString("sdk", "android-" + com.facebook.M.E());
                if (C0058a.f2448a[targetApp.ordinal()] == 1) {
                    uriG = Y.g(p286v4.P.k(), "oauth/authorize", bundle2);
                } else {
                    uriG = Y.g(p286v4.P.b(), com.facebook.M.x() + "/dialog/" + str, bundle2);
                }
                d0.b bVar = d0.f36552m;
                d0.s(context);
                String string = uriG.toString();
                kotlin.jvm.internal.q.f(string, "uri.toString()");
                d dVar2 = new d(context, string, customRedirectUri);
                dVar2.B(dVar);
                return dVar2;
            }

            private a() {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, String url, String customRedirectUri) {
            super(context, url);
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(url, "url");
            kotlin.jvm.internal.q.g(customRedirectUri, "customRedirectUri");
            this.f2447p = customRedirectUri;
            A(customRedirectUri);
        }

        @Override // p286v4.d0
        public Bundle w(String str) {
            if (str == null || this.f2447p.length() <= 0 || !Rb.m.I(str, this.f2447p, false, 2, null)) {
                return super.w(str);
            }
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.addFlags(268435456);
                getContext().startActivity(intent);
                dismiss();
            } catch (Exception e10) {
                y(new C1510x("Failed to launch custom redirect: " + e10.getMessage(), -1, str));
            }
            return new Bundle();
        }
    }

    public static final class e implements d0.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0767v.e f2450b;

        e(C0767v.e eVar) {
            this.f2450b = eVar;
        }

        @Override // v4.d0.d
        public void a(Bundle bundle, C1512z c1512z) {
            V.this.O(this.f2450b, bundle, c1512z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(C0767v loginClient) {
        super(loginClient);
        kotlin.jvm.internal.q.g(loginClient, "loginClient");
        this.f2435h = "web_view";
        this.f2436i = EnumC1420l.WEB_VIEW;
    }

    @Override // F4.F
    public boolean A() {
        return true;
    }

    @Override // F4.F
    public int G(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        Bundle bundleH = H(I(request), request);
        e eVar = new e(request);
        String strA = C0767v.f2546m.a();
        this.f2434g = strA;
        d("e2e", strA);
        AbstractActivityC1191u abstractActivityC1191uB = v().B();
        if (abstractActivityC1191uB == null) {
            return 0;
        }
        boolean zY = Y.Y(abstractActivityC1191uB);
        a aVar = new a(this, abstractActivityC1191uB, request.j(), bundleH, request);
        String str = this.f2434g;
        kotlin.jvm.internal.q.e(str, "null cannot be cast to non-null type kotlin.String");
        this.f2433f = aVar.m(str).p(zY).k(request.v()).q(request.E()).r(request.F()).o(request.M()).s(request.X()).h(eVar).a();
        C2311n c2311n = new C2311n();
        c2311n.setRetainInstance(true);
        c2311n.E(this.f2433f);
        c2311n.show(abstractActivityC1191uB.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // F4.U
    public EnumC1420l K() {
        return this.f2436i;
    }

    public final void O(C0767v.e request, Bundle bundle, C1512z c1512z) {
        kotlin.jvm.internal.q.g(request, "request");
        super.M(request, bundle, c1512z);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // F4.F
    public void j() {
        d0 d0Var = this.f2433f;
        if (d0Var != null) {
            if (d0Var != null) {
                d0Var.cancel();
            }
            this.f2433f = null;
        }
    }

    @Override // F4.F, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        kotlin.jvm.internal.q.g(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f2434g);
    }

    @Override // F4.F
    public String x() {
        return this.f2435h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V(Parcel source) {
        super(source);
        kotlin.jvm.internal.q.g(source, "source");
        this.f2435h = "web_view";
        this.f2436i = EnumC1420l.WEB_VIEW;
        this.f2434g = source.readString();
    }
}
