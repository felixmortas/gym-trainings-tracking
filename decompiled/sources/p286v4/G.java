package p286v4;

import Rb.m;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f36457a = new G();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile String f36458b;

    private G() {
    }

    public static final String a() {
        return f36458b;
    }

    public static final boolean b() {
        String str = f36458b;
        return str != null && m.I(str, "Unity.", false, 2, null);
    }
}
