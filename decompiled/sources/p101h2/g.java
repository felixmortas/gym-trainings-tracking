package p101h2;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    public static final class a extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f29297a = new a();

        private a() {
            super(null);
        }
    }

    public static final class b extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Throwable f29298a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable error) {
            super(null);
            q.g(error, "error");
            this.f29298a = error;
        }

        public final Throwable a() {
            return this.f29298a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && q.b(this.f29298a, ((b) obj).f29298a);
        }

        public int hashCode() {
            return this.f29298a.hashCode();
        }

        public String toString() {
            return "Failure(error=" + this.f29298a + ")";
        }
    }

    public static final class c extends g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f29299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f29300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f29301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f29302d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String code, String id_token, String state, String user) {
            super(null);
            q.g(code, "code");
            q.g(id_token, "id_token");
            q.g(state, "state");
            q.g(user, "user");
            this.f29299a = code;
            this.f29300b = id_token;
            this.f29301c = state;
            this.f29302d = user;
        }

        public final String a() {
            return this.f29299a;
        }

        public final String b() {
            return this.f29300b;
        }

        public final String c() {
            return this.f29301c;
        }

        public final String d() {
            return this.f29302d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return q.b(this.f29299a, cVar.f29299a) && q.b(this.f29300b, cVar.f29300b) && q.b(this.f29301c, cVar.f29301c) && q.b(this.f29302d, cVar.f29302d);
        }

        public int hashCode() {
            return (((((this.f29299a.hashCode() * 31) + this.f29300b.hashCode()) * 31) + this.f29301c.hashCode()) * 31) + this.f29302d.hashCode();
        }

        public String toString() {
            return "Success(code=" + this.f29299a + ", id_token=" + this.f29300b + ", state=" + this.f29301c + ", user=" + this.f29302d + ")";
        }
    }

    public /* synthetic */ g(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private g() {
    }
}
