package p230r0;

import java.io.InputStream;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class i extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f34925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k f34926b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f34930f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f34928d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f34929e = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f34927c = new byte[1];

    public i(g gVar, k kVar) {
        this.f34925a = gVar;
        this.f34926b = kVar;
    }

    private void a() {
        if (this.f34928d) {
            return;
        }
        this.f34925a.a(this.f34926b);
        this.f34928d = true;
    }

    public void b() {
        a();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f34929e) {
            return;
        }
        this.f34925a.close();
        this.f34929e = true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (read(this.f34927c) == -1) {
            return -1;
        }
        return this.f34927c[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        AbstractC2240a.g(!this.f34929e);
        a();
        int i12 = this.f34925a.read(bArr, i10, i11);
        if (i12 == -1) {
            return -1;
        }
        this.f34930f += (long) i12;
        return i12;
    }
}
