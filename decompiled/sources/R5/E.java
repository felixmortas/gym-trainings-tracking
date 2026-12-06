package R5;

/* JADX INFO: loaded from: classes2.dex */
final class E implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ p171m6.l f6422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ G f6423b;

    E(G g10, p171m6.l lVar) {
        this.f6423b = g10;
        this.f6422a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        G.n0(this.f6423b, this.f6422a);
    }
}
