package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: androidx.work.impl.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1272d implements T1.s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f16644a = I.g.a(Looper.getMainLooper());

    @Override // T1.s
    public void a(Runnable runnable) {
        this.f16644a.removeCallbacks(runnable);
    }

    @Override // T1.s
    public void b(long j10, Runnable runnable) {
        this.f16644a.postDelayed(runnable, j10);
    }
}
