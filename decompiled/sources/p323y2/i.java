package p323y2;

import S2.b;
import java.security.MessageDigest;
import p242s.a;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f38858b = new b();

    private static void e(h hVar, Object obj, MessageDigest messageDigest) {
        hVar.g(obj, messageDigest);
    }

    public Object a(h hVar) {
        return this.f38858b.containsKey(hVar) ? this.f38858b.get(hVar) : hVar.c();
    }

    public void b(i iVar) {
        this.f38858b.g(iVar.f38858b);
    }

    public i c(h hVar) {
        this.f38858b.remove(hVar);
        return this;
    }

    public i d(h hVar, Object obj) {
        this.f38858b.put(hVar, obj);
        return this;
    }

    @Override // p323y2.f
    public boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f38858b.equals(((i) obj).f38858b);
        }
        return false;
    }

    @Override // p323y2.f
    public int hashCode() {
        return this.f38858b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f38858b + '}';
    }

    @Override // p323y2.f
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        for (int i10 = 0; i10 < this.f38858b.size(); i10++) {
            e((h) this.f38858b.f(i10), this.f38858b.j(i10), messageDigest);
        }
    }
}
