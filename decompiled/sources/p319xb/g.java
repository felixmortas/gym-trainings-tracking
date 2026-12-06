package p319xb;

import Kb.b;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2387d;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends AbstractC2387d implements Collection, b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f38307a;

    public g(d backing) {
        q.g(backing, "backing");
        this.f38307a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection elements) {
        q.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // p306wb.AbstractC2387d
    public int b() {
        return this.f38307a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.f38307a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return this.f38307a.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return this.f38307a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f38307a.Q();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        return this.f38307a.O(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection elements) {
        q.g(elements, "elements");
        this.f38307a.l();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection elements) {
        q.g(elements, "elements");
        this.f38307a.l();
        return super.retainAll(elements);
    }
}
