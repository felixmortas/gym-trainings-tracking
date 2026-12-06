package Da;

/* JADX INFO: loaded from: classes2.dex */
public interface b {
    static b a(Throwable th) {
        return new a(false, th);
    }

    static b b() {
        return new a(true, null);
    }

    Throwable getError();

    boolean isSuccessful();
}
