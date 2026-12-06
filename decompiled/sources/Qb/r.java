package Qb;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f6260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f6261b;

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f6262a;

        a() {
            this.f6262a = r.this.f6260a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6262a.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return r.this.f6261b.invoke(this.f6262a.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r(g sequence, Function1 transformer) {
        kotlin.jvm.internal.q.g(sequence, "sequence");
        kotlin.jvm.internal.q.g(transformer, "transformer");
        this.f6260a = sequence;
        this.f6261b = transformer;
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a();
    }
}
