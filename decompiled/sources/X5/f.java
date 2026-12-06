package X5;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f f9486a = new f();

    private f() {
    }

    public static e b() {
        return f9486a;
    }

    @Override // X5.e
    public final long a() {
        return System.currentTimeMillis();
    }

    @Override // X5.e
    public final long c() {
        return SystemClock.elapsedRealtime();
    }
}
