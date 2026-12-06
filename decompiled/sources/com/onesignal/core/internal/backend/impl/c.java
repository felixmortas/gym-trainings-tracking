package com.onesignal.core.internal.backend.impl;

import M7.h;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements M7.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R7.b f23854a;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f23855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f23856b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f23858d;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f23856b = obj;
            this.f23858d |= androidx.customview.widget.a.INVALID_ID;
            return c.this.a(null, null, this);
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J f23859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c f23860b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(J j10, c cVar) {
            super(1);
            this.f23859a = j10;
            this.f23860b = cVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return H.f36859a;
        }

        public final void invoke(JSONObject it) {
            q.g(it, "it");
            this.f23859a.f30994a = this.f23860b.c(it);
        }
    }

    /* JADX INFO: renamed from: com.onesignal.core.internal.backend.impl.c$c, reason: collision with other inner class name */
    static final class C0400c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J f23861a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0400c(J j10) {
            super(1);
            this.f23861a = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return H.f36859a;
        }

        public final void invoke(JSONObject it) {
            q.g(it, "it");
            J j10 = this.f23861a;
            String strM = com.onesignal.common.d.m(it, "api_key");
            j10.f30994a = new M7.a(com.onesignal.common.d.m(it, "project_id"), com.onesignal.common.d.m(it, "app_id"), strM);
        }
    }

    static final class d extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J f23862a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(J j10) {
            super(1);
            this.f23862a = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return H.f36859a;
        }

        public final void invoke(JSONObject it) {
            q.g(it, "it");
            Z7.b bVarB = Z7.b.Companion.b(com.onesignal.common.d.m(it, "log_level"));
            this.f23862a.f30994a = new h(bVarB, false, 2, null);
        }
    }

    static final class e extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J f23863a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(J j10) {
            super(1);
            this.f23863a = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return H.f36859a;
        }

        public final void invoke(JSONObject it) {
            q.g(it, "it");
            this.f23863a.f30994a = com.onesignal.common.d.h(it, ViewProps.ENABLED);
        }
    }

    static final class f extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J f23864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ J f23865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ J f23866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ J f23867d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ J f23868e;

        static final class a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ J f23869a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ J f23870b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(J j10, J j11) {
                super(1);
                this.f23869a = j10;
                this.f23870b = j11;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return H.f36859a;
            }

            public final void invoke(JSONObject it) {
                q.g(it, "it");
                this.f23869a.f30994a = com.onesignal.common.d.j(it, "minutes_since_displayed");
                this.f23870b.f30994a = com.onesignal.common.d.j(it, "limit");
            }
        }

        static final class b extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ J f23871a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ J f23872b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(J j10, J j11) {
                super(1);
                this.f23871a = j10;
                this.f23872b = j11;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((JSONObject) obj);
                return H.f36859a;
            }

            public final void invoke(JSONObject it) {
                q.g(it, "it");
                this.f23871a.f30994a = com.onesignal.common.d.j(it, "minutes_since_displayed");
                this.f23872b.f30994a = com.onesignal.common.d.j(it, "limit");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(J j10, J j11, J j12, J j13, J j14) {
            super(1);
            this.f23864a = j10;
            this.f23865b = j11;
            this.f23866c = j12;
            this.f23867d = j13;
            this.f23868e = j14;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws JSONException {
            invoke((JSONObject) obj);
            return H.f36859a;
        }

        public final void invoke(JSONObject indirectJSON) throws JSONException {
            q.g(indirectJSON, "indirectJSON");
            this.f23864a.f30994a = com.onesignal.common.d.h(indirectJSON, ViewProps.ENABLED);
            com.onesignal.common.d.b(indirectJSON, "notification_attribution", new a(this.f23865b, this.f23866c));
            com.onesignal.common.d.b(indirectJSON, "in_app_message_attribution", new b(this.f23867d, this.f23868e));
        }
    }

    static final class g extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ J f23873a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(J j10) {
            super(1);
            this.f23873a = j10;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((JSONObject) obj);
            return H.f36859a;
        }

        public final void invoke(JSONObject it) {
            q.g(it, "it");
            this.f23873a.f30994a = com.onesignal.common.d.h(it, ViewProps.ENABLED);
        }
    }

    public c(R7.b _http) {
        q.g(_http, "_http");
        this.f23854a = _http;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final M7.d c(JSONObject jSONObject) throws JSONException {
        J j10 = new J();
        J j11 = new J();
        J j12 = new J();
        J j13 = new J();
        J j14 = new J();
        J j15 = new J();
        J j16 = new J();
        com.onesignal.common.d.b(jSONObject, "direct", new e(j14));
        com.onesignal.common.d.b(jSONObject, "indirect", new f(j15, j10, j11, j12, j13));
        com.onesignal.common.d.b(jSONObject, "unattributed", new g(j16));
        return new M7.d((Integer) j10.f30994a, (Integer) j11.f30994a, (Integer) j12.f30994a, (Integer) j13.f30994a, (Boolean) j14.f30994a, (Boolean) j15.f30994a, (Boolean) j16.f30994a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // M7.c
    public Object a(String str, String str2, Ab.d dVar) throws JSONException, I7.a {
        a aVar;
        c cVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i10 = aVar.f23858d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f23858d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object objA = aVar.f23856b;
        Object objE = Bb.b.e();
        int i11 = aVar.f23858d;
        if (i11 == 0) {
            s.b(objA);
            com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "ParamsBackendService.fetchParams(appId: " + str + ", subscriptionId: " + str2 + ')');
            StringBuilder sb2 = new StringBuilder();
            sb2.append("apps/");
            sb2.append(str);
            sb2.append("/android_params.js");
            String string = sb2.toString();
            if (str2 != null && !com.onesignal.common.c.f23648a.b(str2)) {
                string = string + "?player_id=" + str2;
            }
            R7.b bVar = this.f23854a;
            com.onesignal.core.internal.http.impl.e eVar = new com.onesignal.core.internal.http.impl.e("CACHE_KEY_REMOTE_PARAMS", null, null, null, null, 30, null);
            aVar.f23855a = this;
            aVar.f23858d = 1;
            objA = bVar.a(string, eVar, aVar);
            if (objA == objE) {
                return objE;
            }
            cVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = (c) aVar.f23855a;
            s.b(objA);
        }
        R7.a aVar2 = (R7.a) objA;
        if (!aVar2.f()) {
            throw new I7.a(aVar2.d(), aVar2.a(), aVar2.b());
        }
        String strA = aVar2.a();
        try {
            JSONObject jSONObject = new JSONObject(strA == null ? "" : strA);
            J j10 = new J();
            com.onesignal.common.d.b(jSONObject, "outcomes", new b(j10, cVar));
            J j11 = new J();
            com.onesignal.common.d.b(jSONObject, "fcm", new C0400c(j11));
            J j12 = new J();
            com.onesignal.common.d.b(jSONObject, "logging_config", new d(j12));
            String strM = com.onesignal.common.d.m(jSONObject, "android_sender_id");
            Boolean boolH = com.onesignal.common.d.h(jSONObject, "enterp");
            Boolean boolH2 = com.onesignal.common.d.h(jSONObject, "jwt_required");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("chnl_lst");
            Boolean boolH3 = com.onesignal.common.d.h(jSONObject, "fba");
            Boolean boolH4 = com.onesignal.common.d.h(jSONObject, "restore_ttl_filter");
            Boolean boolH5 = com.onesignal.common.d.h(jSONObject, "clear_group_on_summary_click");
            Boolean boolH6 = com.onesignal.common.d.h(jSONObject, "receive_receipts_enable");
            Boolean boolH7 = com.onesignal.common.d.h(jSONObject, "disable_gms_missing_prompt");
            Boolean boolH8 = com.onesignal.common.d.h(jSONObject, "unsubscribe_on_notifications_disabled");
            Boolean boolH9 = com.onesignal.common.d.h(jSONObject, "location_shared");
            Boolean boolH10 = com.onesignal.common.d.h(jSONObject, "requires_user_privacy_consent");
            Long l10 = com.onesignal.common.d.l(jSONObject, "oprepo_execution_interval");
            M7.d dVar2 = (M7.d) j10.f30994a;
            M7.d dVar3 = dVar2 == null ? new M7.d(null, null, null, null, null, null, null, 127, null) : dVar2;
            M7.a aVar3 = (M7.a) j11.f30994a;
            M7.a aVar4 = aVar3 == null ? new M7.a(null, null, null, 7, null) : aVar3;
            h hVar = (h) j12.f30994a;
            if (hVar == null) {
                hVar = new h(null, false, 3, null);
            }
            return new M7.e(strM, boolH, boolH2, jSONArrayOptJSONArray, boolH3, boolH4, boolH5, boolH6, boolH7, boolH8, boolH9, boolH10, l10, dVar3, aVar4, hVar);
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.a.w("ParamsBackendService.fetchParams: malformed (non-JSON) response payload, will retry. status=" + aVar2.d(), e10);
            throw new I7.a(aVar2.d(), strA, aVar2.b());
        }
    }
}
