package com.onesignal.user.internal.backend.impl;

import W8.h;
import com.facebook.react.animated.InterpolationAnimatedNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements W8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f25913a;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25914a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25916c;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25914a = obj;
            this.f25916c |= androidx.customview.widget.a.INVALID_ID;
            return c.this.d(null, null, null, null, null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25917a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25919c;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25917a = obj;
            this.f25919c |= androidx.customview.widget.a.INVALID_ID;
            return c.this.c(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.user.internal.backend.impl.c$c, reason: collision with other inner class name */
    static final class C0473c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25920a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25922c;

        C0473c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25920a = obj;
            this.f25922c |= androidx.customview.widget.a.INVALID_ID;
            return c.this.b(null, null, this);
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25923a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25925c;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25923a = obj;
            this.f25925c |= androidx.customview.widget.a.INVALID_ID;
            return c.this.e(null, null, null, null, null, this);
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25926a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25928c;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25926a = obj;
            this.f25928c |= androidx.customview.widget.a.INVALID_ID;
            return c.this.a(null, null, null, null, this);
        }
    }

    public c(R7.b _httpClient) {
        q.g(_httpClient, "_httpClient");
        this.f25913a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // W8.c
    public Object a(String str, String str2, h hVar, String str3, Ab.d dVar) throws JSONException, I7.a {
        e eVar;
        if (dVar instanceof e) {
            eVar = (e) dVar;
            int i10 = eVar.f25928c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                eVar.f25928c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                eVar = new e(dVar);
            }
        } else {
            eVar = new e(dVar);
        }
        Object objD = eVar.f25926a;
        Object objE = Bb.b.e();
        int i11 = eVar.f25928c;
        if (i11 == 0) {
            s.b(objD);
            JSONObject jSONObjectPut = new JSONObject().put("subscription", com.onesignal.user.internal.backend.impl.b.f25910a.e(hVar));
            q.d(jSONObjectPut);
            com.onesignal.core.internal.http.impl.e eVar2 = new com.onesignal.core.internal.http.impl.e(null, null, null, null, str3, 15, null);
            eVar.f25928c = 1;
            objD = this.f25913a.d("apps/" + str + "/subscriptions/" + str2, jSONObjectPut, eVar2, eVar);
            if (objD == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objD);
        }
        R7.a aVar = (R7.a) objD;
        if (!aVar.f()) {
            throw new I7.a(aVar.d(), aVar.a(), aVar.b());
        }
        String strA = aVar.a();
        JSONObject jSONObject = strA != null ? new JSONObject(strA) : null;
        String strM = jSONObject != null ? com.onesignal.common.d.m(jSONObject, "ryw_token") : null;
        Long l10 = jSONObject != null ? com.onesignal.common.d.l(jSONObject, "ryw_delay") : null;
        if (strM != null) {
            return new F7.b(strM, l10);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // W8.c
    public Object b(String str, String str2, Ab.d dVar) throws I7.a {
        C0473c c0473c;
        Map mapO;
        if (dVar instanceof C0473c) {
            c0473c = (C0473c) dVar;
            int i10 = c0473c.f25922c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0473c.f25922c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0473c = new C0473c(dVar);
            }
        } else {
            c0473c = new C0473c(dVar);
        }
        C0473c c0473c2 = c0473c;
        Object objA = c0473c2.f25920a;
        Object objE = Bb.b.e();
        int i11 = c0473c2.f25922c;
        if (i11 == 0) {
            s.b(objA);
            c0473c2.f25922c = 1;
            objA = R7.b.a.a(this.f25913a, "apps/" + str + "/subscriptions/" + str2 + "/user/identity", null, c0473c2, 2, null);
            if (objA == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objA);
        }
        R7.a aVar = (R7.a) objA;
        if (!aVar.f()) {
            throw new I7.a(aVar.d(), aVar.a(), aVar.b());
        }
        String strA = aVar.a();
        q.d(strA);
        JSONObject jSONObjectK = com.onesignal.common.d.k(new JSONObject(strA), InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY);
        if (jSONObjectK == null || (mapO = com.onesignal.common.d.o(jSONObjectK)) == null) {
            return L.h();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(L.e(mapO.size()));
        for (Map.Entry entry : mapO.entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // W8.c
    public Object c(String str, String str2, String str3, Ab.d dVar) throws I7.a {
        b bVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25919c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25919c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objC = bVar.f25917a;
        Object objE = Bb.b.e();
        int i11 = bVar.f25919c;
        if (i11 == 0) {
            s.b(objC);
            com.onesignal.core.internal.http.impl.e eVar = new com.onesignal.core.internal.http.impl.e(null, null, null, null, str3, 15, null);
            bVar.f25919c = 1;
            objC = this.f25913a.c("apps/" + str + "/subscriptions/" + str2, eVar, bVar);
            if (objC == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objC);
        }
        R7.a aVar = (R7.a) objC;
        if (aVar.f()) {
            return H.f36859a;
        }
        throw new I7.a(aVar.d(), aVar.a(), aVar.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // W8.c
    public Object d(String str, String str2, String str3, h hVar, String str4, Ab.d dVar) throws JSONException, I7.a {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f25916c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f25916c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objE = aVar.f25914a;
        Object objE2 = Bb.b.e();
        int i11 = aVar.f25916c;
        if (i11 == 0) {
            s.b(objE);
            JSONObject jSONObjectPut = new JSONObject().put("subscription", com.onesignal.user.internal.backend.impl.b.f25910a.e(hVar));
            q.d(jSONObjectPut);
            com.onesignal.core.internal.http.impl.e eVar = new com.onesignal.core.internal.http.impl.e(null, null, null, null, str4, 15, null);
            aVar.f25916c = 1;
            objE = this.f25913a.e("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/subscriptions", jSONObjectPut, eVar, aVar);
            if (objE == objE2) {
                return objE2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objE);
        }
        R7.a aVar2 = (R7.a) objE;
        if (!aVar2.f()) {
            throw new I7.a(aVar2.d(), aVar2.a(), aVar2.b());
        }
        String strA = aVar2.a();
        JSONObject jSONObject = strA != null ? new JSONObject(strA) : null;
        JSONObject jSONObjectK = jSONObject != null ? com.onesignal.common.d.k(jSONObject, "subscription") : null;
        if (jSONObjectK == null || !jSONObjectK.has("id")) {
            return null;
        }
        String strM = com.onesignal.common.d.m(jSONObject, "ryw_token");
        return new p293vb.q(jSONObjectK.getString("id"), strM != null ? new F7.b(strM, com.onesignal.common.d.l(jSONObject, "ryw_delay")) : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // W8.c
    public Object e(String str, String str2, String str3, String str4, String str5, Ab.d dVar) throws JSONException, I7.a {
        d dVar2;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f25925c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f25925c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object objD = dVar2.f25923a;
        Object objE = Bb.b.e();
        int i11 = dVar2.f25925c;
        if (i11 == 0) {
            s.b(objD);
            JSONObject jSONObjectPut = new JSONObject().put(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY, new JSONObject().put(str3, str4));
            q.d(jSONObjectPut);
            com.onesignal.core.internal.http.impl.e eVar = new com.onesignal.core.internal.http.impl.e(null, null, null, null, str5, 15, null);
            dVar2.f25925c = 1;
            objD = this.f25913a.d("apps/" + str + "/subscriptions/" + str2 + "/owner", jSONObjectPut, eVar, dVar2);
            if (objD == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objD);
        }
        R7.a aVar = (R7.a) objD;
        if (aVar.f()) {
            return H.f36859a;
        }
        throw new I7.a(aVar.d(), aVar.a(), aVar.b());
    }
}
