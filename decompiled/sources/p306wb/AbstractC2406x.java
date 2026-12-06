package p306wb;

import Ob.g;
import java.util.List;
import kotlin.jvm.internal.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: wb.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2406x extends AbstractC2405w {
    public static List M(List list) {
        q.g(list, "<this>");
        return new T(list);
    }

    public static List N(List list) {
        q.g(list, "<this>");
        return new S(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int O(List list, int i10) {
        if (i10 >= 0 && i10 <= r.m(list)) {
            return r.m(list) - i10;
        }
        throw new IndexOutOfBoundsException("Element index " + i10 + " must be in range [" + new g(0, r.m(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int P(List list, int i10) {
        return r.m(list) - i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(List list, int i10) {
        if (i10 >= 0 && i10 <= list.size()) {
            return list.size() - i10;
        }
        throw new IndexOutOfBoundsException("Position index " + i10 + " must be in range [" + new g(0, list.size()) + "].");
    }
}
