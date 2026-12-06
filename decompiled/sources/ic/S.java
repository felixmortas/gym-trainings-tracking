package ic;

/* JADX INFO: loaded from: classes3.dex */
public abstract class S extends p0 {
    protected abstract String Z(String str, String str2);

    protected String a0(p097gc.e descriptor, int i10) {
        kotlin.jvm.internal.q.g(descriptor, "descriptor");
        return descriptor.f(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ic.p0
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public final String V(p097gc.e eVar, int i10) {
        kotlin.jvm.internal.q.g(eVar, "<this>");
        return c0(a0(eVar, i10));
    }

    protected final String c0(String nestedName) {
        kotlin.jvm.internal.q.g(nestedName, "nestedName");
        String str = (String) U();
        if (str == null) {
            str = "";
        }
        return Z(str, nestedName);
    }
}
