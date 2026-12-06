package com.onesignal.inAppMessages.internal.backend.impl;

import Tb.U;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p037c8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f24290a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q7.a f24291b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p079f8.a f24292c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24293d;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.backend.impl.a$a, reason: collision with other inner class name */
    static final class C0421a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24297d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f24298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        int f24300g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        /* synthetic */ Object f24301h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f24303j;

        C0421a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24301h = obj;
            this.f24303j |= androidx.customview.widget.a.INVALID_ID;
            return a.this.k(null, null, null, null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24305b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24307d;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24305b = obj;
            this.f24307d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.l(null, null, null, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24309b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24311d;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24309b = obj;
            this.f24311d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.d(null, null, null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24313b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24315d;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24313b = obj;
            this.f24315d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.e(null, null, this);
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24319d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f24320e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f24321f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f24323h;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24321f = obj;
            this.f24323h |= androidx.customview.widget.a.INVALID_ID;
            return a.this.c(null, null, null, null, this);
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24326c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f24327d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f24328e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        /* synthetic */ Object f24329f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f24331h;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24329f = obj;
            this.f24331h |= androidx.customview.widget.a.INVALID_ID;
            return a.this.g(null, null, null, null, null, null, null, this);
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24333b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24335d;

        g(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24333b = obj;
            this.f24335d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.b(null, null, null, null, null, false, this);
        }
    }

    public static final class h extends JSONObject {
        h(String str, a aVar, String str2, String str3, String str4, boolean z10) throws JSONException {
            put("app_id", str);
            put("device_type", aVar.f24291b.c().b());
            put("player_id", str2);
            put("click_id", str3);
            put("variant_id", str4);
            if (z10) {
                put("first_click", true);
            }
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24337b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24339d;

        i(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24337b = obj;
            this.f24339d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, null, null, null, this);
        }
    }

    public static final class j extends JSONObject {
        j(String str, String str2, String str3, a aVar) throws JSONException {
            put("app_id", str);
            put("player_id", str2);
            put("variant_id", str3);
            put("device_type", aVar.f24291b.c().b());
            put("first_impression", true);
        }
    }

    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24341b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24343d;

        k(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24341b = obj;
            this.f24343d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.f(null, null, null, null, null, this);
        }
    }

    public static final class l extends JSONObject {
        l(String str, String str2, String str3, a aVar, String str4) throws JSONException {
            put("app_id", str);
            put("player_id", str2);
            put("variant_id", str3);
            put("device_type", aVar.f24291b.c().b());
            put("page_id", str4);
        }
    }

    public a(R7.b _httpClient, Q7.a _deviceService, p079f8.a _hydrator) {
        q.g(_httpClient, "_httpClient");
        q.g(_deviceService, "_deviceService");
        q.g(_hydrator, "_hydrator");
        this.f24290a = _httpClient;
        this.f24291b = _deviceService;
        this.f24292c = _hydrator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x008e  */
    /* JADX WARN: Code duplicated, block: B:23:0x0094  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:30:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:35:0x0102  */
    /* JADX WARN: Code duplicated, block: B:37:0x0107 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0108  */
    /* JADX WARN: Code duplicated, block: B:40:0x0110  */
    /* JADX WARN: Code duplicated, block: B:51:0x0143  */
    /* JADX WARN: Code duplicated, block: B:54:0x014d  */
    /* JADX WARN: Code duplicated, block: B:58:0x017c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0182  */
    /* JADX WARN: Code duplicated, block: B:64:0x0198 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0199  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x016a -> B:57:0x016d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x017c -> B:57:0x016d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(java.lang.String r22, F7.b r23, kotlin.jvm.functions.Function0 r24, java.lang.String r25, Ab.d r26) throws I7.a {
        /*
            Method dump skipped, instruction units count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.backend.impl.a.k(java.lang.String, F7.b, kotlin.jvm.functions.Function0, java.lang.String, Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object l(String str, Function0 function0, String str2, Ab.d dVar) throws I7.a {
        b bVar;
        a aVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f24307d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f24307d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objA = bVar.f24305b;
        Object objE = Bb.b.e();
        int i11 = bVar.f24307d;
        if (i11 == 0) {
            s.b(objA);
            R7.b bVar2 = this.f24290a;
            com.onesignal.core.internal.http.impl.e eVar = new com.onesignal.core.internal.http.impl.e(null, null, null, (Long) function0.invoke(), str2, 7, null);
            bVar.f24304a = this;
            bVar.f24307d = 1;
            objA = bVar2.a(str, eVar, bVar);
            if (objA == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) bVar.f24304a;
            s.b(objA);
        }
        R7.a aVar2 = (R7.a) objA;
        if (!aVar2.f()) {
            if (com.onesignal.common.f.f23677a.b(aVar2.d()) != com.onesignal.common.f.a.UNAUTHORIZED) {
                return null;
            }
            throw new I7.a(aVar2.d(), aVar2.a(), aVar2.b());
        }
        String strA = aVar2.a();
        JSONObject jSONObject = strA != null ? new JSONObject(strA) : null;
        if (jSONObject != null) {
            return aVar.n(jSONObject);
        }
        return null;
    }

    private final String m(String str, String str2, String str3) {
        if (str2 == null) {
            com.onesignal.debug.internal.logging.a.f("Unable to find a variant for in-app message " + str, null, 2, null);
            return null;
        }
        return "in_app_messages/" + str + "/variants/" + str2 + "/html?app_id=" + str3;
    }

    private final List n(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("in_app_messages")) {
            return null;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("in_app_messages");
        p079f8.a aVar = this.f24292c;
        q.d(jSONArray);
        return aVar.b(jSONArray);
    }

    private final void o(String str, int i10, String str2) {
        com.onesignal.debug.internal.logging.a.k("Encountered a " + i10 + " error while attempting in-app message " + str + " request: " + str2, null, 2, null);
    }

    private final void p(String str, String str2) {
        com.onesignal.debug.internal.logging.a.d("Successful post for in-app message " + str + " request: " + str2, null, 2, null);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p037c8.b
    public Object a(String str, String str2, String str3, String str4, Ab.d dVar) throws I7.a {
        i iVar;
        a aVar;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i10 = iVar.f24339d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                iVar.f24339d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                iVar = new i(dVar);
            }
        } else {
            iVar = new i(dVar);
        }
        i iVar2 = iVar;
        Object objB = iVar2.f24337b;
        Object objE = Bb.b.e();
        int i11 = iVar2.f24339d;
        if (i11 == 0) {
            s.b(objB);
            j jVar = new j(str, str2, str3, this);
            iVar2.f24336a = this;
            iVar2.f24339d = 1;
            objB = R7.b.a.b(this.f24290a, "in_app_messages/" + str4 + "/impression", jVar, null, iVar2, 4, null);
            if (objB == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) iVar2.f24336a;
            s.b(objB);
        }
        R7.a aVar2 = (R7.a) objB;
        if (!aVar2.f()) {
            aVar.o("impression", aVar2.d(), aVar2.a());
            throw new I7.a(aVar2.d(), aVar2.a(), aVar2.b());
        }
        String strA = aVar2.a();
        q.d(strA);
        aVar.p("impression", strA);
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // p037c8.b
    public Object b(String str, String str2, String str3, String str4, String str5, boolean z10, Ab.d dVar) throws I7.a {
        g gVar;
        a aVar;
        if (dVar instanceof g) {
            gVar = (g) dVar;
            int i10 = gVar.f24335d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                gVar.f24335d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                gVar = new g(dVar);
            }
        } else {
            gVar = new g(dVar);
        }
        g gVar2 = gVar;
        Object objB = gVar2.f24333b;
        Object objE = Bb.b.e();
        int i11 = gVar2.f24335d;
        if (i11 == 0) {
            s.b(objB);
            h hVar = new h(str, this, str2, str5, str3, z10);
            gVar2.f24332a = this;
            gVar2.f24335d = 1;
            objB = R7.b.a.b(this.f24290a, "in_app_messages/" + str4 + "/click", hVar, null, gVar2, 4, null);
            if (objB == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) gVar2.f24332a;
            s.b(objB);
        }
        R7.a aVar2 = (R7.a) objB;
        if (!aVar2.f()) {
            aVar.o("engagement", aVar2.d(), aVar2.a());
            throw new I7.a(aVar2.d(), aVar2.a(), aVar2.b());
        }
        String strA = aVar2.a();
        q.d(strA);
        aVar.p("engagement", strA);
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p037c8.b
    public Object c(String str, String str2, F7.b bVar, Function0 function0, Ab.d dVar) throws I7.a {
        e eVar;
        a aVar;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i10 = eVar.f24323h;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f24323h = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        e eVar2 = eVar;
        Object obj = eVar2.f24321f;
        Object objE = Bb.b.e();
        int i11 = eVar2.f24323h;
        if (i11 == 0) {
            s.b(obj);
            Long lA = bVar.a();
            long jLongValue = lA != null ? lA.longValue() : 500L;
            eVar2.f24316a = this;
            eVar2.f24317b = str;
            eVar2.f24318c = str2;
            eVar2.f24319d = bVar;
            eVar2.f24320e = function0;
            eVar2.f24323h = 1;
            if (U.a(jLongValue, eVar2) != objE) {
                aVar = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return obj;
        }
        function0 = (Function0) eVar2.f24320e;
        bVar = (F7.b) eVar2.f24319d;
        str2 = (String) eVar2.f24318c;
        str = (String) eVar2.f24317b;
        aVar = (a) eVar2.f24316a;
        s.b(obj);
        F7.b bVar2 = bVar;
        Function0 function1 = function0;
        eVar2.f24316a = null;
        eVar2.f24317b = null;
        eVar2.f24318c = null;
        eVar2.f24319d = null;
        eVar2.f24320e = null;
        eVar2.f24323h = 2;
        Object objK = aVar.k("apps/" + str + "/subscriptions/" + str2 + "/iams", bVar2, function1, null, eVar2);
        return objK == objE ? objE : objK;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p037c8.b
    public Object d(String str, String str2, String str3, Ab.d dVar) {
        c cVar;
        a aVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f24311d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f24311d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        c cVar2 = cVar;
        Object objA = cVar2.f24309b;
        Object objE = Bb.b.e();
        int i11 = cVar2.f24311d;
        if (i11 == 0) {
            s.b(objA);
            String strM = m(str2, str3, str);
            if (strM == null) {
                return new p037c8.a(null, false);
            }
            R7.b bVar = this.f24290a;
            cVar2.f24308a = this;
            cVar2.f24311d = 1;
            objA = R7.b.a.a(bVar, strM, null, cVar2, 2, null);
            if (objA == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) cVar2.f24308a;
            s.b(objA);
        }
        R7.a aVar2 = (R7.a) objA;
        if (aVar2.f()) {
            aVar.f24293d = 0;
            String strA = aVar2.a();
            q.d(strA);
            return new p037c8.a(aVar.f24292c.a(new JSONObject(strA)), false);
        }
        aVar.o("html", aVar2.d(), aVar2.a());
        com.onesignal.common.f fVar = com.onesignal.common.f.f23677a;
        if (fVar.b(aVar2.d()) != com.onesignal.common.f.a.RETRYABLE || aVar.f24293d >= fVar.a()) {
            aVar.f24293d = 0;
            return new p037c8.a(null, false);
        }
        aVar.f24293d++;
        return new p037c8.a(null, true);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p037c8.b
    public Object e(String str, String str2, Ab.d dVar) {
        d dVar2;
        a aVar;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f24315d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f24315d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        d dVar3 = dVar2;
        Object objA = dVar3.f24313b;
        Object objE = Bb.b.e();
        int i11 = dVar3.f24315d;
        if (i11 == 0) {
            s.b(objA);
            R7.b bVar = this.f24290a;
            dVar3.f24312a = this;
            dVar3.f24315d = 1;
            objA = R7.b.a.a(bVar, "in_app_messages/device_preview?preview_id=" + str2 + "&app_id=" + str, null, dVar3, 2, null);
            if (objA == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (a) dVar3.f24312a;
            s.b(objA);
        }
        R7.a aVar2 = (R7.a) objA;
        if (!aVar2.f()) {
            aVar.o("html", aVar2.d(), aVar2.a());
            return null;
        }
        String strA = aVar2.a();
        q.d(strA);
        return aVar.f24292c.a(new JSONObject(strA));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Override // p037c8.b
    public Object f(String str, String str2, String str3, String str4, String str5, Ab.d dVar) throws I7.a {
        k kVar;
        Object objB;
        a aVar;
        if (dVar instanceof k) {
            kVar = (k) dVar;
            int i10 = kVar.f24343d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                kVar.f24343d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                kVar = new k(dVar);
            }
        } else {
            kVar = new k(dVar);
        }
        k kVar2 = kVar;
        Object obj = kVar2.f24341b;
        Object objE = Bb.b.e();
        int i11 = kVar2.f24343d;
        if (i11 == 0) {
            s.b(obj);
            l lVar = new l(str, str2, str3, this, str5);
            kVar2.f24340a = this;
            kVar2.f24343d = 1;
            objB = R7.b.a.b(this.f24290a, "in_app_messages/" + str4 + "/pageImpression", lVar, null, kVar2, 4, null);
            if (objB == objE) {
                return objE;
            }
            aVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            a aVar2 = (a) kVar2.f24340a;
            s.b(obj);
            aVar = aVar2;
            objB = obj;
        }
        R7.a aVar3 = (R7.a) objB;
        if (!aVar3.f()) {
            aVar.o("page impression", aVar3.d(), aVar3.a());
            throw new I7.a(aVar3.d(), aVar3.a(), aVar3.b());
        }
        String strA = aVar3.a();
        q.d(strA);
        aVar.p("page impression", strA);
        return H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p037c8.b
    public Object g(String str, String str2, String str3, String str4, F7.b bVar, Function0 function0, String str5, Ab.d dVar) throws I7.a {
        f fVar;
        String str6;
        a aVar;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i10 = fVar.f24331h;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                fVar.f24331h = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                fVar = new f(dVar);
            }
        } else {
            fVar = new f(dVar);
        }
        Object obj = fVar.f24329f;
        Object objE = Bb.b.e();
        int i11 = fVar.f24331h;
        if (i11 == 0) {
            s.b(obj);
            String str7 = "apps/" + str + "/users/by/" + str2 + '/' + str3 + "/subscriptions/" + str4 + "/iams";
            if (bVar == null) {
                fVar.f24331h = 1;
                Object objL = l(str7, function0, str5, fVar);
                if (objL != objE) {
                    return objL;
                }
            } else {
                Long lA = bVar.a();
                long jLongValue = lA != null ? lA.longValue() : 500L;
                fVar.f24324a = this;
                fVar.f24325b = bVar;
                fVar.f24326c = function0;
                fVar.f24327d = str5;
                fVar.f24328e = str7;
                fVar.f24331h = 2;
                if (U.a(jLongValue, fVar) != objE) {
                    str6 = str7;
                    aVar = this;
                }
            }
        }
        if (i11 == 1) {
            s.b(obj);
            return obj;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            return obj;
        }
        String str8 = (String) fVar.f24328e;
        str5 = (String) fVar.f24327d;
        function0 = (Function0) fVar.f24326c;
        bVar = (F7.b) fVar.f24325b;
        a aVar2 = (a) fVar.f24324a;
        s.b(obj);
        str6 = str8;
        aVar = aVar2;
        F7.b bVar2 = bVar;
        Function0 function1 = function0;
        String str9 = str5;
        fVar.f24324a = null;
        fVar.f24325b = null;
        fVar.f24326c = null;
        fVar.f24327d = null;
        fVar.f24328e = null;
        fVar.f24331h = 3;
        Object objK = aVar.k(str6, bVar2, function1, str9, fVar);
        return objK == objE ? objE : objK;
    }
}
