package X9;

/* JADX INFO: loaded from: classes2.dex */
public interface h {
    g a();

    h b(e eVar, Object obj);

    h c(g gVar);

    default h d(String str, String str2) {
        return b(e.b(str), str2);
    }

    h e(e eVar, int i10);

    default h f(String str, boolean z10) {
        return b(e.d(str), Boolean.valueOf(z10));
    }
}
