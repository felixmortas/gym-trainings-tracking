package p286v4;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import com.facebook.C1512z;
import com.facebook.CustomTabMainActivity;
import com.facebook.FacebookActivity;
import com.facebook.M;
import com.facebook.r;
import io.sentry.protocol.Message;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import p070f.c;
import p070f.e;
import p293vb.H;

/* JADX INFO: renamed from: v4.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2307j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2307j f36613a = new C2307j();

    /* JADX INFO: renamed from: v4.j$a */
    public interface a {
        Bundle a();

        Bundle getParameters();
    }

    /* JADX INFO: renamed from: v4.j$b */
    public static final class b extends p084g.a {
        b() {
        }

        @Override // p084g.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Intent a(Context context, Intent input) {
            q.g(context, "context");
            q.g(input, "input");
            return input;
        }

        @Override // p084g.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Pair c(int i10, Intent intent) {
            Pair pairCreate = Pair.create(Integer.valueOf(i10), intent);
            q.f(pairCreate, "create(resultCode, intent)");
            return pairCreate;
        }
    }

    private C2307j() {
    }

    public static final boolean b(InterfaceC2305h feature) {
        q.g(feature, "feature");
        return c(feature).d() != -1;
    }

    public static final M.f c(InterfaceC2305h feature) {
        q.g(feature, "feature");
        String strN = M.n();
        String strB = feature.b();
        return M.w(strB, f36613a.d(strN, strB, feature));
    }

    private final int[] d(String str, String str2, InterfaceC2305h interfaceC2305h) {
        int[] iArrC;
        C2319w.b bVarA = C2319w.f36709H.a(str, str2, interfaceC2305h.name());
        return (bVarA == null || (iArrC = bVarA.c()) == null) ? new int[]{interfaceC2305h.a()} : iArrC;
    }

    public static final void e(C2298a appCall, Activity activity) {
        q.g(appCall, "appCall");
        q.g(activity, "activity");
        activity.startActivityForResult(appCall.e(), appCall.d());
        appCall.f();
    }

    public static final void f(C2298a appCall, e registry, r rVar) {
        q.g(appCall, "appCall");
        q.g(registry, "registry");
        Intent intentE = appCall.e();
        if (intentE == null) {
            return;
        }
        n(registry, rVar, intentE, appCall.d());
        appCall.f();
    }

    public static final void g(C2298a appCall, B fragmentWrapper) {
        q.g(appCall, "appCall");
        q.g(fragmentWrapper, "fragmentWrapper");
        fragmentWrapper.d(appCall.e(), appCall.d());
        appCall.f();
    }

    public static final void h(C2298a appCall) {
        q.g(appCall, "appCall");
        l(appCall, new C1512z("Unable to show the provided content via the web or the installed version of the Facebook app. Some dialogs are only supported starting API 14."));
    }

    public static final void i(C2298a appCall, String str, Bundle bundle) {
        q.g(appCall, "appCall");
        Z.e(M.m(), C2304g.b());
        Z.h(M.m());
        Intent intent = new Intent(M.m(), (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f19234d, str);
        intent.putExtra(CustomTabMainActivity.f19235e, bundle);
        intent.putExtra(CustomTabMainActivity.f19236f, C2304g.a());
        M.F(intent, appCall.c().toString(), str, M.z(), null);
        appCall.g(intent);
    }

    public static final void j(C2298a appCall, C1512z c1512z) {
        q.g(appCall, "appCall");
        if (c1512z == null) {
            return;
        }
        Z.f(M.m());
        Intent intent = new Intent();
        intent.setClass(M.m(), FacebookActivity.class);
        intent.setAction("PassThrough");
        M.F(intent, appCall.c().toString(), null, M.z(), M.j(c1512z));
        appCall.g(intent);
    }

    public static final void k(C2298a appCall, a parameterProvider, InterfaceC2305h feature) {
        q.g(appCall, "appCall");
        q.g(parameterProvider, "parameterProvider");
        q.g(feature, "feature");
        Context contextM = M.m();
        String strB = feature.b();
        M.f fVarC = c(feature);
        int iD = fVarC.d();
        if (iD == -1) {
            throw new C1512z("Cannot present this dialog. This likely means that the Facebook app is not installed.");
        }
        Bundle parameters = M.E(iD) ? parameterProvider.getParameters() : parameterProvider.a();
        if (parameters == null) {
            parameters = new Bundle();
        }
        Intent intentN = M.n(contextM, appCall.c().toString(), strB, fVarC, parameters);
        if (intentN == null) {
            throw new C1512z("Unable to create Intent; this likely means theFacebook app is not installed.");
        }
        appCall.g(intentN);
    }

    public static final void l(C2298a appCall, C1512z c1512z) {
        q.g(appCall, "appCall");
        j(appCall, c1512z);
    }

    public static final void m(C2298a appCall, String str, Bundle bundle) {
        q.g(appCall, "appCall");
        Z.f(M.m());
        Z.h(M.m());
        Bundle bundle2 = new Bundle();
        bundle2.putString("action", str);
        bundle2.putBundle(Message.JsonKeys.PARAMS, bundle);
        Intent intent = new Intent();
        M.F(intent, appCall.c().toString(), str, M.z(), bundle2);
        intent.setClass(M.m(), FacebookActivity.class);
        intent.setAction("FacebookDialogFragment");
        appCall.g(intent);
    }

    public static final void n(e registry, final r rVar, Intent intent, final int i10) {
        q.g(registry, "registry");
        q.g(intent, "intent");
        final J j10 = new J();
        c cVarM = registry.m("facebook-dialog-request-" + i10, new b(), new p070f.b() { // from class: v4.i
            @Override // p070f.b
            public final void a(Object obj) {
                C2307j.o(rVar, i10, j10, (Pair) obj);
            }
        });
        j10.f30994a = cVarM;
        if (cVarM != null) {
            cVarM.b(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(r rVar, int i10, J launcher, Pair pair) {
        q.g(launcher, "$launcher");
        if (rVar == null) {
            rVar = new C2302e();
        }
        Object obj = pair.first;
        q.f(obj, "result.first");
        rVar.a(i10, ((Number) obj).intValue(), (Intent) pair.second);
        c cVar = (c) launcher.f30994a;
        if (cVar != null) {
            synchronized (cVar) {
                cVar.d();
                launcher.f30994a = null;
                H h10 = H.f36859a;
            }
        }
    }
}
