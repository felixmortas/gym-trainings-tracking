package p306wb;

import java.util.Arrays;
import kotlin.jvm.internal.q;
import p293vb.A;
import p293vb.C;
import p293vb.F;
import p293vb.y;
import p332yb.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: wb.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2394k extends AbstractC2393j {
    public static boolean c(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            Object obj = objArr[i10];
            Object obj2 = objArr2[i10];
            if (obj != obj2) {
                if (obj == null || obj2 == null) {
                    return false;
                }
                if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                    if (!c((Object[]) obj, (Object[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                    if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                    if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                    if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                    if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                    if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                    if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                    if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                        return false;
                    }
                } else if ((obj instanceof y) && (obj2 instanceof y)) {
                    if (!a.c(((y) obj).w(), ((y) obj2).w())) {
                        return false;
                    }
                } else if ((obj instanceof F) && (obj2 instanceof F)) {
                    if (!a.a(((F) obj).w(), ((F) obj2).w())) {
                        return false;
                    }
                } else if ((obj instanceof A) && (obj2 instanceof A)) {
                    if (!a.b(((A) obj).w(), ((A) obj2).w())) {
                        return false;
                    }
                } else if ((obj instanceof C) && (obj2 instanceof C)) {
                    if (!a.d(((C) obj).w(), ((C) obj2).w())) {
                        return false;
                    }
                } else if (!q.b(obj, obj2)) {
                    return false;
                }
            }
        }
        return true;
    }
}
