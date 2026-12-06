package H3;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f3450a = new a();

    private a() {
    }

    @Override // H3.b
    public boolean a(G3.a tag) {
        q.g(tag, "tag");
        return false;
    }

    @Override // H3.b
    public void b(G3.a tag, String message, Object... args) {
        q.g(tag, "tag");
        q.g(message, "message");
        q.g(args, "args");
    }

    @Override // H3.b
    public void c(G3.a tag, String message) {
        q.g(tag, "tag");
        q.g(message, "message");
    }
}
