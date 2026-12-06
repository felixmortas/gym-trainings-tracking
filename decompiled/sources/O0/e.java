package O0;

import com.google.common.collect.C1769y;
import io.sentry.Session;
import p152l0.x;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5227b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b f5228c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5229d;

    public interface a {
        e a(x xVar);
    }

    public interface b {
        default boolean a(String str) {
            return true;
        }

        default int b(int i10) {
            return -2147483647;
        }

        C1769y c();
    }

    public e(String str, String str2, b bVar, int i10) {
        boolean z10 = true;
        AbstractC2240a.a(str == null || str.length() <= 64);
        if (str2 != null && str2.length() > 64) {
            z10 = false;
        }
        AbstractC2240a.a(z10);
        AbstractC2240a.e(bVar);
        this.f5226a = str;
        this.f5227b = str2;
        this.f5228c = bVar;
        this.f5229d = i10;
    }

    public boolean a() {
        return this.f5228c.a("br");
    }

    public boolean b() {
        return this.f5228c.a("bl");
    }

    public boolean c() {
        return this.f5228c.a("bs");
    }

    public boolean d() {
        return this.f5228c.a("cid");
    }

    public boolean e() {
        return this.f5228c.a("dl");
    }

    public boolean f() {
        return this.f5228c.a("rtp");
    }

    public boolean g() {
        return this.f5228c.a("mtp");
    }

    public boolean h() {
        return this.f5228c.a("nor");
    }

    public boolean i() {
        return this.f5228c.a("nrr");
    }

    public boolean j() {
        return this.f5228c.a("d");
    }

    public boolean k() {
        return this.f5228c.a("ot");
    }

    public boolean l() {
        return this.f5228c.a("pr");
    }

    public boolean m() {
        return this.f5228c.a(Session.JsonKeys.SID);
    }

    public boolean n() {
        return this.f5228c.a("su");
    }

    public boolean o() {
        return this.f5228c.a("st");
    }

    public boolean p() {
        return this.f5228c.a("sf");
    }

    public boolean q() {
        return this.f5228c.a("tb");
    }
}
