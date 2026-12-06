package A4;

import android.os.Handler;
import android.os.Looper;
import com.facebook.M;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.q;
import p312x4.b;
import p312x4.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f479a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set f480b = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f483e;

    /* JADX INFO: renamed from: A4.a$a, reason: collision with other inner class name */
    public static final class RunnableC0007a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Throwable f484a;

        RunnableC0007a(Throwable th) {
            this.f484a = th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.c(this)) {
                return;
            }
            try {
                throw new RuntimeException(this.f484a);
            } catch (Throwable th) {
                a.b(th, this);
            }
        }
    }

    private a() {
    }

    public static final void a() {
        f481c = true;
    }

    public static final void b(Throwable th, Object o10) {
        q.g(o10, "o");
        if (f481c) {
            f480b.add(o10);
            if (M.q()) {
                b.c(th);
                c.a.b(th, c.EnumC0657c.CrashShield).g();
            }
            d(th);
        }
    }

    public static final boolean c(Object o10) {
        q.g(o10, "o");
        return f480b.contains(o10);
    }

    public static final void d(Throwable th) {
        if (!f483e || f482d) {
            return;
        }
        f482d = true;
        new Handler(Looper.getMainLooper()).post(new RunnableC0007a(th));
    }
}
