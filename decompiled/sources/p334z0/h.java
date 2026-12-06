package p334z0;

import p191o0.N;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f39009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f39010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f39011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f39012d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f39013e;

    public h(String str, String str2, String str3, String str4, String str5) {
        this.f39009a = str;
        this.f39010b = str2;
        this.f39011c = str3;
        this.f39012d = str4;
        this.f39013e = str5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return N.c(this.f39009a, hVar.f39009a) && N.c(this.f39010b, hVar.f39010b) && N.c(this.f39011c, hVar.f39011c) && N.c(this.f39012d, hVar.f39012d) && N.c(this.f39013e, hVar.f39013e);
    }

    public int hashCode() {
        String str = this.f39009a;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f39010b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f39011c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f39012d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f39013e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
