package com.onesignal.notifications.internal.open.impl;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.common.e;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements J8.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final H8.b f25466a;

    static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25467a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25468b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25469c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25470d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f25472f;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25470d = obj;
            this.f25472f |= androidx.customview.widget.a.INVALID_ID;
            return c.this.d(null, null, this);
        }
    }

    public c(H8.b _lifecycleService) {
        q.g(_lifecycleService, "_lifecycleService");
        this.f25466a = _lifecycleService;
    }

    private final JSONObject c(Intent intent) {
        if (!D8.c.f1602a.e(intent)) {
            return null;
        }
        q.d(intent);
        Bundle extras = intent.getExtras();
        e eVar = e.f23667a;
        q.d(extras);
        JSONObject jSONObjectA = eVar.a(extras);
        e(jSONObjectA);
        return jSONObjectA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if (r8.j(r6, r7, r0) == r1) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(android.app.Activity r6, org.json.JSONObject r7, Ab.d r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.onesignal.notifications.internal.open.impl.c.a
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.notifications.internal.open.impl.c$a r0 = (com.onesignal.notifications.internal.open.impl.c.a) r0
            int r1 = r0.f25472f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f25472f = r1
            goto L18
        L13:
            com.onesignal.notifications.internal.open.impl.c$a r0 = new com.onesignal.notifications.internal.open.impl.c$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f25470d
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f25472f
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            p293vb.s.b(r8)
            goto L7d
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f25469c
            r7 = r6
            org.json.JSONObject r7 = (org.json.JSONObject) r7
            java.lang.Object r6 = r0.f25468b
            android.app.Activity r6 = (android.app.Activity) r6
            java.lang.Object r2 = r0.f25467a
            com.onesignal.notifications.internal.open.impl.c r2 = (com.onesignal.notifications.internal.open.impl.c) r2
            p293vb.s.b(r8)
            goto L5a
        L45:
            p293vb.s.b(r8)
            H8.b r8 = r5.f25466a
            r0.f25467a = r5
            r0.f25468b = r6
            r0.f25469c = r7
            r0.f25472f = r4
            java.lang.Object r8 = r8.b(r6, r7, r0)
            if (r8 != r1) goto L59
            goto L7c
        L59:
            r2 = r5
        L5a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L65
            vb.H r6 = p293vb.H.f36859a
            return r6
        L65:
            H8.b r8 = r2.f25466a
            com.onesignal.common.e r2 = com.onesignal.common.e.f23667a
            org.json.JSONArray r7 = r2.j(r7)
            r2 = 0
            r0.f25467a = r2
            r0.f25468b = r2
            r0.f25469c = r2
            r0.f25472f = r3
            java.lang.Object r6 = r8.j(r6, r7, r0)
            if (r6 != r1) goto L7d
        L7c:
            return r1
        L7d:
            vb.H r6 = p293vb.H.f36859a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.open.impl.c.d(android.app.Activity, org.json.JSONObject, Ab.d):java.lang.Object");
    }

    private final void e(JSONObject jSONObject) {
        try {
            String str = (String) D8.e.f1614a.h(jSONObject).remove("actionId");
            if (str == null) {
                return;
            }
            jSONObject.put("actionId", str);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    @Override // J8.b
    public Object a(Activity activity, Intent intent, Ab.d dVar) {
        if (intent == null) {
            return H.f36859a;
        }
        JSONObject jSONObjectC = c(intent);
        if (jSONObjectC == null) {
            return H.f36859a;
        }
        Object objD = d(activity, jSONObjectC, dVar);
        return objD == Bb.b.e() ? objD : H.f36859a;
    }
}
