package p194o3;

import android.net.Uri;
import java.util.List;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class f implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f33343a;

    public f(List list) {
        this.f33343a = (List) k.g(list);
    }

    @Override // p194o3.d
    public String a() {
        return ((d) this.f33343a.get(0)).a();
    }

    @Override // p194o3.d
    public boolean b(Uri uri) {
        for (int i10 = 0; i10 < this.f33343a.size(); i10++) {
            if (((d) this.f33343a.get(i10)).b(uri)) {
                return true;
            }
        }
        return false;
    }

    @Override // p194o3.d
    public boolean c() {
        return false;
    }

    public List d() {
        return this.f33343a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f33343a.equals(((f) obj).f33343a);
        }
        return false;
    }

    public int hashCode() {
        return this.f33343a.hashCode();
    }

    public String toString() {
        return "MultiCacheKey:" + this.f33343a.toString();
    }
}
