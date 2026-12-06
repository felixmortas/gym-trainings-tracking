package ic;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
public abstract class P implements p097gc.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f29675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p097gc.e f29676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p097gc.e f29677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f29678d;

    public /* synthetic */ P(String str, p097gc.e eVar, p097gc.e eVar2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, eVar, eVar2);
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
        throw new IllegalArgumentException(name + " is not a valid map index");
    }

    @Override // p097gc.e
    public p097gc.i d() {
        return gc.j.c.f28838a;
    }

    @Override // p097gc.e
    public int e() {
        return this.f29678d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P)) {
            return false;
        }
        P p10 = (P) obj;
        return kotlin.jvm.internal.q.b(i(), p10.i()) && kotlin.jvm.internal.q.b(this.f29676b, p10.f29676b) && kotlin.jvm.internal.q.b(this.f29677c, p10.f29677c);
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
            int i11 = i10 % 2;
            if (i11 == 0) {
                return this.f29676b;
            }
            if (i11 == 1) {
                return this.f29677c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + i() + " expects only non-negative indices").toString());
    }

    public int hashCode() {
        return (((i().hashCode() * 31) + this.f29676b.hashCode()) * 31) + this.f29677c.hashCode();
    }

    @Override // p097gc.e
    public String i() {
        return this.f29675a;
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
        return i() + '(' + this.f29676b + ", " + this.f29677c + ')';
    }

    private P(String str, p097gc.e eVar, p097gc.e eVar2) {
        this.f29675a = str;
        this.f29676b = eVar;
        this.f29677c = eVar2;
        this.f29678d = 2;
    }
}
