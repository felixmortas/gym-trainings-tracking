package p060e3;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.k;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27579a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f27580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Lazy f27581c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f27582d;

    /* JADX INFO: renamed from: e3.a$a, reason: collision with other inner class name */
    static final class C0524a extends r implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0524a f27583a = new C0524a();

        C0524a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExecutorService invoke() {
            return Executors.newCachedThreadPool();
        }
    }

    static {
        String string = a.class.toString();
        q.f(string, "GpsTopicsManager::class.java.toString()");
        f27580b = string;
        f27581c = k.a(C0524a.f27583a);
        f27582d = new AtomicBoolean(false);
    }

    private a() {
    }

    public static final void a() {
        if (A4.a.c(a.class)) {
            return;
        }
        try {
            f27582d.set(true);
        } catch (Throwable th) {
            A4.a.b(th, a.class);
        }
    }
}
