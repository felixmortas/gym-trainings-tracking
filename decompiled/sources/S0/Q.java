package S0;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f6629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6630b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6631c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6632d;

    public Q(byte[] bArr) {
        this.f6629a = bArr;
        this.f6630b = bArr.length;
    }

    private void a() {
        int i10;
        int i11 = this.f6631c;
        AbstractC2240a.g(i11 >= 0 && (i11 < (i10 = this.f6630b) || (i11 == i10 && this.f6632d == 0)));
    }

    public int b() {
        return (this.f6631c * 8) + this.f6632d;
    }

    public boolean c() {
        boolean z10 = (((this.f6629a[this.f6631c] & 255) >> this.f6632d) & 1) == 1;
        e(1);
        return z10;
    }

    public int d(int i10) {
        int i11 = this.f6631c;
        int iMin = Math.min(i10, 8 - this.f6632d);
        int i12 = i11 + 1;
        int i13 = ((this.f6629a[i11] & 255) >> this.f6632d) & (SetSpanOperation.SPAN_MAX_PRIORITY >> (8 - iMin));
        while (iMin < i10) {
            i13 |= (this.f6629a[i12] & 255) << iMin;
            iMin += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        e(i10);
        return i14;
    }

    public void e(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f6631c + i11;
        this.f6631c = i12;
        int i13 = this.f6632d + (i10 - (i11 * 8));
        this.f6632d = i13;
        if (i13 > 7) {
            this.f6631c = i12 + 1;
            this.f6632d = i13 - 8;
        }
        a();
    }
}
