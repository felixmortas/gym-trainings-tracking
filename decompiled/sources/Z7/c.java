package Z7;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f10112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10113b;

    public c(b level, String entry) {
        q.g(level, "level");
        q.g(entry, "entry");
        this.f10112a = level;
        this.f10113b = entry;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f10112a == cVar.f10112a && q.b(this.f10113b, cVar.f10113b);
    }

    public int hashCode() {
        return (this.f10112a.hashCode() * 31) + this.f10113b.hashCode();
    }

    public String toString() {
        return "OneSignalLogEvent(level=" + this.f10112a + ", entry=" + this.f10113b + ')';
    }
}
