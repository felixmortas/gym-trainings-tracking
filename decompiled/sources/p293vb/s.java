package p293vb;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {
    public static final Object a(Throwable exception) {
        q.g(exception, "exception");
        return new r.b(exception);
    }

    public static final void b(Object obj) {
        if (obj instanceof r.b) {
            throw ((r.b) obj).f36886a;
        }
    }
}
