package Qb;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements g, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f6250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f6252c;

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f6253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6254b;

        a() {
            this.f6253a = p.this.f6250a.iterator();
        }

        private final void b() {
            while (this.f6254b < p.this.f6251b && this.f6253a.hasNext()) {
                this.f6253a.next();
                this.f6254b++;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            return this.f6254b < p.this.f6252c && this.f6253a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            if (this.f6254b >= p.this.f6252c) {
                throw new NoSuchElementException();
            }
            this.f6254b++;
            return this.f6253a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public p(g sequence, int i10, int i11) {
        kotlin.jvm.internal.q.g(sequence, "sequence");
        this.f6250a = sequence;
        this.f6251b = i10;
        this.f6252c = i11;
        if (i10 < 0) {
            throw new IllegalArgumentException(("startIndex should be non-negative, but is " + i10).toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(("endIndex should be non-negative, but is " + i11).toString());
        }
        if (i11 >= i10) {
            return;
        }
        throw new IllegalArgumentException(("endIndex should be not less than startIndex, but was " + i11 + " < " + i10).toString());
    }

    private final int f() {
        return this.f6252c - this.f6251b;
    }

    @Override // Qb.c
    public g a(int i10) {
        return i10 >= f() ? m.e() : new p(this.f6250a, this.f6251b + i10, this.f6252c);
    }

    @Override // Qb.c
    public g b(int i10) {
        if (i10 >= f()) {
            return this;
        }
        g gVar = this.f6250a;
        int i11 = this.f6251b;
        return new p(gVar, i11, i10 + i11);
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a();
    }
}
