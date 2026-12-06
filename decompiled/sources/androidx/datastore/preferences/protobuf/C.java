package androidx.datastore.preferences.protobuf;

/* JADX INFO: loaded from: classes.dex */
public class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f13185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f13186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f13187c;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final l0.b f13188a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Object f13189b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final l0.b f13190c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Object f13191d;

        public a(l0.b bVar, Object obj, l0.b bVar2, Object obj2) {
            this.f13188a = bVar;
            this.f13189b = obj;
            this.f13190c = bVar2;
            this.f13191d = obj2;
        }
    }

    private C(l0.b bVar, Object obj, l0.b bVar2, Object obj2) {
        this.f13185a = new a(bVar, obj, bVar2, obj2);
        this.f13186b = obj;
        this.f13187c = obj2;
    }

    static int b(a aVar, Object obj, Object obj2) {
        return C1163q.b(aVar.f13188a, 1, obj) + C1163q.b(aVar.f13190c, 2, obj2);
    }

    public static C d(l0.b bVar, Object obj, l0.b bVar2, Object obj2) {
        return new C(bVar, obj, bVar2, obj2);
    }

    static void e(AbstractC1155i abstractC1155i, a aVar, Object obj, Object obj2) {
        C1163q.u(abstractC1155i, aVar.f13188a, 1, obj);
        C1163q.u(abstractC1155i, aVar.f13190c, 2, obj2);
    }

    public int a(int i10, Object obj, Object obj2) {
        return AbstractC1155i.O(i10) + AbstractC1155i.y(b(this.f13185a, obj, obj2));
    }

    a c() {
        return this.f13185a;
    }
}
