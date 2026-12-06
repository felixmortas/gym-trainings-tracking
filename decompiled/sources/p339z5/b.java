package p339z5;

import C5.a;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f39134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f39135b;

    b(a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f39134a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f39135b = map;
    }

    @Override // p339z5.f
    a e() {
        return this.f39134a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (this.f39134a.equals(fVar.e()) && this.f39135b.equals(fVar.h())) {
                return true;
            }
        }
        return false;
    }

    @Override // p339z5.f
    Map h() {
        return this.f39135b;
    }

    public int hashCode() {
        return ((this.f39134a.hashCode() ^ 1000003) * 1000003) ^ this.f39135b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f39134a + ", values=" + this.f39135b + "}";
    }
}
