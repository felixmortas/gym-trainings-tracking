package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.U;
import androidx.appcompat.widget.V;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.AbstractC1131s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class d extends k implements m, View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private static final int f11074B = p098h.g.f28992e;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f11075A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f11076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f11078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f11079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f11080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Handler f11081g;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View f11089o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    View f11090p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f11092r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f11093s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f11094t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f11095u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f11097w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private m.a f11098x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    ViewTreeObserver f11099y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private PopupWindow.OnDismissListener f11100z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f11082h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final List f11083i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f11084j = new a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final View.OnAttachStateChangeListener f11085k = new b();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final U f11086l = new c();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11087m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f11088n = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f11096v = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f11091q = B();

    class a implements ViewTreeObserver.OnGlobalLayoutListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.isShowing() || d.this.f11083i.size() <= 0 || ((C0220d) d.this.f11083i.get(0)).f11108a.z()) {
                return;
            }
            View view = d.this.f11090p;
            if (view == null || !view.isShown()) {
                d.this.dismiss();
                return;
            }
            Iterator it = d.this.f11083i.iterator();
            while (it.hasNext()) {
                ((C0220d) it.next()).f11108a.show();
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
            ViewTreeObserver viewTreeObserver = d.this.f11099y;
            if (viewTreeObserver != null) {
                if (!viewTreeObserver.isAlive()) {
                    d.this.f11099y = view.getViewTreeObserver();
                }
                d dVar = d.this;
                dVar.f11099y.removeGlobalOnLayoutListener(dVar.f11084j);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    class c implements U {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ C0220d f11104a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ MenuItem f11105b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f11106c;

            a(C0220d c0220d, MenuItem menuItem, g gVar) {
                this.f11104a = c0220d;
                this.f11105b = menuItem;
                this.f11106c = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C0220d c0220d = this.f11104a;
                if (c0220d != null) {
                    d.this.f11075A = true;
                    c0220d.f11109b.e(false);
                    d.this.f11075A = false;
                }
                if (this.f11105b.isEnabled() && this.f11105b.hasSubMenu()) {
                    this.f11106c.L(this.f11105b, 4);
                }
            }
        }

        c() {
        }

        @Override // androidx.appcompat.widget.U
        public void b(g gVar, MenuItem menuItem) {
            d.this.f11081g.removeCallbacksAndMessages(null);
            int size = d.this.f11083i.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    i10 = -1;
                    break;
                } else if (gVar == ((C0220d) d.this.f11083i.get(i10)).f11109b) {
                    break;
                } else {
                    i10++;
                }
            }
            if (i10 == -1) {
                return;
            }
            int i11 = i10 + 1;
            d.this.f11081g.postAtTime(new a(i11 < d.this.f11083i.size() ? (C0220d) d.this.f11083i.get(i11) : null, menuItem, gVar), gVar, SystemClock.uptimeMillis() + 200);
        }

        @Override // androidx.appcompat.widget.U
        public void l(g gVar, MenuItem menuItem) {
            d.this.f11081g.removeCallbacksAndMessages(gVar);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.d$d, reason: collision with other inner class name */
    private static class C0220d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final V f11108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f11109b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11110c;

        public C0220d(V v10, g gVar, int i10) {
            this.f11108a = v10;
            this.f11109b = gVar;
            this.f11110c = i10;
        }

        public ListView a() {
            return this.f11108a.m();
        }
    }

    public d(Context context, View view, int i10, int i11, boolean z10) {
        this.f11076b = context;
        this.f11089o = view;
        this.f11078d = i10;
        this.f11079e = i11;
        this.f11080f = z10;
        Resources resources = context.getResources();
        this.f11077c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(p098h.d.f28888b));
        this.f11081g = new Handler();
    }

    private View A(C0220d c0220d, g gVar) {
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemZ = z(c0220d.f11109b, gVar);
        if (menuItemZ == null) {
            return null;
        }
        ListView listViewA = c0220d.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i10 = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            headersCount = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i10 >= count) {
                i10 = -1;
                break;
            }
            if (menuItemZ == fVar.getItem(i10)) {
                break;
            }
            i10++;
        }
        if (i10 != -1 && (firstVisiblePosition = (i10 + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    private int B() {
        return AbstractC1099b0.z(this.f11089o) == 1 ? 0 : 1;
    }

    private int C(int i10) {
        List list = this.f11083i;
        ListView listViewA = ((C0220d) list.get(list.size() - 1)).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f11090p.getWindowVisibleDisplayFrame(rect);
        if (this.f11091q == 1) {
            return (iArr[0] + listViewA.getWidth()) + i10 > rect.right ? 0 : 1;
        }
        return iArr[0] - i10 < 0 ? 1 : 0;
    }

    private void D(g gVar) {
        C0220d c0220d;
        View viewA;
        int i10;
        int i11;
        int i12;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f11076b);
        f fVar = new f(gVar, layoutInflaterFrom, this.f11080f, f11074B);
        if (!isShowing() && this.f11096v) {
            fVar.d(true);
        } else if (isShowing()) {
            fVar.d(k.v(gVar));
        }
        int iL = k.l(fVar, null, this.f11076b, this.f11077c);
        V vX = x();
        vX.k(fVar);
        vX.D(iL);
        vX.E(this.f11088n);
        if (this.f11083i.size() > 0) {
            List list = this.f11083i;
            c0220d = (C0220d) list.get(list.size() - 1);
            viewA = A(c0220d, gVar);
        } else {
            c0220d = null;
            viewA = null;
        }
        if (viewA != null) {
            vX.T(false);
            vX.Q(null);
            int iC = C(iL);
            boolean z10 = iC == 1;
            this.f11091q = iC;
            if (Build.VERSION.SDK_INT >= 26) {
                vX.B(viewA);
                i11 = 0;
                i10 = 0;
            } else {
                int[] iArr = new int[2];
                this.f11089o.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewA.getLocationOnScreen(iArr2);
                if ((this.f11088n & 7) == 5) {
                    iArr[0] = iArr[0] + this.f11089o.getWidth();
                    iArr2[0] = iArr2[0] + viewA.getWidth();
                }
                i10 = iArr2[0] - iArr[0];
                i11 = iArr2[1] - iArr[1];
            }
            if ((this.f11088n & 5) == 5) {
                if (z10) {
                    i12 = i10 + iL;
                } else {
                    iL = viewA.getWidth();
                    i12 = i10 - iL;
                }
            } else if (z10) {
                iL = viewA.getWidth();
                i12 = i10 + iL;
            } else {
                i12 = i10 - iL;
            }
            vX.c(i12);
            vX.L(true);
            vX.g(i11);
        } else {
            if (this.f11092r) {
                vX.c(this.f11094t);
            }
            if (this.f11093s) {
                vX.g(this.f11095u);
            }
            vX.F(k());
        }
        this.f11083i.add(new C0220d(vX, gVar, this.f11091q));
        vX.show();
        ListView listViewM = vX.m();
        listViewM.setOnKeyListener(this);
        if (c0220d == null && this.f11097w && gVar.x() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(p098h.g.f28999l, (ViewGroup) listViewM, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.x());
            listViewM.addHeaderView(frameLayout, null, false);
            vX.show();
        }
    }

    private V x() {
        V v10 = new V(this.f11076b, null, this.f11078d, this.f11079e);
        v10.S(this.f11086l);
        v10.J(this);
        v10.I(this);
        v10.B(this.f11089o);
        v10.E(this.f11088n);
        v10.H(true);
        v10.G(2);
        return v10;
    }

    private int y(g gVar) {
        int size = this.f11083i.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (gVar == ((C0220d) this.f11083i.get(i10)).f11109b) {
                return i10;
            }
        }
        return -1;
    }

    private MenuItem z(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            MenuItem item = gVar.getItem(i10);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(g gVar, boolean z10) {
        int iY = y(gVar);
        if (iY < 0) {
            return;
        }
        int i10 = iY + 1;
        if (i10 < this.f11083i.size()) {
            ((C0220d) this.f11083i.get(i10)).f11109b.e(false);
        }
        C0220d c0220d = (C0220d) this.f11083i.remove(iY);
        c0220d.f11109b.O(this);
        if (this.f11075A) {
            c0220d.f11108a.R(null);
            c0220d.f11108a.C(0);
        }
        c0220d.f11108a.dismiss();
        int size = this.f11083i.size();
        if (size > 0) {
            this.f11091q = ((C0220d) this.f11083i.get(size - 1)).f11110c;
        } else {
            this.f11091q = B();
        }
        if (size != 0) {
            if (z10) {
                ((C0220d) this.f11083i.get(0)).f11109b.e(false);
                return;
            }
            return;
        }
        dismiss();
        m.a aVar = this.f11098x;
        if (aVar != null) {
            aVar.a(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f11099y;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f11099y.removeGlobalOnLayoutListener(this.f11084j);
            }
            this.f11099y = null;
        }
        this.f11090p.removeOnAttachStateChangeListener(this.f11085k);
        this.f11100z.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.m
    public void c(m.a aVar) {
        this.f11098x = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean d(r rVar) {
        for (C0220d c0220d : this.f11083i) {
            if (rVar == c0220d.f11109b) {
                c0220d.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        i(rVar);
        m.a aVar = this.f11098x;
        if (aVar != null) {
            aVar.b(rVar);
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.p
    public void dismiss() {
        int size = this.f11083i.size();
        if (size > 0) {
            C0220d[] c0220dArr = (C0220d[]) this.f11083i.toArray(new C0220d[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                C0220d c0220d = c0220dArr[i10];
                if (c0220d.f11108a.isShowing()) {
                    c0220d.f11108a.dismiss();
                }
            }
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void e(boolean z10) {
        Iterator it = this.f11083i.iterator();
        while (it.hasNext()) {
            k.w(((C0220d) it.next()).a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean f() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.k
    public void i(g gVar) {
        gVar.c(this, this.f11076b);
        if (isShowing()) {
            D(gVar);
        } else {
            this.f11082h.add(gVar);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean isShowing() {
        return this.f11083i.size() > 0 && ((C0220d) this.f11083i.get(0)).f11108a.isShowing();
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView m() {
        if (this.f11083i.isEmpty()) {
            return null;
        }
        List list = this.f11083i;
        return ((C0220d) list.get(list.size() - 1)).a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void n(View view) {
        if (this.f11089o != view) {
            this.f11089o = view;
            this.f11088n = AbstractC1131s.b(this.f11087m, AbstractC1099b0.z(view));
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        C0220d c0220d;
        int size = this.f11083i.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0220d = null;
                break;
            }
            c0220d = (C0220d) this.f11083i.get(i10);
            if (!c0220d.f11108a.isShowing()) {
                break;
            } else {
                i10++;
            }
        }
        if (c0220d != null) {
            c0220d.f11109b.e(false);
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
        this.f11096v = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void q(int i10) {
        if (this.f11087m != i10) {
            this.f11087m = i10;
            this.f11088n = AbstractC1131s.b(i10, AbstractC1099b0.z(this.f11089o));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void r(int i10) {
        this.f11092r = true;
        this.f11094t = i10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void s(PopupWindow.OnDismissListener onDismissListener) {
        this.f11100z = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.p
    public void show() {
        if (isShowing()) {
            return;
        }
        Iterator it = this.f11082h.iterator();
        while (it.hasNext()) {
            D((g) it.next());
        }
        this.f11082h.clear();
        View view = this.f11089o;
        this.f11090p = view;
        if (view != null) {
            boolean z10 = this.f11099y == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f11099y = viewTreeObserver;
            if (z10) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f11084j);
            }
            this.f11090p.addOnAttachStateChangeListener(this.f11085k);
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void t(boolean z10) {
        this.f11097w = z10;
    }

    @Override // androidx.appcompat.view.menu.k
    public void u(int i10) {
        this.f11093s = true;
        this.f11095u = i10;
    }
}
