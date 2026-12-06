package Tb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: Tb.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C0952s0 extends AbstractC0960w0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f7769f = AtomicIntegerFieldUpdater.newUpdater(C0952s0.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Function1 f7770e;

    public C0952s0(Function1 function1) {
        this.f7770e = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        u((Throwable) obj);
        return p293vb.H.f36859a;
    }

    @Override // Tb.C
    public void u(Throwable th) {
        if (f7769f.compareAndSet(this, 0, 1)) {
            this.f7770e.invoke(th);
        }
    }
}
