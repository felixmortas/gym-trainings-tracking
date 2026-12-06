package p228qb;

import X9.g;

/* JADX INFO: loaded from: classes2.dex */
final class a extends c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f34775j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final g f34776k;

    a(String str, g gVar) {
        this.f34775j = str;
        if (gVar == null) {
            throw new NullPointerException("Null attributes");
        }
        this.f34776k = gVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str = this.f34775j;
            if (str != null ? str.equals(cVar.h()) : cVar.h() == null) {
                if (this.f34776k.equals(cVar.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p228qb.c
    public g f() {
        return this.f34776k;
    }

    @Override // p228qb.c
    public String h() {
        return this.f34775j;
    }

    public int hashCode() {
        String str = this.f34775j;
        return (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f34776k.hashCode();
    }

    public String toString() {
        return "Resource{schemaUrl=" + this.f34775j + ", attributes=" + this.f34776k + "}";
    }
}
