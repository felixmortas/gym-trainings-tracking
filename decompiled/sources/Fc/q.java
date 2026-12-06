package Fc;

/* JADX INFO: loaded from: classes3.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f3009a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f3010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile boolean f3011c = true;

    q(Object obj, o oVar) {
        this.f3009a = obj;
        this.f3010b = oVar;
    }

    public boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (this.f3009a == qVar.f3009a && this.f3010b.equals(qVar.f3010b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f3009a.hashCode() + this.f3010b.f2996f.hashCode();
    }
}
