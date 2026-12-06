package A2;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f337a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f338b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f339c = new c();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f340d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f341e = new e();

    class a extends j {
        a() {
        }

        @Override // A2.j
        public boolean a() {
            return true;
        }

        @Override // A2.j
        public boolean b() {
            return true;
        }

        @Override // A2.j
        public boolean c(p323y2.a aVar) {
            return aVar == p323y2.a.REMOTE;
        }

        @Override // A2.j
        public boolean d(boolean z10, p323y2.a aVar, p323y2.c cVar) {
            return (aVar == p323y2.a.RESOURCE_DISK_CACHE || aVar == p323y2.a.MEMORY_CACHE) ? false : true;
        }
    }

    class b extends j {
        b() {
        }

        @Override // A2.j
        public boolean a() {
            return false;
        }

        @Override // A2.j
        public boolean b() {
            return false;
        }

        @Override // A2.j
        public boolean c(p323y2.a aVar) {
            return false;
        }

        @Override // A2.j
        public boolean d(boolean z10, p323y2.a aVar, p323y2.c cVar) {
            return false;
        }
    }

    class c extends j {
        c() {
        }

        @Override // A2.j
        public boolean a() {
            return true;
        }

        @Override // A2.j
        public boolean b() {
            return false;
        }

        @Override // A2.j
        public boolean c(p323y2.a aVar) {
            return (aVar == p323y2.a.DATA_DISK_CACHE || aVar == p323y2.a.MEMORY_CACHE) ? false : true;
        }

        @Override // A2.j
        public boolean d(boolean z10, p323y2.a aVar, p323y2.c cVar) {
            return false;
        }
    }

    class d extends j {
        d() {
        }

        @Override // A2.j
        public boolean a() {
            return false;
        }

        @Override // A2.j
        public boolean b() {
            return true;
        }

        @Override // A2.j
        public boolean c(p323y2.a aVar) {
            return false;
        }

        @Override // A2.j
        public boolean d(boolean z10, p323y2.a aVar, p323y2.c cVar) {
            return (aVar == p323y2.a.RESOURCE_DISK_CACHE || aVar == p323y2.a.MEMORY_CACHE) ? false : true;
        }
    }

    class e extends j {
        e() {
        }

        @Override // A2.j
        public boolean a() {
            return true;
        }

        @Override // A2.j
        public boolean b() {
            return true;
        }

        @Override // A2.j
        public boolean c(p323y2.a aVar) {
            return aVar == p323y2.a.REMOTE;
        }

        @Override // A2.j
        public boolean d(boolean z10, p323y2.a aVar, p323y2.c cVar) {
            return ((z10 && aVar == p323y2.a.DATA_DISK_CACHE) || aVar == p323y2.a.LOCAL) && cVar == p323y2.c.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(p323y2.a aVar);

    public abstract boolean d(boolean z10, p323y2.a aVar, p323y2.c cVar);
}
