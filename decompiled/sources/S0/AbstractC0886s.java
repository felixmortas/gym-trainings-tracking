package S0;

import java.io.EOFException;

/* JADX INFO: renamed from: S0.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0886s {
    public static void a(boolean z10, String str) throws p152l0.C {
        if (!z10) {
            throw p152l0.C.a(str, null);
        }
    }

    public static boolean b(InterfaceC0885q interfaceC0885q, byte[] bArr, int i10, int i11, boolean z10) throws EOFException {
        try {
            return interfaceC0885q.c(bArr, i10, i11, z10);
        } catch (EOFException e10) {
            if (z10) {
                return false;
            }
            throw e10;
        }
    }

    public static int c(InterfaceC0885q interfaceC0885q, byte[] bArr, int i10, int i11) {
        int i12 = 0;
        while (i12 < i11) {
            int i13 = interfaceC0885q.i(bArr, i10 + i12, i11 - i12);
            if (i13 == -1) {
                break;
            }
            i12 += i13;
        }
        return i12;
    }

    public static boolean d(InterfaceC0885q interfaceC0885q, byte[] bArr, int i10, int i11) {
        try {
            interfaceC0885q.readFully(bArr, i10, i11);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public static boolean e(InterfaceC0885q interfaceC0885q, int i10) {
        try {
            interfaceC0885q.j(i10);
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
