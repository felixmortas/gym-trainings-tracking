package Oa;

import Ma.AbstractC0818f;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class y extends Ma.o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC0818f f5580b;

    static class a extends Ma.o {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final AbstractC0818f[] f5581b;

        a(A[] aArr) {
            super(e(aArr));
            this.f5581b = aArr;
        }

        private static int e(AbstractC0818f[] abstractC0818fArr) {
            return Ma.n.m(Ua.e.f8527a, abstractC0818fArr);
        }

        @Override // Ma.AbstractC0818f
        public void d(Ma.w wVar) {
            wVar.X(Ua.e.f8527a, this.f5581b);
        }
    }

    y(a aVar) {
        super(e(aVar));
        this.f5580b = aVar;
    }

    private static int e(AbstractC0818f abstractC0818f) {
        return Ma.n.k(Ua.a.f8518f, abstractC0818f);
    }

    static Ma.o f(List list) {
        int size = list.size();
        A[] aArr = new A[list.size()];
        for (int i10 = 0; i10 < size; i10++) {
            aArr[i10] = A.i((X9.j) list.get(i10));
        }
        return new y(new a(aArr));
    }

    @Override // Ma.AbstractC0818f
    public void d(Ma.w wVar) {
        wVar.o(Ua.a.f8518f, this.f5580b);
    }
}
