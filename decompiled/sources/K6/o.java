package K6;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {

    private static class b implements n, Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f4298a;

        @Override // K6.n
        public boolean apply(Object obj) {
            for (int i10 = 0; i10 < this.f4298a.size(); i10++) {
                if (!((n) this.f4298a.get(i10)).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f4298a.equals(((b) obj).f4298a);
            }
            return false;
        }

        public int hashCode() {
            return this.f4298a.hashCode() + 306654252;
        }

        public String toString() {
            return o.d("and", this.f4298a);
        }

        private b(List list) {
            this.f4298a = list;
        }
    }

    public static n b(n nVar, n nVar2) {
        return new b(c((n) m.j(nVar), (n) m.j(nVar2)));
    }

    private static List c(n nVar, n nVar2) {
        return Arrays.asList(nVar, nVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String d(String str, Iterable iterable) {
        StringBuilder sb2 = new StringBuilder("Predicates.");
        sb2.append(str);
        sb2.append('(');
        boolean z10 = true;
        for (Object obj : iterable) {
            if (!z10) {
                sb2.append(',');
            }
            sb2.append(obj);
            z10 = false;
        }
        sb2.append(')');
        return sb2.toString();
    }
}
