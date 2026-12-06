package Y5;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p091g6.e;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f9833a;

    public a(Looper looper) {
        this.f9833a = new e(looper);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f9833a.post(runnable);
    }
}
