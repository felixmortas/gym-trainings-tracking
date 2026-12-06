package F4;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K f2349a = new K();

    private K() {
    }

    public static final boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return !(Rb.m.Y(str, ' ', 0, false, 6, null) >= 0);
    }
}
