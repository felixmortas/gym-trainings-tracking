package Z1;

import androidx.work.WorkerParameters;
import androidx.work.impl.E;

/* JADX INFO: loaded from: classes.dex */
public class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private E f10024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.work.impl.v f10025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkerParameters.a f10026c;

    public u(E e10, androidx.work.impl.v vVar, WorkerParameters.a aVar) {
        this.f10024a = e10;
        this.f10025b = vVar;
        this.f10026c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f10024a.s().o(this.f10025b, this.f10026c);
    }
}
