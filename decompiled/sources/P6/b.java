package P6;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.lang.reflect.Array;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes2.dex */
abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long[] f5795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final long[] f5796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final long[] f5797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final P6.a.C0123a[][] f5798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final P6.a.C0123a[] f5799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final BigInteger f5800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final BigInteger f5801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final BigInteger f5802h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final BigInteger f5803i;

    /* JADX INFO: renamed from: P6.b$b, reason: collision with other inner class name */
    private static class C0124b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private BigInteger f5804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BigInteger f5805b;

        private C0124b() {
        }
    }

    static {
        BigInteger bigIntegerSubtract = BigInteger.valueOf(2L).pow(SetSpanOperation.SPAN_MAX_PRIORITY).subtract(BigInteger.valueOf(19L));
        f5800f = bigIntegerSubtract;
        BigInteger bigIntegerMod = BigInteger.valueOf(-121665L).multiply(BigInteger.valueOf(121666L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        f5801g = bigIntegerMod;
        BigInteger bigIntegerMod2 = BigInteger.valueOf(2L).multiply(bigIntegerMod).mod(bigIntegerSubtract);
        f5802h = bigIntegerMod2;
        BigInteger bigIntegerModPow = BigInteger.valueOf(2L).modPow(bigIntegerSubtract.subtract(BigInteger.ONE).divide(BigInteger.valueOf(4L)), bigIntegerSubtract);
        f5803i = bigIntegerModPow;
        C0124b c0124b = new C0124b();
        c0124b.f5805b = BigInteger.valueOf(4L).multiply(BigInteger.valueOf(5L).modInverse(bigIntegerSubtract)).mod(bigIntegerSubtract);
        c0124b.f5804a = c(c0124b.f5805b);
        f5795a = f.c(d(bigIntegerMod));
        f5796b = f.c(d(bigIntegerMod2));
        f5797c = f.c(d(bigIntegerModPow));
        f5798d = (P6.a.C0123a[][]) Array.newInstance((Class<?>) P6.a.C0123a.class, 32, 8);
        C0124b c0124bA = c0124b;
        for (int i10 = 0; i10 < 32; i10++) {
            C0124b c0124bA2 = c0124bA;
            for (int i11 = 0; i11 < 8; i11++) {
                f5798d[i10][i11] = b(c0124bA2);
                c0124bA2 = a(c0124bA2, c0124bA);
            }
            for (int i12 = 0; i12 < 8; i12++) {
                c0124bA = a(c0124bA, c0124bA);
            }
        }
        C0124b c0124bA3 = a(c0124b, c0124b);
        f5799e = new P6.a.C0123a[8];
        for (int i13 = 0; i13 < 8; i13++) {
            f5799e[i13] = b(c0124b);
            c0124b = a(c0124b, c0124bA3);
        }
    }

    private static C0124b a(C0124b c0124b, C0124b c0124b2) {
        C0124b c0124b3 = new C0124b();
        BigInteger bigIntegerMultiply = f5801g.multiply(c0124b.f5804a.multiply(c0124b2.f5804a).multiply(c0124b.f5805b).multiply(c0124b2.f5805b));
        BigInteger bigInteger = f5800f;
        BigInteger bigIntegerMod = bigIntegerMultiply.mod(bigInteger);
        BigInteger bigIntegerAdd = c0124b.f5804a.multiply(c0124b2.f5805b).add(c0124b2.f5804a.multiply(c0124b.f5805b));
        BigInteger bigInteger2 = BigInteger.ONE;
        c0124b3.f5804a = bigIntegerAdd.multiply(bigInteger2.add(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        c0124b3.f5805b = c0124b.f5805b.multiply(c0124b2.f5805b).add(c0124b.f5804a.multiply(c0124b2.f5804a)).multiply(bigInteger2.subtract(bigIntegerMod).modInverse(bigInteger)).mod(bigInteger);
        return c0124b3;
    }

    private static P6.a.C0123a b(C0124b c0124b) {
        BigInteger bigIntegerAdd = c0124b.f5805b.add(c0124b.f5804a);
        BigInteger bigInteger = f5800f;
        return new P6.a.C0123a(f.c(d(bigIntegerAdd.mod(bigInteger))), f.c(d(c0124b.f5805b.subtract(c0124b.f5804a).mod(bigInteger))), f.c(d(f5802h.multiply(c0124b.f5804a).multiply(c0124b.f5805b).mod(bigInteger))));
    }

    private static BigInteger c(BigInteger bigInteger) {
        BigInteger bigIntegerPow = bigInteger.pow(2);
        BigInteger bigInteger2 = BigInteger.ONE;
        BigInteger bigIntegerSubtract = bigIntegerPow.subtract(bigInteger2);
        BigInteger bigIntegerAdd = f5801g.multiply(bigInteger.pow(2)).add(bigInteger2);
        BigInteger bigInteger3 = f5800f;
        BigInteger bigIntegerMultiply = bigIntegerSubtract.multiply(bigIntegerAdd.modInverse(bigInteger3));
        BigInteger bigIntegerModPow = bigIntegerMultiply.modPow(bigInteger3.add(BigInteger.valueOf(3L)).divide(BigInteger.valueOf(8L)), bigInteger3);
        if (!bigIntegerModPow.pow(2).subtract(bigIntegerMultiply).mod(bigInteger3).equals(BigInteger.ZERO)) {
            bigIntegerModPow = bigIntegerModPow.multiply(f5803i).mod(bigInteger3);
        }
        return bigIntegerModPow.testBit(0) ? bigInteger3.subtract(bigIntegerModPow) : bigIntegerModPow;
    }

    private static byte[] d(BigInteger bigInteger) {
        byte[] bArr = new byte[32];
        byte[] byteArray = bigInteger.toByteArray();
        System.arraycopy(byteArray, 0, bArr, 32 - byteArray.length, byteArray.length);
        for (int i10 = 0; i10 < 16; i10++) {
            byte b10 = bArr[i10];
            int i11 = 31 - i10;
            bArr[i10] = bArr[i11];
            bArr[i11] = b10;
        }
        return bArr;
    }
}
