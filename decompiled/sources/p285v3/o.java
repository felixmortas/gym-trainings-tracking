package p285v3;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f36428a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n f36429b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f36430c = new d();

    class a implements n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f36431a;

        a(Object obj) {
            this.f36431a = obj;
        }

        @Override // p285v3.n
        public Object get() {
            return this.f36431a;
        }
    }

    class b implements n {
        b() {
        }

        @Override // p285v3.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.TRUE;
        }
    }

    class c implements n {
        c() {
        }

        @Override // p285v3.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean get() {
            return Boolean.FALSE;
        }
    }

    class d implements n {
        d() {
        }

        @Override // p285v3.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String get() {
            return "";
        }
    }

    public static n a(Object obj) {
        return new a(obj);
    }
}
