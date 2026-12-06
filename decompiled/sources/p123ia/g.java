package p123ia;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
abstract class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f29620b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Logger f29619a = Logger.getLogger(g.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f29621c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f29622d = new Object();

    static List a() {
        List list;
        synchronized (f29622d) {
            list = f29621c;
        }
        return list;
    }

    static void b() {
        synchronized (f29622d) {
            f29620b = true;
        }
    }
}
