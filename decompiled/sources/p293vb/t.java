package p293vb;

import androidx.concurrent.futures.b;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
final class t implements Lazy, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f36887d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f36888e = AtomicReferenceFieldUpdater.newUpdater(t.class, Object.class, "b");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Function0 f36889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f36890b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f36891c;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public t(Function0 initializer) {
        q.g(initializer, "initializer");
        this.f36889a = initializer;
        D d10 = D.f36853a;
        this.f36890b = d10;
        this.f36891c = d10;
    }

    private final Object writeReplace() {
        return new C2329g(getValue());
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object obj = this.f36890b;
        D d10 = D.f36853a;
        if (obj != d10) {
            return obj;
        }
        Function0 function0 = this.f36889a;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            if (b.a(f36888e, this, d10, objInvoke)) {
                this.f36889a = null;
                return objInvoke;
            }
        }
        return this.f36890b;
    }

    @Override // kotlin.Lazy
    public boolean i() {
        return this.f36890b != D.f36853a;
    }

    public String toString() {
        return i() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
