package Ab;

import io.sentry.protocol.FeatureFlag;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.r;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements d, kotlin.coroutines.jvm.internal.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final a f581b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f582c = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, FeatureFlag.JsonKeys.RESULT);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f583a;
    private volatile Object result;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public i(d delegate, Object obj) {
        q.g(delegate, "delegate");
        this.f583a = delegate;
        this.result = obj;
    }

    public final Object a() throws Throwable {
        Object obj = this.result;
        Bb.a aVar = Bb.a.UNDECIDED;
        if (obj == aVar) {
            if (androidx.concurrent.futures.b.a(f582c, this, aVar, Bb.b.e())) {
                return Bb.b.e();
            }
            obj = this.result;
        }
        if (obj == Bb.a.RESUMED) {
            return Bb.b.e();
        }
        if (obj instanceof r.b) {
            throw ((r.b) obj).f36886a;
        }
        return obj;
    }

    @Override // kotlin.coroutines.jvm.internal.e
    public kotlin.coroutines.jvm.internal.e getCallerFrame() {
        d dVar = this.f583a;
        if (dVar instanceof kotlin.coroutines.jvm.internal.e) {
            return (kotlin.coroutines.jvm.internal.e) dVar;
        }
        return null;
    }

    @Override // Ab.d
    public g getContext() {
        return this.f583a.getContext();
    }

    @Override // Ab.d
    public void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            Bb.a aVar = Bb.a.UNDECIDED;
            if (obj2 == aVar) {
                if (androidx.concurrent.futures.b.a(f582c, this, aVar, obj)) {
                    return;
                }
            } else {
                if (obj2 != Bb.b.e()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (androidx.concurrent.futures.b.a(f582c, this, Bb.b.e(), Bb.a.RESUMED)) {
                    this.f583a.resumeWith(obj);
                    return;
                }
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.f583a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(d delegate) {
        this(delegate, Bb.a.UNDECIDED);
        q.g(delegate, "delegate");
    }
}
