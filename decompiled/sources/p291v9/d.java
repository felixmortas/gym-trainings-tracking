package p291v9;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1127p0;
import androidx.core.view.I;
import androidx.core.view.L0;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;
import p161l9.h;
import p161l9.j;
import p200o9.k;
import p200o9.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends ReactViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThemedReactContext f36804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f36805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f36806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f36807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ReactViewGroup f36809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f36810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private k f36811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final l f36812i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p239r9.d f36813j;

    /* synthetic */ class a extends AbstractC2192n implements Function0 {
        a(Object obj) {
            super(0, obj, d.class, "getKeyboardCallback", "getKeyboardCallback()Lcom/reactnativekeyboardcontroller/listeners/KeyboardAnimationCallback;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final k invoke() {
            return ((d) this.receiver).getKeyboardCallback();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ThemedReactContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.f36804a = reactContext;
        l lVar = new l(L0.n.g(), L0.n.b(), 1, this.f36806c);
        this.f36812i = lVar;
        this.f36813j = new p239r9.d(this, reactContext, lVar, new a(this));
        f.f36815a.b(this);
    }

    private final void e() {
        n();
        this.f36813j.e();
    }

    private final void f() {
        k();
        this.f36813j.d();
    }

    private final void g() {
        o();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k getKeyboardCallback() {
        return this.f36811h;
    }

    private final void h() {
        o();
        e();
    }

    private final void j() {
        o();
        p161l9.k.c(this);
    }

    private final void k() {
        k kVar = this.f36811h;
        if (kVar != null) {
            kVar.e();
        }
        final ReactViewGroup reactViewGroup = this.f36809f;
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: v9.c
            @Override // java.lang.Runnable
            public final void run() {
                d.l(reactViewGroup);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(ReactViewGroup reactViewGroup) {
        j.a(reactViewGroup);
    }

    private final void n() {
        if (this.f36804a.getCurrentActivity() == null) {
            p213p9.a.d(p213p9.a.f34551a, e.f36814a, "Can not setup keyboard animation listener, since `currentActivity` is null", null, 4, null);
            return;
        }
        this.f36809f = new ReactViewGroup(getContext());
        ViewGroup viewGroupA = h.a(this.f36804a);
        if (viewGroupA != null) {
            viewGroupA.addView(this.f36809f);
        }
        k kVar = new k(this, this, this.f36804a, this.f36812i);
        this.f36811h = kVar;
        ReactViewGroup reactViewGroup = this.f36809f;
        if (reactViewGroup != null) {
            AbstractC1099b0.I0(reactViewGroup, kVar);
            AbstractC1099b0.B0(reactViewGroup, this.f36811h);
            p161l9.k.c(reactViewGroup);
        }
    }

    private final void o() {
        View viewC = h.c(this.f36804a);
        if (viewC != null) {
            AbstractC1099b0.B0(viewC, new I() { // from class: v9.b
                @Override // androidx.core.view.I
                public final L0 b(View view, L0 l10) {
                    return d.p(this.f36802a, view, l10);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L0 p(d dVar, View v10, L0 insets) {
        q.g(v10, "v");
        q.g(insets, "insets");
        ViewGroup viewGroupA = h.a(dVar.f36804a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        boolean z10 = (dVar.f36808e || h.e(dVar.f36804a) != 16 || dVar.f36807d) ? false : true;
        C.d dVarF = insets.f(L0.n.e());
        q.f(dVarF, "getInsets(...)");
        C.d dVarF2 = insets.f(L0.n.g());
        q.f(dVarF2, "getInsets(...)");
        int iMax = !z10 ? 0 : insets.f(L0.n.b()).f903d;
        int i10 = dVarF.f900a;
        int i11 = dVar.f36805b ? 0 : dVarF2.f901b;
        int i12 = dVarF.f902c;
        if (!dVar.f36806c) {
            iMax = Math.max(dVarF.f903d, iMax);
        }
        layoutParams.setMargins(i10, i11, i12, iMax);
        if (viewGroupA != null) {
            viewGroupA.setLayoutParams(layoutParams);
        }
        return AbstractC1099b0.Z(v10, insets);
    }

    public final boolean getActive() {
        return this.f36808e;
    }

    public final k getCallback$react_native_keyboard_controller_release() {
        return this.f36811h;
    }

    public final ThemedReactContext getReactContext() {
        return this.f36804a;
    }

    public final void i(boolean z10) {
        if (!this.f36808e || this.f36805b == z10) {
            return;
        }
        this.f36805b = z10;
        j();
    }

    public final void m() {
        Window window;
        Activity currentActivity = this.f36804a.getCurrentActivity();
        if (currentActivity != null) {
            AbstractC1127p0.b(currentActivity.getWindow(), false);
        }
        Activity currentActivity2 = this.f36804a.getCurrentActivity();
        if (currentActivity2 == null || (window = currentActivity2.getWindow()) == null) {
            return;
        }
        window.clearFlags(1024);
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f36810g) {
            e();
        } else {
            this.f36810g = true;
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        q.g(newConfig, "newConfig");
        j();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f();
    }

    public final void setActive(boolean z10) {
        this.f36808e = z10;
        if (z10) {
            h();
        } else {
            g();
        }
    }

    public final void setCallback$react_native_keyboard_controller_release(k kVar) {
        this.f36811h = kVar;
    }

    public final void setNavigationBarTranslucent(boolean z10) {
        this.f36806c = z10;
        this.f36812i.e(z10);
    }

    public final void setPreserveEdgeToEdge(boolean z10) {
        this.f36807d = z10;
    }

    public final void setStatusBarTranslucent(boolean z10) {
        this.f36805b = z10;
    }
}
