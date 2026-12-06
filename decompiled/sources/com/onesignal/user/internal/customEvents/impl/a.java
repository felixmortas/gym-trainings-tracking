package com.onesignal.user.internal.customEvents.impl;

import com.onesignal.core.internal.http.impl.e;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements Z8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f25939a;

    /* JADX INFO: renamed from: com.onesignal.user.internal.customEvents.impl.a$a, reason: collision with other inner class name */
    static final class C0474a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25940a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25942c;

        C0474a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25940a = obj;
            this.f25942c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, null, null, 0L, null, null, null, null, this);
        }
    }

    public a(R7.b httpClient) {
        q.g(httpClient, "httpClient");
        this.f25939a = httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // Z8.a
    public Object a(String str, String str2, String str3, long j10, String str4, String str5, c cVar, String str6, Ab.d dVar) throws JSONException, I7.a {
        C0474a c0474a;
        if (dVar instanceof C0474a) {
            c0474a = (C0474a) dVar;
            int i10 = c0474a.f25942c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0474a.f25942c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0474a = new C0474a(dVar);
            }
        } else {
            c0474a = new C0474a(dVar);
        }
        Object objE = c0474a.f25940a;
        Object objE2 = Bb.b.e();
        int i11 = c0474a.f25942c;
        if (i11 == 0) {
            s.b(objE);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", str4);
            jSONObject.put("onesignal_id", str2);
            if (str3 != null) {
                jSONObject.put("external_id", str3);
            }
            SimpleDateFormat simpleDateFormatA = com.onesignal.common.a.f23645a.a();
            simpleDateFormatA.setTimeZone(TimeZone.getTimeZone("UTC"));
            H h10 = H.f36859a;
            jSONObject.put("timestamp", simpleDateFormatA.format(kotlin.coroutines.jvm.internal.b.d(j10)));
            JSONObject jSONObject2 = str5 != null ? new JSONObject(str5) : new JSONObject();
            jSONObject2.put("os_sdk", cVar.a());
            jSONObject.put("payload", jSONObject2);
            JSONObject jSONObjectPut = new JSONObject().put("events", new JSONArray().put(jSONObject));
            q.d(jSONObjectPut);
            e eVar = new e(null, null, null, null, str6, 15, null);
            c0474a.f25942c = 1;
            objE = this.f25939a.e("apps/" + str + "/custom_events", jSONObjectPut, eVar, c0474a);
            if (objE == objE2) {
                return objE2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objE);
        }
        R7.a aVar = (R7.a) objE;
        if (aVar.f()) {
            return new U7.a(U7.b.SUCCESS, null, null, null, 14, null);
        }
        throw new I7.a(aVar.d(), aVar.a(), aVar.b());
    }
}
