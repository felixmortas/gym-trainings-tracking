package com.bumptech.glide.load.data;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f19060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f19061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private B2.b f19062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19063d;

    public c(OutputStream outputStream, B2.b bVar) {
        this(outputStream, bVar, 65536);
    }

    private void a() throws IOException {
        int i10 = this.f19063d;
        if (i10 > 0) {
            this.f19060a.write(this.f19061b, 0, i10);
            this.f19063d = 0;
        }
    }

    private void b() throws IOException {
        if (this.f19063d == this.f19061b.length) {
            a();
        }
    }

    private void d() {
        byte[] bArr = this.f19061b;
        if (bArr != null) {
            this.f19062c.c(bArr);
            this.f19061b = null;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            flush();
            this.f19060a.close();
            d();
        } catch (Throwable th) {
            this.f19060a.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        a();
        this.f19060a.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i10) throws IOException {
        byte[] bArr = this.f19061b;
        int i11 = this.f19063d;
        this.f19063d = i11 + 1;
        bArr[i11] = (byte) i10;
        b();
    }

    c(OutputStream outputStream, B2.b bVar, int i10) {
        this.f19060a = outputStream;
        this.f19062c = bVar;
        this.f19061b = (byte[]) bVar.d(i10, byte[].class);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f19063d;
            if (i15 == 0 && i13 >= this.f19061b.length) {
                this.f19060a.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f19061b.length - i15);
            System.arraycopy(bArr, i14, this.f19061b, this.f19063d, iMin);
            this.f19063d += iMin;
            i12 += iMin;
            b();
        } while (i12 < i11);
    }
}
