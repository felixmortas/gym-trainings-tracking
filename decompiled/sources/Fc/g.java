package Fc;

import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public interface g {

    public static class a {
        public static g a() {
            return Gc.a.a() ? Gc.a.b().f3318a : new b();
        }
    }

    public static class b implements g {
        @Override // Fc.g
        public void a(Level level, String str, Throwable th) {
            System.out.println("[" + level + "] " + str);
            th.printStackTrace(System.out);
        }

        @Override // Fc.g
        public void b(Level level, String str) {
            System.out.println("[" + level + "] " + str);
        }
    }

    void a(Level level, String str, Throwable th);

    void b(Level level, String str);
}
