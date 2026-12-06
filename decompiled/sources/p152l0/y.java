package p152l0;

import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashSet f31628a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f31629b = "media3.common";

    public static synchronized void a(String str) {
        if (f31628a.add(str)) {
            f31629b += ", " + str;
        }
    }

    public static synchronized String b() {
        return f31629b;
    }
}
