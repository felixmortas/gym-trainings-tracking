package p243s0;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: s0.a$a, reason: collision with other inner class name */
    public static class C0623a extends IOException {
        public C0623a(String str) {
            super(str);
        }

        public C0623a(Throwable th) {
            super(th);
        }

        public C0623a(String str, Throwable th) {
            super(str, th);
        }
    }

    public interface b {
        void a(a aVar, i iVar);

        void d(a aVar, i iVar);

        void f(a aVar, i iVar, i iVar2);
    }

    File a(String str, long j10, long j11);

    void b(i iVar);

    l c(String str);

    i d(String str, long j10, long j11);

    void e(String str, m mVar);

    void f(i iVar);

    i g(String str, long j10, long j11);

    void h(File file, long j10);
}
