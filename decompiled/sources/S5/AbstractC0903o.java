package S5;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: S5.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0903o {

    /* JADX INFO: renamed from: S5.o$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f7205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f7206b;

        /* synthetic */ a(Object obj, f0 f0Var) {
            AbstractC0905q.l(obj);
            this.f7206b = obj;
            this.f7205a = new ArrayList();
        }

        public a a(String str, Object obj) {
            AbstractC0905q.l(str);
            this.f7205a.add(str + com.amazon.a.a.o.b.f.f17905b + String.valueOf(obj));
            return this;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(this.f7206b.getClass().getSimpleName());
            sb2.append('{');
            int size = this.f7205a.size();
            for (int i10 = 0; i10 < size; i10++) {
                sb2.append((String) this.f7205a.get(i10));
                if (i10 < size - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append('}');
            return sb2.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }
}
