package p282v0;

import p152l0.C2212t;
import p191o0.AbstractC2240a;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C2212t f36325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2212t f36326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f36328e;

    public l(String str, C2212t c2212t, C2212t c2212t2, int i10, int i11) {
        AbstractC2240a.a(i10 == 0 || i11 == 0);
        this.f36324a = AbstractC2240a.d(str);
        this.f36325b = (C2212t) AbstractC2240a.e(c2212t);
        this.f36326c = (C2212t) AbstractC2240a.e(c2212t2);
        this.f36327d = i10;
        this.f36328e = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f36327d == lVar.f36327d && this.f36328e == lVar.f36328e && this.f36324a.equals(lVar.f36324a) && this.f36325b.equals(lVar.f36325b) && this.f36326c.equals(lVar.f36326c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f36327d) * 31) + this.f36328e) * 31) + this.f36324a.hashCode()) * 31) + this.f36325b.hashCode()) * 31) + this.f36326c.hashCode();
    }
}
