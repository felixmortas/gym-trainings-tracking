package K7;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f4323b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f4324c;

    public e(Function1 create) {
        q.g(create, "create");
        this.f4323b = create;
    }

    @Override // K7.d
    public Object c(a provider) {
        q.g(provider, "provider");
        Object obj = this.f4324c;
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.f4323b.invoke(provider);
        this.f4324c = objInvoke;
        return objInvoke;
    }
}
