package p263t7;

import com.amazon.a.a.o.c.a.b;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f35968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35969b;

    public a() {
        this.f35969b = 0;
        this.f35968a = new int[1];
    }

    private void f(int i10) {
        if (i10 > (this.f35968a.length << 5)) {
            int[] iArrK = k(i10);
            int[] iArr = this.f35968a;
            System.arraycopy(iArr, 0, iArrK, 0, iArr.length);
            this.f35968a = iArrK;
        }
    }

    private static int[] k(int i10) {
        return new int[(i10 + 31) / 32];
    }

    public void a(boolean z10) {
        f(this.f35969b + 1);
        if (z10) {
            int[] iArr = this.f35968a;
            int i10 = this.f35969b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f35969b++;
    }

    public void b(a aVar) {
        int i10 = aVar.f35969b;
        f(this.f35969b + i10);
        for (int i11 = 0; i11 < i10; i11++) {
            a(aVar.g(i11));
        }
    }

    public void c(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        f(this.f35969b + i11);
        while (i11 > 0) {
            boolean z10 = true;
            if (((i10 >> (i11 - 1)) & 1) != 1) {
                z10 = false;
            }
            a(z10);
            i11--;
        }
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public a clone() {
        return new a((int[]) this.f35968a.clone(), this.f35969b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f35969b == aVar.f35969b && Arrays.equals(this.f35968a, aVar.f35968a);
    }

    public boolean g(int i10) {
        return ((1 << (i10 & 31)) & this.f35968a[i10 / 32]) != 0;
    }

    public int h() {
        return this.f35969b;
    }

    public int hashCode() {
        return (this.f35969b * 31) + Arrays.hashCode(this.f35968a);
    }

    public int j() {
        return (this.f35969b + 7) / 8;
    }

    public void l(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < 8; i15++) {
                if (g(i10)) {
                    i14 |= 1 << (7 - i15);
                }
                i10++;
            }
            bArr[i11 + i13] = (byte) i14;
        }
    }

    public void m(a aVar) {
        if (this.f35969b != aVar.f35969b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f35968a;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = iArr[i10] ^ aVar.f35968a[i10];
            i10++;
        }
    }

    public String toString() {
        int i10 = this.f35969b;
        StringBuilder sb2 = new StringBuilder(i10 + (i10 / 8) + 1);
        for (int i11 = 0; i11 < this.f35969b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(g(i11) ? 'X' : b.f17916a);
        }
        return sb2.toString();
    }

    a(int[] iArr, int i10) {
        this.f35968a = iArr;
        this.f35969b = i10;
    }
}
