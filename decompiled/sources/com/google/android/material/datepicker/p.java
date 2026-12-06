package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.C1096a;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class p<S> extends y {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    static final Object f22334n = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    static final Object f22335o = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static final Object f22336p = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static final Object f22337q = "SELECTOR_TOGGLE_TAG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f22338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.material.datepicker.j f22339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private C1733a f22340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private u f22341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private l f22342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private C1735c f22343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private RecyclerView f22344h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private RecyclerView f22345i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private View f22346j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private View f22347k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f22348l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private View f22349m;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f22350a;

        a(w wVar) {
            this.f22350a = wVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iE2 = p.this.M().e2() - 1;
            if (iE2 >= 0) {
                p.this.P(this.f22350a.A(iE2));
            }
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22352a;

        b(int i10) {
            this.f22352a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.f22345i.z1(this.f22352a);
        }
    }

    class c extends C1096a {
        c() {
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, M.A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.t0(null);
        }
    }

    class d extends A {

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        final /* synthetic */ int f22355I;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Context context, int i10, boolean z10, int i11) {
            super(context, i10, z10);
            this.f22355I = i11;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        protected void Q1(RecyclerView.B b10, int[] iArr) {
            if (this.f22355I == 0) {
                iArr[0] = p.this.f22345i.getWidth();
                iArr[1] = p.this.f22345i.getWidth();
            } else {
                iArr[0] = p.this.f22345i.getHeight();
                iArr[1] = p.this.f22345i.getHeight();
            }
        }
    }

    class e implements m {
        e() {
        }

        @Override // com.google.android.material.datepicker.p.m
        public void a(long j10) {
            if (p.this.f22340d.y().g(j10)) {
                p.this.f22339c.u(j10);
                Iterator it = p.this.f22453a.iterator();
                while (it.hasNext()) {
                    ((x) it.next()).b(p.this.f22339c.s());
                }
                p.this.f22345i.getAdapter().j();
                if (p.this.f22344h != null) {
                    p.this.f22344h.getAdapter().j();
                }
            }
        }
    }

    class f extends C1096a {
        f() {
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, M.A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.M0(false);
        }
    }

    class g extends RecyclerView.o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Calendar f22359a = C.m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Calendar f22360b = C.m();

        g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.o
        public void g(Canvas canvas, RecyclerView recyclerView, RecyclerView.B b10) {
            if ((recyclerView.getAdapter() instanceof D) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                D d10 = (D) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (L.d dVar : p.this.f22339c.k()) {
                    Object obj = dVar.f4331a;
                    if (obj != null && dVar.f4332b != null) {
                        this.f22359a.setTimeInMillis(((Long) obj).longValue());
                        this.f22360b.setTimeInMillis(((Long) dVar.f4332b).longValue());
                        int iB = d10.B(this.f22359a.get(1));
                        int iB2 = d10.B(this.f22360b.get(1));
                        View viewH = gridLayoutManager.H(iB);
                        View viewH2 = gridLayoutManager.H(iB2);
                        int iX2 = iB / gridLayoutManager.X2();
                        int iX3 = iB2 / gridLayoutManager.X2();
                        int i10 = iX2;
                        while (i10 <= iX3) {
                            View viewH3 = gridLayoutManager.H(gridLayoutManager.X2() * i10);
                            if (viewH3 != null) {
                                canvas.drawRect((i10 != iX2 || viewH == null) ? 0 : viewH.getLeft() + (viewH.getWidth() / 2), viewH3.getTop() + p.this.f22343g.f22305d.c(), (i10 != iX3 || viewH2 == null) ? recyclerView.getWidth() : viewH2.getLeft() + (viewH2.getWidth() / 2), viewH3.getBottom() - p.this.f22343g.f22305d.b(), p.this.f22343g.f22309h);
                            }
                            i10++;
                        }
                    }
                }
            }
        }
    }

    class h extends C1096a {
        h() {
        }

        @Override // androidx.core.view.C1096a
        public void onInitializeAccessibilityNodeInfo(View view, M.A a10) {
            super.onInitializeAccessibilityNodeInfo(view, a10);
            a10.B0(p.this.f22349m.getVisibility() == 0 ? p.this.getString(p210p6.h.f34071P) : p.this.getString(p210p6.h.f34069N));
        }
    }

    class i extends RecyclerView.u {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f22363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ MaterialButton f22364b;

        i(w wVar, MaterialButton materialButton) {
            this.f22363a = wVar;
            this.f22364b = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0) {
                recyclerView.announceForAccessibility(this.f22364b.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.u
        public void b(RecyclerView recyclerView, int i10, int i11) {
            int iC2 = i10 < 0 ? p.this.M().c2() : p.this.M().e2();
            p.this.f22341e = this.f22363a.A(iC2);
            this.f22364b.setText(this.f22363a.B(iC2));
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            p.this.S();
        }
    }

    class k implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ w f22367a;

        k(w wVar) {
            this.f22367a = wVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iC2 = p.this.M().c2() + 1;
            if (iC2 < p.this.f22345i.getAdapter().e()) {
                p.this.P(this.f22367a.A(iC2));
            }
        }
    }

    enum l {
        DAY,
        YEAR
    }

    interface m {
        void a(long j10);
    }

    private void E(View view, w wVar) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(p210p6.e.f33982B);
        materialButton.setTag(f22337q);
        AbstractC1099b0.n0(materialButton, new h());
        View viewFindViewById = view.findViewById(p210p6.e.f33984D);
        this.f22346j = viewFindViewById;
        viewFindViewById.setTag(f22335o);
        View viewFindViewById2 = view.findViewById(p210p6.e.f33983C);
        this.f22347k = viewFindViewById2;
        viewFindViewById2.setTag(f22336p);
        this.f22348l = view.findViewById(p210p6.e.f33991K);
        this.f22349m = view.findViewById(p210p6.e.f33986F);
        Q(l.DAY);
        materialButton.setText(this.f22341e.D());
        this.f22345i.n(new i(wVar, materialButton));
        materialButton.setOnClickListener(new j());
        this.f22347k.setOnClickListener(new k(wVar));
        this.f22346j.setOnClickListener(new a(wVar));
    }

    private RecyclerView.o F() {
        return new g();
    }

    static int K(Context context) {
        return context.getResources().getDimensionPixelSize(p210p6.c.f33927I);
    }

    private static int L(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(p210p6.c.f33934P) + resources.getDimensionPixelOffset(p210p6.c.f33935Q) + resources.getDimensionPixelOffset(p210p6.c.f33933O);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(p210p6.c.f33929K);
        int i10 = v.f22438f;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(p210p6.c.f33927I) * i10) + ((i10 - 1) * resources.getDimensionPixelOffset(p210p6.c.f33932N)) + resources.getDimensionPixelOffset(p210p6.c.f33925G);
    }

    public static p N(com.google.android.material.datepicker.j jVar, int i10, C1733a c1733a, n nVar) {
        p pVar = new p();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i10);
        bundle.putParcelable("GRID_SELECTOR_KEY", jVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c1733a);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", nVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", c1733a.C());
        pVar.setArguments(bundle);
        return pVar;
    }

    private void O(int i10) {
        this.f22345i.post(new b(i10));
    }

    private void R() {
        AbstractC1099b0.n0(this.f22345i, new f());
    }

    C1733a G() {
        return this.f22340d;
    }

    C1735c H() {
        return this.f22343g;
    }

    u I() {
        return this.f22341e;
    }

    public com.google.android.material.datepicker.j J() {
        return this.f22339c;
    }

    LinearLayoutManager M() {
        return (LinearLayoutManager) this.f22345i.getLayoutManager();
    }

    void P(u uVar) {
        w wVar = (w) this.f22345i.getAdapter();
        int iC = wVar.C(uVar);
        int iC2 = iC - wVar.C(this.f22341e);
        boolean z10 = Math.abs(iC2) > 3;
        boolean z11 = iC2 > 0;
        this.f22341e = uVar;
        if (z10 && z11) {
            this.f22345i.q1(iC - 3);
            O(iC);
        } else if (!z10) {
            O(iC);
        } else {
            this.f22345i.q1(iC + 3);
            O(iC);
        }
    }

    void Q(l lVar) {
        this.f22342f = lVar;
        if (lVar == l.YEAR) {
            this.f22344h.getLayoutManager().B1(((D) this.f22344h.getAdapter()).B(this.f22341e.f22433c));
            this.f22348l.setVisibility(0);
            this.f22349m.setVisibility(8);
            this.f22346j.setVisibility(8);
            this.f22347k.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f22348l.setVisibility(8);
            this.f22349m.setVisibility(0);
            this.f22346j.setVisibility(0);
            this.f22347k.setVisibility(0);
            P(this.f22341e);
        }
    }

    void S() {
        l lVar = this.f22342f;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            Q(l.DAY);
        } else if (lVar == l.DAY) {
            Q(lVar2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f22338b = bundle.getInt("THEME_RES_ID_KEY");
        this.f22339c = (com.google.android.material.datepicker.j) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f22340d = (C1733a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        android.support.v4.media.session.b.a(bundle.getParcelable("DAY_VIEW_DECORATOR_KEY"));
        this.f22341e = (u) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f22338b);
        this.f22343g = new C1735c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        u uVarD = this.f22340d.D();
        if (r.O(contextThemeWrapper)) {
            i10 = p210p6.g.f34051p;
            i11 = 1;
        } else {
            i10 = p210p6.g.f34049n;
            i11 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i10, viewGroup, false);
        viewInflate.setMinimumHeight(L(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(p210p6.e.f33987G);
        AbstractC1099b0.n0(gridView, new c());
        int iA = this.f22340d.A();
        gridView.setAdapter((ListAdapter) (iA > 0 ? new o(iA) : new o()));
        gridView.setNumColumns(uVarD.f22434d);
        gridView.setEnabled(false);
        this.f22345i = (RecyclerView) viewInflate.findViewById(p210p6.e.f33990J);
        this.f22345i.setLayoutManager(new d(getContext(), i11, false, i11));
        this.f22345i.setTag(f22334n);
        w wVar = new w(contextThemeWrapper, this.f22339c, this.f22340d, null, new e());
        this.f22345i.setAdapter(wVar);
        int integer = contextThemeWrapper.getResources().getInteger(p210p6.f.f34035b);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(p210p6.e.f33991K);
        this.f22344h = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f22344h.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f22344h.setAdapter(new D(this));
            this.f22344h.j(F());
        }
        if (viewInflate.findViewById(p210p6.e.f33982B) != null) {
            E(viewInflate, wVar);
        }
        if (!r.O(contextThemeWrapper)) {
            new androidx.recyclerview.widget.j().b(this.f22345i);
        }
        this.f22345i.q1(wVar.C(this.f22341e));
        R();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f22338b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f22339c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f22340d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", null);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f22341e);
    }

    @Override // com.google.android.material.datepicker.y
    public boolean v(x xVar) {
        return super.v(xVar);
    }
}
