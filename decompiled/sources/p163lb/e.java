package p163lb;

import java.util.Locale;
import p096gb.s;
import p096gb.t;
import p150kb.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f31922a = c.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f31923b;

    e() {
    }

    public static e a(String str, String str2, String str3, s sVar, t tVar, a aVar) {
        return new c(str, str2, str3, sVar, tVar, aVar);
    }

    public abstract a b();

    public abstract String c();

    public abstract String d();

    public final c e() {
        return this.f31922a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (d().equalsIgnoreCase(eVar.d()) && c().equals(eVar.c()) && g().equals(eVar.g()) && f().equals(eVar.f()) && h().equals(eVar.h())) {
                return true;
            }
        }
        return false;
    }

    public abstract s f();

    public abstract String g();

    public abstract t h();

    public final int hashCode() {
        int i10 = this.f31923b;
        if (i10 != 0) {
            return i10;
        }
        int iHashCode = ((((((((d().toLowerCase(Locale.ROOT).hashCode() ^ 1000003) * 1000003) ^ c().hashCode()) * 1000003) ^ g().hashCode()) * 1000003) ^ f().hashCode()) * 1000003) ^ h().hashCode();
        this.f31923b = iHashCode;
        return iHashCode;
    }
}
