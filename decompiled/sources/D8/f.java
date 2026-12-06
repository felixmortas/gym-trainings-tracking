package D8;

/* JADX INFO: loaded from: classes2.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f1615a = new f();

    private f() {
    }

    public final boolean a(int i10) {
        return i10 >= 9;
    }

    public final int b(int i10) {
        if (i10 >= 9) {
            return 5;
        }
        if (i10 >= 7) {
            return 4;
        }
        if (i10 >= 5) {
            return 3;
        }
        if (i10 >= 3) {
            return 2;
        }
        return i10 >= 1 ? 1 : 0;
    }

    public final int c(int i10) {
        if (i10 >= 9) {
            return 2;
        }
        if (i10 >= 7) {
            return 1;
        }
        if (i10 >= 5) {
            return 0;
        }
        return i10 >= 3 ? -1 : -2;
    }
}
