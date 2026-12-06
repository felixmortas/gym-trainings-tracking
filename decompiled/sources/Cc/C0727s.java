package Cc;

import java.io.RandomAccessFile;

/* JADX INFO: renamed from: Cc.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0727s extends AbstractC0719j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final RandomAccessFile f1495e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0727s(boolean z10, RandomAccessFile randomAccessFile) {
        super(z10);
        kotlin.jvm.internal.q.g(randomAccessFile, "randomAccessFile");
        this.f1495e = randomAccessFile;
    }

    @Override // Cc.AbstractC0719j
    protected synchronized int M(long j10, byte[] array, int i10, int i11) {
        kotlin.jvm.internal.q.g(array, "array");
        this.f1495e.seek(j10);
        int i12 = 0;
        while (i12 < i11) {
            int i13 = this.f1495e.read(array, i10, i11 - i12);
            if (i13 == -1) {
                if (i12 != 0) {
                    break;
                }
                return -1;
            }
            i12 += i13;
        }
        return i12;
    }

    @Override // Cc.AbstractC0719j
    protected synchronized long V() {
        return this.f1495e.length();
    }

    @Override // Cc.AbstractC0719j
    protected synchronized void X(long j10, byte[] array, int i10, int i11) {
        kotlin.jvm.internal.q.g(array, "array");
        this.f1495e.seek(j10);
        this.f1495e.write(array, i10, i11);
    }

    @Override // Cc.AbstractC0719j
    protected synchronized void o() {
        this.f1495e.close();
    }

    @Override // Cc.AbstractC0719j
    protected synchronized void v() {
        this.f1495e.getFD().sync();
    }
}
