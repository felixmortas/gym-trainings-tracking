package L0;

import java.util.Arrays;
import p152l0.C2212t;
import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f4410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f4411k;

    public k(p230r0.g gVar, p230r0.k kVar, int i10, C2212t c2212t, int i11, Object obj, byte[] bArr) {
        super(gVar, kVar, i10, c2212t, i11, obj, -9223372036854775807L, -9223372036854775807L);
        this.f4410j = bArr == null ? N.f33114f : bArr;
    }

    private void h(int i10) {
        byte[] bArr = this.f4410j;
        if (bArr.length < i10 + 16384) {
            this.f4410j = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }

    @Override // O0.l.e
    public final void b() {
        this.f4411k = true;
    }

    protected abstract void f(byte[] bArr, int i10);

    public byte[] g() {
        return this.f4410j;
    }

    @Override // O0.l.e
    public final void load() {
        try {
            this.f4373i.a(this.f4366b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f4411k) {
                h(i11);
                i10 = this.f4373i.read(this.f4410j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f4411k) {
                f(this.f4410j, i11);
            }
        } finally {
            p230r0.j.a(this.f4373i);
        }
    }
}
