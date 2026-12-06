package com.onesignal.location.internal.controller.impl;

import Tb.AbstractC0928g;
import Tb.Y;
import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.location.FusedLocationProviderClient;
import com.huawei.hms.location.LocationCallback;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.location.LocationServices;
import java.io.Closeable;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements p225q8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f24963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f24964b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p041cc.a f24965c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.common.events.b f24966d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FusedLocationProviderClient f24967e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f24968f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Location f24969g;

    public static final class a extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f24970a;

        public a() {
            super("OSH_LocationHandlerThread");
            start();
            this.f24970a = new Handler(getLooper());
        }
    }

    public static final class b extends LocationCallback implements L7.e, Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d f24971a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final L7.f f24972b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final FusedLocationProviderClient f24973c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f24974d;

        public b(d _parent, L7.f _applicationService, FusedLocationProviderClient huaweiFusedLocationProviderClient) {
            q.g(_parent, "_parent");
            q.g(_applicationService, "_applicationService");
            q.g(huaweiFusedLocationProviderClient, "huaweiFusedLocationProviderClient");
            this.f24971a = _parent;
            this.f24972b = _applicationService;
            this.f24973c = huaweiFusedLocationProviderClient;
            _applicationService.j(this);
            a();
        }

        private final void a() {
            if (this.f24974d) {
                this.f24973c.removeLocationUpdates(this);
            }
            long j10 = this.f24972b.a() ? 270000L : 570000L;
            LocationRequest priority = LocationRequest.create().setFastestInterval(j10).setInterval(j10).setMaxWaitTime((long) (j10 * 1.5d)).setPriority(102);
            com.onesignal.debug.internal.logging.a.d("HMSLocationController Huawei LocationServices requestLocationUpdates!", null, 2, null);
            this.f24973c.requestLocationUpdates(priority, this, this.f24971a.f24964b.getLooper());
            this.f24974d = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f24972b.e(this);
            if (this.f24974d) {
                this.f24973c.removeLocationUpdates(this);
            }
        }

        @Override // L7.e
        public void j() {
            com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "LocationUpdateListener.onUnfocused()");
            a();
        }

        @Override // L7.e
        public void v(boolean z10) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "LocationUpdateListener.onFocus()");
            a();
        }
    }

    static final class c extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24975a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ FusedLocationProviderClient f24976b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ J f24977c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(FusedLocationProviderClient fusedLocationProviderClient, J j10, Ab.d dVar) {
            super(1, dVar);
            this.f24976b = fusedLocationProviderClient;
            this.f24977c = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new c(this.f24976b, this.f24977c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((c) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24975a;
            if (i10 == 0) {
                s.b(obj);
                final J j10 = new J();
                j10.f30994a = new com.onesignal.common.threading.d();
                Task lastLocation = this.f24976b.getLastLocation();
                final J j11 = this.f24977c;
                lastLocation.addOnSuccessListener(new OnSuccessListener() { // from class: com.onesignal.location.internal.controller.impl.e
                }).addOnFailureListener(new f(j10));
                com.onesignal.common.threading.d dVar = (com.onesignal.common.threading.d) j10.f30994a;
                this.f24975a = 1;
                if (dVar.a(this) == objE) {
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

    /* JADX INFO: renamed from: com.onesignal.location.internal.controller.impl.d$d, reason: collision with other inner class name */
    static final class C0444d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24978a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24979b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24981d;

        C0444d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24979b = obj;
            this.f24981d |= androidx.customview.widget.a.INVALID_ID;
            return d.this.G(this);
        }
    }

    static final class e extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24982a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24983b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24984c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24985d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f24986e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24987f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ G f24989h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ J f24990i;

        static final class a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f24991a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar) {
                super(1);
                this.f24991a = dVar;
            }

            public final void a(p225q8.b it) {
                q.g(it, "it");
                Location location = this.f24991a.f24969g;
                q.d(location);
                it.a(location);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((p225q8.b) obj);
                return H.f36859a;
            }
        }

        static final class b extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ d f24992a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d dVar) {
                super(1);
                this.f24992a = dVar;
            }

            public final void a(p225q8.b it) {
                q.g(it, "it");
                Location location = this.f24992a.f24969g;
                q.d(location);
                it.a(location);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((p225q8.b) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(G g10, J j10, Ab.d dVar) {
            super(2, dVar);
            this.f24989h = g10;
            this.f24990i = j10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return d.this.new e(this.f24989h, this.f24990i, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Tb.J j10, Ab.d dVar) {
            return ((e) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a8 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:18:0x006c, B:20:0x0072, B:27:0x00a2, B:29:0x00a8, B:30:0x00b5, B:25:0x0088), top: B:43:0x006c, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00b5 A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #0 {all -> 0x0082, blocks: (B:18:0x006c, B:20:0x0072, B:27:0x00a2, B:29:0x00a8, B:30:0x00b5, B:25:0x0088), top: B:43:0x006c, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:33:0x00f4  */
        /* JADX WARN: Code duplicated, block: B:36:0x0105 A[Catch: all -> 0x0028, TryCatch #1 {all -> 0x0028, blocks: (B:7:0x0023, B:34:0x00f9, B:36:0x0105, B:38:0x012b), top: B:44:0x0023 }] */
        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p041cc.a aVar;
            G g10;
            final d dVar;
            J j10;
            p041cc.a aVar2;
            Throwable th;
            Object objA;
            d dVar2;
            G g11;
            Object objE = Bb.b.e();
            int i10 = this.f24987f;
            try {
                if (i10 == 0) {
                    s.b(obj);
                    aVar = d.this.f24965c;
                    d dVar3 = d.this;
                    G g12 = this.f24989h;
                    J j11 = this.f24990i;
                    this.f24982a = aVar;
                    this.f24983b = dVar3;
                    this.f24984c = g12;
                    this.f24985d = j11;
                    this.f24987f = 1;
                    if (aVar.a(null, this) != objE) {
                        g10 = g12;
                        dVar = dVar3;
                        j10 = j11;
                    }
                    return objE;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    g11 = (G) this.f24986e;
                    j10 = (J) this.f24985d;
                    g10 = (G) this.f24984c;
                    dVar2 = (d) this.f24983b;
                    aVar2 = (p041cc.a) this.f24982a;
                    try {
                        s.b(obj);
                        g11.f30991a = ((Boolean) obj).booleanValue();
                        if (g10.f30991a) {
                            dVar2.f24966d.d(new b(dVar2));
                            d dVar4 = (d) j10.f30994a;
                            L7.f fVar = dVar2.f24963a;
                            FusedLocationProviderClient fusedLocationProviderClient = dVar2.f24967e;
                            q.d(fusedLocationProviderClient);
                            dVar2.f24968f = new b(dVar4, fVar, fusedLocationProviderClient);
                        }
                        aVar = aVar2;
                        aVar2 = aVar;
                        H h10 = H.f36859a;
                        aVar2.c(null);
                        return H.f36859a;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.c(null);
                        throw th;
                    }
                }
                j10 = (J) this.f24985d;
                g10 = (G) this.f24984c;
                dVar = (d) this.f24983b;
                p041cc.a aVar3 = (p041cc.a) this.f24982a;
                s.b(obj);
                aVar = aVar3;
                if (dVar.f24967e == null) {
                    try {
                        dVar.f24967e = LocationServices.getFusedLocationProviderClient(dVar.f24963a.g());
                        if (dVar.f24969g != null) {
                            final J j12 = new J();
                            j12.f30994a = new com.onesignal.common.threading.e();
                            FusedLocationProviderClient fusedLocationProviderClient2 = dVar.f24967e;
                            q.d(fusedLocationProviderClient2);
                            fusedLocationProviderClient2.getLastLocation().addOnSuccessListener(new OnSuccessListener() { // from class: com.onesignal.location.internal.controller.impl.g
                            }).addOnFailureListener(new f(j12));
                            com.onesignal.common.threading.e eVar = (com.onesignal.common.threading.e) j12.f30994a;
                            this.f24982a = aVar;
                            this.f24983b = dVar;
                            this.f24984c = g10;
                            this.f24985d = j10;
                            this.f24986e = g10;
                            this.f24987f = 2;
                            objA = eVar.a(this);
                            if (objA != objE) {
                                d dVar5 = dVar;
                                aVar2 = aVar;
                                obj = objA;
                                dVar2 = dVar5;
                                g11 = g10;
                                g11.f30991a = ((Boolean) obj).booleanValue();
                                if (g10.f30991a) {
                                    dVar2.f24966d.d(new b(dVar2));
                                    d dVar6 = (d) j10.f30994a;
                                    L7.f fVar2 = dVar2.f24963a;
                                    FusedLocationProviderClient fusedLocationProviderClient3 = dVar2.f24967e;
                                    q.d(fusedLocationProviderClient3);
                                    dVar2.f24968f = new b(dVar6, fVar2, fusedLocationProviderClient3);
                                }
                                aVar = aVar2;
                            }
                            return objE;
                        }
                        dVar.f24966d.d(new a(dVar));
                    } catch (Exception e10) {
                        com.onesignal.debug.internal.logging.a.x("Huawei LocationServices getFusedLocationProviderClient failed! " + e10, null, 2, null);
                        g10.f30991a = false;
                    }
                } else {
                    if (dVar.f24969g != null) {
                        final J j13 = new J();
                        j13.f30994a = new com.onesignal.common.threading.e();
                        FusedLocationProviderClient fusedLocationProviderClient4 = dVar.f24967e;
                        q.d(fusedLocationProviderClient4);
                        fusedLocationProviderClient4.getLastLocation().addOnSuccessListener(new OnSuccessListener() { // from class: com.onesignal.location.internal.controller.impl.g
                        }).addOnFailureListener(new f(j13));
                        com.onesignal.common.threading.e eVar2 = (com.onesignal.common.threading.e) j13.f30994a;
                        this.f24982a = aVar;
                        this.f24983b = dVar;
                        this.f24984c = g10;
                        this.f24985d = j10;
                        this.f24986e = g10;
                        this.f24987f = 2;
                        objA = eVar2.a(this);
                        if (objA != objE) {
                            d dVar7 = dVar;
                            aVar2 = aVar;
                            obj = objA;
                            dVar2 = dVar7;
                            g11 = g10;
                            g11.f30991a = ((Boolean) obj).booleanValue();
                            if (g10.f30991a) {
                                dVar2.f24966d.d(new b(dVar2));
                                d dVar8 = (d) j10.f30994a;
                                L7.f fVar3 = dVar2.f24963a;
                                FusedLocationProviderClient fusedLocationProviderClient5 = dVar2.f24967e;
                                q.d(fusedLocationProviderClient5);
                                dVar2.f24968f = new b(dVar8, fVar3, fusedLocationProviderClient5);
                            }
                            aVar = aVar2;
                        }
                        return objE;
                    }
                    dVar.f24966d.d(new a(dVar));
                }
                aVar2 = aVar;
                H h11 = H.f36859a;
                aVar2.c(null);
                return H.f36859a;
            } catch (Throwable th3) {
                aVar2 = aVar;
                th = th3;
                aVar2.c(null);
                throw th;
            }
        }
    }

    public d(L7.f _applicationService) {
        q.g(_applicationService, "_applicationService");
        this.f24963a = _applicationService;
        this.f24964b = new a();
        this.f24965c = p041cc.c.b(false, 1, null);
        this.f24966d = new com.onesignal.common.events.b();
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void B(p225q8.b handler) {
        q.g(handler, "handler");
        this.f24966d.B(handler);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p225q8.a
    public Object G(Ab.d dVar) {
        C0444d c0444d;
        G g10;
        if (dVar instanceof C0444d) {
            c0444d = (C0444d) dVar;
            int i10 = c0444d.f24981d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0444d.f24981d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0444d = new C0444d(dVar);
            }
        } else {
            c0444d = new C0444d(dVar);
        }
        Object obj = c0444d.f24979b;
        Object objE = Bb.b.e();
        int i11 = c0444d.f24981d;
        if (i11 == 0) {
            s.b(obj);
            J j10 = new J();
            j10.f30994a = this;
            G g11 = new G();
            Tb.G gB = Y.b();
            e eVar = new e(g11, j10, null);
            c0444d.f24978a = g11;
            c0444d.f24981d = 1;
            if (AbstractC0928g.g(gB, eVar, c0444d) == objE) {
                return objE;
            }
            g10 = g11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) c0444d.f24978a;
            s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(g10.f30991a);
    }

    @Override // p225q8.a
    public Location H() {
        FusedLocationProviderClient fusedLocationProviderClient = this.f24967e;
        if (fusedLocationProviderClient == null) {
            return null;
        }
        J j10 = new J();
        com.onesignal.common.threading.c.d(new c(fusedLocationProviderClient, j10, null));
        return (Location) j10.f30994a;
    }
}
