package p197o6;

/* JADX INFO: renamed from: o6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2256b extends IllegalStateException {
    private C2256b(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(AbstractC2263i abstractC2263i) {
        String strConcat;
        if (!abstractC2263i.n()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excJ = abstractC2263i.j();
        if (excJ != null) {
            strConcat = "failure";
        } else if (abstractC2263i.o()) {
            strConcat = "result ".concat(String.valueOf(abstractC2263i.k()));
        } else {
            strConcat = abstractC2263i.m() ? "cancellation" : "unknown issue";
        }
        return new C2256b("Complete with: ".concat(strConcat), excJ);
    }
}
