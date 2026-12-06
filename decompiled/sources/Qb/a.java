package Qb;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f6223a;

    public a(g sequence) {
        kotlin.jvm.internal.q.g(sequence, "sequence");
        this.f6223a = new AtomicReference(sequence);
    }

    @Override // Qb.g
    public Iterator iterator() {
        g gVar = (g) this.f6223a.getAndSet(null);
        if (gVar != null) {
            return gVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
