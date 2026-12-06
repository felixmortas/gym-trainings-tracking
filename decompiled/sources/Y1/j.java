package Y1;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface j {

    public static final class a {
        public static i a(j jVar, m id) {
            kotlin.jvm.internal.q.g(id, "id");
            return jVar.a(id.b(), id.a());
        }

        public static void b(j jVar, m id) {
            kotlin.jvm.internal.q.g(id, "id");
            jVar.f(id.b(), id.a());
        }
    }

    i a(String str, int i10);

    i b(m mVar);

    List c();

    void d(i iVar);

    void e(m mVar);

    void f(String str, int i10);

    void g(String str);
}
