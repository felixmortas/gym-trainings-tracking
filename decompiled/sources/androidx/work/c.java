package androidx.work;

import T1.x;
import android.content.Context;
import com.google.common.util.concurrent.p;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f16492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WorkerParameters f16493b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f16494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f16495d;

    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.c$a$a, reason: collision with other inner class name */
        public static final class C0290a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f16496a;

            public C0290a() {
                this(androidx.work.b.f16489c);
            }

            public androidx.work.b e() {
                return this.f16496a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0290a.class != obj.getClass()) {
                    return false;
                }
                return this.f16496a.equals(((C0290a) obj).f16496a);
            }

            public int hashCode() {
                return (C0290a.class.getName().hashCode() * 31) + this.f16496a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f16496a + '}';
            }

            public C0290a(androidx.work.b bVar) {
                this.f16496a = bVar;
            }
        }

        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: renamed from: androidx.work.c$a$c, reason: collision with other inner class name */
        public static final class C0291c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f16497a;

            public C0291c() {
                this(androidx.work.b.f16489c);
            }

            public androidx.work.b e() {
                return this.f16497a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0291c.class != obj.getClass()) {
                    return false;
                }
                return this.f16497a.equals(((C0291c) obj).f16497a);
            }

            public int hashCode() {
                return (C0291c.class.getName().hashCode() * 31) + this.f16497a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f16497a + '}';
            }

            public C0291c(androidx.work.b bVar) {
                this.f16497a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0290a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new C0291c();
        }

        public static a d(androidx.work.b bVar) {
            return new C0291c(bVar);
        }
    }

    public c(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f16492a = context;
        this.f16493b = workerParameters;
    }

    public final Context b() {
        return this.f16492a;
    }

    public Executor c() {
        return this.f16493b.a();
    }

    public p d() {
        androidx.work.impl.utils.futures.c cVarU = androidx.work.impl.utils.futures.c.u();
        cVarU.r(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return cVarU;
    }

    public final UUID f() {
        return this.f16493b.c();
    }

    public final b g() {
        return this.f16493b.d();
    }

    public final int h() {
        return this.f16493b.e();
    }

    public p003a2.b i() {
        return this.f16493b.f();
    }

    public x j() {
        return this.f16493b.g();
    }

    public final boolean k() {
        return this.f16494c;
    }

    public final boolean l() {
        return this.f16495d;
    }

    public void m() {
    }

    public final void n() {
        this.f16495d = true;
    }

    public abstract p o();

    public final void p() {
        this.f16494c = true;
        m();
    }
}
