package Z1;

import androidx.work.impl.E;

/* JADX INFO: loaded from: classes.dex */
public class v implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f10027d = T1.k.i("StopWorkRunnable");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E f10028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.work.impl.v f10029b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f10030c;

    public v(E e10, androidx.work.impl.v vVar, boolean z10) {
        this.f10028a = e10;
        this.f10029b = vVar;
        this.f10030c = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zR = this.f10030c ? this.f10028a.s().r(this.f10029b) : this.f10028a.s().s(this.f10029b);
        T1.k.e().a(f10027d, "StopWorkRunnable for " + this.f10029b.a().b() + "; Processor.stopWork = " + zR);
    }
}
