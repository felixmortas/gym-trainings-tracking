package androidx.datastore.preferences.protobuf;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.drawable.InsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.utils.PurchaseParamsValidator;
import io.sentry.SentryLockReason;
import io.sentry.vendor.Base64;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
final class M implements Y {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f13197r = new int[0];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Unsafe f13198s = j0.D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f13199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f13200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f13201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f13202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final J f13203e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f13204f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f13205g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f13206h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f13207i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int[] f13208j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f13209k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f13210l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final O f13211m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final A f13212n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final f0 f13213o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final AbstractC1160n f13214p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final E f13215q;

    private M(int[] iArr, Object[] objArr, int i10, int i11, J j10, boolean z10, boolean z11, int[] iArr2, int i12, int i13, O o10, A a10, f0 f0Var, AbstractC1160n abstractC1160n, E e10) {
        this.f13199a = iArr;
        this.f13200b = objArr;
        this.f13201c = i10;
        this.f13202d = i11;
        this.f13205g = j10 instanceof AbstractC1165t;
        this.f13206h = z10;
        this.f13204f = abstractC1160n != null && abstractC1160n.e(j10);
        this.f13207i = z11;
        this.f13208j = iArr2;
        this.f13209k = i12;
        this.f13210l = i13;
        this.f13211m = o10;
        this.f13212n = a10;
        this.f13213o = f0Var;
        this.f13214p = abstractC1160n;
        this.f13203e = j10;
        this.f13215q = e10;
    }

    private static boolean A(Object obj, int i10, Y y10) {
        return y10.d(j0.C(obj, U(i10)));
    }

    private boolean B(Object obj, int i10, int i11) {
        List list = (List) j0.C(obj, U(i10));
        if (list.isEmpty()) {
            return true;
        }
        Y yS = s(i11);
        for (int i12 = 0; i12 < list.size(); i12++) {
            if (!yS.d(list.get(i12))) {
                return false;
            }
        }
        return true;
    }

    private boolean C(Object obj, int i10, int i11) {
        Map mapE = this.f13215q.e(j0.C(obj, U(i10)));
        if (mapE.isEmpty()) {
            return true;
        }
        if (this.f13215q.b(r(i11)).f13190c.a() != l0.c.MESSAGE) {
            return true;
        }
        Y yC = null;
        for (Object obj2 : mapE.values()) {
            if (yC == null) {
                yC = U.a().c(obj2.getClass());
            }
            if (!yC.d(obj2)) {
                return false;
            }
        }
        return true;
    }

    private static boolean D(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1165t) {
            return ((AbstractC1165t) obj).B();
        }
        return true;
    }

    private boolean E(Object obj, Object obj2, int i10) {
        long jB0 = b0(i10) & 1048575;
        return j0.z(obj, jB0) == j0.z(obj2, jB0);
    }

    private boolean F(Object obj, int i10, int i11) {
        return j0.z(obj, (long) (b0(i11) & 1048575)) == i10;
    }

    private static boolean G(int i10) {
        return (i10 & 268435456) != 0;
    }

    private static List H(Object obj, long j10) {
        return (List) j0.C(obj, j10);
    }

    private static long I(Object obj, long j10) {
        return j0.A(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:231:0x06d8 A[Catch: all -> 0x06f9, TRY_LEAVE, TryCatch #13 {all -> 0x06f9, blocks: (B:229:0x06d2, B:231:0x06d8, B:242:0x06fd, B:243:0x0702), top: B:280:0x06d2 }] */
    /* JADX WARN: Code duplicated, block: B:236:0x06e5 A[LOOP:2: B:234:0x06e1->B:236:0x06e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:241:0x06fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:242:0x06fd A[Catch: all -> 0x06f9, TRY_ENTER, TryCatch #13 {all -> 0x06f9, blocks: (B:229:0x06d2, B:231:0x06d8, B:242:0x06fd, B:243:0x0702), top: B:280:0x06d2 }] */
    /* JADX WARN: Code duplicated, block: B:248:0x070f A[LOOP:3: B:246:0x070b->B:248:0x070f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:258:0x0732 A[LOOP:4: B:256:0x072e->B:258:0x0732, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:261:0x0745  */
    /* JADX WARN: Code duplicated, block: B:320:0x06de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x0708 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:? A[RETURN, SYNTHETIC] */
    private void J(f0 f0Var, AbstractC1160n abstractC1160n, Object obj, X x10, C1159m c1159m) throws Throwable {
        Object obj2;
        int i10;
        Object objO;
        f0 f0Var2;
        M m10;
        Object obj3;
        Object objF;
        f0 f0Var3;
        AbstractC1160n abstractC1160n2;
        Object objB;
        f0 f0Var4;
        int i11;
        Object objO2;
        int i12;
        X x11;
        M m11;
        Object obj4;
        Object obj5;
        M m12 = this;
        C1159m c1159m2 = c1159m;
        C1163q c1163qD = null;
        Object objG = null;
        while (true) {
            try {
                int iE = x10.E();
                int iA0 = m12.a0(iE);
                if (iA0 >= 0) {
                    obj3 = obj;
                    c1159m = c1159m2;
                    objF = objG;
                    f0Var3 = f0Var;
                    X x12 = x10;
                    try {
                        int iN0 = m12.n0(iA0);
                        try {
                            switch (m0(iN0)) {
                                case 0:
                                    j0.N(obj3, U(iN0), x12.readDouble());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 1:
                                    j0.O(obj3, U(iN0), x12.readFloat());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 2:
                                    j0.Q(obj3, U(iN0), x12.M());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 3:
                                    j0.Q(obj3, U(iN0), x12.w());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 4:
                                    j0.P(obj3, U(iN0), x12.s());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 5:
                                    j0.Q(obj3, U(iN0), x12.a());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 6:
                                    j0.P(obj3, U(iN0), x12.d());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 7:
                                    j0.H(obj3, U(iN0), x12.h());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 8:
                                    m12.e0(obj3, iN0, x12);
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case Spacing.BLOCK /* 9 */:
                                    J j10 = (J) m12.O(obj3, iA0);
                                    x12.m(j10, m12.s(iA0), c1159m);
                                    m12.k0(obj3, iA0, j10);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case Spacing.BLOCK_END /* 10 */:
                                    j0.R(obj3, U(iN0), x12.c());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case Spacing.BLOCK_START /* 11 */:
                                    j0.P(obj3, U(iN0), x12.k());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 12:
                                    int iO = x12.o();
                                    m12.q(iA0);
                                    j0.P(obj3, U(iN0), iO);
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 13:
                                    j0.P(obj3, U(iN0), x12.J());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 14:
                                    j0.Q(obj3, U(iN0), x12.i());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case SentryLockReason.ANY /* 15 */:
                                    j0.P(obj3, U(iN0), x12.p());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 16:
                                    j0.Q(obj3, U(iN0), x12.D());
                                    m12.h0(obj3, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 17:
                                    J j11 = (J) m12.O(obj3, iA0);
                                    x12.B(j11, m12.s(iA0), c1159m);
                                    m12.k0(obj3, iA0, j11);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 18:
                                    x12.L(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case Base64.Encoder.LINE_GROUPS /* 19 */:
                                    x12.G(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 20:
                                    x12.l(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 21:
                                    x12.j(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 22:
                                    x12.z(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 23:
                                    x12.u(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 24:
                                    x12.C(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 25:
                                    x12.q(m12.f13212n.e(obj3, U(iN0)));
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 26:
                                    m12.f0(obj3, iN0, x12);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 27:
                                    f0Var = f0Var3;
                                    obj2 = obj3;
                                    M m13 = m12;
                                    try {
                                        c1159m = c1159m;
                                        try {
                                            m12.d0(obj2, iN0, x12, m13.s(iA0), c1159m);
                                            objG = objF;
                                        } catch (C1167v.a unused) {
                                            objG = objF;
                                            try {
                                                if (f0Var.q(x12)) {
                                                    if (objG == null) {
                                                        objG = f0Var.f(obj2);
                                                    }
                                                    if (!f0Var.m(objG, x12)) {
                                                        objO2 = objG;
                                                        for (i11 = m12.f13209k; i11 < m12.f13210l; i11++) {
                                                            objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                        }
                                                        if (objO2 == null) {
                                                            return;
                                                        }
                                                        f0Var.o(obj2, objO2);
                                                        return;
                                                    }
                                                } else if (!x12.I()) {
                                                    objO2 = objG;
                                                    for (i12 = m12.f13209k; i12 < m12.f13210l; i12++) {
                                                        objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    f0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } catch (Throwable th) {
                                                th = th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (C1167v.a unused2) {
                                        c1159m = c1159m;
                                        m12 = m13;
                                        x12 = x12;
                                    }
                                    c1159m2 = c1159m;
                                    break;
                                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                                    x11 = x12;
                                    m11 = m12;
                                    x11.K(m11.f13212n.e(obj3, U(iN0)));
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                                    x11 = x12;
                                    f0Var = f0Var3;
                                    obj2 = obj3;
                                    m11 = m12;
                                    try {
                                        try {
                                            x11.x(m11.f13212n.e(obj2, U(iN0)));
                                            m12 = m11;
                                            objG = objF;
                                        } catch (C1167v.a unused3) {
                                            m12 = m11;
                                            objG = objF;
                                            x12 = x11;
                                            if (f0Var.q(x12)) {
                                                if (objG == null) {
                                                    objG = f0Var.f(obj2);
                                                }
                                                if (!f0Var.m(objG, x12)) {
                                                    objO2 = objG;
                                                    while (i11 < m12.f13210l) {
                                                        objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    f0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!x12.I()) {
                                                objO2 = objG;
                                                while (i12 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        }
                                        c1159m2 = c1159m;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        m12 = m11;
                                        objG = objF;
                                        i10 = m12.f13209k;
                                        objO = objG;
                                        while (i10 < m12.f13210l) {
                                            objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                            i10++;
                                            m12 = this;
                                        }
                                        f0Var2 = f0Var;
                                        if (objO != null) {
                                            f0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 30:
                                    m11 = m12;
                                    obj2 = obj3;
                                    x11 = x12;
                                    objG = objF;
                                    try {
                                        try {
                                            List listE = m11.f13212n.e(obj2, U(iN0));
                                            x11.n(listE);
                                            try {
                                                m11.q(iA0);
                                                obj4 = obj2;
                                                try {
                                                    objG = a0.z(obj4, iE, listE, null, objG, f0Var);
                                                    c1159m = c1159m;
                                                    m12 = m11;
                                                } catch (C1167v.a unused4) {
                                                    f0Var = f0Var;
                                                    obj2 = obj4;
                                                    m12 = m11;
                                                    x12 = x11;
                                                    if (f0Var.q(x12)) {
                                                        if (objG == null) {
                                                            objG = f0Var.f(obj2);
                                                        }
                                                        if (!f0Var.m(objG, x12)) {
                                                            objO2 = objG;
                                                            while (i11 < m12.f13210l) {
                                                                objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                            }
                                                            if (objO2 == null) {
                                                                return;
                                                            }
                                                            f0Var.o(obj2, objO2);
                                                            return;
                                                        }
                                                    } else if (!x12.I()) {
                                                        objO2 = objG;
                                                        while (i12 < m12.f13210l) {
                                                            objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                                        }
                                                        if (objO2 == null) {
                                                            return;
                                                        }
                                                        f0Var.o(obj2, objO2);
                                                        return;
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    obj2 = obj4;
                                                    f0Var = f0Var;
                                                    m12 = m11;
                                                    i10 = m12.f13209k;
                                                    objO = objG;
                                                    while (i10 < m12.f13210l) {
                                                        objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                                        i10++;
                                                        m12 = this;
                                                    }
                                                    f0Var2 = f0Var;
                                                    if (objO != null) {
                                                        f0Var2.o(obj2, objO);
                                                    }
                                                    throw th;
                                                }
                                                c1159m2 = c1159m;
                                            } catch (Throwable th5) {
                                                th = th5;
                                                f0Var = f0Var;
                                                objF = objG;
                                                m12 = m11;
                                                objG = objF;
                                                i10 = m12.f13209k;
                                                objO = objG;
                                                while (i10 < m12.f13210l) {
                                                    objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                                    i10++;
                                                    m12 = this;
                                                }
                                                f0Var2 = f0Var;
                                                if (objO != null) {
                                                    f0Var2.o(obj2, objO);
                                                }
                                                throw th;
                                            }
                                            break;
                                        } catch (C1167v.a unused5) {
                                            m12 = m11;
                                            x12 = x11;
                                            if (f0Var.q(x12)) {
                                                if (objG == null) {
                                                    objG = f0Var.f(obj2);
                                                }
                                                if (!f0Var.m(objG, x12)) {
                                                    objO2 = objG;
                                                    while (i11 < m12.f13210l) {
                                                        objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    f0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!x12.I()) {
                                                objO2 = objG;
                                                while (i12 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        f0Var = f0Var;
                                    }
                                    break;
                                case 31:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.f(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case com.amazon.c.a.a.c.f18035h /* 32 */:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.y(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 33:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.v(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 34:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.g(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 35:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.L(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 36:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.G(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 37:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.l(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 38:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.j(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 39:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.z(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 40:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.u(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 41:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.C(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 42:
                                    x11 = x12;
                                    objG = objF;
                                    m11 = m12;
                                    x11.q(m11.f13212n.e(obj3, U(iN0)));
                                    objF = objG;
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 43:
                                    x11 = x12;
                                    obj2 = obj3;
                                    objG = objF;
                                    m11 = m12;
                                    try {
                                        x11.x(m11.f13212n.e(obj2, U(iN0)));
                                        objF = objG;
                                        m12 = m11;
                                        objG = objF;
                                    } catch (C1167v.a unused6) {
                                        m12 = m11;
                                        x12 = x11;
                                        if (f0Var.q(x12)) {
                                            if (objG == null) {
                                                objG = f0Var.f(obj2);
                                            }
                                            if (!f0Var.m(objG, x12)) {
                                                objO2 = objG;
                                                while (i11 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!x12.I()) {
                                            objO2 = objG;
                                            while (i12 < m12.f13210l) {
                                                objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            f0Var.o(obj2, objO2);
                                            return;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        f0Var = f0Var;
                                        m12 = m11;
                                        i10 = m12.f13209k;
                                        objO = objG;
                                        while (i10 < m12.f13210l) {
                                            objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                            i10++;
                                            m12 = this;
                                        }
                                        f0Var2 = f0Var;
                                        if (objO != null) {
                                            f0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    c1159m2 = c1159m;
                                    break;
                                case 44:
                                    m11 = m12;
                                    obj4 = obj3;
                                    x11 = x12;
                                    try {
                                        List listE2 = m11.f13212n.e(obj4, U(iN0));
                                        x11.n(listE2);
                                        m11.q(iA0);
                                        objG = objF;
                                        try {
                                            objG = a0.z(obj4, iE, listE2, null, objG, f0Var3);
                                            c1159m = c1159m;
                                            m12 = m11;
                                        } catch (C1167v.a unused7) {
                                            f0Var = f0Var;
                                            obj2 = obj4;
                                            m12 = m11;
                                            x12 = x11;
                                            if (f0Var.q(x12)) {
                                                if (objG == null) {
                                                    objG = f0Var.f(obj2);
                                                }
                                                if (!f0Var.m(objG, x12)) {
                                                    objO2 = objG;
                                                    while (i11 < m12.f13210l) {
                                                        objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    f0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!x12.I()) {
                                                objO2 = objG;
                                                while (i12 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            obj2 = obj4;
                                            f0Var = f0Var;
                                            m12 = m11;
                                            i10 = m12.f13209k;
                                            objO = objG;
                                            while (i10 < m12.f13210l) {
                                                objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                                i10++;
                                                m12 = this;
                                            }
                                            f0Var2 = f0Var;
                                            if (objO != null) {
                                                f0Var2.o(obj2, objO);
                                            }
                                            throw th;
                                        }
                                    } catch (C1167v.a unused8) {
                                        objG = objF;
                                    } catch (Throwable th9) {
                                        th = th9;
                                        obj2 = obj4;
                                        objG = objF;
                                    }
                                    c1159m2 = c1159m;
                                    break;
                                case 45:
                                    m11 = m12;
                                    obj5 = obj3;
                                    x11 = x12;
                                    x11.f(m11.f13212n.e(obj5, U(iN0)));
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 46:
                                    m11 = m12;
                                    obj5 = obj3;
                                    x11 = x12;
                                    x11.y(m11.f13212n.e(obj5, U(iN0)));
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 47:
                                    m11 = m12;
                                    obj5 = obj3;
                                    x11 = x12;
                                    x11.v(m11.f13212n.e(obj5, U(iN0)));
                                    m12 = m11;
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 48:
                                    m11 = m12;
                                    obj5 = obj3;
                                    x11 = x12;
                                    f0Var = f0Var3;
                                    try {
                                        x11.g(m11.f13212n.e(obj5, U(iN0)));
                                        m12 = m11;
                                        objG = objF;
                                    } catch (C1167v.a unused9) {
                                        obj2 = obj5;
                                        m12 = m11;
                                        objG = objF;
                                        x12 = x11;
                                        if (f0Var.q(x12)) {
                                            if (objG == null) {
                                                objG = f0Var.f(obj2);
                                            }
                                            if (!f0Var.m(objG, x12)) {
                                                objO2 = objG;
                                                while (i11 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!x12.I()) {
                                            objO2 = objG;
                                            while (i12 < m12.f13210l) {
                                                objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            f0Var.o(obj2, objO2);
                                            return;
                                        }
                                    } catch (Throwable th10) {
                                        th = th10;
                                        obj2 = obj5;
                                        m12 = m11;
                                        objG = objF;
                                        i10 = m12.f13209k;
                                        objO = objG;
                                        while (i10 < m12.f13210l) {
                                            objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                            i10++;
                                            m12 = this;
                                        }
                                        f0Var2 = f0Var;
                                        if (objO != null) {
                                            f0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    c1159m2 = c1159m;
                                    break;
                                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                                    f0Var = f0Var3;
                                    try {
                                        obj2 = obj;
                                        try {
                                            m12.c0(obj2, U(iN0), x10, m12.s(iA0), c1159m);
                                            m11 = m12;
                                            obj5 = obj2;
                                            x11 = x10;
                                            m12 = m11;
                                            objG = objF;
                                        } catch (C1167v.a unused10) {
                                            c1159m = c1159m;
                                            x12 = x10;
                                            objG = objF;
                                            if (f0Var.q(x12)) {
                                                if (objG == null) {
                                                    objG = f0Var.f(obj2);
                                                }
                                                if (!f0Var.m(objG, x12)) {
                                                    objO2 = objG;
                                                    while (i11 < m12.f13210l) {
                                                        objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    f0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!x12.I()) {
                                                objO2 = objG;
                                                while (i12 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            m11 = m12;
                                            m12 = m11;
                                            objG = objF;
                                            i10 = m12.f13209k;
                                            objO = objG;
                                            while (i10 < m12.f13210l) {
                                                objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                                i10++;
                                                m12 = this;
                                            }
                                            f0Var2 = f0Var;
                                            if (objO != null) {
                                                f0Var2.o(obj2, objO);
                                            }
                                            throw th;
                                        }
                                        c1159m2 = c1159m;
                                    } catch (Throwable th12) {
                                        th = th12;
                                        m11 = m12;
                                        obj5 = obj;
                                        obj2 = obj5;
                                        m12 = m11;
                                        objG = objF;
                                        i10 = m12.f13209k;
                                        objO = objG;
                                        while (i10 < m12.f13210l) {
                                            objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                            i10++;
                                            m12 = this;
                                        }
                                        f0Var2 = f0Var;
                                        if (objO != null) {
                                            f0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    break;
                                case 50:
                                    f0Var = f0Var3;
                                    try {
                                        try {
                                            m12.K(obj3, iA0, m12.r(iA0), c1159m, x10);
                                            c1159m = c1159m;
                                            objG = objF;
                                        } catch (C1167v.a unused11) {
                                            obj2 = obj;
                                            x12 = x10;
                                            c1159m = c1159m;
                                            objG = objF;
                                            if (f0Var.q(x12)) {
                                                if (objG == null) {
                                                    objG = f0Var.f(obj2);
                                                }
                                                if (!f0Var.m(objG, x12)) {
                                                    objO2 = objG;
                                                    while (i11 < m12.f13210l) {
                                                        objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                    }
                                                    if (objO2 == null) {
                                                        return;
                                                    }
                                                    f0Var.o(obj2, objO2);
                                                    return;
                                                }
                                            } else if (!x12.I()) {
                                                objO2 = objG;
                                                while (i12 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        }
                                        c1159m2 = c1159m;
                                    } catch (Throwable th13) {
                                        th = th13;
                                        obj2 = obj;
                                    }
                                    break;
                                case 51:
                                    j0.R(obj3, U(iN0), Double.valueOf(x12.readDouble()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 52:
                                    j0.R(obj3, U(iN0), Float.valueOf(x12.readFloat()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 53:
                                    j0.R(obj3, U(iN0), Long.valueOf(x12.M()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 54:
                                    j0.R(obj3, U(iN0), Long.valueOf(x12.w()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 55:
                                    j0.R(obj3, U(iN0), Integer.valueOf(x12.s()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 56:
                                    j0.R(obj3, U(iN0), Long.valueOf(x12.a()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 57:
                                    j0.R(obj3, U(iN0), Integer.valueOf(x12.d()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 58:
                                    j0.R(obj3, U(iN0), Boolean.valueOf(x12.h()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 59:
                                    m12.e0(obj3, iN0, x12);
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 60:
                                    J j12 = (J) m12.P(obj3, iE, iA0);
                                    x12.m(j12, m12.s(iA0), c1159m);
                                    m12.l0(obj3, iE, iA0, j12);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 61:
                                    j0.R(obj3, U(iN0), x12.c());
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 62:
                                    j0.R(obj3, U(iN0), Integer.valueOf(x12.k()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 63:
                                    int iO2 = x12.o();
                                    m12.q(iA0);
                                    j0.R(obj3, U(iN0), Integer.valueOf(iO2));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 64:
                                    j0.R(obj3, U(iN0), Integer.valueOf(x12.J()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 65:
                                    j0.R(obj3, U(iN0), Long.valueOf(x12.i()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 66:
                                    j0.R(obj3, U(iN0), Integer.valueOf(x12.p()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 67:
                                    j0.R(obj3, U(iN0), Long.valueOf(x12.D()));
                                    m12.i0(obj3, iE, iA0);
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                case 68:
                                    f0Var = f0Var3;
                                    try {
                                        J j13 = (J) m12.P(obj3, iE, iA0);
                                        x12.B(j13, m12.s(iA0), c1159m);
                                        m12.l0(obj3, iE, iA0, j13);
                                        objG = objF;
                                    } catch (C1167v.a unused12) {
                                        obj2 = obj3;
                                        objG = objF;
                                        if (f0Var.q(x12)) {
                                            if (objG == null) {
                                                objG = f0Var.f(obj2);
                                            }
                                            if (!f0Var.m(objG, x12)) {
                                                objO2 = objG;
                                                while (i11 < m12.f13210l) {
                                                    objO2 = m12.o(obj2, m12.f13208j[i11], objO2, f0Var, obj);
                                                }
                                                if (objO2 == null) {
                                                    return;
                                                }
                                                f0Var.o(obj2, objO2);
                                                return;
                                            }
                                        } else if (!x12.I()) {
                                            objO2 = objG;
                                            while (i12 < m12.f13210l) {
                                                objO2 = m12.o(obj2, m12.f13208j[i12], objO2, f0Var, obj);
                                            }
                                            if (objO2 == null) {
                                                return;
                                            }
                                            f0Var.o(obj2, objO2);
                                            return;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        obj2 = obj3;
                                        objG = objF;
                                        i10 = m12.f13209k;
                                        objO = objG;
                                        while (i10 < m12.f13210l) {
                                            objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                            i10++;
                                            m12 = this;
                                        }
                                        f0Var2 = f0Var;
                                        if (objO != null) {
                                            f0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                    c1159m2 = c1159m;
                                    break;
                                default:
                                    if (objF == null) {
                                        objF = f0Var3.f(obj3);
                                    }
                                    if (!f0Var3.m(objF, x12)) {
                                        Object objO3 = objF;
                                        for (int i13 = m12.f13209k; i13 < m12.f13210l; i13++) {
                                            objO3 = m12.o(obj3, m12.f13208j[i13], objO3, f0Var3, obj);
                                        }
                                        if (objO3 != null) {
                                            f0Var3.o(obj3, objO3);
                                            return;
                                        }
                                        return;
                                    }
                                    objG = objF;
                                    c1159m2 = c1159m;
                                    break;
                                    break;
                            }
                        } catch (C1167v.a unused13) {
                            f0Var = f0Var3;
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        f0Var = f0Var3;
                        obj2 = obj3;
                        objG = objF;
                        i10 = m12.f13209k;
                        objO = objG;
                        while (i10 < m12.f13210l) {
                            objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                            i10++;
                            m12 = this;
                        }
                        f0Var2 = f0Var;
                        if (objO != null) {
                            f0Var2.o(obj2, objO);
                        }
                        throw th;
                    }
                } else {
                    if (iE == Integer.MAX_VALUE) {
                        int i14 = m12.f13209k;
                        Object objO4 = objG;
                        while (i14 < m12.f13210l) {
                            objO4 = m12.o(obj, m12.f13208j[i14], objO4, f0Var, obj);
                            i14++;
                            m12 = m12;
                        }
                        if (objO4 != null) {
                            f0Var.o(obj, objO4);
                        }
                        return;
                    }
                    m10 = m12;
                    try {
                        if (m10.f13204f) {
                            abstractC1160n2 = abstractC1160n;
                            objB = abstractC1160n2.b(c1159m2, m10.f13203e, iE);
                        } else {
                            abstractC1160n2 = abstractC1160n;
                            objB = null;
                        }
                        if (objB != null) {
                            if (c1163qD == null) {
                                try {
                                    c1163qD = abstractC1160n.d(obj);
                                } catch (Throwable th16) {
                                    th = th16;
                                    obj2 = obj;
                                    f0Var = f0Var;
                                    m12 = m10;
                                }
                            }
                            Object obj6 = objG;
                            C1163q c1163q = c1163qD;
                            try {
                                c1163qD = c1163q;
                                objG = abstractC1160n2.g(obj, x10, objB, c1159m2, c1163q, obj6, f0Var);
                                c1159m2 = c1159m2;
                                m12 = m10;
                            } catch (Throwable th17) {
                                th = th17;
                                obj2 = obj;
                                objF = obj6;
                                f0Var4 = f0Var;
                                f0Var = f0Var4;
                                m12 = m10;
                                objG = objF;
                                i10 = m12.f13209k;
                                objO = objG;
                                while (i10 < m12.f13210l) {
                                    objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                    i10++;
                                    m12 = this;
                                }
                                f0Var2 = f0Var;
                                if (objO != null) {
                                    f0Var2.o(obj2, objO);
                                }
                                throw th;
                            }
                        } else {
                            obj2 = obj;
                            objF = objG;
                            f0Var4 = f0Var;
                            C1159m c1159m3 = c1159m2;
                            try {
                                if (f0Var4.q(x10)) {
                                    try {
                                        if (!x10.I()) {
                                        }
                                        c1159m2 = c1159m3;
                                        m12 = m10;
                                        objG = objF;
                                    } catch (Throwable th18) {
                                        th = th18;
                                        f0Var = f0Var4;
                                        m12 = m10;
                                        objG = objF;
                                        i10 = m12.f13209k;
                                        objO = objG;
                                        while (i10 < m12.f13210l) {
                                            objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                                            i10++;
                                            m12 = this;
                                        }
                                        f0Var2 = f0Var;
                                        if (objO != null) {
                                            f0Var2.o(obj2, objO);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (objF == null) {
                                        objF = f0Var4.f(obj2);
                                    }
                                    if (!f0Var4.m(objF, x10)) {
                                    }
                                    c1159m2 = c1159m3;
                                    m12 = m10;
                                    objG = objF;
                                }
                            } catch (Throwable th19) {
                                th = th19;
                                m12 = m10;
                                f0Var = f0Var4;
                            }
                        }
                    } catch (Throwable th20) {
                        th = th20;
                        obj3 = obj;
                        objF = objG;
                        f0Var3 = f0Var;
                        m12 = m10;
                        f0Var = f0Var3;
                        obj2 = obj3;
                    }
                }
                objG = objF;
            } catch (Throwable th21) {
                th = th21;
                f0Var = f0Var;
                obj2 = obj;
            }
            i10 = m12.f13209k;
            objO = objG;
            while (i10 < m12.f13210l) {
                objO = m12.o(obj2, m12.f13208j[i10], objO, f0Var, obj);
                i10++;
                m12 = this;
            }
            f0Var2 = f0Var;
            if (objO != null) {
                f0Var2.o(obj2, objO);
            }
            throw th;
        }
        Object objO5 = objF;
        for (int i15 = m10.f13209k; i15 < m10.f13210l; i15++) {
            objO5 = m10.o(obj2, m10.f13208j[i15], objO5, f0Var4, obj);
        }
        if (objO5 != null) {
            f0Var4.o(obj2, objO5);
        }
    }

    private final void K(Object obj, int i10, Object obj2, C1159m c1159m, X x10) {
        long jU = U(n0(i10));
        Object objC = j0.C(obj, jU);
        if (objC == null) {
            objC = this.f13215q.d(obj2);
            j0.R(obj, jU, objC);
        } else if (this.f13215q.h(objC)) {
            Object objD = this.f13215q.d(obj2);
            this.f13215q.a(objD, objC);
            j0.R(obj, jU, objD);
            objC = objD;
        }
        x10.A(this.f13215q.c(objC), this.f13215q.b(obj2), c1159m);
    }

    private void L(Object obj, Object obj2, int i10) {
        if (y(obj2, i10)) {
            long jU = U(n0(i10));
            Unsafe unsafe = f13198s;
            Object object = unsafe.getObject(obj2, jU);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + T(i10) + " is present but null: " + obj2);
            }
            Y yS = s(i10);
            if (!y(obj, i10)) {
                if (D(object)) {
                    Object objF = yS.f();
                    yS.a(objF, object);
                    unsafe.putObject(obj, jU, objF);
                } else {
                    unsafe.putObject(obj, jU, object);
                }
                h0(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jU);
            if (!D(object2)) {
                Object objF2 = yS.f();
                yS.a(objF2, object2);
                unsafe.putObject(obj, jU, objF2);
                object2 = objF2;
            }
            yS.a(object2, object);
        }
    }

    private void M(Object obj, Object obj2, int i10) {
        int iT = T(i10);
        if (F(obj2, iT, i10)) {
            long jU = U(n0(i10));
            Unsafe unsafe = f13198s;
            Object object = unsafe.getObject(obj2, jU);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + T(i10) + " is present but null: " + obj2);
            }
            Y yS = s(i10);
            if (!F(obj, iT, i10)) {
                if (D(object)) {
                    Object objF = yS.f();
                    yS.a(objF, object);
                    unsafe.putObject(obj, jU, objF);
                } else {
                    unsafe.putObject(obj, jU, object);
                }
                i0(obj, iT, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, jU);
            if (!D(object2)) {
                Object objF2 = yS.f();
                yS.a(objF2, object2);
                unsafe.putObject(obj, jU, objF2);
                object2 = objF2;
            }
            yS.a(object2, object);
        }
    }

    private void N(Object obj, Object obj2, int i10) {
        int iN0 = n0(i10);
        long jU = U(iN0);
        int iT = T(i10);
        switch (m0(iN0)) {
            case 0:
                if (y(obj2, i10)) {
                    j0.N(obj, jU, j0.x(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 1:
                if (y(obj2, i10)) {
                    j0.O(obj, jU, j0.y(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 2:
                if (y(obj2, i10)) {
                    j0.Q(obj, jU, j0.A(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 3:
                if (y(obj2, i10)) {
                    j0.Q(obj, jU, j0.A(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 4:
                if (y(obj2, i10)) {
                    j0.P(obj, jU, j0.z(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 5:
                if (y(obj2, i10)) {
                    j0.Q(obj, jU, j0.A(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 6:
                if (y(obj2, i10)) {
                    j0.P(obj, jU, j0.z(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 7:
                if (y(obj2, i10)) {
                    j0.H(obj, jU, j0.r(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 8:
                if (y(obj2, i10)) {
                    j0.R(obj, jU, j0.C(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case Spacing.BLOCK /* 9 */:
                L(obj, obj2, i10);
                break;
            case Spacing.BLOCK_END /* 10 */:
                if (y(obj2, i10)) {
                    j0.R(obj, jU, j0.C(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case Spacing.BLOCK_START /* 11 */:
                if (y(obj2, i10)) {
                    j0.P(obj, jU, j0.z(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 12:
                if (y(obj2, i10)) {
                    j0.P(obj, jU, j0.z(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 13:
                if (y(obj2, i10)) {
                    j0.P(obj, jU, j0.z(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 14:
                if (y(obj2, i10)) {
                    j0.Q(obj, jU, j0.A(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case SentryLockReason.ANY /* 15 */:
                if (y(obj2, i10)) {
                    j0.P(obj, jU, j0.z(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 16:
                if (y(obj2, i10)) {
                    j0.Q(obj, jU, j0.A(obj2, jU));
                    h0(obj, i10);
                }
                break;
            case 17:
                L(obj, obj2, i10);
                break;
            case 18:
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
            case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
            case 30:
            case 31:
            case com.amazon.c.a.a.c.f18035h /* 32 */:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                this.f13212n.d(obj, obj2, jU);
                break;
            case 50:
                a0.E(this.f13215q, obj, obj2, jU);
                break;
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                if (F(obj2, iT, i10)) {
                    j0.R(obj, jU, j0.C(obj2, jU));
                    i0(obj, iT, i10);
                }
                break;
            case 60:
                M(obj, obj2, i10);
                break;
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
                if (F(obj2, iT, i10)) {
                    j0.R(obj, jU, j0.C(obj2, jU));
                    i0(obj, iT, i10);
                }
                break;
            case 68:
                M(obj, obj2, i10);
                break;
        }
    }

    private Object O(Object obj, int i10) {
        Y yS = s(i10);
        long jU = U(n0(i10));
        if (!y(obj, i10)) {
            return yS.f();
        }
        Object object = f13198s.getObject(obj, jU);
        if (D(object)) {
            return object;
        }
        Object objF = yS.f();
        if (object != null) {
            yS.a(objF, object);
        }
        return objF;
    }

    private Object P(Object obj, int i10, int i11) {
        Y yS = s(i11);
        if (!F(obj, i10, i11)) {
            return yS.f();
        }
        Object object = f13198s.getObject(obj, U(n0(i11)));
        if (D(object)) {
            return object;
        }
        Object objF = yS.f();
        if (object != null) {
            yS.a(objF, object);
        }
        return objF;
    }

    static M Q(Class cls, H h10, O o10, A a10, f0 f0Var, AbstractC1160n abstractC1160n, E e10) {
        if (h10 instanceof W) {
            return S((W) h10, o10, a10, f0Var, abstractC1160n, e10);
        }
        android.support.v4.media.session.b.a(h10);
        return R(null, o10, a10, f0Var, abstractC1160n, e10);
    }

    static M R(c0 c0Var, O o10, A a10, f0 f0Var, AbstractC1160n abstractC1160n, E e10) {
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0257  */
    /* JADX WARN: Code duplicated, block: B:124:0x025b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0275  */
    /* JADX WARN: Code duplicated, block: B:128:0x0278  */
    /* JADX WARN: Code duplicated, block: B:176:0x0365  */
    static M S(W w10, O o10, A a10, f0 f0Var, AbstractC1160n abstractC1160n, E e10) {
        int i10;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int iCharAt4;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        char cCharAt;
        int i15;
        char cCharAt2;
        int i16;
        char cCharAt3;
        int i17;
        char cCharAt4;
        int i18;
        char cCharAt5;
        int i19;
        char cCharAt6;
        int i20;
        char cCharAt7;
        int i21;
        char cCharAt8;
        int i22;
        int i23;
        int i24;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i25;
        int i26;
        int i27;
        Field fieldG0;
        char cCharAt9;
        int i28;
        int i29;
        Object obj;
        Field fieldG1;
        int i30;
        Object obj2;
        Field fieldG2;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        int i34;
        char cCharAt13;
        boolean z10 = w10.c() == T.PROTO3;
        String strE = w10.e();
        int length = strE.length();
        char c10 = 55296;
        if (strE.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i10 = i35 + 1;
                if (strE.charAt(i35) < 55296) {
                    break;
                }
                i35 = i10;
            }
        } else {
            i10 = 1;
        }
        int i36 = i10 + 1;
        int iCharAt5 = strE.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i37 = iCharAt5 & 8191;
            int i38 = 13;
            while (true) {
                i34 = i36 + 1;
                cCharAt13 = strE.charAt(i36);
                if (cCharAt13 < 55296) {
                    break;
                }
                i37 |= (cCharAt13 & 8191) << i38;
                i38 += 13;
                i36 = i34;
            }
            iCharAt5 = i37 | (cCharAt13 << i38);
            i36 = i34;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i12 = 0;
            iCharAt4 = 0;
            i11 = 0;
            iArr = f13197r;
            i13 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt6 = strE.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i21 = i39 + 1;
                    cCharAt8 = strE.charAt(i39);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt8 & 8191) << i41;
                    i41 += 13;
                    i39 = i21;
                }
                iCharAt6 = i40 | (cCharAt8 << i41);
                i39 = i21;
            }
            int i42 = i39 + 1;
            int iCharAt7 = strE.charAt(i39);
            if (iCharAt7 >= 55296) {
                int i43 = iCharAt7 & 8191;
                int i44 = 13;
                while (true) {
                    i20 = i42 + 1;
                    cCharAt7 = strE.charAt(i42);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt7 & 8191) << i44;
                    i44 += 13;
                    i42 = i20;
                }
                iCharAt7 = i43 | (cCharAt7 << i44);
                i42 = i20;
            }
            int i45 = i42 + 1;
            iCharAt = strE.charAt(i42);
            if (iCharAt >= 55296) {
                int i46 = iCharAt & 8191;
                int i47 = 13;
                while (true) {
                    i19 = i45 + 1;
                    cCharAt6 = strE.charAt(i45);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt6 & 8191) << i47;
                    i47 += 13;
                    i45 = i19;
                }
                iCharAt = i46 | (cCharAt6 << i47);
                i45 = i19;
            }
            int i48 = i45 + 1;
            iCharAt2 = strE.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i18 = i48 + 1;
                    cCharAt5 = strE.charAt(i48);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt5 & 8191) << i50;
                    i50 += 13;
                    i48 = i18;
                }
                iCharAt2 = i49 | (cCharAt5 << i50);
                i48 = i18;
            }
            int i51 = i48 + 1;
            iCharAt3 = strE.charAt(i48);
            if (iCharAt3 >= 55296) {
                int i52 = iCharAt3 & 8191;
                int i53 = 13;
                while (true) {
                    i17 = i51 + 1;
                    cCharAt4 = strE.charAt(i51);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt4 & 8191) << i53;
                    i53 += 13;
                    i51 = i17;
                }
                iCharAt3 = i52 | (cCharAt4 << i53);
                i51 = i17;
            }
            int i54 = i51 + 1;
            int iCharAt8 = strE.charAt(i51);
            if (iCharAt8 >= 55296) {
                int i55 = iCharAt8 & 8191;
                int i56 = 13;
                while (true) {
                    i16 = i54 + 1;
                    cCharAt3 = strE.charAt(i54);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt3 & 8191) << i56;
                    i56 += 13;
                    i54 = i16;
                }
                iCharAt8 = i55 | (cCharAt3 << i56);
                i54 = i16;
            }
            int i57 = i54 + 1;
            int iCharAt9 = strE.charAt(i54);
            if (iCharAt9 >= 55296) {
                int i58 = iCharAt9 & 8191;
                int i59 = 13;
                while (true) {
                    i15 = i57 + 1;
                    cCharAt2 = strE.charAt(i57);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt2 & 8191) << i59;
                    i59 += 13;
                    i57 = i15;
                }
                iCharAt9 = i58 | (cCharAt2 << i59);
                i57 = i15;
            }
            int i60 = i57 + 1;
            iCharAt4 = strE.charAt(i57);
            if (iCharAt4 >= 55296) {
                int i61 = iCharAt4 & 8191;
                int i62 = 13;
                while (true) {
                    i14 = i60 + 1;
                    cCharAt = strE.charAt(i60);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i61 |= (cCharAt & 8191) << i62;
                    i62 += 13;
                    i60 = i14;
                }
                iCharAt4 = i61 | (cCharAt << i62);
                i60 = i14;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i11 = (iCharAt6 * 2) + iCharAt7;
            i12 = iCharAt8;
            iArr = iArr2;
            i13 = iCharAt6;
            i36 = i60;
        }
        Unsafe unsafe = f13198s;
        Object[] objArrD = w10.d();
        Class<?> cls = w10.b().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 * 2];
        int i63 = i12 + iCharAt4;
        int i64 = i63;
        int i65 = iCharAt4;
        int i66 = 0;
        int i67 = 0;
        while (i36 < length) {
            int i68 = i36 + 1;
            int iCharAt10 = strE.charAt(i36);
            if (iCharAt10 >= c10) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i33 = i70 + 1;
                    cCharAt12 = strE.charAt(i70);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i69 |= (cCharAt12 & 8191) << i71;
                    i71 += 13;
                    i70 = i33;
                }
                iCharAt10 = i69 | (cCharAt12 << i71);
                i22 = i33;
            } else {
                i22 = i68;
            }
            int i72 = i22 + 1;
            int iCharAt11 = strE.charAt(i22);
            if (iCharAt11 >= c10) {
                int i73 = iCharAt11 & 8191;
                int i74 = i72;
                int i75 = 13;
                while (true) {
                    i32 = i74 + 1;
                    cCharAt11 = strE.charAt(i74);
                    i23 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i73 |= (cCharAt11 & 8191) << i75;
                    i75 += 13;
                    i74 = i32;
                    length = i23;
                }
                iCharAt11 = i73 | (cCharAt11 << i75);
                i24 = i32;
            } else {
                i23 = length;
                i24 = i72;
            }
            int i76 = iCharAt11 & SetSpanOperation.SPAN_MAX_PRIORITY;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i66] = i67;
                i66++;
            }
            int i77 = iCharAt10;
            if (i76 >= 51) {
                int i78 = i24 + 1;
                int iCharAt12 = strE.charAt(i24);
                char c11 = 55296;
                if (iCharAt12 >= 55296) {
                    int i79 = iCharAt12 & 8191;
                    int i80 = 13;
                    while (true) {
                        i31 = i78 + 1;
                        cCharAt10 = strE.charAt(i78);
                        if (cCharAt10 < c11) {
                            break;
                        }
                        i79 |= (cCharAt10 & 8191) << i80;
                        i80 += 13;
                        i78 = i31;
                        c11 = 55296;
                    }
                    iCharAt12 = i79 | (cCharAt10 << i80);
                    i78 = i31;
                }
                int i81 = i76 - 51;
                int i82 = iCharAt12;
                if (i81 == 9 || i81 == 17) {
                    i28 = i11 + 1;
                    objArr[((i67 / 3) * 2) + 1] = objArrD[i11];
                } else {
                    if (i81 == 12 && !z10) {
                        i28 = i11 + 1;
                        objArr[((i67 / 3) * 2) + 1] = objArrD[i11];
                    }
                    i29 = i82 * 2;
                    obj = objArrD[i29];
                    if (obj instanceof Field) {
                        fieldG1 = (Field) obj;
                    } else {
                        fieldG1 = g0(cls, (String) obj);
                        objArrD[i29] = fieldG1;
                    }
                    int i83 = i78;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldG1);
                    i30 = i29 + 1;
                    obj2 = objArrD[i30];
                    if (obj2 instanceof Field) {
                        fieldG2 = (Field) obj2;
                    } else {
                        fieldG2 = g0(cls, (String) obj2);
                        objArrD[i30] = fieldG2;
                    }
                    strE = strE;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG2);
                    i36 = i83;
                    i27 = iObjectFieldOffset3;
                    i26 = 0;
                }
                i11 = i28;
                i29 = i82 * 2;
                obj = objArrD[i29];
                if (obj instanceof Field) {
                    fieldG1 = (Field) obj;
                } else {
                    fieldG1 = g0(cls, (String) obj);
                    objArrD[i29] = fieldG1;
                }
                int i84 = i78;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldG1);
                i30 = i29 + 1;
                obj2 = objArrD[i30];
                if (obj2 instanceof Field) {
                    fieldG2 = (Field) obj2;
                } else {
                    fieldG2 = g0(cls, (String) obj2);
                    objArrD[i30] = fieldG2;
                }
                strE = strE;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG2);
                i36 = i84;
                i27 = iObjectFieldOffset4;
                i26 = 0;
            } else {
                int i85 = i11 + 1;
                Field fieldG3 = g0(cls, (String) objArrD[i11]);
                if (i76 == 9 || i76 == 17) {
                    objArr[((i67 / 3) * 2) + 1] = fieldG3.getType();
                } else {
                    if (i76 == 27 || i76 == 49) {
                        i11 += 2;
                        objArr[((i67 / 3) * 2) + 1] = objArrD[i85];
                    } else if (i76 == 12 || i76 == 30 || i76 == 44) {
                        if (!z10) {
                            i11 += 2;
                            objArr[((i67 / 3) * 2) + 1] = objArrD[i85];
                        }
                    } else if (i76 == 50) {
                        int i86 = i65 + 1;
                        iArr[i65] = i67;
                        int i87 = (i67 / 3) * 2;
                        int i88 = i11 + 2;
                        objArr[i87] = objArrD[i85];
                        if ((iCharAt11 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0) {
                            objArr[i87 + 1] = objArrD[i88];
                            i11 += 3;
                        } else {
                            i11 = i88;
                        }
                        i65 = i86;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldG3);
                    if ((iCharAt11 & 4096) == 4096 || i76 > 17) {
                        iObjectFieldOffset2 = 1048575;
                        i25 = i24;
                        i26 = 0;
                    } else {
                        int i89 = i24 + 1;
                        int iCharAt13 = strE.charAt(i24);
                        if (iCharAt13 >= 55296) {
                            int i90 = iCharAt13 & 8191;
                            int i91 = 13;
                            while (true) {
                                i25 = i89 + 1;
                                cCharAt9 = strE.charAt(i89);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i90 |= (cCharAt9 & 8191) << i91;
                                i91 += 13;
                                i89 = i25;
                            }
                            iCharAt13 = i90 | (cCharAt9 << i91);
                        } else {
                            i25 = i89;
                        }
                        int i92 = (i13 * 2) + (iCharAt13 / 32);
                        Object obj3 = objArrD[i92];
                        if (obj3 instanceof Field) {
                            fieldG0 = (Field) obj3;
                        } else {
                            fieldG0 = g0(cls, (String) obj3);
                            objArrD[i92] = fieldG0;
                        }
                        iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldG0);
                        i26 = iCharAt13 % 32;
                    }
                    if (i76 >= 18 && i76 <= 49) {
                        iArr[i64] = iObjectFieldOffset;
                        i64++;
                    }
                    i27 = iObjectFieldOffset;
                    i36 = i25;
                }
                i11 = i85;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldG3);
                if ((iCharAt11 & 4096) == 4096) {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i24;
                    i26 = 0;
                } else {
                    iObjectFieldOffset2 = 1048575;
                    i25 = i24;
                    i26 = 0;
                }
                if (i76 >= 18) {
                    iArr[i64] = iObjectFieldOffset;
                    i64++;
                }
                i27 = iObjectFieldOffset;
                i36 = i25;
            }
            int i93 = i67 + 1;
            iArr4[i67] = i77;
            int i94 = i67 + 2;
            int i95 = iObjectFieldOffset2;
            iArr4[i93] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i76 << 20) | i27;
            i67 += 3;
            iArr4[i94] = (i26 << 20) | i95;
            iArr3 = iArr4;
            length = i23;
            strE = strE;
            c10 = 55296;
        }
        return new M(iArr3, objArr, iCharAt, iCharAt2, w10.b(), z10, false, iArr, iCharAt4, i63, o10, a10, f0Var, abstractC1160n, e10);
    }

    private int T(int i10) {
        return this.f13199a[i10];
    }

    private static long U(int i10) {
        return i10 & 1048575;
    }

    private static boolean V(Object obj, long j10) {
        return ((Boolean) j0.C(obj, j10)).booleanValue();
    }

    private static double W(Object obj, long j10) {
        return ((Double) j0.C(obj, j10)).doubleValue();
    }

    private static float X(Object obj, long j10) {
        return ((Float) j0.C(obj, j10)).floatValue();
    }

    private static int Y(Object obj, long j10) {
        return ((Integer) j0.C(obj, j10)).intValue();
    }

    private static long Z(Object obj, long j10) {
        return ((Long) j0.C(obj, j10)).longValue();
    }

    private int a0(int i10) {
        if (i10 < this.f13201c || i10 > this.f13202d) {
            return -1;
        }
        return j0(i10, 0);
    }

    private int b0(int i10) {
        return this.f13199a[i10 + 2];
    }

    private void c0(Object obj, long j10, X x10, Y y10, C1159m c1159m) {
        x10.H(this.f13212n.e(obj, j10), y10, c1159m);
    }

    private void d0(Object obj, int i10, X x10, Y y10, C1159m c1159m) {
        x10.t(this.f13212n.e(obj, U(i10)), y10, c1159m);
    }

    private void e0(Object obj, int i10, X x10) {
        if (x(i10)) {
            j0.R(obj, U(i10), x10.N());
        } else if (this.f13205g) {
            j0.R(obj, U(i10), x10.e());
        } else {
            j0.R(obj, U(i10), x10.c());
        }
    }

    private void f0(Object obj, int i10, X x10) {
        if (x(i10)) {
            x10.r(this.f13212n.e(obj, U(i10)));
        } else {
            x10.F(this.f13212n.e(obj, U(i10)));
        }
    }

    private static Field g0(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private void h0(Object obj, int i10) {
        int iB0 = b0(i10);
        long j10 = 1048575 & iB0;
        if (j10 == 1048575) {
            return;
        }
        j0.P(obj, j10, (1 << (iB0 >>> 20)) | j0.z(obj, j10));
    }

    private void i0(Object obj, int i10, int i11) {
        j0.P(obj, b0(i11) & 1048575, i10);
    }

    private boolean j(Object obj, Object obj2, int i10) {
        return y(obj, i10) == y(obj2, i10);
    }

    private int j0(int i10, int i11) {
        int length = (this.f13199a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int iT = T(i13);
            if (i10 == iT) {
                return i13;
            }
            if (i10 < iT) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static boolean k(Object obj, long j10) {
        return j0.r(obj, j10);
    }

    private void k0(Object obj, int i10, Object obj2) {
        f13198s.putObject(obj, U(n0(i10)), obj2);
        h0(obj, i10);
    }

    private static void l(Object obj) {
        if (D(obj)) {
            return;
        }
        throw new IllegalArgumentException("Mutating immutable message: " + obj);
    }

    private void l0(Object obj, int i10, int i11, Object obj2) {
        f13198s.putObject(obj, U(n0(i11)), obj2);
        i0(obj, i10, i11);
    }

    private static double m(Object obj, long j10) {
        return j0.x(obj, j10);
    }

    private static int m0(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    private boolean n(Object obj, Object obj2, int i10) {
        int iN0 = n0(i10);
        long jU = U(iN0);
        switch (m0(iN0)) {
            case 0:
                return j(obj, obj2, i10) && Double.doubleToLongBits(j0.x(obj, jU)) == Double.doubleToLongBits(j0.x(obj2, jU));
            case 1:
                return j(obj, obj2, i10) && Float.floatToIntBits(j0.y(obj, jU)) == Float.floatToIntBits(j0.y(obj2, jU));
            case 2:
                return j(obj, obj2, i10) && j0.A(obj, jU) == j0.A(obj2, jU);
            case 3:
                return j(obj, obj2, i10) && j0.A(obj, jU) == j0.A(obj2, jU);
            case 4:
                return j(obj, obj2, i10) && j0.z(obj, jU) == j0.z(obj2, jU);
            case 5:
                return j(obj, obj2, i10) && j0.A(obj, jU) == j0.A(obj2, jU);
            case 6:
                return j(obj, obj2, i10) && j0.z(obj, jU) == j0.z(obj2, jU);
            case 7:
                return j(obj, obj2, i10) && j0.r(obj, jU) == j0.r(obj2, jU);
            case 8:
                return j(obj, obj2, i10) && a0.J(j0.C(obj, jU), j0.C(obj2, jU));
            case Spacing.BLOCK /* 9 */:
                return j(obj, obj2, i10) && a0.J(j0.C(obj, jU), j0.C(obj2, jU));
            case Spacing.BLOCK_END /* 10 */:
                return j(obj, obj2, i10) && a0.J(j0.C(obj, jU), j0.C(obj2, jU));
            case Spacing.BLOCK_START /* 11 */:
                return j(obj, obj2, i10) && j0.z(obj, jU) == j0.z(obj2, jU);
            case 12:
                return j(obj, obj2, i10) && j0.z(obj, jU) == j0.z(obj2, jU);
            case 13:
                return j(obj, obj2, i10) && j0.z(obj, jU) == j0.z(obj2, jU);
            case 14:
                return j(obj, obj2, i10) && j0.A(obj, jU) == j0.A(obj2, jU);
            case SentryLockReason.ANY /* 15 */:
                return j(obj, obj2, i10) && j0.z(obj, jU) == j0.z(obj2, jU);
            case 16:
                return j(obj, obj2, i10) && j0.A(obj, jU) == j0.A(obj2, jU);
            case 17:
                return j(obj, obj2, i10) && a0.J(j0.C(obj, jU), j0.C(obj2, jU));
            case 18:
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
            case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
            case 30:
            case 31:
            case com.amazon.c.a.a.c.f18035h /* 32 */:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                return a0.J(j0.C(obj, jU), j0.C(obj2, jU));
            case 50:
                return a0.J(j0.C(obj, jU), j0.C(obj2, jU));
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 68:
                return E(obj, obj2, i10) && a0.J(j0.C(obj, jU), j0.C(obj2, jU));
            default:
                return true;
        }
    }

    private int n0(int i10) {
        return this.f13199a[i10 + 1];
    }

    private Object o(Object obj, int i10, Object obj2, f0 f0Var, Object obj3) {
        T(i10);
        if (j0.C(obj, U(n0(i10))) == null) {
            return obj2;
        }
        q(i10);
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void o0(Object obj, m0 m0Var) {
        Iterator itN;
        Map.Entry entry;
        int i10;
        if (this.f13204f) {
            C1163q c1163qC = this.f13214p.c(obj);
            if (c1163qC.j()) {
                itN = null;
                entry = null;
            } else {
                itN = c1163qC.n();
                entry = (Map.Entry) itN.next();
            }
        } else {
            itN = null;
            entry = null;
        }
        int length = this.f13199a.length;
        Unsafe unsafe = f13198s;
        int i11 = 1048575;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13 += 3) {
            int iN0 = n0(i13);
            int iT = T(i13);
            int iM0 = m0(iN0);
            if (iM0 <= 17) {
                int i14 = this.f13199a[i13 + 2];
                int i15 = i14 & 1048575;
                if (i15 != i11) {
                    i12 = unsafe.getInt(obj, i15);
                    i11 = i15;
                }
                i10 = 1 << (i14 >>> 20);
            } else {
                i10 = 0;
            }
            while (entry != null && this.f13214p.a(entry) <= iT) {
                this.f13214p.j(m0Var, entry);
                entry = itN.hasNext() ? (Map.Entry) itN.next() : null;
            }
            long jU = U(iN0);
            switch (iM0) {
                case 0:
                    if ((i10 & i12) != 0) {
                        m0Var.u(iT, m(obj, jU));
                        continue;
                    }
                    break;
                case 1:
                    if ((i10 & i12) != 0) {
                        m0Var.H(iT, p(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 2:
                    if ((i10 & i12) != 0) {
                        m0Var.A(iT, unsafe.getLong(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 3:
                    if ((i10 & i12) != 0) {
                        m0Var.g(iT, unsafe.getLong(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 4:
                    if ((i10 & i12) != 0) {
                        m0Var.i(iT, unsafe.getInt(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 5:
                    if ((i10 & i12) != 0) {
                        m0Var.x(iT, unsafe.getLong(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 6:
                    if ((i10 & i12) != 0) {
                        m0Var.c(iT, unsafe.getInt(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 7:
                    if ((i10 & i12) != 0) {
                        m0Var.B(iT, k(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 8:
                    if ((i10 & i12) != 0) {
                        s0(iT, unsafe.getObject(obj, jU), m0Var);
                    } else {
                        continue;
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    if ((i10 & i12) != 0) {
                        m0Var.m(iT, unsafe.getObject(obj, jU), s(i13));
                    } else {
                        continue;
                    }
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if ((i10 & i12) != 0) {
                        m0Var.j(iT, (AbstractC1152f) unsafe.getObject(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if ((i10 & i12) != 0) {
                        m0Var.t(iT, unsafe.getInt(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 12:
                    if ((i10 & i12) != 0) {
                        m0Var.K(iT, unsafe.getInt(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 13:
                    if ((i10 & i12) != 0) {
                        m0Var.C(iT, unsafe.getInt(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 14:
                    if ((i10 & i12) != 0) {
                        m0Var.k(iT, unsafe.getLong(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if ((i10 & i12) != 0) {
                        m0Var.N(iT, unsafe.getInt(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 16:
                    if ((i10 & i12) != 0) {
                        m0Var.p(iT, unsafe.getLong(obj, jU));
                    } else {
                        continue;
                    }
                    break;
                case 17:
                    if ((i10 & i12) != 0) {
                        m0Var.s(iT, unsafe.getObject(obj, jU), s(i13));
                    } else {
                        continue;
                    }
                    break;
                case 18:
                    a0.O(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    a0.S(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 20:
                    a0.V(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 21:
                    a0.d0(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 22:
                    a0.U(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 23:
                    a0.R(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 24:
                    a0.Q(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 25:
                    a0.M(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 26:
                    a0.b0(T(i13), (List) unsafe.getObject(obj, jU), m0Var);
                    break;
                case 27:
                    a0.W(T(i13), (List) unsafe.getObject(obj, jU), m0Var, s(i13));
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    a0.N(T(i13), (List) unsafe.getObject(obj, jU), m0Var);
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    a0.c0(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 30:
                    a0.P(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 31:
                    a0.X(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    a0.Y(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 33:
                    a0.Z(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 34:
                    a0.a0(T(i13), (List) unsafe.getObject(obj, jU), m0Var, false);
                    continue;
                    break;
                case 35:
                    a0.O(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 36:
                    a0.S(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 37:
                    a0.V(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 38:
                    a0.d0(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 39:
                    a0.U(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 40:
                    a0.R(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 41:
                    a0.Q(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 42:
                    a0.M(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 43:
                    a0.c0(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 44:
                    a0.P(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 45:
                    a0.X(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 46:
                    a0.Y(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 47:
                    a0.Z(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case 48:
                    a0.a0(T(i13), (List) unsafe.getObject(obj, jU), m0Var, true);
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    a0.T(T(i13), (List) unsafe.getObject(obj, jU), m0Var, s(i13));
                    break;
                case 50:
                    r0(m0Var, iT, unsafe.getObject(obj, jU), i13);
                    break;
                case 51:
                    if (F(obj, iT, i13)) {
                        m0Var.u(iT, W(obj, jU));
                    }
                    break;
                case 52:
                    if (F(obj, iT, i13)) {
                        m0Var.H(iT, X(obj, jU));
                    }
                    break;
                case 53:
                    if (F(obj, iT, i13)) {
                        m0Var.A(iT, Z(obj, jU));
                    }
                    break;
                case 54:
                    if (F(obj, iT, i13)) {
                        m0Var.g(iT, Z(obj, jU));
                    }
                    break;
                case 55:
                    if (F(obj, iT, i13)) {
                        m0Var.i(iT, Y(obj, jU));
                    }
                    break;
                case 56:
                    if (F(obj, iT, i13)) {
                        m0Var.x(iT, Z(obj, jU));
                    }
                    break;
                case 57:
                    if (F(obj, iT, i13)) {
                        m0Var.c(iT, Y(obj, jU));
                    }
                    break;
                case 58:
                    if (F(obj, iT, i13)) {
                        m0Var.B(iT, V(obj, jU));
                    }
                    break;
                case 59:
                    if (F(obj, iT, i13)) {
                        s0(iT, unsafe.getObject(obj, jU), m0Var);
                    }
                    break;
                case 60:
                    if (F(obj, iT, i13)) {
                        m0Var.m(iT, unsafe.getObject(obj, jU), s(i13));
                    }
                    break;
                case 61:
                    if (F(obj, iT, i13)) {
                        m0Var.j(iT, (AbstractC1152f) unsafe.getObject(obj, jU));
                    }
                    break;
                case 62:
                    if (F(obj, iT, i13)) {
                        m0Var.t(iT, Y(obj, jU));
                    }
                    break;
                case 63:
                    if (F(obj, iT, i13)) {
                        m0Var.K(iT, Y(obj, jU));
                    }
                    break;
                case 64:
                    if (F(obj, iT, i13)) {
                        m0Var.C(iT, Y(obj, jU));
                    }
                    break;
                case 65:
                    if (F(obj, iT, i13)) {
                        m0Var.k(iT, Z(obj, jU));
                    }
                    break;
                case 66:
                    if (F(obj, iT, i13)) {
                        m0Var.N(iT, Y(obj, jU));
                    }
                    break;
                case 67:
                    if (F(obj, iT, i13)) {
                        m0Var.p(iT, Z(obj, jU));
                    }
                    break;
                case 68:
                    if (F(obj, iT, i13)) {
                        m0Var.s(iT, unsafe.getObject(obj, jU), s(i13));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f13214p.j(m0Var, entry);
            entry = itN.hasNext() ? (Map.Entry) itN.next() : null;
        }
        t0(this.f13213o, obj, m0Var);
    }

    private static float p(Object obj, long j10) {
        return j0.y(obj, j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    private void p0(Object obj, m0 m0Var) {
        Iterator itN;
        Map.Entry entry;
        if (this.f13204f) {
            C1163q c1163qC = this.f13214p.c(obj);
            if (c1163qC.j()) {
                itN = null;
                entry = null;
            } else {
                itN = c1163qC.n();
                entry = (Map.Entry) itN.next();
            }
        } else {
            itN = null;
            entry = null;
        }
        int length = this.f13199a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iN0 = n0(i10);
            int iT = T(i10);
            while (entry != null && this.f13214p.a(entry) <= iT) {
                this.f13214p.j(m0Var, entry);
                entry = itN.hasNext() ? (Map.Entry) itN.next() : null;
            }
            switch (m0(iN0)) {
                case 0:
                    if (y(obj, i10)) {
                        m0Var.u(iT, m(obj, U(iN0)));
                    }
                    break;
                case 1:
                    if (y(obj, i10)) {
                        m0Var.H(iT, p(obj, U(iN0)));
                    }
                    break;
                case 2:
                    if (y(obj, i10)) {
                        m0Var.A(iT, I(obj, U(iN0)));
                    }
                    break;
                case 3:
                    if (y(obj, i10)) {
                        m0Var.g(iT, I(obj, U(iN0)));
                    }
                    break;
                case 4:
                    if (y(obj, i10)) {
                        m0Var.i(iT, w(obj, U(iN0)));
                    }
                    break;
                case 5:
                    if (y(obj, i10)) {
                        m0Var.x(iT, I(obj, U(iN0)));
                    }
                    break;
                case 6:
                    if (y(obj, i10)) {
                        m0Var.c(iT, w(obj, U(iN0)));
                    }
                    break;
                case 7:
                    if (y(obj, i10)) {
                        m0Var.B(iT, k(obj, U(iN0)));
                    }
                    break;
                case 8:
                    if (y(obj, i10)) {
                        s0(iT, j0.C(obj, U(iN0)), m0Var);
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    if (y(obj, i10)) {
                        m0Var.m(iT, j0.C(obj, U(iN0)), s(i10));
                    }
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (y(obj, i10)) {
                        m0Var.j(iT, (AbstractC1152f) j0.C(obj, U(iN0)));
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (y(obj, i10)) {
                        m0Var.t(iT, w(obj, U(iN0)));
                    }
                    break;
                case 12:
                    if (y(obj, i10)) {
                        m0Var.K(iT, w(obj, U(iN0)));
                    }
                    break;
                case 13:
                    if (y(obj, i10)) {
                        m0Var.C(iT, w(obj, U(iN0)));
                    }
                    break;
                case 14:
                    if (y(obj, i10)) {
                        m0Var.k(iT, I(obj, U(iN0)));
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (y(obj, i10)) {
                        m0Var.N(iT, w(obj, U(iN0)));
                    }
                    break;
                case 16:
                    if (y(obj, i10)) {
                        m0Var.p(iT, I(obj, U(iN0)));
                    }
                    break;
                case 17:
                    if (y(obj, i10)) {
                        m0Var.s(iT, j0.C(obj, U(iN0)), s(i10));
                    }
                    break;
                case 18:
                    a0.O(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    a0.S(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 20:
                    a0.V(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 21:
                    a0.d0(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 22:
                    a0.U(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 23:
                    a0.R(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 24:
                    a0.Q(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 25:
                    a0.M(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 26:
                    a0.b0(T(i10), (List) j0.C(obj, U(iN0)), m0Var);
                    break;
                case 27:
                    a0.W(T(i10), (List) j0.C(obj, U(iN0)), m0Var, s(i10));
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    a0.N(T(i10), (List) j0.C(obj, U(iN0)), m0Var);
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    a0.c0(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 30:
                    a0.P(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 31:
                    a0.X(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    a0.Y(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 33:
                    a0.Z(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 34:
                    a0.a0(T(i10), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 35:
                    a0.O(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 36:
                    a0.S(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 37:
                    a0.V(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 38:
                    a0.d0(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 39:
                    a0.U(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 40:
                    a0.R(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 41:
                    a0.Q(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 42:
                    a0.M(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 43:
                    a0.c0(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 44:
                    a0.P(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 45:
                    a0.X(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 46:
                    a0.Y(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 47:
                    a0.Z(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 48:
                    a0.a0(T(i10), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    a0.T(T(i10), (List) j0.C(obj, U(iN0)), m0Var, s(i10));
                    break;
                case 50:
                    r0(m0Var, iT, j0.C(obj, U(iN0)), i10);
                    break;
                case 51:
                    if (F(obj, iT, i10)) {
                        m0Var.u(iT, W(obj, U(iN0)));
                    }
                    break;
                case 52:
                    if (F(obj, iT, i10)) {
                        m0Var.H(iT, X(obj, U(iN0)));
                    }
                    break;
                case 53:
                    if (F(obj, iT, i10)) {
                        m0Var.A(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 54:
                    if (F(obj, iT, i10)) {
                        m0Var.g(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 55:
                    if (F(obj, iT, i10)) {
                        m0Var.i(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 56:
                    if (F(obj, iT, i10)) {
                        m0Var.x(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 57:
                    if (F(obj, iT, i10)) {
                        m0Var.c(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 58:
                    if (F(obj, iT, i10)) {
                        m0Var.B(iT, V(obj, U(iN0)));
                    }
                    break;
                case 59:
                    if (F(obj, iT, i10)) {
                        s0(iT, j0.C(obj, U(iN0)), m0Var);
                    }
                    break;
                case 60:
                    if (F(obj, iT, i10)) {
                        m0Var.m(iT, j0.C(obj, U(iN0)), s(i10));
                    }
                    break;
                case 61:
                    if (F(obj, iT, i10)) {
                        m0Var.j(iT, (AbstractC1152f) j0.C(obj, U(iN0)));
                    }
                    break;
                case 62:
                    if (F(obj, iT, i10)) {
                        m0Var.t(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 63:
                    if (F(obj, iT, i10)) {
                        m0Var.K(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 64:
                    if (F(obj, iT, i10)) {
                        m0Var.C(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 65:
                    if (F(obj, iT, i10)) {
                        m0Var.k(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 66:
                    if (F(obj, iT, i10)) {
                        m0Var.N(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 67:
                    if (F(obj, iT, i10)) {
                        m0Var.p(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 68:
                    if (F(obj, iT, i10)) {
                        m0Var.s(iT, j0.C(obj, U(iN0)), s(i10));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f13214p.j(m0Var, entry);
            entry = itN.hasNext() ? (Map.Entry) itN.next() : null;
        }
        t0(this.f13213o, obj, m0Var);
    }

    private AbstractC1166u.a q(int i10) {
        android.support.v4.media.session.b.a(this.f13200b[((i10 / 3) * 2) + 1]);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0021  */
    private void q0(Object obj, m0 m0Var) {
        Iterator itE;
        Map.Entry entry;
        t0(this.f13213o, obj, m0Var);
        if (this.f13204f) {
            C1163q c1163qC = this.f13214p.c(obj);
            if (c1163qC.j()) {
                itE = null;
                entry = null;
            } else {
                itE = c1163qC.e();
                entry = (Map.Entry) itE.next();
            }
        } else {
            itE = null;
            entry = null;
        }
        for (int length = this.f13199a.length - 3; length >= 0; length -= 3) {
            int iN0 = n0(length);
            int iT = T(length);
            while (entry != null && this.f13214p.a(entry) > iT) {
                this.f13214p.j(m0Var, entry);
                entry = itE.hasNext() ? (Map.Entry) itE.next() : null;
            }
            switch (m0(iN0)) {
                case 0:
                    if (y(obj, length)) {
                        m0Var.u(iT, m(obj, U(iN0)));
                    }
                    break;
                case 1:
                    if (y(obj, length)) {
                        m0Var.H(iT, p(obj, U(iN0)));
                    }
                    break;
                case 2:
                    if (y(obj, length)) {
                        m0Var.A(iT, I(obj, U(iN0)));
                    }
                    break;
                case 3:
                    if (y(obj, length)) {
                        m0Var.g(iT, I(obj, U(iN0)));
                    }
                    break;
                case 4:
                    if (y(obj, length)) {
                        m0Var.i(iT, w(obj, U(iN0)));
                    }
                    break;
                case 5:
                    if (y(obj, length)) {
                        m0Var.x(iT, I(obj, U(iN0)));
                    }
                    break;
                case 6:
                    if (y(obj, length)) {
                        m0Var.c(iT, w(obj, U(iN0)));
                    }
                    break;
                case 7:
                    if (y(obj, length)) {
                        m0Var.B(iT, k(obj, U(iN0)));
                    }
                    break;
                case 8:
                    if (y(obj, length)) {
                        s0(iT, j0.C(obj, U(iN0)), m0Var);
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    if (y(obj, length)) {
                        m0Var.m(iT, j0.C(obj, U(iN0)), s(length));
                    }
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (y(obj, length)) {
                        m0Var.j(iT, (AbstractC1152f) j0.C(obj, U(iN0)));
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (y(obj, length)) {
                        m0Var.t(iT, w(obj, U(iN0)));
                    }
                    break;
                case 12:
                    if (y(obj, length)) {
                        m0Var.K(iT, w(obj, U(iN0)));
                    }
                    break;
                case 13:
                    if (y(obj, length)) {
                        m0Var.C(iT, w(obj, U(iN0)));
                    }
                    break;
                case 14:
                    if (y(obj, length)) {
                        m0Var.k(iT, I(obj, U(iN0)));
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (y(obj, length)) {
                        m0Var.N(iT, w(obj, U(iN0)));
                    }
                    break;
                case 16:
                    if (y(obj, length)) {
                        m0Var.p(iT, I(obj, U(iN0)));
                    }
                    break;
                case 17:
                    if (y(obj, length)) {
                        m0Var.s(iT, j0.C(obj, U(iN0)), s(length));
                    }
                    break;
                case 18:
                    a0.O(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    a0.S(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 20:
                    a0.V(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 21:
                    a0.d0(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 22:
                    a0.U(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 23:
                    a0.R(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 24:
                    a0.Q(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 25:
                    a0.M(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 26:
                    a0.b0(T(length), (List) j0.C(obj, U(iN0)), m0Var);
                    break;
                case 27:
                    a0.W(T(length), (List) j0.C(obj, U(iN0)), m0Var, s(length));
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    a0.N(T(length), (List) j0.C(obj, U(iN0)), m0Var);
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    a0.c0(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 30:
                    a0.P(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 31:
                    a0.X(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    a0.Y(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 33:
                    a0.Z(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 34:
                    a0.a0(T(length), (List) j0.C(obj, U(iN0)), m0Var, false);
                    break;
                case 35:
                    a0.O(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 36:
                    a0.S(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 37:
                    a0.V(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 38:
                    a0.d0(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 39:
                    a0.U(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 40:
                    a0.R(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 41:
                    a0.Q(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 42:
                    a0.M(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 43:
                    a0.c0(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 44:
                    a0.P(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 45:
                    a0.X(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 46:
                    a0.Y(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 47:
                    a0.Z(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case 48:
                    a0.a0(T(length), (List) j0.C(obj, U(iN0)), m0Var, true);
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    a0.T(T(length), (List) j0.C(obj, U(iN0)), m0Var, s(length));
                    break;
                case 50:
                    r0(m0Var, iT, j0.C(obj, U(iN0)), length);
                    break;
                case 51:
                    if (F(obj, iT, length)) {
                        m0Var.u(iT, W(obj, U(iN0)));
                    }
                    break;
                case 52:
                    if (F(obj, iT, length)) {
                        m0Var.H(iT, X(obj, U(iN0)));
                    }
                    break;
                case 53:
                    if (F(obj, iT, length)) {
                        m0Var.A(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 54:
                    if (F(obj, iT, length)) {
                        m0Var.g(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 55:
                    if (F(obj, iT, length)) {
                        m0Var.i(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 56:
                    if (F(obj, iT, length)) {
                        m0Var.x(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 57:
                    if (F(obj, iT, length)) {
                        m0Var.c(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 58:
                    if (F(obj, iT, length)) {
                        m0Var.B(iT, V(obj, U(iN0)));
                    }
                    break;
                case 59:
                    if (F(obj, iT, length)) {
                        s0(iT, j0.C(obj, U(iN0)), m0Var);
                    }
                    break;
                case 60:
                    if (F(obj, iT, length)) {
                        m0Var.m(iT, j0.C(obj, U(iN0)), s(length));
                    }
                    break;
                case 61:
                    if (F(obj, iT, length)) {
                        m0Var.j(iT, (AbstractC1152f) j0.C(obj, U(iN0)));
                    }
                    break;
                case 62:
                    if (F(obj, iT, length)) {
                        m0Var.t(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 63:
                    if (F(obj, iT, length)) {
                        m0Var.K(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 64:
                    if (F(obj, iT, length)) {
                        m0Var.C(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 65:
                    if (F(obj, iT, length)) {
                        m0Var.k(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 66:
                    if (F(obj, iT, length)) {
                        m0Var.N(iT, Y(obj, U(iN0)));
                    }
                    break;
                case 67:
                    if (F(obj, iT, length)) {
                        m0Var.p(iT, Z(obj, U(iN0)));
                    }
                    break;
                case 68:
                    if (F(obj, iT, length)) {
                        m0Var.s(iT, j0.C(obj, U(iN0)), s(length));
                    }
                    break;
            }
        }
        while (entry != null) {
            this.f13214p.j(m0Var, entry);
            entry = itE.hasNext() ? (Map.Entry) itE.next() : null;
        }
    }

    private Object r(int i10) {
        return this.f13200b[(i10 / 3) * 2];
    }

    private void r0(m0 m0Var, int i10, Object obj, int i11) {
        if (obj != null) {
            m0Var.r(i10, this.f13215q.b(r(i11)), this.f13215q.e(obj));
        }
    }

    private Y s(int i10) {
        int i11 = (i10 / 3) * 2;
        Y y10 = (Y) this.f13200b[i11];
        if (y10 != null) {
            return y10;
        }
        Y yC = U.a().c((Class) this.f13200b[i11 + 1]);
        this.f13200b[i11] = yC;
        return yC;
    }

    private void s0(int i10, Object obj, m0 m0Var) {
        if (obj instanceof String) {
            m0Var.f(i10, (String) obj);
        } else {
            m0Var.j(i10, (AbstractC1152f) obj);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:26:0x0077 A[PHI: r6
      0x0077: PHI (r6v4 int) = 
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v8 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v1 int)
      (r6v9 int)
      (r6v1 int)
     binds: [B:20:0x005e, B:223:0x04c9, B:220:0x04be, B:214:0x04a2, B:211:0x0490, B:208:0x0480, B:205:0x0472, B:202:0x0464, B:199:0x0459, B:196:0x044f, B:193:0x0441, B:190:0x0433, B:187:0x041f, B:163:0x032e, B:157:0x0310, B:151:0x02f2, B:145:0x02d4, B:139:0x02b6, B:133:0x0298, B:127:0x027a, B:121:0x025c, B:115:0x023e, B:109:0x0221, B:103:0x0204, B:97:0x01e7, B:91:0x01ca, B:89:0x01bb, B:84:0x01a9, B:79:0x0175, B:76:0x0169, B:73:0x0159, B:70:0x0149, B:67:0x0139, B:64:0x012d, B:61:0x0120, B:58:0x0113, B:52:0x00f5, B:49:0x00e2, B:46:0x00d1, B:43:0x00c2, B:40:0x00b3, B:37:0x00a7, B:34:0x009c, B:31:0x008d, B:28:0x007e, B:25:0x0076, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    private int t(Object obj) {
        int i10;
        int i11;
        int iH;
        int iC;
        boolean z10;
        int iF;
        int i12;
        int iO;
        int iQ;
        Unsafe unsafe = f13198s;
        int i13 = 1048575;
        int i14 = 1048575;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < this.f13199a.length) {
            int iN0 = n0(i15);
            int iT = T(i15);
            int iM0 = m0(iN0);
            if (iM0 <= 17) {
                i10 = this.f13199a[i15 + 2];
                int i18 = i10 & i13;
                i11 = 1 << (i10 >>> 20);
                if (i18 != i14) {
                    i17 = unsafe.getInt(obj, i18);
                    i14 = i18;
                }
            } else {
                i10 = (!this.f13207i || iM0 < r.f13421V.a() || iM0 > r.f13438i0.a()) ? 0 : this.f13199a[i15 + 2] & i13;
                i11 = 0;
            }
            long jU = U(iN0);
            switch (iM0) {
                case 0:
                    if ((i17 & i11) != 0) {
                        iH = AbstractC1155i.h(iT, 0.0d);
                        i16 += iH;
                    }
                    break;
                case 1:
                    if ((i17 & i11) != 0) {
                        iH = AbstractC1155i.p(iT, 0.0f);
                        i16 += iH;
                    }
                    break;
                case 2:
                    if ((i17 & i11) != 0) {
                        iH = AbstractC1155i.w(iT, unsafe.getLong(obj, jU));
                        i16 += iH;
                    }
                    break;
                case 3:
                    if ((i17 & i11) != 0) {
                        iH = AbstractC1155i.R(iT, unsafe.getLong(obj, jU));
                        i16 += iH;
                    }
                    break;
                case 4:
                    if ((i17 & i11) != 0) {
                        iH = AbstractC1155i.u(iT, unsafe.getInt(obj, jU));
                        i16 += iH;
                    }
                    break;
                case 5:
                    if ((i17 & i11) != 0) {
                        iH = AbstractC1155i.n(iT, 0L);
                        i16 += iH;
                    }
                    break;
                case 6:
                    if ((i17 & i11) != 0) {
                        iH = AbstractC1155i.l(iT, 0);
                        i16 += iH;
                    }
                    break;
                case 7:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.c(iT, true);
                        i16 += iC;
                    }
                    break;
                case 8:
                    if ((i17 & i11) != 0) {
                        Object object = unsafe.getObject(obj, jU);
                        iC = object instanceof AbstractC1152f ? AbstractC1155i.f(iT, (AbstractC1152f) object) : AbstractC1155i.M(iT, (String) object);
                        i16 += iC;
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    if ((i17 & i11) != 0) {
                        iC = a0.o(iT, unsafe.getObject(obj, jU), s(i15));
                        i16 += iC;
                    }
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.f(iT, (AbstractC1152f) unsafe.getObject(obj, jU));
                        i16 += iC;
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.P(iT, unsafe.getInt(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 12:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.j(iT, unsafe.getInt(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 13:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.E(iT, 0);
                        i16 += iC;
                    }
                    break;
                case 14:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.G(iT, 0L);
                        i16 += iC;
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.I(iT, unsafe.getInt(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 16:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.K(iT, unsafe.getLong(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 17:
                    if ((i17 & i11) != 0) {
                        iC = AbstractC1155i.r(iT, (J) unsafe.getObject(obj, jU), s(i15));
                        i16 += iC;
                    }
                    break;
                case 18:
                    iC = a0.h(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iC;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    z10 = false;
                    iF = a0.f(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 20:
                    z10 = false;
                    iF = a0.m(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 21:
                    z10 = false;
                    iF = a0.x(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 22:
                    z10 = false;
                    iF = a0.k(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 23:
                    z10 = false;
                    iF = a0.h(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 24:
                    z10 = false;
                    iF = a0.f(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 25:
                    z10 = false;
                    iF = a0.a(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 26:
                    iC = a0.u(iT, (List) unsafe.getObject(obj, jU));
                    i16 += iC;
                    break;
                case 27:
                    iC = a0.p(iT, (List) unsafe.getObject(obj, jU), s(i15));
                    i16 += iC;
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    iC = a0.c(iT, (List) unsafe.getObject(obj, jU));
                    i16 += iC;
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    iC = a0.v(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iC;
                    break;
                case 30:
                    z10 = false;
                    iF = a0.d(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 31:
                    z10 = false;
                    iF = a0.f(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    z10 = false;
                    iF = a0.h(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 33:
                    z10 = false;
                    iF = a0.q(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 34:
                    z10 = false;
                    iF = a0.s(iT, (List) unsafe.getObject(obj, jU), false);
                    i16 += iF;
                    break;
                case 35:
                    i12 = a0.i((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 36:
                    i12 = a0.g((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 37:
                    i12 = a0.n((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 38:
                    i12 = a0.y((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 39:
                    i12 = a0.l((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 40:
                    i12 = a0.i((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 41:
                    i12 = a0.g((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 42:
                    i12 = a0.b((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 43:
                    i12 = a0.w((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 44:
                    i12 = a0.e((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 45:
                    i12 = a0.g((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 46:
                    i12 = a0.i((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 47:
                    i12 = a0.r((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case 48:
                    i12 = a0.t((List) unsafe.getObject(obj, jU));
                    if (i12 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i10, i12);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i12);
                        i16 += iO + iQ + i12;
                    }
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    iC = a0.j(iT, (List) unsafe.getObject(obj, jU), s(i15));
                    i16 += iC;
                    break;
                case 50:
                    iC = this.f13215q.g(iT, unsafe.getObject(obj, jU), r(i15));
                    i16 += iC;
                    break;
                case 51:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.h(iT, 0.0d);
                        i16 += iC;
                    }
                    break;
                case 52:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.p(iT, 0.0f);
                        i16 += iC;
                    }
                    break;
                case 53:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.w(iT, Z(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 54:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.R(iT, Z(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 55:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.u(iT, Y(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 56:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.n(iT, 0L);
                        i16 += iC;
                    }
                    break;
                case 57:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.l(iT, 0);
                        i16 += iC;
                    }
                    break;
                case 58:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.c(iT, true);
                        i16 += iC;
                    }
                    break;
                case 59:
                    if (F(obj, iT, i15)) {
                        Object object2 = unsafe.getObject(obj, jU);
                        iC = object2 instanceof AbstractC1152f ? AbstractC1155i.f(iT, (AbstractC1152f) object2) : AbstractC1155i.M(iT, (String) object2);
                        i16 += iC;
                    }
                    break;
                case 60:
                    if (F(obj, iT, i15)) {
                        iC = a0.o(iT, unsafe.getObject(obj, jU), s(i15));
                        i16 += iC;
                    }
                    break;
                case 61:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.f(iT, (AbstractC1152f) unsafe.getObject(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 62:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.P(iT, Y(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 63:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.j(iT, Y(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 64:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.E(iT, 0);
                        i16 += iC;
                    }
                    break;
                case 65:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.G(iT, 0L);
                        i16 += iC;
                    }
                    break;
                case 66:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.I(iT, Y(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 67:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.K(iT, Z(obj, jU));
                        i16 += iC;
                    }
                    break;
                case 68:
                    if (F(obj, iT, i15)) {
                        iC = AbstractC1155i.r(iT, (J) unsafe.getObject(obj, jU), s(i15));
                        i16 += iC;
                    }
                    break;
                default:
                    break;
            }
            i15 += 3;
            i13 = 1048575;
        }
        int iV = i16 + v(this.f13213o, obj);
        return this.f13204f ? iV + this.f13214p.c(obj).h() : iV;
    }

    private void t0(f0 f0Var, Object obj, m0 m0Var) {
        f0Var.t(f0Var.g(obj), m0Var);
    }

    private int u(Object obj) {
        int iH;
        int i10;
        int iO;
        int iQ;
        Unsafe unsafe = f13198s;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f13199a.length; i12 += 3) {
            int iN0 = n0(i12);
            int iM0 = m0(iN0);
            int iT = T(i12);
            long jU = U(iN0);
            int i13 = (iM0 < r.f13421V.a() || iM0 > r.f13438i0.a()) ? 0 : this.f13199a[i12 + 2] & 1048575;
            switch (iM0) {
                case 0:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.h(iT, 0.0d);
                        i11 += iH;
                    }
                    break;
                case 1:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.p(iT, 0.0f);
                        i11 += iH;
                    }
                    break;
                case 2:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.w(iT, j0.A(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 3:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.R(iT, j0.A(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 4:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.u(iT, j0.z(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 5:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.n(iT, 0L);
                        i11 += iH;
                    }
                    break;
                case 6:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.l(iT, 0);
                        i11 += iH;
                    }
                    break;
                case 7:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.c(iT, true);
                        i11 += iH;
                    }
                    break;
                case 8:
                    if (y(obj, i12)) {
                        Object objC = j0.C(obj, jU);
                        iH = objC instanceof AbstractC1152f ? AbstractC1155i.f(iT, (AbstractC1152f) objC) : AbstractC1155i.M(iT, (String) objC);
                        i11 += iH;
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    if (y(obj, i12)) {
                        iH = a0.o(iT, j0.C(obj, jU), s(i12));
                        i11 += iH;
                    }
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.f(iT, (AbstractC1152f) j0.C(obj, jU));
                        i11 += iH;
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.P(iT, j0.z(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 12:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.j(iT, j0.z(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 13:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.E(iT, 0);
                        i11 += iH;
                    }
                    break;
                case 14:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.G(iT, 0L);
                        i11 += iH;
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.I(iT, j0.z(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 16:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.K(iT, j0.A(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 17:
                    if (y(obj, i12)) {
                        iH = AbstractC1155i.r(iT, (J) j0.C(obj, jU), s(i12));
                        i11 += iH;
                    }
                    break;
                case 18:
                    iH = a0.h(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iH = a0.f(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 20:
                    iH = a0.m(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 21:
                    iH = a0.x(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 22:
                    iH = a0.k(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 23:
                    iH = a0.h(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 24:
                    iH = a0.f(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 25:
                    iH = a0.a(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 26:
                    iH = a0.u(iT, H(obj, jU));
                    i11 += iH;
                    break;
                case 27:
                    iH = a0.p(iT, H(obj, jU), s(i12));
                    i11 += iH;
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    iH = a0.c(iT, H(obj, jU));
                    i11 += iH;
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    iH = a0.v(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 30:
                    iH = a0.d(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 31:
                    iH = a0.f(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    iH = a0.h(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 33:
                    iH = a0.q(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 34:
                    iH = a0.s(iT, H(obj, jU), false);
                    i11 += iH;
                    break;
                case 35:
                    i10 = a0.i((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 36:
                    i10 = a0.g((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 37:
                    i10 = a0.n((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 38:
                    i10 = a0.y((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 39:
                    i10 = a0.l((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 40:
                    i10 = a0.i((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 41:
                    i10 = a0.g((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 42:
                    i10 = a0.b((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 43:
                    i10 = a0.w((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 44:
                    i10 = a0.e((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 45:
                    i10 = a0.g((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 46:
                    i10 = a0.i((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 47:
                    i10 = a0.r((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case 48:
                    i10 = a0.t((List) unsafe.getObject(obj, jU));
                    if (i10 > 0) {
                        if (this.f13207i) {
                            unsafe.putInt(obj, i13, i10);
                        }
                        iO = AbstractC1155i.O(iT);
                        iQ = AbstractC1155i.Q(i10);
                        iH = iO + iQ + i10;
                        i11 += iH;
                    }
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    iH = a0.j(iT, H(obj, jU), s(i12));
                    i11 += iH;
                    break;
                case 50:
                    iH = this.f13215q.g(iT, j0.C(obj, jU), r(i12));
                    i11 += iH;
                    break;
                case 51:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.h(iT, 0.0d);
                        i11 += iH;
                    }
                    break;
                case 52:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.p(iT, 0.0f);
                        i11 += iH;
                    }
                    break;
                case 53:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.w(iT, Z(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 54:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.R(iT, Z(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 55:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.u(iT, Y(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 56:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.n(iT, 0L);
                        i11 += iH;
                    }
                    break;
                case 57:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.l(iT, 0);
                        i11 += iH;
                    }
                    break;
                case 58:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.c(iT, true);
                        i11 += iH;
                    }
                    break;
                case 59:
                    if (F(obj, iT, i12)) {
                        Object objC2 = j0.C(obj, jU);
                        iH = objC2 instanceof AbstractC1152f ? AbstractC1155i.f(iT, (AbstractC1152f) objC2) : AbstractC1155i.M(iT, (String) objC2);
                        i11 += iH;
                    }
                    break;
                case 60:
                    if (F(obj, iT, i12)) {
                        iH = a0.o(iT, j0.C(obj, jU), s(i12));
                        i11 += iH;
                    }
                    break;
                case 61:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.f(iT, (AbstractC1152f) j0.C(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 62:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.P(iT, Y(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 63:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.j(iT, Y(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 64:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.E(iT, 0);
                        i11 += iH;
                    }
                    break;
                case 65:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.G(iT, 0L);
                        i11 += iH;
                    }
                    break;
                case 66:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.I(iT, Y(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 67:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.K(iT, Z(obj, jU));
                        i11 += iH;
                    }
                    break;
                case 68:
                    if (F(obj, iT, i12)) {
                        iH = AbstractC1155i.r(iT, (J) j0.C(obj, jU), s(i12));
                        i11 += iH;
                    }
                    break;
            }
        }
        return i11 + v(this.f13213o, obj);
    }

    private int v(f0 f0Var, Object obj) {
        return f0Var.h(f0Var.g(obj));
    }

    private static int w(Object obj, long j10) {
        return j0.z(obj, j10);
    }

    private static boolean x(int i10) {
        return (i10 & 536870912) != 0;
    }

    private boolean y(Object obj, int i10) {
        int iB0 = b0(i10);
        long j10 = 1048575 & iB0;
        if (j10 != 1048575) {
            return (j0.z(obj, j10) & (1 << (iB0 >>> 20))) != 0;
        }
        int iN0 = n0(i10);
        long jU = U(iN0);
        switch (m0(iN0)) {
            case 0:
                return Double.doubleToRawLongBits(j0.x(obj, jU)) != 0;
            case 1:
                return Float.floatToRawIntBits(j0.y(obj, jU)) != 0;
            case 2:
                return j0.A(obj, jU) != 0;
            case 3:
                return j0.A(obj, jU) != 0;
            case 4:
                return j0.z(obj, jU) != 0;
            case 5:
                return j0.A(obj, jU) != 0;
            case 6:
                return j0.z(obj, jU) != 0;
            case 7:
                return j0.r(obj, jU);
            case 8:
                Object objC = j0.C(obj, jU);
                if (objC instanceof String) {
                    return !((String) objC).isEmpty();
                }
                if (objC instanceof AbstractC1152f) {
                    return !AbstractC1152f.f13267b.equals(objC);
                }
                throw new IllegalArgumentException();
            case Spacing.BLOCK /* 9 */:
                return j0.C(obj, jU) != null;
            case Spacing.BLOCK_END /* 10 */:
                return !AbstractC1152f.f13267b.equals(j0.C(obj, jU));
            case Spacing.BLOCK_START /* 11 */:
                return j0.z(obj, jU) != 0;
            case 12:
                return j0.z(obj, jU) != 0;
            case 13:
                return j0.z(obj, jU) != 0;
            case 14:
                return j0.A(obj, jU) != 0;
            case SentryLockReason.ANY /* 15 */:
                return j0.z(obj, jU) != 0;
            case 16:
                return j0.A(obj, jU) != 0;
            case 17:
                return j0.C(obj, jU) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private boolean z(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return y(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void a(Object obj, Object obj2) {
        l(obj);
        obj2.getClass();
        for (int i10 = 0; i10 < this.f13199a.length; i10 += 3) {
            N(obj, obj2, i10);
        }
        a0.F(this.f13213o, obj, obj2);
        if (this.f13204f) {
            a0.D(this.f13214p, obj, obj2);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void b(Object obj, X x10, C1159m c1159m) throws Throwable {
        c1159m.getClass();
        l(obj);
        J(this.f13213o, this.f13214p, obj, x10, c1159m);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Y
    public void c(Object obj) {
        if (D(obj)) {
            if (obj instanceof AbstractC1165t) {
                AbstractC1165t abstractC1165t = (AbstractC1165t) obj;
                abstractC1165t.l();
                abstractC1165t.k();
                abstractC1165t.D();
            }
            int length = this.f13199a.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int iN0 = n0(i10);
                long jU = U(iN0);
                int iM0 = m0(iN0);
                if (iM0 != 9) {
                    if (iM0 != 60 && iM0 != 68) {
                        switch (iM0) {
                            case 17:
                                if (y(obj, i10)) {
                                    s(i10).c(f13198s.getObject(obj, jU));
                                }
                                break;
                            case 18:
                            case Base64.Encoder.LINE_GROUPS /* 19 */:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                            case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                            case 30:
                            case 31:
                            case com.amazon.c.a.a.c.f18035h /* 32 */:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                                this.f13212n.c(obj, jU);
                                break;
                            case 50:
                                Unsafe unsafe = f13198s;
                                Object object = unsafe.getObject(obj, jU);
                                if (object != null) {
                                    unsafe.putObject(obj, jU, this.f13215q.f(object));
                                }
                                break;
                        }
                    } else if (F(obj, T(i10), i10)) {
                        s(i10).c(f13198s.getObject(obj, jU));
                    }
                } else if (y(obj, i10)) {
                    s(i10).c(f13198s.getObject(obj, jU));
                }
            }
            this.f13213o.j(obj);
            if (this.f13204f) {
                this.f13214p.f(obj);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0082 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0094 A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.Y
    public final boolean d(Object obj) {
        int i10;
        int i11;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < this.f13209k) {
            int i15 = this.f13208j[i13];
            int iT = T(i15);
            int iN0 = n0(i15);
            int i16 = this.f13199a[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i12) {
                if (i17 != 1048575) {
                    i14 = f13198s.getInt(obj, i17);
                }
                i11 = i14;
                i10 = i17;
            } else {
                i10 = i12;
                i11 = i14;
            }
            Object obj2 = obj;
            if (G(iN0) && !z(obj2, i15, i10, i11, i18)) {
                return false;
            }
            int iM0 = m0(iN0);
            if (iM0 == 9 || iM0 == 17) {
                if (z(obj2, i15, i10, i11, i18) && !A(obj2, iN0, s(i15))) {
                    return false;
                }
            } else if (iM0 == 27) {
                if (!B(obj2, iN0, i15)) {
                    return false;
                }
            } else if (iM0 == 60 || iM0 == 68) {
                if (F(obj2, iT, i15) && !A(obj2, iN0, s(i15))) {
                    return false;
                }
            } else if (iM0 != 49) {
                if (iM0 == 50 && !C(obj2, iN0, i15)) {
                    return false;
                }
            } else if (!B(obj2, iN0, i15)) {
                return false;
            }
            i13++;
            obj = obj2;
            i12 = i10;
            i14 = i11;
        }
        return !this.f13204f || this.f13214p.c(obj).k();
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public int e(Object obj) {
        return this.f13206h ? u(obj) : t(obj);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public Object f() {
        return this.f13211m.a(this.f13203e);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public int g(Object obj) {
        int i10;
        int iF;
        int length = this.f13199a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iN0 = n0(i12);
            int iT = T(i12);
            long jU = U(iN0);
            int iHashCode = 37;
            switch (m0(iN0)) {
                case 0:
                    i10 = i11 * 53;
                    iF = AbstractC1166u.f(Double.doubleToLongBits(j0.x(obj, jU)));
                    i11 = i10 + iF;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iF = Float.floatToIntBits(j0.y(obj, jU));
                    i11 = i10 + iF;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iF = AbstractC1166u.f(j0.A(obj, jU));
                    i11 = i10 + iF;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iF = AbstractC1166u.f(j0.A(obj, jU));
                    i11 = i10 + iF;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iF = j0.z(obj, jU);
                    i11 = i10 + iF;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iF = AbstractC1166u.f(j0.A(obj, jU));
                    i11 = i10 + iF;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iF = j0.z(obj, jU);
                    i11 = i10 + iF;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iF = AbstractC1166u.c(j0.r(obj, jU));
                    i11 = i10 + iF;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iF = ((String) j0.C(obj, jU)).hashCode();
                    i11 = i10 + iF;
                    break;
                case Spacing.BLOCK /* 9 */:
                    Object objC = j0.C(obj, jU);
                    if (objC != null) {
                        iHashCode = objC.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    i10 = i11 * 53;
                    iF = j0.C(obj, jU).hashCode();
                    i11 = i10 + iF;
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    i10 = i11 * 53;
                    iF = j0.z(obj, jU);
                    i11 = i10 + iF;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iF = j0.z(obj, jU);
                    i11 = i10 + iF;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iF = j0.z(obj, jU);
                    i11 = i10 + iF;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iF = AbstractC1166u.f(j0.A(obj, jU));
                    i11 = i10 + iF;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    i10 = i11 * 53;
                    iF = j0.z(obj, jU);
                    i11 = i10 + iF;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iF = AbstractC1166u.f(j0.A(obj, jU));
                    i11 = i10 + iF;
                    break;
                case 17:
                    Object objC2 = j0.C(obj, jU);
                    if (objC2 != null) {
                        iHashCode = objC2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                case 30:
                case 31:
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    i10 = i11 * 53;
                    iF = j0.C(obj, jU).hashCode();
                    i11 = i10 + iF;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iF = j0.C(obj, jU).hashCode();
                    i11 = i10 + iF;
                    break;
                case 51:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = AbstractC1166u.f(Double.doubleToLongBits(W(obj, jU)));
                        i11 = i10 + iF;
                    }
                    break;
                case 52:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = Float.floatToIntBits(X(obj, jU));
                        i11 = i10 + iF;
                    }
                    break;
                case 53:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = AbstractC1166u.f(Z(obj, jU));
                        i11 = i10 + iF;
                    }
                    break;
                case 54:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = AbstractC1166u.f(Z(obj, jU));
                        i11 = i10 + iF;
                    }
                    break;
                case 55:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = Y(obj, jU);
                        i11 = i10 + iF;
                    }
                    break;
                case 56:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = AbstractC1166u.f(Z(obj, jU));
                        i11 = i10 + iF;
                    }
                    break;
                case 57:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = Y(obj, jU);
                        i11 = i10 + iF;
                    }
                    break;
                case 58:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = AbstractC1166u.c(V(obj, jU));
                        i11 = i10 + iF;
                    }
                    break;
                case 59:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = ((String) j0.C(obj, jU)).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 60:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = j0.C(obj, jU).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 61:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = j0.C(obj, jU).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
                case 62:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = Y(obj, jU);
                        i11 = i10 + iF;
                    }
                    break;
                case 63:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = Y(obj, jU);
                        i11 = i10 + iF;
                    }
                    break;
                case 64:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = Y(obj, jU);
                        i11 = i10 + iF;
                    }
                    break;
                case 65:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = AbstractC1166u.f(Z(obj, jU));
                        i11 = i10 + iF;
                    }
                    break;
                case 66:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = Y(obj, jU);
                        i11 = i10 + iF;
                    }
                    break;
                case 67:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = AbstractC1166u.f(Z(obj, jU));
                        i11 = i10 + iF;
                    }
                    break;
                case 68:
                    if (F(obj, iT, i12)) {
                        i10 = i11 * 53;
                        iF = j0.C(obj, jU).hashCode();
                        i11 = i10 + iF;
                    }
                    break;
            }
        }
        int iHashCode2 = (i11 * 53) + this.f13213o.g(obj).hashCode();
        return this.f13204f ? (iHashCode2 * 53) + this.f13214p.c(obj).hashCode() : iHashCode2;
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public void h(Object obj, m0 m0Var) {
        if (m0Var.y() == m0.a.DESCENDING) {
            q0(obj, m0Var);
        } else if (this.f13206h) {
            p0(obj, m0Var);
        } else {
            o0(obj, m0Var);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    public boolean i(Object obj, Object obj2) {
        int length = this.f13199a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            if (!n(obj, obj2, i10)) {
                return false;
            }
        }
        if (!this.f13213o.g(obj).equals(this.f13213o.g(obj2))) {
            return false;
        }
        if (this.f13204f) {
            return this.f13214p.c(obj).equals(this.f13214p.c(obj2));
        }
        return true;
    }
}
