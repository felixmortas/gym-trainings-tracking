package ic;

import java.lang.annotation.Annotation;
import p306wb.AbstractC2392i;

/* JADX INFO: renamed from: ic.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2062y {
    public static final p069ec.b a(String serialName, Enum[] values, String[] names, Annotation[][] entryAnnotations, Annotation[] annotationArr) {
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(values, "values");
        kotlin.jvm.internal.q.g(names, "names");
        kotlin.jvm.internal.q.g(entryAnnotations, "entryAnnotations");
        C2060w c2060w = new C2060w(serialName, values.length);
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                c2060w.s(annotation);
            }
        }
        int length = values.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            Enum r10 = values[i10];
            int i12 = i11 + 1;
            String strName = (String) AbstractC2392i.J(names, i11);
            if (strName == null) {
                strName = r10.name();
            }
            C2038b0.m(c2060w, strName, false, 2, null);
            Annotation[] annotationArr2 = (Annotation[]) AbstractC2392i.J(entryAnnotations, i11);
            if (annotationArr2 != null) {
                for (Annotation annotation2 : annotationArr2) {
                    c2060w.r(annotation2);
                }
            }
            i10++;
            i11 = i12;
        }
        return new C2061x(serialName, values, c2060w);
    }

    public static final p069ec.b b(String serialName, Enum[] values) {
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(values, "values");
        return new C2061x(serialName, values);
    }
}
