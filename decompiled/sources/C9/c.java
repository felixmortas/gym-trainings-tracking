package C9;

import Rb.m;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class c {

    /* synthetic */ class a extends AbstractC2192n implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f1356a = new a();

        a() {
            super(1, c.class, "sanitize", "sanitize(Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke(String p10) {
            q.g(p10, "p0");
            return b.e(p10);
        }
    }

    public static final int a(Object obj, Object obj2, Object obj3, Object obj4, Object... rest) {
        q.g(rest, "rest");
        int i10 = obj != null ? 1 : 0;
        if (obj2 != null) {
            i10++;
        }
        if (obj3 != null) {
            i10++;
        }
        if (obj4 != null) {
            i10++;
        }
        for (Object obj5 : rest) {
            if (obj5 != null) {
                i10++;
            }
        }
        return i10;
    }

    public static final boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && q.b(obj, obj2);
        }
        return true;
    }

    public static final List c(String name, List list) {
        q.g(name, "name");
        q.g(list, "list");
        if (list instanceof d) {
            list = ((d) list).e();
        }
        if (list == AbstractC2399p.k() || (list instanceof C9.a)) {
            return list;
        }
        C9.a aVar = new C9.a(list);
        if (!aVar.contains(null)) {
            return aVar;
        }
        throw new IllegalArgumentException((name + ".contains(null)").toString());
    }

    public static final List d() {
        return new d(AbstractC2399p.k());
    }

    public static final String e(String value) {
        q.g(value, "value");
        StringBuilder sb2 = new StringBuilder(value.length());
        for (int i10 = 0; i10 < value.length(); i10++) {
            char cCharAt = value.charAt(i10);
            if (m.M(",[]{}\\", cCharAt, false, 2, null)) {
                sb2.append('\\');
            }
            sb2.append(cCharAt);
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    public static final String f(List values) {
        q.g(values, "values");
        return AbstractC2399p.k0(values, null, "[", "]", 0, null, a.f1356a, 25, null);
    }
}
