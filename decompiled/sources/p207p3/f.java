package p207p3;

import java.util.Collection;
import p194o3.j;

/* JADX INFO: loaded from: classes.dex */
public interface f {

    public interface a {
        long a();

        String getId();

        long getTimestamp();
    }

    public interface b {
        p181n3.a a(Object obj);

        void b(j jVar, Object obj);

        boolean e();
    }

    void a();

    void b();

    boolean c(String str, Object obj);

    b d(String str, Object obj);

    boolean e(String str, Object obj);

    p181n3.a f(String str, Object obj);

    Collection g();

    long h(a aVar);

    long i(String str);

    boolean isExternal();
}
