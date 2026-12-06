package p197o6;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class B implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2263i f33364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C f33365b;

    B(C c10, AbstractC2263i abstractC2263i) {
        this.f33365b = c10;
        this.f33364a = abstractC2263i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC2263i abstractC2263iA = this.f33365b.f33367b.a(this.f33364a.k());
            if (abstractC2263iA == null) {
                this.f33365b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            C c10 = this.f33365b;
            Executor executor = k.f33383b;
            abstractC2263iA.f(executor, c10);
            abstractC2263iA.d(executor, this.f33365b);
            abstractC2263iA.a(executor, this.f33365b);
        } catch (CancellationException unused) {
            this.f33365b.a();
        } catch (C2261g e10) {
            if (e10.getCause() instanceof Exception) {
                this.f33365b.onFailure((Exception) e10.getCause());
            } else {
                this.f33365b.onFailure(e10);
            }
        } catch (Exception e11) {
            this.f33365b.onFailure(e11);
        }
    }
}
