package Gb;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
abstract class m extends l {
    public static final h k(File file, i direction) {
        kotlin.jvm.internal.q.g(file, "<this>");
        kotlin.jvm.internal.q.g(direction, "direction");
        return new h(file, direction);
    }

    public static final h l(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        return k(file, i.BOTTOM_UP);
    }
}
