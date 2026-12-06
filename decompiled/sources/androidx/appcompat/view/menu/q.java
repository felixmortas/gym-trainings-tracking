package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.V;
import androidx.core.view.AbstractC1099b0;

/* JADX INFO: loaded from: classes.dex */
final class q extends k implements PopupWindow.OnDismissListener, AdapterView.OnItemClickListener, m, View.OnKeyListener {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f11217v = p098h.g.f29000m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f11218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f11219c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f11220d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f11221e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f11222f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f11223g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f11224h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final V f11225i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private PopupWindow.OnDismissListener f11228l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f11229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    View f11230n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private m.a f11231o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ViewTreeObserver f11232p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f11233q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11234r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f11235s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f11237u;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f11226j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f11227k = new b();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11236t = 0;

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!q.this.isShowing() || q.this.f11225i.z()) {
                return;
            }
            View view = q.this.f11230n;
            if (view == null || !view.isShown()) {
                q.this.dismiss();
            } else {
                q.this.f11225i.show();
            }
        }
    }

    class b implements View.OnAttachStateChangeListener {
        b() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            ViewTreeObserver viewTreeObserver = q.this.f11232p;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    q.this.f11232p = view.getViewTreeObserver();
                }
                q qVar = q.this;
                qVar.f11232p.removeGlobalOnLayoutListener(qVar.f11226j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public q(Context context, g gVar, View view, int i10, int i11, boolean z10) {
        this.f11218b = context;
        this.f11219c = gVar;
        this.f11221e = z10;
        this.f11220d = new f(gVar, LayoutInflater.from(context), z10, f11217v);
        this.f11223g = i10;
        this.f11224h = i11;
        Resources resources = context.getResources();
        this.f11222f = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(p098h.d.f28888b));
        this.f11229m = view;
        this.f11225i = new V(context, null, i10, i11);
        gVar.c(this, context);
    }

    private boolean x() {
        View view;
        if (isShowing()) {
            return true;
        }
        if (this.f11233q || (view = this.f11229m) == null) {
            return false;
        }
        this.f11230n = view;
        this.f11225i.I(this);
        this.f11225i.J(this);
        this.f11225i.H(true);
        View view2 = this.f11230n;
        boolean z10 = this.f11232p == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f11232p = viewTreeObserver;
        if (z10) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f11226j);
        }
        view2.addOnAttachStateChangeListener(this.f11227k);
        this.f11225i.B(view2);
        this.f11225i.E(this.f11236t);
        if (!this.f11234r) {
            this.f11235s = k.l(this.f11220d, null, this.f11218b, this.f11222f);
            this.f11234r = true;
        }
        this.f11225i.D(this.f11235s);
        this.f11225i.G(2);
        this.f11225i.F(k());
        this.f11225i.show();
        ListView listViewM = this.f11225i.m();
        listViewM.setOnKeyListener(this);
        if (this.f11237u && this.f11219c.x() != null) {
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(this.f11218b).inflate(p098h.g.f28999l, (ViewGroup) listViewM, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            if (textView != null) {
                textView.setText(this.f11219c.x());
            }
            frameLayout.setEnabled(false);
            listViewM.addHeaderView(frameLayout, null, false);
        }
        this.f11225i.k(this.f11220d);
        this.f11225i.show();
        return true;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(g gVar, boolean z10) {
        if (gVar != this.f11219c) {
            return;
        }
        dismiss();
        m.a aVar = this.f11231o;
        if (aVar != null) {
            aVar.a(gVar, z10);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(m.a aVar) {
        this.f11231o = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(r rVar) {
        if (rVar.hasVisibleItems()) {
            l lVar = new l(this.f11218b, rVar, this.f11230n, this.f11221e, this.f11223g, this.f11224h);
            lVar.j(this.f11231o);
            lVar.g(k.v(rVar));
            lVar.i(this.f11228l);
            this.f11228l = null;
            this.f11219c.e(false);
            int iA = this.f11225i.a();
            int iJ = this.f11225i.j();
            if ((Gravity.getAbsoluteGravity(this.f11236t, AbstractC1099b0.z(this.f11229m)) & 7) == 5) {
                iA += this.f11229m.getWidth();
            }
            if (lVar.n(iA, iJ)) {
                m.a aVar = this.f11231o;
                if (aVar == null) {
                    return true;
                }
                aVar.b(rVar);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        if (isShowing()) {
            this.f11225i.dismiss();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(boolean z10) {
        this.f11234r = false;
        f fVar = this.f11220d;
        if (fVar != null) {
            fVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void i(g gVar) {
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean isShowing() {
        return !this.f11233q && this.f11225i.isShowing();
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView m() {
        return this.f11225i.m();
    }

    @Override // androidx.appcompat.view.menu.k
    public void n(View view) {
        this.f11229m = view;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        this.f11233q = true;
        this.f11219c.close();
        ViewTreeObserver viewTreeObserver = this.f11232p;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f11232p = this.f11230n.getViewTreeObserver();
            }
            this.f11232p.removeGlobalOnLayoutListener(this.f11226j);
            this.f11232p = null;
        }
        this.f11230n.removeOnAttachStateChangeListener(this.f11227k);
        PopupWindow.OnDismissListener onDismissListener = this.f11228l;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i10 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // androidx.appcompat.view.menu.k
    public void p(boolean z10) {
        this.f11220d.d(z10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void q(int i10) {
        this.f11236t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(int i10) {
        this.f11225i.c(i10);
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f11228l = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.p
    public void show() {
        if (!x()) {
            throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(boolean z10) {
        this.f11237u = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(int i10) {
        this.f11225i.g(i10);
    }
}
