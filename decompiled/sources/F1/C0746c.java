package F1;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p293vb.H;

/* JADX INFO: renamed from: F1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0746c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f2050m = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public J1.h f2051a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f2052b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Runnable f2053c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f2054d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f2055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Executor f2056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private J1.g f2059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f2060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Runnable f2061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Runnable f2062l;

    /* JADX INFO: renamed from: F1.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0746c(long j10, TimeUnit autoCloseTimeUnit, Executor autoCloseExecutor) {
        kotlin.jvm.internal.q.g(autoCloseTimeUnit, "autoCloseTimeUnit");
        kotlin.jvm.internal.q.g(autoCloseExecutor, "autoCloseExecutor");
        this.f2052b = new Handler(Looper.getMainLooper());
        this.f2054d = new Object();
        this.f2055e = autoCloseTimeUnit.toMillis(j10);
        this.f2056f = autoCloseExecutor;
        this.f2058h = SystemClock.uptimeMillis();
        this.f2061k = new Runnable() { // from class: F1.a
            @Override // java.lang.Runnable
            public final void run() {
                C0746c.f(this.f2048a);
            }
        };
        this.f2062l = new Runnable() { // from class: F1.b
            @Override // java.lang.Runnable
            public final void run() {
                C0746c.c(this.f2049a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(C0746c this$0) {
        H h10;
        kotlin.jvm.internal.q.g(this$0, "this$0");
        synchronized (this$0.f2054d) {
            try {
                if (SystemClock.uptimeMillis() - this$0.f2058h < this$0.f2055e) {
                    return;
                }
                if (this$0.f2057g != 0) {
                    return;
                }
                Runnable runnable = this$0.f2053c;
                if (runnable != null) {
                    runnable.run();
                    h10 = H.f36859a;
                } else {
                    h10 = null;
                }
                if (h10 == null) {
                    throw new IllegalStateException("onAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                }
                J1.g gVar = this$0.f2059i;
                if (gVar != null && gVar.isOpen()) {
                    gVar.close();
                }
                this$0.f2059i = null;
                H h11 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(C0746c this$0) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        this$0.f2056f.execute(this$0.f2062l);
    }

    public final void d() {
        synchronized (this.f2054d) {
            try {
                this.f2060j = true;
                J1.g gVar = this.f2059i;
                if (gVar != null) {
                    gVar.close();
                }
                this.f2059i = null;
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        synchronized (this.f2054d) {
            try {
                int i10 = this.f2057g;
                if (i10 <= 0) {
                    throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
                }
                int i11 = i10 - 1;
                this.f2057g = i11;
                if (i11 == 0) {
                    if (this.f2059i == null) {
                        return;
                    } else {
                        this.f2052b.postDelayed(this.f2061k, this.f2055e);
                    }
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object g(Function1 block) {
        kotlin.jvm.internal.q.g(block, "block");
        try {
            return block.invoke(j());
        } finally {
            e();
        }
    }

    public final J1.g h() {
        return this.f2059i;
    }

    public final J1.h i() {
        J1.h hVar = this.f2051a;
        if (hVar != null) {
            return hVar;
        }
        kotlin.jvm.internal.q.v("delegateOpenHelper");
        return null;
    }

    public final J1.g j() {
        synchronized (this.f2054d) {
            this.f2052b.removeCallbacks(this.f2061k);
            this.f2057g++;
            if (this.f2060j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            }
            J1.g gVar = this.f2059i;
            if (gVar != null && gVar.isOpen()) {
                return gVar;
            }
            J1.g writableDatabase = i().getWritableDatabase();
            this.f2059i = writableDatabase;
            return writableDatabase;
        }
    }

    public final void k(J1.h delegateOpenHelper) {
        kotlin.jvm.internal.q.g(delegateOpenHelper, "delegateOpenHelper");
        n(delegateOpenHelper);
    }

    public final boolean l() {
        return !this.f2060j;
    }

    public final void m(Runnable onAutoClose) {
        kotlin.jvm.internal.q.g(onAutoClose, "onAutoClose");
        this.f2053c = onAutoClose;
    }

    public final void n(J1.h hVar) {
        kotlin.jvm.internal.q.g(hVar, "<set-?>");
        this.f2051a = hVar;
    }
}
