package p242s;

import Kb.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class g implements Iterator, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f35423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f35424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f35425c;

    public g(int i10) {
        this.f35423a = i10;
    }

    protected abstract Object b(int i10);

    protected abstract void d(int i10);

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f35424b < this.f35423a;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objB = b(this.f35424b);
        this.f35424b++;
        this.f35425c = true;
        return objB;
    }

    @Override // java.util.Iterator
    public void remove() {
        if (!this.f35425c) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i10 = this.f35424b - 1;
        this.f35424b = i10;
        d(i10);
        this.f35423a--;
        this.f35425c = false;
    }
}
