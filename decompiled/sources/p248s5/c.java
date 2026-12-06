package p248s5;

import p222q5.d;
import p222q5.g;

/* JADX INFO: loaded from: classes2.dex */
final class c extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o f35609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f35610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f35611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f35612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p222q5.c f35613e;

    static final class b extends n.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o f35614a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f35615b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f35616c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private g f35617d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p222q5.c f35618e;

        b() {
        }

        @Override // s5.n.a
        public n a() {
            String str = "";
            if (this.f35614a == null) {
                str = " transportContext";
            }
            if (this.f35615b == null) {
                str = str + " transportName";
            }
            if (this.f35616c == null) {
                str = str + " event";
            }
            if (this.f35617d == null) {
                str = str + " transformer";
            }
            if (this.f35618e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f35614a, this.f35615b, this.f35616c, this.f35617d, this.f35618e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // s5.n.a
        n.a b(p222q5.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f35618e = cVar;
            return this;
        }

        @Override // s5.n.a
        n.a c(d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f35616c = dVar;
            return this;
        }

        @Override // s5.n.a
        n.a d(g gVar) {
            if (gVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f35617d = gVar;
            return this;
        }

        @Override // s5.n.a
        public n.a e(o oVar) {
            if (oVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f35614a = oVar;
            return this;
        }

        @Override // s5.n.a
        public n.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f35615b = str;
            return this;
        }
    }

    @Override // p248s5.n
    public p222q5.c b() {
        return this.f35613e;
    }

    @Override // p248s5.n
    d c() {
        return this.f35611c;
    }

    @Override // p248s5.n
    g e() {
        return this.f35612d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof n) {
            n nVar = (n) obj;
            if (this.f35609a.equals(nVar.f()) && this.f35610b.equals(nVar.g()) && this.f35611c.equals(nVar.c()) && this.f35612d.equals(nVar.e()) && this.f35613e.equals(nVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // p248s5.n
    public o f() {
        return this.f35609a;
    }

    @Override // p248s5.n
    public String g() {
        return this.f35610b;
    }

    public int hashCode() {
        return ((((((((this.f35609a.hashCode() ^ 1000003) * 1000003) ^ this.f35610b.hashCode()) * 1000003) ^ this.f35611c.hashCode()) * 1000003) ^ this.f35612d.hashCode()) * 1000003) ^ this.f35613e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f35609a + ", transportName=" + this.f35610b + ", event=" + this.f35611c + ", transformer=" + this.f35612d + ", encoding=" + this.f35613e + "}";
    }

    private c(o oVar, String str, d dVar, g gVar, p222q5.c cVar) {
        this.f35609a = oVar;
        this.f35610b = str;
        this.f35611c = dVar;
        this.f35612d = gVar;
        this.f35613e = cVar;
    }
}
