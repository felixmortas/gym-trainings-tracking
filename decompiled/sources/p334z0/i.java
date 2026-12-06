package p334z0;

import android.net.Uri;
import p191o0.J;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f39014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f39015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f39016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f39017d;

    public i(String str, long j10, long j11) {
        this.f39016c = str == null ? "" : str;
        this.f39014a = j10;
        this.f39015b = j11;
    }

    public i a(i iVar, String str) {
        String strC = c(str);
        i iVar2 = null;
        if (iVar != null && strC.equals(iVar.c(str))) {
            long j10 = this.f39015b;
            if (j10 != -1) {
                long j11 = this.f39014a;
                if (j11 + j10 == iVar.f39014a) {
                    long j12 = iVar.f39015b;
                    return new i(strC, j11, j12 != -1 ? j10 + j12 : -1L);
                }
            }
            long j13 = iVar.f39015b;
            if (j13 != -1) {
                long j14 = iVar.f39014a;
                if (j14 + j13 == this.f39014a) {
                    iVar2 = new i(strC, j14, j10 != -1 ? j13 + j10 : -1L);
                }
            }
        }
        return iVar2;
    }

    public Uri b(String str) {
        return J.f(str, this.f39016c);
    }

    public String c(String str) {
        return J.e(str, this.f39016c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && i.class == obj.getClass()) {
            i iVar = (i) obj;
            if (this.f39014a == iVar.f39014a && this.f39015b == iVar.f39015b && this.f39016c.equals(iVar.f39016c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        if (this.f39017d == 0) {
            this.f39017d = ((((527 + ((int) this.f39014a)) * 31) + ((int) this.f39015b)) * 31) + this.f39016c.hashCode();
        }
        return this.f39017d;
    }

    public String toString() {
        return "RangedUri(referenceUri=" + this.f39016c + ", start=" + this.f39014a + ", length=" + this.f39015b + ")";
    }
}
