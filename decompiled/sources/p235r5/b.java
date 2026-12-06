package p235r5;

import io.sentry.SentryEvent;
import io.sentry.protocol.Device;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Z6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z6.a f35128a = new b();

    private static final class a implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f35129a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35130b = Y6.c.d(com.amazon.a.a.o.b.f17832I);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35131c = Y6.c.d(Device.JsonKeys.MODEL);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Y6.c f35132d = Y6.c.d("hardware");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Y6.c f35133e = Y6.c.d(Device.TYPE);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Y6.c f35134f = Y6.c.d("product");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Y6.c f35135g = Y6.c.d("osBuild");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Y6.c f35136h = Y6.c.d(Device.JsonKeys.MANUFACTURER);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Y6.c f35137i = Y6.c.d(SentryEvent.JsonKeys.FINGERPRINT);

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Y6.c f35138j = Y6.c.d("locale");

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final Y6.c f35139k = Y6.c.d("country");

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final Y6.c f35140l = Y6.c.d("mccMnc");

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Y6.c f35141m = Y6.c.d("applicationBuild");

        private a() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p235r5.a aVar, Y6.e eVar) {
            eVar.a(f35130b, aVar.m());
            eVar.a(f35131c, aVar.j());
            eVar.a(f35132d, aVar.f());
            eVar.a(f35133e, aVar.d());
            eVar.a(f35134f, aVar.l());
            eVar.a(f35135g, aVar.k());
            eVar.a(f35136h, aVar.h());
            eVar.a(f35137i, aVar.e());
            eVar.a(f35138j, aVar.g());
            eVar.a(f35139k, aVar.c());
            eVar.a(f35140l, aVar.i());
            eVar.a(f35141m, aVar.b());
        }
    }

    /* JADX INFO: renamed from: r5.b$b, reason: collision with other inner class name */
    private static final class C0620b implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0620b f35142a = new C0620b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35143b = Y6.c.d("logRequest");

        private C0620b() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, Y6.e eVar) {
            eVar.a(f35143b, jVar.c());
        }
    }

    private static final class c implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f35144a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35145b = Y6.c.d("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35146c = Y6.c.d("androidClientInfo");

        private c() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(k kVar, Y6.e eVar) {
            eVar.a(f35145b, kVar.c());
            eVar.a(f35146c, kVar.b());
        }
    }

    private static final class d implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f35147a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35148b = Y6.c.d("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35149c = Y6.c.d("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Y6.c f35150d = Y6.c.d("eventUptimeMs");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Y6.c f35151e = Y6.c.d("sourceExtension");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Y6.c f35152f = Y6.c.d("sourceExtensionJsonProto3");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Y6.c f35153g = Y6.c.d("timezoneOffsetSeconds");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Y6.c f35154h = Y6.c.d("networkConnectionInfo");

        private d() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(l lVar, Y6.e eVar) {
            eVar.c(f35148b, lVar.c());
            eVar.a(f35149c, lVar.b());
            eVar.c(f35150d, lVar.d());
            eVar.a(f35151e, lVar.f());
            eVar.a(f35152f, lVar.g());
            eVar.c(f35153g, lVar.h());
            eVar.a(f35154h, lVar.e());
        }
    }

    private static final class e implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f35155a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35156b = Y6.c.d("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35157c = Y6.c.d("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Y6.c f35158d = Y6.c.d("clientInfo");

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Y6.c f35159e = Y6.c.d("logSource");

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Y6.c f35160f = Y6.c.d("logSourceName");

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Y6.c f35161g = Y6.c.d("logEvent");

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Y6.c f35162h = Y6.c.d("qosTier");

        private e() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(m mVar, Y6.e eVar) {
            eVar.c(f35156b, mVar.g());
            eVar.c(f35157c, mVar.h());
            eVar.a(f35158d, mVar.b());
            eVar.a(f35159e, mVar.d());
            eVar.a(f35160f, mVar.e());
            eVar.a(f35161g, mVar.c());
            eVar.a(f35162h, mVar.f());
        }
    }

    private static final class f implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f35163a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f35164b = Y6.c.d("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f35165c = Y6.c.d("mobileSubtype");

        private f() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(o oVar, Y6.e eVar) {
            eVar.a(f35164b, oVar.c());
            eVar.a(f35165c, oVar.b());
        }
    }

    private b() {
    }

    @Override // Z6.a
    public void a(Z6.b bVar) {
        C0620b c0620b = C0620b.f35142a;
        bVar.a(j.class, c0620b);
        bVar.a(p235r5.d.class, c0620b);
        e eVar = e.f35155a;
        bVar.a(m.class, eVar);
        bVar.a(g.class, eVar);
        c cVar = c.f35144a;
        bVar.a(k.class, cVar);
        bVar.a(p235r5.e.class, cVar);
        a aVar = a.f35129a;
        bVar.a(p235r5.a.class, aVar);
        bVar.a(p235r5.c.class, aVar);
        d dVar = d.f35147a;
        bVar.a(l.class, dVar);
        bVar.a(p235r5.f.class, dVar);
        f fVar = f.f35163a;
        bVar.a(o.class, fVar);
        bVar.a(i.class, fVar);
    }
}
