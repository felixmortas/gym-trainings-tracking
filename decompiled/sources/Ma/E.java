package Ma;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
abstract class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f4882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f4883b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f4884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final boolean f4885d;

    static {
        long jC = c("value", byte[].class);
        f4882a = jC;
        long jC2 = c("coder", Byte.TYPE);
        f4883b = jC2;
        f4884c = D.g() ? D.a(byte[].class) : -1;
        f4885d = (jC == -1 || jC2 == -1) ? false : true;
    }

    static byte[] a(String str) {
        return (byte[]) D.f(str, f4882a);
    }

    static long b(byte[] bArr, int i10) {
        return D.e(bArr, f4884c + i10);
    }

    private static long c(String str, Class cls) {
        if (!D.g()) {
            return -1L;
        }
        try {
            Field declaredField = String.class.getDeclaredField(str);
            if (declaredField.getType() != cls) {
                return -1L;
            }
            return D.h(declaredField);
        } catch (Exception unused) {
            return -1L;
        }
    }

    static boolean d() {
        return f4885d;
    }

    static boolean e(String str) {
        return D.c(str, f4883b) == 0;
    }
}
