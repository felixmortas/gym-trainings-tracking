package p252s9;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.core.view.K0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.IllegalViewOperationException;
import io.sentry.protocol.SentryThread;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p161l9.h;
import p161l9.k;
import p174m9.f;
import p278u9.c;
import p293vb.H;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f35701e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactApplicationContext f35702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final UIManager f35703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f35704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f35705d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g(ReactApplicationContext mReactContext) {
        q.g(mReactContext, "mReactContext");
        this.f35702a = mReactContext;
        this.f35703b = h.d(mReactContext);
        this.f35704c = new f();
        this.f35705d = h.e(mReactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(boolean z10, g gVar, final View view, Activity activity, final boolean z11) {
        if (Build.VERSION.SDK_INT >= 30 && !z10) {
            gVar.f35704c.x(view, new Function1() { // from class: s9.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g.i(view, z11, (K0) obj);
                }
            });
            return;
        }
        Object systemService = activity != null ? activity.getSystemService("input_method") : null;
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
        k(z11, view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H i(final View view, final boolean z10, K0 insetsController) {
        q.g(insetsController, "insetsController");
        insetsController.a(false);
        view.post(new Runnable() { // from class: s9.f
            @Override // java.lang.Runnable
            public final void run() {
                g.j(z10, view);
            }
        });
        return H.f36859a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(boolean z10, View view) {
        k(z10, view);
    }

    private static final void k(boolean z10, View view) {
        if (z10) {
            return;
        }
        view.clearFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p() {
        p278u9.a.f36230a.a();
    }

    private final void r(final int i10) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: s9.d
            @Override // java.lang.Runnable
            public final void run() {
                g.s(this.f35695a, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s(g gVar, int i10) {
        Activity currentActivity;
        Window window;
        if (h.e(gVar.f35702a) == i10 || (currentActivity = gVar.f35702a.getCurrentActivity()) == null || (window = currentActivity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v(g gVar, double d10, Promise promise) {
        View viewResolveView = null;
        try {
            UIManager uIManager = gVar.f35703b;
            if (uIManager != null) {
                viewResolveView = uIManager.resolveView((int) d10);
            }
        } catch (IllegalViewOperationException e10) {
            p213p9.a.f34551a.c(h.f35706a, "Could not resolve view for tag " + ((int) d10), e10);
        }
        if (viewResolveView == null) {
            promise.reject("E_VIEW_NOT_FOUND", "Could not find view for tag");
            return;
        }
        int[] iArrB = k.b(viewResolveView);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", p161l9.f.a(iArrB[0]));
        writableMapCreateMap.putDouble("y", p161l9.f.a(iArrB[1]));
        writableMapCreateMap.putDouble("width", p161l9.f.a(viewResolveView.getWidth()));
        writableMapCreateMap.putDouble("height", p161l9.f.a(viewResolveView.getHeight()));
        promise.resolve(writableMapCreateMap);
    }

    public final void g(final boolean z10, final boolean z11) {
        final Activity currentActivity = this.f35702a.getCurrentActivity();
        final EditText editTextB = p278u9.a.f36230a.b();
        if (editTextB != null) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: s9.a
                @Override // java.lang.Runnable
                public final void run() {
                    g.h(z11, this, editTextB, currentActivity, z10);
                }
            });
        }
    }

    public final Map l() {
        return L.m(w.a("keyboardBorderRadius", 0));
    }

    public final void n() {
        r(this.f35705d);
    }

    public final void o(String direction) {
        q.g(direction, "direction");
        if (q.b(direction, SentryThread.JsonKeys.CURRENT)) {
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: s9.c
                @Override // java.lang.Runnable
                public final void run() {
                    g.p();
                }
            });
            return;
        }
        EditText editTextB = p278u9.a.f36230a.b();
        if (editTextB != null) {
            c.f36233a.k(direction, editTextB);
        }
    }

    public final void q(int i10) {
        r(i10);
    }

    public final void u(final double d10, final Promise promise) {
        q.g(promise, "promise");
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: s9.b
            @Override // java.lang.Runnable
            public final void run() {
                g.v(this.f35692a, d10, promise);
            }
        });
    }

    public final void m() {
    }

    public final void t(boolean z10) {
    }
}
