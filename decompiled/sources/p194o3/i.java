package p194o3;

import android.net.Uri;
import p285v3.k;

/* JADX INFO: loaded from: classes.dex */
public class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f33346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final boolean f33347b;

    public i(String str) {
        this(str, false);
    }

    @Override // p194o3.d
    public String a() {
        return this.f33346a;
    }

    @Override // p194o3.d
    public boolean b(Uri uri) {
        return this.f33346a.contains(uri.toString());
    }

    @Override // p194o3.d
    public boolean c() {
        return this.f33347b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f33346a.equals(((i) obj).f33346a);
        }
        return false;
    }

    public int hashCode() {
        return this.f33346a.hashCode();
    }

    public String toString() {
        return this.f33346a;
    }

    public i(String str, boolean z10) {
        this.f33346a = (String) k.g(str);
        this.f33347b = z10;
    }
}
