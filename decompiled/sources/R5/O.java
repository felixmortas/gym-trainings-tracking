package R5;

import android.os.Bundle;
import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: classes2.dex */
final class O implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f6442a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f6443b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ P f6444c;

    O(P p10, LifecycleCallback lifecycleCallback, String str) {
        this.f6444c = p10;
        this.f6442a = lifecycleCallback;
        this.f6443b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle;
        P p10 = this.f6444c;
        if (p10.f6447b > 0) {
            LifecycleCallback lifecycleCallback = this.f6442a;
            if (p10.f6448c != null) {
                bundle = p10.f6448c.getBundle(this.f6443b);
            } else {
                bundle = null;
            }
            lifecycleCallback.f(bundle);
        }
        if (this.f6444c.f6447b >= 2) {
            this.f6442a.j();
        }
        if (this.f6444c.f6447b >= 3) {
            this.f6442a.h();
        }
        if (this.f6444c.f6447b >= 4) {
            this.f6442a.k();
        }
        if (this.f6444c.f6447b >= 5) {
            this.f6442a.g();
        }
    }
}
