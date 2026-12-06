package p306wb;

import Kb.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: wb.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2385b implements Iterator, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f37498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f37499b;

    private final boolean f() {
        this.f37498a = 3;
        b();
        return this.f37498a == 1;
    }

    protected abstract void b();

    protected final void d() {
        this.f37498a = 2;
    }

    protected final void e(Object obj) {
        this.f37499b = obj;
        this.f37498a = 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i10 = this.f37498a;
        if (i10 == 0) {
            return f();
        }
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public Object next() {
        int i10 = this.f37498a;
        if (i10 == 1) {
            this.f37498a = 0;
            return this.f37499b;
        }
        if (i10 == 2 || !f()) {
            throw new NoSuchElementException();
        }
        this.f37498a = 0;
        return this.f37499b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
