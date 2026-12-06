package com.onesignal.notifications.internal.registration.impl;

import R6.k;
import Rb.C0867d;
import android.util.Base64;
import com.google.firebase.messaging.FirebaseMessaging;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p197o6.AbstractC2263i;
import p197o6.l;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends f {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final a f25572k = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.onesignal.core.internal.config.b f25573e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final L7.f f25574f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f25575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f25576h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f25577i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private R6.e f25578j;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(com.onesignal.core.internal.config.b _configModelStore, L7.f _applicationService, com.onesignal.notifications.internal.registration.impl.a upgradePrompt, Q7.a deviceService) {
        super(deviceService, _configModelStore, upgradePrompt);
        q.g(_configModelStore, "_configModelStore");
        q.g(_applicationService, "_applicationService");
        q.g(upgradePrompt, "upgradePrompt");
        q.g(deviceService, "deviceService");
        this.f25573e = _configModelStore;
        this.f25574f = _applicationService;
        com.onesignal.core.internal.config.c fcmParams = ((com.onesignal.core.internal.config.a) _configModelStore.a()).getFcmParams();
        String projectId = fcmParams.getProjectId();
        this.f25575g = projectId == null ? "onesignal-shared-public" : projectId;
        String appId = fcmParams.getAppId();
        this.f25576h = appId == null ? "1:754795614042:android:c682b8144a8dd52bc1ad63" : appId;
        byte[] bArrDecode = Base64.decode("QUl6YVN5QW5UTG41LV80TWMyYTJQLWRLVWVFLWFCdGd5Q3JqbFlV", 0);
        q.f(bArrDecode, "decode(...)");
        String str = new String(bArrDecode, C0867d.f6524b);
        String apiKey = fcmParams.getApiKey();
        this.f25577i = apiKey != null ? apiKey : str;
    }

    private final String o() throws Exception {
        R6.e eVar = this.f25578j;
        q.d(eVar);
        AbstractC2263i abstractC2263iP = ((FirebaseMessaging) eVar.i(FirebaseMessaging.class)).p();
        q.f(abstractC2263iP, "getToken(...)");
        try {
            Object objA = l.a(abstractC2263iP);
            q.f(objA, "await(...)");
            return (String) objA;
        } catch (ExecutionException e10) {
            Exception excJ = abstractC2263iP.j();
            if (excJ == null) {
                throw e10;
            }
            throw excJ;
        }
    }

    private final void p(String str) {
        if (this.f25578j != null) {
            return;
        }
        k kVarA = new k.b().d(str).c(this.f25576h).b(this.f25577i).e(this.f25575g).a();
        q.f(kVarA, "build(...)");
        this.f25578j = R6.e.r(this.f25574f.g(), kVarA, "ONESIGNAL_SDK_FCM_APP_NAME");
    }

    @Override // com.onesignal.notifications.internal.registration.impl.f
    public String h() {
        return "FCM";
    }

    @Override // com.onesignal.notifications.internal.registration.impl.f
    public Object i(String str, Ab.d dVar) {
        p(str);
        return o();
    }
}
