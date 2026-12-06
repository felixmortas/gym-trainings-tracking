package p135j9;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f30536a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final boolean f30537b;

    static {
        f30537b = Build.VERSION.SDK_INT < 30;
    }

    private a() {
    }

    public final boolean a() {
        return f30537b;
    }
}
