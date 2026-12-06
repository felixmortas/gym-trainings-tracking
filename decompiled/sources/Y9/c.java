package Y9;

import java.util.Comparator;
import java.util.function.BiConsumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class c extends p053da.h implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Comparator f9849d = Comparator.comparing(new Function() { // from class: Y9.a
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((e) obj).getKey();
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final g f9850e = g.a().a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private X9.g f9851c;

    private c(Object[] objArr, Comparator comparator) {
        super(objArr, comparator);
    }

    public static /* synthetic */ void n(X9.h hVar, e eVar, Object obj) {
        X9.e eVarB = eVar.b();
        if (eVarB != null) {
            hVar.b(eVarB, obj);
        }
    }

    static g o(Object... objArr) {
        for (int i10 = 0; i10 < objArr.length; i10 += 2) {
            e eVar = (e) objArr[i10];
            if (eVar != null && eVar.getKey().isEmpty()) {
                objArr[i10] = null;
            }
        }
        return new c(objArr, f9849d);
    }

    @Override // Y9.g
    public X9.g f() {
        if (this.f9851c == null) {
            final X9.h hVarA = X9.g.a();
            forEach(new BiConsumer() { // from class: Y9.b
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    c.n(hVarA, (e) obj, obj2);
                }
            });
            this.f9851c = hVarA.a();
        }
        return this.f9851c;
    }

    c(Object[] objArr) {
        super(objArr);
    }
}
