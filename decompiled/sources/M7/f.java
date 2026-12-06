package M7;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    public static final class a extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f4778a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g result) {
            super(null);
            q.g(result, "result");
            this.f4778a = result;
        }

        public final g a() {
            return this.f4778a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && q.b(this.f4778a, ((a) obj).f4778a);
        }

        public int hashCode() {
            return this.f4778a.hashCode();
        }

        public String toString() {
            return "Success(result=" + this.f4778a + ')';
        }
    }

    public static final class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4779a = new b();

        private b() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return 259983066;
        }

        public String toString() {
            return "Unavailable";
        }
    }

    public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private f() {
    }
}
