package p096gb;

/* JADX INFO: renamed from: gb.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
final class C2020c extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s f28748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f28750c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f28751d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f28752e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f28753f;

    C2020c(s sVar, String str, String str2, String str3, String str4, String str5) {
        this.f28748a = sVar;
        this.f28749b = str;
        this.f28750c = str2;
        this.f28751d = str3;
        this.f28752e = str4;
        this.f28753f = str5;
    }

    @Override // p096gb.q
    public String c() {
        return this.f28749b;
    }

    @Override // p096gb.q
    public s d() {
        return this.f28748a;
    }

    @Override // p096gb.q
    public String e() {
        return this.f28750c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q) {
            q qVar = (q) obj;
            s sVar = this.f28748a;
            if (sVar != null ? sVar.equals(qVar.d()) : qVar.d() == null) {
                String str = this.f28749b;
                if (str != null ? str.equals(qVar.c()) : qVar.c() == null) {
                    String str2 = this.f28750c;
                    if (str2 != null ? str2.equals(qVar.e()) : qVar.e() == null) {
                        String str3 = this.f28751d;
                        if (str3 != null ? str3.equals(qVar.f()) : qVar.f() == null) {
                            String str4 = this.f28752e;
                            if (str4 != null ? str4.equals(qVar.h()) : qVar.h() == null) {
                                String str5 = this.f28753f;
                                if (str5 != null ? str5.equals(qVar.g()) : qVar.g() == null) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p096gb.q
    public String f() {
        return this.f28751d;
    }

    @Override // p096gb.q
    public String g() {
        return this.f28753f;
    }

    @Override // p096gb.q
    public String h() {
        return this.f28752e;
    }

    public int hashCode() {
        s sVar = this.f28748a;
        int iHashCode = ((sVar == null ? 0 : sVar.hashCode()) ^ 1000003) * 1000003;
        String str = this.f28749b;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f28750c;
        int iHashCode3 = (iHashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f28751d;
        int iHashCode4 = (iHashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f28752e;
        int iHashCode5 = (iHashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f28753f;
        return iHashCode5 ^ (str5 != null ? str5.hashCode() : 0);
    }
}
