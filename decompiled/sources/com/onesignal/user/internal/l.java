package com.onesignal.user.internal;

import android.content.Context;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.onesignal.common.AndroidUtils;
import io.sentry.protocol.ViewHierarchyNode;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W7.a f26000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final U7.e f26001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final K7.c f26002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.common.c f26003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f26004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f26005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.e f26006g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final com.onesignal.core.internal.config.a f26007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.onesignal.common.g f26008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f26009j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f26010k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final AndroidUtils f26011l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Function0 f26012m;

    public l(W7.a preferencesService, U7.e operationRepo, K7.c services, com.onesignal.common.c idManager, com.onesignal.user.internal.identity.b identityModelStore, com.onesignal.user.internal.properties.b propertiesModelStore, com.onesignal.user.internal.subscriptions.e subscriptionModelStore, com.onesignal.core.internal.config.a configModel, com.onesignal.common.g oneSignalUtils, String str, String str2, AndroidUtils androidUtils, Function0 appContextProvider) {
        q.g(preferencesService, "preferencesService");
        q.g(operationRepo, "operationRepo");
        q.g(services, "services");
        q.g(idManager, "idManager");
        q.g(identityModelStore, "identityModelStore");
        q.g(propertiesModelStore, "propertiesModelStore");
        q.g(subscriptionModelStore, "subscriptionModelStore");
        q.g(configModel, "configModel");
        q.g(oneSignalUtils, "oneSignalUtils");
        q.g(androidUtils, "androidUtils");
        q.g(appContextProvider, "appContextProvider");
        this.f26000a = preferencesService;
        this.f26001b = operationRepo;
        this.f26002c = services;
        this.f26003d = idManager;
        this.f26004e = identityModelStore;
        this.f26005f = propertiesModelStore;
        this.f26006g = subscriptionModelStore;
        this.f26007h = configModel;
        this.f26008i = oneSignalUtils;
        this.f26009j = str;
        this.f26010k = str2;
        this.f26011l = androidUtils;
        this.f26012m = appContextProvider;
    }

    public static /* synthetic */ void b(l lVar, boolean z10, Function2 function2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            function2 = null;
        }
        lVar.a(z10, function2);
    }

    private final void c() {
        com.onesignal.debug.internal.logging.a.d("initWithContext: creating new device-scoped user", null, 2, null);
        b(this, false, null, 3, null);
        U7.e.a.a(this.f26001b, new p010a9.f(this.f26007h.getAppId(), ((com.onesignal.user.internal.identity.a) this.f26004e.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) this.f26004e.a()).getExternalId(), null, 8, null), false, 2, null);
    }

    private final void f(String str) {
        l lVar;
        String str2;
        boolean z10;
        com.onesignal.debug.internal.logging.a.d("initWithContext: creating user linked to subscription " + str, null, 2, null);
        String strC = W7.c.c(this.f26000a);
        if (strC != null) {
            lVar = this;
            str2 = str;
            lVar.d(str2, new JSONObject(strC), this.f26007h, this.f26006g, ((L7.f) this.f26002c.l(L7.f.class)).g());
            z10 = true;
        } else {
            lVar = this;
            str2 = str;
            z10 = false;
        }
        b(this, z10, null, 2, null);
        U7.e.a.a(lVar.f26001b, new p010a9.e(lVar.f26007h.getAppId(), ((com.onesignal.user.internal.identity.a) lVar.f26004e.a()).getOnesignalId(), ((com.onesignal.user.internal.identity.a) lVar.f26004e.a()).getExternalId(), str2), false, 2, null);
        W7.c.a(lVar.f26000a);
    }

    public final void a(boolean z10, Function2 function2) {
        Object next;
        String strA;
        String address;
        com.onesignal.user.internal.subscriptions.f status;
        com.onesignal.debug.internal.logging.a.d("createAndSwitchToNewUser()", null, 2, null);
        String strA2 = this.f26003d.a();
        com.onesignal.user.internal.identity.a aVar = new com.onesignal.user.internal.identity.a();
        aVar.d1(strA2);
        com.onesignal.user.internal.properties.a aVar2 = new com.onesignal.user.internal.properties.a();
        aVar2.f1(strA2);
        if (function2 != null) {
            function2.invoke(aVar, aVar2);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f26006g.j().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!q.b(((com.onesignal.user.internal.subscriptions.d) next).getId(), this.f26007h.getPushSubscriptionId()));
        com.onesignal.user.internal.subscriptions.d dVar = (com.onesignal.user.internal.subscriptions.d) next;
        com.onesignal.user.internal.subscriptions.d dVar2 = new com.onesignal.user.internal.subscriptions.d();
        if (dVar == null || (strA = dVar.getId()) == null) {
            strA = this.f26003d.a();
        }
        dVar2.v0(strA);
        dVar2.f1(com.onesignal.user.internal.subscriptions.g.PUSH);
        dVar2.c1(dVar != null ? dVar.getOptedIn() : true);
        if (dVar == null || (address = dVar.getAddress()) == null) {
            address = "";
        }
        dVar2.X0(address);
        if (dVar == null || (status = dVar.getStatus()) == null) {
            status = com.onesignal.user.internal.subscriptions.f.NO_PERMISSION;
        }
        dVar2.e1(status);
        dVar2.d1(this.f26008i.b());
        String str = this.f26010k;
        if (str == null) {
            str = "";
        }
        dVar2.a1(str);
        String str2 = this.f26009j;
        if (str2 == null) {
            str2 = "";
        }
        dVar2.Z0(str2);
        String strD = this.f26011l.d((Context) this.f26012m.invoke());
        dVar2.Y0(strD != null ? strD : "");
        this.f26007h.j1(dVar2.getId());
        arrayList.add(dVar2);
        this.f26006g.w("NO_PROPOGATE");
        com.onesignal.common.modeling.d.a.a(this.f26004e, aVar, null, 2, null);
        com.onesignal.common.modeling.d.a.a(this.f26005f, aVar2, null, 2, null);
        if (z10) {
            this.f26006g.p(arrayList, "NO_PROPOGATE");
        } else {
            com.onesignal.common.modeling.b.a.f(this.f26006g, arrayList, null, 2, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    public final boolean d(String legacyPlayerId, JSONObject legacyUserSyncJSON, com.onesignal.core.internal.config.a configModel, com.onesignal.user.internal.subscriptions.e subscriptionModelStore, Context appContext) {
        boolean z10;
        com.onesignal.user.internal.subscriptions.f fVarA;
        q.g(legacyPlayerId, "legacyPlayerId");
        q.g(legacyUserSyncJSON, "legacyUserSyncJSON");
        q.g(configModel, "configModel");
        q.g(subscriptionModelStore, "subscriptionModelStore");
        q.g(appContext, "appContext");
        Integer numJ = com.onesignal.common.d.j(legacyUserSyncJSON, "notification_types");
        com.onesignal.user.internal.subscriptions.d dVar = new com.onesignal.user.internal.subscriptions.d();
        dVar.v0(legacyPlayerId);
        dVar.f1(com.onesignal.user.internal.subscriptions.g.PUSH);
        int iB = com.onesignal.user.internal.subscriptions.f.NO_PERMISSION.b();
        if (numJ != null && numJ.intValue() == iB) {
            z10 = false;
        } else {
            int iB2 = com.onesignal.user.internal.subscriptions.f.UNSUBSCRIBE.b();
            if (numJ != null && numJ.intValue() == iB2) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        dVar.c1(z10);
        String strM = com.onesignal.common.d.m(legacyUserSyncJSON, ViewHierarchyNode.JsonKeys.IDENTIFIER);
        if (strM == null) {
            strM = "";
        }
        dVar.X0(strM);
        if (numJ != null) {
            fVarA = com.onesignal.user.internal.subscriptions.f.Companion.a(numJ.intValue());
            if (fVarA == null) {
                fVarA = com.onesignal.user.internal.subscriptions.f.SUBSCRIBED;
            }
        } else {
            fVarA = com.onesignal.user.internal.subscriptions.f.SUBSCRIBED;
        }
        dVar.e1(fVarA);
        dVar.d1(com.onesignal.common.g.f23679a.b());
        String str = this.f26010k;
        if (str == null) {
            str = "";
        }
        dVar.a1(str);
        String str2 = this.f26009j;
        if (str2 == null) {
            str2 = "";
        }
        dVar.Z0(str2);
        String strD = AndroidUtils.f23642a.d(appContext);
        dVar.Y0(strD != null ? strD : "");
        configModel.j1(legacyPlayerId);
        subscriptionModelStore.g(dVar, "NO_PROPOGATE");
        return true;
    }

    public final void e(boolean z10) {
        if (!z10 && com.onesignal.user.internal.identity.c.a(this.f26004e)) {
            com.onesignal.debug.internal.logging.a.d("initWithContext: using cached user " + ((com.onesignal.user.internal.identity.a) this.f26004e.a()).getOnesignalId(), null, 2, null);
            return;
        }
        String strB = W7.c.b(this.f26000a);
        if (strB == null) {
            c();
        } else {
            f(strB);
        }
    }

    public /* synthetic */ l(W7.a aVar, U7.e eVar, K7.c cVar, com.onesignal.common.c cVar2, com.onesignal.user.internal.identity.b bVar, com.onesignal.user.internal.properties.b bVar2, com.onesignal.user.internal.subscriptions.e eVar2, com.onesignal.core.internal.config.a aVar2, com.onesignal.common.g gVar, String str, String str2, AndroidUtils androidUtils, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar, eVar, cVar, (i10 & 8) != 0 ? com.onesignal.common.c.f23648a : cVar2, bVar, bVar2, eVar2, aVar2, (i10 & 256) != 0 ? com.onesignal.common.g.f23679a : gVar, (i10 & 512) != 0 ? null : str, (i10 & 1024) != 0 ? null : str2, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? AndroidUtils.f23642a : androidUtils, function0);
    }
}
