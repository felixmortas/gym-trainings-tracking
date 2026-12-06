package p163lb;

import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import p096gb.M;
import p137jb.a;
import p150kb.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f31924a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31925b;

    f() {
    }

    public static f a(M m10, c cVar, e eVar) {
        d dVar = new d(m10.g() == null ? eVar.d() : m10.g(), m10.f() == null ? eVar.c() : m10.f(), m10, eVar);
        ((f) dVar).f31924a.set(cVar);
        return dVar;
    }

    public String b() {
        return a.a(f().c());
    }

    public abstract String c();

    public abstract String d();

    public abstract e e();

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (d().equalsIgnoreCase(fVar.d()) && c().equals(fVar.c()) && f().equals(fVar.f()) && e().equals(fVar.e())) {
                return true;
            }
        }
        return false;
    }

    public abstract M f();

    public final c g() {
        c cVar = (c) this.f31924a.get();
        return cVar == null ? c.b() : cVar;
    }

    public final int hashCode() {
        int i10 = this.f31925b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((((d().toLowerCase(Locale.ROOT).hashCode() ^ 1000003) * 1000003) ^ c().hashCode()) * 1000003) ^ f().hashCode()) * 1000003) ^ e().hashCode();
        this.f31925b = iHashCode;
        return iHashCode;
    }
}
