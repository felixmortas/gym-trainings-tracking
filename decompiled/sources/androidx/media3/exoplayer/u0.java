package androidx.media3.exoplayer;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p152l0.C2212t;

/* JADX INFO: loaded from: classes.dex */
public interface u0 {

    public interface a {
        void a(t0 t0Var);
    }

    static int C(int i10, int i11, int i12, int i13, int i14, int i15) {
        return i10 | i11 | i12 | i13 | i14 | i15;
    }

    static int E(int i10) {
        return i10 & 64;
    }

    static int Q(int i10) {
        return i10 & 7;
    }

    static int k(int i10) {
        return i10 & 384;
    }

    static boolean l(int i10, boolean z10) {
        int iQ = Q(i10);
        if (iQ != 4) {
            return z10 && iQ == 3;
        }
        return true;
    }

    static int n(int i10, int i11, int i12, int i13, int i14) {
        return C(i10, i11, i12, i13, i14, 0);
    }

    static int o(int i10, int i11, int i12, int i13) {
        return C(i10, i11, i12, 0, CipherStorageKeystoreAesGcm.IV.TAG_LENGTH, i13);
    }

    static int p(int i10) {
        return i10 & 32;
    }

    static int r(int i10) {
        return i10 & 24;
    }

    static int s(int i10) {
        return o(i10, 0, 0, 0);
    }

    static int x(int i10) {
        return i10 & 3584;
    }

    void G(a aVar);

    int L();

    int a(C2212t c2212t);

    int g();

    String getName();

    void i();
}
