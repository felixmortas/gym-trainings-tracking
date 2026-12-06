package p150kb;

import p053da.g;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f30866a = Boolean.parseBoolean(g.d("otel.experimental.sdk.metrics.debug", "false"));

    public static String a() {
        return "To enable better debugging, run your JVM with -Dotel.experimental.sdk.metrics.debug=true";
    }

    public static boolean b() {
        return f30866a;
    }
}
