package com.onesignal.inAppMessages.internal.preview;

import D8.e;
import L7.f;
import kotlin.coroutines.jvm.internal.d;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements com.onesignal.core.internal.startup.a, H8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p065e8.a f24723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f f24724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F8.b f24725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.notifications.internal.a f24726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final H8.b f24727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p160l8.a f24728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final X7.a f24729g;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.preview.a$a, reason: collision with other inner class name */
    static final class C0430a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24730a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24731b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f24732c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f24734e;

        C0430a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24732c = obj;
            this.f24734e |= androidx.customview.widget.a.INVALID_ID;
            return a.this.b(null, null, this);
        }
    }

    static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24736b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24738d;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24736b = obj;
            this.f24738d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.a(null, this);
        }
    }

    public a(p065e8.a _iamDisplayer, f _applicationService, F8.b _notificationDisplayer, com.onesignal.notifications.internal.a _notificationActivityOpener, H8.b _notificationLifeCycle, p160l8.a _state, X7.a _time) {
        q.g(_iamDisplayer, "_iamDisplayer");
        q.g(_applicationService, "_applicationService");
        q.g(_notificationDisplayer, "_notificationDisplayer");
        q.g(_notificationActivityOpener, "_notificationActivityOpener");
        q.g(_notificationLifeCycle, "_notificationLifeCycle");
        q.g(_state, "_state");
        q.g(_time, "_time");
        this.f24723a = _iamDisplayer;
        this.f24724b = _applicationService;
        this.f24725c = _notificationDisplayer;
        this.f24726d = _notificationActivityOpener;
        this.f24727e = _notificationLifeCycle;
        this.f24728f = _state;
        this.f24729g = _time;
    }

    private final String c(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            JSONObject jSONObjectH = e.f1614a.h(jSONObject);
            if (jSONObjectH.has("a") && (jSONObjectOptJSONObject = jSONObjectH.optJSONObject("a")) != null && jSONObjectOptJSONObject.has("os_in_app_message_preview_id")) {
                return jSONObjectOptJSONObject.optString("os_in_app_message_preview_id");
            }
        } catch (JSONException unused) {
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0083, code lost:
    
        if (r6.a(r7, r0) == r1) goto L31;
     */
    @Override // H8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(org.json.JSONObject r6, Ab.d r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.onesignal.inAppMessages.internal.preview.a.b
            if (r0 == 0) goto L13
            r0 = r7
            com.onesignal.inAppMessages.internal.preview.a$b r0 = (com.onesignal.inAppMessages.internal.preview.a.b) r0
            int r1 = r0.f24738d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24738d = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.preview.a$b r0 = new com.onesignal.inAppMessages.internal.preview.a$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f24736b
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24738d
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            p293vb.s.b(r7)
            goto L86
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            java.lang.Object r6 = r0.f24735a
            com.onesignal.inAppMessages.internal.preview.a r6 = (com.onesignal.inAppMessages.internal.preview.a) r6
            p293vb.s.b(r7)
            goto L65
        L3c:
            p293vb.s.b(r7)
            java.lang.String r7 = r5.c(r6)
            if (r7 != 0) goto L4a
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r4)
            return r6
        L4a:
            L7.f r2 = r5.f24724b
            boolean r2 = r2.a()
            if (r2 == 0) goto L74
            l8.a r6 = r5.f24728f
            r6.f(r7)
            e8.a r6 = r5.f24723a
            r0.f24735a = r5
            r0.f24738d = r4
            java.lang.Object r7 = r6.c(r7, r0)
            if (r7 != r1) goto L64
            goto L85
        L64:
            r6 = r5
        L65:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L86
            l8.a r6 = r6.f24728f
            r7 = 0
            r6.f(r7)
            goto L86
        L74:
            D8.d r7 = new D8.d
            X7.a r2 = r5.f24729g
            r7.<init>(r6, r2)
            F8.b r6 = r5.f24725c
            r0.f24738d = r3
            java.lang.Object r6 = r6.a(r7, r0)
            if (r6 != r1) goto L86
        L85:
            return r1
        L86:
            r6 = 0
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.b.a(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.preview.a.a(org.json.JSONObject, Ab.d):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0084, code lost:
    
        if (r10 == r1) goto L26;
     */
    @Override // H8.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(android.app.Activity r8, org.json.JSONObject r9, Ab.d r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof com.onesignal.inAppMessages.internal.preview.a.C0430a
            if (r0 == 0) goto L13
            r0 = r10
            com.onesignal.inAppMessages.internal.preview.a$a r0 = (com.onesignal.inAppMessages.internal.preview.a.C0430a) r0
            int r1 = r0.f24734e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24734e = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.preview.a$a r0 = new com.onesignal.inAppMessages.internal.preview.a$a
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f24732c
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24734e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L47
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            java.lang.Object r8 = r0.f24730a
            com.onesignal.inAppMessages.internal.preview.a r8 = (com.onesignal.inAppMessages.internal.preview.a) r8
            p293vb.s.b(r10)
            goto L87
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            java.lang.Object r8 = r0.f24731b
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r9 = r0.f24730a
            com.onesignal.inAppMessages.internal.preview.a r9 = (com.onesignal.inAppMessages.internal.preview.a) r9
            p293vb.s.b(r10)
            r10 = r8
            r8 = r9
            goto L73
        L47:
            p293vb.s.b(r10)
            java.lang.String r10 = r7.c(r9)
            if (r10 != 0) goto L55
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r5)
            return r8
        L55:
            com.onesignal.notifications.internal.a r2 = r7.f24726d
            org.json.JSONArray r6 = new org.json.JSONArray
            r6.<init>()
            org.json.JSONArray r9 = r6.put(r9)
            java.lang.String r6 = "put(...)"
            kotlin.jvm.internal.q.f(r9, r6)
            r0.f24730a = r7
            r0.f24731b = r10
            r0.f24734e = r5
            java.lang.Object r8 = r2.k(r8, r9, r0)
            if (r8 != r1) goto L72
            goto L86
        L72:
            r8 = r7
        L73:
            l8.a r9 = r8.f24728f
            r9.f(r10)
            e8.a r9 = r8.f24723a
            r0.f24730a = r8
            r0.f24731b = r3
            r0.f24734e = r4
            java.lang.Object r10 = r9.c(r10, r0)
            if (r10 != r1) goto L87
        L86:
            return r1
        L87:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r9 = r10.booleanValue()
            if (r9 != 0) goto L94
            l8.a r8 = r8.f24728f
            r8.f(r3)
        L94:
            r8 = 0
            java.lang.Boolean r8 = kotlin.coroutines.jvm.internal.b.a(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.preview.a.b(android.app.Activity, org.json.JSONObject, Ab.d):java.lang.Object");
    }

    @Override // com.onesignal.core.internal.startup.a
    public void i() {
        this.f24727e.g(this);
    }
}
