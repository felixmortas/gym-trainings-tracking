package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.Spacing;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1156j implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1155i f13326a;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13327a;

        static {
            int[] iArr = new int[l0.b.values().length];
            f13327a = iArr;
            try {
                iArr[l0.b.f13365j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13327a[l0.b.f13364i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13327a[l0.b.f13362g.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13327a[l0.b.f13372q.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13327a[l0.b.f13374s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13327a[l0.b.f13370o.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13327a[l0.b.f13363h.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13327a[l0.b.f13360e.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13327a[l0.b.f13373r.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13327a[l0.b.f13375t.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13327a[l0.b.f13361f.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13327a[l0.b.f13366k.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private C1156j(AbstractC1155i abstractC1155i) {
        AbstractC1155i abstractC1155i2 = (AbstractC1155i) AbstractC1166u.b(abstractC1155i, "output");
        this.f13326a = abstractC1155i2;
        abstractC1155i2.f13313a = this;
    }

    public static C1156j P(AbstractC1155i abstractC1155i) {
        C1156j c1156j = abstractC1155i.f13313a;
        return c1156j != null ? c1156j : new C1156j(abstractC1155i);
    }

    private void Q(int i10, boolean z10, Object obj, C.a aVar) {
        this.f13326a.M0(i10, 2);
        this.f13326a.O0(C.b(aVar, Boolean.valueOf(z10), obj));
        C.e(this.f13326a, aVar, Boolean.valueOf(z10), obj);
    }

    private void R(int i10, C.a aVar, Map map) {
        int size = map.size();
        int[] iArr = new int[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            iArr[i11] = ((Integer) it.next()).intValue();
            i11++;
        }
        Arrays.sort(iArr);
        for (int i12 = 0; i12 < size; i12++) {
            int i13 = iArr[i12];
            Object obj = map.get(Integer.valueOf(i13));
            this.f13326a.M0(i10, 2);
            this.f13326a.O0(C.b(aVar, Integer.valueOf(i13), obj));
            C.e(this.f13326a, aVar, Integer.valueOf(i13), obj);
        }
    }

    private void S(int i10, C.a aVar, Map map) {
        int size = map.size();
        long[] jArr = new long[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            jArr[i11] = ((Long) it.next()).longValue();
            i11++;
        }
        Arrays.sort(jArr);
        for (int i12 = 0; i12 < size; i12++) {
            long j10 = jArr[i12];
            Object obj = map.get(Long.valueOf(j10));
            this.f13326a.M0(i10, 2);
            this.f13326a.O0(C.b(aVar, Long.valueOf(j10), obj));
            C.e(this.f13326a, aVar, Long.valueOf(j10), obj);
        }
    }

    private void T(int i10, C.a aVar, Map map) {
        switch (a.f13327a[aVar.f13188a.ordinal()]) {
            case 1:
                Object obj = map.get(Boolean.FALSE);
                if (obj != null) {
                    Q(i10, false, obj, aVar);
                }
                Object obj2 = map.get(Boolean.TRUE);
                if (obj2 != null) {
                    Q(i10, true, obj2, aVar);
                    return;
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                R(i10, aVar, map);
                return;
            case 7:
            case 8:
            case Spacing.BLOCK /* 9 */:
            case Spacing.BLOCK_END /* 10 */:
            case Spacing.BLOCK_START /* 11 */:
                S(i10, aVar, map);
                return;
            case 12:
                U(i10, aVar, map);
                return;
            default:
                throw new IllegalArgumentException("does not support key type: " + aVar.f13188a);
        }
    }

    private void U(int i10, C.a aVar, Map map) {
        int size = map.size();
        String[] strArr = new String[size];
        Iterator it = map.keySet().iterator();
        int i11 = 0;
        while (it.hasNext()) {
            strArr[i11] = (String) it.next();
            i11++;
        }
        Arrays.sort(strArr);
        for (int i12 = 0; i12 < size; i12++) {
            String str = strArr[i12];
            Object obj = map.get(str);
            this.f13326a.M0(i10, 2);
            this.f13326a.O0(C.b(aVar, str, obj));
            C.e(this.f13326a, aVar, str, obj);
        }
    }

    private void V(int i10, Object obj) {
        if (obj instanceof String) {
            this.f13326a.K0(i10, (String) obj);
        } else {
            this.f13326a.e0(i10, (AbstractC1152f) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void A(int i10, long j10) {
        this.f13326a.w0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void B(int i10, boolean z10) {
        this.f13326a.a0(i10, z10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void C(int i10, int i11) {
        this.f13326a.C0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void D(int i10) {
        this.f13326a.M0(i10, 3);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void E(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.m0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iO = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iO += AbstractC1155i.o(((Long) list.get(i12)).longValue());
        }
        this.f13326a.O0(iO);
        while (i11 < list.size()) {
            this.f13326a.n0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void F(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.C0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iF = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iF += AbstractC1155i.F(((Integer) list.get(i12)).intValue());
        }
        this.f13326a.O0(iF);
        while (i11 < list.size()) {
            this.f13326a.D0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void G(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.a0(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iD += AbstractC1155i.d(((Boolean) list.get(i12)).booleanValue());
        }
        this.f13326a.O0(iD);
        while (i11 < list.size()) {
            this.f13326a.b0(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void H(int i10, float f10) {
        this.f13326a.o0(i10, f10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void I(int i10) {
        this.f13326a.M0(i10, 4);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void J(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.G0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iJ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iJ += AbstractC1155i.J(((Integer) list.get(i12)).intValue());
        }
        this.f13326a.O0(iJ);
        while (i11 < list.size()) {
            this.f13326a.H0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void K(int i10, int i11) {
        this.f13326a.i0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void L(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.w0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iX = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iX += AbstractC1155i.x(((Long) list.get(i12)).longValue());
        }
        this.f13326a.O0(iX);
        while (i11 < list.size()) {
            this.f13326a.x0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void M(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.g0(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += AbstractC1155i.i(((Double) list.get(i13)).doubleValue());
        }
        this.f13326a.O0(i12);
        while (i11 < list.size()) {
            this.f13326a.h0(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void N(int i10, int i11) {
        this.f13326a.G0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void O(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f13326a.e0(i10, (AbstractC1152f) list.get(i11));
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void a(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.o0(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iQ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ += AbstractC1155i.q(((Float) list.get(i12)).floatValue());
        }
        this.f13326a.O0(iQ);
        while (i11 < list.size()) {
            this.f13326a.p0(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public final void b(int i10, Object obj) {
        if (obj instanceof AbstractC1152f) {
            this.f13326a.B0(i10, (AbstractC1152f) obj);
        } else {
            this.f13326a.A0(i10, (J) obj);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void c(int i10, int i11) {
        this.f13326a.k0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void d(int i10, List list) {
        int i11 = 0;
        if (!(list instanceof InterfaceC1171z)) {
            while (i11 < list.size()) {
                this.f13326a.K0(i10, (String) list.get(i11));
                i11++;
            }
        } else {
            InterfaceC1171z interfaceC1171z = (InterfaceC1171z) list;
            while (i11 < list.size()) {
                V(i10, interfaceC1171z.j0(i11));
                i11++;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void e(int i10, List list, Y y10) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            s(i10, list.get(i11), y10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void f(int i10, String str) {
        this.f13326a.K0(i10, str);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void g(int i10, long j10) {
        this.f13326a.P0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void h(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.u0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iV = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iV += AbstractC1155i.v(((Integer) list.get(i12)).intValue());
        }
        this.f13326a.O0(iV);
        while (i11 < list.size()) {
            this.f13326a.v0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void i(int i10, int i11) {
        this.f13326a.u0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void j(int i10, AbstractC1152f abstractC1152f) {
        this.f13326a.e0(i10, abstractC1152f);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void k(int i10, long j10) {
        this.f13326a.E0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void l(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.k0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iM = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iM += AbstractC1155i.m(((Integer) list.get(i12)).intValue());
        }
        this.f13326a.O0(iM);
        while (i11 < list.size()) {
            this.f13326a.l0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void m(int i10, Object obj, Y y10) {
        this.f13326a.y0(i10, (J) obj, y10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void n(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.N0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iQ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iQ += AbstractC1155i.Q(((Integer) list.get(i12)).intValue());
        }
        this.f13326a.O0(iQ);
        while (i11 < list.size()) {
            this.f13326a.O0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void o(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.I0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iL = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iL += AbstractC1155i.L(((Long) list.get(i12)).longValue());
        }
        this.f13326a.O0(iL);
        while (i11 < list.size()) {
            this.f13326a.J0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void p(int i10, long j10) {
        this.f13326a.I0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void q(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.i0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iK = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iK += AbstractC1155i.k(((Integer) list.get(i12)).intValue());
        }
        this.f13326a.O0(iK);
        while (i11 < list.size()) {
            this.f13326a.j0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void r(int i10, C.a aVar, Map map) {
        if (this.f13326a.X()) {
            T(i10, aVar, map);
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f13326a.M0(i10, 2);
            this.f13326a.O0(C.b(aVar, entry.getKey(), entry.getValue()));
            C.e(this.f13326a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void s(int i10, Object obj, Y y10) {
        this.f13326a.r0(i10, (J) obj, y10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void t(int i10, int i11) {
        this.f13326a.N0(i10, i11);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void u(int i10, double d10) {
        this.f13326a.g0(i10, d10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void v(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.E0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iH = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iH += AbstractC1155i.H(((Long) list.get(i12)).longValue());
        }
        this.f13326a.O0(iH);
        while (i11 < list.size()) {
            this.f13326a.F0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void w(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f13326a.P0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f13326a.M0(i10, 2);
        int iS = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iS += AbstractC1155i.S(((Long) list.get(i12)).longValue());
        }
        this.f13326a.O0(iS);
        while (i11 < list.size()) {
            this.f13326a.Q0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void x(int i10, long j10) {
        this.f13326a.m0(i10, j10);
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public m0.a y() {
        return m0.a.ASCENDING;
    }

    @Override // androidx.datastore.preferences.protobuf.m0
    public void z(int i10, List list, Y y10) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            m(i10, list.get(i11), y10);
        }
    }
}
