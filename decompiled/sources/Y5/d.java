package Y5;

import android.os.Process;

/* JADX INFO: loaded from: classes2.dex */
final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Runnable f9839a;

    public d(Runnable runnable, int i10) {
        this.f9839a = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(0);
        this.f9839a.run();
    }
}
