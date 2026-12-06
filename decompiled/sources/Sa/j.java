package Sa;

import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import nc.p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f7287a = false;

    private static p012ab.o b(String str) {
        return f7287a ? new p012ab.o(str, new ThreadFactory() { // from class: Sa.i
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return Executors.defaultThreadFactory().newThread(p123ia.c.a().c(runnable));
            }
        }) : new p012ab.o(str);
    }

    public static p c() {
        return new p(new ThreadPoolExecutor(0, ViewDefaults.NUMBER_OF_LINES, 60L, TimeUnit.SECONDS, new SynchronousQueue(), b("okhttp-dispatch")));
    }
}
