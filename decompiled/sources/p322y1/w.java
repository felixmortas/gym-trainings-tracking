package p322y1;

import java.util.Arrays;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f38815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f38816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f38817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f38818e;

    public w(int i10, int i11) {
        this.f38814a = i10;
        byte[] bArr = new byte[i11 + 3];
        this.f38817d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i10, int i11) {
        if (this.f38815b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f38817d;
            int length = bArr2.length;
            int i13 = this.f38818e;
            if (length < i13 + i12) {
                this.f38817d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f38817d, this.f38818e, i12);
            this.f38818e += i12;
        }
    }

    public boolean b(int i10) {
        if (!this.f38815b) {
            return false;
        }
        this.f38818e -= i10;
        this.f38815b = false;
        this.f38816c = true;
        return true;
    }

    public boolean c() {
        return this.f38816c;
    }

    public void d() {
        this.f38815b = false;
        this.f38816c = false;
    }

    public void e(int i10) {
        AbstractC2240a.g(!this.f38815b);
        boolean z10 = i10 == this.f38814a;
        this.f38815b = z10;
        if (z10) {
            this.f38818e = 3;
            this.f38816c = false;
        }
    }
}
