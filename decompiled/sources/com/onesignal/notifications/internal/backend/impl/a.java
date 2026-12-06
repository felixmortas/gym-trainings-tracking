package com.onesignal.notifications.internal.backend.impl;

import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p290v8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f25022a;

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.backend.impl.a$a, reason: collision with other inner class name */
    static final class C0448a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25023a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25025c;

        C0448a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25023a = obj;
            this.f25025c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, null, null, null, this);
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25026a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25028c;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25026a = obj;
            this.f25028c |= androidx.customview.widget.a.INVALID_ID;
            return a.this.b(null, null, null, null, this);
        }
    }

    public a(R7.b _httpClient) {
        q.g(_httpClient, "_httpClient");
        this.f25022a = _httpClient;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p290v8.a
    public Object a(String str, String str2, String str3, Q7.a.EnumC0135a enumC0135a, Ab.d dVar) throws JSONException, I7.a {
        C0448a c0448a;
        if (dVar instanceof C0448a) {
            c0448a = (C0448a) dVar;
            int i10 = c0448a.f25025c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0448a.f25025c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0448a = new C0448a(dVar);
            }
        } else {
            c0448a = new C0448a(dVar);
        }
        C0448a c0448a2 = c0448a;
        Object objC = c0448a2.f25023a;
        Object objE = Bb.b.e();
        int i11 = c0448a2.f25025c;
        if (i11 == 0) {
            s.b(objC);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("app_id", str);
            jSONObject.put("player_id", str3);
            jSONObject.put("opened", true);
            jSONObject.put("device_type", enumC0135a.b());
            c0448a2.f25025c = 1;
            objC = R7.b.a.c(this.f25022a, "notifications/" + str2, jSONObject, null, c0448a2, 4, null);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // p290v8.a
    public Object b(String str, String str2, String str3, Q7.a.EnumC0135a enumC0135a, Ab.d dVar) throws JSONException, I7.a {
        b bVar;
        if (dVar instanceof b) {
            bVar = (b) dVar;
            int i10 = bVar.f25028c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25028c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar);
            }
        } else {
            bVar = new b(dVar);
        }
        b bVar2 = bVar;
        Object objC = bVar2.f25026a;
        Object objE = Bb.b.e();
        int i11 = bVar2.f25028c;
        if (i11 == 0) {
            s.b(objC);
            JSONObject jSONObjectPut = new JSONObject().put("app_id", str).put("player_id", str3).put("device_type", enumC0135a.b());
            q.f(jSONObjectPut, "put(...)");
            bVar2.f25028c = 1;
            objC = R7.b.a.c(this.f25022a, "notifications/" + str2 + "/report_received", jSONObjectPut, null, bVar2, 4, null);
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
}
