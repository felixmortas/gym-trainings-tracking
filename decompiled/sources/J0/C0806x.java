package J0;

import android.net.Uri;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.util.Map;
import p191o0.AbstractC2240a;

/* JADX INFO: renamed from: J0.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0806x implements p230r0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p230r0.g f4098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f4101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f4102e;

    /* JADX INFO: renamed from: J0.x$a */
    public interface a {
        void a(p191o0.B b10);
    }

    public C0806x(p230r0.g gVar, int i10, a aVar) {
        AbstractC2240a.a(i10 > 0);
        this.f4098a = gVar;
        this.f4099b = i10;
        this.f4100c = aVar;
        this.f4101d = new byte[1];
        this.f4102e = i10;
    }

    private boolean o() {
        if (this.f4098a.read(this.f4101d, 0, 1) == -1) {
            return false;
        }
        int i10 = (this.f4101d[0] & SetSpanOperation.SPAN_MAX_PRIORITY) << 4;
        if (i10 == 0) {
            return true;
        }
        byte[] bArr = new byte[i10];
        int i11 = i10;
        int i12 = 0;
        while (i11 > 0) {
            int i13 = this.f4098a.read(bArr, i12, i11);
            if (i13 == -1) {
                return false;
            }
            i12 += i13;
            i11 -= i13;
        }
        while (i10 > 0 && bArr[i10 - 1] == 0) {
            i10--;
        }
        if (i10 > 0) {
            this.f4100c.a(new p191o0.B(bArr, i10));
        }
        return true;
    }

    @Override // p230r0.g
    public long a(p230r0.k kVar) {
        throw new UnsupportedOperationException();
    }

    @Override // p230r0.g
    public void close() {
        throw new UnsupportedOperationException();
    }

    @Override // p230r0.g
    public Map d() {
        return this.f4098a.d();
    }

    @Override // p230r0.g
    public Uri l() {
        return this.f4098a.l();
    }

    @Override // p230r0.g
    public void m(p230r0.C c10) {
        AbstractC2240a.e(c10);
        this.f4098a.m(c10);
    }

    @Override // p152l0.InterfaceC2204k
    public int read(byte[] bArr, int i10, int i11) {
        if (this.f4102e == 0) {
            if (!o()) {
                return -1;
            }
            this.f4102e = this.f4099b;
        }
        int i12 = this.f4098a.read(bArr, i10, Math.min(this.f4102e, i11));
        if (i12 != -1) {
            this.f4102e -= i12;
        }
        return i12;
    }
}
