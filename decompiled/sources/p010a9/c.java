package p010a9;

import U7.f;
import com.onesignal.common.modeling.g;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final U7.c f10304e;

    public c() {
        super("delete-subscription");
        this.f10304e = U7.c.NONE;
    }

    private final void a1(String str) {
        g.T0(this, "appId", str, null, false, 12, null);
    }

    private final void b1(String str) {
        g.T0(this, "onesignalId", str, null, false, 12, null);
    }

    private final void c1(String str) {
        g.T0(this, "subscriptionId", str, null, false, 12, null);
    }

    @Override // U7.f
    public void Z0(Map map) {
        q.g(map, "map");
        if (map.containsKey(getOnesignalId())) {
            Object obj = map.get(getOnesignalId());
            q.d(obj);
            b1((String) obj);
        }
        if (map.containsKey(getSubscriptionId())) {
            Object obj2 = map.get(getSubscriptionId());
            q.d(obj2);
            c1((String) obj2);
        }
    }

    public final String getAppId() {
        return g.k0(this, "appId", null, 2, null);
    }

    @Override // U7.f
    public String getApplyToRecordId() {
        return getSubscriptionId();
    }

    @Override // U7.f
    public boolean getCanStartExecute() {
        com.onesignal.common.c cVar = com.onesignal.common.c.f23648a;
        return (cVar.b(getOnesignalId()) || cVar.b(getSubscriptionId())) ? false : true;
    }

    @Override // U7.f
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    @Override // U7.f
    public U7.c getGroupComparisonType() {
        return this.f10304e;
    }

    @Override // U7.f
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Subscription." + getSubscriptionId();
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    public final String getSubscriptionId() {
        return g.k0(this, "subscriptionId", null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c(String appId, String onesignalId, String str, String subscriptionId) {
        this();
        q.g(appId, "appId");
        q.g(onesignalId, "onesignalId");
        q.g(subscriptionId, "subscriptionId");
        a1(appId);
        b1(onesignalId);
        X0(str);
        c1(subscriptionId);
    }
}
