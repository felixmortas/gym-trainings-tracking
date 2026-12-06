package ic;

/* JADX INFO: loaded from: classes3.dex */
public abstract class T extends q0 {
    protected abstract String Z(String str, String str2);

    protected abstract String a0(p097gc.e eVar, int i10);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.q0
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final String W(p097gc.e eVar, int i10) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        return c0(a0(eVar, i10));
    }

    protected final String c0(String nestedName) {
        kotlin.jvm.internal.q.g(nestedName, "nestedName");
        String str = (String) V();
        if (str == null) {
            str = "";
        }
        return Z(str, nestedName);
    }
}
