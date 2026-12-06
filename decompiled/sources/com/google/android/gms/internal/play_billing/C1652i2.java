package com.google.android.gms.internal.play_billing;

import com.facebook.react.uimanager.Spacing;
import com.facebook.react.uimanager.ViewDefaults;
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

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1652i2 implements InterfaceC1687p2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f21717l = new int[0];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Unsafe f21718m = C2.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f21719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f21720b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f21722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final InterfaceC1637f2 f21723e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f21724f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f21725g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f21726h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f21727i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC1716v2 f21728j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final A1 f21729k;

    private C1652i2(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC1637f2 interfaceC1637f2, boolean z10, int[] iArr2, int i12, int i13, C1662k2 c1662k2, T1 t10, AbstractC1716v2 abstractC1716v2, A1 a10, C1612a2 c1612a2) {
        this.f21719a = iArr;
        this.f21720b = objArr;
        this.f21721c = i10;
        this.f21722d = i11;
        this.f21725g = iArr2;
        this.f21726h = i12;
        this.f21727i = i13;
        this.f21728j = abstractC1716v2;
        this.f21729k = a10;
        this.f21723e = interfaceC1637f2;
    }

    /* JADX WARN: Code duplicated, block: B:126:0x026e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0274  */
    /* JADX WARN: Code duplicated, block: B:131:0x028c  */
    /* JADX WARN: Code duplicated, block: B:132:0x028f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03b0  */
    static C1652i2 A(Class cls, InterfaceC1622c2 interfaceC1622c2, C1662k2 c1662k2, T1 t10, AbstractC1716v2 abstractC1716v2, A1 a10, C1612a2 c1612a2) {
        int i10;
        int iCharAt;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr;
        int i16;
        int i17;
        char cCharAt;
        int i18;
        char cCharAt2;
        int i19;
        char cCharAt3;
        int i20;
        char cCharAt4;
        int i21;
        char cCharAt5;
        int i22;
        char cCharAt6;
        int i23;
        char cCharAt7;
        int i24;
        char cCharAt8;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        char c10;
        int iObjectFieldOffset2;
        int i28;
        int i29;
        int i30;
        Field fieldO;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        Object obj;
        Field fieldO2;
        int i36;
        Object obj2;
        Field fieldO3;
        int i37;
        char cCharAt10;
        int i38;
        char cCharAt11;
        int i39;
        char cCharAt12;
        int i40;
        char cCharAt13;
        if (!(interfaceC1622c2 instanceof C1682o2)) {
            android.support.v4.media.session.b.a(interfaceC1622c2);
            throw null;
        }
        C1682o2 c1682o2 = (C1682o2) interfaceC1622c2;
        String strB = c1682o2.b();
        int length = strB.length();
        char c11 = 55296;
        if (strB.charAt(0) >= 55296) {
            int i41 = 1;
            while (true) {
                i10 = i41 + 1;
                if (strB.charAt(i41) < 55296) {
                    break;
                }
                i41 = i10;
            }
        } else {
            i10 = 1;
        }
        int i42 = i10 + 1;
        int iCharAt2 = strB.charAt(i10);
        if (iCharAt2 >= 55296) {
            int i43 = iCharAt2 & 8191;
            int i44 = 13;
            while (true) {
                i40 = i42 + 1;
                cCharAt13 = strB.charAt(i42);
                if (cCharAt13 < 55296) {
                    break;
                }
                i43 |= (cCharAt13 & 8191) << i44;
                i44 += 13;
                i42 = i40;
            }
            iCharAt2 = i43 | (cCharAt13 << i44);
            i42 = i40;
        }
        if (iCharAt2 == 0) {
            i12 = 0;
            i15 = 0;
            iCharAt = 0;
            i11 = 0;
            i13 = 0;
            i14 = 0;
            iArr = f21717l;
            i16 = 0;
        } else {
            int i45 = i42 + 1;
            int iCharAt3 = strB.charAt(i42);
            if (iCharAt3 >= 55296) {
                int i46 = iCharAt3 & 8191;
                int i47 = 13;
                while (true) {
                    i24 = i45 + 1;
                    cCharAt8 = strB.charAt(i45);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt8 & 8191) << i47;
                    i47 += 13;
                    i45 = i24;
                }
                iCharAt3 = i46 | (cCharAt8 << i47);
                i45 = i24;
            }
            int i48 = i45 + 1;
            int iCharAt4 = strB.charAt(i45);
            if (iCharAt4 >= 55296) {
                int i49 = iCharAt4 & 8191;
                int i50 = 13;
                while (true) {
                    i23 = i48 + 1;
                    cCharAt7 = strB.charAt(i48);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt7 & 8191) << i50;
                    i50 += 13;
                    i48 = i23;
                }
                iCharAt4 = i49 | (cCharAt7 << i50);
                i48 = i23;
            }
            int i51 = i48 + 1;
            int iCharAt5 = strB.charAt(i48);
            if (iCharAt5 >= 55296) {
                int i52 = iCharAt5 & 8191;
                int i53 = 13;
                while (true) {
                    i22 = i51 + 1;
                    cCharAt6 = strB.charAt(i51);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt6 & 8191) << i53;
                    i53 += 13;
                    i51 = i22;
                }
                iCharAt5 = i52 | (cCharAt6 << i53);
                i51 = i22;
            }
            int i54 = i51 + 1;
            int iCharAt6 = strB.charAt(i51);
            if (iCharAt6 >= 55296) {
                int i55 = iCharAt6 & 8191;
                int i56 = 13;
                while (true) {
                    i21 = i54 + 1;
                    cCharAt5 = strB.charAt(i54);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt5 & 8191) << i56;
                    i56 += 13;
                    i54 = i21;
                }
                iCharAt6 = i55 | (cCharAt5 << i56);
                i54 = i21;
            }
            int i57 = i54 + 1;
            iCharAt = strB.charAt(i54);
            if (iCharAt >= 55296) {
                int i58 = iCharAt & 8191;
                int i59 = 13;
                while (true) {
                    i20 = i57 + 1;
                    cCharAt4 = strB.charAt(i57);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i58 |= (cCharAt4 & 8191) << i59;
                    i59 += 13;
                    i57 = i20;
                }
                iCharAt = i58 | (cCharAt4 << i59);
                i57 = i20;
            }
            int i60 = i57 + 1;
            int iCharAt7 = strB.charAt(i57);
            if (iCharAt7 >= 55296) {
                int i61 = iCharAt7 & 8191;
                int i62 = 13;
                while (true) {
                    i19 = i60 + 1;
                    cCharAt3 = strB.charAt(i60);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i61 |= (cCharAt3 & 8191) << i62;
                    i62 += 13;
                    i60 = i19;
                }
                iCharAt7 = i61 | (cCharAt3 << i62);
                i60 = i19;
            }
            int i63 = i60 + 1;
            int iCharAt8 = strB.charAt(i60);
            if (iCharAt8 >= 55296) {
                int i64 = iCharAt8 & 8191;
                int i65 = 13;
                while (true) {
                    i18 = i63 + 1;
                    cCharAt2 = strB.charAt(i63);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i64 |= (cCharAt2 & 8191) << i65;
                    i65 += 13;
                    i63 = i18;
                }
                iCharAt8 = i64 | (cCharAt2 << i65);
                i63 = i18;
            }
            int i66 = i63 + 1;
            int iCharAt9 = strB.charAt(i63);
            if (iCharAt9 >= 55296) {
                int i67 = iCharAt9 & 8191;
                int i68 = 13;
                while (true) {
                    i17 = i66 + 1;
                    cCharAt = strB.charAt(i66);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i67 |= (cCharAt & 8191) << i68;
                    i68 += 13;
                    i66 = i17;
                }
                iCharAt9 = i67 | (cCharAt << i68);
                i66 = i17;
            }
            int i69 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i70 = iCharAt7;
            i11 = iCharAt5;
            i12 = i70;
            i13 = iCharAt6;
            i14 = iCharAt9;
            i15 = i69;
            iArr = iArr2;
            i16 = iCharAt3;
            i42 = i66;
        }
        Unsafe unsafe = f21718m;
        Object[] objArrC = c1682o2.c();
        Class<?> cls2 = c1682o2.a().getClass();
        int i71 = i14 + i12;
        int i72 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i72];
        int i73 = i14;
        int i74 = i71;
        int i75 = 0;
        int i76 = 0;
        while (i42 < length) {
            int i77 = i42 + 1;
            int iCharAt10 = strB.charAt(i42);
            if (iCharAt10 >= c11) {
                int i78 = iCharAt10 & 8191;
                int i79 = i77;
                int i80 = 13;
                while (true) {
                    i39 = i79 + 1;
                    cCharAt12 = strB.charAt(i79);
                    if (cCharAt12 < c11) {
                        break;
                    }
                    i78 |= (cCharAt12 & 8191) << i80;
                    i80 += 13;
                    i79 = i39;
                }
                iCharAt10 = i78 | (cCharAt12 << i80);
                i25 = i39;
            } else {
                i25 = i77;
            }
            int i81 = i25 + 1;
            int iCharAt11 = strB.charAt(i25);
            if (iCharAt11 >= c11) {
                int i82 = iCharAt11 & 8191;
                int i83 = i81;
                int i84 = 13;
                while (true) {
                    i38 = i83 + 1;
                    cCharAt11 = strB.charAt(i83);
                    if (cCharAt11 < c11) {
                        break;
                    }
                    i82 |= (cCharAt11 & 8191) << i84;
                    i84 += 13;
                    i83 = i38;
                }
                iCharAt11 = i82 | (cCharAt11 << i84);
                i26 = i38;
            } else {
                i26 = i81;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            int i85 = iCharAt11 & SetSpanOperation.SPAN_MAX_PRIORITY;
            C1682o2 c1682o3 = c1682o2;
            int i86 = iCharAt11 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE;
            if (i85 >= 51) {
                int i87 = i26 + 1;
                int iCharAt12 = strB.charAt(i26);
                char c12 = 55296;
                if (iCharAt12 >= 55296) {
                    int i88 = iCharAt12 & 8191;
                    int i89 = i87;
                    int i90 = 13;
                    while (true) {
                        i37 = i89 + 1;
                        cCharAt10 = strB.charAt(i89);
                        if (cCharAt10 < c12) {
                            break;
                        }
                        i88 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i89 = i37;
                        c12 = 55296;
                    }
                    iCharAt12 = i88 | (cCharAt10 << i90);
                    i32 = i37;
                } else {
                    i32 = i87;
                }
                int i91 = i32;
                int i92 = i85 - 51;
                if (i92 == 9 || i92 == 17) {
                    i33 = i15 + 1;
                    int i93 = i76 / 3;
                    objArr[i93 + i93 + 1] = objArrC[i15];
                } else {
                    if (i92 != 12) {
                        i34 = i86;
                    } else if (c1682o3.j() == 1 || i86 != 0) {
                        i33 = i15 + 1;
                        int i94 = i76 / 3;
                        objArr[i94 + i94 + 1] = objArrC[i15];
                    } else {
                        i34 = 0;
                    }
                    i35 = iCharAt12 + iCharAt12;
                    obj = objArrC[i35];
                    int i95 = i34;
                    if (obj instanceof Field) {
                        fieldO2 = (Field) obj;
                    } else {
                        fieldO2 = O(cls2, (String) obj);
                        objArrC[i35] = fieldO2;
                    }
                    int i96 = i16;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                    i36 = i35 + 1;
                    obj2 = objArrC[i36];
                    i27 = i96;
                    if (obj2 instanceof Field) {
                        fieldO3 = (Field) obj2;
                    } else {
                        fieldO3 = O(cls2, (String) obj2);
                        objArrC[i36] = fieldO3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                    strB = strB;
                    i29 = i95;
                    i26 = i91;
                    i28 = 0;
                    c10 = 55296;
                }
                i15 = i33;
                i34 = i86;
                i35 = iCharAt12 + iCharAt12;
                obj = objArrC[i35];
                int i97 = i34;
                if (obj instanceof Field) {
                    fieldO2 = (Field) obj;
                } else {
                    fieldO2 = O(cls2, (String) obj);
                    objArrC[i35] = fieldO2;
                }
                int i98 = i16;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO2);
                i36 = i35 + 1;
                obj2 = objArrC[i36];
                i27 = i98;
                if (obj2 instanceof Field) {
                    fieldO3 = (Field) obj2;
                } else {
                    fieldO3 = O(cls2, (String) obj2);
                    objArrC[i36] = fieldO3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldO3);
                strB = strB;
                i29 = i97;
                i26 = i91;
                i28 = 0;
                c10 = 55296;
            } else {
                i27 = i16;
                int i99 = i15 + 1;
                Field fieldO4 = O(cls2, (String) objArrC[i15]);
                if (i85 == 9 || i85 == 17) {
                    int i100 = i76 / 3;
                    objArr[i100 + i100 + 1] = fieldO4.getType();
                } else {
                    if (i85 != 27) {
                        if (i85 == 49) {
                            i15 += 2;
                            i31 = 1;
                        } else if (i85 == 12 || i85 == 30 || i85 == 44) {
                            if (c1682o3.j() == 1 || i86 != 0) {
                                i15 += 2;
                                int i101 = i76 / 3;
                                objArr[i101 + i101 + 1] = objArrC[i99];
                            } else {
                                i15 = i99;
                                i86 = 0;
                            }
                        } else if (i85 == 50) {
                            int i102 = i15 + 2;
                            int i103 = i73 + 1;
                            iArr[i73] = i76;
                            int i104 = i76 / 3;
                            int i105 = i104 + i104;
                            objArr[i105] = objArrC[i99];
                            if (i86 != 0) {
                                objArr[i105 + 1] = objArrC[i102];
                                i15 += 3;
                                i73 = i103;
                            } else {
                                i15 = i102;
                                i73 = i103;
                                i86 = 0;
                            }
                        }
                        iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                        if ((iCharAt11 & 4096) != 0 || i85 > 17) {
                            c10 = 55296;
                            iObjectFieldOffset2 = 1048575;
                            i28 = 0;
                        } else {
                            int i106 = i26 + 1;
                            int iCharAt13 = strB.charAt(i26);
                            if (iCharAt13 >= 55296) {
                                int i107 = iCharAt13 & 8191;
                                int i108 = 13;
                                while (true) {
                                    i30 = i106 + 1;
                                    cCharAt9 = strB.charAt(i106);
                                    if (cCharAt9 < 55296) {
                                        break;
                                    }
                                    i107 |= (cCharAt9 & 8191) << i108;
                                    i108 += 13;
                                    i106 = i30;
                                }
                                iCharAt13 = i107 | (cCharAt9 << i108);
                            } else {
                                i30 = i106;
                            }
                            int i109 = i27 + i27 + (iCharAt13 / 32);
                            Object obj3 = objArrC[i109];
                            if (obj3 instanceof Field) {
                                fieldO = (Field) obj3;
                            } else {
                                fieldO = O(cls2, (String) obj3);
                                objArrC[i109] = fieldO;
                            }
                            int i110 = iCharAt13;
                            int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldO);
                            i28 = i110 % 32;
                            i26 = i30;
                            c10 = 55296;
                            iObjectFieldOffset2 = iObjectFieldOffset3;
                        }
                        if (i85 >= 18 && i85 <= 49) {
                            iArr[i74] = iObjectFieldOffset;
                            i74++;
                        }
                        i29 = i86;
                    } else {
                        i31 = 1;
                        i15 += 2;
                    }
                    int i111 = i76 / 3;
                    objArr[i111 + i111 + i31] = objArrC[i99];
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                    if ((iCharAt11 & 4096) != 0) {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    } else {
                        c10 = 55296;
                        iObjectFieldOffset2 = 1048575;
                        i28 = 0;
                    }
                    if (i85 >= 18) {
                        iArr[i74] = iObjectFieldOffset;
                        i74++;
                    }
                    i29 = i86;
                }
                i15 = i99;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldO4);
                if ((iCharAt11 & 4096) != 0) {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                } else {
                    c10 = 55296;
                    iObjectFieldOffset2 = 1048575;
                    i28 = 0;
                }
                if (i85 >= 18) {
                    iArr[i74] = iObjectFieldOffset;
                    i74++;
                }
                i29 = i86;
            }
            int i112 = i76 + 1;
            iArr3[i76] = iCharAt10;
            int i113 = i76 + 2;
            iArr3[i112] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i29 != 0 ? androidx.customview.widget.a.INVALID_ID : 0) | (i85 << 20) | iObjectFieldOffset;
            i76 += 3;
            iArr3[i113] = (i28 << 20) | iObjectFieldOffset2;
            i42 = i26;
            strB = strB;
            c11 = c10;
            c1682o2 = c1682o3;
            length = length;
            i16 = i27;
        }
        return new C1652i2(iArr3, objArr, i11, i13, c1682o2.a(), false, iArr, i14, i71, c1662k2, t10, abstractC1716v2, a10, c1612a2);
    }

    private static double B(Object obj, long j10) {
        return ((Double) C2.k(obj, j10)).doubleValue();
    }

    private static float C(Object obj, long j10) {
        return ((Float) C2.k(obj, j10)).floatValue();
    }

    private static int D(Object obj, long j10) {
        return ((Integer) C2.k(obj, j10)).intValue();
    }

    private final int E(int i10) {
        return this.f21719a[i10 + 2];
    }

    private final int F(int i10, int i11) {
        int[] iArr = this.f21719a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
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

    private static int G(int i10) {
        return (i10 >>> 20) & SetSpanOperation.SPAN_MAX_PRIORITY;
    }

    private final int H(int i10) {
        return this.f21719a[i10 + 1];
    }

    private static long I(Object obj, long j10) {
        return ((Long) C2.k(obj, j10)).longValue();
    }

    private final M1 J(int i10) {
        int i11 = i10 / 3;
        return (M1) this.f21720b[i11 + i11 + 1];
    }

    private final InterfaceC1687p2 K(int i10) {
        Object[] objArr = this.f21720b;
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        InterfaceC1687p2 interfaceC1687p2 = (InterfaceC1687p2) objArr[i12];
        if (interfaceC1687p2 != null) {
            return interfaceC1687p2;
        }
        InterfaceC1687p2 interfaceC1687p2B = C1672m2.a().b((Class) objArr[i12 + 1]);
        objArr[i12] = interfaceC1687p2B;
        return interfaceC1687p2B;
    }

    private final Object L(int i10) {
        int i11 = i10 / 3;
        return this.f21720b[i11 + i11];
    }

    private final Object M(Object obj, int i10) {
        InterfaceC1687p2 interfaceC1687p2K = K(i10);
        int iH = H(i10) & 1048575;
        if (!r(obj, i10)) {
            return interfaceC1687p2K.o();
        }
        Object object = f21718m.getObject(obj, iH);
        if (u(object)) {
            return object;
        }
        Object objO = interfaceC1687p2K.o();
        if (object != null) {
            interfaceC1687p2K.e(objO, object);
        }
        return objO;
    }

    private final Object N(Object obj, int i10, int i11) {
        InterfaceC1687p2 interfaceC1687p2K = K(i11);
        if (!v(obj, i10, i11)) {
            return interfaceC1687p2K.o();
        }
        Object object = f21718m.getObject(obj, H(i11) & 1048575);
        if (u(object)) {
            return object;
        }
        Object objO = interfaceC1687p2K.o();
        if (object != null) {
            interfaceC1687p2K.e(objO, object);
        }
        return objO;
    }

    private static Field O(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e10);
        }
    }

    private static void i(Object obj) {
        if (!u(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    private final void j(Object obj, Object obj2, int i10) {
        if (r(obj2, i10)) {
            int iH = H(i10) & 1048575;
            Unsafe unsafe = f21718m;
            long j10 = iH;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f21719a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC1687p2 interfaceC1687p2K = K(i10);
            if (!r(obj, i10)) {
                if (u(object)) {
                    Object objO = interfaceC1687p2K.o();
                    interfaceC1687p2K.e(objO, object);
                    unsafe.putObject(obj, j10, objO);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                l(obj, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!u(object2)) {
                Object objO2 = interfaceC1687p2K.o();
                interfaceC1687p2K.e(objO2, object2);
                unsafe.putObject(obj, j10, objO2);
                object2 = objO2;
            }
            interfaceC1687p2K.e(object2, object);
        }
    }

    private final void k(Object obj, Object obj2, int i10) {
        int[] iArr = this.f21719a;
        int i11 = iArr[i10];
        if (v(obj2, i11, i10)) {
            int iH = H(i10) & 1048575;
            Unsafe unsafe = f21718m;
            long j10 = iH;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC1687p2 interfaceC1687p2K = K(i10);
            if (!v(obj, i11, i10)) {
                if (u(object)) {
                    Object objO = interfaceC1687p2K.o();
                    interfaceC1687p2K.e(objO, object);
                    unsafe.putObject(obj, j10, objO);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                m(obj, i11, i10);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!u(object2)) {
                Object objO2 = interfaceC1687p2K.o();
                interfaceC1687p2K.e(objO2, object2);
                unsafe.putObject(obj, j10, objO2);
                object2 = objO2;
            }
            interfaceC1687p2K.e(object2, object);
        }
    }

    private final void l(Object obj, int i10) {
        int iE = E(i10);
        long j10 = 1048575 & iE;
        if (j10 == 1048575) {
            return;
        }
        C2.v(obj, j10, (1 << (iE >>> 20)) | C2.h(obj, j10));
    }

    private final void m(Object obj, int i10, int i11) {
        C2.v(obj, E(i11) & 1048575, i10);
    }

    private final void n(Object obj, int i10, Object obj2) {
        f21718m.putObject(obj, H(i10) & 1048575, obj2);
        l(obj, i10);
    }

    private final void p(Object obj, int i10, int i11, Object obj2) {
        f21718m.putObject(obj, H(i11) & 1048575, obj2);
        m(obj, i10, i11);
    }

    private final boolean q(Object obj, Object obj2, int i10) {
        return r(obj, i10) == r(obj2, i10);
    }

    private final boolean r(Object obj, int i10) {
        int iE = E(i10);
        long j10 = iE & 1048575;
        if (j10 != 1048575) {
            return (C2.h(obj, j10) & (1 << (iE >>> 20))) != 0;
        }
        int iH = H(i10);
        long j11 = iH & 1048575;
        switch (G(iH)) {
            case 0:
                return Double.doubleToRawLongBits(C2.f(obj, j11)) != 0;
            case 1:
                return Float.floatToRawIntBits(C2.g(obj, j11)) != 0;
            case 2:
                return C2.i(obj, j11) != 0;
            case 3:
                return C2.i(obj, j11) != 0;
            case 4:
                return C2.h(obj, j11) != 0;
            case 5:
                return C2.i(obj, j11) != 0;
            case 6:
                return C2.h(obj, j11) != 0;
            case 7:
                return C2.B(obj, j11);
            case 8:
                Object objK = C2.k(obj, j11);
                if (objK instanceof String) {
                    return !((String) objK).isEmpty();
                }
                if (objK instanceof AbstractC1681o1) {
                    return !AbstractC1681o1.f21763b.equals(objK);
                }
                throw new IllegalArgumentException();
            case Spacing.BLOCK /* 9 */:
                return C2.k(obj, j11) != null;
            case Spacing.BLOCK_END /* 10 */:
                return !AbstractC1681o1.f21763b.equals(C2.k(obj, j11));
            case Spacing.BLOCK_START /* 11 */:
                return C2.h(obj, j11) != 0;
            case 12:
                return C2.h(obj, j11) != 0;
            case 13:
                return C2.h(obj, j11) != 0;
            case 14:
                return C2.i(obj, j11) != 0;
            case SentryLockReason.ANY /* 15 */:
                return C2.h(obj, j11) != 0;
            case 16:
                return C2.i(obj, j11) != 0;
            case 17:
                return C2.k(obj, j11) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean s(Object obj, int i10, int i11, int i12, int i13) {
        if (i11 == 1048575) {
            return r(obj, i10);
        }
        return (i12 & i13) != 0;
    }

    private static boolean t(Object obj, int i10, InterfaceC1687p2 interfaceC1687p2) {
        return interfaceC1687p2.h(C2.k(obj, i10 & 1048575));
    }

    private static boolean u(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof J1) {
            return ((J1) obj).B();
        }
        return true;
    }

    private final boolean v(Object obj, int i10, int i11) {
        return C2.h(obj, (long) (E(i11) & 1048575)) == i10;
    }

    private static boolean w(Object obj, long j10) {
        return ((Boolean) C2.k(obj, j10)).booleanValue();
    }

    private static final void x(int i10, Object obj, G2 g10) {
        if (obj instanceof String) {
            g10.c(i10, (String) obj);
        } else {
            g10.e(i10, (AbstractC1681o1) obj);
        }
    }

    static C1720w2 z(Object obj) {
        J1 j10 = (J1) obj;
        C1720w2 c1720w2 = j10.zzc;
        if (c1720w2 != C1720w2.c()) {
            return c1720w2;
        }
        C1720w2 c1720w2F = C1720w2.f();
        j10.zzc = c1720w2F;
        return c1720w2F;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final int a(Object obj) {
        int i10;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i11;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f21719a;
            if (i12 >= iArr.length) {
                int iHashCode = (i13 * 53) + ((J1) obj).zzc.hashCode();
                if (!this.f21724f) {
                    return iHashCode;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int iH = H(i12);
            int i14 = 1048575 & iH;
            int iG = G(iH);
            int i15 = iArr[i12];
            long j10 = i14;
            int iHashCode2 = 37;
            switch (iG) {
                case 0:
                    i10 = i13 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(C2.f(obj, j10));
                    byte[] bArr = P1.f21490b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 1:
                    i10 = i13 * 53;
                    iFloatToIntBits = Float.floatToIntBits(C2.g(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 2:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2.i(obj, j10);
                    byte[] bArr2 = P1.f21490b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 3:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2.i(obj, j10);
                    byte[] bArr3 = P1.f21490b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 4:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 5:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2.i(obj, j10);
                    byte[] bArr4 = P1.f21490b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 6:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 7:
                    i10 = i13 * 53;
                    iFloatToIntBits = P1.a(C2.B(obj, j10));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 8:
                    i10 = i13 * 53;
                    iFloatToIntBits = ((String) C2.k(obj, j10)).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case Spacing.BLOCK /* 9 */:
                    i11 = i13 * 53;
                    Object objK = C2.k(obj, j10);
                    if (objK != null) {
                        iHashCode2 = objK.hashCode();
                    }
                    i13 = i11 + iHashCode2;
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 12:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 13:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 14:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2.i(obj, j10);
                    byte[] bArr5 = P1.f21490b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.h(obj, j10);
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 16:
                    i10 = i13 * 53;
                    jDoubleToLongBits = C2.i(obj, j10);
                    byte[] bArr6 = P1.f21490b;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 17:
                    i11 = i13 * 53;
                    Object objK2 = C2.k(obj, j10);
                    if (objK2 != null) {
                        iHashCode2 = objK2.hashCode();
                    }
                    i13 = i11 + iHashCode2;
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
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 50:
                    i10 = i13 * 53;
                    iFloatToIntBits = C2.k(obj, j10).hashCode();
                    i13 = i10 + iFloatToIntBits;
                    break;
                case 51:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(B(obj, j10));
                        byte[] bArr7 = P1.f21490b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = Float.floatToIntBits(C(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr8 = P1.f21490b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr9 = P1.f21490b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr10 = P1.f21490b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = P1.a(w(obj, j10));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = ((String) C2.k(obj, j10)).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C2.k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C2.k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr11 = P1.f21490b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = D(obj, j10);
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        jDoubleToLongBits = I(obj, j10);
                        byte[] bArr12 = P1.f21490b;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (v(obj, i15, i12)) {
                        i10 = i13 * 53;
                        iFloatToIntBits = C2.k(obj, j10).hashCode();
                        i13 = i10 + iFloatToIntBits;
                    }
                    break;
            }
            i12 += 3;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:142:0x038b  */
    /* JADX WARN: Code duplicated, block: B:175:0x0470  */
    /* JADX WARN: Code duplicated, block: B:267:0x06cc A[PHI: r0
      0x06cc: PHI (r0v2 com.google.android.gms.internal.play_billing.i2) = 
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v39 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
      (r0v1 com.google.android.gms.internal.play_billing.i2)
     binds: [B:18:0x0050, B:265:0x06bf, B:235:0x0603, B:212:0x057a, B:205:0x0548, B:138:0x036f, B:135:0x0357, B:132:0x033f, B:129:0x0327, B:126:0x030f, B:123:0x02f7, B:120:0x02df, B:117:0x02c7, B:114:0x02ae, B:111:0x0297, B:108:0x0280, B:105:0x0269, B:102:0x0252, B:97:0x0236, B:83:0x01e3, B:85:0x01f1, B:80:0x01c8, B:77:0x01ba, B:74:0x01a4, B:71:0x018e, B:68:0x0177, B:65:0x0169, B:62:0x015b, B:59:0x014b, B:53:0x0120, B:50:0x010c, B:46:0x00ee, B:43:0x00d9, B:40:0x00c3, B:36:0x00b4, B:32:0x00a5, B:29:0x008b, B:25:0x0071, B:21:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final int b(Object obj) {
        int i10;
        int iC;
        int iC2;
        int iD;
        int iC3;
        int iC4;
        int iC5;
        int iE;
        int iC6;
        int iM;
        int iL;
        int size;
        int iQ;
        int iC7;
        int iC8;
        int iC9;
        int iD2;
        int iJ;
        int iC10;
        int iC11;
        int iZ;
        int iC12;
        int iC13;
        int iC14;
        int iE2;
        int iC15;
        C1652i2 c1652i2 = this;
        Unsafe unsafe = f21718m;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int iC16 = 0;
        int i14 = 1048575;
        while (true) {
            int[] iArr = c1652i2.f21719a;
            if (i12 >= iArr.length) {
                int iA = iC16 + ((J1) obj).zzc.a();
                if (!c1652i2.f21724f) {
                    return iA;
                }
                android.support.v4.media.session.b.a(obj);
                throw null;
            }
            int iH = c1652i2.H(i12);
            int iG = G(iH);
            int i15 = iArr[i12];
            int i16 = iArr[i12 + 2];
            int i17 = i16 & i11;
            if (iG <= 17) {
                if (i17 != i14) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i14 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            int i18 = iH & i11;
            if (iG >= E1.f21399R.a()) {
                E1.f21416e0.a();
            }
            int i19 = iC16;
            long j10 = i18;
            switch (iG) {
                case 0:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iC16 = i19 + AbstractC1715v1.c(i15 << 3) + 8;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 1:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iC = AbstractC1715v1.c(i15 << 3);
                        iC4 = iC + 4;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 2:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        iC2 = AbstractC1715v1.c(i15 << 3);
                        iD = AbstractC1715v1.d(j11);
                        iC4 = iC2 + iD;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 3:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        long j12 = unsafe.getLong(obj, j10);
                        iC2 = AbstractC1715v1.c(i15 << 3);
                        iD = AbstractC1715v1.d(j12);
                        iC4 = iC2 + iD;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 4:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        long j13 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC1715v1.c(i15 << 3);
                        iD = AbstractC1715v1.d(j13);
                        iC4 = iC2 + iD;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 5:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iC3 = AbstractC1715v1.c(i15 << 3);
                        iC4 = iC3 + 8;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 6:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iC = AbstractC1715v1.c(i15 << 3);
                        iC4 = iC + 4;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 7:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iC4 = AbstractC1715v1.c(i15 << 3) + 1;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 8:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        int i20 = i15 << 3;
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof AbstractC1681o1) {
                            iC5 = AbstractC1715v1.c(i20);
                            iE = ((AbstractC1681o1) object).e();
                            iC6 = AbstractC1715v1.c(iE);
                            iC4 = iC5 + iC6 + iE;
                            iC16 = i19 + iC4;
                            c1652i2 = this;
                            i12 += 3;
                            i11 = 1048575;
                        } else {
                            iC2 = AbstractC1715v1.c(i20);
                            iD = AbstractC1715v1.b((String) object);
                            iC4 = iC2 + iD;
                            iC16 = i19 + iC4;
                            c1652i2 = this;
                            i12 += 3;
                            i11 = 1048575;
                        }
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case Spacing.BLOCK /* 9 */:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iM = AbstractC1696r2.m(i15, unsafe.getObject(obj, j10), c1652i2.K(i12));
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        AbstractC1681o1 abstractC1681o1 = (AbstractC1681o1) unsafe.getObject(obj, j10);
                        iC5 = AbstractC1715v1.c(i15 << 3);
                        iE = abstractC1681o1.e();
                        iC6 = AbstractC1715v1.c(iE);
                        iC4 = iC5 + iC6 + iE;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        int i21 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC1715v1.c(i15 << 3);
                        iD = AbstractC1715v1.c(i21);
                        iC4 = iC2 + iD;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 12:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        long j14 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC1715v1.c(i15 << 3);
                        iD = AbstractC1715v1.d(j14);
                        iC4 = iC2 + iD;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 13:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iC = AbstractC1715v1.c(i15 << 3);
                        iC4 = iC + 4;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 14:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iC3 = AbstractC1715v1.c(i15 << 3);
                        iC4 = iC3 + 8;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        int i22 = unsafe.getInt(obj, j10);
                        iC2 = AbstractC1715v1.c(i15 << 3);
                        iD = AbstractC1715v1.c((i22 >> 31) ^ (i22 + i22));
                        iC4 = iC2 + iD;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 16:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        long j15 = unsafe.getLong(obj, j10);
                        iC2 = AbstractC1715v1.c(i15 << 3);
                        iD = AbstractC1715v1.d((j15 >> 63) ^ (j15 + j15));
                        iC4 = iC2 + iD;
                        iC16 = i19 + iC4;
                        c1652i2 = this;
                        i12 += 3;
                        i11 = 1048575;
                    }
                    c1652i2 = this;
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 17:
                    if (c1652i2.s(obj, i12, i14, i13, i10)) {
                        iM = AbstractC1715v1.z(i15, (InterfaceC1637f2) unsafe.getObject(obj, j10), c1652i2.K(i12));
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 18:
                    iM = AbstractC1696r2.i(i15, (List) unsafe.getObject(obj, j10), false);
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    iM = AbstractC1696r2.g(i15, (List) unsafe.getObject(obj, j10), false);
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j10);
                    int i23 = AbstractC1696r2.f21785b;
                    if (list.size() == 0) {
                        iL = 0;
                    } else {
                        iL = AbstractC1696r2.l(list) + (list.size() * AbstractC1715v1.c(i15 << 3));
                    }
                    iC16 = i19 + iL;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j10);
                    int i24 = AbstractC1696r2.f21785b;
                    size = list2.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = AbstractC1696r2.q(list2);
                        iC7 = AbstractC1715v1.c(i15 << 3);
                        iD2 = size * iC7;
                        iM = iQ + iD2;
                    }
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i25 = AbstractC1696r2.f21785b;
                    size = list3.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = AbstractC1696r2.k(list3);
                        iC7 = AbstractC1715v1.c(i15 << 3);
                        iD2 = size * iC7;
                        iM = iQ + iD2;
                    }
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 23:
                    iM = AbstractC1696r2.i(i15, (List) unsafe.getObject(obj, j10), false);
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 24:
                    iM = AbstractC1696r2.g(i15, (List) unsafe.getObject(obj, j10), false);
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j10);
                    int i26 = AbstractC1696r2.f21785b;
                    int size2 = list4.size();
                    if (size2 == 0) {
                        iM = 0;
                    } else {
                        iM = size2 * (AbstractC1715v1.c(i15 << 3) + 1);
                    }
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j10);
                    int i27 = AbstractC1696r2.f21785b;
                    int size3 = list5.size();
                    if (size3 == 0) {
                        iL = 0;
                    } else {
                        iL = AbstractC1715v1.c(i15 << 3) * size3;
                        for (int i28 = 0; i28 < size3; i28++) {
                            Object obj2 = list5.get(i28);
                            if (obj2 instanceof AbstractC1681o1) {
                                int iE3 = ((AbstractC1681o1) obj2).e();
                                iL += AbstractC1715v1.c(iE3) + iE3;
                            } else {
                                iL += AbstractC1715v1.b((String) obj2);
                            }
                        }
                    }
                    iC16 = i19 + iL;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1687p2 interfaceC1687p2K = c1652i2.K(i12);
                    int i29 = AbstractC1696r2.f21785b;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iC8 = 0;
                    } else {
                        iC8 = AbstractC1715v1.c(i15 << 3) * size4;
                        for (int i30 = 0; i30 < size4; i30++) {
                            iC8 += AbstractC1715v1.a((InterfaceC1637f2) list6.get(i30), interfaceC1687p2K);
                        }
                    }
                    iC16 = iC8 + i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    List list7 = (List) unsafe.getObject(obj, j10);
                    int i31 = AbstractC1696r2.f21785b;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iC9 = 0;
                    } else {
                        iC9 = size5 * AbstractC1715v1.c(i15 << 3);
                        for (int i32 = 0; i32 < list7.size(); i32++) {
                            int iE4 = ((AbstractC1681o1) list7.get(i32)).e();
                            iC9 += AbstractC1715v1.c(iE4) + iE4;
                        }
                    }
                    iC16 = i19 + iC9;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    List list8 = (List) unsafe.getObject(obj, j10);
                    int i33 = AbstractC1696r2.f21785b;
                    size = list8.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = AbstractC1696r2.p(list8);
                        iC7 = AbstractC1715v1.c(i15 << 3);
                        iD2 = size * iC7;
                        iM = iQ + iD2;
                    }
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j10);
                    int i34 = AbstractC1696r2.f21785b;
                    size = list9.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = AbstractC1696r2.f(list9);
                        iC7 = AbstractC1715v1.c(i15 << 3);
                        iD2 = size * iC7;
                        iM = iQ + iD2;
                    }
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 31:
                    iM = AbstractC1696r2.g(i15, (List) unsafe.getObject(obj, j10), false);
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    iM = AbstractC1696r2.i(i15, (List) unsafe.getObject(obj, j10), false);
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j10);
                    int i35 = AbstractC1696r2.f21785b;
                    size = list10.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = AbstractC1696r2.n(list10);
                        iC7 = AbstractC1715v1.c(i15 << 3);
                        iD2 = size * iC7;
                        iM = iQ + iD2;
                    }
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j10);
                    int i36 = AbstractC1696r2.f21785b;
                    size = list11.size();
                    if (size == 0) {
                        iM = 0;
                    } else {
                        iQ = AbstractC1696r2.o(list11);
                        iC7 = AbstractC1715v1.c(i15 << 3);
                        iD2 = size * iC7;
                        iM = iQ + iD2;
                    }
                    iC16 = i19 + iM;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 35:
                    iJ = AbstractC1696r2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 36:
                    iJ = AbstractC1696r2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 37:
                    iJ = AbstractC1696r2.l((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 38:
                    iJ = AbstractC1696r2.q((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 39:
                    iJ = AbstractC1696r2.k((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 40:
                    iJ = AbstractC1696r2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 41:
                    iJ = AbstractC1696r2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj, j10);
                    int i37 = AbstractC1696r2.f21785b;
                    iJ = list12.size();
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 43:
                    iJ = AbstractC1696r2.p((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 44:
                    iJ = AbstractC1696r2.f((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 45:
                    iJ = AbstractC1696r2.h((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 46:
                    iJ = AbstractC1696r2.j((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 47:
                    iJ = AbstractC1696r2.n((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 48:
                    iJ = AbstractC1696r2.o((List) unsafe.getObject(obj, j10));
                    if (iJ > 0) {
                        iC10 = AbstractC1715v1.c(i15 << 3);
                        iC11 = AbstractC1715v1.c(iJ);
                        iC9 = iC10 + iC11 + iJ;
                        iC16 = i19 + iC9;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    List list13 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1687p2 interfaceC1687p2K2 = c1652i2.K(i12);
                    int i38 = AbstractC1696r2.f21785b;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZ = 0;
                    } else {
                        iZ = 0;
                        for (int i39 = 0; i39 < size6; i39++) {
                            iZ += AbstractC1715v1.z(i15, (InterfaceC1637f2) list13.get(i39), interfaceC1687p2K2);
                        }
                    }
                    iC16 = i19 + iZ;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 50:
                    Z1 z10 = (Z1) unsafe.getObject(obj, j10);
                    android.support.v4.media.session.b.a(c1652i2.L(i12));
                    if (!z10.isEmpty()) {
                        Iterator it = z10.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 51:
                    if (c1652i2.v(obj, i15, i12)) {
                        iC12 = AbstractC1715v1.c(i15 << 3);
                        iM = iC12 + 8;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 52:
                    if (c1652i2.v(obj, i15, i12)) {
                        iC13 = AbstractC1715v1.c(i15 << 3);
                        iM = iC13 + 4;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 53:
                    if (c1652i2.v(obj, i15, i12)) {
                        long jI = I(obj, j10);
                        iQ = AbstractC1715v1.c(i15 << 3);
                        iD2 = AbstractC1715v1.d(jI);
                        iM = iQ + iD2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 54:
                    if (c1652i2.v(obj, i15, i12)) {
                        long jI2 = I(obj, j10);
                        iQ = AbstractC1715v1.c(i15 << 3);
                        iD2 = AbstractC1715v1.d(jI2);
                        iM = iQ + iD2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 55:
                    if (c1652i2.v(obj, i15, i12)) {
                        long jD = D(obj, j10);
                        iQ = AbstractC1715v1.c(i15 << 3);
                        iD2 = AbstractC1715v1.d(jD);
                        iM = iQ + iD2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 56:
                    if (c1652i2.v(obj, i15, i12)) {
                        iC12 = AbstractC1715v1.c(i15 << 3);
                        iM = iC12 + 8;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 57:
                    if (c1652i2.v(obj, i15, i12)) {
                        iC13 = AbstractC1715v1.c(i15 << 3);
                        iM = iC13 + 4;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 58:
                    if (c1652i2.v(obj, i15, i12)) {
                        iM = AbstractC1715v1.c(i15 << 3) + 1;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 59:
                    if (c1652i2.v(obj, i15, i12)) {
                        int i40 = i15 << 3;
                        Object object2 = unsafe.getObject(obj, j10);
                        if (object2 instanceof AbstractC1681o1) {
                            iC14 = AbstractC1715v1.c(i40);
                            iE2 = ((AbstractC1681o1) object2).e();
                            iC15 = AbstractC1715v1.c(iE2);
                            iM = iC14 + iC15 + iE2;
                            iC16 = i19 + iM;
                        } else {
                            iQ = AbstractC1715v1.c(i40);
                            iD2 = AbstractC1715v1.b((String) object2);
                            iM = iQ + iD2;
                            iC16 = i19 + iM;
                        }
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 60:
                    if (c1652i2.v(obj, i15, i12)) {
                        iM = AbstractC1696r2.m(i15, unsafe.getObject(obj, j10), c1652i2.K(i12));
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 61:
                    if (c1652i2.v(obj, i15, i12)) {
                        AbstractC1681o1 abstractC1681o2 = (AbstractC1681o1) unsafe.getObject(obj, j10);
                        iC14 = AbstractC1715v1.c(i15 << 3);
                        iE2 = abstractC1681o2.e();
                        iC15 = AbstractC1715v1.c(iE2);
                        iM = iC14 + iC15 + iE2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 62:
                    if (c1652i2.v(obj, i15, i12)) {
                        int iD3 = D(obj, j10);
                        iQ = AbstractC1715v1.c(i15 << 3);
                        iD2 = AbstractC1715v1.c(iD3);
                        iM = iQ + iD2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 63:
                    if (c1652i2.v(obj, i15, i12)) {
                        long jD2 = D(obj, j10);
                        iQ = AbstractC1715v1.c(i15 << 3);
                        iD2 = AbstractC1715v1.d(jD2);
                        iM = iQ + iD2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 64:
                    if (c1652i2.v(obj, i15, i12)) {
                        iC13 = AbstractC1715v1.c(i15 << 3);
                        iM = iC13 + 4;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 65:
                    if (c1652i2.v(obj, i15, i12)) {
                        iC12 = AbstractC1715v1.c(i15 << 3);
                        iM = iC12 + 8;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 66:
                    if (c1652i2.v(obj, i15, i12)) {
                        int iD4 = D(obj, j10);
                        iQ = AbstractC1715v1.c(i15 << 3);
                        iD2 = AbstractC1715v1.c((iD4 >> 31) ^ (iD4 + iD4));
                        iM = iQ + iD2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 67:
                    if (c1652i2.v(obj, i15, i12)) {
                        long jI3 = I(obj, j10);
                        iQ = AbstractC1715v1.c(i15 << 3);
                        iD2 = AbstractC1715v1.d((jI3 >> 63) ^ (jI3 + jI3));
                        iM = iQ + iD2;
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                case 68:
                    if (c1652i2.v(obj, i15, i12)) {
                        iM = AbstractC1715v1.z(i15, (InterfaceC1637f2) unsafe.getObject(obj, j10), c1652i2.K(i12));
                        iC16 = i19 + iM;
                    } else {
                        iC16 = i19;
                    }
                    i12 += 3;
                    i11 = 1048575;
                    break;
                default:
                    iC16 = i19;
                    i12 += 3;
                    i11 = 1048575;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void c(Object obj, G2 g10) throws Throwable {
        Throwable th;
        int i10;
        C1652i2 c1652i2 = this;
        if (c1652i2.f21724f) {
            android.support.v4.media.session.b.a(obj);
            throw null;
        }
        int[] iArr = c1652i2.f21719a;
        Unsafe unsafe = f21718m;
        int i11 = 1048575;
        int i12 = 1048575;
        int i13 = 0;
        int i14 = 0;
        while (i13 < iArr.length) {
            int iH = c1652i2.H(i13);
            int iG = G(iH);
            int i15 = iArr[i13];
            if (iG <= 17) {
                int i16 = iArr[i13 + 2];
                th = null;
                int i17 = i16 & i11;
                if (i17 != i12) {
                    i14 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i12 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                th = null;
                i10 = 0;
            }
            long j10 = iH & i11;
            switch (iG) {
                case 0:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.k(i15, C2.f(obj, j10));
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 1:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.D(i15, C2.g(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 2:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.f(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 3:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.J(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 4:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.j(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 5:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.H(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 6:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.v(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 7:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.d(i15, C2.B(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 8:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        x(i15, unsafe.getObject(obj, j10), g10);
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case Spacing.BLOCK /* 9 */:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.C(i15, unsafe.getObject(obj, j10), c1652i2.K(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.e(i15, (AbstractC1681o1) unsafe.getObject(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.t(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 12:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.z(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 13:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.o(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 14:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.y(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.q(i15, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 16:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.l(i15, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 17:
                    if (c1652i2.s(obj, i13, i12, i14, i10)) {
                        g10.a(i15, unsafe.getObject(obj, j10), c1652i2.K(i13));
                    } else {
                        continue;
                    }
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 18:
                    AbstractC1696r2.w(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    AbstractC1696r2.A(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 20:
                    AbstractC1696r2.C(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 21:
                    AbstractC1696r2.d(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 22:
                    AbstractC1696r2.B(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 23:
                    AbstractC1696r2.z(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 24:
                    AbstractC1696r2.y(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 25:
                    AbstractC1696r2.v(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 26:
                    int i18 = iArr[i13];
                    List list = (List) unsafe.getObject(obj, j10);
                    int i19 = AbstractC1696r2.f21785b;
                    if (list != null && !list.isEmpty()) {
                        g10.I(i18, list);
                    }
                    break;
                case 27:
                    int i20 = iArr[i13];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1687p2 interfaceC1687p2K = c1652i2.K(i13);
                    int i21 = AbstractC1696r2.f21785b;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i22 = 0; i22 < list2.size(); i22++) {
                            ((C1719w1) g10).C(i20, list2.get(i22), interfaceC1687p2K);
                        }
                    }
                    break;
                case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    int i23 = iArr[i13];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    int i24 = AbstractC1696r2.f21785b;
                    if (list3 != null && !list3.isEmpty()) {
                        g10.b(i23, list3);
                    }
                    break;
                case InsetBoxShadowDrawableKt.MIN_INSET_BOX_SHADOW_SDK_VERSION /* 29 */:
                    AbstractC1696r2.c(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 30:
                    AbstractC1696r2.x(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 31:
                    AbstractC1696r2.D(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case com.amazon.c.a.a.c.f18035h /* 32 */:
                    AbstractC1696r2.E(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 33:
                    AbstractC1696r2.a(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 34:
                    AbstractC1696r2.b(iArr[i13], (List) unsafe.getObject(obj, j10), g10, false);
                    continue;
                    i13 += 3;
                    i11 = 1048575;
                    c1652i2 = this;
                    break;
                case 35:
                    AbstractC1696r2.w(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 36:
                    AbstractC1696r2.A(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 37:
                    AbstractC1696r2.C(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 38:
                    AbstractC1696r2.d(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 39:
                    AbstractC1696r2.B(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 40:
                    AbstractC1696r2.z(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 41:
                    AbstractC1696r2.y(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 42:
                    AbstractC1696r2.v(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 43:
                    AbstractC1696r2.c(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 44:
                    AbstractC1696r2.x(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 45:
                    AbstractC1696r2.D(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 46:
                    AbstractC1696r2.E(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 47:
                    AbstractC1696r2.a(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case 48:
                    AbstractC1696r2.b(iArr[i13], (List) unsafe.getObject(obj, j10), g10, true);
                    break;
                case PurchaseParamsValidator.MAX_NUMBER_OF_ADD_ON_PRODUCTS /* 49 */:
                    int i25 = iArr[i13];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC1687p2 interfaceC1687p2K2 = c1652i2.K(i13);
                    int i26 = AbstractC1696r2.f21785b;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i27 = 0; i27 < list4.size(); i27++) {
                            ((C1719w1) g10).a(i25, list4.get(i27), interfaceC1687p2K2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        android.support.v4.media.session.b.a(c1652i2.L(i13));
                        throw th;
                    }
                    break;
                case 51:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.k(i15, B(obj, j10));
                    }
                    break;
                case 52:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.D(i15, C(obj, j10));
                    }
                    break;
                case 53:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.f(i15, I(obj, j10));
                    }
                    break;
                case 54:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.J(i15, I(obj, j10));
                    }
                    break;
                case 55:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.j(i15, D(obj, j10));
                    }
                    break;
                case 56:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.H(i15, I(obj, j10));
                    }
                    break;
                case 57:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.v(i15, D(obj, j10));
                    }
                    break;
                case 58:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.d(i15, w(obj, j10));
                    }
                    break;
                case 59:
                    if (c1652i2.v(obj, i15, i13)) {
                        x(i15, unsafe.getObject(obj, j10), g10);
                    }
                    break;
                case 60:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.C(i15, unsafe.getObject(obj, j10), c1652i2.K(i13));
                    }
                    break;
                case 61:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.e(i15, (AbstractC1681o1) unsafe.getObject(obj, j10));
                    }
                    break;
                case 62:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.t(i15, D(obj, j10));
                    }
                    break;
                case 63:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.z(i15, D(obj, j10));
                    }
                    break;
                case 64:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.o(i15, D(obj, j10));
                    }
                    break;
                case 65:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.y(i15, I(obj, j10));
                    }
                    break;
                case 66:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.q(i15, D(obj, j10));
                    }
                    break;
                case 67:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.l(i15, I(obj, j10));
                    }
                    break;
                case 68:
                    if (c1652i2.v(obj, i15, i13)) {
                        g10.a(i15, unsafe.getObject(obj, j10), c1652i2.K(i13));
                    }
                    break;
            }
            i13 += 3;
            i11 = 1048575;
            c1652i2 = this;
        }
        ((J1) obj).zzc.k(g10);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void d(Object obj) {
        if (u(obj)) {
            if (obj instanceof J1) {
                J1 j10 = (J1) obj;
                j10.A(ViewDefaults.NUMBER_OF_LINES);
                j10.zza = 0;
                j10.y();
            }
            int[] iArr = this.f21719a;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iH = H(i10);
                int i11 = 1048575 & iH;
                int iG = G(iH);
                long j11 = i11;
                if (iG != 9) {
                    if (iG != 60 && iG != 68) {
                        switch (iG) {
                            case 17:
                                if (r(obj, i10)) {
                                    K(i10).d(f21718m.getObject(obj, j11));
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
                                ((O1) C2.k(obj, j11)).k();
                                break;
                            case 50:
                                Unsafe unsafe = f21718m;
                                Object object = unsafe.getObject(obj, j11);
                                if (object != null) {
                                    ((Z1) object).c();
                                    unsafe.putObject(obj, j11, object);
                                }
                                break;
                        }
                    } else if (v(obj, iArr[i10], i10)) {
                        K(i10).d(f21718m.getObject(obj, j11));
                    }
                } else if (r(obj, i10)) {
                    K(i10).d(f21718m.getObject(obj, j11));
                }
            }
            this.f21728j.b(obj);
            if (this.f21724f) {
                this.f21729k.a(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void e(Object obj, Object obj2) {
        i(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f21719a;
            if (i10 >= iArr.length) {
                AbstractC1696r2.u(this.f21728j, obj, obj2);
                if (this.f21724f) {
                    AbstractC1696r2.t(this.f21729k, obj, obj2);
                    return;
                }
                return;
            }
            int iH = H(i10);
            int i11 = 1048575 & iH;
            int iG = G(iH);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (iG) {
                case 0:
                    if (r(obj2, i10)) {
                        C2.t(obj, j10, C2.f(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 1:
                    if (r(obj2, i10)) {
                        C2.u(obj, j10, C2.g(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 2:
                    if (r(obj2, i10)) {
                        C2.w(obj, j10, C2.i(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 3:
                    if (r(obj2, i10)) {
                        C2.w(obj, j10, C2.i(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 4:
                    if (r(obj2, i10)) {
                        C2.v(obj, j10, C2.h(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 5:
                    if (r(obj2, i10)) {
                        C2.w(obj, j10, C2.i(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 6:
                    if (r(obj2, i10)) {
                        C2.v(obj, j10, C2.h(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 7:
                    if (r(obj2, i10)) {
                        C2.r(obj, j10, C2.B(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 8:
                    if (r(obj2, i10)) {
                        C2.x(obj, j10, C2.k(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    j(obj, obj2, i10);
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (r(obj2, i10)) {
                        C2.x(obj, j10, C2.k(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (r(obj2, i10)) {
                        C2.v(obj, j10, C2.h(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 12:
                    if (r(obj2, i10)) {
                        C2.v(obj, j10, C2.h(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 13:
                    if (r(obj2, i10)) {
                        C2.v(obj, j10, C2.h(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 14:
                    if (r(obj2, i10)) {
                        C2.w(obj, j10, C2.i(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (r(obj2, i10)) {
                        C2.v(obj, j10, C2.h(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 16:
                    if (r(obj2, i10)) {
                        C2.w(obj, j10, C2.i(obj2, j10));
                        l(obj, i10);
                    }
                    break;
                case 17:
                    j(obj, obj2, i10);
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
                    O1 o1A = (O1) C2.k(obj, j10);
                    O1 o10 = (O1) C2.k(obj2, j10);
                    int size = o1A.size();
                    int size2 = o10.size();
                    if (size > 0 && size2 > 0) {
                        if (!o1A.j()) {
                            o1A = o1A.a(size2 + size);
                        }
                        o1A.addAll(o10);
                    }
                    if (size > 0) {
                        o10 = o1A;
                    }
                    C2.x(obj, j10, o10);
                    break;
                case 50:
                    int i13 = AbstractC1696r2.f21785b;
                    C2.x(obj, j10, C1612a2.a(C2.k(obj, j10), C2.k(obj2, j10)));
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
                    if (v(obj2, i12, i10)) {
                        C2.x(obj, j10, C2.k(obj2, j10));
                        m(obj, i12, i10);
                    }
                    break;
                case 60:
                    k(obj, obj2, i10);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (v(obj2, i12, i10)) {
                        C2.x(obj, j10, C2.k(obj2, j10));
                        m(obj, i12, i10);
                    }
                    break;
                case 68:
                    k(obj, obj2, i10);
                    break;
            }
            i10 += 3;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final boolean f(Object obj, Object obj2) {
        boolean zE;
        for (int i10 = 0; i10 < this.f21719a.length; i10 += 3) {
            int iH = H(i10);
            long j10 = iH & 1048575;
            switch (G(iH)) {
                case 0:
                    if (!q(obj, obj2, i10) || Double.doubleToLongBits(C2.f(obj, j10)) != Double.doubleToLongBits(C2.f(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!q(obj, obj2, i10) || Float.floatToIntBits(C2.g(obj, j10)) != Float.floatToIntBits(C2.g(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!q(obj, obj2, i10) || C2.i(obj, j10) != C2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!q(obj, obj2, i10) || C2.i(obj, j10) != C2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!q(obj, obj2, i10) || C2.h(obj, j10) != C2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!q(obj, obj2, i10) || C2.i(obj, j10) != C2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!q(obj, obj2, i10) || C2.h(obj, j10) != C2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!q(obj, obj2, i10) || C2.B(obj, j10) != C2.B(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!q(obj, obj2, i10) || !AbstractC1696r2.e(C2.k(obj, j10), C2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Spacing.BLOCK /* 9 */:
                    if (!q(obj, obj2, i10) || !AbstractC1696r2.e(C2.k(obj, j10), C2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    if (!q(obj, obj2, i10) || !AbstractC1696r2.e(C2.k(obj, j10), C2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    if (!q(obj, obj2, i10) || C2.h(obj, j10) != C2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!q(obj, obj2, i10) || C2.h(obj, j10) != C2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!q(obj, obj2, i10) || C2.h(obj, j10) != C2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!q(obj, obj2, i10) || C2.i(obj, j10) != C2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case SentryLockReason.ANY /* 15 */:
                    if (!q(obj, obj2, i10) || C2.h(obj, j10) != C2.h(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!q(obj, obj2, i10) || C2.i(obj, j10) != C2.i(obj2, j10)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!q(obj, obj2, i10) || !AbstractC1696r2.e(C2.k(obj, j10), C2.k(obj2, j10))) {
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
                    zE = AbstractC1696r2.e(C2.k(obj, j10), C2.k(obj2, j10));
                    break;
                case 50:
                    zE = AbstractC1696r2.e(C2.k(obj, j10), C2.k(obj2, j10));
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
                    long jE = E(i10) & 1048575;
                    if (C2.h(obj, jE) != C2.h(obj2, jE) || !AbstractC1696r2.e(C2.k(obj, j10), C2.k(obj2, j10))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!zE) {
                return false;
            }
        }
        if (!((J1) obj).zzc.equals(((J1) obj2).zzc)) {
            return false;
        }
        if (!this.f21724f) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final void g(Object obj, byte[] bArr, int i10, int i11, C1626d1 c1626d1) {
        y(obj, bArr, i10, i11, 0, c1626d1);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b5 A[LOOP:1: B:46:0x00a4->B:51:0x00b5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00ca A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final boolean h(Object obj) {
        int i10;
        int i11;
        int i12;
        List list;
        InterfaceC1687p2 interfaceC1687p2K;
        int i13;
        int i14 = 0;
        int i15 = 0;
        int i16 = 1048575;
        while (i15 < this.f21726h) {
            int[] iArr = this.f21725g;
            int[] iArr2 = this.f21719a;
            int i17 = iArr[i15];
            int i18 = iArr2[i17];
            int iH = H(i17);
            int i19 = iArr2[i17 + 2];
            int i20 = i19 & 1048575;
            int i21 = 1 << (i19 >>> 20);
            if (i20 != i16) {
                if (i20 != 1048575) {
                    i14 = f21718m.getInt(obj, i20);
                }
                i10 = i14;
                i16 = i20;
            } else {
                i10 = i14;
            }
            if ((268435456 & iH) != 0) {
                i11 = i17;
                i12 = i16;
                if (!s(obj, i11, i12, i10, i21)) {
                    return false;
                }
            } else {
                i11 = i17;
                i12 = i16;
            }
            int iG = G(iH);
            if (iG == 9 || iG == 17) {
                if (s(obj, i11, i12, i10, i21) && !t(obj, iH, K(i11))) {
                    return false;
                }
            } else if (iG == 27) {
                list = (List) C2.k(obj, iH & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    interfaceC1687p2K = K(i11);
                    for (i13 = 0; i13 < list.size(); i13++) {
                        if (!interfaceC1687p2K.h(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (iG == 60 || iG == 68) {
                if (v(obj, i18, i11) && !t(obj, iH, K(i11))) {
                    return false;
                }
            } else if (iG == 49) {
                list = (List) C2.k(obj, iH & 1048575);
                if (list.isEmpty()) {
                    interfaceC1687p2K = K(i11);
                    while (i13 < list.size()) {
                        if (!interfaceC1687p2K.h(list.get(i13))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iG == 50 && !((Z1) C2.k(obj, iH & 1048575)).isEmpty()) {
                android.support.v4.media.session.b.a(L(i11));
                throw null;
            }
            i15++;
            i16 = i12;
            i14 = i10;
        }
        if (!this.f21724f) {
            return true;
        }
        android.support.v4.media.session.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1687p2
    public final Object o() {
        return ((J1) this.f21723e).r();
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 36101. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int y(java.lang.Object r36, byte[] r37, int r38, int r39, int r40, com.google.android.gms.internal.play_billing.C1626d1 r41) {
        /*
            Method dump skipped, instruction units count: 3610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.play_billing.C1652i2.y(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.play_billing.d1):int");
    }
}
