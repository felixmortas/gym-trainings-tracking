package X9;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
final class b extends p053da.h implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Comparator f9506c = Comparator.comparing(new Function() { // from class: X9.a
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return ((e) obj).getKey();
        }
    });

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final g f9507d = g.a().a();

    private b(Object[] objArr, Comparator comparator) {
        super(objArr, comparator);
    }

    static g n(Object... objArr) {
        for (int i10 = 0; i10 < objArr.length; i10 += 2) {
            e eVar = (e) objArr[i10];
            if (eVar != null && eVar.getKey().isEmpty()) {
                objArr[i10] = null;
            }
        }
        return new b(objArr, f9506c);
    }

    @Override // X9.g
    public h c() {
        return new d(new ArrayList(h()));
    }

    b(Object[] objArr) {
        super(objArr);
    }
}
