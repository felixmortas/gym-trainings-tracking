package Qb;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements g, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f6256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6257b;

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6258a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator f6259b;

        a(q qVar) {
            this.f6258a = qVar.f6257b;
            this.f6259b = qVar.f6256a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6258a > 0 && this.f6259b.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            int i10 = this.f6258a;
            if (i10 == 0) {
                throw new NoSuchElementException();
            }
            this.f6258a = i10 - 1;
            return this.f6259b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public q(g sequence, int i10) {
        kotlin.jvm.internal.q.g(sequence, "sequence");
        this.f6256a = sequence;
        this.f6257b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + com.amazon.a.a.o.c.a.b.f17916a).toString());
    }

    @Override // Qb.c
    public g a(int i10) {
        int i11 = this.f6257b;
        return i10 >= i11 ? m.e() : new p(this.f6256a, i10, i11);
    }

    @Override // Qb.c
    public g b(int i10) {
        return i10 >= this.f6257b ? this : new q(this.f6256a, i10);
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a(this);
    }
}
