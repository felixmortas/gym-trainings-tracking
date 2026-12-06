package com.onesignal.session.internal.outcomes.impl;

import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f25780a;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f25781a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f25783c;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25781a = obj;
            this.f25783c |= androidx.customview.widget.a.INVALID_ID;
            return g.this.a(null, null, null, null, null, null, this);
        }
    }

    public g(R7.b _http) {
        q.g(_http, "_http");
        this.f25780a = _http;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.session.internal.outcomes.impl.b
    public Object a(String str, String str2, String str3, String str4, Boolean bool, e eVar, Ab.d dVar) throws JSONException, I7.a {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f25783c;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f25783c = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objB = aVar.f25781a;
        Object objE = Bb.b.e();
        int i11 = aVar.f25783c;
        if (i11 == 0) {
            s.b(objB);
            JSONObject jSONObjectPut = new JSONObject().put("app_id", str).put("onesignal_id", str2).put("subscription", new JSONObject().put("id", str3).put("type", str4));
            if (bool != null) {
                jSONObjectPut.put("direct", bool.booleanValue());
            }
            if (eVar.b() != null && eVar.b().length() > 0) {
                jSONObjectPut.put("notification_ids", eVar.b());
            }
            jSONObjectPut.put("id", eVar.a());
            if (eVar.f() > 0.0f) {
                jSONObjectPut.put("weight", kotlin.coroutines.jvm.internal.b.b(eVar.f()));
            }
            if (eVar.e() > 0) {
                jSONObjectPut.put("timestamp", eVar.e());
            }
            if (eVar.d() > 0) {
                jSONObjectPut.put("session_time", eVar.d());
            }
            R7.b bVar = this.f25780a;
            q.d(jSONObjectPut);
            aVar.f25783c = 1;
            objB = R7.b.a.b(bVar, "outcomes/measure", jSONObjectPut, null, aVar, 4, null);
            if (objB == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(objB);
        }
        R7.a aVar2 = (R7.a) objB;
        if (aVar2.f()) {
            return H.f36859a;
        }
        throw new I7.a(aVar2.d(), aVar2.a(), aVar2.b());
    }
}
