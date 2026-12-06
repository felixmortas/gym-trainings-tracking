package U8;

import O7.c;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8477a = new a();

    private a() {
    }

    public final void a(c databaseProvider) {
        q.g(databaseProvider, "databaseProvider");
        databaseProvider.a().i("outcome", "name = \"os__session_duration\" AND (session_time = 0 OR session_time IS NULL)", null);
    }
}
