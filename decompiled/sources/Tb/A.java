package Tb;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public class A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicIntegerFieldUpdater f7656b = AtomicIntegerFieldUpdater.newUpdater(A.class, "_handled");
    private volatile int _handled;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f7657a;

    public A(Throwable th, boolean z10) {
        this.f7657a = th;
        this._handled = z10 ? 1 : 0;
    }

    public final boolean a() {
        return f7656b.get(this) != 0;
    }

    public final boolean b() {
        return f7656b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return N.a(this) + '[' + this.f7657a + ']';
    }

    public /* synthetic */ A(Throwable th, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}
