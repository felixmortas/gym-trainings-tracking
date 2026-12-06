package p150kb;

/* JADX INFO: loaded from: classes2.dex */
public interface c {
    static c a() {
        return !a.b() ? b() : new d(Thread.currentThread().getStackTrace());
    }

    static c b() {
        return b.INSTANCE;
    }

    String c();
}
