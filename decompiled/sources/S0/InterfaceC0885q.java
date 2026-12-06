package S0;

import p152l0.InterfaceC2204k;

/* JADX INFO: renamed from: S0.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0885q extends InterfaceC2204k {
    int b(int i10);

    boolean c(byte[] bArr, int i10, int i11, boolean z10);

    void e();

    boolean f(byte[] bArr, int i10, int i11, boolean z10);

    long g();

    long getLength();

    long getPosition();

    void h(int i10);

    int i(byte[] bArr, int i10, int i11);

    void j(int i10);

    boolean k(int i10, boolean z10);

    void n(byte[] bArr, int i10, int i11);

    @Override // p152l0.InterfaceC2204k
    int read(byte[] bArr, int i10, int i11);

    void readFully(byte[] bArr, int i10, int i11);
}
