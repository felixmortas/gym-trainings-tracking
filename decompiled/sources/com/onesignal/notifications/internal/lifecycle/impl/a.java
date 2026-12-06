package com.onesignal.notifications.internal.lifecycle.impl;

import Tb.AbstractC0928g;
import Tb.G0;
import Tb.J;
import Tb.Y;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import com.onesignal.common.AndroidUtils;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;
import p306wb.AbstractC2399p;
import p306wb.C2391h;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements H8.b, com.onesignal.notifications.internal.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C0454a f25344p = new C0454a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L7.f f25345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X7.a f25346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f25347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final R8.a f25348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.b f25349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Q7.a f25350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p290v8.a f25351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final L8.b f25352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p264t8.a f25353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.onesignal.common.events.a f25354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final com.onesignal.common.events.a f25355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final com.onesignal.common.events.b f25356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final com.onesignal.common.events.b f25357m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C2391h f25358n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f25359o;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.lifecycle.impl.a$a, reason: collision with other inner class name */
    public static final class C0454a {
        public /* synthetic */ C0454a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0454a() {
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.internal.d f25360a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.onesignal.notifications.internal.d dVar) {
            super(1);
            this.f25360a = dVar;
        }

        public final void a(com.onesignal.notifications.e it) {
            q.g(it, "it");
            it.a(this.f25360a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.notifications.e) obj);
            return H.f36859a;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25361a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25362b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25364d;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25362b = obj;
            this.f25364d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.b(null, null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25365a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25366b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ G f25367c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Activity f25368d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ JSONObject f25369e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(G g10, Activity activity, JSONObject jSONObject, Ab.d dVar) {
            super(2, dVar);
            this.f25367c = g10;
            this.f25368d = activity;
            this.f25369e = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(H8.a aVar, Ab.d dVar) {
            return ((d) create(aVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            d dVar2 = new d(this.f25367c, this.f25368d, this.f25369e, dVar);
            dVar2.f25366b = obj;
            return dVar2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            Object objE = Bb.b.e();
            int i10 = this.f25365a;
            if (i10 == 0) {
                s.b(obj);
                H8.a aVar = (H8.a) this.f25366b;
                G g11 = this.f25367c;
                Activity activity = this.f25368d;
                JSONObject jSONObject = this.f25369e;
                this.f25366b = g11;
                this.f25365a = 1;
                obj = aVar.b(activity, jSONObject, this);
                if (obj == objE) {
                    return objE;
                }
                g10 = g11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f25366b;
                s.b(obj);
            }
            g10.f30991a = ((Boolean) obj).booleanValue();
            return H.f36859a;
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25371b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25373d;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25371b = obj;
            this.f25373d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, this);
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25374a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25375b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ G f25376c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ JSONObject f25377d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(G g10, JSONObject jSONObject, Ab.d dVar) {
            super(2, dVar);
            this.f25376c = g10;
            this.f25377d = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(H8.a aVar, Ab.d dVar) {
            return ((f) create(aVar, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            f fVar = new f(this.f25376c, this.f25377d, dVar);
            fVar.f25375b = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            G g10;
            Object objE = Bb.b.e();
            int i10 = this.f25374a;
            if (i10 == 0) {
                s.b(obj);
                H8.a aVar = (H8.a) this.f25375b;
                G g11 = this.f25376c;
                JSONObject jSONObject = this.f25377d;
                this.f25375b = g11;
                this.f25374a = 1;
                obj = aVar.a(jSONObject, this);
                if (obj == objE) {
                    return objE;
                }
                g10 = g11;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g10 = (G) this.f25375b;
                s.b(obj);
            }
            g10.f30991a = ((Boolean) obj).booleanValue();
            return H.f36859a;
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25380c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25381d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f25382e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25383f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f25384g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f25385h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25387j;

        g(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25385h = obj;
            this.f25387j |= androidx.customview.widget.a.INVALID_ID;
            return a.this.n(null, null, null, null, this);
        }
    }

    static final class h extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.j f25388a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.onesignal.notifications.j jVar) {
            super(1);
            this.f25388a = jVar;
        }

        public final void a(com.onesignal.notifications.g it) {
            q.g(it, "it");
            it.onWillDisplay(this.f25388a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.notifications.g) obj);
            return H.f36859a;
        }
    }

    static final class i extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.h f25389a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(com.onesignal.notifications.h hVar) {
            super(1);
            this.f25389a = hVar;
        }

        public final void a(com.onesignal.notifications.i it) {
            q.g(it, "it");
            it.a(this.f25389a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            android.support.v4.media.session.b.a(obj);
            a(null);
            return H.f36859a;
        }
    }

    static final class j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25390a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25391b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f25392c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25394e;

        j(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25392c = obj;
            this.f25394e |= androidx.customview.widget.a.INVALID_ID;
            return a.this.j(null, null, this);
        }
    }

    static final class k extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25395a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25397c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f25398d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f25399e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Q7.a.EnumC0135a f25400f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(String str, String str2, String str3, Q7.a.EnumC0135a enumC0135a, Ab.d dVar) {
            super(1, dVar);
            this.f25397c = str;
            this.f25398d = str2;
            this.f25399e = str3;
            this.f25400f = enumC0135a;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return a.this.new k(this.f25397c, this.f25398d, this.f25399e, this.f25400f, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((k) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f25395a;
            if (i10 == 0) {
                s.b(obj);
                a aVar = a.this;
                String str = this.f25397c;
                String str2 = this.f25398d;
                String str3 = this.f25399e;
                Q7.a.EnumC0135a enumC0135a = this.f25400f;
                this.f25395a = 1;
                if (aVar.n(str, str2, str3, enumC0135a, this) == objE) {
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

    static final class l extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f25401a = new l();

        l() {
            super(1);
        }

        public final void a(Exception ex) {
            q.g(ex, "ex");
            if (!(ex instanceof I7.a)) {
                com.onesignal.debug.internal.logging.a.j("Unexpected error in notification opened confirmation", ex);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Notification opened confirmation failed with statusCode: ");
            I7.a aVar = (I7.a) ex;
            sb2.append(aVar.c());
            sb2.append(" response: ");
            sb2.append(aVar.a());
            com.onesignal.debug.internal.logging.a.k(sb2.toString(), null, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Exception) obj);
            return H.f36859a;
        }
    }

    static final class m extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.notifications.internal.d f25402a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(com.onesignal.notifications.internal.d dVar) {
            super(1);
            this.f25402a = dVar;
        }

        public final void a(com.onesignal.notifications.e it) {
            q.g(it, "it");
            it.a(this.f25402a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.notifications.e) obj);
            return H.f36859a;
        }
    }

    static final class n extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25403a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25405c;

        n(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25403a = obj;
            this.f25405c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.k(null, null, this);
        }
    }

    static final class o extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25406a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Activity f25407b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Intent f25408c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(Activity activity, Intent intent, Ab.d dVar) {
            super(2, dVar);
            this.f25407b = activity;
            this.f25408c = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new o(this.f25407b, this.f25408c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((o) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25406a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            this.f25407b.startActivity(this.f25408c);
            return H.f36859a;
        }
    }

    public a(L7.f _applicationService, X7.a _time, com.onesignal.core.internal.config.b _configModelStore, R8.a _influenceManager, com.onesignal.user.internal.subscriptions.b _subscriptionManager, Q7.a _deviceService, p290v8.a _backend, L8.b _receiveReceiptWorkManager, p264t8.a _analyticsTracker) {
        q.g(_applicationService, "_applicationService");
        q.g(_time, "_time");
        q.g(_configModelStore, "_configModelStore");
        q.g(_influenceManager, "_influenceManager");
        q.g(_subscriptionManager, "_subscriptionManager");
        q.g(_deviceService, "_deviceService");
        q.g(_backend, "_backend");
        q.g(_receiveReceiptWorkManager, "_receiveReceiptWorkManager");
        q.g(_analyticsTracker, "_analyticsTracker");
        this.f25345a = _applicationService;
        this.f25346b = _time;
        this.f25347c = _configModelStore;
        this.f25348d = _influenceManager;
        this.f25349e = _subscriptionManager;
        this.f25350f = _deviceService;
        this.f25351g = _backend;
        this.f25352h = _receiveReceiptWorkManager;
        this.f25353i = _analyticsTracker;
        this.f25354j = new com.onesignal.common.events.a();
        this.f25355k = new com.onesignal.common.events.a();
        this.f25356l = new com.onesignal.common.events.b();
        this.f25357m = new com.onesignal.common.events.b();
        this.f25358n = new C2391h();
        this.f25359o = new LinkedHashSet();
        p(_applicationService.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(5:44|48|24|(1:27)|42) */
    /* JADX WARN: Code duplicated, block: B:27:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b8, code lost:
    
        r7 = r11;
        r11 = r8;
        r8 = r7;
        r7 = r10;
        r10 = r9;
        r9 = r7;
        r7 = r1;
        r1 = r12;
        r12 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d5, code lost:
    
        r13 = r0.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d9, code lost:
    
        if (r13 != null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00db, code lost:
    
        r13 = ((long) r13.intValue()) * 1000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e4, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e6, code lost:
    
        r5 = java.lang.Math.max(r13, r7 * 15000);
        r14 = 2;
        com.onesignal.debug.internal.logging.a.k("Notification opened confirmation attempt " + r7 + " failed (statusCode: " + r0.c() + "), retrying in " + r5 + "ms", null, 2, null);
        r1.f25378a = r12;
        r1.f25379b = r11;
        r1.f25380c = r10;
        r1.f25381d = r9;
        r1.f25382e = r8;
        r1.f25383f = r7;
        r1.f25384g = r4;
        r1.f25387j = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0130, code lost:
    
        if (Tb.U.a(r5, r1) == r3) goto L42;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x0130 -> B:13:0x004a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object n(java.lang.String r18, java.lang.String r19, java.lang.String r20, Q7.a.EnumC0135a r21, Ab.d r22) throws I7.a {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.lifecycle.impl.a.n(java.lang.String, java.lang.String, java.lang.String, Q7.a$a, Ab.d):java.lang.Object");
    }

    private final String o(JSONArray jSONArray) throws JSONException {
        JSONObject jSONObject;
        if (jSONArray.length() > 0) {
            Object obj = jSONArray.get(0);
            q.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            jSONObject = (JSONObject) obj;
        } else {
            jSONObject = null;
        }
        return D8.c.f1602a.b(jSONObject);
    }

    private final boolean q(Activity activity) {
        if (this.f25345a.a()) {
            return false;
        }
        try {
            return D8.g.f1616a.a(activity);
        } catch (JSONException e10) {
            e10.printStackTrace();
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // H8.b
    public Object a(JSONObject jSONObject, Ab.d dVar) {
        e eVar;
        G g10;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i10 = eVar.f25373d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f25373d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        Object obj = eVar.f25371b;
        Object objE = Bb.b.e();
        int i11 = eVar.f25373d;
        if (i11 == 0) {
            s.b(obj);
            G g11 = new G();
            g11.f30991a = true;
            com.onesignal.common.events.a aVar = this.f25354j;
            f fVar = new f(g11, jSONObject, null);
            eVar.f25370a = g11;
            eVar.f25373d = 1;
            if (aVar.c(fVar, eVar) == objE) {
                return objE;
            }
            g10 = g11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) eVar.f25370a;
            s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(g10.f30991a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // H8.b
    public Object b(Activity activity, JSONObject jSONObject, Ab.d dVar) {
        c cVar;
        G g10;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f25364d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f25364d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object obj = cVar.f25362b;
        Object objE = Bb.b.e();
        int i11 = cVar.f25364d;
        if (i11 == 0) {
            s.b(obj);
            G g11 = new G();
            g11.f30991a = true;
            com.onesignal.common.events.a aVar = this.f25354j;
            d dVar2 = new d(g11, activity, jSONObject, null);
            cVar.f25361a = g11;
            cVar.f25364d = 1;
            if (aVar.c(dVar2, cVar) == objE) {
                return objE;
            }
            g10 = g11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            g10 = (G) cVar.f25361a;
            s.b(obj);
        }
        return kotlin.coroutines.jvm.internal.b.a(g10.f30991a);
    }

    @Override // H8.b
    public void c(com.onesignal.notifications.h notificationReceivedEvent) {
        q.g(notificationReceivedEvent, "notificationReceivedEvent");
        this.f25355k.a(new i(notificationReceivedEvent));
    }

    @Override // H8.b
    public void d(com.onesignal.notifications.j willDisplayEvent) {
        q.g(willDisplayEvent, "willDisplayEvent");
        this.f25356l.d(new h(willDisplayEvent));
    }

    @Override // H8.b
    public void e(com.onesignal.notifications.e listener) {
        q.g(listener, "listener");
        this.f25357m.k(listener);
    }

    @Override // H8.b
    public void f(com.onesignal.notifications.g listener) {
        q.g(listener, "listener");
        this.f25356l.k(listener);
    }

    @Override // H8.b
    public void g(H8.a aVar) {
        this.f25354j.b(aVar);
    }

    @Override // H8.b
    public void h(com.onesignal.notifications.e callback) {
        q.g(callback, "callback");
        this.f25357m.B(callback);
        if (this.f25357m.i() && AbstractC2399p.S(this.f25358n)) {
            Iterator<E> it = this.f25358n.iterator();
            while (it.hasNext()) {
                this.f25357m.h(new b(D8.e.f1614a.d((JSONArray) it.next(), this.f25346b)));
            }
            this.f25358n.clear();
        }
    }

    @Override // H8.b
    public Object i(D8.d dVar, Ab.d dVar2) {
        this.f25352h.a(dVar.b());
        this.f25348d.e(dVar.b());
        try {
            JSONObject jSONObject = new JSONObject(dVar.d().toString());
            jSONObject.put("androidNotificationId", dVar.a());
            D8.e eVar = D8.e.f1614a;
            com.onesignal.notifications.internal.d dVarD = eVar.d(com.onesignal.common.e.f23667a.j(jSONObject), this.f25346b);
            p264t8.a aVar = this.f25353i;
            String strM = dVarD.a().m();
            q.d(strM);
            aVar.a(strM, eVar.g(dVarD.a()));
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    @Override // H8.b
    public Object j(Activity activity, JSONArray jSONArray, Ab.d dVar) throws JSONException {
        j jVar;
        a aVar;
        JSONArray jSONArray2;
        if (dVar instanceof j) {
            jVar = (j) dVar;
            int i10 = jVar.f25394e;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                jVar.f25394e = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                jVar = new j(dVar);
            }
        } else {
            jVar = new j(dVar);
        }
        j jVar2 = jVar;
        Object obj = jVar2.f25392c;
        Object objE = Bb.b.e();
        int i11 = jVar2.f25394e;
        if (i11 == 0) {
            s.b(obj);
            String appId = ((com.onesignal.core.internal.config.a) this.f25347c.a()).getAppId();
            if (appId == null) {
                appId = "";
            }
            String str = appId;
            String id = this.f25349e.J().c().getId();
            Q7.a.EnumC0135a enumC0135aC = this.f25350f.c();
            int length = jSONArray.length();
            for (int i12 = 0; i12 < length; i12++) {
                String strB = D8.c.f1602a.b((JSONObject) jSONArray.get(i12));
                if (strB != null && !this.f25359o.contains(strB)) {
                    this.f25359o.add(strB);
                    com.onesignal.common.threading.c.i(true, new k(str, strB, id, enumC0135aC, null), l.f25401a, null, 8, null);
                }
            }
            D8.e eVar = D8.e.f1614a;
            com.onesignal.notifications.internal.d dVarD = eVar.d(jSONArray, this.f25346b);
            p264t8.a aVar2 = this.f25353i;
            String strM = dVarD.a().m();
            q.d(strM);
            aVar2.b(strM, eVar.g(dVarD.a()));
            String strO = o(jSONArray);
            if (q(activity)) {
                this.f25345a.d(L7.b.NOTIFICATION_CLICK);
                if (strO != null) {
                    this.f25348d.d(strO);
                }
            }
            jVar2.f25390a = this;
            jVar2.f25391b = jSONArray;
            jVar2.f25394e = 1;
            if (k(activity, jSONArray, jVar2) == objE) {
                return objE;
            }
            aVar = this;
            jSONArray2 = jSONArray;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jSONArray2 = (JSONArray) jVar2.f25391b;
            aVar = (a) jVar2.f25390a;
            s.b(obj);
        }
        if (aVar.f25357m.i()) {
            aVar.f25357m.h(new m(D8.e.f1614a.d(jSONArray2, aVar.f25346b)));
        } else {
            aVar.f25358n.add(jSONArray2);
        }
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.notifications.internal.a
    public Object k(Activity activity, JSONArray jSONArray, Ab.d dVar) {
        n nVar;
        if (dVar instanceof n) {
            nVar = (n) dVar;
            int i10 = nVar.f25405c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                nVar.f25405c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                nVar = new n(dVar);
            }
        } else {
            nVar = new n(dVar);
        }
        Object obj = nVar.f25403a;
        Object objE = Bb.b.e();
        int i11 = nVar.f25405c;
        try {
            if (i11 == 0) {
                s.b(obj);
                JSONObject jSONObject = jSONArray.getJSONObject(0);
                D8.b bVar = D8.b.f1601a;
                q.d(jSONObject);
                Intent intentB = bVar.a(activity, jSONObject).b();
                if (intentB != null) {
                    com.onesignal.debug.internal.logging.a.d("SDK running startActivity with Intent: " + intentB, null, 2, null);
                    G0 g0C = Y.c();
                    o oVar = new o(activity, intentB, null);
                    nVar.f25405c = 1;
                    if (AbstractC0928g.g(g0C, oVar, nVar) == objE) {
                        return objE;
                    }
                } else {
                    com.onesignal.debug.internal.logging.a.d("SDK not showing an Activity automatically due to it's settings.", null, 2, null);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
        } catch (ActivityNotFoundException e10) {
            com.onesignal.debug.internal.logging.a.w("No activity found to handle notification open intent.", e10);
        } catch (JSONException e11) {
            com.onesignal.debug.internal.logging.a.e("Could not parse JSON to open notification activity.", e11);
        } catch (Exception e12) {
            com.onesignal.debug.internal.logging.a.e("Could not open notification activity.", e12);
        }
        return H.f36859a;
    }

    @Override // H8.b
    public void l(com.onesignal.notifications.g listener) {
        q.g(listener, "listener");
        this.f25356l.B(listener);
    }

    public final void p(Context context) {
        q.g(context, "context");
        String strE = AndroidUtils.f23642a.e(context, "com.onesignal.NotificationServiceExtension");
        if (strE == null) {
            com.onesignal.debug.internal.logging.a.v("No class found, not setting up OSRemoteNotificationReceivedHandler", null, 2, null);
            return;
        }
        com.onesignal.debug.internal.logging.a.v("Found class: " + strE + ", attempting to call constructor", null, 2, null);
        try {
            Class.forName(strE).newInstance();
        } catch (ClassNotFoundException e10) {
            e10.printStackTrace();
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
        } catch (InstantiationException e12) {
            e12.printStackTrace();
        }
    }
}
