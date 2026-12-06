package p263t7;

import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f35970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f35971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f35972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f35973d;

    public b(int i10) {
        this(i10, i10);
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.f35971b * (this.f35970a + 1));
        for (int i10 = 0; i10 < this.f35971b; i10++) {
            for (int i11 = 0; i11 < this.f35970a; i11++) {
                sb2.append(e(i11, i10) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public void b() {
        int length = this.f35973d.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.f35973d[i10] = 0;
        }
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public b clone() {
        return new b(this.f35970a, this.f35971b, this.f35972c, (int[]) this.f35973d.clone());
    }

    public boolean e(int i10, int i11) {
        return ((this.f35973d[(i11 * this.f35972c) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f35970a == bVar.f35970a && this.f35971b == bVar.f35971b && this.f35972c == bVar.f35972c && Arrays.equals(this.f35973d, bVar.f35973d);
    }

    public int f() {
        return this.f35971b;
    }

    public int g() {
        return this.f35970a;
    }

    public void h(int i10, int i11) {
        int i12 = (i11 * this.f35972c) + (i10 / 32);
        int[] iArr = this.f35973d;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public int hashCode() {
        int i10 = this.f35970a;
        return (((((((i10 * 31) + i10) * 31) + this.f35971b) * 31) + this.f35972c) * 31) + Arrays.hashCode(this.f35973d);
    }

    public void j(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i13 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.f35971b || i14 > this.f35970a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i11 < i15) {
            int i16 = this.f35972c * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int[] iArr = this.f35973d;
                int i18 = (i17 / 32) + i16;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    public String k(String str, String str2) {
        return a(str, str2, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
    }

    public String toString() {
        return k("X ", "  ");
    }

    public b(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.f35970a = i10;
        this.f35971b = i11;
        int i12 = (i10 + 31) / 32;
        this.f35972c = i12;
        this.f35973d = new int[i12 * i11];
    }

    private b(int i10, int i11, int i12, int[] iArr) {
        this.f35970a = i10;
        this.f35971b = i11;
        this.f35972c = i12;
        this.f35973d = iArr;
    }
}
