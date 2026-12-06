package Z1;

import android.app.Application;

/* JADX INFO: renamed from: Z1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C1049a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1049a f9996a = new C1049a();

    private C1049a() {
    }

    public final String a() {
        String processName = Application.getProcessName();
        kotlin.jvm.internal.q.f(processName, "getProcessName()");
        return processName;
    }
}
