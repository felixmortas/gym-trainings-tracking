package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewDefaults;
import io.sentry.SentryLockReason;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1154h implements X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1153g f13306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f13307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f13308c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f13309d = 0;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.h$a */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13310a;

        static {
            int[] iArr = new int[l0.b.values().length];
            f13310a = iArr;
            try {
                iArr[l0.b.f13365j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13310a[l0.b.f13369n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13310a[l0.b.f13358c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13310a[l0.b.f13371p.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13310a[l0.b.f13364i.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13310a[l0.b.f13363h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13310a[l0.b.f13359d.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13310a[l0.b.f13362g.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13310a[l0.b.f13360e.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13310a[l0.b.f13368m.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13310a[l0.b.f13372q.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f13310a[l0.b.f13373r.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f13310a[l0.b.f13374s.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f13310a[l0.b.f13375t.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f13310a[l0.b.f13366k.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f13310a[l0.b.f13370o.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f13310a[l0.b.f13361f.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C1154h(AbstractC1153g abstractC1153g) {
        AbstractC1153g abstractC1153g2 = (AbstractC1153g) AbstractC1166u.b(abstractC1153g, "input");
        this.f13306a = abstractC1153g2;
        abstractC1153g2.f13281d = this;
    }

    public static C1154h O(AbstractC1153g abstractC1153g) {
        C1154h c1154h = abstractC1153g.f13281d;
        return c1154h != null ? c1154h : new C1154h(abstractC1153g);
    }

    private void P(Object obj, Y y10, C1159m c1159m) {
        int i10 = this.f13308c;
        this.f13308c = l0.c(l0.a(this.f13307b), 4);
        try {
            y10.b(obj, this, c1159m);
            if (this.f13307b != this.f13308c) {
                throw C1167v.h();
            }
            this.f13308c = i10;
        } catch (Throwable th) {
            this.f13308c = i10;
            throw th;
        }
    }

    private void Q(Object obj, Y y10, C1159m c1159m) throws C1167v {
        int iC = this.f13306a.C();
        AbstractC1153g abstractC1153g = this.f13306a;
        if (abstractC1153g.f13278a >= abstractC1153g.f13279b) {
            throw C1167v.i();
        }
        int iL = abstractC1153g.l(iC);
        this.f13306a.f13278a++;
        y10.b(obj, this, c1159m);
        this.f13306a.a(0);
        AbstractC1153g abstractC1153g2 = this.f13306a;
        abstractC1153g2.f13278a--;
        abstractC1153g2.k(iL);
    }

    private Object R(l0.b bVar, Class cls, C1159m c1159m) {
        switch (a.f13310a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(h());
            case 2:
                return c();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(o());
            case 5:
                return Integer.valueOf(d());
            case 6:
                return Long.valueOf(a());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(s());
            case Spacing.BLOCK /* 9 */:
                return Long.valueOf(M());
            case Spacing.BLOCK_END /* 10 */:
                return U(cls, c1159m);
            case Spacing.BLOCK_START /* 11 */:
                return Integer.valueOf(J());
            case 12:
                return Long.valueOf(i());
            case 13:
                return Integer.valueOf(p());
            case 14:
                return Long.valueOf(D());
            case SentryLockReason.ANY /* 15 */:
                return N();
            case 16:
                return Integer.valueOf(k());
            case 17:
                return Long.valueOf(w());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private Object S(Y y10, C1159m c1159m) {
        Object objF = y10.f();
        P(objF, y10, c1159m);
        y10.c(objF);
        return objF;
    }

    private Object T(Y y10, C1159m c1159m) throws C1167v {
        Object objF = y10.f();
        Q(objF, y10, c1159m);
        y10.c(objF);
        return objF;
    }

    private void W(int i10) throws C1167v {
        if (this.f13306a.d() != i10) {
            throw C1167v.m();
        }
    }

    private void X(int i10) throws C1167v.a {
        if (l0.b(this.f13307b) != i10) {
            throw C1167v.e();
        }
    }

    private void Y(int i10) throws C1167v {
        if ((i10 & 3) != 0) {
            throw C1167v.h();
        }
    }

    private void Z(int i10) throws C1167v {
        if ((i10 & 7) != 0) {
            throw C1167v.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void A(Map map, C.a aVar, C1159m c1159m) throws C1167v.a {
        X(2);
        int iL = this.f13306a.l(this.f13306a.C());
        Object objR = aVar.f13189b;
        Object objR2 = aVar.f13191d;
        while (true) {
            try {
                int iE = E();
                if (iE == Integer.MAX_VALUE || this.f13306a.e()) {
                    break;
                }
                if (iE == 1) {
                    objR = R(aVar.f13188a, null, null);
                } else if (iE != 2) {
                    try {
                        if (!I()) {
                            throw new C1167v("Unable to parse map entry.");
                        }
                    } catch (C1167v.a unused) {
                        if (!I()) {
                            throw new C1167v("Unable to parse map entry.");
                        }
                    }
                } else {
                    objR2 = R(aVar.f13190c, aVar.f13191d.getClass(), c1159m);
                }
            } catch (Throwable th) {
                this.f13306a.k(iL);
                throw th;
            }
        }
        map.put(objR, objR2);
        this.f13306a.k(iL);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void B(Object obj, Y y10, C1159m c1159m) throws C1167v.a {
        X(3);
        P(obj, y10, c1159m);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void C(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 2) {
            int iC = this.f13306a.C();
            Y(iC);
            int iD = this.f13306a.d() + iC;
            do {
                list.add(Integer.valueOf(this.f13306a.q()));
            } while (this.f13306a.d() < iD);
            return;
        }
        if (iB2 != 5) {
            throw C1167v.e();
        }
        do {
            list.add(Integer.valueOf(this.f13306a.q()));
            if (this.f13306a.e()) {
                return;
            } else {
                iB = this.f13306a.B();
            }
        } while (iB == this.f13307b);
        this.f13309d = iB;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long D() throws C1167v.a {
        X(0);
        return this.f13306a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int E() {
        int i10 = this.f13309d;
        if (i10 != 0) {
            this.f13307b = i10;
            this.f13309d = 0;
        } else {
            this.f13307b = this.f13306a.B();
        }
        int i11 = this.f13307b;
        return (i11 == 0 || i11 == this.f13308c) ? ViewDefaults.NUMBER_OF_LINES : l0.a(i11);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void F(List list) throws C1167v.a {
        V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void G(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 2) {
            int iC = this.f13306a.C();
            Y(iC);
            int iD = this.f13306a.d() + iC;
            do {
                list.add(Float.valueOf(this.f13306a.s()));
            } while (this.f13306a.d() < iD);
            return;
        }
        if (iB2 != 5) {
            throw C1167v.e();
        }
        do {
            list.add(Float.valueOf(this.f13306a.s()));
            if (this.f13306a.e()) {
                return;
            } else {
                iB = this.f13306a.B();
            }
        } while (iB == this.f13307b);
        this.f13309d = iB;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void H(List list, Y y10, C1159m c1159m) throws C1167v.a {
        int iB;
        if (l0.b(this.f13307b) != 3) {
            throw C1167v.e();
        }
        int i10 = this.f13307b;
        do {
            list.add(S(y10, c1159m));
            if (this.f13306a.e() || this.f13309d != 0) {
                return;
            } else {
                iB = this.f13306a.B();
            }
        } while (iB == i10);
        this.f13309d = iB;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public boolean I() {
        int i10;
        if (this.f13306a.e() || (i10 = this.f13307b) == this.f13308c) {
            return false;
        }
        return this.f13306a.E(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int J() throws C1167v.a {
        X(5);
        return this.f13306a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void K(List list) throws C1167v.a {
        int iB;
        if (l0.b(this.f13307b) != 2) {
            throw C1167v.e();
        }
        do {
            list.add(c());
            if (this.f13306a.e()) {
                return;
            } else {
                iB = this.f13306a.B();
            }
        } while (iB == this.f13307b);
        this.f13309d = iB;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void L(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 1) {
            do {
                list.add(Double.valueOf(this.f13306a.o()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iC = this.f13306a.C();
        Z(iC);
        int iD = this.f13306a.d() + iC;
        do {
            list.add(Double.valueOf(this.f13306a.o()));
        } while (this.f13306a.d() < iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long M() throws C1167v.a {
        X(0);
        return this.f13306a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public String N() throws C1167v.a {
        X(2);
        return this.f13306a.A();
    }

    public Object U(Class cls, C1159m c1159m) throws C1167v.a {
        X(2);
        return T(U.a().c(cls), c1159m);
    }

    public void V(List list, boolean z10) throws C1167v.a {
        int iB;
        int iB2;
        if (l0.b(this.f13307b) != 2) {
            throw C1167v.e();
        }
        if (!(list instanceof InterfaceC1171z) || z10) {
            do {
                list.add(z10 ? N() : e());
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        InterfaceC1171z interfaceC1171z = (InterfaceC1171z) list;
        do {
            interfaceC1171z.d0(c());
            if (this.f13306a.e()) {
                return;
            } else {
                iB2 = this.f13306a.B();
            }
        } while (iB2 == this.f13307b);
        this.f13309d = iB2;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long a() throws C1167v.a {
        X(1);
        return this.f13306a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int b() {
        return this.f13307b;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public AbstractC1152f c() throws C1167v.a {
        X(2);
        return this.f13306a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int d() throws C1167v.a {
        X(5);
        return this.f13306a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public String e() throws C1167v.a {
        X(2);
        return this.f13306a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void f(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 2) {
            int iC = this.f13306a.C();
            Y(iC);
            int iD = this.f13306a.d() + iC;
            do {
                list.add(Integer.valueOf(this.f13306a.v()));
            } while (this.f13306a.d() < iD);
            return;
        }
        if (iB2 != 5) {
            throw C1167v.e();
        }
        do {
            list.add(Integer.valueOf(this.f13306a.v()));
            if (this.f13306a.e()) {
                return;
            } else {
                iB = this.f13306a.B();
            }
        } while (iB == this.f13307b);
        this.f13309d = iB;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void g(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Long.valueOf(this.f13306a.y()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Long.valueOf(this.f13306a.y()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public boolean h() throws C1167v.a {
        X(0);
        return this.f13306a.m();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long i() throws C1167v.a {
        X(1);
        return this.f13306a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void j(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Long.valueOf(this.f13306a.D()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Long.valueOf(this.f13306a.D()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int k() throws C1167v.a {
        X(0);
        return this.f13306a.C();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void l(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Long.valueOf(this.f13306a.u()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Long.valueOf(this.f13306a.u()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void m(Object obj, Y y10, C1159m c1159m) throws C1167v {
        X(2);
        Q(obj, y10, c1159m);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void n(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Integer.valueOf(this.f13306a.p()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Integer.valueOf(this.f13306a.p()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int o() throws C1167v.a {
        X(0);
        return this.f13306a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int p() throws C1167v.a {
        X(0);
        return this.f13306a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void q(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Boolean.valueOf(this.f13306a.m()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Boolean.valueOf(this.f13306a.m()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void r(List list) throws C1167v.a {
        V(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public double readDouble() throws C1167v.a {
        X(1);
        return this.f13306a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public float readFloat() throws C1167v.a {
        X(5);
        return this.f13306a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public int s() throws C1167v.a {
        X(0);
        return this.f13306a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void t(List list, Y y10, C1159m c1159m) throws C1167v.a {
        int iB;
        if (l0.b(this.f13307b) != 2) {
            throw C1167v.e();
        }
        int i10 = this.f13307b;
        do {
            list.add(T(y10, c1159m));
            if (this.f13306a.e() || this.f13309d != 0) {
                return;
            } else {
                iB = this.f13306a.B();
            }
        } while (iB == i10);
        this.f13309d = iB;
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void u(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 1) {
            do {
                list.add(Long.valueOf(this.f13306a.r()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iC = this.f13306a.C();
        Z(iC);
        int iD = this.f13306a.d() + iC;
        do {
            list.add(Long.valueOf(this.f13306a.r()));
        } while (this.f13306a.d() < iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void v(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Integer.valueOf(this.f13306a.x()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Integer.valueOf(this.f13306a.x()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public long w() throws C1167v.a {
        X(0);
        return this.f13306a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void x(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Integer.valueOf(this.f13306a.C()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Integer.valueOf(this.f13306a.C()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void y(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 1) {
            do {
                list.add(Long.valueOf(this.f13306a.w()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iC = this.f13306a.C();
        Z(iC);
        int iD = this.f13306a.d() + iC;
        do {
            list.add(Long.valueOf(this.f13306a.w()));
        } while (this.f13306a.d() < iD);
    }

    @Override // androidx.datastore.preferences.protobuf.X
    public void z(List list) throws C1167v {
        int iB;
        int iB2 = l0.b(this.f13307b);
        if (iB2 == 0) {
            do {
                list.add(Integer.valueOf(this.f13306a.t()));
                if (this.f13306a.e()) {
                    return;
                } else {
                    iB = this.f13306a.B();
                }
            } while (iB == this.f13307b);
            this.f13309d = iB;
            return;
        }
        if (iB2 != 2) {
            throw C1167v.e();
        }
        int iD = this.f13306a.d() + this.f13306a.C();
        do {
            list.add(Integer.valueOf(this.f13306a.t()));
        } while (this.f13306a.d() < iD);
        W(iD);
    }
}
