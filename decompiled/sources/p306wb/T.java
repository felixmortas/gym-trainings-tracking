package p306wb;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
class T extends AbstractC2386c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f37494b;

    public static final class a implements ListIterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ListIterator f37495a;

        a(int i10) {
            this.f37495a = T.this.f37494b.listIterator(AbstractC2406x.Q(T.this, i10));
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f37495a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f37495a.hasNext();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public Object next() {
            return this.f37495a.previous();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return AbstractC2406x.P(T.this, this.f37495a.previousIndex());
        }

        @Override // java.util.ListIterator
        public Object previous() {
            return this.f37495a.next();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return AbstractC2406x.P(T.this, this.f37495a.nextIndex());
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public T(List delegate) {
        q.g(delegate, "delegate");
        this.f37494b = delegate;
    }

    @Override // p306wb.AbstractC2384a
    public int b() {
        return this.f37494b.size();
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public Object get(int i10) {
        return this.f37494b.get(AbstractC2406x.O(this, i10));
    }

    @Override // p306wb.AbstractC2386c, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return listIterator(0);
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // p306wb.AbstractC2386c, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }
}
