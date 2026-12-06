package Qb;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements g, c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f6224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6225b;

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f6226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6227b;

        a(b bVar) {
            this.f6226a = bVar.f6224a.iterator();
            this.f6227b = bVar.f6225b;
        }

        private final void b() {
            while (this.f6227b > 0 && this.f6226a.hasNext()) {
                this.f6226a.next();
                this.f6227b--;
            }
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            b();
            return this.f6226a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            b();
            return this.f6226a.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(g sequence, int i10) {
        kotlin.jvm.internal.q.g(sequence, "sequence");
        this.f6224a = sequence;
        this.f6225b = i10;
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i10 + com.amazon.a.a.o.c.a.b.f17916a).toString());
    }

    @Override // Qb.c
    public g a(int i10) {
        int i11 = this.f6225b + i10;
        return i11 < 0 ? new b(this, i10) : new b(this.f6224a, i11);
    }

    @Override // Qb.c
    public g b(int i10) {
        int i11 = this.f6225b;
        int i12 = i11 + i10;
        return i12 < 0 ? new q(this, i10) : new p(this.f6224a, i11, i12);
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a(this);
    }
}
