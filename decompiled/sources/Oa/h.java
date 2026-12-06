package Oa;

import Ma.AbstractC0818f;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class h extends Ma.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0818f f5540b;

    private static class b extends Ma.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractC0818f[] f5541b;

        private static int e(AbstractC0818f[] abstractC0818fArr) {
            return Ma.n.m(Ua.b.f8520a, abstractC0818fArr);
        }

        @Override // Ma.AbstractC0818f
        public void d(Ma.w wVar) {
            wVar.X(Ua.b.f8520a, this.f5541b);
        }

        private b(AbstractC0818f[] abstractC0818fArr) {
            super(e(abstractC0818fArr));
            this.f5541b = abstractC0818fArr;
        }
    }

    private h(b bVar) {
        super(e(bVar));
        this.f5540b = bVar;
    }

    private static int e(AbstractC0818f abstractC0818f) {
        return Ma.n.k(Ua.a.f8517e, abstractC0818f);
    }

    static Ma.o f(List list) {
        return j(list, new Function() { // from class: Oa.g
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AbstractC0832a.a((X9.p) obj);
            }
        });
    }

    static Ma.o g(List list) {
        return j(list, new Function() { // from class: Oa.d
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return l.f(((Boolean) obj).booleanValue());
            }
        });
    }

    static Ma.o h(List list) {
        return j(list, new Function() { // from class: Oa.f
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return p.f(((Double) obj).doubleValue());
            }
        });
    }

    static Ma.o i(List list) {
        return j(list, new Function() { // from class: Oa.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return w.f(((Long) obj).longValue());
            }
        });
    }

    private static Ma.o j(List list, Function function) {
        int size = list.size();
        AbstractC0818f[] abstractC0818fArr = new AbstractC0818f[size];
        for (int i10 = 0; i10 < size; i10++) {
            abstractC0818fArr[i10] = (AbstractC0818f) function.apply(list.get(i10));
        }
        return new h(new b(abstractC0818fArr));
    }

    static Ma.o k(List list) {
        return j(list, new Function() { // from class: Oa.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return D.f((String) obj);
            }
        });
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.o(Ua.a.f8517e, this.f5540b);
    }
}
