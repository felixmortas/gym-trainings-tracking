package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.w1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1719w1 implements G2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC1715v1 f21823a;

    private C1719w1(AbstractC1715v1 abstractC1715v1) {
        byte[] bArr = P1.f21490b;
        this.f21823a = abstractC1715v1;
        abstractC1715v1.f21817a = this;
    }

    public static C1719w1 K(AbstractC1715v1 abstractC1715v1) {
        C1719w1 c1719w1 = abstractC1715v1.f21817a;
        return c1719w1 != null ? c1719w1 : new C1719w1(abstractC1715v1);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void A(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof K1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f21823a.p(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC1715v1 abstractC1715v1 = this.f21823a;
            abstractC1715v1.u(i10, 2);
            int iD = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iD += AbstractC1715v1.d(((Integer) list.get(i12)).intValue());
            }
            abstractC1715v1.w(iD);
            while (i11 < list.size()) {
                abstractC1715v1.q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        K1 k10 = (K1) list;
        if (!z10) {
            while (i11 < k10.size()) {
                this.f21823a.p(i10, k10.c(i11));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v2 = this.f21823a;
        abstractC1715v2.u(i10, 2);
        int iD2 = 0;
        for (int i13 = 0; i13 < k10.size(); i13++) {
            iD2 += AbstractC1715v1.d(k10.c(i13));
        }
        abstractC1715v2.w(iD2);
        while (i11 < k10.size()) {
            abstractC1715v2.q(k10.c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void B(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof K1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    AbstractC1715v1 abstractC1715v1 = this.f21823a;
                    int iIntValue = ((Integer) list.get(i11)).intValue();
                    abstractC1715v1.v(i10, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i11++;
                }
                return;
            }
            AbstractC1715v1 abstractC1715v2 = this.f21823a;
            abstractC1715v2.u(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                int iIntValue2 = ((Integer) list.get(i12)).intValue();
                iC += AbstractC1715v1.c((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            abstractC1715v2.w(iC);
            while (i11 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i11)).intValue();
                abstractC1715v2.w((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i11++;
            }
            return;
        }
        K1 k10 = (K1) list;
        if (!z10) {
            while (i11 < k10.size()) {
                AbstractC1715v1 abstractC1715v3 = this.f21823a;
                int iC2 = k10.c(i11);
                abstractC1715v3.v(i10, (iC2 >> 31) ^ (iC2 + iC2));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v4 = this.f21823a;
        abstractC1715v4.u(i10, 2);
        int iC3 = 0;
        for (int i13 = 0; i13 < k10.size(); i13++) {
            int iC4 = k10.c(i13);
            iC3 += AbstractC1715v1.c((iC4 >> 31) ^ (iC4 + iC4));
        }
        abstractC1715v4.w(iC3);
        while (i11 < k10.size()) {
            int iC5 = k10.c(i11);
            abstractC1715v4.w((iC5 >> 31) ^ (iC5 + iC5));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void C(int i10, Object obj, InterfaceC1687p2 interfaceC1687p2) {
        this.f21823a.s(i10, (InterfaceC1637f2) obj, interfaceC1687p2);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void D(int i10, float f10) {
        this.f21823a.l(i10, Float.floatToRawIntBits(f10));
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void E(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f21823a.x(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 2);
        int iD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iD += AbstractC1715v1.d(((Long) list.get(i12)).longValue());
        }
        abstractC1715v1.w(iD);
        while (i11 < list.size()) {
            abstractC1715v1.y(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void F(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                AbstractC1715v1 abstractC1715v1 = this.f21823a;
                long jLongValue = ((Long) list.get(i11)).longValue();
                abstractC1715v1.x(i10, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v2 = this.f21823a;
        abstractC1715v2.u(i10, 2);
        int iD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            long jLongValue2 = ((Long) list.get(i12)).longValue();
            iD += AbstractC1715v1.d((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
        }
        abstractC1715v2.w(iD);
        while (i11 < list.size()) {
            long jLongValue3 = ((Long) list.get(i11)).longValue();
            abstractC1715v2.y((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void G(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f21823a.n(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            i12 += 8;
        }
        abstractC1715v1.w(i12);
        while (i11 < list.size()) {
            abstractC1715v1.o(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void H(int i10, long j10) {
        this.f21823a.n(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void I(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f21823a.t(i10, (String) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void J(int i10, long j10) {
        this.f21823a.x(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void a(int i10, Object obj, InterfaceC1687p2 interfaceC1687p2) {
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 3);
        interfaceC1687p2.c((InterfaceC1637f2) obj, abstractC1715v1.f21817a);
        abstractC1715v1.u(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void b(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f21823a.k(i10, (AbstractC1681o1) list.get(i11));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void c(int i10, String str) {
        this.f21823a.t(i10, str);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void d(int i10, boolean z10) {
        this.f21823a.j(i10, z10);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void e(int i10, AbstractC1681o1 abstractC1681o1) {
        this.f21823a.k(i10, abstractC1681o1);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void f(int i10, long j10) {
        this.f21823a.x(i10, j10);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.play_billing.G2
    public final void g(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f21823a.j(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            i12++;
        }
        abstractC1715v1.w(i12);
        while (i11 < list.size()) {
            abstractC1715v1.i(((Boolean) list.get(i11)).booleanValue() ? (byte) 1 : (byte) 0);
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void h(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f21823a.n(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        abstractC1715v1.w(i12);
        while (i11 < list.size()) {
            abstractC1715v1.o(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void i(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof K1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f21823a.p(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC1715v1 abstractC1715v1 = this.f21823a;
            abstractC1715v1.u(i10, 2);
            int iD = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iD += AbstractC1715v1.d(((Integer) list.get(i12)).intValue());
            }
            abstractC1715v1.w(iD);
            while (i11 < list.size()) {
                abstractC1715v1.q(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        K1 k10 = (K1) list;
        if (!z10) {
            while (i11 < k10.size()) {
                this.f21823a.p(i10, k10.c(i11));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v2 = this.f21823a;
        abstractC1715v2.u(i10, 2);
        int iD2 = 0;
        for (int i13 = 0; i13 < k10.size(); i13++) {
            iD2 += AbstractC1715v1.d(k10.c(i13));
        }
        abstractC1715v2.w(iD2);
        while (i11 < k10.size()) {
            abstractC1715v2.q(k10.c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void j(int i10, int i11) {
        this.f21823a.p(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void k(int i10, double d10) {
        this.f21823a.n(i10, Double.doubleToRawLongBits(d10));
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void l(int i10, long j10) {
        this.f21823a.x(i10, (j10 >> 63) ^ (j10 + j10));
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void m(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f21823a.x(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 2);
        int iD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iD += AbstractC1715v1.d(((Long) list.get(i12)).longValue());
        }
        abstractC1715v1.w(iD);
        while (i11 < list.size()) {
            abstractC1715v1.y(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void n(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f21823a.n(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            i12 += 8;
        }
        abstractC1715v1.w(i12);
        while (i11 < list.size()) {
            abstractC1715v1.o(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void o(int i10, int i11) {
        this.f21823a.l(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void p(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f21823a.l(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v1 = this.f21823a;
        abstractC1715v1.u(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            i12 += 4;
        }
        abstractC1715v1.w(i12);
        while (i11 < list.size()) {
            abstractC1715v1.m(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void q(int i10, int i11) {
        this.f21823a.v(i10, (i11 >> 31) ^ (i11 + i11));
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void r(int i10) {
        this.f21823a.u(i10, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void s(int i10) {
        this.f21823a.u(i10, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void t(int i10, int i11) {
        this.f21823a.v(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void u(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof K1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f21823a.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC1715v1 abstractC1715v1 = this.f21823a;
            abstractC1715v1.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC1715v1.w(i12);
            while (i11 < list.size()) {
                abstractC1715v1.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        K1 k10 = (K1) list;
        if (!z10) {
            while (i11 < k10.size()) {
                this.f21823a.l(i10, k10.c(i11));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v2 = this.f21823a;
        abstractC1715v2.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < k10.size(); i15++) {
            k10.c(i15);
            i14 += 4;
        }
        abstractC1715v2.w(i14);
        while (i11 < k10.size()) {
            abstractC1715v2.m(k10.c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void v(int i10, int i11) {
        this.f21823a.l(i10, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void w(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof K1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f21823a.v(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC1715v1 abstractC1715v1 = this.f21823a;
            abstractC1715v1.u(i10, 2);
            int iC = 0;
            for (int i12 = 0; i12 < list.size(); i12++) {
                iC += AbstractC1715v1.c(((Integer) list.get(i12)).intValue());
            }
            abstractC1715v1.w(iC);
            while (i11 < list.size()) {
                abstractC1715v1.w(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        K1 k10 = (K1) list;
        if (!z10) {
            while (i11 < k10.size()) {
                this.f21823a.v(i10, k10.c(i11));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v2 = this.f21823a;
        abstractC1715v2.u(i10, 2);
        int iC2 = 0;
        for (int i13 = 0; i13 < k10.size(); i13++) {
            iC2 += AbstractC1715v1.c(k10.c(i13));
        }
        abstractC1715v2.w(iC2);
        while (i11 < k10.size()) {
            abstractC1715v2.w(k10.c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void x(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!(list instanceof K1)) {
            if (!z10) {
                while (i11 < list.size()) {
                    this.f21823a.l(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            AbstractC1715v1 abstractC1715v1 = this.f21823a;
            abstractC1715v1.u(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            abstractC1715v1.w(i12);
            while (i11 < list.size()) {
                abstractC1715v1.m(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        K1 k10 = (K1) list;
        if (!z10) {
            while (i11 < k10.size()) {
                this.f21823a.l(i10, k10.c(i11));
                i11++;
            }
            return;
        }
        AbstractC1715v1 abstractC1715v2 = this.f21823a;
        abstractC1715v2.u(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < k10.size(); i15++) {
            k10.c(i15);
            i14 += 4;
        }
        abstractC1715v2.w(i14);
        while (i11 < k10.size()) {
            abstractC1715v2.m(k10.c(i11));
            i11++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void y(int i10, long j10) {
        this.f21823a.n(i10, j10);
    }

    @Override // com.google.android.gms.internal.play_billing.G2
    public final void z(int i10, int i11) {
        this.f21823a.p(i10, i11);
    }
}
