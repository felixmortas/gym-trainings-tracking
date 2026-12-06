package p306wb;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
final class S extends AbstractC2388e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f37491a;

    public static final class a implements ListIterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListIterator f37492a;

        a(int i10) {
            this.f37492a = S.this.f37491a.listIterator(AbstractC2406x.Q(S.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            this.f37492a.add(obj);
            this.f37492a.previous();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f37492a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f37492a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f37492a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return AbstractC2406x.P(S.this, this.f37492a.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f37492a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return AbstractC2406x.P(S.this, this.f37492a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            this.f37492a.remove();
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            this.f37492a.set(obj);
        }
    }

    public S(List delegate) {
        q.g(delegate, "delegate");
        this.f37491a = delegate;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        this.f37491a.add(AbstractC2406x.Q(this, i10), obj);
    }

    @Override // p306wb.AbstractC2388e
    public int b() {
        return this.f37491a.size();
    }

    @Override // p306wb.AbstractC2388e
    public Object c(int i10) {
        return this.f37491a.remove(AbstractC2406x.O(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f37491a.clear();
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        return this.f37491a.get(AbstractC2406x.O(this, i10));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        return this.f37491a.set(AbstractC2406x.O(this, i10), obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }
}
