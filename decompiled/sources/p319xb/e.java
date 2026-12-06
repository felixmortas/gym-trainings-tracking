package p319xb;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f38305a;

    public e(d backing) {
        q.g(backing, "backing");
        this.f38305a = backing;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection elements) {
        q.g(elements, "elements");
        throw new UnsupportedOperationException();
    }

    @Override // p306wb.AbstractC2389f
    public int b() {
        return this.f38305a.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f38305a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection elements) {
        q.g(elements, "elements");
        return this.f38305a.n(elements);
    }

    @Override // p319xb.a
    public boolean e(Map.Entry element) {
        q.g(element, "element");
        return this.f38305a.o(element);
    }

    @Override // p319xb.a
    public boolean f(Map.Entry element) {
        q.g(element, "element");
        return this.f38305a.K(element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public boolean add(Map.Entry element) {
        q.g(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.f38305a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.f38305a.t();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection elements) {
        q.g(elements, "elements");
        this.f38305a.l();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection elements) {
        q.g(elements, "elements");
        this.f38305a.l();
        return super.retainAll(elements);
    }
}
