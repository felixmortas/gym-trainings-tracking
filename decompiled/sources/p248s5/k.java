package p248s5;

import java.util.concurrent.Executor;
import p274u5.b;
import p274u5.d;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final k f35641a = new k();
    }

    public static k a() {
        return a.f35641a;
    }

    public static Executor b() {
        return (Executor) d.c(j.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
