package p197o6;

/* JADX INFO: loaded from: classes2.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC2263i f33385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ q f33386b;

    p(q qVar, AbstractC2263i abstractC2263i) {
        this.f33386b = qVar;
        this.f33385a = abstractC2263i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f33385a.m()) {
            this.f33386b.f33389c.s();
            return;
        }
        try {
            this.f33386b.f33389c.r(this.f33386b.f33388b.a(this.f33385a));
        } catch (C2261g e10) {
            if (e10.getCause() instanceof Exception) {
                this.f33386b.f33389c.q((Exception) e10.getCause());
            } else {
                this.f33386b.f33389c.q(e10);
            }
        } catch (Exception e11) {
            this.f33386b.f33389c.q(e11);
        }
    }
}
