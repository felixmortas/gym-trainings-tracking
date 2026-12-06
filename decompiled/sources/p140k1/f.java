package p140k1;

import S0.InterfaceC0885q;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p191o0.B;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final B f30774a = new B(8);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30775b;

    private long a(InterfaceC0885q interfaceC0885q) {
        int i10 = 0;
        interfaceC0885q.n(this.f30774a.e(), 0, 1);
        int i11 = this.f30774a.e()[0] & 255;
        if (i11 == 0) {
            return Long.MIN_VALUE;
        }
        int i12 = CipherStorageKeystoreAesGcm.IV.TAG_LENGTH;
        int i13 = 0;
        while ((i11 & i12) == 0) {
            i12 >>= 1;
            i13++;
        }
        int i14 = i11 & (~i12);
        interfaceC0885q.n(this.f30774a.e(), 1, i13);
        while (i10 < i13) {
            i10++;
            i14 = (this.f30774a.e()[i10] & 255) + (i14 << 8);
        }
        this.f30775b += i13 + 1;
        return i14;
    }

    public boolean b(InterfaceC0885q interfaceC0885q) {
        long length = interfaceC0885q.getLength();
        long j10 = 1024;
        if (length != -1 && length <= 1024) {
            j10 = length;
        }
        int i10 = (int) j10;
        interfaceC0885q.n(this.f30774a.e(), 0, 4);
        long J10 = this.f30774a.J();
        this.f30775b = 4;
        while (J10 != 440786851) {
            int i11 = this.f30775b + 1;
            this.f30775b = i11;
            if (i11 == i10) {
                return false;
            }
            interfaceC0885q.n(this.f30774a.e(), 0, 1);
            J10 = ((J10 << 8) & (-256)) | ((long) (this.f30774a.e()[0] & 255));
        }
        long jA = a(interfaceC0885q);
        long j11 = this.f30775b;
        if (jA != Long.MIN_VALUE && (length == -1 || j11 + jA < length)) {
            while (true) {
                int i12 = this.f30775b;
                long j12 = j11 + jA;
                if (i12 < j12) {
                    if (a(interfaceC0885q) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jA2 = a(interfaceC0885q);
                    if (jA2 < 0 || jA2 > 2147483647L) {
                        return false;
                    }
                    if (jA2 != 0) {
                        int i13 = (int) jA2;
                        interfaceC0885q.h(i13);
                        this.f30775b += i13;
                    }
                } else if (i12 == j12) {
                    return true;
                }
            }
        }
        return false;
    }
}
