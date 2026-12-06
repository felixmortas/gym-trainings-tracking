package K6;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
abstract class a implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private EnumC0095a f4272a = EnumC0095a.NOT_READY;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f4273b;

    /* JADX INFO: renamed from: K6.a$a, reason: collision with other inner class name */
    private enum EnumC0095a {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected a() {
    }

    private boolean e() {
        this.f4272a = EnumC0095a.FAILED;
        this.f4273b = b();
        if (this.f4272a == EnumC0095a.DONE) {
            return false;
        }
        this.f4272a = EnumC0095a.READY;
        return true;
    }

    protected abstract Object b();

    protected final Object d() {
        this.f4272a = EnumC0095a.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        m.p(this.f4272a != EnumC0095a.FAILED);
        int iOrdinal = this.f4272a.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 2) {
            return e();
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f4272a = EnumC0095a.NOT_READY;
        Object objA = i.a(this.f4273b);
        this.f4273b = null;
        return objA;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
