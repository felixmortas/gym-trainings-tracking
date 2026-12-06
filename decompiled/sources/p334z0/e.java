package p334z0;

import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38996a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f38997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38998c;

    public e(String str, String str2, String str3) {
        this.f38996a = str;
        this.f38997b = str2;
        this.f38998c = str3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (N.c(this.f38996a, eVar.f38996a) && N.c(this.f38997b, eVar.f38997b) && N.c(this.f38998c, eVar.f38998c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f38996a.hashCode() * 31;
        String str = this.f38997b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f38998c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }
}
