package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class D {

    class a extends AbstractC1747b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Iterator f23065c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ K6.n f23066d;

        a(Iterator it, K6.n nVar) {
            this.f23065c = it;
            this.f23066d = nVar;
        }

        @Override // com.google.common.collect.AbstractC1747b
        protected Object b() {
            while (this.f23065c.hasNext()) {
                Object next = this.f23065c.next();
                if (this.f23066d.apply(next)) {
                    return next;
                }
            }
            return d();
        }
    }

    private static final class b extends AbstractC1746a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final d0 f23067d = new b(new Object[0], 0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Object[] f23068c;

        b(Object[] objArr, int i10) {
            super(objArr.length, i10);
            this.f23068c = objArr;
        }

        @Override // com.google.common.collect.AbstractC1746a
        protected Object b(int i10) {
            return this.f23068c[i10];
        }
    }

    private enum c implements Iterator {
        INSTANCE;

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public Object next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            AbstractC1756k.c(false);
        }
    }

    private static final class d extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f23071a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f23072b;

        d(Object obj) {
            this.f23071a = obj;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return !this.f23072b;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f23072b) {
                throw new NoSuchElementException();
            }
            this.f23072b = true;
            return this.f23071a;
        }
    }

    public static boolean a(Collection collection, Iterator it) {
        K6.m.j(collection);
        K6.m.j(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static boolean b(Iterator it, K6.n nVar) {
        return o(it, nVar) != -1;
    }

    static void c(Iterator it) {
        K6.m.j(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static boolean d(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !K6.j.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    static c0 f() {
        return g();
    }

    static d0 g() {
        return b.f23067d;
    }

    static Iterator h() {
        return c.INSTANCE;
    }

    public static c0 i(Iterator it, K6.n nVar) {
        K6.m.j(it);
        K6.m.j(nVar);
        return new a(it, nVar);
    }

    public static Object j(Iterator it, K6.n nVar) {
        K6.m.j(it);
        K6.m.j(nVar);
        while (it.hasNext()) {
            Object next = it.next();
            if (nVar.apply(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    public static Object k(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object l(Iterator it, Object obj) {
        return it.hasNext() ? k(it) : obj;
    }

    public static Object m(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    public static Object n(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("expected one element but was: <");
        sb2.append(next);
        for (int i10 = 0; i10 < 4 && it.hasNext(); i10++) {
            sb2.append(", ");
            sb2.append(it.next());
        }
        if (it.hasNext()) {
            sb2.append(", ...");
        }
        sb2.append('>');
        throw new IllegalArgumentException(sb2.toString());
    }

    public static int o(Iterator it, K6.n nVar) {
        K6.m.k(nVar, "predicate");
        int i10 = 0;
        while (it.hasNext()) {
            if (nVar.apply(it.next())) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    static Object p(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static boolean q(Iterator it, Collection collection) {
        K6.m.j(collection);
        boolean z10 = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean r(Iterator it, K6.n nVar) {
        K6.m.j(nVar);
        boolean z10 = false;
        while (it.hasNext()) {
            if (nVar.apply(it.next())) {
                it.remove();
                z10 = true;
            }
        }
        return z10;
    }

    public static c0 s(Object obj) {
        return new d(obj);
    }
}
