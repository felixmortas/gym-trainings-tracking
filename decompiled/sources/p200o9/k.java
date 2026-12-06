package p200o9;

import C.d;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1129q0;
import androidx.core.view.I;
import androidx.core.view.L0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.events.TouchesHelper;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import p135j9.b;
import p148k9.f;
import p161l9.e;
import p161l9.i;
import p161l9.l;
import p278u9.a;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends C1129q0.b implements I, o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactViewGroup f33443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f33444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ThemedReactContext f33445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f33446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f33447e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f33448f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private double f33449g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f33450h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f33451i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f33452j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f33453k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private n f33454l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private HashSet f33455m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f33456n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ViewTreeObserver.OnGlobalFocusChangeListener f33457o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g f33458p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ReactViewGroup eventPropagationView, View view, ThemedReactContext themedReactContext, l config) {
        super(config.b());
        q.g(eventPropagationView, "eventPropagationView");
        q.g(view, "view");
        q.g(config, "config");
        this.f33443a = eventPropagationView;
        this.f33444b = view;
        this.f33445c = themedReactContext;
        this.f33446d = config;
        this.f33447e = UIManagerHelper.getSurfaceId(eventPropagationView);
        this.f33448f = i(this, null, 1, null);
        this.f33449g = i(this, null, 1, null);
        this.f33453k = -1;
        this.f33455m = new HashSet();
        ViewTreeObserver.OnGlobalFocusChangeListener onGlobalFocusChangeListener = new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: o9.j
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view2, View view3) {
                k.g(this.f33442a, view2, view3);
            }
        };
        this.f33457o = onGlobalFocusChangeListener;
        if ((config.a() & config.d()) != 0) {
            throw new IllegalArgumentException("persistentInsetTypes and deferredInsetTypes can not contain any of  same WindowInsetsCompat.Type values");
        }
        this.f33458p = new g(view, eventPropagationView, themedReactContext);
        view.getViewTreeObserver().addOnGlobalFocusChangeListener(onGlobalFocusChangeListener);
    }

    private final void f() {
        n nVar = this.f33454l;
        if (nVar == null) {
            return;
        }
        this.f33454l = null;
        g gVar = this.f33458p;
        if (gVar != null) {
            gVar.l();
        }
        i.a(this.f33445c, this.f33443a.getId(), new f(this.f33447e, this.f33443a.getId(), f.f30846f.d(), nVar.b(), nVar.c(), nVar.a(), nVar.d()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(k kVar, View view, View view2) {
        if (view2 instanceof EditText) {
            kVar.f33453k = ((EditText) view2).getId();
            if (!kVar.f33450h || view == null) {
                return;
            }
            ThemedReactContext themedReactContext = kVar.f33445c;
            int id = kVar.f33443a.getId();
            int i10 = kVar.f33447e;
            int id2 = kVar.f33443a.getId();
            f.a aVar = f.f30846f;
            i.a(themedReactContext, id, new f(i10, id2, aVar.d(), kVar.f33448f, 1.0d, 0, kVar.f33453k));
            i.a(kVar.f33445c, kVar.f33443a.getId(), new f(kVar.f33447e, kVar.f33443a.getId(), aVar.a(), kVar.f33448f, 1.0d, 0, kVar.f33453k));
            i.b(kVar.f33445c, "KeyboardController::keyboardWillShow", kVar.j(kVar.f33448f));
            i.b(kVar.f33445c, "KeyboardController::keyboardDidShow", kVar.j(kVar.f33448f));
        }
    }

    private final double h(L0 l10) {
        d dVarF;
        d dVarF2;
        L0 l0G = AbstractC1099b0.G(this.f33444b);
        if (l10 == null) {
            l10 = l0G;
        }
        int i10 = 0;
        int i11 = (l10 == null || (dVarF2 = l10.f(L0.n.b())) == null) ? 0 : dVarF2.f903d;
        if (!this.f33446d.c() && l0G != null && (dVarF = l0G.f(L0.n.e())) != null) {
            i10 = dVarF.f903d;
        }
        return Ob.k.b(p161l9.f.a(i11 - i10), 0.0d);
    }

    static /* synthetic */ double i(k kVar, L0 l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = null;
        }
        return kVar.h(l10);
    }

    private final WritableMap j(double d10) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        q.f(writableMapCreateMap, "createMap(...)");
        writableMapCreateMap.putDouble("height", d10);
        writableMapCreateMap.putInt("duration", this.f33452j);
        writableMapCreateMap.putDouble("timestamp", System.currentTimeMillis());
        writableMapCreateMap.putInt(TouchesHelper.TARGET_KEY, this.f33453k);
        EditText editTextB = a.f36230a.b();
        writableMapCreateMap.putString("type", editTextB != null ? e.f(editTextB) : null);
        writableMapCreateMap.putString("appearance", i.c(this.f33445c));
        return writableMapCreateMap;
    }

    private final boolean l() {
        return this.f33452j == -1;
    }

    private final boolean m() {
        L0 l0G = AbstractC1099b0.G(this.f33444b);
        if (l0G != null) {
            return l0G.p(L0.n.b());
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(k kVar, C1129q0 c1129q0) {
        double dI = i(kVar, null, 1, null);
        kVar.f33450h = kVar.m();
        kVar.f33449g = dI;
        if (kVar.f33455m.contains(c1129q0)) {
            kVar.f33452j = 0;
            kVar.f33454l = null;
            kVar.f33455m.remove(c1129q0);
            return;
        }
        kVar.f();
        i.b(kVar.f33445c, "KeyboardController::" + (!kVar.f33450h ? "keyboardDidHide" : "keyboardDidShow"), kVar.j(dI));
        i.a(kVar.f33445c, kVar.f33443a.getId(), new f(kVar.f33447e, kVar.f33443a.getId(), f.f30846f.a(), dI, !kVar.f33450h ? 0.0d : 1.0d, kVar.f33452j, kVar.f33453k));
        kVar.f33452j = 0;
        i.d(kVar.f33445c, kVar.f33443a.getId());
    }

    private final void p(double d10) {
        this.f33452j = 0;
        g gVar = this.f33458p;
        if (gVar != null) {
            gVar.l();
        }
        i.b(this.f33445c, "KeyboardController::keyboardWillShow", j(d10));
        f.a aVar = f.f30846f;
        Iterator it = AbstractC2399p.n(aVar.d(), aVar.c(), aVar.a()).iterator();
        while (it.hasNext()) {
            i.a(this.f33445c, this.f33443a.getId(), new f(this.f33447e, this.f33443a.getId(), (f.a.EnumC0574a) it.next(), d10, 1.0d, 0, this.f33453k));
        }
        i.b(this.f33445c, "KeyboardController::keyboardDidShow", j(d10));
        i.d(this.f33445c, this.f33443a.getId());
        this.f33448f = d10;
    }

    public static /* synthetic */ void s(k kVar, Double d10, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d10 = null;
        }
        if ((i10 & 2) != 0) {
            bool = null;
        }
        kVar.r(d10, bool);
    }

    @Override // p200o9.o
    public void a(boolean z10) {
        this.f33456n = z10;
    }

    @Override // androidx.core.view.I
    public L0 b(View v10, L0 insets) {
        q.g(v10, "v");
        q.g(insets, "insets");
        double dI = i(this, null, 1, null);
        boolean z10 = this.f33450h && m();
        boolean z11 = this.f33451i || p174m9.a.f32262a.a();
        boolean z12 = z10 && !z11;
        boolean z13 = this.f33448f == dI;
        if (z12 && !z13 && !m.f33464b) {
            p213p9.a.b(p213p9.a.f34551a, m.f33463a, "onApplyWindowInsets: " + this.f33448f + " -> " + dI, null, 4, null);
            p(dI);
            return insets;
        }
        double dH = h(insets);
        if (this.f33449g != dH && !z11 && !n()) {
            p213p9.a.d(p213p9.a.f34551a, m.f33463a, "detected desynchronized state - force updating it: " + dH, null, 4, null);
            r(Double.valueOf(dH), Boolean.valueOf(dH > 0.0d));
        }
        return insets;
    }

    public final void e() {
        this.f33454l = null;
        this.f33444b.getViewTreeObserver().removeOnGlobalFocusChangeListener(this.f33457o);
        g gVar = this.f33458p;
        if (gVar != null) {
            gVar.f();
        }
    }

    public final g k() {
        return this.f33458p;
    }

    public boolean n() {
        return this.f33456n;
    }

    @Override // androidx.core.view.C1129q0.b
    public void onEnd(final C1129q0 animation) {
        q.g(animation, "animation");
        super.onEnd(animation);
        if (!l.a(animation) || n()) {
            return;
        }
        this.f33451i = false;
        this.f33452j = (int) animation.a();
        Runnable runnable = new Runnable() { // from class: o9.i
            @Override // java.lang.Runnable
            public final void run() {
                k.o(this.f33440a, animation);
            }
        };
        if (l()) {
            this.f33444b.postDelayed(runnable, b.f30538a.a());
        } else {
            runnable.run();
        }
    }

    @Override // androidx.core.view.C1129q0.b
    public void onPrepare(C1129q0 animation) {
        q.g(animation, "animation");
        super.onPrepare(animation);
        if (!l.a(animation) || n()) {
            return;
        }
        this.f33451i = true;
    }

    @Override // androidx.core.view.C1129q0.b
    public L0 onProgress(L0 insets, List runningAnimations) {
        Object next;
        q.g(insets, "insets");
        q.g(runningAnimations, "runningAnimations");
        Iterator it = runningAnimations.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            C1129q0 c1129q0 = (C1129q0) next;
            if (l.a(c1129q0) && !this.f33455m.contains(c1129q0)) {
                break;
            }
        }
        boolean z10 = next == null;
        if (!n() && !z10) {
            d dVarF = insets.f(this.f33446d.a());
            q.f(dVarF, "getInsets(...)");
            d dVarF2 = insets.f(this.f33446d.d());
            q.f(dVarF2, "getInsets(...)");
            if (this.f33446d.c()) {
                dVarF2 = d.f899e;
            }
            d dVarA = d.a(d.d(dVarF, dVarF2), d.f899e);
            q.f(dVarA, "let(...)");
            float f10 = dVarA.f903d - dVarA.f901b;
            double dA = p161l9.f.a(f10);
            double d10 = 0.0d;
            try {
                double dAbs = Math.abs(dA / this.f33448f);
                if (!Double.isNaN(dAbs) && !Double.isInfinite(dAbs)) {
                    d10 = dAbs;
                }
            } catch (ArithmeticException e10) {
                p213p9.a.d(p213p9.a.f34551a, m.f33463a, "Caught arithmetic exception during `progress` calculation: " + e10, null, 4, null);
            }
            double d11 = d10;
            p213p9.a aVar = p213p9.a.f34551a;
            String str = m.f33463a;
            p174m9.a aVar2 = p174m9.a.f32262a;
            p213p9.a.b(aVar, str, "DiffY: " + f10 + " " + dA + " " + d11 + " " + aVar2.a() + " " + this.f33453k, null, 4, null);
            f();
            if (this.f33451i) {
                i.a(this.f33445c, this.f33443a.getId(), new f(this.f33447e, this.f33443a.getId(), aVar2.a() ? f.f30846f.b() : f.f30846f.c(), dA, d11, this.f33452j, this.f33453k));
            }
        }
        return insets;
    }

    @Override // androidx.core.view.C1129q0.b
    public C1129q0.a onStart(C1129q0 animation, C1129q0.a bounds) {
        q.g(animation, "animation");
        q.g(bounds, "bounds");
        if (!l.a(animation) || n()) {
            return bounds;
        }
        this.f33454l = null;
        this.f33450h = m();
        this.f33452j = (int) animation.a();
        double dI = i(this, null, 1, null);
        boolean z10 = this.f33450h;
        if (z10) {
            this.f33448f = dI;
        }
        boolean z11 = (dI == 0.0d || this.f33449g == dI) ? false : true;
        boolean z12 = z10 && this.f33449g != 0.0d;
        if (z11 && z12 && m.f33464b) {
            p(dI);
            this.f33455m.add(animation);
            return bounds;
        }
        i.b(this.f33445c, "KeyboardController::" + (!this.f33450h ? "keyboardWillHide" : "keyboardWillShow"), j(dI));
        p213p9.a.b(p213p9.a.f34551a, m.f33463a, "HEIGHT:: " + dI + " TAG:: " + this.f33453k, null, 4, null);
        this.f33454l = new n(dI, this.f33450h ? 1.0d : 0.0d, this.f33452j, this.f33453k);
        C1129q0.a aVarOnStart = super.onStart(animation, bounds);
        q.f(aVarOnStart, "onStart(...)");
        return aVarOnStart;
    }

    public void q(boolean z10) {
        o.a.a(this, z10);
    }

    public final void r(Double d10, Boolean bool) {
        double dDoubleValue = d10 != null ? d10.doubleValue() : i(this, null, 1, null);
        boolean zBooleanValue = bool != null ? bool.booleanValue() : m();
        this.f33450h = zBooleanValue;
        this.f33449g = dDoubleValue;
        this.f33451i = false;
        this.f33452j = 0;
        this.f33454l = null;
        i.b(this.f33445c, "KeyboardController::" + (!zBooleanValue ? "keyboardDidHide" : "keyboardDidShow"), j(dDoubleValue));
        f.a aVar = f.f30846f;
        Iterator it = AbstractC2399p.n(aVar.d(), aVar.c(), aVar.a()).iterator();
        while (it.hasNext()) {
            i.a(this.f33445c, this.f33443a.getId(), new f(this.f33447e, this.f33443a.getId(), (f.a.EnumC0574a) it.next(), dDoubleValue, !this.f33450h ? 0.0d : 1.0d, this.f33452j, this.f33453k));
        }
    }
}
