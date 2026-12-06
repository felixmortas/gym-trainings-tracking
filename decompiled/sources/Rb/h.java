package Rb;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface h {

    public static final class a {
        public static b a(h hVar) {
            return new b(hVar);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final h f6544a;

        public b(h match) {
            kotlin.jvm.internal.q.g(match, "match");
            this.f6544a = match;
        }

        public final h a() {
            return this.f6544a;
        }
    }

    b a();

    List b();

    Ob.g c();

    String getValue();

    h next();
}
