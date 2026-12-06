package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class e extends RecyclerView.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f.i f16374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f16375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RecyclerView f16376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayoutManager f16377d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f16378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f16379f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f16380g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f16381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f16382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f16383j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f16384k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f16385l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f16386m;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f16387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f16388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f16389c;

        a() {
        }

        void a() {
            this.f16387a = -1;
            this.f16388b = 0.0f;
            this.f16389c = 0;
        }
    }

    e(f fVar) {
        this.f16375b = fVar;
        RecyclerView recyclerView = fVar.f16400j;
        this.f16376c = recyclerView;
        this.f16377d = (LinearLayoutManager) recyclerView.getLayoutManager();
        this.f16380g = new a();
        n();
    }

    private void c(int i10, float f10, int i11) {
        f.i iVar = this.f16374a;
        if (iVar != null) {
            iVar.b(i10, f10, i11);
        }
    }

    private void d(int i10) {
        f.i iVar = this.f16374a;
        if (iVar != null) {
            iVar.c(i10);
        }
    }

    private void e(int i10) {
        if ((this.f16378e == 3 && this.f16379f == 0) || this.f16379f == i10) {
            return;
        }
        this.f16379f = i10;
        f.i iVar = this.f16374a;
        if (iVar != null) {
            iVar.a(i10);
        }
    }

    private int f() {
        return this.f16377d.c2();
    }

    private boolean k() {
        int i10 = this.f16378e;
        return i10 == 1 || i10 == 4;
    }

    private void n() {
        this.f16378e = 0;
        this.f16379f = 0;
        this.f16380g.a();
        this.f16381h = -1;
        this.f16382i = -1;
        this.f16383j = false;
        this.f16384k = false;
        this.f16386m = false;
        this.f16385l = false;
    }

    private void p(boolean z10) {
        this.f16386m = z10;
        this.f16378e = z10 ? 4 : 1;
        int i10 = this.f16382i;
        if (i10 != -1) {
            this.f16381h = i10;
            this.f16382i = -1;
        } else if (this.f16381h == -1) {
            this.f16381h = f();
        }
        e(1);
    }

    private void q() {
        int top;
        a aVar = this.f16380g;
        int iC2 = this.f16377d.c2();
        aVar.f16387a = iC2;
        if (iC2 == -1) {
            aVar.a();
            return;
        }
        View viewH = this.f16377d.H(iC2);
        if (viewH == null) {
            aVar.a();
            return;
        }
        int iE0 = this.f16377d.e0(viewH);
        int iN0 = this.f16377d.n0(viewH);
        int iQ0 = this.f16377d.q0(viewH);
        int iM = this.f16377d.M(viewH);
        ViewGroup.LayoutParams layoutParams = viewH.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iE0 += marginLayoutParams.leftMargin;
            iN0 += marginLayoutParams.rightMargin;
            iQ0 += marginLayoutParams.topMargin;
            iM += marginLayoutParams.bottomMargin;
        }
        int height = viewH.getHeight() + iQ0 + iM;
        int width = viewH.getWidth() + iE0 + iN0;
        if (this.f16377d.p2() == 0) {
            top = (viewH.getLeft() - iE0) - this.f16376c.getPaddingLeft();
            if (this.f16375b.d()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewH.getTop() - iQ0) - this.f16376c.getPaddingTop();
        }
        int i10 = -top;
        aVar.f16389c = i10;
        if (i10 >= 0) {
            aVar.f16388b = height == 0 ? 0.0f : i10 / height;
        } else {
            if (!new androidx.viewpager2.widget.a(this.f16377d).d()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(aVar.f16389c)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.u
    public void a(RecyclerView recyclerView, int i10) {
        if (!(this.f16378e == 1 && this.f16379f == 1) && i10 == 1) {
            p(false);
            return;
        }
        if (k() && i10 == 2) {
            if (this.f16384k) {
                e(2);
                this.f16383j = true;
                return;
            }
            return;
        }
        if (k() && i10 == 0) {
            q();
            if (this.f16384k) {
                a aVar = this.f16380g;
                if (aVar.f16389c == 0) {
                    int i11 = this.f16381h;
                    int i12 = aVar.f16387a;
                    if (i11 != i12) {
                        d(i12);
                    }
                }
            } else {
                int i13 = this.f16380g.f16387a;
                if (i13 != -1) {
                    c(i13, 0.0f, 0);
                }
            }
            e(0);
            n();
        }
        if (this.f16378e == 2 && i10 == 0 && this.f16385l) {
            q();
            a aVar2 = this.f16380g;
            if (aVar2.f16389c == 0) {
                int i14 = this.f16382i;
                int i15 = aVar2.f16387a;
                if (i14 != i15) {
                    if (i15 == -1) {
                        i15 = 0;
                    }
                    d(i15);
                }
                e(0);
                n();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.u
    public void b(RecyclerView recyclerView, int i10, int i11) {
        a aVar;
        int i12;
        this.f16384k = true;
        q();
        if (this.f16383j) {
            this.f16383j = false;
            if (i11 > 0) {
                aVar = this.f16380g;
                if (aVar.f16389c != 0) {
                    i12 = aVar.f16387a + 1;
                } else {
                    i12 = this.f16380g.f16387a;
                }
            } else {
                if (i11 == 0) {
                    if ((i10 < 0) == this.f16375b.d()) {
                        aVar = this.f16380g;
                        if (aVar.f16389c != 0) {
                            i12 = aVar.f16387a + 1;
                        }
                    }
                }
                i12 = this.f16380g.f16387a;
            }
            this.f16382i = i12;
            if (this.f16381h != i12) {
                d(i12);
            }
        } else if (this.f16378e == 0) {
            int i13 = this.f16380g.f16387a;
            if (i13 == -1) {
                i13 = 0;
            }
            d(i13);
        }
        a aVar2 = this.f16380g;
        int i14 = aVar2.f16387a;
        if (i14 == -1) {
            i14 = 0;
        }
        c(i14, aVar2.f16388b, aVar2.f16389c);
        a aVar3 = this.f16380g;
        int i15 = aVar3.f16387a;
        int i16 = this.f16382i;
        if ((i15 == i16 || i16 == -1) && aVar3.f16389c == 0 && this.f16379f != 1) {
            e(0);
            n();
        }
    }

    double g() {
        q();
        a aVar = this.f16380g;
        return ((double) aVar.f16387a) + ((double) aVar.f16388b);
    }

    int h() {
        return this.f16379f;
    }

    boolean i() {
        return this.f16386m;
    }

    boolean j() {
        return this.f16379f == 0;
    }

    void l() {
        this.f16385l = true;
    }

    void m(int i10, boolean z10) {
        this.f16378e = z10 ? 2 : 3;
        this.f16386m = false;
        boolean z11 = this.f16382i != i10;
        this.f16382i = i10;
        e(2);
        if (z11) {
            d(i10);
        }
    }

    void o(f.i iVar) {
        this.f16374a = iVar;
    }
}
