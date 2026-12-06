package ic;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class L implements p097gc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p097gc.e f29668a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29669b;

    public /* synthetic */ L(p097gc.e eVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(eVar);
    }

    @Override // p097gc.e
    public boolean b() {
        return gc.e.a.c(this);
    }

    @Override // p097gc.e
    public int c(String name) {
        kotlin.jvm.internal.q.g(name, "name");
        Integer numL = Rb.m.l(name);
        if (numL != null) {
            return numL.intValue();
        }
        throw new IllegalArgumentException(name + " is not a valid list index");
    }

    @Override // p097gc.e
    public p097gc.i d() {
        return gc.j.b.f28837a;
    }

    @Override // p097gc.e
    public int e() {
        return this.f29669b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l10 = (L) obj;
        return kotlin.jvm.internal.q.b(this.f29668a, l10.f29668a) && kotlin.jvm.internal.q.b(i(), l10.i());
    }

    @Override // p097gc.e
    public String f(int i10) {
        return String.valueOf(i10);
    }

    @Override // p097gc.e
    public List g(int i10) {
        if (i10 >= 0) {
            return AbstractC2399p.k();
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    @Override // p097gc.e
    public List getAnnotations() {
        return gc.e.a.a(this);
    }

    @Override // p097gc.e
    public p097gc.e h(int i10) {
        if (i10 >= 0) {
            return this.f29668a;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (this.f29668a.hashCode() * 31) + i().hashCode();
    }

    @Override // p097gc.e
    public boolean isInline() {
        return gc.e.a.b(this);
    }

    @Override // p097gc.e
    public boolean j(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return i() + '(' + this.f29668a + ')';
    }

    private L(p097gc.e eVar) {
        this.f29668a = eVar;
        this.f29669b = 1;
    }
}
