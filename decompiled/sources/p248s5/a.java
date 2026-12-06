package p248s5;

import io.sentry.clientreport.DiscardedEvent;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Z6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z6.a f35575a = new a();

    /* JADX INFO: renamed from: s5.a$a, reason: collision with other inner class name */
    private static final class C0628a implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0628a f35576a = new C0628a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35577b = Y6.c.a("window").b(p022b7.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35578c = Y6.c.a("logSourceMetrics").b(p022b7.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Y6.c f35579d = Y6.c.a("globalMetrics").b(p022b7.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Y6.c f35580e = Y6.c.a("appNamespace").b(p022b7.a.b().c(4).a()).a();

        private C0628a() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p287v5.a aVar, Y6.e eVar) {
            eVar.a(f35577b, aVar.d());
            eVar.a(f35578c, aVar.c());
            eVar.a(f35579d, aVar.b());
            eVar.a(f35580e, aVar.a());
        }
    }

    private static final class b implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f35581a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35582b = Y6.c.a("storageMetrics").b(p022b7.a.b().c(1).a()).a();

        private b() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p287v5.b bVar, Y6.e eVar) {
            eVar.a(f35582b, bVar.a());
        }
    }

    private static final class c implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f35583a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35584b = Y6.c.a("eventsDroppedCount").b(p022b7.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35585c = Y6.c.a(DiscardedEvent.JsonKeys.REASON).b(p022b7.a.b().c(3).a()).a();

        private c() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p287v5.c cVar, Y6.e eVar) {
            eVar.c(f35584b, cVar.a());
            eVar.a(f35585c, cVar.b());
        }
    }

    private static final class d implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f35586a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35587b = Y6.c.a("logSource").b(p022b7.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35588c = Y6.c.a("logEventDropped").b(p022b7.a.b().c(2).a()).a();

        private d() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p287v5.d dVar, Y6.e eVar) {
            eVar.a(f35587b, dVar.b());
            eVar.a(f35588c, dVar.a());
        }
    }

    private static final class e implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f35589a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35590b = Y6.c.d("clientMetrics");

        private e() {
        }

        @Override // Y6.d
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            android.support.v4.media.session.b.a(obj);
            b(null, (Y6.e) obj2);
        }

        public void b(l lVar, Y6.e eVar) {
            throw null;
        }
    }

    private static final class f implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f35591a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35592b = Y6.c.a("currentCacheSizeBytes").b(p022b7.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35593c = Y6.c.a("maxCacheSizeBytes").b(p022b7.a.b().c(2).a()).a();

        private f() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p287v5.e eVar, Y6.e eVar2) {
            eVar2.c(f35592b, eVar.a());
            eVar2.c(f35593c, eVar.b());
        }
    }

    private static final class g implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f35594a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35595b = Y6.c.a("startMs").b(p022b7.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35596c = Y6.c.a("endMs").b(p022b7.a.b().c(2).a()).a();

        private g() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p287v5.f fVar, Y6.e eVar) {
            eVar.c(f35595b, fVar.b());
            eVar.c(f35596c, fVar.a());
        }
    }

    private a() {
    }

    @Override // Z6.a
    public void a(Z6.b bVar) {
        bVar.a(l.class, e.f35589a);
        bVar.a(p287v5.a.class, C0628a.f35576a);
        bVar.a(p287v5.f.class, g.f35594a);
        bVar.a(p287v5.d.class, d.f35586a);
        bVar.a(p287v5.c.class, c.f35583a);
        bVar.a(p287v5.b.class, b.f35581a);
        bVar.a(p287v5.e.class, f.f35591a);
    }
}
