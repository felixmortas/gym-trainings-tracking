package F7;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f2641b;

    public b(String rywToken, Long l10) {
        q.g(rywToken, "rywToken");
        this.f2640a = rywToken;
        this.f2641b = l10;
    }

    public final Long a() {
        return this.f2641b;
    }

    public final String b() {
        return this.f2640a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return q.b(this.f2640a, bVar.f2640a) && q.b(this.f2641b, bVar.f2641b);
    }

    public int hashCode() {
        int iHashCode = this.f2640a.hashCode() * 31;
        Long l10 = this.f2641b;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public String toString() {
        return "RywData(rywToken=" + this.f2640a + ", rywDelay=" + this.f2641b + ')';
    }
}
