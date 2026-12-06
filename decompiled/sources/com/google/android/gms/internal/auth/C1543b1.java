package com.google.android.gms.internal.auth;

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
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: renamed from: com.google.android.gms.internal.auth.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1543b1 implements InterfaceC1567j1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f21189o = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final Unsafe f21190p = z1.g();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f21191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f21192b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21193c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21194d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Y0 f21195e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21196f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f21197g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21198h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f21199i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final O0 f21200j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AbstractC1582o1 f21201k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AbstractC1600v0 f21202l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C1552e1 f21203m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final T0 f21204n;

    private C1543b1(int[] iArr, Object[] objArr, int i10, int i11, Y0 y10, boolean z10, boolean z11, int[] iArr2, int i12, int i13, C1552e1 c1552e1, O0 o10, AbstractC1582o1 abstractC1582o1, AbstractC1600v0 abstractC1600v0, T0 t10, byte[] bArr) {
        this.f21191a = iArr;
        this.f21192b = objArr;
        this.f21193c = i10;
        this.f21194d = i11;
        this.f21196f = z10;
        this.f21197g = iArr2;
        this.f21198h = i12;
        this.f21199i = i13;
        this.f21203m = c1552e1;
        this.f21200j = o10;
        this.f21201k = abstractC1582o1;
        this.f21202l = abstractC1600v0;
        this.f21195e = y10;
        this.f21204n = t10;
    }

    private final int A(int i10) {
        if (i10 < this.f21193c || i10 > this.f21194d) {
            return -1;
        }
        return D(i10, 0);
    }

    private final int B(int i10, int i11) {
        if (i10 < this.f21193c || i10 > this.f21194d) {
            return -1;
        }
        return D(i10, i11);
    }

    private final int C(int i10) {
        return this.f21191a[i10 + 2];
    }

    private final int D(int i10, int i11) {
        int length = (this.f21191a.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = this.f21191a[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    private static int E(int i10) {
        return (i10 >>> 20) & SetSpanOperation.SPAN_MAX_PRIORITY;
    }

    private final int F(int i10) {
        return this.f21191a[i10 + 1];
    }

    private static long G(Object obj, long j10) {
        return ((Long) z1.f(obj, j10)).longValue();
    }

    private final C0 H(int i10) {
        int i11 = i10 / 3;
        android.support.v4.media.session.b.a(this.f21192b[i11 + i11 + 1]);
        return null;
    }

    private final InterfaceC1567j1 I(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC1567j1 interfaceC1567j1 = (InterfaceC1567j1) this.f21192b[i12];
        if (interfaceC1567j1 != null) {
            return interfaceC1567j1;
        }
        InterfaceC1567j1 interfaceC1567j1B = C1558g1.a().b((Class) this.f21192b[i12 + 1]);
        this.f21192b[i12] = interfaceC1567j1B;
        return interfaceC1567j1B;
    }

    private final Object J(int i10) {
        int i11 = i10 / 3;
        return this.f21192b[i11 + i11];
    }

    private static Field a(Class cls, String str) {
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

    private final void h(Object obj, Object obj2, int i10) {
        long jF = F(i10) & 1048575;
        if (n(obj2, i10)) {
            Object objF = z1.f(obj, jF);
            Object objF2 = z1.f(obj2, jF);
            if (objF != null && objF2 != null) {
                z1.p(obj, jF, E0.g(objF, objF2));
                j(obj, i10);
            } else if (objF2 != null) {
                z1.p(obj, jF, objF2);
                j(obj, i10);
            }
        }
    }

    private final void i(Object obj, Object obj2, int i10) {
        int iF = F(i10);
        int i11 = this.f21191a[i10];
        long j10 = iF & 1048575;
        if (q(obj2, i11, i10)) {
            Object objF = q(obj, i11, i10) ? z1.f(obj, j10) : null;
            Object objF2 = z1.f(obj2, j10);
            if (objF != null && objF2 != null) {
                z1.p(obj, j10, E0.g(objF, objF2));
                k(obj, i11, i10);
            } else if (objF2 != null) {
                z1.p(obj, j10, objF2);
                k(obj, i11, i10);
            }
        }
    }

    private final void j(Object obj, int i10) {
        int iC = C(i10);
        long j10 = 1048575 & iC;
        if (j10 == 1048575) {
            return;
        }
        z1.n(obj, j10, (1 << (iC >>> 20)) | z1.c(obj, j10));
    }

    private final void k(Object obj, int i10, int i11) {
        z1.n(obj, C(i11) & 1048575, i10);
    }

    private final boolean m(Object obj, Object obj2, int i10) {
        return n(obj, i10) == n(obj2, i10);
    }

    private final boolean n(Object obj, int i10) {
        int iC = C(i10);
        long j10 = iC & 1048575;
        if (j10 != 1048575) {
            return (z1.c(obj, j10) & (1 << (iC >>> 20))) != 0;
        }
        int iF = F(i10);
        long j11 = iF & 1048575;
        switch (E(iF)) {
            case 0:
                return Double.doubleToRawLongBits(z1.a(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(z1.b(obj, j11)) != 0;
            case 2:
                return z1.d(obj, j11) != 0;
            case 3:
                return z1.d(obj, j11) != 0;
            case 4:
                return z1.c(obj, j11) != 0;
            case 5:
                return z1.d(obj, j11) != 0;
            case 6:
                return z1.c(obj, j11) != 0;
            case 7:
                return z1.t(obj, j11);
            case 8:
                Object objF = z1.f(obj, j11);
                if (objF instanceof String) {
                    return !((String) objF).isEmpty();
                }
                if (objF instanceof AbstractC1584p0) {
                    return !AbstractC1584p0.f21319b.equals(objF);
                }
                throw new IllegalArgumentException();
            case Spacing.BLOCK /* 9 */:
                return z1.f(obj, j11) != null;
            case Spacing.BLOCK_END /* 10 */:
                return !AbstractC1584p0.f21319b.equals(z1.f(obj, j11));
            case Spacing.BLOCK_START /* 11 */:
                return z1.c(obj, j11) != 0;
            case 12:
                return z1.c(obj, j11) != 0;
            case 13:
                return z1.c(obj, j11) != 0;
            case 14:
                return z1.d(obj, j11) != 0;
            case SentryLockReason.ANY /* 15 */:
                return z1.c(obj, j11) != 0;
            case 16:
                return z1.d(obj, j11) != 0;
            case 17:
                return z1.f(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean o(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return n(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean p(Object obj, int i10, InterfaceC1567j1 interfaceC1567j1) {
        return interfaceC1567j1.g(z1.f(obj, i10 & 1048575));
    }

    private final boolean q(Object obj, int i10, int i11) {
        return z1.c(obj, (long) (C(i11) & 1048575)) == i10;
    }

    static C1585p1 s(Object obj) {
        B0 b10 = (B0) obj;
        C1585p1 c1585p1 = b10.zzc;
        if (c1585p1 != C1585p1.a()) {
            return c1585p1;
        }
        C1585p1 c1585p1C = C1585p1.c();
        b10.zzc = c1585p1C;
        return c1585p1C;
    }

    static C1543b1 t(Class cls, V0 v10, C1552e1 c1552e1, O0 o10, AbstractC1582o1 abstractC1582o1, AbstractC1600v0 abstractC1600v0, T0 t10) {
        if (v10 instanceof C1564i1) {
            return u((C1564i1) v10, c1552e1, o10, abstractC1582o1, abstractC1600v0, t10);
        }
        android.support.v4.media.session.b.a(v10);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0263  */
    /* JADX WARN: Code duplicated, block: B:128:0x027b  */
    /* JADX WARN: Code duplicated, block: B:129:0x027e  */
    /* JADX WARN: Code duplicated, block: B:177:0x0375  */
    /* JADX WARN: Code duplicated, block: B:184:0x038c  */
    static C1543b1 u(C1564i1 c1564i1, C1552e1 c1552e1, O0 o10, AbstractC1582o1 abstractC1582o1, AbstractC1600v0 abstractC1600v0, T0 t10) {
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
        int i25;
        int i26;
        int i27;
        Field fieldA;
        char cCharAt9;
        int i28;
        int i29;
        int i30;
        Object obj;
        Field fieldA2;
        int i31;
        Object obj2;
        Field fieldA3;
        int i32;
        char cCharAt10;
        int i33;
        int i34;
        char cCharAt11;
        int i35;
        char cCharAt12;
        int i36;
        char cCharAt13;
        boolean z10 = c1564i1.j() == 2;
        String strB = c1564i1.b();
        int length = strB.length();
        char c10 = 55296;
        if (strB.charAt(0) >= 55296) {
            int i37 = 1;
            while (true) {
                i10 = i37 + 1;
                if (strB.charAt(i37) < 55296) {
                    break;
                }
                i37 = i10;
            }
        } else {
            i10 = 1;
        }
        int i38 = i10 + 1;
        int iCharAt5 = strB.charAt(i10);
        if (iCharAt5 >= 55296) {
            int i39 = iCharAt5 & 8191;
            int i40 = 13;
            while (true) {
                i36 = i38 + 1;
                cCharAt13 = strB.charAt(i38);
                if (cCharAt13 < 55296) {
                    break;
                }
                i39 |= (cCharAt13 & 8191) << i40;
                i40 += 13;
                i38 = i36;
            }
            iCharAt5 = i39 | (cCharAt13 << i40);
            i38 = i36;
        }
        if (iCharAt5 == 0) {
            iCharAt = 0;
            iCharAt2 = 0;
            iCharAt3 = 0;
            i12 = 0;
            iCharAt4 = 0;
            i11 = 0;
            iArr = f21189o;
            i13 = 0;
        } else {
            int i41 = i38 + 1;
            int iCharAt6 = strB.charAt(i38);
            if (iCharAt6 >= 55296) {
                int i42 = iCharAt6 & 8191;
                int i43 = 13;
                while (true) {
                    i21 = i41 + 1;
                    cCharAt8 = strB.charAt(i41);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i42 |= (cCharAt8 & 8191) << i43;
                    i43 += 13;
                    i41 = i21;
                }
                iCharAt6 = i42 | (cCharAt8 << i43);
                i41 = i21;
            }
            int i44 = i41 + 1;
            int iCharAt7 = strB.charAt(i41);
            if (iCharAt7 >= 55296) {
                int i45 = iCharAt7 & 8191;
                int i46 = 13;
                while (true) {
                    i20 = i44 + 1;
                    cCharAt7 = strB.charAt(i44);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i45 |= (cCharAt7 & 8191) << i46;
                    i46 += 13;
                    i44 = i20;
                }
                iCharAt7 = i45 | (cCharAt7 << i46);
                i44 = i20;
            }
            int i47 = i44 + 1;
            iCharAt = strB.charAt(i44);
            if (iCharAt >= 55296) {
                int i48 = iCharAt & 8191;
                int i49 = 13;
                while (true) {
                    i19 = i47 + 1;
                    cCharAt6 = strB.charAt(i47);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i48 |= (cCharAt6 & 8191) << i49;
                    i49 += 13;
                    i47 = i19;
                }
                iCharAt = i48 | (cCharAt6 << i49);
                i47 = i19;
            }
            int i50 = i47 + 1;
            iCharAt2 = strB.charAt(i47);
            if (iCharAt2 >= 55296) {
                int i51 = iCharAt2 & 8191;
                int i52 = 13;
                while (true) {
                    i18 = i50 + 1;
                    cCharAt5 = strB.charAt(i50);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i51 |= (cCharAt5 & 8191) << i52;
                    i52 += 13;
                    i50 = i18;
                }
                iCharAt2 = i51 | (cCharAt5 << i52);
                i50 = i18;
            }
            int i53 = i50 + 1;
            iCharAt3 = strB.charAt(i50);
            if (iCharAt3 >= 55296) {
                int i54 = iCharAt3 & 8191;
                int i55 = 13;
                while (true) {
                    i17 = i53 + 1;
                    cCharAt4 = strB.charAt(i53);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i54 |= (cCharAt4 & 8191) << i55;
                    i55 += 13;
                    i53 = i17;
                }
                iCharAt3 = i54 | (cCharAt4 << i55);
                i53 = i17;
            }
            int i56 = i53 + 1;
            int iCharAt8 = strB.charAt(i53);
            if (iCharAt8 >= 55296) {
                int i57 = iCharAt8 & 8191;
                int i58 = 13;
                while (true) {
                    i16 = i56 + 1;
                    cCharAt3 = strB.charAt(i56);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i57 |= (cCharAt3 & 8191) << i58;
                    i58 += 13;
                    i56 = i16;
                }
                iCharAt8 = i57 | (cCharAt3 << i58);
                i56 = i16;
            }
            int i59 = i56 + 1;
            int iCharAt9 = strB.charAt(i56);
            if (iCharAt9 >= 55296) {
                int i60 = iCharAt9 & 8191;
                int i61 = 13;
                while (true) {
                    i15 = i59 + 1;
                    cCharAt2 = strB.charAt(i59);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i60 |= (cCharAt2 & 8191) << i61;
                    i61 += 13;
                    i59 = i15;
                }
                iCharAt9 = i60 | (cCharAt2 << i61);
                i59 = i15;
            }
            int i62 = i59 + 1;
            iCharAt4 = strB.charAt(i59);
            if (iCharAt4 >= 55296) {
                int i63 = iCharAt4 & 8191;
                int i64 = 13;
                while (true) {
                    i14 = i62 + 1;
                    cCharAt = strB.charAt(i62);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i63 |= (cCharAt & 8191) << i64;
                    i64 += 13;
                    i62 = i14;
                }
                iCharAt4 = i63 | (cCharAt << i64);
                i62 = i14;
            }
            int[] iArr2 = new int[iCharAt4 + iCharAt8 + iCharAt9];
            i11 = iCharAt6 + iCharAt6 + iCharAt7;
            i12 = iCharAt8;
            iArr = iArr2;
            i13 = iCharAt6;
            i38 = i62;
        }
        Unsafe unsafe = f21190p;
        Object[] objArrC = c1564i1.c();
        Class<?> cls = c1564i1.a().getClass();
        int[] iArr3 = new int[iCharAt3 * 3];
        Object[] objArr = new Object[iCharAt3 + iCharAt3];
        int i65 = i12 + iCharAt4;
        int i66 = i65;
        int i67 = iCharAt4;
        int i68 = 0;
        int i69 = 0;
        while (i38 < length) {
            int i70 = i38 + 1;
            int iCharAt10 = strB.charAt(i38);
            if (iCharAt10 >= c10) {
                int i71 = iCharAt10 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i35 = i72 + 1;
                    cCharAt12 = strB.charAt(i72);
                    if (cCharAt12 < c10) {
                        break;
                    }
                    i71 |= (cCharAt12 & 8191) << i73;
                    i73 += 13;
                    i72 = i35;
                }
                iCharAt10 = i71 | (cCharAt12 << i73);
                i22 = i35;
            } else {
                i22 = i70;
            }
            int i74 = i22 + 1;
            int iCharAt11 = strB.charAt(i22);
            if (iCharAt11 >= c10) {
                int i75 = iCharAt11 & 8191;
                int i76 = i74;
                int i77 = 13;
                while (true) {
                    i34 = i76 + 1;
                    cCharAt11 = strB.charAt(i76);
                    i23 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i75 |= (cCharAt11 & 8191) << i77;
                    i77 += 13;
                    i76 = i34;
                    length = i23;
                }
                iCharAt11 = i75 | (cCharAt11 << i77);
                i24 = i34;
            } else {
                i23 = length;
                i24 = i74;
            }
            int i78 = iCharAt11 & SetSpanOperation.SPAN_MAX_PRIORITY;
            int[] iArr4 = iArr3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i69] = i68;
                i69++;
            }
            if (i78 >= 51) {
                int i79 = i24 + 1;
                int iCharAt12 = strB.charAt(i24);
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i32 = i81 + 1;
                        cCharAt10 = strB.charAt(i81);
                        i33 = i80;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i80 = i33 | ((cCharAt10 & 8191) << i82);
                        i82 += 13;
                        i81 = i32;
                    }
                    iCharAt12 = i33 | (cCharAt10 << i82);
                    i28 = i32;
                } else {
                    i28 = i79;
                }
                int i83 = iCharAt12;
                int i84 = i78 - 51;
                int i85 = i28;
                if (i84 == 9 || i84 == 17) {
                    int i86 = i68 / 3;
                    i29 = i11 + 1;
                    objArr[i86 + i86 + 1] = objArrC[i11];
                } else {
                    if (i84 == 12 && !z10) {
                        int i87 = i68 / 3;
                        i29 = i11 + 1;
                        objArr[i87 + i87 + 1] = objArrC[i11];
                    }
                    i30 = i83 + i83;
                    obj = objArrC[i30];
                    if (obj instanceof Field) {
                        fieldA2 = (Field) obj;
                    } else {
                        fieldA2 = a(cls, (String) obj);
                        objArrC[i30] = fieldA2;
                    }
                    int iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldA2);
                    i31 = i30 + 1;
                    obj2 = objArrC[i31];
                    if (obj2 instanceof Field) {
                        fieldA3 = (Field) obj2;
                    } else {
                        fieldA3 = a(cls, (String) obj2);
                        objArrC[i31] = fieldA3;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA3);
                    i26 = iObjectFieldOffset2;
                    strB = strB;
                    i38 = i85;
                    i25 = 0;
                }
                i11 = i29;
                i30 = i83 + i83;
                obj = objArrC[i30];
                if (obj instanceof Field) {
                    fieldA2 = (Field) obj;
                } else {
                    fieldA2 = a(cls, (String) obj);
                    objArrC[i30] = fieldA2;
                }
                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldA2);
                i31 = i30 + 1;
                obj2 = objArrC[i31];
                if (obj2 instanceof Field) {
                    fieldA3 = (Field) obj2;
                } else {
                    fieldA3 = a(cls, (String) obj2);
                    objArrC[i31] = fieldA3;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA3);
                i26 = iObjectFieldOffset3;
                strB = strB;
                i38 = i85;
                i25 = 0;
            } else {
                int i88 = i11 + 1;
                Field fieldA4 = a(cls, (String) objArrC[i11]);
                if (i78 == 9 || i78 == 17) {
                    int i89 = i68 / 3;
                    objArr[i89 + i89 + 1] = fieldA4.getType();
                } else {
                    if (i78 == 27 || i78 == 49) {
                        int i90 = i68 / 3;
                        i11 += 2;
                        objArr[i90 + i90 + 1] = objArrC[i88];
                    } else if (i78 == 12 || i78 == 30 || i78 == 44) {
                        if (!z10) {
                            int i91 = i68 / 3;
                            i11 += 2;
                            objArr[i91 + i91 + 1] = objArrC[i88];
                        }
                    } else if (i78 == 50) {
                        int i92 = i67 + 1;
                        iArr[i67] = i68;
                        int i93 = i68 / 3;
                        int i94 = i93 + i93;
                        int i95 = i11 + 2;
                        objArr[i94] = objArrC[i88];
                        if ((iCharAt11 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0) {
                            objArr[i94 + 1] = objArrC[i95];
                            i11 += 3;
                        } else {
                            i11 = i95;
                        }
                        i67 = i92;
                    }
                    int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldA4);
                    iObjectFieldOffset = 1048575;
                    if ((iCharAt11 & 4096) == 4096 || i78 > 17) {
                        i38 = i24;
                        i25 = 0;
                    } else {
                        int i96 = i24 + 1;
                        int iCharAt13 = strB.charAt(i24);
                        if (iCharAt13 >= 55296) {
                            int i97 = iCharAt13 & 8191;
                            int i98 = 13;
                            while (true) {
                                i27 = i96 + 1;
                                cCharAt9 = strB.charAt(i96);
                                if (cCharAt9 < 55296) {
                                    break;
                                }
                                i97 |= (cCharAt9 & 8191) << i98;
                                i98 += 13;
                                i96 = i27;
                            }
                            iCharAt13 = i97 | (cCharAt9 << i98);
                        } else {
                            i27 = i96;
                        }
                        int i99 = i13 + i13 + (iCharAt13 / 32);
                        Object obj3 = objArrC[i99];
                        if (obj3 instanceof Field) {
                            fieldA = (Field) obj3;
                        } else {
                            fieldA = a(cls, (String) obj3);
                            objArrC[i99] = fieldA;
                        }
                        i25 = iCharAt13 % 32;
                        int i100 = i27;
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldA);
                        i38 = i100;
                    }
                    if (i78 < 18 && i78 <= 49) {
                        iArr[i66] = iObjectFieldOffset4;
                        i66++;
                    }
                    i26 = iObjectFieldOffset4;
                }
                i11 = i88;
                int iObjectFieldOffset5 = (int) unsafe.objectFieldOffset(fieldA4);
                iObjectFieldOffset = 1048575;
                if ((iCharAt11 & 4096) == 4096) {
                    i38 = i24;
                    i25 = 0;
                } else {
                    i38 = i24;
                    i25 = 0;
                }
                if (i78 < 18) {
                }
                i26 = iObjectFieldOffset5;
            }
            int i101 = i68 + 1;
            iArr4[i68] = iCharAt10;
            int i102 = i68 + 2;
            int i103 = i25;
            iArr4[i101] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i78 << 20) | i26;
            i68 += 3;
            iArr4[i102] = (i103 << 20) | iObjectFieldOffset;
            iArr3 = iArr4;
            length = i23;
            strB = strB;
            c10 = 55296;
        }
        return new C1543b1(iArr3, objArr, iCharAt, iCharAt2, c1564i1.a(), z10, false, iArr, iCharAt4, i65, c1552e1, o10, abstractC1582o1, abstractC1600v0, t10, null);
    }

    private static int v(Object obj, long j10) {
        return ((Integer) z1.f(obj, j10)).intValue();
    }

    private final int w(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, C1548d0 c1548d0) {
        Unsafe unsafe = f21190p;
        Object objJ = J(i12);
        Object object = unsafe.getObject(obj, j10);
        if (!((S0) object).f()) {
            S0 s0B = S0.a().b();
            T0.a(s0B, object);
            unsafe.putObject(obj, j10, s0B);
        }
        android.support.v4.media.session.b.a(objJ);
        throw null;
    }

    private final int x(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C1548d0 c1548d0) throws G0 {
        Object object;
        Unsafe unsafe = f21190p;
        long j11 = this.f21191a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(AbstractC1551e0.n(bArr, i10))));
                unsafe.putInt(obj, j11, i13);
                return i10 + 8;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(AbstractC1551e0.b(bArr, i10))));
                unsafe.putInt(obj, j11, i13);
                return i10 + 4;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int iM = AbstractC1551e0.m(bArr, i10, c1548d0);
                unsafe.putObject(obj, j10, Long.valueOf(c1548d0.f21208b));
                unsafe.putInt(obj, j11, i13);
                return iM;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int iJ = AbstractC1551e0.j(bArr, i10, c1548d0);
                unsafe.putObject(obj, j10, Integer.valueOf(c1548d0.f21207a));
                unsafe.putInt(obj, j11, i13);
                return iJ;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(AbstractC1551e0.n(bArr, i10)));
                unsafe.putInt(obj, j11, i13);
                return i10 + 8;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(AbstractC1551e0.b(bArr, i10)));
                unsafe.putInt(obj, j11, i13);
                return i10 + 4;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int iM2 = AbstractC1551e0.m(bArr, i10, c1548d0);
                unsafe.putObject(obj, j10, Boolean.valueOf(c1548d0.f21208b != 0));
                unsafe.putInt(obj, j11, i13);
                return iM2;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int iJ2 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i18 = c1548d0.f21207a;
                if (i18 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !D1.d(bArr, iJ2, iJ2 + i18)) {
                        throw G0.b();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, iJ2, i18, E0.f21106b));
                    iJ2 += i18;
                }
                unsafe.putInt(obj, j11, i13);
                return iJ2;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int iD = AbstractC1551e0.d(I(i17), bArr, i10, i11, c1548d0);
                object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                if (object == null) {
                    unsafe.putObject(obj, j10, c1548d0.f21209c);
                } else {
                    unsafe.putObject(obj, j10, E0.g(object, c1548d0.f21209c));
                }
                unsafe.putInt(obj, j11, i13);
                return iD;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int iA = AbstractC1551e0.a(bArr, i10, c1548d0);
                unsafe.putObject(obj, j10, c1548d0.f21209c);
                unsafe.putInt(obj, j11, i13);
                return iA;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int iJ3 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i19 = c1548d0.f21207a;
                H(i17);
                unsafe.putObject(obj, j10, Integer.valueOf(i19));
                unsafe.putInt(obj, j11, i13);
                return iJ3;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int iJ4 = AbstractC1551e0.j(bArr, i10, c1548d0);
                unsafe.putObject(obj, j10, Integer.valueOf(AbstractC1595t0.a(c1548d0.f21207a)));
                unsafe.putInt(obj, j11, i13);
                return iJ4;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int iM3 = AbstractC1551e0.m(bArr, i10, c1548d0);
                unsafe.putObject(obj, j10, Long.valueOf(AbstractC1595t0.b(c1548d0.f21208b)));
                unsafe.putInt(obj, j11, i13);
                return iM3;
            case 68:
                if (i14 == 3) {
                    int iC = AbstractC1551e0.c(I(i17), bArr, i10, i11, (i12 & (-8)) | 4, c1548d0);
                    object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j10, c1548d0.f21209c);
                    } else {
                        unsafe.putObject(obj, j10, E0.g(object, c1548d0.f21209c));
                    }
                    unsafe.putInt(obj, j11, i13);
                    return iC;
                }
                break;
        }
        return i10;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 8241. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private final int y(java.lang.Object r28, byte[] r29, int r30, int r31, com.google.android.gms.internal.auth.C1548d0 r32) throws com.google.android.gms.internal.auth.G0 {
        /*
            Method dump skipped, instruction units count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C1543b1.y(java.lang.Object, byte[], int, int, com.google.android.gms.internal.auth.d0):int");
    }

    private final int z(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, C1548d0 c1548d0) throws G0 {
        int iL;
        Unsafe unsafe = f21190p;
        D0 d0A = (D0) unsafe.getObject(obj, j11);
        if (!d0A.j()) {
            int size = d0A.size();
            d0A = d0A.a(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j11, d0A);
        }
        D0 d10 = d0A;
        switch (i16) {
            case 18:
            case 35:
                if (i14 != 2) {
                    if (i14 == 1) {
                        android.support.v4.media.session.b.a(d10);
                        Double.longBitsToDouble(AbstractC1551e0.n(bArr, i10));
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i17 = c1548d0.f21207a + iJ;
                if (iJ < i17) {
                    Double.longBitsToDouble(AbstractC1551e0.n(bArr, iJ));
                    throw null;
                }
                if (iJ == i17) {
                    return iJ;
                }
                throw G0.f();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
            case 36:
                if (i14 != 2) {
                    if (i14 == 5) {
                        android.support.v4.media.session.b.a(d10);
                        Float.intBitsToFloat(AbstractC1551e0.b(bArr, i10));
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ2 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i18 = c1548d0.f21207a + iJ2;
                if (iJ2 < i18) {
                    Float.intBitsToFloat(AbstractC1551e0.b(bArr, iJ2));
                    throw null;
                }
                if (iJ2 == i18) {
                    return iJ2;
                }
                throw G0.f();
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 != 2) {
                    if (i14 == 0) {
                        android.support.v4.media.session.b.a(d10);
                        AbstractC1551e0.m(bArr, i10, c1548d0);
                        long j12 = c1548d0.f21208b;
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ3 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i19 = c1548d0.f21207a + iJ3;
                if (iJ3 < i19) {
                    AbstractC1551e0.m(bArr, iJ3, c1548d0);
                    throw null;
                }
                if (iJ3 == i19) {
                    return iJ3;
                }
                throw G0.f();
            case 22:
            case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
            case 39:
            case 43:
                if (i14 == 2) {
                    return AbstractC1551e0.f(bArr, i10, d10, c1548d0);
                }
                if (i14 == 0) {
                    return AbstractC1551e0.l(i12, bArr, i10, i11, d10, c1548d0);
                }
                return i10;
            case 23:
            case com.amazon.c.a.a.c.f18035h /* 32 */:
            case 40:
            case 46:
                if (i14 != 2) {
                    if (i14 == 1) {
                        android.support.v4.media.session.b.a(d10);
                        AbstractC1551e0.n(bArr, i10);
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ4 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i20 = c1548d0.f21207a + iJ4;
                if (iJ4 < i20) {
                    AbstractC1551e0.n(bArr, iJ4);
                    throw null;
                }
                if (iJ4 == i20) {
                    return iJ4;
                }
                throw G0.f();
            case 24:
            case 31:
            case 41:
            case 45:
                if (i14 != 2) {
                    if (i14 == 5) {
                        android.support.v4.media.session.b.a(d10);
                        AbstractC1551e0.b(bArr, i10);
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ5 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i21 = c1548d0.f21207a + iJ5;
                if (iJ5 < i21) {
                    AbstractC1551e0.b(bArr, iJ5);
                    throw null;
                }
                if (iJ5 == i21) {
                    return iJ5;
                }
                throw G0.f();
            case 25:
            case 42:
                if (i14 != 2) {
                    if (i14 == 0) {
                        android.support.v4.media.session.b.a(d10);
                        AbstractC1551e0.m(bArr, i10, c1548d0);
                        long j13 = c1548d0.f21208b;
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ6 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i22 = c1548d0.f21207a + iJ6;
                if (iJ6 < i22) {
                    AbstractC1551e0.m(bArr, iJ6, c1548d0);
                    throw null;
                }
                if (iJ6 == i22) {
                    return iJ6;
                }
                throw G0.f();
            case 26:
                if (i14 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int iJ7 = AbstractC1551e0.j(bArr, i10, c1548d0);
                        int i23 = c1548d0.f21207a;
                        if (i23 < 0) {
                            throw G0.c();
                        }
                        if (i23 == 0) {
                            d10.add("");
                        } else {
                            d10.add(new String(bArr, iJ7, i23, E0.f21106b));
                            iJ7 += i23;
                        }
                        while (iJ7 < i11) {
                            int iJ8 = AbstractC1551e0.j(bArr, iJ7, c1548d0);
                            if (i12 != c1548d0.f21207a) {
                                return iJ7;
                            }
                            iJ7 = AbstractC1551e0.j(bArr, iJ8, c1548d0);
                            int i24 = c1548d0.f21207a;
                            if (i24 < 0) {
                                throw G0.c();
                            }
                            if (i24 == 0) {
                                d10.add("");
                            } else {
                                d10.add(new String(bArr, iJ7, i24, E0.f21106b));
                                iJ7 += i24;
                            }
                        }
                        return iJ7;
                    }
                    int iJ9 = AbstractC1551e0.j(bArr, i10, c1548d0);
                    int i25 = c1548d0.f21207a;
                    if (i25 < 0) {
                        throw G0.c();
                    }
                    if (i25 == 0) {
                        d10.add("");
                    } else {
                        int i26 = iJ9 + i25;
                        if (!D1.d(bArr, iJ9, i26)) {
                            throw G0.b();
                        }
                        d10.add(new String(bArr, iJ9, i25, E0.f21106b));
                        iJ9 = i26;
                    }
                    while (iJ9 < i11) {
                        int iJ10 = AbstractC1551e0.j(bArr, iJ9, c1548d0);
                        if (i12 != c1548d0.f21207a) {
                            return iJ9;
                        }
                        iJ9 = AbstractC1551e0.j(bArr, iJ10, c1548d0);
                        int i27 = c1548d0.f21207a;
                        if (i27 < 0) {
                            throw G0.c();
                        }
                        if (i27 == 0) {
                            d10.add("");
                        } else {
                            int i28 = iJ9 + i27;
                            if (!D1.d(bArr, iJ9, i28)) {
                                throw G0.b();
                            }
                            d10.add(new String(bArr, iJ9, i27, E0.f21106b));
                            iJ9 = i28;
                        }
                    }
                    return iJ9;
                }
                return i10;
            case 27:
                if (i14 == 2) {
                    return AbstractC1551e0.e(I(i15), i12, bArr, i10, i11, d10, c1548d0);
                }
                return i10;
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                if (i14 == 2) {
                    int iJ11 = AbstractC1551e0.j(bArr, i10, c1548d0);
                    int i29 = c1548d0.f21207a;
                    if (i29 < 0) {
                        throw G0.c();
                    }
                    if (i29 > bArr.length - iJ11) {
                        throw G0.f();
                    }
                    if (i29 == 0) {
                        d10.add(AbstractC1584p0.f21319b);
                    } else {
                        d10.add(AbstractC1584p0.n(bArr, iJ11, i29));
                        iJ11 += i29;
                    }
                    while (iJ11 < i11) {
                        int iJ12 = AbstractC1551e0.j(bArr, iJ11, c1548d0);
                        if (i12 != c1548d0.f21207a) {
                            return iJ11;
                        }
                        iJ11 = AbstractC1551e0.j(bArr, iJ12, c1548d0);
                        int i30 = c1548d0.f21207a;
                        if (i30 < 0) {
                            throw G0.c();
                        }
                        if (i30 > bArr.length - iJ11) {
                            throw G0.f();
                        }
                        if (i30 == 0) {
                            d10.add(AbstractC1584p0.f21319b);
                        } else {
                            d10.add(AbstractC1584p0.n(bArr, iJ11, i30));
                            iJ11 += i30;
                        }
                    }
                    return iJ11;
                }
                return i10;
            case 30:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        iL = AbstractC1551e0.l(i12, bArr, i10, i11, d10, c1548d0);
                    }
                    return i10;
                }
                iL = AbstractC1551e0.f(bArr, i10, d10, c1548d0);
                B0 b10 = (B0) obj;
                C1585p1 c1585p1 = b10.zzc;
                if (c1585p1 == C1585p1.a()) {
                    c1585p1 = null;
                }
                H(i15);
                Object objD = AbstractC1573l1.d(i13, d10, null, c1585p1, this.f21201k);
                if (objD == null) {
                    return iL;
                }
                b10.zzc = (C1585p1) objD;
                return iL;
            case 33:
            case 47:
                if (i14 != 2) {
                    if (i14 == 0) {
                        android.support.v4.media.session.b.a(d10);
                        AbstractC1551e0.j(bArr, i10, c1548d0);
                        AbstractC1595t0.a(c1548d0.f21207a);
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ13 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i31 = c1548d0.f21207a + iJ13;
                if (iJ13 >= i31) {
                    if (iJ13 == i31) {
                        return iJ13;
                    }
                    throw G0.f();
                }
                AbstractC1551e0.j(bArr, iJ13, c1548d0);
                AbstractC1595t0.a(c1548d0.f21207a);
                throw null;
            case 34:
            case 48:
                if (i14 != 2) {
                    if (i14 == 0) {
                        android.support.v4.media.session.b.a(d10);
                        AbstractC1551e0.m(bArr, i10, c1548d0);
                        AbstractC1595t0.b(c1548d0.f21208b);
                        throw null;
                    }
                    return i10;
                }
                android.support.v4.media.session.b.a(d10);
                int iJ14 = AbstractC1551e0.j(bArr, i10, c1548d0);
                int i32 = c1548d0.f21207a + iJ14;
                if (iJ14 >= i32) {
                    if (iJ14 == i32) {
                        return iJ14;
                    }
                    throw G0.f();
                }
                AbstractC1551e0.m(bArr, iJ14, c1548d0);
                AbstractC1595t0.b(c1548d0.f21208b);
                throw null;
            default:
                if (i14 == 3) {
                    InterfaceC1567j1 interfaceC1567j1I = I(i15);
                    int i33 = (i12 & (-8)) | 4;
                    int iC = AbstractC1551e0.c(interfaceC1567j1I, bArr, i10, i11, i33, c1548d0);
                    int i34 = i33;
                    C1548d0 c1548d1 = c1548d0;
                    d10.add(c1548d1.f21209c);
                    while (iC < i11) {
                        int iJ15 = AbstractC1551e0.j(bArr, iC, c1548d1);
                        if (i12 != c1548d1.f21207a) {
                            return iC;
                        }
                        int i35 = i34;
                        C1548d0 c1548d2 = c1548d1;
                        iC = AbstractC1551e0.c(interfaceC1567j1I, bArr, iJ15, i11, i35, c1548d2);
                        d10.add(c1548d2.f21209c);
                        i34 = i35;
                        c1548d1 = c1548d2;
                    }
                    return iC;
                }
                return i10;
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final int b(Object obj) {
        int i10;
        int iC;
        int length = this.f21191a.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iF = F(i12);
            int i13 = this.f21191a[i12];
            long j10 = 1048575 & iF;
            int iHashCode = 37;
            switch (E(iF)) {
                case 0:
                    i10 = i11 * 53;
                    iC = E0.c(Double.doubleToLongBits(z1.a(obj, j10)));
                    i11 = i10 + iC;
                    break;
                case 1:
                    i10 = i11 * 53;
                    iC = Float.floatToIntBits(z1.b(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 2:
                    i10 = i11 * 53;
                    iC = E0.c(z1.d(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 3:
                    i10 = i11 * 53;
                    iC = E0.c(z1.d(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 4:
                    i10 = i11 * 53;
                    iC = z1.c(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 5:
                    i10 = i11 * 53;
                    iC = E0.c(z1.d(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 6:
                    i10 = i11 * 53;
                    iC = z1.c(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 7:
                    i10 = i11 * 53;
                    iC = E0.a(z1.t(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 8:
                    i10 = i11 * 53;
                    iC = ((String) z1.f(obj, j10)).hashCode();
                    i11 = i10 + iC;
                    break;
                case Spacing.BLOCK /* 9 */:
                    Object objF = z1.f(obj, j10);
                    if (objF != null) {
                        iHashCode = objF.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    i10 = i11 * 53;
                    iC = z1.f(obj, j10).hashCode();
                    i11 = i10 + iC;
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    i10 = i11 * 53;
                    iC = z1.c(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 12:
                    i10 = i11 * 53;
                    iC = z1.c(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 13:
                    i10 = i11 * 53;
                    iC = z1.c(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 14:
                    i10 = i11 * 53;
                    iC = E0.c(z1.d(obj, j10));
                    i11 = i10 + iC;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    i10 = i11 * 53;
                    iC = z1.c(obj, j10);
                    i11 = i10 + iC;
                    break;
                case 16:
                    i10 = i11 * 53;
                    iC = E0.c(z1.d(obj, j10));
                    i11 = i10 + iC;
                    break;
                case 17:
                    Object objF2 = z1.f(obj, j10);
                    if (objF2 != null) {
                        iHashCode = objF2.hashCode();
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
                    iC = z1.f(obj, j10).hashCode();
                    i11 = i10 + iC;
                    break;
                case 50:
                    i10 = i11 * 53;
                    iC = z1.f(obj, j10).hashCode();
                    i11 = i10 + iC;
                    break;
                case 51:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = E0.c(Double.doubleToLongBits(((Double) z1.f(obj, j10)).doubleValue()));
                        i11 = i10 + iC;
                    }
                    break;
                case 52:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = Float.floatToIntBits(((Float) z1.f(obj, j10)).floatValue());
                        i11 = i10 + iC;
                    }
                    break;
                case 53:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = E0.c(G(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 54:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = E0.c(G(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 55:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = v(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 56:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = E0.c(G(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 57:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = v(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 58:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = E0.a(((Boolean) z1.f(obj, j10)).booleanValue());
                        i11 = i10 + iC;
                    }
                    break;
                case 59:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = ((String) z1.f(obj, j10)).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
                case 60:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = z1.f(obj, j10).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
                case 61:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = z1.f(obj, j10).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
                case 62:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = v(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 63:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = v(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 64:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = v(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 65:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = E0.c(G(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 66:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = v(obj, j10);
                        i11 = i10 + iC;
                    }
                    break;
                case 67:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = E0.c(G(obj, j10));
                        i11 = i10 + iC;
                    }
                    break;
                case 68:
                    if (q(obj, i13, i12)) {
                        i10 = i11 * 53;
                        iC = z1.f(obj, j10).hashCode();
                        i11 = i10 + iC;
                    }
                    break;
            }
        }
        return (i11 * 53) + this.f21201k.a(obj).hashCode();
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final void c(Object obj) {
        int i10;
        int i11 = this.f21198h;
        while (true) {
            i10 = this.f21199i;
            if (i11 >= i10) {
                break;
            }
            long jF = F(this.f21197g[i11]) & 1048575;
            Object objF = z1.f(obj, jF);
            if (objF != null) {
                ((S0) objF).c();
                z1.p(obj, jF, objF);
            }
            i11++;
        }
        int length = this.f21197g.length;
        while (i10 < length) {
            this.f21200j.a(obj, this.f21197g[i10]);
            i10++;
        }
        this.f21201k.e(obj);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final boolean d(Object obj, Object obj2) {
        boolean zH;
        int length = this.f21191a.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int iF = F(i10);
            long j10 = iF & 1048575;
            switch (E(iF)) {
                case 0:
                    if (!m(obj, obj2, i10) || Double.doubleToLongBits(z1.a(obj, j10)) != Double.doubleToLongBits(z1.a(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!m(obj, obj2, i10) || Float.floatToIntBits(z1.b(obj, j10)) != Float.floatToIntBits(z1.b(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!m(obj, obj2, i10) || z1.d(obj, j10) != z1.d(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!m(obj, obj2, i10) || z1.d(obj, j10) != z1.d(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!m(obj, obj2, i10) || z1.c(obj, j10) != z1.c(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!m(obj, obj2, i10) || z1.d(obj, j10) != z1.d(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!m(obj, obj2, i10) || z1.c(obj, j10) != z1.c(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!m(obj, obj2, i10) || z1.t(obj, j10) != z1.t(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!m(obj, obj2, i10) || !AbstractC1573l1.h(z1.f(obj, j10), z1.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Spacing.BLOCK /* 9 */:
                    if (!m(obj, obj2, i10) || !AbstractC1573l1.h(z1.f(obj, j10), z1.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (!m(obj, obj2, i10) || !AbstractC1573l1.h(z1.f(obj, j10), z1.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (!m(obj, obj2, i10) || z1.c(obj, j10) != z1.c(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!m(obj, obj2, i10) || z1.c(obj, j10) != z1.c(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!m(obj, obj2, i10) || z1.c(obj, j10) != z1.c(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!m(obj, obj2, i10) || z1.d(obj, j10) != z1.d(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (!m(obj, obj2, i10) || z1.c(obj, j10) != z1.c(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!m(obj, obj2, i10) || z1.d(obj, j10) != z1.d(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!m(obj, obj2, i10) || !AbstractC1573l1.h(z1.f(obj, j10), z1.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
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
                    zH = AbstractC1573l1.h(z1.f(obj, j10), z1.f(obj2, j10));
                    break;
                case 50:
                    zH = AbstractC1573l1.h(z1.f(obj, j10), z1.f(obj2, j10));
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
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jC = C(i10) & 1048575;
                    if (z1.c(obj, jC) != z1.c(obj2, jC) || !AbstractC1573l1.h(z1.f(obj, j10), z1.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zH) {
                return false;
            }
        }
        return this.f21201k.a(obj).equals(this.f21201k.a(obj2));
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final void e(Object obj, byte[] bArr, int i10, int i11, C1548d0 c1548d0) throws G0 {
        if (this.f21196f) {
            y(obj, bArr, i10, i11, c1548d0);
        } else {
            r(obj, bArr, i10, i11, 0, c1548d0);
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final void f(Object obj, Object obj2) {
        obj2.getClass();
        for (int i10 = 0; i10 < this.f21191a.length; i10 += 3) {
            int iF = F(i10);
            long j10 = 1048575 & iF;
            int i11 = this.f21191a[i10];
            switch (E(iF)) {
                case 0:
                    if (n(obj2, i10)) {
                        z1.l(obj, j10, z1.a(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 1:
                    if (n(obj2, i10)) {
                        z1.m(obj, j10, z1.b(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 2:
                    if (n(obj2, i10)) {
                        z1.o(obj, j10, z1.d(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 3:
                    if (n(obj2, i10)) {
                        z1.o(obj, j10, z1.d(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 4:
                    if (n(obj2, i10)) {
                        z1.n(obj, j10, z1.c(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 5:
                    if (n(obj2, i10)) {
                        z1.o(obj, j10, z1.d(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 6:
                    if (n(obj2, i10)) {
                        z1.n(obj, j10, z1.c(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 7:
                    if (n(obj2, i10)) {
                        z1.k(obj, j10, z1.t(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 8:
                    if (n(obj2, i10)) {
                        z1.p(obj, j10, z1.f(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    h(obj, obj2, i10);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (n(obj2, i10)) {
                        z1.p(obj, j10, z1.f(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (n(obj2, i10)) {
                        z1.n(obj, j10, z1.c(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 12:
                    if (n(obj2, i10)) {
                        z1.n(obj, j10, z1.c(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 13:
                    if (n(obj2, i10)) {
                        z1.n(obj, j10, z1.c(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 14:
                    if (n(obj2, i10)) {
                        z1.o(obj, j10, z1.d(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (n(obj2, i10)) {
                        z1.n(obj, j10, z1.c(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 16:
                    if (n(obj2, i10)) {
                        z1.o(obj, j10, z1.d(obj2, j10));
                        j(obj, i10);
                    }
                    break;
                case 17:
                    h(obj, obj2, i10);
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
                    this.f21200j.b(obj, obj2, j10);
                    break;
                case 50:
                    AbstractC1573l1.i(this.f21204n, obj, obj2, j10);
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
                    if (q(obj2, i11, i10)) {
                        z1.p(obj, j10, z1.f(obj2, j10));
                        k(obj, i11, i10);
                    }
                    break;
                case 60:
                    i(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(obj2, i11, i10)) {
                        z1.p(obj, j10, z1.f(obj2, j10));
                        k(obj, i11, i10);
                    }
                    break;
                case 68:
                    i(obj, obj2, i10);
                    break;
            }
        }
        AbstractC1573l1.f(this.f21201k, obj, obj2);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b3 A[LOOP:1: B:45:0x00a2->B:50:0x00b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final boolean g(Object obj) {
        int i10;
        int i11;
        List list;
        InterfaceC1567j1 interfaceC1567j1I;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i14 < this.f21198h) {
            int i16 = this.f21197g[i14];
            int i17 = this.f21191a[i16];
            int iF = F(i16);
            int i18 = this.f21191a[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i15 = f21190p.getInt(obj, i19);
                }
                i11 = i15;
                i10 = i19;
            } else {
                i10 = i13;
                i11 = i15;
            }
            Object obj2 = obj;
            if ((268435456 & iF) != 0 && !o(obj2, i16, i10, i11, i20)) {
                return false;
            }
            int iE = E(iF);
            if (iE == 9 || iE == 17) {
                if (o(obj2, i16, i10, i11, i20) && !p(obj2, iF, I(i16))) {
                    return false;
                }
            } else if (iE == 27) {
                list = (List) z1.f(obj2, iF & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC1567j1I = I(i16);
                    for (i12 = 0; i12 < list.size(); i12++) {
                        if (!interfaceC1567j1I.g(list.get(i12))) {
                            return false;
                        }
                    }
                }
            } else if (iE == 60 || iE == 68) {
                if (q(obj2, i17, i16) && !p(obj2, iF, I(i16))) {
                    return false;
                }
            } else if (iE == 49) {
                list = (List) z1.f(obj2, iF & 1048575);
                if (list.isEmpty()) {
                    interfaceC1567j1I = I(i16);
                    while (i12 < list.size()) {
                        if (!interfaceC1567j1I.g(list.get(i12))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iE == 50 && !((S0) z1.f(obj2, iF & 1048575)).isEmpty()) {
                android.support.v4.media.session.b.a(J(i16));
                throw null;
            }
            i14++;
            obj = obj2;
            i13 = i10;
            i15 = i11;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC1567j1
    public final Object l() {
        return ((B0) this.f21195e).i(4, null, null);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 11681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int r(java.lang.Object r28, byte[] r29, int r30, int r31, int r32, com.google.android.gms.internal.auth.C1548d0 r33) throws com.google.android.gms.internal.auth.G0 {
        /*
            Method dump skipped, instruction units count: 1168
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C1543b1.r(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.auth.d0):int");
    }
}
