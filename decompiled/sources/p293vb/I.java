package p293vb;

import java.io.Serializable;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class I implements Lazy, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Function0 f36860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f36861b;

    public I(Function0 initializer) {
        q.g(initializer, "initializer");
        this.f36860a = initializer;
        this.f36861b = D.f36853a;
    }

    private final Object writeReplace() {
        return new C2329g(getValue());
    }

    @Override // kotlin.Lazy
    public Object getValue() {
        if (this.f36861b == D.f36853a) {
            Function0 function0 = this.f36860a;
            q.d(function0);
            this.f36861b = function0.invoke();
            this.f36860a = null;
        }
        return this.f36861b;
    }

    @Override // kotlin.Lazy
    public boolean i() {
        return this.f36861b != D.f36853a;
    }

    public String toString() {
        return i() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
