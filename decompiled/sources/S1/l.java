package S1;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Set f6798c = new HashSet();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f6799a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6800b;

    public static class a extends l {
        a(String str, String str2) {
            super(str, str2);
        }
    }

    public static class b extends l {
        b(String str, String str2) {
            super(str, str2);
        }
    }

    l(String str, String str2) {
        this.f6799a = str;
        this.f6800b = str2;
        f6798c.add(this);
    }
}
