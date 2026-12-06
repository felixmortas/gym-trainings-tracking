package F4;

import android.app.Activity;
import android.app.Fragment;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.facebook.C1378a;
import com.facebook.C1422n;
import com.facebook.C1498s;
import com.facebook.C1512z;
import com.facebook.FacebookActivity;
import com.facebook.InterfaceC1508v;
import com.facebook.a0;
import io.sentry.SentryBaseEvent;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p286v4.C2302e;
import p286v4.C2304g;
import p286v4.Y;
import p286v4.Z;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public class E {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final b f2312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Set f2313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f2314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static volatile E f2315m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SharedPreferences f2318c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2321f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f2323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2324i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumC0766u f2316a = EnumC0766u.NATIVE_WITH_FALLBACK;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EnumC0751e f2317b = EnumC0751e.FRIENDS;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2319d = "rerequest";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private H f2322g = H.FACEBOOK;

    private static final class a implements T {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Activity f2325a;

        public a(Activity activity) {
            kotlin.jvm.internal.q.g(activity, "activity");
            this.f2325a = activity;
        }

        @Override // F4.T
        public Activity a() {
            return this.f2325a;
        }

        @Override // F4.T
        public void startActivityForResult(Intent intent, int i10) {
            kotlin.jvm.internal.q.g(intent, "intent");
            a().startActivityForResult(intent, i10);
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Set d() {
            return p306wb.U.i("ads_management", "create_event", "rsvp_event");
        }

        public final G b(C0767v.e request, C1378a newToken, C1422n c1422n) {
            kotlin.jvm.internal.q.g(request, "request");
            kotlin.jvm.internal.q.g(newToken, "newToken");
            Set setI = request.I();
            Set setI0 = AbstractC2399p.I0(AbstractC2399p.Z(newToken.C()));
            if (request.O()) {
                setI0.retainAll(setI);
            }
            Set setI1 = AbstractC2399p.I0(AbstractC2399p.Z(setI));
            setI1.removeAll(setI0);
            return new G(newToken, c1422n, setI0, setI1);
        }

        public E c() {
            if (E.f2315m == null) {
                synchronized (this) {
                    E.f2315m = new E();
                    p293vb.H h10 = p293vb.H.f36859a;
                }
            }
            E e10 = E.f2315m;
            if (e10 != null) {
                return e10;
            }
            kotlin.jvm.internal.q.v("instance");
            return null;
        }

        public final boolean e(String str) {
            return str != null && (Rb.m.I(str, "publish", false, 2, null) || Rb.m.I(str, "manage", false, 2, null) || E.f2313k.contains(str));
        }

        private b() {
        }
    }

    public final class c extends p084g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private com.facebook.r f2326a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2327b;

        public c(com.facebook.r rVar, String str) {
            this.f2326a = rVar;
            this.f2327b = str;
        }

        @Override // p084g.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, Collection permissions) {
            kotlin.jvm.internal.q.g(context, "context");
            kotlin.jvm.internal.q.g(permissions, "permissions");
            C0767v.e eVarJ = E.this.j(new w(permissions, null, 2, null));
            String str = this.f2327b;
            if (str != null) {
                eVarJ.Q(str);
            }
            E.this.y(context, eVarJ);
            Intent intentN = E.this.n(eVarJ);
            if (E.this.E(intentN)) {
                return intentN;
            }
            C1512z c1512z = new C1512z("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
            E.this.q(context, C0767v.f.a.ERROR, null, c1512z, false, eVarJ);
            throw c1512z;
        }

        @Override // p084g.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public com.facebook.r.a c(int i10, Intent intent) {
            E.A(E.this, i10, intent, null, 4, null);
            int iB = C2302e.c.Login.b();
            com.facebook.r rVar = this.f2326a;
            if (rVar != null) {
                rVar.a(iB, i10, intent);
            }
            return new com.facebook.r.a(iB, i10, intent);
        }

        public final void f(com.facebook.r rVar) {
            this.f2326a = rVar;
        }
    }

    private static final class d implements T {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p286v4.B f2329a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Activity f2330b;

        public d(p286v4.B fragment) {
            kotlin.jvm.internal.q.g(fragment, "fragment");
            this.f2329a = fragment;
            this.f2330b = fragment.a();
        }

        @Override // F4.T
        public Activity a() {
            return this.f2330b;
        }

        @Override // F4.T
        public void startActivityForResult(Intent intent, int i10) {
            kotlin.jvm.internal.q.g(intent, "intent");
            this.f2329a.d(intent, i10);
        }
    }

    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f2331a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static B f2332b;

        private e() {
        }

        /* JADX WARN: Code duplicated, block: B:12:0x000f A[Catch: all -> 0x0008, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x000f, B:14:0x0013, B:15:0x001e), top: B:20:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:14:0x0013 A[Catch: all -> 0x0008, TryCatch #0 {, blocks: (B:4:0x0003, B:12:0x000f, B:14:0x0013, B:15:0x001e), top: B:20:0x0003 }] */
        /* JADX WARN: Code duplicated, block: B:9:0x000c A[DONT_GENERATE] */
        /* JADX WARN: Instruction removed from duplicated block: B:9:0x000c, please report this as an issue */
        public final synchronized B a(Context context) {
            if (context != null) {
                if (context == null) {
                    return null;
                }
                if (f2332b == null) {
                    f2332b = new B(context, com.facebook.M.n());
                }
                return f2332b;
            }
            context = com.facebook.M.m();
            if (context == null) {
                return null;
            }
            if (f2332b == null) {
                f2332b = new B(context, com.facebook.M.n());
            }
            return f2332b;
            throw th;
        }
    }

    static {
        b bVar = new b(null);
        f2312j = bVar;
        f2313k = bVar.d();
        String string = E.class.toString();
        kotlin.jvm.internal.q.f(string, "LoginManager::class.java.toString()");
        f2314l = string;
    }

    public E() {
        Z.o();
        SharedPreferences sharedPreferences = com.facebook.M.m().getSharedPreferences("com.facebook.loginManager", 0);
        kotlin.jvm.internal.q.f(sharedPreferences, "getApplicationContext().…ER, Context.MODE_PRIVATE)");
        this.f2318c = sharedPreferences;
        if (!com.facebook.M.f19268s || C2304g.a() == null) {
            return;
        }
        p216q.b.a(com.facebook.M.m(), "com.android.chrome", new C0750d());
        p216q.b.b(com.facebook.M.m(), com.facebook.M.m().getPackageName());
    }

    public static /* synthetic */ boolean A(E e10, int i10, Intent intent, InterfaceC1508v interfaceC1508v, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onActivityResult");
        }
        if ((i11 & 4) != 0) {
            interfaceC1508v = null;
        }
        return e10.z(i10, intent, interfaceC1508v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean D(E this$0, InterfaceC1508v interfaceC1508v, int i10, Intent intent) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        return this$0.z(i10, intent, interfaceC1508v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean E(Intent intent) {
        return com.facebook.M.m().getPackageManager().resolveActivity(intent, 0) != null;
    }

    private final void H(boolean z10) {
        SharedPreferences.Editor editorEdit = this.f2318c.edit();
        editorEdit.putBoolean("express_login_allowed", z10);
        editorEdit.apply();
    }

    private final void O(T t10, C0767v.e eVar) {
        y(t10.a(), eVar);
        Y.l0(f2314l, "auth_logger_id: " + eVar.o());
        C2302e.f36580b.c(C2302e.c.Login.b(), new C2302e.a() { // from class: F4.D
            @Override // p286v4.C2302e.a
            public final boolean a(int i10, Intent intent) {
                return E.P(this.f2311a, i10, intent);
            }
        });
        if (Q(t10, eVar)) {
            return;
        }
        C1512z c1512z = new C1512z("Log in attempt failed: FacebookActivity could not be started. Please make sure you added FacebookActivity to the AndroidManifest.");
        q(t10.a(), C0767v.f.a.ERROR, null, c1512z, false, eVar);
        throw c1512z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean P(E this$0, int i10, Intent intent) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        return A(this$0, i10, intent, null, 4, null);
    }

    private final boolean Q(T t10, C0767v.e eVar) {
        Intent intentN = n(eVar);
        if (!E(intentN)) {
            return false;
        }
        try {
            t10.startActivityForResult(intentN, C0767v.f2546m.b());
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    private final void l(C1378a c1378a, C1422n c1422n, C0767v.e eVar, C1512z c1512z, boolean z10, InterfaceC1508v interfaceC1508v) {
        if (c1378a != null) {
            C1378a.f19351l.i(c1378a);
            a0.f19368h.a();
        }
        if (c1422n != null) {
            C1422n.f20132f.a(c1422n);
        }
        if (interfaceC1508v != null) {
            G gB = (c1378a == null || eVar == null) ? null : f2312j.b(eVar, c1378a, c1422n);
            if (z10 || (gB != null && gB.c().isEmpty())) {
                interfaceC1508v.a();
                return;
            }
            if (c1512z != null) {
                interfaceC1508v.b(c1512z);
            } else {
                if (c1378a == null || gB == null) {
                    return;
                }
                H(true);
                interfaceC1508v.onSuccess(gB);
            }
        }
    }

    public static E o() {
        return f2312j.c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(Context context, C0767v.f.a aVar, Map map, Exception exc, boolean z10, C0767v.e eVar) {
        B bA = e.f2331a.a(context);
        if (bA == null) {
            return;
        }
        if (eVar == null) {
            B.l(bA, "fb_mobile_login_complete", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.", null, 4, null);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("try_login_activity", z10 ? "1" : "0");
        map2.put("from_sso", "false");
        bA.g(eVar.o(), map2, aVar, map, exc, eVar.M() ? "foa_mobile_login_complete" : "fb_mobile_login_complete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(Context context, C0767v.e eVar) {
        B bA = e.f2331a.a(context);
        if (bA == null || eVar == null) {
            return;
        }
        bA.j(eVar, eVar.M() ? "foa_mobile_login_start" : "fb_mobile_login_start");
    }

    public final void B(Activity activity) {
        kotlin.jvm.internal.q.g(activity, "activity");
        O(new a(activity), k());
    }

    public final void C(com.facebook.r rVar, final InterfaceC1508v interfaceC1508v) {
        if (!(rVar instanceof C2302e)) {
            throw new C1512z("Unexpected CallbackManager, please use the provided Factory.");
        }
        ((C2302e) rVar).c(C2302e.c.Login.b(), new C2302e.a() { // from class: F4.C
            @Override // p286v4.C2302e.a
            public final boolean a(int i10, Intent intent) {
                return E.D(this.f2309a, interfaceC1508v, i10, intent);
            }
        });
    }

    public final E F(String authType) {
        kotlin.jvm.internal.q.g(authType, "authType");
        this.f2319d = authType;
        return this;
    }

    public final E G(EnumC0751e defaultAudience) {
        kotlin.jvm.internal.q.g(defaultAudience, "defaultAudience");
        this.f2317b = defaultAudience;
        return this;
    }

    public final E I(boolean z10) {
        this.f2323h = z10;
        return this;
    }

    public final E J(EnumC0766u loginBehavior) {
        kotlin.jvm.internal.q.g(loginBehavior, "loginBehavior");
        this.f2316a = loginBehavior;
        return this;
    }

    public final E K(H targetApp) {
        kotlin.jvm.internal.q.g(targetApp, "targetApp");
        this.f2322g = targetApp;
        return this;
    }

    public final E L(String str) {
        this.f2320e = str;
        return this;
    }

    public final E M(boolean z10) {
        this.f2321f = z10;
        return this;
    }

    public final E N(boolean z10) {
        this.f2324i = z10;
        return this;
    }

    public final c i(com.facebook.r rVar, String str) {
        return new c(rVar, str);
    }

    protected C0767v.e j(w loginConfig) {
        String strA;
        kotlin.jvm.internal.q.g(loginConfig, "loginConfig");
        EnumC0747a enumC0747a = EnumC0747a.S256;
        try {
            strA = L.b(loginConfig.a(), enumC0747a);
        } catch (C1512z unused) {
            enumC0747a = EnumC0747a.PLAIN;
            strA = loginConfig.a();
        }
        EnumC0747a enumC0747a2 = enumC0747a;
        String str = strA;
        EnumC0766u enumC0766u = this.f2316a;
        Set setJ0 = AbstractC2399p.J0(loginConfig.c());
        EnumC0751e enumC0751e = this.f2317b;
        String str2 = this.f2319d;
        String strN = com.facebook.M.n();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.q.f(string, "randomUUID().toString()");
        C0767v.e eVar = new C0767v.e(enumC0766u, setJ0, enumC0751e, str2, strN, string, this.f2322g, loginConfig.b(), loginConfig.a(), str, enumC0747a2, com.facebook.M.D(), com.facebook.M.A());
        eVar.U(C1378a.f19351l.g());
        eVar.S(this.f2320e);
        eVar.V(this.f2321f);
        eVar.R(this.f2323h);
        eVar.W(this.f2324i);
        AbstractC0761o.a aVar = AbstractC0761o.f2517a;
        String strA2 = aVar.a();
        if (strA2 != null) {
            eVar.P(strA2);
            aVar.b(null);
        }
        return eVar;
    }

    protected C0767v.e k() {
        EnumC0766u enumC0766u = EnumC0766u.DIALOG_ONLY;
        HashSet hashSet = new HashSet();
        EnumC0751e enumC0751e = this.f2317b;
        String strN = com.facebook.M.n();
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.q.f(string, "randomUUID().toString()");
        C0767v.e eVar = new C0767v.e(enumC0766u, hashSet, enumC0751e, "reauthorize", strN, string, this.f2322g, null, null, null, null, com.facebook.M.D().toString(), com.facebook.M.A(), 1920, null);
        eVar.R(this.f2323h);
        eVar.W(this.f2324i);
        return eVar;
    }

    public final EnumC0751e m() {
        return this.f2317b;
    }

    protected Intent n(C0767v.e request) {
        kotlin.jvm.internal.q.g(request, "request");
        Intent intent = new Intent();
        intent.setClass(com.facebook.M.m(), FacebookActivity.class);
        intent.setAction(request.E().toString());
        Bundle bundle = new Bundle();
        bundle.putParcelable(SentryBaseEvent.JsonKeys.REQUEST, request);
        intent.putExtra("com.facebook.LoginFragment:Request", bundle);
        return intent;
    }

    public final EnumC0766u p() {
        return this.f2316a;
    }

    public final void r(Activity activity, w loginConfig) {
        kotlin.jvm.internal.q.g(activity, "activity");
        kotlin.jvm.internal.q.g(loginConfig, "loginConfig");
        if (activity instanceof p070f.f) {
            Log.w(f2314l, "You're calling logging in Facebook with an activity supports androidx activity result APIs. Please follow our document to upgrade to new APIs to avoid overriding onActivityResult().");
        }
        O(new a(activity), j(loginConfig));
    }

    public final void s(Activity activity, Collection collection) {
        kotlin.jvm.internal.q.g(activity, "activity");
        r(activity, new w(collection, null, 2, null));
    }

    public final void t(Activity activity, Collection collection, String str) {
        kotlin.jvm.internal.q.g(activity, "activity");
        C0767v.e eVarJ = j(new w(collection, null, 2, null));
        if (str != null) {
            eVarJ.Q(str);
        }
        O(new a(activity), eVarJ);
    }

    public final void u(Fragment fragment, Collection collection, String str) {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        w(new p286v4.B(fragment), collection, str);
    }

    public final void v(androidx.fragment.app.Fragment fragment, Collection collection, String str) {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        w(new p286v4.B(fragment), collection, str);
    }

    public final void w(p286v4.B fragment, Collection collection, String str) {
        kotlin.jvm.internal.q.g(fragment, "fragment");
        C0767v.e eVarJ = j(new w(collection, null, 2, null));
        if (str != null) {
            eVarJ.Q(str);
        }
        O(new d(fragment), eVarJ);
    }

    public void x() {
        C1378a.f19351l.i(null);
        C1422n.f20132f.a(null);
        a0.f19368h.c(null);
        H(false);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    public boolean z(int i10, Intent intent, InterfaceC1508v interfaceC1508v) {
        C0767v.f.a aVar;
        boolean z10;
        C1378a c1378a;
        C1422n c1422n;
        Map map;
        C0767v.e eVar;
        C1422n c1422n2;
        C0767v.f.a aVar2 = C0767v.f.a.ERROR;
        C1512z c1512z = null;
        boolean z11 = false;
        if (intent != null) {
            intent.setExtrasClassLoader(C0767v.f.class.getClassLoader());
            C0767v.f fVar = (C0767v.f) intent.getParcelableExtra("com.facebook.LoginFragment:Result");
            if (fVar != null) {
                C0767v.e eVar2 = fVar.f2589f;
                C0767v.f.a aVar3 = fVar.f2584a;
                if (i10 != -1) {
                    z11 = i10 == 0;
                    c1378a = null;
                    c1422n2 = null;
                } else if (aVar3 == C0767v.f.a.SUCCESS) {
                    c1378a = fVar.f2585b;
                    c1422n2 = fVar.f2586c;
                } else {
                    c1422n2 = null;
                    c1512z = new C1498s(fVar.f2587d);
                    c1378a = null;
                }
                map = fVar.f2590g;
                eVar = eVar2;
                z10 = z11;
                c1422n = c1422n2;
                aVar = aVar3;
            } else {
                aVar = aVar2;
                c1378a = null;
                c1422n = null;
                map = null;
                eVar = null;
                z10 = false;
            }
        } else if (i10 == 0) {
            aVar = C0767v.f.a.CANCEL;
            z10 = true;
            c1378a = null;
            c1422n = null;
            map = null;
            eVar = null;
        } else {
            aVar = aVar2;
            c1378a = null;
            c1422n = null;
            map = null;
            eVar = null;
            z10 = false;
        }
        if (c1512z == null && c1378a == null && !z10) {
            c1512z = new C1512z("Unexpected call to LoginManager.onActivityResult");
        }
        C1512z c1512z2 = c1512z;
        q(null, aVar, map, c1512z2, true, eVar);
        l(c1378a, c1422n, eVar, c1512z2, z10, interfaceC1508v);
        return true;
    }
}
