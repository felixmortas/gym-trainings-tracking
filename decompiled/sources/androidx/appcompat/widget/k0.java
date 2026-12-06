package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1123n0;
import androidx.core.view.C1119l0;

/* JADX INFO: loaded from: classes.dex */
public class k0 implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Toolbar f11760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View f11762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f11763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Drawable f11764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Drawable f11765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Drawable f11766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f11767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    CharSequence f11768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f11769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private CharSequence f11770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    Window.Callback f11771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    boolean f11772m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private C1073c f11773n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11774o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11775p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Drawable f11776q;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.appcompat.view.menu.a f11777a;

        a() {
            this.f11777a = new androidx.appcompat.view.menu.a(k0.this.f11760a.getContext(), 0, R.id.home, 0, 0, k0.this.f11768i);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            k0 k0Var = k0.this;
            Window.Callback callback = k0Var.f11771l;
            if (callback == null || !k0Var.f11772m) {
                return;
            }
            callback.onMenuItemSelected(0, this.f11777a);
        }
    }

    class b extends AbstractC1123n0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f11779a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f11780b;

        b(int i10) {
            this.f11780b = i10;
        }

        @Override // androidx.core.view.AbstractC1123n0, androidx.core.view.InterfaceC1121m0
        public void a(View view) {
            this.f11779a = true;
        }

        @Override // androidx.core.view.InterfaceC1121m0
        public void b(View view) {
            if (this.f11779a) {
                return;
            }
            k0.this.f11760a.setVisibility(this.f11780b);
        }

        @Override // androidx.core.view.AbstractC1123n0, androidx.core.view.InterfaceC1121m0
        public void c(View view) {
            k0.this.f11760a.setVisibility(0);
        }
    }

    public k0(Toolbar toolbar, boolean z10) {
        this(toolbar, z10, p098h.h.f29008a, p098h.e.f28932n);
    }

    private void F(CharSequence charSequence) {
        this.f11768i = charSequence;
        if ((this.f11761b & 8) != 0) {
            this.f11760a.setTitle(charSequence);
            if (this.f11767h) {
                AbstractC1099b0.q0(this.f11760a.getRootView(), charSequence);
            }
        }
    }

    private void G() {
        if ((this.f11761b & 4) != 0) {
            if (TextUtils.isEmpty(this.f11770k)) {
                this.f11760a.setNavigationContentDescription(this.f11775p);
            } else {
                this.f11760a.setNavigationContentDescription(this.f11770k);
            }
        }
    }

    private void H() {
        if ((this.f11761b & 4) == 0) {
            this.f11760a.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f11760a;
        Drawable drawable = this.f11766g;
        if (drawable == null) {
            drawable = this.f11776q;
        }
        toolbar.setNavigationIcon(drawable);
    }

    private void I() {
        Drawable drawable;
        int i10 = this.f11761b;
        if ((i10 & 2) == 0) {
            drawable = null;
        } else if ((i10 & 1) == 0 || (drawable = this.f11765f) == null) {
            drawable = this.f11764e;
        }
        this.f11760a.setLogo(drawable);
    }

    private int y() {
        if (this.f11760a.getNavigationIcon() == null) {
            return 11;
        }
        this.f11776q = this.f11760a.getNavigationIcon();
        return 15;
    }

    public void A(int i10) {
        if (i10 == this.f11775p) {
            return;
        }
        this.f11775p = i10;
        if (TextUtils.isEmpty(this.f11760a.getNavigationContentDescription())) {
            C(this.f11775p);
        }
    }

    public void B(Drawable drawable) {
        this.f11765f = drawable;
        I();
    }

    public void C(int i10) {
        D(i10 == 0 ? null : getContext().getString(i10));
    }

    public void D(CharSequence charSequence) {
        this.f11770k = charSequence;
        G();
    }

    public void E(CharSequence charSequence) {
        this.f11769j = charSequence;
        if ((this.f11761b & 8) != 0) {
            this.f11760a.setSubtitle(charSequence);
        }
    }

    @Override // androidx.appcompat.widget.I
    public boolean a() {
        return this.f11760a.d();
    }

    @Override // androidx.appcompat.widget.I
    public boolean b() {
        return this.f11760a.w();
    }

    @Override // androidx.appcompat.widget.I
    public boolean c() {
        return this.f11760a.Q();
    }

    @Override // androidx.appcompat.widget.I
    public void collapseActionView() {
        this.f11760a.e();
    }

    @Override // androidx.appcompat.widget.I
    public void d(Menu menu, androidx.appcompat.view.menu.m.a aVar) {
        if (this.f11773n == null) {
            C1073c c1073c = new C1073c(this.f11760a.getContext());
            this.f11773n = c1073c;
            c1073c.p(p098h.f.f28969h);
        }
        this.f11773n.c(aVar);
        this.f11760a.K((androidx.appcompat.view.menu.g) menu, this.f11773n);
    }

    @Override // androidx.appcompat.widget.I
    public boolean e() {
        return this.f11760a.B();
    }

    @Override // androidx.appcompat.widget.I
    public void f() {
        this.f11772m = true;
    }

    @Override // androidx.appcompat.widget.I
    public boolean g() {
        return this.f11760a.A();
    }

    @Override // androidx.appcompat.widget.I
    public Context getContext() {
        return this.f11760a.getContext();
    }

    @Override // androidx.appcompat.widget.I
    public CharSequence getTitle() {
        return this.f11760a.getTitle();
    }

    @Override // androidx.appcompat.widget.I
    public boolean h() {
        return this.f11760a.v();
    }

    @Override // androidx.appcompat.widget.I
    public void i(int i10) {
        View view;
        int i11 = this.f11761b ^ i10;
        this.f11761b = i10;
        if (i11 != 0) {
            if ((i11 & 4) != 0) {
                if ((i10 & 4) != 0) {
                    G();
                }
                H();
            }
            if ((i11 & 3) != 0) {
                I();
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 8) != 0) {
                    this.f11760a.setTitle(this.f11768i);
                    this.f11760a.setSubtitle(this.f11769j);
                } else {
                    this.f11760a.setTitle((CharSequence) null);
                    this.f11760a.setSubtitle((CharSequence) null);
                }
            }
            if ((i11 & 16) == 0 || (view = this.f11763d) == null) {
                return;
            }
            if ((i10 & 16) != 0) {
                this.f11760a.addView(view);
            } else {
                this.f11760a.removeView(view);
            }
        }
    }

    @Override // androidx.appcompat.widget.I
    public Menu j() {
        return this.f11760a.getMenu();
    }

    @Override // androidx.appcompat.widget.I
    public int k() {
        return this.f11774o;
    }

    @Override // androidx.appcompat.widget.I
    public C1119l0 l(int i10, long j10) {
        return AbstractC1099b0.e(this.f11760a).b(i10 == 0 ? 1.0f : 0.0f).e(j10).g(new b(i10));
    }

    @Override // androidx.appcompat.widget.I
    public ViewGroup m() {
        return this.f11760a;
    }

    @Override // androidx.appcompat.widget.I
    public void n(boolean z10) {
    }

    @Override // androidx.appcompat.widget.I
    public void o() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.I
    public void p(boolean z10) {
        this.f11760a.setCollapsible(z10);
    }

    @Override // androidx.appcompat.widget.I
    public void q() {
        this.f11760a.f();
    }

    @Override // androidx.appcompat.widget.I
    public void r(Z z10) {
        View view = this.f11762c;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f11760a;
            if (parent == toolbar) {
                toolbar.removeView(this.f11762c);
            }
        }
        this.f11762c = z10;
    }

    @Override // androidx.appcompat.widget.I
    public void s(int i10) {
        B(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.I
    public void setIcon(int i10) {
        setIcon(i10 != 0 ? p112i.a.b(getContext(), i10) : null);
    }

    @Override // androidx.appcompat.widget.I
    public void setTitle(CharSequence charSequence) {
        this.f11767h = true;
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowCallback(Window.Callback callback) {
        this.f11771l = callback;
    }

    @Override // androidx.appcompat.widget.I
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f11767h) {
            return;
        }
        F(charSequence);
    }

    @Override // androidx.appcompat.widget.I
    public void t(androidx.appcompat.view.menu.m.a aVar, androidx.appcompat.view.menu.g.a aVar2) {
        this.f11760a.L(aVar, aVar2);
    }

    @Override // androidx.appcompat.widget.I
    public void u(int i10) {
        this.f11760a.setVisibility(i10);
    }

    @Override // androidx.appcompat.widget.I
    public int v() {
        return this.f11761b;
    }

    @Override // androidx.appcompat.widget.I
    public void w() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    @Override // androidx.appcompat.widget.I
    public void x(Drawable drawable) {
        this.f11766g = drawable;
        H();
    }

    public void z(View view) {
        View view2 = this.f11763d;
        if (view2 != null && (this.f11761b & 16) != 0) {
            this.f11760a.removeView(view2);
        }
        this.f11763d = view;
        if (view == null || (this.f11761b & 16) == 0) {
            return;
        }
        this.f11760a.addView(view);
    }

    public k0(Toolbar toolbar, boolean z10, int i10, int i11) {
        Drawable drawable;
        this.f11774o = 0;
        this.f11775p = 0;
        this.f11760a = toolbar;
        this.f11768i = toolbar.getTitle();
        this.f11769j = toolbar.getSubtitle();
        this.f11767h = this.f11768i != null;
        this.f11766g = toolbar.getNavigationIcon();
        g0 g0VarV = g0.v(toolbar.getContext(), null, p098h.j.f29148a, p098h.a.f28854c, 0);
        this.f11776q = g0VarV.g(p098h.j.f29203l);
        if (z10) {
            CharSequence charSequenceP = g0VarV.p(p098h.j.f29233r);
            if (!TextUtils.isEmpty(charSequenceP)) {
                setTitle(charSequenceP);
            }
            CharSequence charSequenceP2 = g0VarV.p(p098h.j.f29223p);
            if (!TextUtils.isEmpty(charSequenceP2)) {
                E(charSequenceP2);
            }
            Drawable drawableG = g0VarV.g(p098h.j.f29213n);
            if (drawableG != null) {
                B(drawableG);
            }
            Drawable drawableG2 = g0VarV.g(p098h.j.f29208m);
            if (drawableG2 != null) {
                setIcon(drawableG2);
            }
            if (this.f11766g == null && (drawable = this.f11776q) != null) {
                x(drawable);
            }
            i(g0VarV.k(p098h.j.f29183h, 0));
            int iN = g0VarV.n(p098h.j.f29178g, 0);
            if (iN != 0) {
                z(LayoutInflater.from(this.f11760a.getContext()).inflate(iN, (ViewGroup) this.f11760a, false));
                i(this.f11761b | 16);
            }
            int iM = g0VarV.m(p098h.j.f29193j, 0);
            if (iM > 0) {
                ViewGroup.LayoutParams layoutParams = this.f11760a.getLayoutParams();
                layoutParams.height = iM;
                this.f11760a.setLayoutParams(layoutParams);
            }
            int iE = g0VarV.e(p098h.j.f29173f, -1);
            int iE2 = g0VarV.e(p098h.j.f29168e, -1);
            if (iE >= 0 || iE2 >= 0) {
                this.f11760a.J(Math.max(iE, 0), Math.max(iE2, 0));
            }
            int iN2 = g0VarV.n(p098h.j.f29238s, 0);
            if (iN2 != 0) {
                Toolbar toolbar2 = this.f11760a;
                toolbar2.N(toolbar2.getContext(), iN2);
            }
            int iN3 = g0VarV.n(p098h.j.f29228q, 0);
            if (iN3 != 0) {
                Toolbar toolbar3 = this.f11760a;
                toolbar3.M(toolbar3.getContext(), iN3);
            }
            int iN4 = g0VarV.n(p098h.j.f29218o, 0);
            if (iN4 != 0) {
                this.f11760a.setPopupTheme(iN4);
            }
        } else {
            this.f11761b = y();
        }
        g0VarV.w();
        A(i10);
        this.f11770k = this.f11760a.getNavigationContentDescription();
        this.f11760a.setNavigationOnClickListener(new a());
    }

    @Override // androidx.appcompat.widget.I
    public void setIcon(Drawable drawable) {
        this.f11764e = drawable;
        I();
    }
}
