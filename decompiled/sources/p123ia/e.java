package p123ia;

/* JADX INFO: loaded from: classes2.dex */
public interface e {
    static e get() {
        return i.b();
    }

    static e i() {
        return m.INSTANCE;
    }

    c a();

    default c b() {
        return a.b();
    }

    j k(c cVar);
}
