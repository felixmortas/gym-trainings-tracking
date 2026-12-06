package ic;

import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements p097gc.e, InterfaceC2050l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p097gc.e f29728a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f29729b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f29730c;

    public j0(p097gc.e original) {
        kotlin.jvm.internal.q.g(original, "original");
        this.f29728a = original;
        this.f29729b = original.i() + '?';
        this.f29730c = Z.a(original);
    }

    @Override // ic.InterfaceC2050l
    public Set a() {
        return this.f29730c;
    }

    @Override // p097gc.e
    public boolean b() {
        return true;
    }

    @Override // p097gc.e
    public int c(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        return this.f29728a.c(name);
    }

    @Override // p097gc.e
    public p097gc.i d() {
        return this.f29728a.d();
    }

    @Override // p097gc.e
    public int e() {
        return this.f29728a.e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j0) && kotlin.jvm.internal.q.b(this.f29728a, ((j0) obj).f29728a);
    }

    @Override // p097gc.e
    public String f(int i10) {
        return this.f29728a.f(i10);
    }

    @Override // p097gc.e
    public List g(int i10) {
        return this.f29728a.g(i10);
    }

    @Override // p097gc.e
    public List getAnnotations() {
        return this.f29728a.getAnnotations();
    }

    @Override // p097gc.e
    public p097gc.e h(int i10) {
        return this.f29728a.h(i10);
    }

    public int hashCode() {
        return this.f29728a.hashCode() * 31;
    }

    @Override // p097gc.e
    public String i() {
        return this.f29729b;
    }

    @Override // p097gc.e
    public boolean isInline() {
        return this.f29728a.isInline();
    }

    @Override // p097gc.e
    public boolean j(int i10) {
        return this.f29728a.j(i10);
    }

    public final p097gc.e k() {
        return this.f29728a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f29728a);
        sb2.append('?');
        return sb2.toString();
    }
}
