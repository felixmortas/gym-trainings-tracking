package Yb;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: Yb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1035b extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f9912a = AtomicReferenceFieldUpdater.newUpdater(AbstractC1035b.class, Object.class, "_consensus");
    private volatile Object _consensus = AbstractC1034a.f9911a;

    private final Object c(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f9912a;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        Object obj3 = AbstractC1034a.f9911a;
        if (obj2 != obj3) {
            return obj2;
        }
        return androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, this, obj3, obj) ? obj : atomicReferenceFieldUpdater.get(this);
    }

    @Override // Yb.y
    public final Object a(Object obj) {
        Object objC = f9912a.get(this);
        if (objC == AbstractC1034a.f9911a) {
            objC = c(d(obj));
        }
        b(obj, objC);
        return objC;
    }

    public abstract void b(Object obj, Object obj2);

    public abstract Object d(Object obj);
}
