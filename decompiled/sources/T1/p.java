package T1;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class p extends w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f7608e = new b(null);

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a builder) {
        super(builder.e(), builder.h(), builder.f());
        kotlin.jvm.internal.q.g(builder, "builder");
    }

    public static final class a extends w.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class workerClass, long j10, TimeUnit repeatIntervalTimeUnit) {
            super(workerClass);
            kotlin.jvm.internal.q.g(workerClass, "workerClass");
            kotlin.jvm.internal.q.g(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
            h().l(repeatIntervalTimeUnit.toMillis(j10));
        }

        @Override // T1.w.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public p c() {
            if (d() && h().f9717j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            if (h().f9724q) {
                throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
            }
            return new p(this);
        }

        @Override // T1.w.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a g() {
            return this;
        }
    }
}
