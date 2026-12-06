package Fc;

/* JADX INFO: loaded from: classes3.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j f2985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f2986b;

    k() {
    }

    synchronized void a(j jVar) {
        try {
            if (jVar == null) {
                throw new NullPointerException("null cannot be enqueued");
            }
            j jVar2 = this.f2986b;
            if (jVar2 != null) {
                jVar2.f2984c = jVar;
                this.f2986b = jVar;
            } else {
                if (this.f2985a != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f2986b = jVar;
                this.f2985a = jVar;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized j b() {
        j jVar;
        jVar = this.f2985a;
        if (jVar != null) {
            j jVar2 = jVar.f2984c;
            this.f2985a = jVar2;
            if (jVar2 == null) {
                this.f2986b = null;
            }
        }
        return jVar;
    }

    synchronized j c(int i10) {
        try {
            if (this.f2985a == null) {
                wait(i10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return b();
    }
}
