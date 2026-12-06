package p003a2;

import Z1.t;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class c implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f10221a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Handler f10222b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f10223c = new a();

    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            c.this.f10222b.post(runnable);
        }
    }

    public c(Executor executor) {
        this.f10221a = new t(executor);
    }

    @Override // p003a2.b
    public Executor a() {
        return this.f10223c;
    }

    @Override // p003a2.b
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public t b() {
        return this.f10221a;
    }
}
