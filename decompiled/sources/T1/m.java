package T1;

import androidx.work.OverwritingInputMerger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
public final class m extends w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f7601e = new b(null);

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final m a(Class workerClass) {
            kotlin.jvm.internal.q.g(workerClass, "workerClass");
            return (m) new a(workerClass).b();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(a builder) {
        super(builder.e(), builder.h(), builder.f());
        kotlin.jvm.internal.q.g(builder, "builder");
    }

    public static final m e(Class cls) {
        return f7601e.a(cls);
    }

    public static final class a extends w.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class workerClass) {
            super(workerClass);
            kotlin.jvm.internal.q.g(workerClass, "workerClass");
            h().f9711d = OverwritingInputMerger.class.getName();
        }

        @Override // T1.w.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public m c() {
            if (d() && h().f9717j.h()) {
                throw new IllegalArgumentException("Cannot set backoff criteria on an idle mode job");
            }
            return new m(this);
        }

        @Override // T1.w.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public a g() {
            return this;
        }
    }
}
