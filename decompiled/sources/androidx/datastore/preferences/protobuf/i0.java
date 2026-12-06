package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public class i0 extends AbstractList implements InterfaceC1171z, RandomAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1171z f13320a;

    class a implements ListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ListIterator f13321a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f13322b;

        a(int i10) {
            this.f13322b = i10;
            this.f13321a = i0.this.f13320a.listIterator(i10);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f13321a.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return (String) this.f13321a.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f13321a.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f13321a.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f13321a.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f13321a.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    class b implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Iterator f13324a;

        b() {
            this.f13324a = i0.this.f13320a.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return (String) this.f13324a.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f13324a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public i0(InterfaceC1171z interfaceC1171z) {
        this.f13320a = interfaceC1171z;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public List M() {
        return this.f13320a.M();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        return (String) this.f13320a.get(i10);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public void d0(AbstractC1152f abstractC1152f) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public InterfaceC1171z i0() {
        return this;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator iterator() {
        return new b();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC1171z
    public Object j0(int i10) {
        return this.f13320a.j0(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator listIterator(int i10) {
        return new a(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f13320a.size();
    }
}
