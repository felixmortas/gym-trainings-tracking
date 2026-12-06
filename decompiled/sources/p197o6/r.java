package p197o6;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2263i f33390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ s f33391b;

    r(s sVar, AbstractC2263i abstractC2263i) {
        this.f33391b = sVar;
        this.f33390a = abstractC2263i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC2263i abstractC2263i = (AbstractC2263i) this.f33391b.f33393b.a(this.f33390a);
            if (abstractC2263i == null) {
                this.f33391b.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            s sVar = this.f33391b;
            Executor executor = k.f33383b;
            abstractC2263i.f(executor, sVar);
            abstractC2263i.d(executor, this.f33391b);
            abstractC2263i.a(executor, this.f33391b);
        } catch (C2261g e10) {
            if (e10.getCause() instanceof Exception) {
                this.f33391b.f33394c.q((Exception) e10.getCause());
            } else {
                this.f33391b.f33394c.q(e10);
            }
        } catch (Exception e11) {
            this.f33391b.f33394c.q(e11);
        }
    }
}
