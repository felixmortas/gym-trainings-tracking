package Tb;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Function1 f7659b;

    public B(Object obj, Function1 function1) {
        this.f7658a = obj;
        this.f7659b = function1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        return kotlin.jvm.internal.q.b(this.f7658a, b10.f7658a) && kotlin.jvm.internal.q.b(this.f7659b, b10.f7659b);
    }

    public int hashCode() {
        Object obj = this.f7658a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f7659b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.f7658a + ", onCancellation=" + this.f7659b + ')';
    }
}
