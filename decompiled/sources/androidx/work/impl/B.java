package androidx.work.impl;

/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f16499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f16500b;

    static {
        String strI = T1.k.i("WrkDbPathHelper");
        kotlin.jvm.internal.q.f(strI, "tagWithPrefix(\"WrkDbPathHelper\")");
        f16499a = strI;
        f16500b = new String[]{"-journal", "-shm", "-wal"};
    }
}
