package I;

/* JADX INFO: loaded from: classes.dex */
public class k extends RuntimeException {
    public k() {
        this(null);
    }

    public k(String str) {
        super(L.c.e(str, "The operation has been canceled."));
    }
}
