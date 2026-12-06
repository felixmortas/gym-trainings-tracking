package p308x0;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Handler f37892a;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f37892a.post(runnable);
    }
}
