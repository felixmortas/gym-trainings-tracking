package com.google.firebase.messaging;

/* JADX INFO: renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1771a implements Z6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Z6.a f23468a = new C1771a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0385a implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0385a f23469a = new C0385a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f23470b = Y6.c.a("projectNumber").b(p022b7.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Y6.c f23471c = Y6.c.a("messageId").b(p022b7.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Y6.c f23472d = Y6.c.a("instanceId").b(p022b7.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final Y6.c f23473e = Y6.c.a("messageType").b(p022b7.a.b().c(4).a()).a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Y6.c f23474f = Y6.c.a("sdkPlatform").b(p022b7.a.b().c(5).a()).a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Y6.c f23475g = Y6.c.a("packageName").b(p022b7.a.b().c(6).a()).a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Y6.c f23476h = Y6.c.a("collapseKey").b(p022b7.a.b().c(7).a()).a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final Y6.c f23477i = Y6.c.a("priority").b(p022b7.a.b().c(8).a()).a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Y6.c f23478j = Y6.c.a("ttl").b(p022b7.a.b().c(9).a()).a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final Y6.c f23479k = Y6.c.a("topic").b(p022b7.a.b().c(10).a()).a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final Y6.c f23480l = Y6.c.a("bulkId").b(p022b7.a.b().c(11).a()).a();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final Y6.c f23481m = Y6.c.a("event").b(p022b7.a.b().c(12).a()).a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final Y6.c f23482n = Y6.c.a("analyticsLabel").b(p022b7.a.b().c(13).a()).a();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final Y6.c f23483o = Y6.c.a("campaignId").b(p022b7.a.b().c(14).a()).a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final Y6.c f23484p = Y6.c.a("composerLabel").b(p022b7.a.b().c(15).a()).a();

        private C0385a() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p159l7.a aVar, Y6.e eVar) {
            eVar.c(f23470b, aVar.l());
            eVar.a(f23471c, aVar.h());
            eVar.a(f23472d, aVar.g());
            eVar.a(f23473e, aVar.i());
            eVar.a(f23474f, aVar.m());
            eVar.a(f23475g, aVar.j());
            eVar.a(f23476h, aVar.d());
            eVar.d(f23477i, aVar.k());
            eVar.d(f23478j, aVar.o());
            eVar.a(f23479k, aVar.n());
            eVar.c(f23480l, aVar.b());
            eVar.a(f23481m, aVar.f());
            eVar.a(f23482n, aVar.a());
            eVar.c(f23483o, aVar.c());
            eVar.a(f23484p, aVar.e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$b */
    private static final class b implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f23485a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f23486b = Y6.c.a("messagingClientEvent").b(p022b7.a.b().c(1).a()).a();

        private b() {
        }

        @Override // Y6.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p159l7.b bVar, Y6.e eVar) {
            eVar.a(f23486b, bVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$c */
    private static final class c implements Y6.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f23487a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Y6.c f23488b = Y6.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // Y6.d
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            android.support.v4.media.session.b.a(obj);
            b(null, (Y6.e) obj2);
        }

        public void b(K k10, Y6.e eVar) {
            throw null;
        }
    }

    private C1771a() {
    }

    @Override // Z6.a
    public void a(Z6.b bVar) {
        bVar.a(K.class, c.f23487a);
        bVar.a(p159l7.b.class, b.f23485a);
        bVar.a(p159l7.a.class, C0385a.f23469a);
    }
}
