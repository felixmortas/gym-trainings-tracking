package com.onesignal.location.internal.controller.impl;

import P5.C0838b;
import Tb.AbstractC0928g;
import Tb.Y;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.location.LocationRequest;
import java.io.Closeable;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements p225q8.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f24918i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f24919j = 30000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f24920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.location.internal.controller.impl.h f24921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f24922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p041cc.a f24923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.common.events.b f24924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.onesignal.location.internal.controller.impl.c f24925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f24926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Location f24927h;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return b.f24919j;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.onesignal.location.internal.controller.impl.b$b, reason: collision with other inner class name */
    private static final class C0442b implements Q5.f.b, Q5.f.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f24928a;

        /* JADX INFO: renamed from: com.onesignal.location.internal.controller.impl.b$b$a */
        static final class a extends l implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24929a;

            a(Ab.d dVar) {
                super(1, dVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Ab.d dVar) {
                return C0442b.this.new a(dVar);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Ab.d dVar) {
                return ((a) create(dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Bb.b.e();
                int i10 = this.f24929a;
                if (i10 == 0) {
                    s.b(obj);
                    b bVar = C0442b.this.f24928a;
                    this.f24929a = 1;
                    if (bVar.R(this) == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    s.b(obj);
                }
                return H.f36859a;
            }
        }

        public C0442b(b _parent) {
            q.g(_parent, "_parent");
            this.f24928a = _parent;
        }

        @Override // R5.InterfaceC0856i
        public void a(C0838b connectionResult) {
            q.g(connectionResult, "connectionResult");
            com.onesignal.debug.internal.logging.a.d("GMSLocationController GoogleApiClientListener onConnectionSuspended connectionResult: " + connectionResult, null, 2, null);
            com.onesignal.common.threading.c.d(new a(null));
        }

        @Override // R5.InterfaceC0851d
        public void b(Bundle bundle) {
            com.onesignal.debug.internal.logging.a.d("GMSLocationController GoogleApiClientListener onConnected", null, 2, null);
        }

        @Override // R5.InterfaceC0851d
        public void c(int i10) {
            com.onesignal.debug.internal.logging.a.d("GMSLocationController GoogleApiClientListener onConnectionSuspended i: " + i10, null, 2, null);
        }
    }

    protected static final class c extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f24931a;

        public c() {
            super("OSH_LocationHandlerThread");
            start();
            this.f24931a = new Handler(getLooper());
        }

        public final Handler a() {
            return this.f24931a;
        }
    }

    public static final class d implements p145k6.c, L7.e, Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final L7.f f24932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b f24933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Q5.f f24934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final com.onesignal.location.internal.controller.impl.h f24935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f24936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f24937f;

        public d(L7.f _applicationService, b _parent, Q5.f googleApiClient, com.onesignal.location.internal.controller.impl.h _fusedLocationApiWrapper) throws Exception {
            q.g(_applicationService, "_applicationService");
            q.g(_parent, "_parent");
            q.g(googleApiClient, "googleApiClient");
            q.g(_fusedLocationApiWrapper, "_fusedLocationApiWrapper");
            this.f24932a = _applicationService;
            this.f24933b = _parent;
            this.f24934c = googleApiClient;
            this.f24935d = _fusedLocationApiWrapper;
            this.f24936e = new Object();
            if (!googleApiClient.k()) {
                throw new Exception("googleApiClient not connected, cannot listen!");
            }
            _applicationService.j(this);
            d(this, false, 1, null);
        }

        public static /* synthetic */ void d(d dVar, boolean z10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                z10 = false;
            }
            dVar.b(z10);
        }

        @Override // p145k6.c
        public void a(Location location) {
            q.g(location, "location");
            com.onesignal.debug.internal.logging.a.d("GMSLocationController onLocationChanged: " + location, null, 2, null);
            this.f24933b.Q(location);
        }

        public final void b(boolean z10) {
            if (!this.f24934c.k()) {
                com.onesignal.debug.internal.logging.a.x("Attempt to refresh location request but not currently connected!", null, 2, null);
                return;
            }
            long j10 = this.f24932a.a() ? 270000L : 570000L;
            LocationRequest locationRequestX = LocationRequest.d().o(j10).v(j10).w((long) (j10 * 1.5d)).x(102);
            synchronized (this.f24936e) {
                try {
                    if (!this.f24937f) {
                        com.onesignal.debug.internal.logging.a.d("GMSLocationController GoogleApiClient requestLocationUpdates!", null, 2, null);
                        com.onesignal.location.internal.controller.impl.h hVar = this.f24935d;
                        Q5.f fVar = this.f24934c;
                        q.d(locationRequestX);
                        this.f24937f = hVar.a(fVar, locationRequestX, this);
                    } else if (!z10) {
                        this.f24935d.c(this.f24934c, this);
                        com.onesignal.debug.internal.logging.a.d("GMSLocationController GoogleApiClient requestLocationUpdates!", null, 2, null);
                        com.onesignal.location.internal.controller.impl.h hVar2 = this.f24935d;
                        Q5.f fVar2 = this.f24934c;
                        q.d(locationRequestX);
                        this.f24937f = hVar2.a(fVar2, locationRequestX, this);
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f24932a.e(this);
            synchronized (this.f24936e) {
                try {
                    if (this.f24937f) {
                        this.f24935d.c(this.f24934c, this);
                        this.f24937f = false;
                    }
                    H h10 = H.f36859a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // L7.e
        public void j() {
            com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "LocationUpdateListener.onUnfocused()");
            d(this, false, 1, null);
        }

        @Override // L7.e
        public void v(boolean z10) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "LocationUpdateListener.onFocus()");
            d(this, false, 1, null);
        }
    }

    static final class e extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Location f24938a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Location location) {
            super(1);
            this.f24938a = location;
        }

        public final void a(p225q8.b it) {
            q.g(it, "it");
            it.a(this.f24938a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p225q8.b) obj);
            return H.f36859a;
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24940b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24942d;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24940b = obj;
            this.f24942d |= androidx.customview.widget.a.INVALID_ID;
            return b.this.G(this);
        }
    }

    static final class g extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24943a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24944b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24946d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24947e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ G f24949g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ J f24950h;

        static final class a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ b f24951a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b bVar) {
                super(1);
                this.f24951a = bVar;
            }

            public final void a(p225q8.b it) {
                q.g(it, "it");
                Location location = this.f24951a.f24927h;
                q.d(location);
                it.a(location);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((p225q8.b) obj);
                return H.f36859a;
            }
        }

        /* JADX INFO: renamed from: com.onesignal.location.internal.controller.impl.b$g$b, reason: collision with other inner class name */
        static final class C0443b extends l implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f24952a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ J f24953b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ b f24954c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ G f24955d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0443b(J j10, b bVar, G g10, Ab.d dVar) {
                super(2, dVar);
                this.f24953b = j10;
                this.f24954c = bVar;
                this.f24955d = g10;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Ab.d create(Object obj, Ab.d dVar) {
                return new C0443b(this.f24953b, this.f24954c, this.f24955d, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Tb.J j10, Ab.d dVar) {
                return ((C0443b) create(j10, dVar)).invokeSuspend(H.f36859a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Location locationB;
                Bb.b.e();
                if (this.f24952a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
                C0442b c0442b = new C0442b((b) this.f24953b.f30994a);
                Q5.f fVarD = new Q5.f.a(this.f24954c.f24920a.g()).a(p145k6.d.f30809a).b(c0442b).c(c0442b).e(this.f24954c.f24922c.a()).d();
                q.d(fVarD);
                com.onesignal.location.internal.controller.impl.c cVar = new com.onesignal.location.internal.controller.impl.c(fVarD);
                C0838b c0838bA = cVar.a();
                if (c0838bA == null || !c0838bA.w()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("GMSLocationController connection to GoogleApiService failed: (");
                    sb2.append(c0838bA != null ? kotlin.coroutines.jvm.internal.b.c(c0838bA.d()) : null);
                    sb2.append(") ");
                    sb2.append(c0838bA != null ? c0838bA.j() : null);
                    com.onesignal.debug.internal.logging.a.d(sb2.toString(), null, 2, null);
                } else {
                    if (this.f24954c.f24927h == null && (locationB = this.f24954c.f24921b.b(fVarD)) != null) {
                        this.f24954c.Q(locationB);
                    }
                    ((b) this.f24953b.f30994a).f24926g = new d(this.f24954c.f24920a, (b) this.f24953b.f30994a, cVar.c(), this.f24954c.f24921b);
                    ((b) this.f24953b.f30994a).f24925f = cVar;
                    this.f24955d.f30991a = true;
                }
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(G g10, J j10, Ab.d dVar) {
            super(2, dVar);
            this.f24949g = g10;
            this.f24950h = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return b.this.new g(this.f24949g, this.f24950h, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((g) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:33:0x00a6, code lost:
        
            if (Tb.a1.c(r7, r3, r10) == r0) goto L34;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                r10 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r10.f24947e
                r2 = 2
                r3 = 1
                r4 = 0
                if (r1 == 0) goto L38
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r0 = r10.f24943a
                cc.a r0 = (p041cc.a) r0
                p293vb.s.b(r11)     // Catch: java.lang.Throwable -> L18 Tb.Y0 -> Laa
                goto Laf
            L18:
                r11 = move-exception
                goto Lb7
            L1b:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r0)
                throw r11
            L23:
                java.lang.Object r1 = r10.f24946d
                kotlin.jvm.internal.J r1 = (kotlin.jvm.internal.J) r1
                java.lang.Object r5 = r10.f24945c
                kotlin.jvm.internal.G r5 = (kotlin.jvm.internal.G) r5
                java.lang.Object r6 = r10.f24944b
                com.onesignal.location.internal.controller.impl.b r6 = (com.onesignal.location.internal.controller.impl.b) r6
                java.lang.Object r7 = r10.f24943a
                cc.a r7 = (p041cc.a) r7
                p293vb.s.b(r11)
                r11 = r7
                goto L58
            L38:
                p293vb.s.b(r11)
                com.onesignal.location.internal.controller.impl.b r11 = com.onesignal.location.internal.controller.impl.b.this
                cc.a r11 = com.onesignal.location.internal.controller.impl.b.v(r11)
                com.onesignal.location.internal.controller.impl.b r6 = com.onesignal.location.internal.controller.impl.b.this
                kotlin.jvm.internal.G r5 = r10.f24949g
                kotlin.jvm.internal.J r1 = r10.f24950h
                r10.f24943a = r11
                r10.f24944b = r6
                r10.f24945c = r5
                r10.f24946d = r1
                r10.f24947e = r3
                java.lang.Object r7 = r11.a(r4, r10)
                if (r7 != r0) goto L58
                goto La8
            L58:
                com.onesignal.location.internal.controller.impl.c r7 = com.onesignal.location.internal.controller.impl.b.h(r6)     // Catch: java.lang.Throwable -> L71
                if (r7 == 0) goto L8c
                android.location.Location r0 = com.onesignal.location.internal.controller.impl.b.i(r6)     // Catch: java.lang.Throwable -> L71
                if (r0 == 0) goto L76
                com.onesignal.common.events.b r0 = com.onesignal.location.internal.controller.impl.b.d(r6)     // Catch: java.lang.Throwable -> L71
                com.onesignal.location.internal.controller.impl.b$g$a r1 = new com.onesignal.location.internal.controller.impl.b$g$a     // Catch: java.lang.Throwable -> L71
                r1.<init>(r6)     // Catch: java.lang.Throwable -> L71
                r0.d(r1)     // Catch: java.lang.Throwable -> L71
                goto L7f
            L71:
                r0 = move-exception
                r9 = r0
                r0 = r11
                r11 = r9
                goto Lb7
            L76:
                android.location.Location r0 = r6.H()     // Catch: java.lang.Throwable -> L71
                if (r0 == 0) goto L7f
                com.onesignal.location.internal.controller.impl.b.O(r6, r0)     // Catch: java.lang.Throwable -> L71
            L7f:
                com.onesignal.location.internal.controller.impl.b$d r0 = com.onesignal.location.internal.controller.impl.b.s(r6)     // Catch: java.lang.Throwable -> L71
                if (r0 == 0) goto L88
                r0.b(r3)     // Catch: java.lang.Throwable -> L71
            L88:
                r5.f30991a = r3     // Catch: java.lang.Throwable -> L71
            L8a:
                r0 = r11
                goto Laf
            L8c:
                com.onesignal.location.internal.controller.impl.b$a r3 = com.onesignal.location.internal.controller.impl.b.f24918i     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                int r3 = r3.a()     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                long r7 = (long) r3     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                com.onesignal.location.internal.controller.impl.b$g$b r3 = new com.onesignal.location.internal.controller.impl.b$g$b     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                r3.<init>(r1, r6, r5, r4)     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                r10.f24943a = r11     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                r10.f24944b = r4     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                r10.f24945c = r4     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                r10.f24946d = r4     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                r10.f24947e = r2     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                java.lang.Object r1 = Tb.a1.c(r7, r3, r10)     // Catch: java.lang.Throwable -> L71 Tb.Y0 -> La9
                if (r1 != r0) goto L8a
            La8:
                return r0
            La9:
                r0 = r11
            Laa:
                java.lang.String r11 = "Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions."
                com.onesignal.debug.internal.logging.a.x(r11, r4, r2, r4)     // Catch: java.lang.Throwable -> L18
            Laf:
                vb.H r11 = p293vb.H.f36859a     // Catch: java.lang.Throwable -> L18
                r0.c(r4)
                vb.H r11 = p293vb.H.f36859a
                return r11
            Lb7:
                r0.c(r4)
                throw r11
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.location.internal.controller.impl.b.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24958c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24960e;

        h(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24958c = obj;
            this.f24960e |= androidx.customview.widget.a.INVALID_ID;
            return b.this.R(this);
        }
    }

    public b(L7.f _applicationService, com.onesignal.location.internal.controller.impl.h _fusedLocationApiWrapper) {
        q.g(_applicationService, "_applicationService");
        q.g(_fusedLocationApiWrapper, "_fusedLocationApiWrapper");
        this.f24920a = _applicationService;
        this.f24921b = _fusedLocationApiWrapper;
        this.f24922c = new c();
        this.f24923d = p041cc.c.b(false, 1, null);
        this.f24924e = new com.onesignal.common.events.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q(Location location) {
        com.onesignal.debug.internal.logging.a.d("GMSLocationController lastLocation: " + this.f24927h, null, 2, null);
        this.f24927h = location;
        this.f24924e.d(new e(location));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p225q8.a
    public Object G(Ab.d dVar) {
        f fVar;
        G g10;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i10 = fVar.f24942d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                fVar.f24942d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                fVar = new f(dVar);
            }
        } else {
            fVar = new f(dVar);
        }
        Object obj = fVar.f24940b;
        Object objE = Bb.b.e();
        int i11 = fVar.f24942d;
        if (i11 == 0) {
            s.b(obj);
            J j10 = new J();
            j10.f30994a = this;
            G g11 = new G();
            Tb.G gB = Y.b();
            g gVar = new g(g11, j10, null);
            fVar.f24939a = g11;
            fVar.f24942d = 1;
            if (AbstractC0928g.g(gB, gVar, fVar) == objE) {
                return objE;
            }
            g10 = g11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) fVar.f24939a;
            s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(g10.f30991a);
    }

    @Override // p225q8.a
    public Location H() {
        Q5.f fVarC;
        com.onesignal.location.internal.controller.impl.c cVar = this.f24925f;
        if (cVar == null || (fVarC = cVar.c()) == null) {
            return null;
        }
        return this.f24921b.b(fVarC);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object R(Ab.d dVar) {
        h hVar;
        b bVar;
        p041cc.a aVar;
        if (dVar instanceof h) {
            hVar = (h) dVar;
            int i10 = hVar.f24960e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f24960e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(dVar);
            }
        } else {
            hVar = new h(dVar);
        }
        Object obj = hVar.f24958c;
        Object objE = Bb.b.e();
        int i11 = hVar.f24960e;
        if (i11 == 0) {
            s.b(obj);
            p041cc.a aVar2 = this.f24923d;
            hVar.f24956a = this;
            hVar.f24957b = aVar2;
            hVar.f24960e = 1;
            if (aVar2.a(null, hVar) == objE) {
                return objE;
            }
            bVar = this;
            aVar = aVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (p041cc.a) hVar.f24957b;
            bVar = (b) hVar.f24956a;
            s.b(obj);
        }
        try {
            d dVar2 = bVar.f24926g;
            if (dVar2 != null) {
                q.d(dVar2);
                dVar2.close();
                bVar.f24926g = null;
            }
            com.onesignal.location.internal.controller.impl.c cVar = bVar.f24925f;
            if (cVar != null) {
                q.d(cVar);
                cVar.b();
                bVar.f24925f = null;
            }
            bVar.f24927h = null;
            H h10 = H.f36859a;
            return H.f36859a;
        } finally {
            aVar.c(null);
        }
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public void B(p225q8.b handler) {
        q.g(handler, "handler");
        this.f24924e.B(handler);
    }
}
