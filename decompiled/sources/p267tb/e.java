package p267tb;

/* JADX INFO: loaded from: classes2.dex */
public interface e {
    static e a() {
        return a.INSTANCE;
    }

    static e b() {
        return b.INSTANCE;
    }

    static e c(e eVar) {
        return e(eVar).a();
    }

    static d e(e eVar) {
        return new d(eVar);
    }

    String getDescription();
}
