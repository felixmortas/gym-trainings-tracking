package kotlin.jvm.internal;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: kotlin.jvm.internal.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
final class C2179a implements Iterator, Kb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f30999a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31000b;

    public C2179a(Object[] array) {
        q.g(array, "array");
        this.f30999a = array;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f31000b < this.f30999a.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        try {
            Object[] objArr = this.f30999a;
            int i10 = this.f31000b;
            this.f31000b = i10 + 1;
            return objArr[i10];
        } catch (ArrayIndexOutOfBoundsException e10) {
            this.f31000b--;
            throw new NoSuchElementException(e10.getMessage());
        }
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
