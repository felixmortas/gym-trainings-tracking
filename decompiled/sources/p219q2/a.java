package p219q2;

import android.util.Log;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f34701a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f34702b = 5;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f34703c = true;

    private a() {
    }

    public static final void a(String tag, String msg) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        if (f34702b <= 3) {
            Log.d(d(tag), c(msg));
        }
    }

    public static final void b(String tag, String msg) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        if (f34702b <= 6) {
            Log.e(d(tag), c(msg));
        }
    }

    private static final String c(String str) {
        if (!f34703c) {
            return str;
        }
        return "[" + Thread.currentThread().getName() + "] " + str;
    }

    private static final String d(String str) {
        return "RNV" + str;
    }

    public static final void e(int i10, boolean z10) {
        f34702b = i10;
        f34703c = z10;
    }

    public static final void f(String tag, String msg) {
        q.g(tag, "tag");
        q.g(msg, "msg");
        if (f34702b <= 5) {
            Log.w(d(tag), c(msg));
        }
    }
}
