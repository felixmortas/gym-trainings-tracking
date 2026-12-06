package com.onesignal.user.internal.backend.impl;

import W8.f;
import com.facebook.react.animated.InterpolationAnimatedNode;
import com.onesignal.core.internal.http.impl.e;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import com.revenuecat.purchases.common.responses.CustomerInfoResponseJsonKeys;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements W8.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f25929a;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25930a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25932c;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25930a = obj;
            this.f25932c |= androidx.customview.widget.a.INVALID_ID;
            return d.this.a(null, null, null, null, null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25933a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25935c;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25933a = obj;
            this.f25935c |= androidx.customview.widget.a.INVALID_ID;
            return d.this.b(null, null, null, null, this);
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25936a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25938c;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25936a = obj;
            this.f25938c |= androidx.customview.widget.a.INVALID_ID;
            return d.this.c(null, null, null, null, false, null, null, this);
        }
    }

    public d(R7.b _httpClient) {
        q.g(_httpClient, "_httpClient");
        this.f25929a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // W8.d
    public Object a(String str, Map map, List list, Map map2, String str2, Ab.d dVar) throws JSONException, I7.a {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f25932c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f25932c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objE = aVar.f25930a;
        Object objE2 = Bb.b.e();
        int i11 = aVar.f25932c;
        if (i11 == 0) {
            s.b(objE);
            JSONObject jSONObject = new JSONObject();
            if (!map.isEmpty()) {
                jSONObject.put(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY, com.onesignal.common.d.f(new JSONObject(), map));
            }
            if (!list.isEmpty()) {
                jSONObject.put(CustomerInfoResponseJsonKeys.SUBSCRIPTIONS, com.onesignal.user.internal.backend.impl.b.f25910a.b(list));
            }
            if (!map2.isEmpty()) {
                jSONObject.put(DiagnosticsEntry.PROPERTIES_KEY, com.onesignal.common.d.f(new JSONObject(), map2));
            }
            jSONObject.put("refresh_device_metadata", true);
            e eVar = new e(null, null, null, null, str2, 15, null);
            aVar.f25932c = 1;
            objE = this.f25929a.e("apps/" + str + "/users", jSONObject, eVar, aVar);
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
        com.onesignal.user.internal.backend.impl.b bVar = com.onesignal.user.internal.backend.impl.b.f25910a;
        String strA = aVar2.a();
        q.d(strA);
        return bVar.a(new JSONObject(strA));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // W8.d
    public Object b(String str, String str2, String str3, String str4, Ab.d dVar) throws I7.a {
        b bVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25935c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25935c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objA = bVar.f25933a;
        Object objE = Bb.b.e();
        int i11 = bVar.f25935c;
        if (i11 == 0) {
            s.b(objA);
            e eVar = new e(null, null, null, null, str4, 15, null);
            bVar.f25935c = 1;
            objA = this.f25929a.a("apps/" + str + "/users/by/" + str2 + '/' + str3, eVar, bVar);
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
        if (aVar.f()) {
            return com.onesignal.user.internal.backend.impl.b.f25910a.a(new JSONObject(aVar.a()));
        }
        throw new I7.a(aVar.d(), aVar.a(), aVar.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // W8.d
    public Object c(String str, String str2, String str3, f fVar, boolean z10, W8.e eVar, String str4, Ab.d dVar) throws JSONException, I7.a {
        c cVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f25938c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f25938c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object objD = cVar.f25936a;
        Object objE = Bb.b.e();
        int i11 = cVar.f25938c;
        if (i11 == 0) {
            s.b(objD);
            JSONObject jSONObjectPut = new JSONObject().put("refresh_device_metadata", z10);
            if (fVar.b()) {
                jSONObjectPut.put(DiagnosticsEntry.PROPERTIES_KEY, com.onesignal.user.internal.backend.impl.b.f25910a.d(fVar));
            }
            if (eVar.b()) {
                jSONObjectPut.put("deltas", com.onesignal.user.internal.backend.impl.b.f25910a.c(eVar));
            }
            q.d(jSONObjectPut);
            e eVar2 = new e(null, null, null, null, str4, 15, null);
            cVar.f25938c = 1;
            objD = this.f25929a.d("apps/" + str + "/users/by/" + str2 + '/' + str3, jSONObjectPut, eVar2, cVar);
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
}
