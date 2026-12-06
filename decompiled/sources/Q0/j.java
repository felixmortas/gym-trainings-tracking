package Q0;

import android.view.Surface;

/* JADX INFO: loaded from: classes.dex */
public class j extends E0.l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f5980e;

    public j(Throwable th, E0.m mVar, Surface surface) {
        super(th, mVar);
        this.f5979d = System.identityHashCode(surface);
        this.f5980e = surface == null || surface.isValid();
    }
}
