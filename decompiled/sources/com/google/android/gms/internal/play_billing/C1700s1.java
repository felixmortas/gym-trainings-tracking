package com.google.android.gms.internal.play_billing;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C1700s1 extends AbstractC1715v1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f21787e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f21788f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f21789g;

    C1700s1(byte[] bArr, int i10, int i11) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i11)));
        }
        this.f21787e = bArr;
        this.f21789g = 0;
        this.f21788f = i11;
    }

    public final void A(byte[] bArr, int i10, int i11) {
        try {
            System.arraycopy(bArr, 0, this.f21787e, this.f21789g, i11);
            this.f21789g += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C1705t1(this.f21789g, this.f21788f, i11, e10);
        }
    }

    public final void B(AbstractC1681o1 abstractC1681o1) throws C1705t1 {
        w(abstractC1681o1.e());
        abstractC1681o1.h(this);
    }

    public final void C(String str) throws C1705t1 {
        int i10 = this.f21789g;
        try {
            int iC = AbstractC1715v1.c(str.length() * 3);
            int iC2 = AbstractC1715v1.c(str.length());
            if (iC2 != iC) {
                w(F2.c(str));
                byte[] bArr = this.f21787e;
                int i11 = this.f21789g;
                this.f21789g = F2.b(str, bArr, i11, this.f21788f - i11);
                return;
            }
            int i12 = i10 + iC2;
            this.f21789g = i12;
            int iB = F2.b(str, this.f21787e, i12, this.f21788f - i12);
            this.f21789g = i10;
            w((iB - i10) - iC2);
            this.f21789g = iB;
        } catch (E2 e10) {
            this.f21789g = i10;
            f(str, e10);
        } catch (IndexOutOfBoundsException e11) {
            throw new C1705t1(e11);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final int h() {
        return this.f21788f - this.f21789g;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void i(byte b10) throws C1705t1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f21789g;
        try {
            int i11 = i10 + 1;
            try {
                this.f21787e[i10] = b10;
                this.f21789g = i11;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i11;
                throw new C1705t1(i10, this.f21788f, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e11) {
            indexOutOfBoundsException = e11;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void j(int i10, boolean z10) throws C1705t1 {
        w(i10 << 3);
        i(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void k(int i10, AbstractC1681o1 abstractC1681o1) throws C1705t1 {
        w((i10 << 3) | 2);
        B(abstractC1681o1);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void l(int i10, int i11) throws C1705t1 {
        w((i10 << 3) | 5);
        m(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void m(int i10) throws C1705t1 {
        int i11 = this.f21789g;
        try {
            byte[] bArr = this.f21787e;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f21789g = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C1705t1(i11, this.f21788f, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void n(int i10, long j10) throws C1705t1 {
        w((i10 << 3) | 1);
        o(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void o(long j10) throws C1705t1 {
        int i10 = this.f21789g;
        try {
            byte[] bArr = this.f21787e;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f21789g = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C1705t1(i10, this.f21788f, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void p(int i10, int i11) throws C1705t1 {
        w(i10 << 3);
        q(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void q(int i10) throws C1705t1 {
        if (i10 >= 0) {
            w(i10);
        } else {
            y(i10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void r(byte[] bArr, int i10, int i11) {
        A(bArr, 0, i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    final void s(int i10, InterfaceC1637f2 interfaceC1637f2, InterfaceC1687p2 interfaceC1687p2) throws C1705t1 {
        w((i10 << 3) | 2);
        w(((AbstractC1611a1) interfaceC1637f2).g(interfaceC1687p2));
        interfaceC1687p2.c(interfaceC1637f2, this.f21817a);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void t(int i10, String str) throws C1705t1 {
        w((i10 << 3) | 2);
        C(str);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void u(int i10, int i11) throws C1705t1 {
        w((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void v(int i10, int i11) throws C1705t1 {
        w(i10 << 3);
        w(i11);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void w(int i10) throws C1705t1 {
        int i11;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i12 = this.f21789g;
        while ((i10 & (-128)) != 0) {
            try {
                i11 = i12 + 1;
                try {
                    this.f21787e[i12] = (byte) (i10 | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                    i10 >>>= 7;
                    i12 = i11;
                } catch (IndexOutOfBoundsException e10) {
                    indexOutOfBoundsException = e10;
                    i12 = i11;
                    throw new C1705t1(i12, this.f21788f, 1, indexOutOfBoundsException);
                }
            } catch (IndexOutOfBoundsException e11) {
                indexOutOfBoundsException = e11;
                throw new C1705t1(i12, this.f21788f, 1, indexOutOfBoundsException);
            }
        }
        i11 = i12 + 1;
        this.f21787e[i12] = (byte) i10;
        this.f21789g = i11;
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void x(int i10, long j10) throws C1705t1 {
        w(i10 << 3);
        y(j10);
    }

    @Override // com.google.android.gms.internal.play_billing.AbstractC1715v1
    public final void y(long j10) throws C1705t1 {
        int i10;
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f21789g;
        if (!AbstractC1715v1.f21815c || this.f21788f - i11 < 10) {
            int i12 = i11;
            while ((j10 & (-128)) != 0) {
                try {
                    int i13 = i12 + 1;
                    try {
                        this.f21787e[i12] = (byte) (((int) j10) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH);
                        j10 >>>= 7;
                        i12 = i13;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i13;
                        throw new C1705t1(i12, this.f21788f, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                }
            }
            i10 = i12 + 1;
            try {
                this.f21787e[i12] = (byte) j10;
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
                i12 = i10;
                throw new C1705t1(i12, this.f21788f, 1, indexOutOfBoundsException);
            }
        } else {
            while ((j10 & (-128)) != 0) {
                C2.s(this.f21787e, i11, (byte) (((int) j10) | CipherStorageKeystoreAesGcm.IV.TAG_LENGTH));
                j10 >>>= 7;
                i11++;
            }
            i10 = i11 + 1;
            C2.s(this.f21787e, i11, (byte) j10);
        }
        this.f21789g = i10;
    }
}
