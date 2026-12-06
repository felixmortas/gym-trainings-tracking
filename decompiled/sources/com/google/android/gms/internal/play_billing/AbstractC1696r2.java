package com.google.android.gms.internal.play_billing;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
abstract class AbstractC1696r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AbstractC1716v2 f21784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f21785b = 0;

    static {
        int i10 = C1672m2.f21745d;
        f21784a = new C1724x2();
    }

    public static void A(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.p(i10, list, z10);
    }

    public static void B(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.i(i10, list, z10);
    }

    public static void C(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.E(i10, list, z10);
    }

    public static void D(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.u(i10, list, z10);
    }

    public static void E(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.h(i10, list, z10);
    }

    public static void a(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.B(i10, list, z10);
    }

    public static void b(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.F(i10, list, z10);
    }

    public static void c(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.w(i10, list, z10);
    }

    public static void d(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.m(i10, list, z10);
    }

    static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static int f(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K1)) {
            int iD = 0;
            while (i10 < size) {
                iD += AbstractC1715v1.d(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iD;
        }
        K1 k10 = (K1) list;
        int iD2 = 0;
        while (i10 < size) {
            iD2 += AbstractC1715v1.d(k10.c(i10));
            i10++;
        }
        return iD2;
    }

    static int g(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC1715v1.c(i10 << 3) + 4);
    }

    static int h(List list) {
        return list.size() * 4;
    }

    static int i(int i10, List list, boolean z10) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (AbstractC1715v1.c(i10 << 3) + 8);
    }

    static int j(List list) {
        return list.size() * 8;
    }

    static int k(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K1)) {
            int iD = 0;
            while (i10 < size) {
                iD += AbstractC1715v1.d(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iD;
        }
        K1 k10 = (K1) list;
        int iD2 = 0;
        while (i10 < size) {
            iD2 += AbstractC1715v1.d(k10.c(i10));
            i10++;
        }
        return iD2;
    }

    static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iD += AbstractC1715v1.d(((Long) list.get(i10)).longValue());
        }
        return iD;
    }

    static int m(int i10, Object obj, InterfaceC1687p2 interfaceC1687p2) {
        return AbstractC1715v1.c(i10 << 3) + AbstractC1715v1.a((InterfaceC1637f2) obj, interfaceC1687p2);
    }

    static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K1)) {
            int iC = 0;
            while (i10 < size) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                iC += AbstractC1715v1.c((iIntValue >> 31) ^ (iIntValue + iIntValue));
                i10++;
            }
            return iC;
        }
        K1 k10 = (K1) list;
        int iC2 = 0;
        while (i10 < size) {
            int iC3 = k10.c(i10);
            iC2 += AbstractC1715v1.c((iC3 >> 31) ^ (iC3 + iC3));
            i10++;
        }
        return iC2;
    }

    static int o(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i10 = 0; i10 < size; i10++) {
            long jLongValue = ((Long) list.get(i10)).longValue();
            iD += AbstractC1715v1.d((jLongValue >> 63) ^ (jLongValue + jLongValue));
        }
        return iD;
    }

    static int p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof K1)) {
            int iC = 0;
            while (i10 < size) {
                iC += AbstractC1715v1.c(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return iC;
        }
        K1 k10 = (K1) list;
        int iC2 = 0;
        while (i10 < size) {
            iC2 += AbstractC1715v1.c(k10.c(i10));
            i10++;
        }
        return iC2;
    }

    static int q(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iD = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iD += AbstractC1715v1.d(((Long) list.get(i10)).longValue());
        }
        return iD;
    }

    public static AbstractC1716v2 r() {
        return f21784a;
    }

    static Object s(Object obj, int i10, int i11, Object obj2, AbstractC1716v2 abstractC1716v2) {
        if (obj2 == null) {
            obj2 = abstractC1716v2.a(obj);
        }
        ((C1720w2) obj2).j(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    static void t(A1 a10, Object obj, Object obj2) {
        android.support.v4.media.session.b.a(obj2);
        throw null;
    }

    static void u(AbstractC1716v2 abstractC1716v2, Object obj, Object obj2) {
        J1 j10 = (J1) obj;
        C1720w2 c1720w2E = j10.zzc;
        C1720w2 c1720w2 = ((J1) obj2).zzc;
        if (!C1720w2.c().equals(c1720w2)) {
            if (C1720w2.c().equals(c1720w2E)) {
                c1720w2E = C1720w2.e(c1720w2E, c1720w2);
            } else {
                c1720w2E.d(c1720w2);
            }
        }
        j10.zzc = c1720w2E;
    }

    public static void v(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.g(i10, list, z10);
    }

    public static void w(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.G(i10, list, z10);
    }

    public static void x(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.A(i10, list, z10);
    }

    public static void y(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.x(i10, list, z10);
    }

    public static void z(int i10, List list, G2 g10, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        g10.n(i10, list, z10);
    }
}
