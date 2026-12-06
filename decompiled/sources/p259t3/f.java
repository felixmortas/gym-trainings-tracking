package p259t3;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public class f extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static f f35921b;

    private f() {
        super(new Handler(Looper.getMainLooper()));
    }

    public static f v() {
        if (f35921b == null) {
            f35921b = new f();
        }
        return f35921b;
    }

    @Override // p259t3.b, java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            super.execute(runnable);
        }
    }
}
