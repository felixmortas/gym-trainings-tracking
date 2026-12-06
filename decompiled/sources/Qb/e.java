package Qb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f6229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f6231c;

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f6232a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6233b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f6234c;

        a() {
            this.f6232a = e.this.f6229a.iterator();
        }

        private final void b() {
            while (this.f6232a.hasNext()) {
                Object next = this.f6232a.next();
                if (((Boolean) e.this.f6231c.invoke(next)).booleanValue() == e.this.f6230b) {
                    this.f6234c = next;
                    this.f6233b = 1;
                    return;
                }
            }
            this.f6233b = 0;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f6233b == -1) {
                b();
            }
            return this.f6233b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f6233b == -1) {
                b();
            }
            if (this.f6233b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f6234c;
            this.f6234c = null;
            this.f6233b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public e(g sequence, boolean z10, Function1 predicate) {
        kotlin.jvm.internal.q.g(sequence, "sequence");
        kotlin.jvm.internal.q.g(predicate, "predicate");
        this.f6229a = sequence;
        this.f6230b = z10;
        this.f6231c = predicate;
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a();
    }
}
