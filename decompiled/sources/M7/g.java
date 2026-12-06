package M7;

import java.util.List;
import jc.v;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f4780c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f4781d = new g(AbstractC2399p.k(), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f4782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f4783b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public g(List<String> enabledKeys, v vVar) {
        q.g(enabledKeys, "enabledKeys");
        this.f4782a = enabledKeys;
        this.f4783b = vVar;
    }

    public final List a() {
        return this.f4782a;
    }

    public final v b() {
        return this.f4783b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return q.b(this.f4782a, gVar.f4782a) && q.b(this.f4783b, gVar.f4783b);
    }

    public int hashCode() {
        int iHashCode = this.f4782a.hashCode() * 31;
        v vVar = this.f4783b;
        return iHashCode + (vVar == null ? 0 : vVar.hashCode());
    }

    public String toString() {
        return "RemoteFeatureFlagsResult(enabledKeys=" + this.f4782a + ", metadata=" + this.f4783b + ')';
    }
}
