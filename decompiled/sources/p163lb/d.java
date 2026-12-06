package p163lb;

import p096gb.M;

/* JADX INFO: loaded from: classes2.dex */
final class d extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f31918c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f31919d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final M f31920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final e f31921f;

    d(String str, String str2, M m10, e eVar) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f31918c = str;
        if (str2 == null) {
            throw new NullPointerException("Null description");
        }
        this.f31919d = str2;
        if (m10 == null) {
            throw new NullPointerException("Null view");
        }
        this.f31920e = m10;
        if (eVar == null) {
            throw new NullPointerException("Null sourceInstrument");
        }
        this.f31921f = eVar;
    }

    @Override // p163lb.f
    public String c() {
        return this.f31919d;
    }

    @Override // p163lb.f
    public String d() {
        return this.f31918c;
    }

    @Override // p163lb.f
    public e e() {
        return this.f31921f;
    }

    @Override // p163lb.f
    public M f() {
        return this.f31920e;
    }

    public String toString() {
        return "MetricDescriptor{name=" + this.f31918c + ", description=" + this.f31919d + ", view=" + this.f31920e + ", sourceInstrument=" + this.f31921f + "}";
    }
}
