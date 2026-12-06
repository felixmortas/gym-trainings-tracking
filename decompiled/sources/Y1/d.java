package Y1;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Long f9677b;

    public d(String key, Long l10) {
        kotlin.jvm.internal.q.g(key, "key");
        this.f9676a = key;
        this.f9677b = l10;
    }

    public final String a() {
        return this.f9676a;
    }

    public final Long b() {
        return this.f9677b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.q.b(this.f9676a, dVar.f9676a) && kotlin.jvm.internal.q.b(this.f9677b, dVar.f9677b);
    }

    public int hashCode() {
        int iHashCode = this.f9676a.hashCode() * 31;
        Long l10 = this.f9677b;
        return iHashCode + (l10 == null ? 0 : l10.hashCode());
    }

    public String toString() {
        return "Preference(key=" + this.f9676a + ", value=" + this.f9677b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(String key, boolean z10) {
        this(key, Long.valueOf(z10 ? 1L : 0L));
        kotlin.jvm.internal.q.g(key, "key");
    }
}
