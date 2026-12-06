package p306wb;

import Kb.a;
import java.util.Iterator;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class H implements Iterator, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f37489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f37490b;

    public H(Iterator iterator) {
        q.g(iterator, "iterator");
        this.f37489a = iterator;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final F next() {
        int i10 = this.f37490b;
        this.f37490b = i10 + 1;
        if (i10 < 0) {
            r.t();
        }
        return new F(i10, this.f37489a.next());
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f37489a.hasNext();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
