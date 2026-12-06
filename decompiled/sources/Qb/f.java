package Qb;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
final class f implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f6236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f6237b;

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f6238a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6239b = -2;

        a() {
        }

        private final void b() {
            Object objInvoke;
            if (this.f6239b == -2) {
                objInvoke = f.this.f6236a.invoke();
            } else {
                Function1 function1 = f.this.f6237b;
                Object obj = this.f6238a;
                kotlin.jvm.internal.q.d(obj);
                objInvoke = function1.invoke(obj);
            }
            this.f6238a = objInvoke;
            this.f6239b = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f6239b < 0) {
                b();
            }
            return this.f6239b == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f6239b < 0) {
                b();
            }
            if (this.f6239b == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f6238a;
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f6239b = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f(Function0 getInitialValue, Function1 getNextValue) {
        kotlin.jvm.internal.q.g(getInitialValue, "getInitialValue");
        kotlin.jvm.internal.q.g(getNextValue, "getNextValue");
        this.f6236a = getInitialValue;
        this.f6237b = getNextValue;
    }

    @Override // Qb.g
    public Iterator iterator() {
        return new a();
    }
}
