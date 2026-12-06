package androidx.datastore.preferences.protobuf;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e0 extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f13266a;

    public e0(J j10) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f13266a = null;
    }

    public C1167v a() {
        return new C1167v(getMessage());
    }
}
