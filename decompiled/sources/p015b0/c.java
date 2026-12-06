package p015b0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f16815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected ByteBuffer f16816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f16817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f16818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    d f16819e = d.a();

    protected int a(int i10) {
        return i10 + this.f16816b.getInt(i10);
    }

    protected int b(int i10) {
        if (i10 < this.f16818d) {
            return this.f16816b.getShort(this.f16817c + i10);
        }
        return 0;
    }

    protected void c(int i10, ByteBuffer byteBuffer) {
        this.f16816b = byteBuffer;
        if (byteBuffer == null) {
            this.f16815a = 0;
            this.f16817c = 0;
            this.f16818d = 0;
        } else {
            this.f16815a = i10;
            int i11 = i10 - byteBuffer.getInt(i10);
            this.f16817c = i11;
            this.f16818d = this.f16816b.getShort(i11);
        }
    }

    protected int d(int i10) {
        int i11 = i10 + this.f16815a;
        return i11 + this.f16816b.getInt(i11) + 4;
    }

    protected int e(int i10) {
        int i11 = i10 + this.f16815a;
        return this.f16816b.getInt(i11 + this.f16816b.getInt(i11));
    }
}
