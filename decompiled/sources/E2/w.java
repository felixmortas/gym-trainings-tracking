package E2;

/* JADX INFO: loaded from: classes.dex */
public class w implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final w f1965a = new w();

    public static w c() {
        return f1965a;
    }

    @Override // E2.n
    public boolean a(Object obj) {
        return true;
    }

    @Override // E2.n
    public n.a b(Object obj, int i10, int i11, p323y2.i iVar) {
        return new n.a(new R2.d(obj), new b(obj));
    }

    public static class a implements o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f1966a = new a();

        public static a a() {
            return f1966a;
        }

        @Override // E2.o
        public n e(r rVar) {
            return w.c();
        }

        @Override // E2.o
        public void d() {
        }
    }

    private static class b implements com.bumptech.glide.load.data.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f1967a;

        b(Object obj) {
            this.f1967a = obj;
        }

        @Override // com.bumptech.glide.load.data.d
        public Class a() {
            return this.f1967a.getClass();
        }

        @Override // com.bumptech.glide.load.data.d
        public p323y2.a d() {
            return p323y2.a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.d
        public void e(com.bumptech.glide.h hVar, com.bumptech.glide.load.data.d.a aVar) {
            aVar.f(this.f1967a);
        }

        @Override // com.bumptech.glide.load.data.d
        public void b() {
        }

        @Override // com.bumptech.glide.load.data.d
        public void cancel() {
        }
    }
}
