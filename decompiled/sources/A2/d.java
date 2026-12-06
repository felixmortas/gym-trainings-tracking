package A2;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
final class d implements p323y2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p323y2.f f255b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p323y2.f f256c;

    d(p323y2.f fVar, p323y2.f fVar2) {
        this.f255b = fVar;
        this.f256c = fVar2;
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f255b.equals(dVar.f255b) && this.f256c.equals(dVar.f256c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        return (this.f255b.hashCode() * 31) + this.f256c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f255b + ", signature=" + this.f256c + '}';
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f255b.updateDiskCacheKey(messageDigest);
        this.f256c.updateDiskCacheKey(messageDigest);
    }
}
