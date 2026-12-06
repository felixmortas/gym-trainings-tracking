package Pa;

import Ma.n;
import Ma.o;
import Ma.w;
import Oa.C;
import Oa.v;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C f5885b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f5886c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a[] f5887d;

    l(C c10, byte[] bArr, a[] aVarArr) {
        super(e(c10, bArr, aVarArr));
        this.f5885b = c10;
        this.f5886c = bArr;
        this.f5887d = aVarArr;
    }

    private static int e(C c10, byte[] bArr, a[] aVarArr) {
        return n.k(Va.b.f8775a, c10) + n.f(Va.b.f8777c, bArr) + n.m(Va.b.f8776b, aVarArr);
    }

    public static l[] f(Collection collection) {
        Map mapG = g(collection);
        l[] lVarArr = new l[mapG.size()];
        int i10 = 0;
        for (Map.Entry entry : mapG.entrySet()) {
            a[] aVarArr = new a[((Map) entry.getValue()).size()];
            int i11 = 0;
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                aVarArr[i11] = new a(v.e((Ya.f) entry2.getKey()), n.q(((Ya.f) entry2.getKey()).f()), (List) entry2.getValue());
                i11++;
            }
            lVarArr[i10] = new l(C.e((p228qb.c) entry.getKey()), n.q(((p228qb.c) entry.getKey()).h()), aVarArr);
            i10++;
        }
        return lVarArr;
    }

    private static Map g(Collection collection) {
        return n.c(collection, new h(), new i(), new Function() { // from class: Pa.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return c.f((p040cb.a) obj);
            }
        });
    }

    @Override // Ma.AbstractC0818f
    public void d(w wVar) {
        wVar.o(Va.b.f8775a, this.f5885b);
        wVar.X(Va.b.f8776b, this.f5887d);
        wVar.i0(Va.b.f8777c, this.f5886c);
    }
}
