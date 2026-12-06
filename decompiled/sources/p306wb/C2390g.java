package p306wb;

import Kb.a;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC2180b;
import kotlin.jvm.internal.AbstractC2187i;
import kotlin.jvm.internal.q;

/* JADX INFO: renamed from: wb.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2390g implements Collection, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f37507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f37508b;

    public C2390g(Object[] values, boolean z10) {
        q.g(values, "values");
        this.f37507a = values;
        this.f37508b = z10;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public int b() {
        return this.f37507a.length;
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return AbstractC2396m.x(this.f37507a, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        q.g(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        Iterator it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f37507a.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return AbstractC2180b.a(this.f37507a);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return b();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        q.g(array, "array");
        return AbstractC2187i.b(this, array);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC2400q.b(this.f37507a, this.f37508b);
    }
}
