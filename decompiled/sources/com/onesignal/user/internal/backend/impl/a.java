package com.onesignal.user.internal.backend.impl;

import com.facebook.react.animated.InterpolationAnimatedNode;
import com.onesignal.core.internal.http.impl.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements W8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f25903a;

    /* JADX INFO: renamed from: com.onesignal.user.internal.backend.impl.a$a, reason: collision with other inner class name */
    static final class C0471a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25904a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25906c;

        C0471a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25904a = obj;
            this.f25906c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, null, null, null, null, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25907a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25909c;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25907a = obj;
            this.f25909c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.b(null, null, null, null, null, this);
        }
    }

    public a(R7.b _httpClient) {
        q.g(_httpClient, "_httpClient");
        this.f25903a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // W8.b
    public Object a(String str, String str2, String str3, String str4, String str5, Ab.d dVar) throws I7.a {
        C0471a c0471a;
        if (dVar instanceof C0471a) {
            c0471a = (C0471a) dVar;
            int i10 = c0471a.f25906c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0471a.f25906c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0471a = new C0471a(dVar);
            }
        } else {
            c0471a = new C0471a(dVar);
        }
        Object objC = c0471a.f25904a;
        Object objE = Bb.b.e();
        int i11 = c0471a.f25906c;
        if (i11 == 0) {
            s.b(objC);
            e eVar = new e(null, null, null, null, str5, 15, null);
            c0471a.f25906c = 1;
            objC = this.f25903a.c("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/identity/" + str4, eVar, c0471a);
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
    @Override // W8.b
    public Object b(String str, String str2, String str3, Map map, String str4, Ab.d dVar) throws JSONException, I7.a {
        b bVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25909c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25909c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        Object objD = bVar.f25907a;
        Object objE = Bb.b.e();
        int i11 = bVar.f25909c;
        if (i11 == 0) {
            s.b(objD);
            JSONObject jSONObjectPut = new JSONObject().put(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY, com.onesignal.common.d.f(new JSONObject(), map));
            q.d(jSONObjectPut);
            e eVar = new e(null, null, null, null, str4, 15, null);
            bVar.f25909c = 1;
            objD = this.f25903a.d("apps/" + str + "/users/by/" + str2 + '/' + str3 + "/identity", jSONObjectPut, eVar, bVar);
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
        q.d(strA);
        JSONObject jSONObject = new JSONObject(strA).getJSONObject(InterpolationAnimatedNode.EXTRAPOLATE_TYPE_IDENTITY);
        q.f(jSONObject, "getJSONObject(...)");
        Map mapO = com.onesignal.common.d.o(jSONObject);
        LinkedHashMap linkedHashMap = new LinkedHashMap(L.e(mapO.size()));
        for (Map.Entry entry : mapO.entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return linkedHashMap;
    }
}
