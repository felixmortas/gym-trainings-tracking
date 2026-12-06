package Tb;

import java.util.concurrent.Future;

/* JADX INFO: renamed from: Tb.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0934j extends AbstractC0936k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Future f7753a;

    public C0934j(Future future) {
        this.f7753a = future;
    }

    @Override // Tb.AbstractC0938l
    public void a(Throwable th) {
        if (th != null) {
            this.f7753a.cancel(false);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return p293vb.H.f36859a;
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.f7753a + ']';
    }
}
