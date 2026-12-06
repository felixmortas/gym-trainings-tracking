package Yb;

import java.util.Collection;
import java.util.ServiceLoader;

/* JADX INFO: renamed from: Yb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1040g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Collection f9918a = Qb.j.v(Qb.j.c(ServiceLoader.load(Tb.H.class, Tb.H.class.getClassLoader()).iterator()));

    public static final Collection a() {
        return f9918a;
    }

    public static final void b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
