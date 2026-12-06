package P5;

import S5.A0;
import S5.AbstractC0905q;
import S5.b0;
import android.os.RemoteException;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
abstract class z extends A0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5780a;

    protected z(byte[] bArr) {
        AbstractC0905q.a(bArr.length == 25);
        this.f5780a = Arrays.hashCode(bArr);
    }

    protected static byte[] b(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e10) {
            throw new AssertionError(e10);
        }
    }

    public final boolean equals(Object obj) {
        p007a6.a aVarL;
        if (obj != null && (obj instanceof b0)) {
            try {
                b0 b0Var = (b0) obj;
                if (b0Var.j() == this.f5780a && (aVarL = b0Var.l()) != null) {
                    return Arrays.equals(i0(), (byte[]) p007a6.b.c(aVarL));
                }
                return false;
            } catch (RemoteException e10) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e10);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5780a;
    }

    abstract byte[] i0();

    @Override // S5.b0
    public final int j() {
        return this.f5780a;
    }

    @Override // S5.b0
    public final p007a6.a l() {
        return p007a6.b.i0(i0());
    }
}
