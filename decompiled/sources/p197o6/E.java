package p197o6;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f33369a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f33370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f33371c;

    E() {
    }

    public final void a(D d10) {
        synchronized (this.f33369a) {
            try {
                if (this.f33370b == null) {
                    this.f33370b = new ArrayDeque();
                }
                this.f33370b.add(d10);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC2263i abstractC2263i) {
        D d10;
        synchronized (this.f33369a) {
            if (this.f33370b != null && !this.f33371c) {
                this.f33371c = true;
                while (true) {
                    synchronized (this.f33369a) {
                        try {
                            d10 = (D) this.f33370b.poll();
                            if (d10 == null) {
                                this.f33371c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    d10.b(abstractC2263i);
                }
            }
        }
    }
}
