package p197o6;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import p132j6.a;

/* JADX INFO: loaded from: classes2.dex */
final class G implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f33372a = new a(Looper.getMainLooper());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f33372a.post(runnable);
    }
}
