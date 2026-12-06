package V2;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: renamed from: V2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1000d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1000d f8655a = new C1000d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f8656b = C1000d.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock f8657c = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f8658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile boolean f8659e;

    private C1000d() {
    }

    public static final String c() {
        if (!f8659e) {
            Log.w(f8656b, "initStore should have been called before calling setUserID");
            f8655a.d();
        }
        f8657c.readLock().lock();
        try {
            return f8658d;
        } finally {
            f8657c.readLock().unlock();
        }
    }

    private final void d() {
        if (f8659e) {
            return;
        }
        f8657c.writeLock().lock();
        try {
            if (!f8659e) {
                f8658d = PreferenceManager.getDefaultSharedPreferences(com.facebook.M.m()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f8659e = true;
            }
        } finally {
            f8657c.writeLock().unlock();
        }
    }

    public static final void e() {
        if (f8659e) {
            return;
        }
        P.f8611b.c().execute(new Runnable() { // from class: V2.c
            @Override // java.lang.Runnable
            public final void run() {
                C1000d.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f() {
        f8655a.d();
    }

    public static final void g(final String str) {
        p102h3.h.b();
        if (!f8659e) {
            Log.w(f8656b, "initStore should have been called before calling setUserID");
            f8655a.d();
        }
        P.f8611b.c().execute(new Runnable() { // from class: V2.b
            @Override // java.lang.Runnable
            public final void run() {
                C1000d.h(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(String str) {
        f8657c.writeLock().lock();
        try {
            f8658d = str;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(com.facebook.M.m()).edit();
            editorEdit.putString("com.facebook.appevents.AnalyticsUserIDStore.userID", f8658d);
            editorEdit.apply();
        } finally {
            f8657c.writeLock().unlock();
        }
    }
}
