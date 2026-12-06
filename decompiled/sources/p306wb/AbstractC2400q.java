package p306wb;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.q;
import p319xb.b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: wb.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2400q {
    public static List a(List builder) {
        q.g(builder, "builder");
        return ((b) builder).t();
    }

    public static final Object[] b(Object[] objArr, boolean z10) {
        q.g(objArr, "<this>");
        if (z10 && q.b(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        q.f(objArrCopyOf, "copyOf(...)");
        return objArrCopyOf;
    }

    public static List c() {
        return new b(0, 1, null);
    }

    public static List d(int i10) {
        return new b(i10);
    }

    public static List e(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        q.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }

    public static Object[] f(int i10, Object[] array) {
        q.g(array, "array");
        if (i10 < array.length) {
            array[i10] = null;
        }
        return array;
    }
}
