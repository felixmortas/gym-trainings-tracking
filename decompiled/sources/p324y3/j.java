package p324y3;

import java.io.InputStream;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class j extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final h f38872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f38873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f38874c;

    public j(h hVar) {
        k.b(Boolean.valueOf(!hVar.isClosed()));
        this.f38872a = (h) k.g(hVar);
        this.f38873b = 0;
        this.f38874c = 0;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f38872a.size() - this.f38873b;
    }

    @Override // java.io.InputStream
    public void mark(int i10) {
        this.f38874c = this.f38873b;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public int read() {
        if (available() <= 0) {
            return -1;
        }
        h hVar = this.f38872a;
        int i10 = this.f38873b;
        this.f38873b = i10 + 1;
        return hVar.l(i10) & 255;
    }

    @Override // java.io.InputStream
    public void reset() {
        this.f38873b = this.f38874c;
    }

    @Override // java.io.InputStream
    public long skip(long j10) {
        k.b(Boolean.valueOf(j10 >= 0));
        int iMin = Math.min((int) j10, available());
        this.f38873b += iMin;
        return iMin;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i10, int i11) {
        if (i10 >= 0 && i11 >= 0 && i10 + i11 <= bArr.length) {
            int iAvailable = available();
            if (iAvailable <= 0) {
                return -1;
            }
            if (i11 <= 0) {
                return 0;
            }
            int iMin = Math.min(iAvailable, i11);
            this.f38872a.c(this.f38873b, bArr, i10, iMin);
            this.f38873b += iMin;
            return iMin;
        }
        throw new ArrayIndexOutOfBoundsException("length=" + bArr.length + "; regionStart=" + i10 + "; regionLength=" + i11);
    }
}
