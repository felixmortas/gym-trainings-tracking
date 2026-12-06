package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.p implements RecyclerView.A.b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    int f15518A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    int f15519B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f15520C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    d f15521D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    final a f15522E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final b f15523F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private int f15524G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int[] f15525H;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f15526s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f15527t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    i f15528u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f15529v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f15530w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    boolean f15531x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private boolean f15532y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f15533z;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        i f15534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15535b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15536c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f15537d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f15538e;

        a() {
            e();
        }

        void a() {
            this.f15536c = this.f15537d ? this.f15534a.i() : this.f15534a.m();
        }

        public void b(View view, int i10) {
            if (this.f15537d) {
                this.f15536c = this.f15534a.d(view) + this.f15534a.o();
            } else {
                this.f15536c = this.f15534a.g(view);
            }
            this.f15535b = i10;
        }

        public void c(View view, int i10) {
            int iO = this.f15534a.o();
            if (iO >= 0) {
                b(view, i10);
                return;
            }
            this.f15535b = i10;
            if (this.f15537d) {
                int i11 = (this.f15534a.i() - iO) - this.f15534a.d(view);
                this.f15536c = this.f15534a.i() - i11;
                if (i11 > 0) {
                    int iE = this.f15536c - this.f15534a.e(view);
                    int iM = this.f15534a.m();
                    int iMin = iE - (iM + Math.min(this.f15534a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.f15536c += Math.min(i11, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.f15534a.g(view);
            int iM2 = iG - this.f15534a.m();
            this.f15536c = iG;
            if (iM2 > 0) {
                int i12 = (this.f15534a.i() - Math.min(0, (this.f15534a.i() - iO) - this.f15534a.d(view))) - (iG + this.f15534a.e(view));
                if (i12 < 0) {
                    this.f15536c -= Math.min(iM2, -i12);
                }
            }
        }

        boolean d(View view, RecyclerView.B b10) {
            RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
            return !qVar.c() && qVar.a() >= 0 && qVar.a() < b10.b();
        }

        void e() {
            this.f15535b = -1;
            this.f15536c = androidx.customview.widget.a.INVALID_ID;
            this.f15537d = false;
            this.f15538e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f15535b + ", mCoordinate=" + this.f15536c + ", mLayoutFromEnd=" + this.f15537d + ", mValid=" + this.f15538e + '}';
        }
    }

    protected static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15539a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f15540b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f15541c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f15542d;

        protected b() {
        }

        void a() {
            this.f15539a = 0;
            this.f15540b = false;
            this.f15541c = false;
            this.f15542d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15544b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f15545c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f15546d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f15547e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f15548f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f15549g;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f15553k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        boolean f15555m;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f15543a = true;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f15550h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f15551i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        boolean f15552j = false;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        List f15554l = null;

        c() {
        }

        private View e() {
            int size = this.f15554l.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = ((RecyclerView.F) this.f15554l.get(i10)).f15688a;
                RecyclerView.q qVar = (RecyclerView.q) view.getLayoutParams();
                if (!qVar.c() && this.f15546d == qVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.f15546d = -1;
            } else {
                this.f15546d = ((RecyclerView.q) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.B b10) {
            int i10 = this.f15546d;
            return i10 >= 0 && i10 < b10.b();
        }

        View d(RecyclerView.w wVar) {
            if (this.f15554l != null) {
                return e();
            }
            View viewO = wVar.o(this.f15546d);
            this.f15546d += this.f15547e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.f15554l.size();
            View view2 = null;
            int i10 = ViewDefaults.NUMBER_OF_LINES;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = ((RecyclerView.F) this.f15554l.get(i11)).f15688a;
                RecyclerView.q qVar = (RecyclerView.q) view3.getLayoutParams();
                if (view3 != view && !qVar.c() && (iA = (qVar.a() - this.f15546d) * this.f15547e) >= 0 && iA < i10) {
                    if (iA == 0) {
                        return view3;
                    }
                    view2 = view3;
                    i10 = iA;
                }
            }
            return view2;
        }
    }

    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f15557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f15558c;

        class a implements Parcelable.Creator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        boolean d() {
            return this.f15556a >= 0;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        void j() {
            this.f15556a = -1;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f15556a);
            parcel.writeInt(this.f15557b);
            parcel.writeInt(this.f15558c ? 1 : 0);
        }

        d(Parcel parcel) {
            this.f15556a = parcel.readInt();
            this.f15557b = parcel.readInt();
            this.f15558c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f15556a = dVar.f15556a;
            this.f15557b = dVar.f15557b;
            this.f15558c = dVar.f15558c;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private void A2() {
        if (this.f15526s == 1 || !q2()) {
            this.f15531x = this.f15530w;
        } else {
            this.f15531x = !this.f15530w;
        }
    }

    private boolean F2(RecyclerView.w wVar, RecyclerView.B b10, a aVar) {
        View viewJ2;
        boolean z10 = false;
        if (O() == 0) {
            return false;
        }
        View viewA0 = a0();
        if (viewA0 != null && aVar.d(viewA0, b10)) {
            aVar.c(viewA0, l0(viewA0));
            return true;
        }
        boolean z11 = this.f15529v;
        boolean z12 = this.f15532y;
        if (z11 != z12 || (viewJ2 = j2(wVar, b10, aVar.f15537d, z12)) == null) {
            return false;
        }
        aVar.b(viewJ2, l0(viewJ2));
        if (!b10.e() && P1()) {
            int iG = this.f15528u.g(viewJ2);
            int iD = this.f15528u.d(viewJ2);
            int iM = this.f15528u.m();
            int i10 = this.f15528u.i();
            boolean z13 = iD <= iM && iG < iM;
            if (iG >= i10 && iD > i10) {
                z10 = true;
            }
            if (z13 || z10) {
                if (aVar.f15537d) {
                    iM = i10;
                }
                aVar.f15536c = iM;
            }
        }
        return true;
    }

    private boolean G2(RecyclerView.B b10, a aVar) {
        int i10;
        if (!b10.e() && (i10 = this.f15518A) != -1) {
            if (i10 >= 0 && i10 < b10.b()) {
                aVar.f15535b = this.f15518A;
                d dVar = this.f15521D;
                if (dVar != null && dVar.d()) {
                    boolean z10 = this.f15521D.f15558c;
                    aVar.f15537d = z10;
                    if (z10) {
                        aVar.f15536c = this.f15528u.i() - this.f15521D.f15557b;
                    } else {
                        aVar.f15536c = this.f15528u.m() + this.f15521D.f15557b;
                    }
                    return true;
                }
                if (this.f15519B != Integer.MIN_VALUE) {
                    boolean z11 = this.f15531x;
                    aVar.f15537d = z11;
                    if (z11) {
                        aVar.f15536c = this.f15528u.i() - this.f15519B;
                    } else {
                        aVar.f15536c = this.f15528u.m() + this.f15519B;
                    }
                    return true;
                }
                View viewH = H(this.f15518A);
                if (viewH == null) {
                    if (O() > 0) {
                        aVar.f15537d = (this.f15518A < l0(N(0))) == this.f15531x;
                    }
                    aVar.a();
                } else {
                    if (this.f15528u.e(viewH) > this.f15528u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f15528u.g(viewH) - this.f15528u.m() < 0) {
                        aVar.f15536c = this.f15528u.m();
                        aVar.f15537d = false;
                        return true;
                    }
                    if (this.f15528u.i() - this.f15528u.d(viewH) < 0) {
                        aVar.f15536c = this.f15528u.i();
                        aVar.f15537d = true;
                        return true;
                    }
                    aVar.f15536c = aVar.f15537d ? this.f15528u.d(viewH) + this.f15528u.o() : this.f15528u.g(viewH);
                }
                return true;
            }
            this.f15518A = -1;
            this.f15519B = androidx.customview.widget.a.INVALID_ID;
        }
        return false;
    }

    private void H2(RecyclerView.w wVar, RecyclerView.B b10, a aVar) {
        if (G2(b10, aVar) || F2(wVar, b10, aVar)) {
            return;
        }
        aVar.a();
        aVar.f15535b = this.f15532y ? b10.b() - 1 : 0;
    }

    private void I2(int i10, int i11, boolean z10, RecyclerView.B b10) {
        int iM;
        this.f15527t.f15555m = z2();
        this.f15527t.f15548f = i10;
        int[] iArr = this.f15525H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(b10, iArr);
        int iMax = Math.max(0, this.f15525H[0]);
        int iMax2 = Math.max(0, this.f15525H[1]);
        boolean z11 = i10 == 1;
        c cVar = this.f15527t;
        int i12 = z11 ? iMax2 : iMax;
        cVar.f15550h = i12;
        if (!z11) {
            iMax = iMax2;
        }
        cVar.f15551i = iMax;
        if (z11) {
            cVar.f15550h = i12 + this.f15528u.j();
            View viewM2 = m2();
            c cVar2 = this.f15527t;
            cVar2.f15547e = this.f15531x ? -1 : 1;
            int iL0 = l0(viewM2);
            c cVar3 = this.f15527t;
            cVar2.f15546d = iL0 + cVar3.f15547e;
            cVar3.f15544b = this.f15528u.d(viewM2);
            iM = this.f15528u.d(viewM2) - this.f15528u.i();
        } else {
            View viewN2 = n2();
            this.f15527t.f15550h += this.f15528u.m();
            c cVar4 = this.f15527t;
            cVar4.f15547e = this.f15531x ? 1 : -1;
            int iL1 = l0(viewN2);
            c cVar5 = this.f15527t;
            cVar4.f15546d = iL1 + cVar5.f15547e;
            cVar5.f15544b = this.f15528u.g(viewN2);
            iM = (-this.f15528u.g(viewN2)) + this.f15528u.m();
        }
        c cVar6 = this.f15527t;
        cVar6.f15545c = i11;
        if (z10) {
            cVar6.f15545c = i11 - iM;
        }
        cVar6.f15549g = iM;
    }

    private void J2(int i10, int i11) {
        this.f15527t.f15545c = this.f15528u.i() - i11;
        c cVar = this.f15527t;
        cVar.f15547e = this.f15531x ? -1 : 1;
        cVar.f15546d = i10;
        cVar.f15548f = 1;
        cVar.f15544b = i11;
        cVar.f15549g = androidx.customview.widget.a.INVALID_ID;
    }

    private void K2(a aVar) {
        J2(aVar.f15535b, aVar.f15536c);
    }

    private void L2(int i10, int i11) {
        this.f15527t.f15545c = i11 - this.f15528u.m();
        c cVar = this.f15527t;
        cVar.f15546d = i10;
        cVar.f15547e = this.f15531x ? 1 : -1;
        cVar.f15548f = -1;
        cVar.f15544b = i11;
        cVar.f15549g = androidx.customview.widget.a.INVALID_ID;
    }

    private void M2(a aVar) {
        L2(aVar.f15535b, aVar.f15536c);
    }

    private int S1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.a(b10, this.f15528u, b2(!this.f15533z, true), a2(!this.f15533z, true), this, this.f15533z);
    }

    private int T1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.b(b10, this.f15528u, b2(!this.f15533z, true), a2(!this.f15533z, true), this, this.f15533z, this.f15531x);
    }

    private int U1(RecyclerView.B b10) {
        if (O() == 0) {
            return 0;
        }
        X1();
        return l.c(b10, this.f15528u, b2(!this.f15533z, true), a2(!this.f15533z, true), this, this.f15533z);
    }

    private View Z1() {
        return f2(0, O());
    }

    private View d2() {
        return f2(O() - 1, -1);
    }

    private View h2() {
        return this.f15531x ? Z1() : d2();
    }

    private View i2() {
        return this.f15531x ? d2() : Z1();
    }

    private int k2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int i11;
        int i12 = this.f15528u.i() - i10;
        if (i12 <= 0) {
            return 0;
        }
        int i13 = -B2(-i12, wVar, b10);
        int i14 = i10 + i13;
        if (!z10 || (i11 = this.f15528u.i() - i14) <= 0) {
            return i13;
        }
        this.f15528u.r(i11);
        return i11 + i13;
    }

    private int l2(int i10, RecyclerView.w wVar, RecyclerView.B b10, boolean z10) {
        int iM;
        int iM2 = i10 - this.f15528u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i11 = -B2(iM2, wVar, b10);
        int i12 = i10 + i11;
        if (!z10 || (iM = i12 - this.f15528u.m()) <= 0) {
            return i11;
        }
        this.f15528u.r(-iM);
        return i11 - iM;
    }

    private View m2() {
        return N(this.f15531x ? 0 : O() - 1);
    }

    private View n2() {
        return N(this.f15531x ? O() - 1 : 0);
    }

    private void t2(RecyclerView.w wVar, RecyclerView.B b10, int i10, int i11) {
        if (!b10.g() || O() == 0 || b10.e() || !P1()) {
            return;
        }
        List listK = wVar.k();
        int size = listK.size();
        int iL0 = l0(N(0));
        int iE = 0;
        int iE2 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            RecyclerView.F f10 = (RecyclerView.F) listK.get(i12);
            if (!f10.w()) {
                if ((f10.n() < iL0) != this.f15531x) {
                    iE += this.f15528u.e(f10.f15688a);
                } else {
                    iE2 += this.f15528u.e(f10.f15688a);
                }
            }
        }
        this.f15527t.f15554l = listK;
        if (iE > 0) {
            L2(l0(n2()), i10);
            c cVar = this.f15527t;
            cVar.f15550h = iE;
            cVar.f15545c = 0;
            cVar.a();
            Y1(wVar, this.f15527t, b10, false);
        }
        if (iE2 > 0) {
            J2(l0(m2()), i11);
            c cVar2 = this.f15527t;
            cVar2.f15550h = iE2;
            cVar2.f15545c = 0;
            cVar2.a();
            Y1(wVar, this.f15527t, b10, false);
        }
        this.f15527t.f15554l = null;
    }

    private void v2(RecyclerView.w wVar, c cVar) {
        if (!cVar.f15543a || cVar.f15555m) {
            return;
        }
        int i10 = cVar.f15549g;
        int i11 = cVar.f15551i;
        if (cVar.f15548f == -1) {
            x2(wVar, i10, i11);
        } else {
            y2(wVar, i10, i11);
        }
    }

    private void w2(RecyclerView.w wVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                r1(i10, wVar);
                i10--;
            }
        } else {
            for (int i12 = i11 - 1; i12 >= i10; i12--) {
                r1(i12, wVar);
            }
        }
    }

    private void x2(RecyclerView.w wVar, int i10, int i11) {
        int iO = O();
        if (i10 < 0) {
            return;
        }
        int iH = (this.f15528u.h() - i10) + i11;
        if (this.f15531x) {
            for (int i12 = 0; i12 < iO; i12++) {
                View viewN = N(i12);
                if (this.f15528u.g(viewN) < iH || this.f15528u.q(viewN) < iH) {
                    w2(wVar, 0, i12);
                    return;
                }
            }
            return;
        }
        int i13 = iO - 1;
        for (int i14 = i13; i14 >= 0; i14--) {
            View viewN2 = N(i14);
            if (this.f15528u.g(viewN2) < iH || this.f15528u.q(viewN2) < iH) {
                w2(wVar, i13, i14);
                return;
            }
        }
    }

    private void y2(RecyclerView.w wVar, int i10, int i11) {
        if (i10 < 0) {
            return;
        }
        int i12 = i10 - i11;
        int iO = O();
        if (!this.f15531x) {
            for (int i13 = 0; i13 < iO; i13++) {
                View viewN = N(i13);
                if (this.f15528u.d(viewN) > i12 || this.f15528u.p(viewN) > i12) {
                    w2(wVar, 0, i13);
                    return;
                }
            }
            return;
        }
        int i14 = iO - 1;
        for (int i15 = i14; i15 >= 0; i15--) {
            View viewN2 = N(i15);
            if (this.f15528u.d(viewN2) > i12 || this.f15528u.p(viewN2) > i12) {
                w2(wVar, i14, i15);
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A(RecyclerView.B b10) {
        return U1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int A1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f15526s == 1) {
            return 0;
        }
        return B2(i10, wVar, b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void B1(int i10) {
        this.f15518A = i10;
        this.f15519B = androidx.customview.widget.a.INVALID_ID;
        d dVar = this.f15521D;
        if (dVar != null) {
            dVar.j();
        }
        x1();
    }

    int B2(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (O() == 0 || i10 == 0) {
            return 0;
        }
        X1();
        this.f15527t.f15543a = true;
        int i11 = i10 > 0 ? 1 : -1;
        int iAbs = Math.abs(i10);
        I2(i11, iAbs, true, b10);
        c cVar = this.f15527t;
        int iY1 = cVar.f15549g + Y1(wVar, cVar, b10, false);
        if (iY1 < 0) {
            return 0;
        }
        if (iAbs > iY1) {
            i10 = i11 * iY1;
        }
        this.f15528u.r(-i10);
        this.f15527t.f15553k = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int C1(int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        if (this.f15526s == 0) {
            return 0;
        }
        return B2(i10, wVar, b10);
    }

    public void C2(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i10);
        }
        l(null);
        if (i10 != this.f15526s || this.f15528u == null) {
            i iVarB = i.b(this, i10);
            this.f15528u = iVarB;
            this.f15522E.f15534a = iVarB;
            this.f15526s = i10;
            x1();
        }
    }

    public void D2(boolean z10) {
        l(null);
        if (z10 == this.f15530w) {
            return;
        }
        this.f15530w = z10;
        x1();
    }

    public void E2(boolean z10) {
        l(null);
        if (this.f15532y == z10) {
            return;
        }
        this.f15532y = z10;
        x1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View H(int i10) {
        int iO = O();
        if (iO == 0) {
            return null;
        }
        int iL0 = i10 - l0(N(0));
        if (iL0 >= 0 && iL0 < iO) {
            View viewN = N(iL0);
            if (l0(viewN) == i10) {
                return viewN;
            }
        }
        return super.H(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public RecyclerView.q I() {
        return new RecyclerView.q(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    boolean K1() {
        return (c0() == 1073741824 || t0() == 1073741824 || !u0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M0(RecyclerView recyclerView, RecyclerView.w wVar) {
        super.M0(recyclerView, wVar);
        if (this.f15520C) {
            o1(wVar);
            wVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void M1(RecyclerView recyclerView, RecyclerView.B b10, int i10) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i10);
        N1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public View N0(View view, int i10, RecyclerView.w wVar, RecyclerView.B b10) {
        int iV1;
        A2();
        if (O() == 0 || (iV1 = V1(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        X1();
        I2(iV1, (int) (this.f15528u.n() * 0.33333334f), false, b10);
        c cVar = this.f15527t;
        cVar.f15549g = androidx.customview.widget.a.INVALID_ID;
        cVar.f15543a = false;
        Y1(wVar, cVar, b10, true);
        View viewI2 = iV1 == -1 ? i2() : h2();
        View viewN2 = iV1 == -1 ? n2() : m2();
        if (!viewN2.hasFocusable()) {
            return viewI2;
        }
        if (viewI2 == null) {
            return null;
        }
        return viewN2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void O0(AccessibilityEvent accessibilityEvent) {
        super.O0(accessibilityEvent);
        if (O() > 0) {
            accessibilityEvent.setFromIndex(c2());
            accessibilityEvent.setToIndex(e2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean P1() {
        return this.f15521D == null && this.f15529v == this.f15532y;
    }

    protected void Q1(RecyclerView.B b10, int[] iArr) {
        int i10;
        int iO2 = o2(b10);
        if (this.f15527t.f15548f == -1) {
            i10 = 0;
        } else {
            i10 = iO2;
            iO2 = 0;
        }
        iArr[0] = iO2;
        iArr[1] = i10;
    }

    void R1(RecyclerView.B b10, c cVar, RecyclerView.p.c cVar2) {
        int i10 = cVar.f15546d;
        if (i10 < 0 || i10 >= b10.b()) {
            return;
        }
        cVar2.a(i10, Math.max(0, cVar.f15549g));
    }

    int V1(int i10) {
        if (i10 == 1) {
            return (this.f15526s != 1 && q2()) ? 1 : -1;
        }
        if (i10 == 2) {
            return (this.f15526s != 1 && q2()) ? -1 : 1;
        }
        if (i10 == 17) {
            if (this.f15526s == 0) {
                return -1;
            }
            return androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 == 33) {
            if (this.f15526s == 1) {
                return -1;
            }
            return androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 == 66) {
            if (this.f15526s == 0) {
                return 1;
            }
            return androidx.customview.widget.a.INVALID_ID;
        }
        if (i10 == 130 && this.f15526s == 1) {
            return 1;
        }
        return androidx.customview.widget.a.INVALID_ID;
    }

    c W1() {
        return new c();
    }

    void X1() {
        if (this.f15527t == null) {
            this.f15527t = W1();
        }
    }

    int Y1(RecyclerView.w wVar, c cVar, RecyclerView.B b10, boolean z10) {
        int i10 = cVar.f15545c;
        int i11 = cVar.f15549g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f15549g = i11 + i10;
            }
            v2(wVar, cVar);
        }
        int i12 = cVar.f15545c + cVar.f15550h;
        b bVar = this.f15523F;
        while (true) {
            if ((!cVar.f15555m && i12 <= 0) || !cVar.c(b10)) {
                break;
            }
            bVar.a();
            s2(wVar, b10, cVar, bVar);
            if (!bVar.f15540b) {
                cVar.f15544b += bVar.f15539a * cVar.f15548f;
                if (!bVar.f15541c || cVar.f15554l != null || !b10.e()) {
                    int i13 = cVar.f15545c;
                    int i14 = bVar.f15539a;
                    cVar.f15545c = i13 - i14;
                    i12 -= i14;
                }
                int i15 = cVar.f15549g;
                if (i15 != Integer.MIN_VALUE) {
                    int i16 = i15 + bVar.f15539a;
                    cVar.f15549g = i16;
                    int i17 = cVar.f15545c;
                    if (i17 < 0) {
                        cVar.f15549g = i16 + i17;
                    }
                    v2(wVar, cVar);
                }
                if (z10 && bVar.f15542d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f15545c;
    }

    View a2(boolean z10, boolean z11) {
        return this.f15531x ? g2(0, O(), z10, z11) : g2(O() - 1, -1, z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void b1(RecyclerView.w wVar, RecyclerView.B b10) {
        int i10;
        int i11;
        int i12;
        int i13;
        int iK2;
        int i14;
        View viewH;
        int iG;
        int i15;
        int i16 = -1;
        if (!(this.f15521D == null && this.f15518A == -1) && b10.b() == 0) {
            o1(wVar);
            return;
        }
        d dVar = this.f15521D;
        if (dVar != null && dVar.d()) {
            this.f15518A = this.f15521D.f15556a;
        }
        X1();
        this.f15527t.f15543a = false;
        A2();
        View viewA0 = a0();
        a aVar = this.f15522E;
        if (!aVar.f15538e || this.f15518A != -1 || this.f15521D != null) {
            aVar.e();
            a aVar2 = this.f15522E;
            aVar2.f15537d = this.f15531x ^ this.f15532y;
            H2(wVar, b10, aVar2);
            this.f15522E.f15538e = true;
        } else if (viewA0 != null && (this.f15528u.g(viewA0) >= this.f15528u.i() || this.f15528u.d(viewA0) <= this.f15528u.m())) {
            this.f15522E.c(viewA0, l0(viewA0));
        }
        c cVar = this.f15527t;
        cVar.f15548f = cVar.f15553k >= 0 ? 1 : -1;
        int[] iArr = this.f15525H;
        iArr[0] = 0;
        iArr[1] = 0;
        Q1(b10, iArr);
        int iMax = Math.max(0, this.f15525H[0]) + this.f15528u.m();
        int iMax2 = Math.max(0, this.f15525H[1]) + this.f15528u.j();
        if (b10.e() && (i14 = this.f15518A) != -1 && this.f15519B != Integer.MIN_VALUE && (viewH = H(i14)) != null) {
            if (this.f15531x) {
                i15 = this.f15528u.i() - this.f15528u.d(viewH);
                iG = this.f15519B;
            } else {
                iG = this.f15528u.g(viewH) - this.f15528u.m();
                i15 = this.f15519B;
            }
            int i17 = i15 - iG;
            if (i17 > 0) {
                iMax += i17;
            } else {
                iMax2 -= i17;
            }
        }
        a aVar3 = this.f15522E;
        if (!aVar3.f15537d ? !this.f15531x : this.f15531x) {
            i16 = 1;
        }
        u2(wVar, b10, aVar3, i16);
        B(wVar);
        this.f15527t.f15555m = z2();
        this.f15527t.f15552j = b10.e();
        this.f15527t.f15551i = 0;
        a aVar4 = this.f15522E;
        if (aVar4.f15537d) {
            M2(aVar4);
            c cVar2 = this.f15527t;
            cVar2.f15550h = iMax;
            Y1(wVar, cVar2, b10, false);
            c cVar3 = this.f15527t;
            i11 = cVar3.f15544b;
            int i18 = cVar3.f15546d;
            int i19 = cVar3.f15545c;
            if (i19 > 0) {
                iMax2 += i19;
            }
            K2(this.f15522E);
            c cVar4 = this.f15527t;
            cVar4.f15550h = iMax2;
            cVar4.f15546d += cVar4.f15547e;
            Y1(wVar, cVar4, b10, false);
            c cVar5 = this.f15527t;
            i10 = cVar5.f15544b;
            int i20 = cVar5.f15545c;
            if (i20 > 0) {
                L2(i18, i11);
                c cVar6 = this.f15527t;
                cVar6.f15550h = i20;
                Y1(wVar, cVar6, b10, false);
                i11 = this.f15527t.f15544b;
            }
        } else {
            K2(aVar4);
            c cVar7 = this.f15527t;
            cVar7.f15550h = iMax2;
            Y1(wVar, cVar7, b10, false);
            c cVar8 = this.f15527t;
            i10 = cVar8.f15544b;
            int i21 = cVar8.f15546d;
            int i22 = cVar8.f15545c;
            if (i22 > 0) {
                iMax += i22;
            }
            M2(this.f15522E);
            c cVar9 = this.f15527t;
            cVar9.f15550h = iMax;
            cVar9.f15546d += cVar9.f15547e;
            Y1(wVar, cVar9, b10, false);
            c cVar10 = this.f15527t;
            i11 = cVar10.f15544b;
            int i23 = cVar10.f15545c;
            if (i23 > 0) {
                J2(i21, i10);
                c cVar11 = this.f15527t;
                cVar11.f15550h = i23;
                Y1(wVar, cVar11, b10, false);
                i10 = this.f15527t.f15544b;
            }
        }
        if (O() > 0) {
            if (this.f15531x ^ this.f15532y) {
                int iK3 = k2(i10, wVar, b10, true);
                i12 = i11 + iK3;
                i13 = i10 + iK3;
                iK2 = l2(i12, wVar, b10, false);
            } else {
                int iL2 = l2(i11, wVar, b10, true);
                i12 = i11 + iL2;
                i13 = i10 + iL2;
                iK2 = k2(i13, wVar, b10, false);
            }
            i11 = i12 + iK2;
            i10 = i13 + iK2;
        }
        t2(wVar, b10, i11, i10);
        if (b10.e()) {
            this.f15522E.e();
        } else {
            this.f15528u.s();
        }
        this.f15529v = this.f15532y;
    }

    View b2(boolean z10, boolean z11) {
        return this.f15531x ? g2(O() - 1, -1, z10, z11) : g2(0, O(), z10, z11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.A.b
    public PointF c(int i10) {
        if (O() == 0) {
            return null;
        }
        int i11 = (i10 < l0(N(0))) != this.f15531x ? -1 : 1;
        return this.f15526s == 0 ? new PointF(i11, 0.0f) : new PointF(0.0f, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void c1(RecyclerView.B b10) {
        super.c1(b10);
        this.f15521D = null;
        this.f15518A = -1;
        this.f15519B = androidx.customview.widget.a.INVALID_ID;
        this.f15522E.e();
    }

    public int c2() {
        View viewG2 = g2(0, O(), false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    public int e2() {
        View viewG2 = g2(O() - 1, -1, false, true);
        if (viewG2 == null) {
            return -1;
        }
        return l0(viewG2);
    }

    View f2(int i10, int i11) {
        int i12;
        int i13;
        X1();
        if (i11 <= i10 && i11 >= i10) {
            return N(i10);
        }
        if (this.f15528u.g(N(i10)) < this.f15528u.m()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        return this.f15526s == 0 ? this.f15735e.a(i10, i11, i12, i13) : this.f15736f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void g1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.f15521D = dVar;
            if (this.f15518A != -1) {
                dVar.j();
            }
            x1();
        }
    }

    View g2(int i10, int i11, boolean z10, boolean z11) {
        X1();
        int i12 = z10 ? 24579 : 320;
        int i13 = z11 ? 320 : 0;
        return this.f15526s == 0 ? this.f15735e.a(i10, i11, i12, i13) : this.f15736f.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public Parcelable h1() {
        if (this.f15521D != null) {
            return new d(this.f15521D);
        }
        d dVar = new d();
        if (O() <= 0) {
            dVar.j();
            return dVar;
        }
        X1();
        boolean z10 = this.f15529v ^ this.f15531x;
        dVar.f15558c = z10;
        if (z10) {
            View viewM2 = m2();
            dVar.f15557b = this.f15528u.i() - this.f15528u.d(viewM2);
            dVar.f15556a = l0(viewM2);
            return dVar;
        }
        View viewN2 = n2();
        dVar.f15556a = l0(viewN2);
        dVar.f15557b = this.f15528u.g(viewN2) - this.f15528u.m();
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View j2(RecyclerView.w wVar, RecyclerView.B b10, boolean z10, boolean z11) {
        int i10;
        int iO;
        int i11;
        X1();
        int iO2 = O();
        if (z11) {
            iO = O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iO2;
            iO = 0;
            i11 = 1;
        }
        int iB = b10.b();
        int iM = this.f15528u.m();
        int i12 = this.f15528u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iO != i10) {
            View viewN = N(iO);
            int iL0 = l0(viewN);
            int iG = this.f15528u.g(viewN);
            int iD = this.f15528u.d(viewN);
            if (iL0 >= 0 && iL0 < iB) {
                if (!((RecyclerView.q) viewN.getLayoutParams()).c()) {
                    boolean z12 = iD <= iM && iG < iM;
                    boolean z13 = iG >= i12 && iD > i12;
                    if (!z12 && !z13) {
                        return viewN;
                    }
                    if (z10) {
                        if (z13) {
                            view2 = viewN;
                        } else if (view == null) {
                            view = viewN;
                        }
                    } else if (z12) {
                        view2 = viewN;
                    } else if (view == null) {
                        view = viewN;
                    }
                } else if (view3 == null) {
                    view3 = viewN;
                }
            }
            iO += i11;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void l(String str) {
        if (this.f15521D == null) {
            super.l(str);
        }
    }

    protected int o2(RecyclerView.B b10) {
        if (b10.d()) {
            return this.f15528u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean p() {
        return this.f15526s == 0;
    }

    public int p2() {
        return this.f15526s;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean q() {
        return this.f15526s == 1;
    }

    protected boolean q2() {
        return d0() == 1;
    }

    public boolean r2() {
        return this.f15533z;
    }

    void s2(RecyclerView.w wVar, RecyclerView.B b10, c cVar, b bVar) {
        int iF;
        int i10;
        int i11;
        int i12;
        int iI0;
        int iF2;
        int i13;
        int i14;
        View viewD = cVar.d(wVar);
        if (viewD == null) {
            bVar.f15540b = true;
            return;
        }
        RecyclerView.q qVar = (RecyclerView.q) viewD.getLayoutParams();
        if (cVar.f15554l == null) {
            if (this.f15531x == (cVar.f15548f == -1)) {
                i(viewD);
            } else {
                j(viewD, 0);
            }
        } else {
            if (this.f15531x == (cVar.f15548f == -1)) {
                g(viewD);
            } else {
                h(viewD, 0);
            }
        }
        E0(viewD, 0, 0);
        bVar.f15539a = this.f15528u.e(viewD);
        if (this.f15526s == 1) {
            if (q2()) {
                iF2 = s0() - j0();
                iI0 = iF2 - this.f15528u.f(viewD);
            } else {
                iI0 = i0();
                iF2 = this.f15528u.f(viewD) + iI0;
            }
            if (cVar.f15548f == -1) {
                i14 = cVar.f15544b;
                i13 = i14 - bVar.f15539a;
            } else {
                i13 = cVar.f15544b;
                i14 = bVar.f15539a + i13;
            }
            int i15 = iI0;
            i12 = i13;
            i11 = i15;
            iF = i14;
            i10 = iF2;
        } else {
            int iK0 = k0();
            iF = this.f15528u.f(viewD) + iK0;
            if (cVar.f15548f == -1) {
                int i16 = cVar.f15544b;
                i11 = i16 - bVar.f15539a;
                i10 = i16;
            } else {
                int i17 = cVar.f15544b;
                i10 = bVar.f15539a + i17;
                i11 = i17;
            }
            i12 = iK0;
        }
        D0(viewD, i11, i12, i10, iF);
        if (qVar.c() || qVar.b()) {
            bVar.f15541c = true;
        }
        bVar.f15542d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void t(int i10, int i11, RecyclerView.B b10, RecyclerView.p.c cVar) {
        if (this.f15526s != 0) {
            i10 = i11;
        }
        if (O() == 0 || i10 == 0) {
            return;
        }
        X1();
        I2(i10 > 0 ? 1 : -1, Math.abs(i10), true, b10);
        R1(b10, this.f15527t, cVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public void u(int i10, RecyclerView.p.c cVar) {
        boolean z10;
        int i11;
        d dVar = this.f15521D;
        if (dVar == null || !dVar.d()) {
            A2();
            z10 = this.f15531x;
            i11 = this.f15518A;
            if (i11 == -1) {
                i11 = z10 ? i10 - 1 : 0;
            }
        } else {
            d dVar2 = this.f15521D;
            z10 = dVar2.f15558c;
            i11 = dVar2.f15556a;
        }
        int i12 = z10 ? -1 : 1;
        for (int i13 = 0; i13 < this.f15524G && i11 >= 0 && i11 < i10; i13++) {
            cVar.a(i11, 0);
            i11 += i12;
        }
    }

    void u2(RecyclerView.w wVar, RecyclerView.B b10, a aVar, int i10) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int v(RecyclerView.B b10) {
        return S1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int w(RecyclerView.B b10) {
        return T1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public boolean w0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int x(RecyclerView.B b10) {
        return U1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int y(RecyclerView.B b10) {
        return S1(b10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public int z(RecyclerView.B b10) {
        return T1(b10);
    }

    boolean z2() {
        return this.f15528u.k() == 0 && this.f15528u.h() == 0;
    }

    public LinearLayoutManager(Context context, int i10, boolean z10) {
        this.f15526s = 1;
        this.f15530w = false;
        this.f15531x = false;
        this.f15532y = false;
        this.f15533z = true;
        this.f15518A = -1;
        this.f15519B = androidx.customview.widget.a.INVALID_ID;
        this.f15521D = null;
        this.f15522E = new a();
        this.f15523F = new b();
        this.f15524G = 2;
        this.f15525H = new int[2];
        C2(i10);
        D2(z10);
    }

    @SuppressLint({"UnknownNullness"})
    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f15526s = 1;
        this.f15530w = false;
        this.f15531x = false;
        this.f15532y = false;
        this.f15533z = true;
        this.f15518A = -1;
        this.f15519B = androidx.customview.widget.a.INVALID_ID;
        this.f15521D = null;
        this.f15522E = new a();
        this.f15523F = new b();
        this.f15524G = 2;
        this.f15525H = new int[2];
        RecyclerView.p.d dVarM0 = RecyclerView.p.m0(context, attributeSet, i10, i11);
        C2(dVarM0.f15751a);
        D2(dVarM0.f15753c);
        E2(dVarM0.f15754d);
    }
}
