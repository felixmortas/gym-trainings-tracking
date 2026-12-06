package p152l0;

import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f31482c = N.I0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f31483d = N.I0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f31484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31485b;

    public w(String str, String str2) {
        this.f31484a = N.W0(str);
        this.f31485b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            w wVar = (w) obj;
            if (N.c(this.f31484a, wVar.f31484a) && N.c(this.f31485b, wVar.f31485b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f31485b.hashCode() * 31;
        String str = this.f31484a;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
