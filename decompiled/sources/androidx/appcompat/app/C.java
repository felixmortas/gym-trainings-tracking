package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1123n0;
import androidx.core.view.C1119l0;
import androidx.core.view.InterfaceC1121m0;
import androidx.core.view.InterfaceC1125o0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class C extends AbstractC1068a implements ActionBarOverlayLayout.d {

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private static final Interpolator f10734D = new AccelerateInterpolator();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final Interpolator f10735E = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Context f10739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f10740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Activity f10741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ActionBarOverlayLayout f10742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ActionBarContainer f10743e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    I f10744f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    ActionBarContextView f10745g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    View f10746h;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f10749k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    d f10750l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    androidx.appcompat.view.b f10751m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    androidx.appcompat.view.b.a f10752n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f10753o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f10755q;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    boolean f10758t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    boolean f10759u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f10760v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    androidx.appcompat.view.h f10762x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f10763y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f10764z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList f10747i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f10748j = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ArrayList f10754p = new ArrayList();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f10756r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    boolean f10757s = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f10761w = true;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    final InterfaceC1121m0 f10736A = new a();

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    final InterfaceC1121m0 f10737B = new b();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final InterfaceC1125o0 f10738C = new c();

    class a extends AbstractC1123n0 {
        a() {
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void b(View view) {
            View view2;
            C c10 = C.this;
            if (c10.f10757s && (view2 = c10.f10746h) != null) {
                view2.setTranslationY(0.0f);
                C.this.f10743e.setTranslationY(0.0f);
            }
            C.this.f10743e.setVisibility(8);
            C.this.f10743e.setTransitioning(false);
            C c11 = C.this;
            c11.f10762x = null;
            c11.B();
            ActionBarOverlayLayout actionBarOverlayLayout = C.this.f10742d;
            if (actionBarOverlayLayout != null) {
                AbstractC1099b0.k0(actionBarOverlayLayout);
            }
        }
    }

    class b extends AbstractC1123n0 {
        b() {
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void b(View view) {
            C c10 = C.this;
            c10.f10762x = null;
            c10.f10743e.requestLayout();
        }
    }

    class c implements InterfaceC1125o0 {
        c() {
        }

        @Override // androidx.core.view.InterfaceC1125o0
        public void a(View view) {
            ((View) C.this.f10743e.getParent()).invalidate();
        }
    }

    public class d extends androidx.appcompat.view.b implements androidx.appcompat.view.menu.g.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Context f10768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final androidx.appcompat.view.menu.g f10769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.appcompat.view.b.a f10770e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private WeakReference f10771f;

        public d(Context context, androidx.appcompat.view.b.a aVar) {
            this.f10768c = context;
            this.f10770e = aVar;
            androidx.appcompat.view.menu.g gVarS = new androidx.appcompat.view.menu.g(context).S(1);
            this.f10769d = gVarS;
            gVarS.R(this);
        }

        @Override // androidx.appcompat.view.menu.g.a
        public boolean a(androidx.appcompat.view.menu.g gVar, MenuItem menuItem) {
            androidx.appcompat.view.b.a aVar = this.f10770e;
            if (aVar != null) {
                return aVar.c(this, menuItem);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.g.a
        public void b(androidx.appcompat.view.menu.g gVar) {
            if (this.f10770e == null) {
                return;
            }
            k();
            C.this.f10745g.l();
        }

        @Override // androidx.appcompat.view.b
        public void c() {
            C c10 = C.this;
            if (c10.f10750l != this) {
                return;
            }
            if (C.A(c10.f10758t, c10.f10759u, false)) {
                this.f10770e.a(this);
            } else {
                C c11 = C.this;
                c11.f10751m = this;
                c11.f10752n = this.f10770e;
            }
            this.f10770e = null;
            C.this.z(false);
            C.this.f10745g.g();
            C c12 = C.this;
            c12.f10742d.setHideOnContentScrollEnabled(c12.f10764z);
            C.this.f10750l = null;
        }

        @Override // androidx.appcompat.view.b
        public View d() {
            WeakReference weakReference = this.f10771f;
            if (weakReference != null) {
                return (View) weakReference.get();
            }
            return null;
        }

        @Override // androidx.appcompat.view.b
        public Menu e() {
            return this.f10769d;
        }

        @Override // androidx.appcompat.view.b
        public MenuInflater f() {
            return new androidx.appcompat.view.g(this.f10768c);
        }

        @Override // androidx.appcompat.view.b
        public CharSequence g() {
            return C.this.f10745g.getSubtitle();
        }

        @Override // androidx.appcompat.view.b
        public CharSequence i() {
            return C.this.f10745g.getTitle();
        }

        @Override // androidx.appcompat.view.b
        public void k() {
            if (C.this.f10750l != this) {
                return;
            }
            this.f10769d.d0();
            try {
                this.f10770e.d(this, this.f10769d);
            } finally {
                this.f10769d.c0();
            }
        }

        @Override // androidx.appcompat.view.b
        public boolean l() {
            return C.this.f10745g.j();
        }

        @Override // androidx.appcompat.view.b
        public void m(View view) {
            C.this.f10745g.setCustomView(view);
            this.f10771f = new WeakReference(view);
        }

        @Override // androidx.appcompat.view.b
        public void n(int i10) {
            o(C.this.f10739a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void o(CharSequence charSequence) {
            C.this.f10745g.setSubtitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void q(int i10) {
            r(C.this.f10739a.getResources().getString(i10));
        }

        @Override // androidx.appcompat.view.b
        public void r(CharSequence charSequence) {
            C.this.f10745g.setTitle(charSequence);
        }

        @Override // androidx.appcompat.view.b
        public void s(boolean z10) {
            super.s(z10);
            C.this.f10745g.setTitleOptional(z10);
        }

        public boolean t() {
            this.f10769d.d0();
            try {
                return this.f10770e.b(this, this.f10769d);
            } finally {
                this.f10769d.c0();
            }
        }
    }

    public C(Activity activity, boolean z10) {
        this.f10741c = activity;
        View decorView = activity.getWindow().getDecorView();
        H(decorView);
        if (z10) {
            return;
        }
        this.f10746h = decorView.findViewById(R.id.content);
    }

    static boolean A(boolean z10, boolean z11, boolean z12) {
        if (z12) {
            return true;
        }
        return (z10 || z11) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private I E(View view) {
        if (view instanceof I) {
            return (I) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Can't make a decor toolbar out of ");
        sb2.append(view != 0 ? view.getClass().getSimpleName() : "null");
        throw new IllegalStateException(sb2.toString());
    }

    private void G() {
        if (this.f10760v) {
            this.f10760v = false;
            ActionBarOverlayLayout actionBarOverlayLayout = this.f10742d;
            if (actionBarOverlayLayout != null) {
                actionBarOverlayLayout.setShowingForActionMode(false);
            }
            P(false);
        }
    }

    private void H(View view) {
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(p098h.f.f28978q);
        this.f10742d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        this.f10744f = E(view.findViewById(p098h.f.f28962a));
        this.f10745g = (ActionBarContextView) view.findViewById(p098h.f.f28968g);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(p098h.f.f28964c);
        this.f10743e = actionBarContainer;
        I i10 = this.f10744f;
        if (i10 == null || this.f10745g == null || actionBarContainer == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " can only be used with a compatible window decor layout");
        }
        this.f10739a = i10.getContext();
        boolean z10 = (this.f10744f.v() & 4) != 0;
        if (z10) {
            this.f10749k = true;
        }
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(this.f10739a);
        M(aVarB.a() || z10);
        K(aVarB.e());
        TypedArray typedArrayObtainStyledAttributes = this.f10739a.obtainStyledAttributes(null, p098h.j.f29148a, p098h.a.f28854c, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(p098h.j.f29198k, false)) {
            L(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(p098h.j.f29188i, 0);
        if (dimensionPixelSize != 0) {
            J(dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void K(boolean z10) {
        this.f10755q = z10;
        if (z10) {
            this.f10743e.setTabContainer(null);
            this.f10744f.r(null);
        } else {
            this.f10744f.r(null);
            this.f10743e.setTabContainer(null);
        }
        boolean z11 = false;
        boolean z12 = F() == 2;
        this.f10744f.p(!this.f10755q && z12);
        ActionBarOverlayLayout actionBarOverlayLayout = this.f10742d;
        if (!this.f10755q && z12) {
            z11 = true;
        }
        actionBarOverlayLayout.setHasNonEmbeddedTabs(z11);
    }

    private boolean N() {
        return AbstractC1099b0.S(this.f10743e);
    }

    private void O() {
        if (this.f10760v) {
            return;
        }
        this.f10760v = true;
        ActionBarOverlayLayout actionBarOverlayLayout = this.f10742d;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setShowingForActionMode(true);
        }
        P(false);
    }

    private void P(boolean z10) {
        if (A(this.f10758t, this.f10759u, this.f10760v)) {
            if (this.f10761w) {
                return;
            }
            this.f10761w = true;
            D(z10);
            return;
        }
        if (this.f10761w) {
            this.f10761w = false;
            C(z10);
        }
    }

    void B() {
        androidx.appcompat.view.b.a aVar = this.f10752n;
        if (aVar != null) {
            aVar.a(this.f10751m);
            this.f10751m = null;
            this.f10752n = null;
        }
    }

    public void C(boolean z10) {
        View view;
        androidx.appcompat.view.h hVar = this.f10762x;
        if (hVar != null) {
            hVar.a();
        }
        if (this.f10756r != 0 || (!this.f10763y && !z10)) {
            this.f10736A.b(null);
            return;
        }
        this.f10743e.setAlpha(1.0f);
        this.f10743e.setTransitioning(true);
        androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
        float f10 = -this.f10743e.getHeight();
        if (z10) {
            int[] iArr = {0, 0};
            this.f10743e.getLocationInWindow(iArr);
            f10 -= iArr[1];
        }
        C1119l0 c1119l0L = AbstractC1099b0.e(this.f10743e).l(f10);
        c1119l0L.j(this.f10738C);
        hVar2.c(c1119l0L);
        if (this.f10757s && (view = this.f10746h) != null) {
            hVar2.c(AbstractC1099b0.e(view).l(f10));
        }
        hVar2.f(f10734D);
        hVar2.e(250L);
        hVar2.g(this.f10736A);
        this.f10762x = hVar2;
        hVar2.h();
    }

    public void D(boolean z10) {
        View view;
        View view2;
        androidx.appcompat.view.h hVar = this.f10762x;
        if (hVar != null) {
            hVar.a();
        }
        this.f10743e.setVisibility(0);
        if (this.f10756r == 0 && (this.f10763y || z10)) {
            this.f10743e.setTranslationY(0.0f);
            float f10 = -this.f10743e.getHeight();
            if (z10) {
                int[] iArr = {0, 0};
                this.f10743e.getLocationInWindow(iArr);
                f10 -= iArr[1];
            }
            this.f10743e.setTranslationY(f10);
            androidx.appcompat.view.h hVar2 = new androidx.appcompat.view.h();
            C1119l0 c1119l0L = AbstractC1099b0.e(this.f10743e).l(0.0f);
            c1119l0L.j(this.f10738C);
            hVar2.c(c1119l0L);
            if (this.f10757s && (view2 = this.f10746h) != null) {
                view2.setTranslationY(f10);
                hVar2.c(AbstractC1099b0.e(this.f10746h).l(0.0f));
            }
            hVar2.f(f10735E);
            hVar2.e(250L);
            hVar2.g(this.f10737B);
            this.f10762x = hVar2;
            hVar2.h();
        } else {
            this.f10743e.setAlpha(1.0f);
            this.f10743e.setTranslationY(0.0f);
            if (this.f10757s && (view = this.f10746h) != null) {
                view.setTranslationY(0.0f);
            }
            this.f10737B.b(null);
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f10742d;
        if (actionBarOverlayLayout != null) {
            AbstractC1099b0.k0(actionBarOverlayLayout);
        }
    }

    public int F() {
        return this.f10744f.k();
    }

    public void I(int i10, int i11) {
        int iV = this.f10744f.v();
        if ((i11 & 4) != 0) {
            this.f10749k = true;
        }
        this.f10744f.i((i10 & i11) | ((~i11) & iV));
    }

    public void J(float f10) {
        AbstractC1099b0.v0(this.f10743e, f10);
    }

    public void L(boolean z10) {
        if (z10 && !this.f10742d.q()) {
            throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
        }
        this.f10764z = z10;
        this.f10742d.setHideOnContentScrollEnabled(z10);
    }

    public void M(boolean z10) {
        this.f10744f.n(z10);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void a() {
        if (this.f10759u) {
            this.f10759u = false;
            P(true);
        }
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void b(int i10) {
        this.f10756r = i10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void c() {
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void d(boolean z10) {
        this.f10757s = z10;
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void e() {
        if (this.f10759u) {
            return;
        }
        this.f10759u = true;
        P(true);
    }

    @Override // androidx.appcompat.widget.ActionBarOverlayLayout.d
    public void f() {
        androidx.appcompat.view.h hVar = this.f10762x;
        if (hVar != null) {
            hVar.a();
            this.f10762x = null;
        }
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean h() {
        I i10 = this.f10744f;
        if (i10 == null || !i10.h()) {
            return false;
        }
        this.f10744f.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void i(boolean z10) {
        if (z10 == this.f10753o) {
            return;
        }
        this.f10753o = z10;
        if (this.f10754p.size() <= 0) {
            return;
        }
        android.support.v4.media.session.b.a(this.f10754p.get(0));
        throw null;
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public int j() {
        return this.f10744f.v();
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public Context k() {
        if (this.f10740b == null) {
            TypedValue typedValue = new TypedValue();
            this.f10739a.getTheme().resolveAttribute(p098h.a.f28856e, typedValue, true);
            int i10 = typedValue.resourceId;
            if (i10 != 0) {
                this.f10740b = new ContextThemeWrapper(this.f10739a, i10);
            } else {
                this.f10740b = this.f10739a;
            }
        }
        return this.f10740b;
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void m(Configuration configuration) {
        K(androidx.appcompat.view.a.b(this.f10739a).e());
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public boolean o(int i10, KeyEvent keyEvent) {
        Menu menuE;
        d dVar = this.f10750l;
        if (dVar == null || (menuE = dVar.e()) == null) {
            return false;
        }
        menuE.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
        return menuE.performShortcut(i10, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void r(boolean z10) {
        if (this.f10749k) {
            return;
        }
        s(z10);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void s(boolean z10) {
        I(z10 ? 4 : 0, 4);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void t(boolean z10) {
        I(z10 ? 8 : 0, 8);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void u(Drawable drawable) {
        this.f10744f.x(drawable);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void v(boolean z10) {
        androidx.appcompat.view.h hVar;
        this.f10763y = z10;
        if (z10 || (hVar = this.f10762x) == null) {
            return;
        }
        hVar.a();
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void w(CharSequence charSequence) {
        this.f10744f.setTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public void x(CharSequence charSequence) {
        this.f10744f.setWindowTitle(charSequence);
    }

    @Override // androidx.appcompat.app.AbstractC1068a
    public androidx.appcompat.view.b y(androidx.appcompat.view.b.a aVar) {
        d dVar = this.f10750l;
        if (dVar != null) {
            dVar.c();
        }
        this.f10742d.setHideOnContentScrollEnabled(false);
        this.f10745g.k();
        d dVar2 = new d(this.f10745g.getContext(), aVar);
        if (!dVar2.t()) {
            return null;
        }
        this.f10750l = dVar2;
        dVar2.k();
        this.f10745g.h(dVar2);
        z(true);
        return dVar2;
    }

    public void z(boolean z10) {
        C1119l0 c1119l0L;
        C1119l0 c1119l0F;
        if (z10) {
            O();
        } else {
            G();
        }
        if (!N()) {
            if (z10) {
                this.f10744f.u(4);
                this.f10745g.setVisibility(0);
                return;
            } else {
                this.f10744f.u(0);
                this.f10745g.setVisibility(8);
                return;
            }
        }
        if (z10) {
            c1119l0F = this.f10744f.l(4, 100L);
            c1119l0L = this.f10745g.f(0, 200L);
        } else {
            c1119l0L = this.f10744f.l(0, 200L);
            c1119l0F = this.f10745g.f(8, 100L);
        }
        androidx.appcompat.view.h hVar = new androidx.appcompat.view.h();
        hVar.d(c1119l0F, c1119l0L);
        hVar.h();
    }

    public C(Dialog dialog) {
        H(dialog.getWindow().getDecorView());
    }
}
