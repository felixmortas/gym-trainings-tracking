package S5;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: S5.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0897i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f7175a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static w0 f7176b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static HandlerThread f7177c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Executor f7178d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f7179e = false;

    public static AbstractC0897i b(Context context) {
        synchronized (f7175a) {
            try {
                if (f7176b == null) {
                    f7176b = new w0(context.getApplicationContext(), f7179e ? c().getLooper() : context.getMainLooper(), f7178d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f7176b;
    }

    public static HandlerThread c() {
        synchronized (f7175a) {
            try {
                HandlerThread handlerThread = f7177c;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f7177c = handlerThread2;
                handlerThread2.start();
                return f7177c;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean a(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        return g(new r0(componentName, 4225), serviceConnection, str, null);
    }

    public void d(ComponentName componentName, ServiceConnection serviceConnection, String str) {
        e(new r0(componentName, 4225), serviceConnection, str);
    }

    protected abstract void e(r0 r0Var, ServiceConnection serviceConnection, String str);

    public final void f(String str, String str2, int i10, ServiceConnection serviceConnection, String str3, boolean z10) {
        e(new r0(str, str2, 4225, z10), serviceConnection, str3);
    }

    protected abstract boolean g(r0 r0Var, ServiceConnection serviceConnection, String str, Executor executor);
}
