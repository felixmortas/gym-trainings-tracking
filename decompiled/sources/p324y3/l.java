package p324y3;

import java.io.InputStream;
import java.io.OutputStream;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f38876b;

    public l(a aVar) {
        this(aVar, 16384);
    }

    public long a(InputStream inputStream, OutputStream outputStream) {
        byte[] bArr = (byte[]) this.f38876b.get(this.f38875a);
        long j10 = 0;
        while (true) {
            try {
                int i10 = inputStream.read(bArr, 0, this.f38875a);
                if (i10 == -1) {
                    this.f38876b.release(bArr);
                    return j10;
                }
                outputStream.write(bArr, 0, i10);
                j10 += (long) i10;
            } catch (Throwable th) {
                this.f38876b.release(bArr);
                throw th;
            }
        }
    }

    public l(a aVar, int i10) {
        k.b(Boolean.valueOf(i10 > 0));
        this.f38875a = i10;
        this.f38876b = aVar;
    }
}
