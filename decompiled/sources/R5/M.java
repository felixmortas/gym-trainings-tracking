package R5;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: classes2.dex */
final class M implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f6435a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f6436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ N f6437c;

    M(N n10, LifecycleCallback lifecycleCallback, String str) {
        this.f6437c = n10;
        this.f6435a = lifecycleCallback;
        this.f6436b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        N n10 = this.f6437c;
        if (n10.f6440b > 0) {
            LifecycleCallback lifecycleCallback = this.f6435a;
            if (n10.f6441c != null) {
                bundle = n10.f6441c.getBundle(this.f6436b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (this.f6437c.f6440b >= 2) {
            this.f6435a.j();
        }
        if (this.f6437c.f6440b >= 3) {
            this.f6435a.h();
        }
        if (this.f6437c.f6440b >= 4) {
            this.f6435a.k();
        }
        if (this.f6437c.f6440b >= 5) {
            this.f6435a.g();
        }
    }
}
