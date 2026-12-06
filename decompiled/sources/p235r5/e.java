package p235r5;

/* JADX INFO: loaded from: classes2.dex */
final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f35191a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p235r5.a f35192b;

    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k.b f35193a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p235r5.a f35194b;

        b() {
        }

        @Override // r5.k.a
        public k a() {
            return new e(this.f35193a, this.f35194b);
        }

        @Override // r5.k.a
        public k.a b(p235r5.a aVar) {
            this.f35194b = aVar;
            return this;
        }

        @Override // r5.k.a
        public k.a c(k.b bVar) {
            this.f35193a = bVar;
            return this;
        }
    }

    @Override // p235r5.k
    public p235r5.a b() {
        return this.f35192b;
    }

    @Override // p235r5.k
    public k.b c() {
        return this.f35191a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k) {
            k kVar = (k) obj;
            k.b bVar = this.f35191a;
            if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
                p235r5.a aVar = this.f35192b;
                if (aVar != null ? aVar.equals(kVar.b()) : kVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f35191a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        p235r5.a aVar = this.f35192b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f35191a + ", androidClientInfo=" + this.f35192b + "}";
    }

    private e(k.b bVar, p235r5.a aVar) {
        this.f35191a = bVar;
        this.f35192b = aVar;
    }
}
