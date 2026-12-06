package R5;

import S5.AbstractC0903o;

/* JADX INFO: renamed from: R5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0849b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f6449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q5.a f6450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q5.a.d f6451c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f6452d;

    private C0849b(Q5.a aVar, Q5.a.d dVar, String str) {
        this.f6450b = aVar;
        this.f6451c = dVar;
        this.f6452d = str;
        this.f6449a = AbstractC0903o.b(aVar, dVar, str);
    }

    public static C0849b a(Q5.a aVar, Q5.a.d dVar, String str) {
        return new C0849b(aVar, dVar, str);
    }

    public final String b() {
        return this.f6450b.d();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0849b)) {
            return false;
        }
        C0849b c0849b = (C0849b) obj;
        return AbstractC0903o.a(this.f6450b, c0849b.f6450b) && AbstractC0903o.a(this.f6451c, c0849b.f6451c) && AbstractC0903o.a(this.f6452d, c0849b.f6452d);
    }

    public final int hashCode() {
        return this.f6449a;
    }
}
