package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.core.view.AbstractC1098b;
import java.util.ArrayList;

/* JADX INFO: renamed from: androidx.appcompat.widget.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C1073c extends androidx.appcompat.view.menu.b implements AbstractC1098b.a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    RunnableC0222c f11664A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private b f11665B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    final f f11666C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f11667D;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    d f11668k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f11669l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f11670m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f11671n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f11672o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11673p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11674q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f11675r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11676s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f11677t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f11678u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11679v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f11680w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final SparseBooleanArray f11681x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    e f11682y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    a f11683z;

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$a */
    private class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, p098h.a.f28860i);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).l()) {
                View view2 = C1073c.this.f11668k;
                f(view2 == null ? (View) ((androidx.appcompat.view.menu.b) C1073c.this).f11069i : view2);
            }
            j(C1073c.this.f11666C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            C1073c c1073c = C1073c.this;
            c1073c.f11683z = null;
            c1073c.f11667D = 0;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$b */
    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.p a() {
            a aVar = C1073c.this.f11683z;
            if (aVar != null) {
                return aVar.c();
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0222c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f11686a;

        public RunnableC0222c(e eVar) {
            this.f11686a = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((androidx.appcompat.view.menu.b) C1073c.this).f11063c != null) {
                ((androidx.appcompat.view.menu.b) C1073c.this).f11063c.d();
            }
            View view = (View) ((androidx.appcompat.view.menu.b) C1073c.this).f11069i;
            if (view != null && view.getWindowToken() != null && this.f11686a.m()) {
                C1073c.this.f11682y = this.f11686a;
            }
            C1073c.this.f11664A = null;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$d */
    private class d extends AppCompatImageView implements ActionMenuView.a {

        /* JADX INFO: renamed from: androidx.appcompat.widget.c$d$a */
        class a extends Q {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ C1073c f11689j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(View view, C1073c c1073c) {
                super(view);
                this.f11689j = c1073c;
            }

            @Override // androidx.appcompat.widget.Q
            public androidx.appcompat.view.menu.p b() {
                e eVar = C1073c.this.f11682y;
                if (eVar == null) {
                    return null;
                }
                return eVar.c();
            }

            @Override // androidx.appcompat.widget.Q
            public boolean c() {
                C1073c.this.K();
                return true;
            }

            @Override // androidx.appcompat.widget.Q
            public boolean d() {
                C1073c c1073c = C1073c.this;
                if (c1073c.f11664A != null) {
                    return false;
                }
                c1073c.B();
                return true;
            }
        }

        public d(Context context) {
            super(context, null, p098h.a.f28859h);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            l0.a(this, getContentDescription());
            setOnTouchListener(new a(this, C1073c.this));
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean a() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean b() {
            return false;
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            C1073c.this.K();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i10, int i11, int i12, int i13) {
            boolean frame = super.setFrame(i10, i11, i12, i13);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                D.a.l(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$e */
    private class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z10) {
            super(context, gVar, view, z10, p098h.a.f28860i);
            h(8388613);
            j(C1073c.this.f11666C);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (((androidx.appcompat.view.menu.b) C1073c.this).f11063c != null) {
                ((androidx.appcompat.view.menu.b) C1073c.this).f11063c.close();
            }
            C1073c.this.f11682y = null;
            super.e();
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$f */
    private class f implements androidx.appcompat.view.menu.m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z10) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.D().e(false);
            }
            androidx.appcompat.view.menu.m.a aVarM = C1073c.this.m();
            if (aVarM != null) {
                aVarM.a(gVar, z10);
            }
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean b(androidx.appcompat.view.menu.g gVar) {
            if (gVar == ((androidx.appcompat.view.menu.b) C1073c.this).f11063c) {
                return false;
            }
            C1073c.this.f11667D = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            androidx.appcompat.view.menu.m.a aVarM = C1073c.this.m();
            if (aVarM != null) {
                return aVarM.b(gVar);
            }
            return false;
        }
    }

    public C1073c(Context context) {
        super(context, p098h.g.f28990c, p098h.g.f28989b);
        this.f11681x = new SparseBooleanArray();
        this.f11666C = new f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f11069i;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if ((childAt instanceof androidx.appcompat.view.menu.n.a) && ((androidx.appcompat.view.menu.n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public Drawable A() {
        d dVar = this.f11668k;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.f11670m) {
            return this.f11669l;
        }
        return null;
    }

    public boolean B() {
        Object obj;
        RunnableC0222c runnableC0222c = this.f11664A;
        if (runnableC0222c != null && (obj = this.f11069i) != null) {
            ((View) obj).removeCallbacks(runnableC0222c);
            this.f11664A = null;
            return true;
        }
        e eVar = this.f11682y;
        if (eVar == null) {
            return false;
        }
        eVar.b();
        return true;
    }

    public boolean C() {
        a aVar = this.f11683z;
        if (aVar == null) {
            return false;
        }
        aVar.b();
        return true;
    }

    public boolean D() {
        return this.f11664A != null || E();
    }

    public boolean E() {
        e eVar = this.f11682y;
        return eVar != null && eVar.d();
    }

    public void F(Configuration configuration) {
        if (!this.f11676s) {
            this.f11675r = androidx.appcompat.view.a.b(this.f11062b).d();
        }
        androidx.appcompat.view.menu.g gVar = this.f11063c;
        if (gVar != null) {
            gVar.K(true);
        }
    }

    public void G(boolean z10) {
        this.f11679v = z10;
    }

    public void H(ActionMenuView actionMenuView) {
        this.f11069i = actionMenuView;
        actionMenuView.a(this.f11063c);
    }

    public void I(Drawable drawable) {
        d dVar = this.f11668k;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.f11670m = true;
            this.f11669l = drawable;
        }
    }

    public void J(boolean z10) {
        this.f11671n = z10;
        this.f11672o = true;
    }

    public boolean K() {
        androidx.appcompat.view.menu.g gVar;
        if (!this.f11671n || E() || (gVar = this.f11063c) == null || this.f11069i == null || this.f11664A != null || gVar.z().isEmpty()) {
            return false;
        }
        RunnableC0222c runnableC0222c = new RunnableC0222c(new e(this.f11062b, this.f11063c, this.f11668k, true));
        this.f11664A = runnableC0222c;
        ((View) this.f11069i).post(runnableC0222c);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void a(androidx.appcompat.view.menu.g gVar, boolean z10) {
        y();
        super.a(gVar, z10);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean d(androidx.appcompat.view.menu.r rVar) {
        boolean z10 = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (rVar2.e0() != this.f11063c) {
            rVar2 = (androidx.appcompat.view.menu.r) rVar2.e0();
        }
        View viewZ = z(rVar2.getItem());
        if (viewZ == null) {
            return false;
        }
        this.f11667D = rVar.getItem().getItemId();
        int size = rVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = rVar.getItem(i10);
            if (item.isVisible() && item.getIcon() != null) {
                z10 = true;
                break;
            }
        }
        a aVar = new a(this.f11062b, rVar, viewZ);
        this.f11683z = aVar;
        aVar.g(z10);
        this.f11683z.k();
        super.d(rVar);
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void e(boolean z10) {
        super.e(z10);
        ((View) this.f11069i).requestLayout();
        androidx.appcompat.view.menu.g gVar = this.f11063c;
        boolean z11 = false;
        if (gVar != null) {
            ArrayList arrayListS = gVar.s();
            int size = arrayListS.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC1098b abstractC1098bA = ((androidx.appcompat.view.menu.i) arrayListS.get(i10)).a();
                if (abstractC1098bA != null) {
                    abstractC1098bA.h(this);
                }
            }
        }
        androidx.appcompat.view.menu.g gVar2 = this.f11063c;
        ArrayList arrayListZ = gVar2 != null ? gVar2.z() : null;
        if (this.f11671n && arrayListZ != null) {
            int size2 = arrayListZ.size();
            if (size2 == 1) {
                z11 = !((androidx.appcompat.view.menu.i) arrayListZ.get(0)).isActionViewExpanded();
            } else if (size2 > 0) {
                z11 = true;
            }
        }
        if (z11) {
            if (this.f11668k == null) {
                this.f11668k = new d(this.f11061a);
            }
            ViewGroup viewGroup = (ViewGroup) this.f11668k.getParent();
            if (viewGroup != this.f11069i) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.f11668k);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f11069i;
                actionMenuView.addView(this.f11668k, actionMenuView.F());
            }
        } else {
            d dVar = this.f11668k;
            if (dVar != null) {
                Object parent = dVar.getParent();
                Object obj = this.f11069i;
                if (parent == obj) {
                    ((ViewGroup) obj).removeView(this.f11668k);
                }
            }
        }
        ((ActionMenuView) this.f11069i).setOverflowReserved(this.f11671n);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.c] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r15v1, types: [androidx.appcompat.view.menu.i] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v12 */
    @Override // androidx.appcompat.view.menu.m
    public boolean f() {
        ArrayList arrayListE;
        int size;
        int i10;
        int iL;
        ?? r10;
        C1073c c1073c = this;
        androidx.appcompat.view.menu.g gVar = c1073c.f11063c;
        View view = null;
        ?? r11 = 0;
        if (gVar != null) {
            arrayListE = gVar.E();
            size = arrayListE.size();
        } else {
            arrayListE = null;
            size = 0;
        }
        int i11 = c1073c.f11675r;
        int i12 = c1073c.f11674q;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) c1073c.f11069i;
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < size; i15++) {
            androidx.appcompat.view.menu.i iVar = (androidx.appcompat.view.menu.i) arrayListE.get(i15);
            if (iVar.o()) {
                i13++;
            } else if (iVar.n()) {
                i14++;
            } else {
                z10 = true;
            }
            if (c1073c.f11679v && iVar.isActionViewExpanded()) {
                i11 = 0;
            }
        }
        if (c1073c.f11671n && (z10 || i14 + i13 > i11)) {
            i11--;
        }
        int i16 = i11 - i13;
        SparseBooleanArray sparseBooleanArray = c1073c.f11681x;
        sparseBooleanArray.clear();
        if (c1073c.f11677t) {
            int i17 = c1073c.f11680w;
            iL = i12 / i17;
            i10 = i17 + ((i12 % i17) / iL);
        } else {
            i10 = 0;
            iL = 0;
        }
        int i18 = 0;
        int i19 = 0;
        ?? r12 = c1073c;
        while (i18 < size) {
            ?? r15 = (androidx.appcompat.view.menu.i) arrayListE.get(i18);
            if (r15.o()) {
                View viewN = r12.n(r15, view, viewGroup);
                if (r12.f11677t) {
                    iL -= ActionMenuView.L(viewN, i10, iL, iMakeMeasureSpec, r11);
                } else {
                    viewN.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewN.getMeasuredWidth();
                i12 -= measuredWidth;
                if (i19 == 0) {
                    i19 = measuredWidth;
                }
                int groupId = r15.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                r15.u(true);
                r10 = r11;
            } else if (r15.n()) {
                int groupId2 = r15.getGroupId();
                boolean z11 = sparseBooleanArray.get(groupId2);
                boolean z12 = (i16 > 0 || z11) && i12 > 0 && (!r12.f11677t || iL > 0);
                boolean z13 = z12;
                if (z12) {
                    View viewN2 = r12.n(r15, null, viewGroup);
                    if (r12.f11677t) {
                        int iL2 = ActionMenuView.L(viewN2, i10, iL, iMakeMeasureSpec, 0);
                        iL -= iL2;
                        if (iL2 == 0) {
                            z13 = false;
                        }
                    } else {
                        viewN2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z14 = z13;
                    int measuredWidth2 = viewN2.getMeasuredWidth();
                    i12 -= measuredWidth2;
                    if (i19 == 0) {
                        i19 = measuredWidth2;
                    }
                    z12 = z14 & (!r12.f11677t ? i12 + i19 <= 0 : i12 < 0);
                }
                if (z12 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z11) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i20 = 0; i20 < i18; i20++) {
                        androidx.appcompat.view.menu.i iVar2 = (androidx.appcompat.view.menu.i) arrayListE.get(i20);
                        if (iVar2.getGroupId() == groupId2) {
                            if (iVar2.l()) {
                                i16++;
                            }
                            iVar2.u(false);
                        }
                    }
                }
                if (z12) {
                    i16--;
                }
                r15.u(z12);
                r10 = 0;
            } else {
                r10 = r11;
                r15.u(r10);
            }
            i18++;
            r11 = r10;
            size = size;
            view = null;
            r12 = this;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void h(Context context, androidx.appcompat.view.menu.g gVar) {
        super.h(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarB = androidx.appcompat.view.a.b(context);
        if (!this.f11672o) {
            this.f11671n = aVarB.f();
        }
        if (!this.f11678u) {
            this.f11673p = aVarB.c();
        }
        if (!this.f11676s) {
            this.f11675r = aVarB.d();
        }
        int measuredWidth = this.f11673p;
        if (this.f11671n) {
            if (this.f11668k == null) {
                d dVar = new d(this.f11061a);
                this.f11668k = dVar;
                if (this.f11670m) {
                    dVar.setImageDrawable(this.f11669l);
                    this.f11669l = null;
                    this.f11670m = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.f11668k.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.f11668k.getMeasuredWidth();
        } else {
            this.f11668k = null;
        }
        this.f11674q = measuredWidth;
        this.f11680w = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    @Override // androidx.appcompat.view.menu.b
    public void j(androidx.appcompat.view.menu.i iVar, androidx.appcompat.view.menu.n.a aVar) {
        aVar.c(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f11069i);
        if (this.f11665B == null) {
            this.f11665B = new b();
        }
        actionMenuItemView.setPopupCallback(this.f11665B);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean l(ViewGroup viewGroup, int i10) {
        if (viewGroup.getChildAt(i10) == this.f11668k) {
            return false;
        }
        return super.l(viewGroup, i10);
    }

    @Override // androidx.appcompat.view.menu.b
    public View n(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.j()) {
            actionView = super.n(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.n o(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n nVar = this.f11069i;
        androidx.appcompat.view.menu.n nVarO = super.o(viewGroup);
        if (nVar != nVarO) {
            ((ActionMenuView) nVarO).setPresenter(this);
        }
        return nVarO;
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean q(int i10, androidx.appcompat.view.menu.i iVar) {
        return iVar.l();
    }

    public boolean y() {
        return B() | C();
    }
}
