package com.onesignal.location.internal;

import L7.f;
import Tb.AbstractC0928g;
import Tb.G0;
import Tb.J;
import Tb.Y;
import com.onesignal.common.AndroidUtils;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.q;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.location.a, com.onesignal.core.internal.startup.b, com.onesignal.location.internal.permissions.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f24896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p186n8.a f24897b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p225q8.a f24898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.location.internal.permissions.b f24899d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final W7.a f24900e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24901f;

    /* JADX INFO: renamed from: com.onesignal.location.internal.a$a, reason: collision with other inner class name */
    static final class C0441a extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24902a;

        C0441a(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return a.this.new C0441a(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((C0441a) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24902a;
            if (i10 == 0) {
                s.b(obj);
                a aVar = a.this;
                this.f24902a = 1;
                if (aVar.k(this) == objE) {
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

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24905b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24907d;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24905b = obj;
            this.f24907d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.c(this);
        }
    }

    static final class c extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f24909b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ G f24911d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(G g10, Ab.d dVar) {
            super(2, dVar);
            this.f24911d = g10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new c(this.f24911d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
        
            if (r2.k(r16) == r1) goto L65;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x0131, code lost:
        
            if (r2.k(r16) == r1) goto L65;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws android.content.pm.PackageManager.NameNotFoundException {
            /*
                Method dump skipped, instruction units count: 311
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.location.internal.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static final class d extends l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24912a;

        d(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return a.this.new d(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((d) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24912a;
            if (i10 == 0) {
                s.b(obj);
                a aVar = a.this;
                this.f24912a = 1;
                if (aVar.k(this) == objE) {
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

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f24914a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f24916c;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24914a = obj;
            this.f24916c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.k(this);
        }
    }

    public a(f _applicationService, p186n8.a _capturer, p225q8.a _locationController, com.onesignal.location.internal.permissions.b _locationPermissionController, W7.a _prefs) {
        q.g(_applicationService, "_applicationService");
        q.g(_capturer, "_capturer");
        q.g(_locationController, "_locationController");
        q.g(_locationPermissionController, "_locationPermissionController");
        q.g(_prefs, "_prefs");
        this.f24896a = _applicationService;
        this.f24897b = _capturer;
        this.f24898c = _locationController;
        this.f24899d = _locationPermissionController;
        this.f24900e = _prefs;
        Boolean boolB = _prefs.b("OneSignal", "OS_LOCATION_SHARED", Boolean.FALSE);
        q.d(boolB);
        this.f24901f = boolB.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object j(boolean z10, Ab.d dVar) {
        return AndroidUtils.f23642a.o("android.permission.ACCESS_BACKGROUND_LOCATION", false, this.f24896a) ? this.f24899d.O(z10, "android.permission.ACCESS_BACKGROUND_LOCATION", dVar) : kotlin.coroutines.jvm.internal.b.a(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(Ab.d dVar) {
        e eVar;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i10 = eVar.f24916c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f24916c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        Object objG = eVar.f24914a;
        Object objE = Bb.b.e();
        int i11 = eVar.f24916c;
        try {
            if (i11 == 0) {
                s.b(objG);
                if (!d()) {
                    return H.f36859a;
                }
                com.onesignal.debug.internal.logging.a.d("LocationManager.startGetLocation()", null, 2, null);
                p225q8.a aVar = this.f24898c;
                eVar.f24916c = 1;
                objG = aVar.G(eVar);
                if (objG == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(objG);
            }
            if (!((Boolean) objG).booleanValue()) {
                com.onesignal.debug.internal.logging.a.x("LocationManager.startGetLocation: not possible, no location dependency found", null, 2, null);
            }
        } catch (Throwable th) {
            com.onesignal.debug.internal.logging.a.w("LocationManager.startGetLocation: Location permission exists but there was an error initializing: ", th);
        }
        return H.f36859a;
    }

    @Override // com.onesignal.location.a
    public void a(boolean z10) {
        com.onesignal.debug.internal.logging.a.d("LocationManager.setIsShared(value: " + z10 + ')', null, 2, null);
        this.f24900e.h("OneSignal", "OS_LOCATION_SHARED", Boolean.valueOf(z10));
        this.f24901f = z10;
        b(z10);
    }

    @Override // com.onesignal.location.internal.permissions.a
    public void b(boolean z10) {
        if (z10) {
            com.onesignal.common.threading.c.d(new C0441a(null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.location.a
    public Object c(Ab.d dVar) {
        b bVar;
        G g10;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f24907d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f24907d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object obj = bVar.f24905b;
        Object objE = Bb.b.e();
        int i11 = bVar.f24907d;
        if (i11 == 0) {
            s.b(obj);
            com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "LocationManager.requestPermission()");
            G g11 = new G();
            G0 g0C = Y.c();
            c cVar = new c(g11, null);
            bVar.f24904a = g11;
            bVar.f24907d = 1;
            if (AbstractC0928g.g(g0C, cVar, bVar) == objE) {
                return objE;
            }
            g10 = g11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) bVar.f24904a;
            s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(g10.f30991a);
    }

    @Override // com.onesignal.location.a
    public boolean d() {
        return this.f24901f;
    }

    @Override // com.onesignal.core.internal.startup.b
    public void start() {
        this.f24899d.R(this);
        if (p212p8.b.f34550a.c(this.f24896a.g())) {
            com.onesignal.common.threading.c.d(new d(null));
        }
    }
}
