package p097gc;

import java.util.Iterator;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g {

    public static final class a implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28827a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f28828b;

        a(e eVar) {
            this.f28828b = eVar;
            this.f28827a = eVar.e();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public e next() {
            e eVar = this.f28828b;
            int iE = eVar.e();
            int i10 = this.f28827a;
            this.f28827a = i10 - 1;
            return eVar.h(iE - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f28827a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final class b implements Iterator, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28829a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f28830b;

        b(e eVar) {
            this.f28830b = eVar;
            this.f28829a = eVar.e();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            e eVar = this.f28830b;
            int iE = eVar.e();
            int i10 = this.f28829a;
            this.f28829a = i10 - 1;
            return eVar.f(iE - i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f28829a > 0;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public static final class c implements Iterable, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f28831a;

        public c(e eVar) {
            this.f28831a = eVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new a(this.f28831a);
        }
    }

    public static final class d implements Iterable, Kb.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f28832a;

        public d(e eVar) {
            this.f28832a = eVar;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return new b(this.f28832a);
        }
    }

    public static final Iterable a(e eVar) {
        q.g(eVar, "<this>");
        return new c(eVar);
    }

    public static final Iterable b(e eVar) {
        q.g(eVar, "<this>");
        return new d(eVar);
    }
}
