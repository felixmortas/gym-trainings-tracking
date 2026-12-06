package Qb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes3.dex */
final class h extends i implements Iterator, Ab.d, Kb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f6241a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f6242b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator f6243c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Ab.d f6244d;

    private final Throwable j() {
        int i10 = this.f6241a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f6241a);
    }

    private final Object k() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    @Override // Qb.i
    public Object d(Object obj, Ab.d dVar) {
        this.f6242b = obj;
        this.f6241a = 3;
        this.f6244d = dVar;
        Object objE = Bb.b.e();
        if (objE == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objE == Bb.b.e() ? objE : H.f36859a;
    }

    @Override // Qb.i
    public Object g(Iterator it, Ab.d dVar) {
        if (!it.hasNext()) {
            return H.f36859a;
        }
        this.f6243c = it;
        this.f6241a = 2;
        this.f6244d = dVar;
        Object objE = Bb.b.e();
        if (objE == Bb.b.e()) {
            kotlin.coroutines.jvm.internal.h.c(dVar);
        }
        return objE == Bb.b.e() ? objE : H.f36859a;
    }

    @Override // Ab.d
    public Ab.g getContext() {
        return Ab.h.f580a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i10 = this.f6241a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw j();
                }
                Iterator it = this.f6243c;
                kotlin.jvm.internal.q.d(it);
                if (it.hasNext()) {
                    this.f6241a = 2;
                    return true;
                }
                this.f6243c = null;
            }
            this.f6241a = 5;
            Ab.d dVar = this.f6244d;
            kotlin.jvm.internal.q.d(dVar);
            this.f6244d = null;
            vb.r.a aVar = p293vb.r.f36884b;
            dVar.resumeWith(p293vb.r.b(H.f36859a));
        }
    }

    public final void m(Ab.d dVar) {
        this.f6244d = dVar;
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i10 = this.f6241a;
        if (i10 == 0 || i10 == 1) {
            return k();
        }
        if (i10 == 2) {
            this.f6241a = 1;
            Iterator it = this.f6243c;
            kotlin.jvm.internal.q.d(it);
            return it.next();
        }
        if (i10 != 3) {
            throw j();
        }
        this.f6241a = 0;
        Object obj = this.f6242b;
        this.f6242b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // Ab.d
    public void resumeWith(Object obj) {
        s.b(obj);
        this.f6241a = 4;
    }
}
