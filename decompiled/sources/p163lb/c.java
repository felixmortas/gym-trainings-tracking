package p163lb;

import p096gb.s;
import p096gb.t;

/* JADX INFO: loaded from: classes2.dex */
final class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31912c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31913d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f31914e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final s f31915f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t f31916g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f31917h;

    c(String str, String str2, String str3, s sVar, t tVar, a aVar) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f31912c = str;
        if (str2 == null) {
            throw new NullPointerException("Null description");
        }
        this.f31913d = str2;
        if (str3 == null) {
            throw new NullPointerException("Null unit");
        }
        this.f31914e = str3;
        if (sVar == null) {
            throw new NullPointerException("Null type");
        }
        this.f31915f = sVar;
        if (tVar == null) {
            throw new NullPointerException("Null valueType");
        }
        this.f31916g = tVar;
        if (aVar == null) {
            throw new NullPointerException("Null advice");
        }
        this.f31917h = aVar;
    }

    @Override // p163lb.e
    public a b() {
        return this.f31917h;
    }

    @Override // p163lb.e
    public String c() {
        return this.f31913d;
    }

    @Override // p163lb.e
    public String d() {
        return this.f31912c;
    }

    @Override // p163lb.e
    public s f() {
        return this.f31915f;
    }

    @Override // p163lb.e
    public String g() {
        return this.f31914e;
    }

    @Override // p163lb.e
    public t h() {
        return this.f31916g;
    }

    public String toString() {
        return "InstrumentDescriptor{name=" + this.f31912c + ", description=" + this.f31913d + ", unit=" + this.f31914e + ", type=" + this.f31915f + ", valueType=" + this.f31916g + ", advice=" + this.f31917h + "}";
    }
}
