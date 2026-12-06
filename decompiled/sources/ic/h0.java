package ic;

import java.util.List;
import p293vb.C2330h;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 implements p097gc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p097gc.d f29723b;

    public h0(String serialName, p097gc.d kind) {
        kotlin.jvm.internal.q.g(serialName, "serialName");
        kotlin.jvm.internal.q.g(kind, "kind");
        this.f29722a = serialName;
        this.f29723b = kind;
    }

    private final Void a() {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // p097gc.e
    public boolean b() {
        return gc.e.a.c(this);
    }

    @Override // p097gc.e
    public int c(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        a();
        throw new C2330h();
    }

    @Override // p097gc.e
    public int e() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return kotlin.jvm.internal.q.b(i(), h0Var.i()) && kotlin.jvm.internal.q.b(d(), h0Var.d());
    }

    @Override // p097gc.e
    public String f(int i10) {
        a();
        throw new C2330h();
    }

    @Override // p097gc.e
    public List g(int i10) {
        a();
        throw new C2330h();
    }

    @Override // p097gc.e
    public List getAnnotations() {
        return gc.e.a.a(this);
    }

    @Override // p097gc.e
    public p097gc.e h(int i10) {
        a();
        throw new C2330h();
    }

    public int hashCode() {
        return i().hashCode() + (d().hashCode() * 31);
    }

    @Override // p097gc.e
    public String i() {
        return this.f29722a;
    }

    @Override // p097gc.e
    public boolean isInline() {
        return gc.e.a.b(this);
    }

    @Override // p097gc.e
    public boolean j(int i10) {
        a();
        throw new C2330h();
    }

    @Override // p097gc.e
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public p097gc.d d() {
        return this.f29723b;
    }

    public String toString() {
        return "PrimitiveDescriptor(" + i() + ')';
    }
}
