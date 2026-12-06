package F4;

import com.facebook.C1378a;
import com.facebook.C1422n;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1378a f2336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C1422n f2337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f2338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f2339d;

    public G(C1378a accessToken, C1422n c1422n, Set recentlyGrantedPermissions, Set recentlyDeniedPermissions) {
        kotlin.jvm.internal.q.g(accessToken, "accessToken");
        kotlin.jvm.internal.q.g(recentlyGrantedPermissions, "recentlyGrantedPermissions");
        kotlin.jvm.internal.q.g(recentlyDeniedPermissions, "recentlyDeniedPermissions");
        this.f2336a = accessToken;
        this.f2337b = c1422n;
        this.f2338c = recentlyGrantedPermissions;
        this.f2339d = recentlyDeniedPermissions;
    }

    public final C1378a a() {
        return this.f2336a;
    }

    public final Set b() {
        return this.f2339d;
    }

    public final Set c() {
        return this.f2338c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g10 = (G) obj;
        return kotlin.jvm.internal.q.b(this.f2336a, g10.f2336a) && kotlin.jvm.internal.q.b(this.f2337b, g10.f2337b) && kotlin.jvm.internal.q.b(this.f2338c, g10.f2338c) && kotlin.jvm.internal.q.b(this.f2339d, g10.f2339d);
    }

    public int hashCode() {
        int iHashCode = this.f2336a.hashCode() * 31;
        C1422n c1422n = this.f2337b;
        return ((((iHashCode + (c1422n == null ? 0 : c1422n.hashCode())) * 31) + this.f2338c.hashCode()) * 31) + this.f2339d.hashCode();
    }

    public String toString() {
        return "LoginResult(accessToken=" + this.f2336a + ", authenticationToken=" + this.f2337b + ", recentlyGrantedPermissions=" + this.f2338c + ", recentlyDeniedPermissions=" + this.f2339d + ')';
    }
}
