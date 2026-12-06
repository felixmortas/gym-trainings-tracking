package p293vb;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
final class u implements Lazy, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Function0 f36892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f36893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f36894c;

    public u(Function0 initializer, Object obj) {
        q.g(initializer, "initializer");
        this.f36892a = initializer;
        this.f36893b = D.f36853a;
        this.f36894c = obj == null ? this : obj;
    }

    private final Object writeReplace() {
        return new C2329g(getValue());
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        Object objInvoke;
        Object obj = this.f36893b;
        D d10 = D.f36853a;
        if (obj != d10) {
            return obj;
        }
        synchronized (this.f36894c) {
            objInvoke = this.f36893b;
            if (objInvoke == d10) {
                Function0 function0 = this.f36892a;
                q.d(function0);
                objInvoke = function0.invoke();
                this.f36893b = objInvoke;
                this.f36892a = null;
            }
        }
        return objInvoke;
    }

    @Override // kotlin.Lazy
    public boolean i() {
        return this.f36893b != D.f36853a;
    }

    public String toString() {
        return i() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ u(Function0 function0, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? null : obj);
    }
}
