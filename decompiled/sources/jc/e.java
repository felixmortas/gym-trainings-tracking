package jc;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f30573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f30574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f30578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f30579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f30580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f30581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f30582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private EnumC2153a f30583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30585m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f30586n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30587o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private lc.e f30588p;

    public e(b json) {
        kotlin.jvm.internal.q.g(json, "json");
        this.f30573a = json.f().h();
        this.f30574b = json.f().i();
        this.f30575c = json.f().j();
        this.f30576d = json.f().p();
        this.f30577e = json.f().b();
        this.f30578f = json.f().l();
        this.f30579g = json.f().m();
        this.f30580h = json.f().f();
        this.f30581i = json.f().o();
        this.f30582j = json.f().d();
        this.f30583k = json.f().e();
        this.f30584l = json.f().a();
        this.f30585m = json.f().n();
        json.f().k();
        this.f30586n = json.f().g();
        this.f30587o = json.f().c();
        this.f30588p = json.a();
    }

    public final g a() {
        if (this.f30581i) {
            if (!kotlin.jvm.internal.q.b(this.f30582j, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (this.f30583k != EnumC2153a.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (this.f30578f) {
            if (!kotlin.jvm.internal.q.b(this.f30579g, "    ")) {
                String str = this.f30579g;
                for (int i10 = 0; i10 < str.length(); i10++) {
                    char cCharAt = str.charAt(i10);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.f30579g).toString());
                    }
                }
            }
        } else if (!kotlin.jvm.internal.q.b(this.f30579g, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        return new g(this.f30573a, this.f30575c, this.f30576d, this.f30577e, this.f30578f, this.f30574b, this.f30579g, this.f30580h, this.f30581i, this.f30582j, this.f30584l, this.f30585m, null, this.f30586n, this.f30587o, this.f30583k);
    }

    public final lc.e b() {
        return this.f30588p;
    }

    public final void c(boolean z10) {
        this.f30584l = z10;
    }

    public final void d(String str) {
        kotlin.jvm.internal.q.g(str, "<set-?>");
        this.f30582j = str;
    }

    public final void e(boolean z10) {
        this.f30573a = z10;
    }

    public final void f(boolean z10) {
        this.f30574b = z10;
    }

    public final void g(boolean z10) {
        this.f30575c = z10;
    }

    public final void h(boolean z10) {
        this.f30576d = z10;
    }

    public final void i(boolean z10) {
        this.f30578f = z10;
    }

    public final void j(lc.e eVar) {
        kotlin.jvm.internal.q.g(eVar, "<set-?>");
        this.f30588p = eVar;
    }
}
