package R2;

import S2.k;
import java.security.MessageDigest;
import p323y2.f;

/* JADX INFO: loaded from: classes.dex */
public final class d implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f6368b;

    public d(Object obj) {
        this.f6368b = k.d(obj);
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f6368b.equals(((d) obj).f6368b);
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        return this.f6368b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f6368b + '}';
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(this.f6368b.toString().getBytes(f.f38851a));
    }
}
