package p235r5;

/* JADX INFO: loaded from: classes2.dex */
final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f35224a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f35225b;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f35226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.b f35227b;

        b() {
        }

        @Override // r5.o.a
        public o a() {
            return new i(this.f35226a, this.f35227b);
        }

        @Override // r5.o.a
        public o.a b(o.b bVar) {
            this.f35227b = bVar;
            return this;
        }

        @Override // r5.o.a
        public o.a c(o.c cVar) {
            this.f35226a = cVar;
            return this;
        }
    }

    @Override // p235r5.o
    public o.b b() {
        return this.f35225b;
    }

    @Override // p235r5.o
    public o.c c() {
        return this.f35224a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            o.c cVar = this.f35224a;
            if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
                o.b bVar = this.f35225b;
                if (bVar != null ? bVar.equals(oVar.b()) : oVar.b() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f35224a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f35225b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f35224a + ", mobileSubtype=" + this.f35225b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f35224a = cVar;
        this.f35225b = bVar;
    }
}
