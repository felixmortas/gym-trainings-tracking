package p013ac;

import Tb.N;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Runnable f10455c;

    public k(Runnable runnable, long j10, i iVar) {
        super(j10, iVar);
        this.f10455c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f10455c.run();
        } finally {
            this.f10453b.a();
        }
    }

    public String toString() {
        return "Task[" + N.a(this.f10455c) + '@' + N.b(this.f10455c) + ", " + this.f10452a + ", " + this.f10453b + ']';
    }
}
