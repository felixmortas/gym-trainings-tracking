package O3;

import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f5397a;

    /* JADX INFO: renamed from: O3.a$a, reason: collision with other inner class name */
    public interface InterfaceC0111a {
        void release();
    }

    public static synchronized a b() {
        try {
            if (f5397a == null) {
                f5397a = new b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f5397a;
    }

    static boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public abstract void a(InterfaceC0111a interfaceC0111a);

    public abstract void d(InterfaceC0111a interfaceC0111a);
}
