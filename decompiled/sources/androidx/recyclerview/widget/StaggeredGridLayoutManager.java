package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.p implements RecyclerView.A.b {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private BitSet f15777B;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f15782G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f15783H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private e f15784I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f15785J;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int[] f15790O;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f[] f15793t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f15794u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    i f15795v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f15796w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f15797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final androidx.recyclerview.widget.f f15798y;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f15792s = -1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    boolean f15799z = false;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    boolean f15776A = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    int f15778C = -1;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    int f15779D = androidx.customview.widget.a.INVALID_ID;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    d f15780E = new d();

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f15781F = 2;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private final Rect f15786K = new Rect();

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private final b f15787L = new b();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private boolean f15788M = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private boolean f15789N = true;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private final Runnable f15791P = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StaggeredGridLayoutManager.this.W1();
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15801a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15802b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f15803c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f15804d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f15805e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f15806f;

        b() {
            c();
        }

        void a() {
            this.f15802b = this.f15803c ? StaggeredGridLayoutManager.this.f15794u.i() : StaggeredGridLayoutManager.this.f15794u.m();
        }

        void b(int i10) {
            if (this.f15803c) {
                this.f15802b = StaggeredGridLayoutManager.this.f15794u.i() - i10;
            } else {
                this.f15802b = StaggeredGridLayoutManager.this.f15794u.m() + i10;
            }
        }

        void c() {
            this.f15801a = -1;
            this.f15802b = androidx.customview.widget.a.INVALID_ID;
            this.f15803c = false;
            this.f15804d = false;
            this.f15805e = false;
            int[] iArr = this.f15806f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }

        void d(f[] fVarArr) {
            int length = fVarArr.length;
            int[] iArr = this.f15806f;
            if (iArr == null || iArr.length < length) {
                this.f15806f = new int[StaggeredGridLayoutManager.this.f15793t.length];
            }
            for (int i10 = 0; i10 < length; i10++) {
                this.f15806f[i10] = fVarArr[i10].p(androidx.customview.widget.a.INVALID_ID);
            }
        }
    }

    public static class c extends RecyclerView.q {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        f f15808e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f15809f;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public boolean e() {
            return this.f15809f;
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15817b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15818c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int[] f15819d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15820e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int[] f15821f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        List f15822g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f15823h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        boolean f15824i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f15825j;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        void d() {
            this.f15819d = null;
            this.f15818c = 0;
            this.f15816a = -1;
            this.f15817b = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void j() {
            this.f15819d = null;
            this.f15818c = 0;
            this.f15820e = 0;
            this.f15821f = null;
            this.f15822g = null;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f15816a);
            parcel.writeInt(this.f15817b);
            parcel.writeInt(this.f15818c);
            if (this.f15818c > 0) {
                parcel.writeIntArray(this.f15819d);
            }
            parcel.writeInt(this.f15820e);
            if (this.f15820e > 0) {
                parcel.writeIntArray(this.f15821f);
            }
            parcel.writeInt(this.f15823h ? 1 : 0);
            parcel.writeInt(this.f15824i ? 1 : 0);
            parcel.writeInt(this.f15825j ? 1 : 0);
            parcel.writeList(this.f15822g);
        }

        e(Parcel parcel) {
            this.f15816a = parcel.readInt();
            this.f15817b = parcel.readInt();
            int i10 = parcel.readInt();
            this.f15818c = i10;
            if (i10 > 0) {
                int[] iArr = new int[i10];
                this.f15819d = iArr;
                parcel.readIntArray(iArr);
            }
            int i11 = parcel.readInt();
            this.f15820e = i11;
            if (i11 > 0) {
                int[] iArr2 = new int[i11];
                this.f15821f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f15823h = parcel.readInt() == 1;
            this.f15824i = parcel.readInt() == 1;
            this.f15825j = parcel.readInt() == 1;
            this.f15822g = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f15818c = eVar.f15818c;
            this.f15816a = eVar.f15816a;
            this.f15817b = eVar.f15817b;
            this.f15819d = eVar.f15819d;
            this.f15820e = eVar.f15820e;
            this.f15821f = eVar.f15821f;
            this.f15823h = eVar.f15823h;
            this.f15824i = eVar.f15824i;
            this.f15825j = eVar.f15825j;
            this.f15822g = eVar.f15822g;
        }
    }

    class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ArrayList f15826a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15827b = androidx.customview.widget.a.INVALID_ID;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15828c = androidx.customview.widget.a.INVALID_ID;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15829d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final int f15830e;

        f(int i10) {
            this.f15830e = i10;
        }

        void a(View view) {
            c cVarN = n(view);
            cVarN.f15808e = this;
            this.f15826a.add(view);
            this.f15828c = androidx.customview.widget.a.INVALID_ID;
            if (this.f15826a.size() == 1) {
                this.f15827b = androidx.customview.widget.a.INVALID_ID;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f15829d += StaggeredGridLayoutManager.this.f15794u.e(view);
            }
        }

        void b(boolean z10, int i10) {
            int iL = z10 ? l(androidx.customview.widget.a.INVALID_ID) : p(androidx.customview.widget.a.INVALID_ID);
            e();
            if (iL == Integer.MIN_VALUE) {
                return;
            }
            if (!z10 || iL >= StaggeredGridLayoutManager.this.f15794u.i()) {
                if (z10 || iL <= StaggeredGridLayoutManager.this.f15794u.m()) {
                    if (i10 != Integer.MIN_VALUE) {
                        iL += i10;
                    }
                    this.f15828c = iL;
                    this.f15827b = iL;
                }
            }
        }

        void c() {
            d.a aVarF;
            ArrayList arrayList = this.f15826a;
            View view = (View) arrayList.get(arrayList.size() - 1);
            c cVarN = n(view);
            this.f15828c = StaggeredGridLayoutManager.this.f15794u.d(view);
            if (cVarN.f15809f && (aVarF = StaggeredGridLayoutManager.this.f15780E.f(cVarN.a())) != null && aVarF.f15813b == 1) {
                this.f15828c += aVarF.d(this.f15830e);
            }
        }

        void d() {
            d.a aVarF;
            View view = (View) this.f15826a.get(0);
            c cVarN = n(view);
            this.f15827b = StaggeredGridLayoutManager.this.f15794u.g(view);
            if (cVarN.f15809f && (aVarF = StaggeredGridLayoutManager.this.f15780E.f(cVarN.a())) != null && aVarF.f15813b == -1) {
                this.f15827b -= aVarF.d(this.f15830e);
            }
        }

        void e() {
            this.f15826a.clear();
            q();
            this.f15829d = 0;
        }

        public int f() {
            return StaggeredGridLayoutManager.this.f15799z ? i(this.f15826a.size() - 1, -1, true) : i(0, this.f15826a.size(), true);
        }

        public int g() {
            return StaggeredGridLayoutManager.this.f15799z ? i(0, this.f15826a.size(), true) : i(this.f15826a.size() - 1, -1, true);
        }

        int h(int i10, int i11, boolean z10, boolean z11, boolean z12) {
            int iM = StaggeredGridLayoutManager.this.f15794u.m();
            int i12 = StaggeredGridLayoutManager.this.f15794u.i();
            int i13 = i11 > i10 ? 1 : -1;
            while (i10 != i11) {
                View view = (View) this.f15826a.get(i10);
                int iG = StaggeredGridLayoutManager.this.f15794u.g(view);
                int iD = StaggeredGridLayoutManager.this.f15794u.d(view);
                boolean z13 = false;
                boolean z14 = !z12 ? iG >= i12 : iG > i12;
                if (!z12 ? iD > iM : iD >= iM) {
                    z13 = true;
                }
                if (z14 && z13) {
                    if (z10 && z11) {
                        if (iG >= iM && iD <= i12) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    } else {
                        if (z11) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                        if (iG < iM || iD > i12) {
                            return StaggeredGridLayoutManager.this.l0(view);
                        }
                    }
                }
                i10 += i13;
            }
            return -1;
        }

        int i(int i10, int i11, boolean z10) {
            return h(i10, i11, false, false, z10);
        }

        public int j() {
            return this.f15829d;
        }

        int k() {
            int i10 = this.f15828c;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            c();
            return this.f15828c;
        }

        int l(int i10) {
            int i11 = this.f15828c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f15826a.size() == 0) {
                return i10;
            }
            c();
            return this.f15828c;
        }

        public View m(int i10, int i11) {
            View view = null;
            if (i11 != -1) {
                int size = this.f15826a.size() - 1;
                while (size >= 0) {
                    View view2 = (View) this.f15826a.get(size);
                    StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
                    if (staggeredGridLayoutManager.f15799z && staggeredGridLayoutManager.l0(view2) >= i10) {
                        break;
                    }
                    StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                    if ((!staggeredGridLayoutManager2.f15799z && staggeredGridLayoutManager2.l0(view2) <= i10) || !view2.hasFocusable()) {
                        break;
                    }
                    size--;
                    view = view2;
                }
                return view;
            }
            int size2 = this.f15826a.size();
            int i12 = 0;
            while (i12 < size2) {
                View view3 = (View) this.f15826a.get(i12);
                StaggeredGridLayoutManager staggeredGridLayoutManager3 = StaggeredGridLayoutManager.this;
                if (staggeredGridLayoutManager3.f15799z && staggeredGridLayoutManager3.l0(view3) <= i10) {
                    break;
                }
                StaggeredGridLayoutManager staggeredGridLayoutManager4 = StaggeredGridLayoutManager.this;
                if ((!staggeredGridLayoutManager4.f15799z && staggeredGridLayoutManager4.l0(view3) >= i10) || !view3.hasFocusable()) {
                    break;
                }
                i12++;
                view = view3;
            }
            return view;
        }

        c n(View view) {
            return (c) view.getLayoutParams();
        }

        int o() {
            int i10 = this.f15827b;
            if (i10 != Integer.MIN_VALUE) {
                return i10;
            }
            d();
            return this.f15827b;
        }

        int p(int i10) {
            int i11 = this.f15827b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f15826a.size() == 0) {
                return i10;
            }
            d();
            return this.f15827b;
        }

        void q() {
            this.f15827b = androidx.customview.widget.a.INVALID_ID;
            this.f15828c = androidx.customview.widget.a.INVALID_ID;
        }

        void r(int i10) {
            int i11 = this.f15827b;
            if (i11 != Integer.MIN_VALUE) {
                this.f15827b = i11 + i10;
            }
            int i12 = this.f15828c;
            if (i12 != Integer.MIN_VALUE) {
                this.f15828c = i12 + i10;
            }
        }

        void s() {
            int size = this.f15826a.size();
            View view = (View) this.f15826a.remove(size - 1);
            c cVarN = n(view);
            cVarN.f15808e = null;
            if (cVarN.c() || cVarN.b()) {
                this.f15829d -= StaggeredGridLayoutManager.this.f15794u.e(view);
            }
            if (size == 1) {
                this.f15827b = androidx.customview.widget.a.INVALID_ID;
            }
            this.f15828c = androidx.customview.widget.a.INVALID_ID;
        }

        void t() {
            View view = (View) this.f15826a.remove(0);
            c cVarN = n(view);
            cVarN.f15808e = null;
            if (this.f15826a.size() == 0) {
                this.f15828c = androidx.customview.widget.a.INVALID_ID;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f15829d -= StaggeredGridLayoutManager.this.f15794u.e(view);
            }
            this.f15827b = androidx.customview.widget.a.INVALID_ID;
        }

        void u(View view) {
            c cVarN = n(view);
            cVarN.f15808e = this;
            this.f15826a.add(0, view);
            this.f15827b = androidx.customview.widget.a.INVALID_ID;
            if (this.f15826a.size() == 1) {
                this.f15828c = androidx.customview.widget.a.INVALID_ID;
            }
            if (cVarN.c() || cVarN.b()) {
                this.f15829d += StaggeredGridLayoutManager.this.f15794u.e(view);
            }
        }

        void v(int i10) {
            this.f15827b = i10;
            this.f15828c = i10;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        RecyclerView.p.d dVarM0 = RecyclerView.p.m0(context, attributeSet, i10, i11);
        L2(dVarM0.f15751a);
        N2(dVarM0.f15752b);
        M2(dVarM0.f15753c);
        this.f15798y = new androidx.recyclerview.widget.f();
        e2();
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0155  */
    private void A2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        boolean z11;
        e eVar;
        b bVar = this.f15787L;
        if (!(this.f15784I == null && this.f15778C == -1) && b10.b() == 0) {
            o1(wVar);
            bVar.c();
            return;
        }
        boolean z12 = (bVar.f15805e && this.f15778C == -1 && this.f15784I == null) ? false : true;
        if (z12) {
            bVar.c();
            if (this.f15784I != null) {
                R1(bVar);
            } else {
                I2();
                bVar.f15803c = this.f15776A;
            }
            R2(b10, bVar);
            bVar.f15805e = true;
        }
        if (this.f15784I == null && this.f15778C == -1 && (bVar.f15803c != this.f15782G || x2() != this.f15783H)) {
            this.f15780E.b();
            bVar.f15804d = true;
        }
        if (O() > 0 && ((eVar = this.f15784I) == null || eVar.f15818c < 1)) {
            if (bVar.f15804d) {
                for (int i10 = 0; i10 < this.f15792s; i10++) {
                    this.f15793t[i10].e();
                    int i11 = bVar.f15802b;
                    if (i11 != Integer.MIN_VALUE) {
                        this.f15793t[i10].v(i11);
                    }
                }
            } else if (z12 || this.f15787L.f15806f == null) {
                for (int i12 = 0; i12 < this.f15792s; i12++) {
                    this.f15793t[i12].b(this.f15776A, bVar.f15802b);
                }
                this.f15787L.d(this.f15793t);
            } else {
                for (int i13 = 0; i13 < this.f15792s; i13++) {
                    f fVar = this.f15793t[i13];
                    fVar.e();
                    fVar.v(this.f15787L.f15806f[i13]);
                }
            }
        }
        B(wVar);
        this.f15798y.f15951a = false;
        this.f15788M = false;
        T2(this.f15795v.n());
        S2(bVar.f15801a, b10);
        if (bVar.f15803c) {
            K2(-1);
            f2(wVar, this.f15798y, b10);
            K2(1);
            androidx.recyclerview.widget.f fVar2 = this.f15798y;
            fVar2.f15953c = bVar.f15801a + fVar2.f15954d;
            f2(wVar, fVar2, b10);
        } else {
            K2(1);
            f2(wVar, this.f15798y, b10);
            K2(-1);
            androidx.recyclerview.widget.f fVar3 = this.f15798y;
            fVar3.f15953c = bVar.f15801a + fVar3.f15954d;
            f2(wVar, fVar3, b10);
        }
        H2();
        if (O() > 0) {
            if (this.f15776A) {
                l2(wVar, b10, true);
                m2(wVar, b10, false);
            } else {
                m2(wVar, b10, true);
                l2(wVar, b10, false);
            }
        }
        if (z10 && !b10.e() && this.f15781F != 0 && O() > 0 && (this.f15788M || v2() != null)) {
            s1(this.f15791P);
            z11 = W1();
        }
        if (b10.e()) {
            this.f15787L.c();
        }
        this.f15782G = bVar.f15803c;
        this.f15783H = x2();
        if (z11) {
            this.f15787L.c();
            A2(wVar, b10, false);
        }
    }

    private boolean B2(int i10) {
        if (this.f15796w == 0) {
            return (i10 == -1) != this.f15776A;
        }
        return ((i10 == -1) == this.f15776A) == x2();
    }

    private void D2(View view) {
        for (int i10 = this.f15792s - 1; i10 >= 0; i10--) {
            this.f15793t[i10].u(view);
        }
    }

    private void E2(RecyclerView.w wVar, androidx.recyclerview.widget.f fVar) {
        int iMin;
        if (!fVar.f15951a || fVar.f15959i) {
            return;
        }
        if (fVar.f15952b == 0) {
            if (fVar.f15955e == -1) {
                F2(wVar, fVar.f15957g);
                return;
            } else {
                G2(wVar, fVar.f15956f);
                return;
            }
        }
        if (fVar.f15955e == -1) {
            int i10 = fVar.f15956f;
            int iQ2 = i10 - q2(i10);
            F2(wVar, iQ2 < 0 ? fVar.f15957g : fVar.f15957g - Math.min(iQ2, fVar.f15952b));
        } else {
            int iR2 = r2(fVar.f15957g) - fVar.f15957g;
            if (iR2 < 0) {
                iMin = fVar.f15956f;
            } else {
                iMin = Math.min(iR2, fVar.f15952b) + fVar.f15956f;
            }
            G2(wVar, iMin);
        }
    }

    private void F2(RecyclerView.w wVar, int i10) {
        for (int iO = O() - 1; iO >= 0; iO--) {
            View viewN = N(iO);
            if (this.f15794u.g(viewN) < i10 || this.f15794u.q(viewN) < i10) {
                return;
            }
            c cVar = (c) viewN.getLayoutParams();
            if (cVar.f15809f) {
                for (int i11 = 0; i11 < this.f15792s; i11++) {
                    if (this.f15793t[i11].f15826a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f15792s; i12++) {
                    this.f15793t[i12].s();
                }
            } else if (cVar.f15808e.f15826a.size() == 1) {
                return;
            } else {
                cVar.f15808e.s();
            }
            q1(viewN, wVar);
        }
    }

    private void G2(RecyclerView.w wVar, int i10) {
        while (O() > 0) {
            View viewN = N(0);
            if (this.f15794u.d(viewN) > i10 || this.f15794u.p(viewN) > i10) {
                return;
            }
            c cVar = (c) viewN.getLayoutParams();
            if (cVar.f15809f) {
                for (int i11 = 0; i11 < this.f15792s; i11++) {
                    if (this.f15793t[i11].f15826a.size() == 1) {
                        return;
                    }
                }
                for (int i12 = 0; i12 < this.f15792s; i12++) {
                    this.f15793t[i12].t();
                }
            } else if (cVar.f15808e.f15826a.size() == 1) {
                return;
            } else {
                cVar.f15808e.t();
            }
            q1(viewN, wVar);
        }
    }

    private void H2() {
        if (this.f15795v.k() == 1073741824) {
            return;
        }
        int iO = O();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < iO; i10++) {
            View viewN = N(i10);
            float fE = this.f15795v.e(viewN);
            if (fE >= fMax) {
                if (((c) viewN.getLayoutParams()).e()) {
                    fE = (fE * 1.0f) / this.f15792s;
                }
                fMax = Math.max(fMax, fE);
            }
        }
        int i11 = this.f15797x;
        int iRound = Math.round(fMax * this.f15792s);
        if (this.f15795v.k() == Integer.MIN_VALUE) {
            iRound = Math.min(iRound, this.f15795v.n());
        }
        T2(iRound);
        if (this.f15797x == i11) {
            return;
        }
        for (int i12 = 0; i12 < iO; i12++) {
            View viewN2 = N(i12);
            c cVar = (c) viewN2.getLayoutParams();
            if (!cVar.f15809f) {
                if (x2() && this.f15796w == 1) {
                    int i13 = this.f15792s;
                    int i14 = cVar.f15808e.f15830e;
                    viewN2.offsetLeftAndRight(((-((i13 - 1) - i14)) * this.f15797x) - ((-((i13 - 1) - i14)) * i11));
                } else {
                    int i15 = cVar.f15808e.f15830e;
                    int i16 = this.f15797x * i15;
                    int i17 = i15 * i11;
                    if (this.f15796w == 1) {
                        viewN2.offsetLeftAndRight(i16 - i17);
                    } else {
                        viewN2.offsetTopAndBottom(i16 - i17);
                    }
                }
            }
        }
    }

    private void I2() {
        if (this.f15796w == 1 || !x2()) {
            this.f15776A = this.f15799z;
        } else {
            this.f15776A = !this.f15799z;
        }
    }

    private void K2(int i10) {
        androidx.recyclerview.widget.f fVar = this.f15798y;
        fVar.f15955e = i10;
        fVar.f15954d = this.f15776A != (i10 == -1) ? -1 : 1;
    }

    private void O2(int i10, int i11) {
        for (int i12 = 0; i12 < this.f15792s; i12++) {
            if (!this.f15793t[i12].f15826a.isEmpty()) {
                U2(this.f15793t[i12], i10, i11);
            }
        }
    }

    private boolean P2(RecyclerView.B b10, b bVar) {
        bVar.f15801a = this.f15782G ? k2(b10.b()) : g2(b10.b());
        bVar.f15802b = androidx.customview.widget.a.INVALID_ID;
        return true;
    }

    private void Q1(View view) {
        for (int i10 = this.f15792s - 1; i10 >= 0; i10--) {
            this.f15793t[i10].a(view);
        }
    }

    private void R1(b bVar) {
        e eVar = this.f15784I;
        int i10 = eVar.f15818c;
        if (i10 > 0) {
            if (i10 == this.f15792s) {
                for (int i11 = 0; i11 < this.f15792s; i11++) {
                    this.f15793t[i11].e();
                    e eVar2 = this.f15784I;
                    int i12 = eVar2.f15819d[i11];
                    if (i12 != Integer.MIN_VALUE) {
                        i12 += eVar2.f15824i ? this.f15794u.i() : this.f15794u.m();
                    }
                    this.f15793t[i11].v(i12);
                }
            } else {
                eVar.j();
                e eVar3 = this.f15784I;
                eVar3.f15816a = eVar3.f15817b;
            }
        }
        e eVar4 = this.f15784I;
        this.f15783H = eVar4.f15825j;
        M2(eVar4.f15823h);
        I2();
        e eVar5 = this.f15784I;
        int i13 = eVar5.f15816a;
        if (i13 != -1) {
            this.f15778C = i13;
            bVar.f15803c = eVar5.f15824i;
        } else {
            bVar.f15803c = this.f15776A;
        }
        if (eVar5.f15820e > 1) {
            d dVar = this.f15780E;
            dVar.f15810a = eVar5.f15821f;
            dVar.f15811b = eVar5.f15822g;
        }
    }

    private void S2(int i10, RecyclerView.B b10) {
        int iN;
        int iN2;
        int iC;
        androidx.recyclerview.widget.f fVar = this.f15798y;
        boolean z10 = false;
        fVar.f15952b = 0;
        fVar.f15953c = i10;
        if (!B0() || (iC = b10.c()) == -1) {
            iN = 0;
            iN2 = 0;
        } else {
            if (this.f15776A == (iC < i10)) {
                iN = this.f15794u.n();
                iN2 = 0;
            } else {
                iN2 = this.f15794u.n();
                iN = 0;
            }
        }
        if (R()) {
            this.f15798y.f15956f = this.f15794u.m() - iN2;
            this.f15798y.f15957g = this.f15794u.i() + iN;
        } else {
            this.f15798y.f15957g = this.f15794u.h() + iN;
            this.f15798y.f15956f = -iN2;
        }
        androidx.recyclerview.widget.f fVar2 = this.f15798y;
        fVar2.f15958h = false;
        fVar2.f15951a = true;
        if (this.f15794u.k() == 0 && this.f15794u.h() == 0) {
            z10 = true;
        }
        fVar2.f15959i = z10;
    }

    private void U1(View view, c cVar, androidx.recyclerview.widget.f fVar) {
        if (fVar.f15955e == 1) {
            if (cVar.f15809f) {
                Q1(view);
                return;
            } else {
                cVar.f15808e.a(view);
                return;
            }
        }
        if (cVar.f15809f) {
            D2(view);
        } else {
            cVar.f15808e.u(view);
        }
    }

    private void U2(f fVar, int i10, int i11) {
        int iJ = fVar.j();
        if (i10 == -1) {
            if (fVar.o() + iJ <= i11) {
                this.f15777B.set(fVar.f15830e, false);
            }
        } else if (fVar.k() - iJ >= i11) {
            this.f15777B.set(fVar.f15830e, false);
        }
    }

    private int V1(int i10) {
        if (O() == 0) {
            return this.f15776A ? 1 : -1;
        }
        return (i10 < n2()) != this.f15776A ? -1 : 1;
    }

    private int V2(int i10, int i11, int i12) {
        int mode;
        return (!(i11 == 0 && i12 == 0) && ((mode = View.MeasureSpec.getMode(i10)) == Integer.MIN_VALUE || mode == 1073741824)) ? View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode) : i10;
    }

    private boolean X1(f fVar) {
        if (this.f15776A) {
            if (fVar.k() < this.f15794u.i()) {
                ArrayList arrayList = fVar.f15826a;
                return !fVar.n((View) arrayList.get(arrayList.size() - 1)).f15809f;
            }
        } else if (fVar.o() > this.f15794u.m()) {
            return !fVar.n((View) fVar.f15826a.get(0)).f15809f;
        }
        return false;
    }

    private int Y1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        return l.a(b10, this.f15794u, i2(!this.f15789N), h2(!this.f15789N), this, this.f15789N);
    }

    private int Z1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        return l.b(b10, this.f15794u, i2(!this.f15789N), h2(!this.f15789N), this, this.f15789N, this.f15776A);
    }

    private int a2(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        return l.c(b10, this.f15794u, i2(!this.f15789N), h2(!this.f15789N), this, this.f15789N);
    }

    private int b2(int i10) {
        if (i10 == 1) {
            return (this.f15796w != 1 && x2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f15796w != 1 && x2()) ? -1 : 1;
        }
        if (i10 == 17) {
            if (this.f15796w == 0) {
                return -1;
            }
            return androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 == 33) {
            if (this.f15796w == 1) {
                return -1;
            }
            return androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 == 66) {
            if (this.f15796w == 0) {
                return 1;
            }
            return androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 == 130 && this.f15796w == 1) {
            return 1;
        }
        return androidx.customview.widget.a.INVALID_ID;
    }

    private d.a c2(int i10) {
        d.a aVar = new d.a();
        aVar.f15814c = new int[this.f15792s];
        for (int i11 = 0; i11 < this.f15792s; i11++) {
            aVar.f15814c[i11] = i10 - this.f15793t[i11].l(i10);
        }
        return aVar;
    }

    private d.a d2(int i10) {
        d.a aVar = new d.a();
        aVar.f15814c = new int[this.f15792s];
        for (int i11 = 0; i11 < this.f15792s; i11++) {
            aVar.f15814c[i11] = this.f15793t[i11].p(i10) - i10;
        }
        return aVar;
    }

    private void e2() {
        this.f15794u = i.b(this, this.f15796w);
        this.f15795v = i.b(this, 1 - this.f15796w);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.recyclerview.widget.RecyclerView$p, androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.recyclerview.widget.StaggeredGridLayoutManager] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v5 */
    private int f2(RecyclerView.w wVar, androidx.recyclerview.widget.f fVar, RecyclerView.B b10) {
        int i10;
        int iP2;
        f fVarT2;
        int iS2;
        int iE;
        int iM;
        int iE2;
        ?? r10;
        StaggeredGridLayoutManager staggeredGridLayoutManager = this;
        ?? r11 = 0;
        staggeredGridLayoutManager.f15777B.set(0, staggeredGridLayoutManager.f15792s, true);
        if (staggeredGridLayoutManager.f15798y.f15959i) {
            i10 = fVar.f15955e == 1 ? ViewDefaults.NUMBER_OF_LINES : androidx.customview.widget.a.INVALID_ID;
        } else {
            i10 = fVar.f15955e == 1 ? fVar.f15957g + fVar.f15952b : fVar.f15956f - fVar.f15952b;
        }
        int i11 = i10;
        staggeredGridLayoutManager.O2(fVar.f15955e, i11);
        int i12 = staggeredGridLayoutManager.f15776A ? staggeredGridLayoutManager.f15794u.i() : staggeredGridLayoutManager.f15794u.m();
        boolean z10 = false;
        ?? r12 = staggeredGridLayoutManager;
        while (fVar.a(b10) && (r12.f15798y.f15959i || !r12.f15777B.isEmpty())) {
            View viewB = fVar.b(wVar);
            c cVar = (c) viewB.getLayoutParams();
            int iA = cVar.a();
            int iG = r12.f15780E.g(iA);
            ?? r13 = iG == -1 ? 1 : r11;
            if (r13 != 0) {
                fVarT2 = cVar.f15809f ? r12.f15793t[r11] : r12.t2(fVar);
                r12.f15780E.n(iA, fVarT2);
            } else {
                fVarT2 = r12.f15793t[iG];
            }
            f fVar2 = fVarT2;
            cVar.f15808e = fVar2;
            if (fVar.f15955e == 1) {
                r12.i(viewB);
            } else {
                r12.j(viewB, r11);
            }
            r12.z2(viewB, cVar, r11);
            if (fVar.f15955e == 1) {
                iE = cVar.f15809f ? r12.p2(i12) : fVar2.l(i12);
                iS2 = r12.f15794u.e(viewB) + iE;
                if (r13 != 0 && cVar.f15809f) {
                    d.a aVarC2 = r12.c2(iE);
                    aVarC2.f15813b = -1;
                    aVarC2.f15812a = iA;
                    r12.f15780E.a(aVarC2);
                }
            } else {
                iS2 = cVar.f15809f ? r12.s2(i12) : fVar2.p(i12);
                iE = iS2 - r12.f15794u.e(viewB);
                if (r13 != 0 && cVar.f15809f) {
                    d.a aVarD2 = r12.d2(iS2);
                    aVarD2.f15813b = 1;
                    aVarD2.f15812a = iA;
                    r12.f15780E.a(aVarD2);
                }
            }
            if (cVar.f15809f && fVar.f15954d == -1) {
                if (r13 != 0) {
                    r12.f15788M = true;
                } else {
                    if (!(fVar.f15955e == 1 ? r12.S1() : r12.T1())) {
                        d.a aVarF = r12.f15780E.f(iA);
                        if (aVarF != null) {
                            aVarF.f15815d = true;
                        }
                        r12.f15788M = true;
                    }
                }
            }
            r12.U1(viewB, cVar, fVar);
            if (r12.x2() && r12.f15796w == 1) {
                iE2 = cVar.f15809f ? r12.f15795v.i() : r12.f15795v.i() - (((r12.f15792s - 1) - fVar2.f15830e) * r12.f15797x);
                iM = iE2 - r12.f15795v.e(viewB);
            } else {
                iM = cVar.f15809f ? r12.f15795v.m() : (fVar2.f15830e * r12.f15797x) + r12.f15795v.m();
                iE2 = r12.f15795v.e(viewB) + iM;
            }
            int i13 = iE2;
            int i14 = iM;
            if (r12.f15796w == 1) {
                r12.D0(viewB, i14, iE, i13, iS2);
                r10 = this;
            } else {
                r12.D0(viewB, iE, i14, iS2, i13);
                r10 = r12;
            }
            if (cVar.f15809f) {
                r10.O2(r10.f15798y.f15955e, i11);
            } else {
                r10.U2(fVar2, r10.f15798y.f15955e, i11);
            }
            r10.E2(wVar, r10.f15798y);
            if (r10.f15798y.f15958h && viewB.hasFocusable()) {
                if (cVar.f15809f) {
                    r10.f15777B.clear();
                } else {
                    r10.f15777B.set(fVar2.f15830e, false);
                }
            }
            z10 = true;
            r11 = 0;
            r12 = r10;
        }
        if (!z10) {
            r12.E2(wVar, r12.f15798y);
        }
        if (r12.f15798y.f15955e == -1) {
            iP2 = r12.f15794u.m() - r12.s2(r12.f15794u.m());
        } else {
            iP2 = r12.p2(r12.f15794u.i()) - r12.f15794u.i();
        }
        if (iP2 > 0) {
            return Math.min(fVar.f15952b, iP2);
        }
        return 0;
    }

    private int g2(int i10) {
        int iO = O();
        for (int i11 = 0; i11 < iO; i11++) {
            int iL0 = l0(N(i11));
            if (iL0 >= 0 && iL0 < i10) {
                return iL0;
            }
        }
        return 0;
    }

    private int k2(int i10) {
        for (int iO = O() - 1; iO >= 0; iO--) {
            int iL0 = l0(N(iO));
            if (iL0 >= 0 && iL0 < i10) {
                return iL0;
            }
        }
        return 0;
    }

    private void l2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int i10;
        int iP2 = p2(androidx.customview.widget.a.INVALID_ID);
        if (iP2 != Integer.MIN_VALUE && (i10 = this.f15794u.i() - iP2) > 0) {
            int i11 = i10 - (-J2(-i10, wVar, b10));
            if (!z10 || i11 <= 0) {
                return;
            }
            this.f15794u.r(i11);
        }
    }

    private void m2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iM;
        int iS2 = s2(ViewDefaults.NUMBER_OF_LINES);
        if (iS2 != Integer.MAX_VALUE && (iM = iS2 - this.f15794u.m()) > 0) {
            int iJ2 = iM - J2(iM, wVar, b10);
            if (!z10 || iJ2 <= 0) {
                return;
            }
            this.f15794u.r(-iJ2);
        }
    }

    private int p2(int i10) {
        int iL = this.f15793t[0].l(i10);
        for (int i11 = 1; i11 < this.f15792s; i11++) {
            int iL2 = this.f15793t[i11].l(i10);
            if (iL2 > iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int q2(int i10) {
        int iP = this.f15793t[0].p(i10);
        for (int i11 = 1; i11 < this.f15792s; i11++) {
            int iP2 = this.f15793t[i11].p(i10);
            if (iP2 > iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private int r2(int i10) {
        int iL = this.f15793t[0].l(i10);
        for (int i11 = 1; i11 < this.f15792s; i11++) {
            int iL2 = this.f15793t[i11].l(i10);
            if (iL2 < iL) {
                iL = iL2;
            }
        }
        return iL;
    }

    private int s2(int i10) {
        int iP = this.f15793t[0].p(i10);
        for (int i11 = 1; i11 < this.f15792s; i11++) {
            int iP2 = this.f15793t[i11].p(i10);
            if (iP2 < iP) {
                iP = iP2;
            }
        }
        return iP;
    }

    private f t2(androidx.recyclerview.widget.f fVar) {
        int i10;
        int i11;
        int i12;
        if (B2(fVar.f15955e)) {
            i11 = this.f15792s - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = this.f15792s;
            i11 = 0;
            i12 = 1;
        }
        f fVar2 = null;
        if (fVar.f15955e == 1) {
            int iM = this.f15794u.m();
            int i13 = ViewDefaults.NUMBER_OF_LINES;
            while (i11 != i10) {
                f fVar3 = this.f15793t[i11];
                int iL = fVar3.l(iM);
                if (iL < i13) {
                    fVar2 = fVar3;
                    i13 = iL;
                }
                i11 += i12;
            }
            return fVar2;
        }
        int i14 = this.f15794u.i();
        int i15 = androidx.customview.widget.a.INVALID_ID;
        while (i11 != i10) {
            f fVar4 = this.f15793t[i11];
            int iP = fVar4.p(i14);
            if (iP > i15) {
                fVar2 = fVar4;
                i15 = iP;
            }
            i11 += i12;
        }
        return fVar2;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x002c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:27:0x004e  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private void u2(int i10, int i11, int i12) {
        int i13;
        int i14;
        int iO2;
        int iO3 = this.f15776A ? o2() : n2();
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
            }
            this.f15780E.h(i14);
            if (i12 != 1) {
                this.f15780E.j(i10, i11);
            } else if (i12 != 2) {
                this.f15780E.k(i10, i11);
            } else if (i12 == 8) {
                this.f15780E.k(i10, 1);
                this.f15780E.j(i11, 1);
            }
            if (i13 <= iO3) {
                return;
            }
            if (this.f15776A) {
                iO2 = n2();
            } else {
                iO2 = o2();
            }
            if (i14 <= iO2) {
                x1();
            }
        }
        i13 = i10 + i11;
        i14 = i10;
        this.f15780E.h(i14);
        if (i12 != 1) {
            this.f15780E.j(i10, i11);
        } else if (i12 != 2) {
            this.f15780E.k(i10, i11);
        } else if (i12 == 8) {
            this.f15780E.k(i10, 1);
            this.f15780E.j(i11, 1);
        }
        if (i13 <= iO3) {
            return;
        }
        if (this.f15776A) {
            iO2 = n2();
        } else {
            iO2 = o2();
        }
        if (i14 <= iO2) {
            x1();
        }
    }

    private void y2(View view, int i10, int i11, boolean z10) {
        o(view, this.f15786K);
        c cVar = (c) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) cVar).leftMargin;
        Rect rect = this.f15786K;
        int iV2 = V2(i10, i12 + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int i13 = ((ViewGroup.MarginLayoutParams) cVar).topMargin;
        Rect rect2 = this.f15786K;
        int iV3 = V2(i11, i13 + rect2.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect2.bottom);
        if (z10 ? L1(view, iV2, iV3, cVar) : J1(view, iV2, iV3, cVar)) {
            view.measure(iV2, iV3);
        }
    }

    private void z2(View view, c cVar, boolean z10) {
        if (cVar.f15809f) {
            if (this.f15796w == 1) {
                y2(view, this.f15785J, RecyclerView.p.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
                return;
            } else {
                y2(view, RecyclerView.p.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), this.f15785J, z10);
                return;
            }
        }
        if (this.f15796w == 1) {
            y2(view, RecyclerView.p.P(this.f15797x, t0(), 0, ((ViewGroup.MarginLayoutParams) cVar).width, false), RecyclerView.p.P(b0(), c0(), k0() + h0(), ((ViewGroup.MarginLayoutParams) cVar).height, true), z10);
        } else {
            y2(view, RecyclerView.p.P(s0(), t0(), i0() + j0(), ((ViewGroup.MarginLayoutParams) cVar).width, true), RecyclerView.p.P(this.f15797x, c0(), 0, ((ViewGroup.MarginLayoutParams) cVar).height, false), z10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.B b10) {
        return a2(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        return J2(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        e eVar = this.f15784I;
        if (eVar != null && eVar.f15816a != i10) {
            eVar.d();
        }
        this.f15778C = i10;
        this.f15779D = androidx.customview.widget.a.INVALID_ID;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        return J2(i10, wVar, b10);
    }

    void C2(int i10, RecyclerView.B b10) {
        int iN2;
        int i11;
        if (i10 > 0) {
            iN2 = o2();
            i11 = 1;
        } else {
            iN2 = n2();
            i11 = -1;
        }
        this.f15798y.f15951a = true;
        S2(iN2, b10);
        K2(i11);
        androidx.recyclerview.widget.f fVar = this.f15798y;
        fVar.f15953c = iN2 + fVar.f15954d;
        fVar.f15952b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G0(int i10) {
        super.G0(i10);
        for (int i11 = 0; i11 < this.f15792s; i11++) {
            this.f15793t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void G1(Rect rect, int i10, int i11) {
        int iS;
        int iS2;
        int iI0 = i0() + j0();
        int iK0 = k0() + h0();
        if (this.f15796w == 1) {
            iS2 = RecyclerView.p.s(i11, rect.height() + iK0, f0());
            iS = RecyclerView.p.s(i10, (this.f15797x * this.f15792s) + iI0, g0());
        } else {
            iS = RecyclerView.p.s(i10, rect.width() + iI0, g0());
            iS2 = RecyclerView.p.s(i11, (this.f15797x * this.f15792s) + iK0, f0());
        }
        F1(iS, iS2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void H0(int i10) {
        super.H0(i10);
        for (int i11 = 0; i11 < this.f15792s; i11++) {
            this.f15793t[i11].r(i10);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return this.f15796w == 0 ? new c(-2, -1) : new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void I0(RecyclerView.h hVar, RecyclerView.h hVar2) {
        this.f15780E.b();
        for (int i10 = 0; i10 < this.f15792s; i10++) {
            this.f15793t[i10].e();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q J(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    int J2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        C2(i10, b10);
        int iF2 = f2(wVar, this.f15798y, b10);
        if (this.f15798y.f15952b >= iF2) {
            i10 = i10 < 0 ? -iF2 : iF2;
        }
        this.f15794u.r(-i10);
        this.f15782G = this.f15776A;
        androidx.recyclerview.widget.f fVar = this.f15798y;
        fVar.f15952b = 0;
        E2(wVar, fVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new c((ViewGroup.MarginLayoutParams) layoutParams) : new c(layoutParams);
    }

    public void L2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        l(null);
        if (i10 == this.f15796w) {
            return;
        }
        this.f15796w = i10;
        i iVar = this.f15794u;
        this.f15794u = this.f15795v;
        this.f15795v = iVar;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.M0(recyclerView, wVar);
        s1(this.f15791P);
        for (int i10 = 0; i10 < this.f15792s; i10++) {
            this.f15793t[i10].e();
        }
        recyclerView.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        N1(gVar);
    }

    public void M2(boolean z10) {
        l(null);
        e eVar = this.f15784I;
        if (eVar != null && eVar.f15823h != z10) {
            eVar.f15823h = z10;
        }
        this.f15799z = z10;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View N0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        View viewG;
        View viewM;
        if (O() == 0 || (viewG = G(view)) == null) {
            return null;
        }
        I2();
        int iB2 = b2(i10);
        if (iB2 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) viewG.getLayoutParams();
        boolean z10 = cVar.f15809f;
        f fVar = cVar.f15808e;
        int iO2 = iB2 == 1 ? o2() : n2();
        S2(iO2, b10);
        K2(iB2);
        androidx.recyclerview.widget.f fVar2 = this.f15798y;
        fVar2.f15953c = fVar2.f15954d + iO2;
        fVar2.f15952b = (int) (this.f15794u.n() * 0.33333334f);
        androidx.recyclerview.widget.f fVar3 = this.f15798y;
        fVar3.f15958h = true;
        fVar3.f15951a = false;
        f2(wVar, fVar3, b10);
        this.f15782G = this.f15776A;
        if (!z10 && (viewM = fVar.m(iO2, iB2)) != null && viewM != viewG) {
            return viewM;
        }
        if (B2(iB2)) {
            for (int i11 = this.f15792s - 1; i11 >= 0; i11--) {
                View viewM2 = this.f15793t[i11].m(iO2, iB2);
                if (viewM2 != null && viewM2 != viewG) {
                    return viewM2;
                }
            }
        } else {
            for (int i12 = 0; i12 < this.f15792s; i12++) {
                View viewM3 = this.f15793t[i12].m(iO2, iB2);
                if (viewM3 != null && viewM3 != viewG) {
                    return viewM3;
                }
            }
        }
        boolean z11 = (this.f15799z ^ true) == (iB2 == -1);
        if (!z10) {
            View viewH = H(z11 ? fVar.f() : fVar.g());
            if (viewH != null && viewH != viewG) {
                return viewH;
            }
        }
        if (B2(iB2)) {
            for (int i13 = this.f15792s - 1; i13 >= 0; i13--) {
                if (i13 != fVar.f15830e) {
                    View viewH2 = H(z11 ? this.f15793t[i13].f() : this.f15793t[i13].g());
                    if (viewH2 != null && viewH2 != viewG) {
                        return viewH2;
                    }
                }
            }
        } else {
            for (int i14 = 0; i14 < this.f15792s; i14++) {
                View viewH3 = H(z11 ? this.f15793t[i14].f() : this.f15793t[i14].g());
                if (viewH3 != null && viewH3 != viewG) {
                    return viewH3;
                }
            }
        }
        return null;
    }

    public void N2(int i10) {
        l(null);
        if (i10 != this.f15792s) {
            w2();
            this.f15792s = i10;
            this.f15777B = new BitSet(this.f15792s);
            this.f15793t = new f[this.f15792s];
            for (int i11 = 0; i11 < this.f15792s; i11++) {
                this.f15793t[i11] = new f(i11);
            }
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            View viewI2 = i2(false);
            View viewH2 = h2(false);
            if (viewI2 == null || viewH2 == null) {
                return;
            }
            int iL0 = l0(viewI2);
            int iL1 = l0(viewH2);
            if (iL0 < iL1) {
                accessibilityEvent.setFromIndex(iL0);
                accessibilityEvent.setToIndex(iL1);
            } else {
                accessibilityEvent.setFromIndex(iL1);
                accessibilityEvent.setToIndex(iL0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f15784I == null;
    }

    boolean Q2(RecyclerView.B b10, b bVar) {
        int i10;
        if (!b10.e() && (i10 = this.f15778C) != -1) {
            if (i10 >= 0 && i10 < b10.b()) {
                e eVar = this.f15784I;
                if (eVar == null || eVar.f15816a == -1 || eVar.f15818c < 1) {
                    View viewH = H(this.f15778C);
                    if (viewH != null) {
                        bVar.f15801a = this.f15776A ? o2() : n2();
                        if (this.f15779D != Integer.MIN_VALUE) {
                            if (bVar.f15803c) {
                                bVar.f15802b = (this.f15794u.i() - this.f15779D) - this.f15794u.d(viewH);
                            } else {
                                bVar.f15802b = (this.f15794u.m() + this.f15779D) - this.f15794u.g(viewH);
                            }
                            return true;
                        }
                        if (this.f15794u.e(viewH) > this.f15794u.n()) {
                            bVar.f15802b = bVar.f15803c ? this.f15794u.i() : this.f15794u.m();
                            return true;
                        }
                        int iG = this.f15794u.g(viewH) - this.f15794u.m();
                        if (iG < 0) {
                            bVar.f15802b = -iG;
                            return true;
                        }
                        int i11 = this.f15794u.i() - this.f15794u.d(viewH);
                        if (i11 < 0) {
                            bVar.f15802b = i11;
                            return true;
                        }
                        bVar.f15802b = androidx.customview.widget.a.INVALID_ID;
                    } else {
                        int i12 = this.f15778C;
                        bVar.f15801a = i12;
                        int i13 = this.f15779D;
                        if (i13 == Integer.MIN_VALUE) {
                            bVar.f15803c = V1(i12) == 1;
                            bVar.a();
                        } else {
                            bVar.b(i13);
                        }
                        bVar.f15804d = true;
                    }
                } else {
                    bVar.f15802b = androidx.customview.widget.a.INVALID_ID;
                    bVar.f15801a = this.f15778C;
                }
                return true;
            }
            this.f15778C = -1;
            this.f15779D = androidx.customview.widget.a.INVALID_ID;
        }
        return false;
    }

    void R2(RecyclerView.B b10, b bVar) {
        if (Q2(b10, bVar) || P2(b10, bVar)) {
            return;
        }
        bVar.a();
        bVar.f15801a = 0;
    }

    boolean S1() {
        int iL = this.f15793t[0].l(androidx.customview.widget.a.INVALID_ID);
        for (int i10 = 1; i10 < this.f15792s; i10++) {
            if (this.f15793t[i10].l(androidx.customview.widget.a.INVALID_ID) != iL) {
                return false;
            }
        }
        return true;
    }

    boolean T1() {
        int iP = this.f15793t[0].p(androidx.customview.widget.a.INVALID_ID);
        for (int i10 = 1; i10 < this.f15792s; i10++) {
            if (this.f15793t[i10].p(androidx.customview.widget.a.INVALID_ID) != iP) {
                return false;
            }
        }
        return true;
    }

    void T2(int i10) {
        this.f15797x = i10 / this.f15792s;
        this.f15785J = View.MeasureSpec.makeMeasureSpec(i10, this.f15795v.k());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void V0(RecyclerView recyclerView, int i10, int i11) {
        u2(i10, i11, 1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void W0(RecyclerView recyclerView) {
        this.f15780E.b();
        x1();
    }

    boolean W1() {
        int iN2;
        int iO2;
        if (O() == 0 || this.f15781F == 0 || !v0()) {
            return false;
        }
        if (this.f15776A) {
            iN2 = o2();
            iO2 = n2();
        } else {
            iN2 = n2();
            iO2 = o2();
        }
        if (iN2 == 0 && v2() != null) {
            this.f15780E.b();
            y1();
            x1();
            return true;
        }
        if (!this.f15788M) {
            return false;
        }
        int i10 = this.f15776A ? -1 : 1;
        int i11 = iO2 + 1;
        d.a aVarE = this.f15780E.e(iN2, i11, i10, true);
        if (aVarE == null) {
            this.f15788M = false;
            this.f15780E.d(i11);
            return false;
        }
        d.a aVarE2 = this.f15780E.e(iN2, aVarE.f15812a, i10 * (-1), true);
        if (aVarE2 == null) {
            this.f15780E.d(aVarE.f15812a);
        } else {
            this.f15780E.d(aVarE2.f15812a + 1);
        }
        y1();
        x1();
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        u2(i10, i11, 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void Y0(RecyclerView recyclerView, int i10, int i11) {
        u2(i10, i11, 2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        u2(i10, i11, 4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.w wVar, RecyclerView.B b10) {
        A2(wVar, b10, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF c(int i10) {
        int iV1 = V1(i10);
        PointF pointF = new PointF();
        if (iV1 == 0) {
            return null;
        }
        if (this.f15796w == 0) {
            pointF.x = iV1;
            pointF.y = 0.0f;
            return pointF;
        }
        pointF.x = 0.0f;
        pointF.y = iV1;
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.B b10) {
        super.c1(b10);
        this.f15778C = -1;
        this.f15779D = androidx.customview.widget.a.INVALID_ID;
        this.f15784I = null;
        this.f15787L.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.f15784I = eVar;
            if (this.f15778C != -1) {
                eVar.d();
                this.f15784I.j();
            }
            x1();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable h1() {
        int iP;
        int iM;
        int[] iArr;
        if (this.f15784I != null) {
            return new e(this.f15784I);
        }
        e eVar = new e();
        eVar.f15823h = this.f15799z;
        eVar.f15824i = this.f15782G;
        eVar.f15825j = this.f15783H;
        d dVar = this.f15780E;
        if (dVar == null || (iArr = dVar.f15810a) == null) {
            eVar.f15820e = 0;
        } else {
            eVar.f15821f = iArr;
            eVar.f15820e = iArr.length;
            eVar.f15822g = dVar.f15811b;
        }
        if (O() <= 0) {
            eVar.f15816a = -1;
            eVar.f15817b = -1;
            eVar.f15818c = 0;
            return eVar;
        }
        eVar.f15816a = this.f15782G ? o2() : n2();
        eVar.f15817b = j2();
        int i10 = this.f15792s;
        eVar.f15818c = i10;
        eVar.f15819d = new int[i10];
        for (int i11 = 0; i11 < this.f15792s; i11++) {
            if (this.f15782G) {
                iP = this.f15793t[i11].l(androidx.customview.widget.a.INVALID_ID);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f15794u.i();
                    iP -= iM;
                }
            } else {
                iP = this.f15793t[i11].p(androidx.customview.widget.a.INVALID_ID);
                if (iP != Integer.MIN_VALUE) {
                    iM = this.f15794u.m();
                    iP -= iM;
                }
            }
            eVar.f15819d[i11] = iP;
        }
        return eVar;
    }

    View h2(boolean z10) {
        int iM = this.f15794u.m();
        int i10 = this.f15794u.i();
        View view = null;
        for (int iO = O() - 1; iO >= 0; iO--) {
            View viewN = N(iO);
            int iG = this.f15794u.g(viewN);
            int iD = this.f15794u.d(viewN);
            if (iD > iM && iG < i10) {
                if (iD <= i10 || !z10) {
                    return viewN;
                }
                if (view == null) {
                    view = viewN;
                }
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void i1(int i10) {
        if (i10 == 0) {
            W1();
        }
    }

    View i2(boolean z10) {
        int iM = this.f15794u.m();
        int i10 = this.f15794u.i();
        int iO = O();
        View view = null;
        for (int i11 = 0; i11 < iO; i11++) {
            View viewN = N(i11);
            int iG = this.f15794u.g(viewN);
            if (this.f15794u.d(viewN) > iM && iG < i10) {
                if (iG >= iM || !z10) {
                    return viewN;
                }
                if (view == null) {
                    view = viewN;
                }
            }
        }
        return view;
    }

    int j2() {
        View viewH2 = this.f15776A ? h2(true) : i2(true);
        if (viewH2 == null) {
            return -1;
        }
        return l0(viewH2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void l(String str) {
        if (this.f15784I == null) {
            super.l(str);
        }
    }

    int n2() {
        if (O() == 0) {
            return 0;
        }
        return l0(N(0));
    }

    int o2() {
        int iO = O();
        if (iO == 0) {
            return 0;
        }
        return l0(N(iO - 1));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return this.f15796w == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return this.f15796w == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean r(RecyclerView.q qVar) {
        return qVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void t(int i10, int i11, RecyclerView.B b10, RecyclerView.p.c cVar) {
        int iL;
        int iP;
        if (this.f15796w != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        C2(i10, b10);
        int[] iArr = this.f15790O;
        if (iArr == null || iArr.length < this.f15792s) {
            this.f15790O = new int[this.f15792s];
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f15792s; i13++) {
            androidx.recyclerview.widget.f fVar = this.f15798y;
            if (fVar.f15954d == -1) {
                iL = fVar.f15956f;
                iP = this.f15793t[i13].p(iL);
            } else {
                iL = this.f15793t[i13].l(fVar.f15957g);
                iP = this.f15798y.f15957g;
            }
            int i14 = iL - iP;
            if (i14 >= 0) {
                this.f15790O[i12] = i14;
                i12++;
            }
        }
        Arrays.sort(this.f15790O, 0, i12);
        for (int i15 = 0; i15 < i12 && this.f15798y.a(b10); i15++) {
            cVar.a(this.f15798y.f15953c, this.f15790O[i15]);
            androidx.recyclerview.widget.f fVar2 = this.f15798y;
            fVar2.f15953c += fVar2.f15954d;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.B b10) {
        return Y1(b10);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:31:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:36:0x0084 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2 A[SYNTHETIC] */
    View v2() {
        int i10;
        View viewN;
        int iG;
        int iG2;
        boolean z10;
        boolean z11;
        int iD;
        int iD2;
        int iO = O();
        int i11 = iO - 1;
        BitSet bitSet = new BitSet(this.f15792s);
        bitSet.set(0, this.f15792s, true);
        byte b10 = (this.f15796w == 1 && x2()) ? (byte) 1 : (byte) -1;
        if (this.f15776A) {
            iO = -1;
        } else {
            i11 = 0;
        }
        int i12 = i11 < iO ? 1 : -1;
        while (i11 != iO) {
            View viewN2 = N(i11);
            c cVar = (c) viewN2.getLayoutParams();
            if (!bitSet.get(cVar.f15808e.f15830e)) {
                if (!cVar.f15809f && (i10 = i11 + i12) != iO) {
                    viewN = N(i10);
                    if (this.f15776A) {
                        iD = this.f15794u.d(viewN2);
                        iD2 = this.f15794u.d(viewN);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f15808e.f15830e - ((c) viewN.getLayoutParams()).f15808e.f15830e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f15794u.g(viewN2);
                        iG2 = this.f15794u.g(viewN);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f15808e.f15830e - ((c) viewN.getLayoutParams()).f15808e.f15830e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            } else if (!X1(cVar.f15808e)) {
                bitSet.clear(cVar.f15808e.f15830e);
                if (!cVar.f15809f) {
                    viewN = N(i10);
                    if (this.f15776A) {
                        iD = this.f15794u.d(viewN2);
                        iD2 = this.f15794u.d(viewN);
                        if (iD >= iD2) {
                            if (iD == iD2) {
                                if (cVar.f15808e.f15830e - ((c) viewN.getLayoutParams()).f15808e.f15830e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        iG = this.f15794u.g(viewN2);
                        iG2 = this.f15794u.g(viewN);
                        if (iG <= iG2) {
                            if (iG == iG2) {
                                if (cVar.f15808e.f15830e - ((c) viewN.getLayoutParams()).f15808e.f15830e < 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (b10 < 0) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z10 != z11) {
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i11 += i12;
            }
            return viewN2;
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.B b10) {
        return Z1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return this.f15781F != 0;
    }

    public void w2() {
        this.f15780E.b();
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.B b10) {
        return a2(b10);
    }

    boolean x2() {
        return d0() == 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.B b10) {
        return Y1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.B b10) {
        return Z1(b10);
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int[] f15810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        List f15811b;

        d() {
        }

        private int i(int i10) {
            if (this.f15811b == null) {
                return -1;
            }
            a aVarF = f(i10);
            if (aVarF != null) {
                this.f15811b.remove(aVarF);
            }
            int size = this.f15811b.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    i11 = -1;
                    break;
                }
                if (((a) this.f15811b.get(i11)).f15812a >= i10) {
                    break;
                }
                i11++;
            }
            if (i11 == -1) {
                return -1;
            }
            a aVar = (a) this.f15811b.get(i11);
            this.f15811b.remove(i11);
            return aVar.f15812a;
        }

        private void l(int i10, int i11) {
            List list = this.f15811b;
            if (list == null) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15811b.get(size);
                int i12 = aVar.f15812a;
                if (i12 >= i10) {
                    aVar.f15812a = i12 + i11;
                }
            }
        }

        private void m(int i10, int i11) {
            List list = this.f15811b;
            if (list == null) {
                return;
            }
            int i12 = i10 + i11;
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15811b.get(size);
                int i13 = aVar.f15812a;
                if (i13 >= i10) {
                    if (i13 < i12) {
                        this.f15811b.remove(size);
                    } else {
                        aVar.f15812a = i13 - i11;
                    }
                }
            }
        }

        public void a(a aVar) {
            if (this.f15811b == null) {
                this.f15811b = new ArrayList();
            }
            int size = this.f15811b.size();
            for (int i10 = 0; i10 < size; i10++) {
                a aVar2 = (a) this.f15811b.get(i10);
                if (aVar2.f15812a == aVar.f15812a) {
                    this.f15811b.remove(i10);
                }
                if (aVar2.f15812a >= aVar.f15812a) {
                    this.f15811b.add(i10, aVar);
                    return;
                }
            }
            this.f15811b.add(aVar);
        }

        void b() {
            int[] iArr = this.f15810a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f15811b = null;
        }

        void c(int i10) {
            int[] iArr = this.f15810a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f15810a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int[] iArr3 = new int[o(i10)];
                this.f15810a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f15810a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        int d(int i10) {
            List list = this.f15811b;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    if (((a) this.f15811b.get(size)).f15812a >= i10) {
                        this.f15811b.remove(size);
                    }
                }
            }
            return h(i10);
        }

        public a e(int i10, int i11, int i12, boolean z10) {
            List list = this.f15811b;
            if (list == null) {
                return null;
            }
            int size = list.size();
            for (int i13 = 0; i13 < size; i13++) {
                a aVar = (a) this.f15811b.get(i13);
                int i14 = aVar.f15812a;
                if (i14 >= i11) {
                    return null;
                }
                if (i14 >= i10 && (i12 == 0 || aVar.f15813b == i12 || (z10 && aVar.f15815d))) {
                    return aVar;
                }
            }
            return null;
        }

        public a f(int i10) {
            List list = this.f15811b;
            if (list == null) {
                return null;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                a aVar = (a) this.f15811b.get(size);
                if (aVar.f15812a == i10) {
                    return aVar;
                }
            }
            return null;
        }

        int g(int i10) {
            int[] iArr = this.f15810a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            return iArr[i10];
        }

        int h(int i10) {
            int[] iArr = this.f15810a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            int i11 = i(i10);
            if (i11 == -1) {
                int[] iArr2 = this.f15810a;
                Arrays.fill(iArr2, i10, iArr2.length, -1);
                return this.f15810a.length;
            }
            int iMin = Math.min(i11 + 1, this.f15810a.length);
            Arrays.fill(this.f15810a, i10, iMin, -1);
            return iMin;
        }

        void j(int i10, int i11) {
            int[] iArr = this.f15810a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f15810a;
            System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
            Arrays.fill(this.f15810a, i10, i12, -1);
            l(i10, i11);
        }

        void k(int i10, int i11) {
            int[] iArr = this.f15810a;
            if (iArr == null || i10 >= iArr.length) {
                return;
            }
            int i12 = i10 + i11;
            c(i12);
            int[] iArr2 = this.f15810a;
            System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
            int[] iArr3 = this.f15810a;
            Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
            m(i10, i11);
        }

        void n(int i10, f fVar) {
            c(i10);
            this.f15810a[i10] = fVar.f15830e;
        }

        int o(int i10) {
            int length = this.f15810a.length;
            while (length <= i10) {
                length *= 2;
            }
            return length;
        }

        static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0273a();

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f15812a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f15813b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int[] f15814c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            boolean f15815d;

            /* JADX INFO: renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            class C0273a implements Parcelable.Creator {
                C0273a() {
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            a(Parcel parcel) {
                this.f15812a = parcel.readInt();
                this.f15813b = parcel.readInt();
                this.f15815d = parcel.readInt() == 1;
                int i10 = parcel.readInt();
                if (i10 > 0) {
                    int[] iArr = new int[i10];
                    this.f15814c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            int d(int i10) {
                int[] iArr = this.f15814c;
                if (iArr == null) {
                    return 0;
                }
                return iArr[i10];
            }

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            public String toString() {
                return "FullSpanItem{mPosition=" + this.f15812a + ", mGapDir=" + this.f15813b + ", mHasUnwantedGapAfter=" + this.f15815d + ", mGapPerSpan=" + Arrays.toString(this.f15814c) + '}';
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f15812a);
                parcel.writeInt(this.f15813b);
                parcel.writeInt(this.f15815d ? 1 : 0);
                int[] iArr = this.f15814c;
                if (iArr == null || iArr.length <= 0) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f15814c);
                }
            }

            a() {
            }
        }
    }
}
