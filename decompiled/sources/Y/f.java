package Y;

import java.util.Map;
import kotlin.jvm.internal.q;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9624a;

        public a(String name) {
            q.g(name, "name");
            this.f9624a = name;
        }

        public final String a() {
            return this.f9624a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return q.b(this.f9624a, ((a) obj).f9624a);
            }
            return false;
        }

        public int hashCode() {
            return this.f9624a.hashCode();
        }

        public String toString() {
            return this.f9624a;
        }
    }

    public static final class b {
    }

    public abstract Map a();

    public abstract Object b(a aVar);

    public final c c() {
        return new c(L.z(a()), false);
    }

    public final f d() {
        return new c(L.z(a()), true);
    }
}
