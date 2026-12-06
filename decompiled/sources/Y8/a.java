package Y8;

import com.onesignal.user.internal.identity.b;
import com.onesignal.user.internal.subscriptions.d;
import com.onesignal.user.internal.subscriptions.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.q;
import p010a9.f;
import p010a9.h;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements X8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f9845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f9846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f9847d;

    public a(b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, e _subscriptionsModelStore, com.onesignal.core.internal.config.b _configModelStore) {
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_subscriptionsModelStore, "_subscriptionsModelStore");
        q.g(_configModelStore, "_configModelStore");
        this.f9844a = _identityModelStore;
        this.f9845b = _propertiesModelStore;
        this.f9846c = _subscriptionsModelStore;
        this.f9847d = _configModelStore;
    }

    @Override // X8.a
    public List a(String appId, String onesignalId) {
        q.g(appId, "appId");
        q.g(onesignalId, "onesignalId");
        com.onesignal.user.internal.identity.a aVar = new com.onesignal.user.internal.identity.a();
        Object obj = null;
        aVar.n0(null, this.f9844a.a());
        new com.onesignal.user.internal.properties.a().n0(null, this.f9845b.a());
        ArrayList arrayList = new ArrayList();
        for (d dVar : this.f9846c.j()) {
            d dVar2 = new d();
            dVar2.n0(null, dVar);
            arrayList.add(dVar2);
        }
        if (!q.b(aVar.getOnesignalId(), onesignalId)) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new f(appId, onesignalId, aVar.getExternalId(), null, 8, null));
        for (Object obj2 : arrayList) {
            if (q.b(((d) obj2).getId(), ((com.onesignal.core.internal.config.a) this.f9847d.a()).getPushSubscriptionId())) {
                obj = obj2;
                break;
            }
        }
        d dVar3 = (d) obj;
        if (dVar3 != null) {
            arrayList2.add(new p010a9.a(appId, onesignalId, aVar.getExternalId(), dVar3.getId(), dVar3.getType(), dVar3.getOptedIn(), dVar3.getAddress(), dVar3.getStatus()));
        }
        arrayList2.add(new h(appId, onesignalId, aVar.getExternalId()));
        return arrayList2;
    }
}
