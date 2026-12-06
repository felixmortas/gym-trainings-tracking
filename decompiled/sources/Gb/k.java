package Gb;

import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
abstract class k {
    private static final int a(String str) {
        int iY;
        char c10 = File.separatorChar;
        int iY2 = Rb.m.Y(str, c10, 0, false, 4, null);
        if (iY2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c10 || (iY = Rb.m.Y(str, c10, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iY3 = Rb.m.Y(str, c10, iY + 1, false, 4, null);
            return iY3 >= 0 ? iY3 + 1 : str.length();
        }
        if (iY2 > 0 && str.charAt(iY2 - 1) == ':') {
            return iY2 + 1;
        }
        if (iY2 == -1 && Rb.m.Q(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    public static final boolean b(File file) {
        kotlin.jvm.internal.q.g(file, "<this>");
        String path = file.getPath();
        kotlin.jvm.internal.q.f(path, "getPath(...)");
        return a(path) > 0;
    }
}
