package p010a9;

import U7.c;
import U7.f;
import com.facebook.react.uimanager.ViewProps;
import com.onesignal.common.modeling.g;
import io.sentry.SentryLockReason;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f10319e;

    public q() {
        super("update-subscription");
        this.f10319e = c.ALTER;
    }

    private final void a1(String str) {
        g.T0(this, SentryLockReason.JsonKeys.ADDRESS, str, null, false, 12, null);
    }

    private final void b1(String str) {
        g.T0(this, "appId", str, null, false, 12, null);
    }

    private final void c1(boolean z10) {
        g.u0(this, ViewProps.ENABLED, z10, null, false, 12, null);
    }

    private final void d1(String str) {
        g.T0(this, "onesignalId", str, null, false, 12, null);
    }

    private final void e1(com.onesignal.user.internal.subscriptions.f fVar) {
        C0("status", fVar != null ? fVar.toString() : null, "NORMAL", false);
    }

    private final void f1(String str) {
        g.T0(this, "subscriptionId", str, null, false, 12, null);
    }

    private final void g1(com.onesignal.user.internal.subscriptions.g gVar) {
        C0("type", gVar != null ? gVar.toString() : null, "NORMAL", false);
    }

    @Override // U7.f
    public void Z0(Map map) {
        kotlin.jvm.internal.q.g(map, "map");
        if (map.containsKey(getOnesignalId())) {
            Object obj = map.get(getOnesignalId());
            kotlin.jvm.internal.q.d(obj);
            d1((String) obj);
        }
        if (map.containsKey(getSubscriptionId())) {
            Object obj2 = map.get(getSubscriptionId());
            kotlin.jvm.internal.q.d(obj2);
            f1((String) obj2);
        }
    }

    public final String getAddress() {
        return g.k0(this, SentryLockReason.JsonKeys.ADDRESS, null, 2, null);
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

    public final boolean getEnabled() {
        return g.y(this, ViewProps.ENABLED, null, 2, null);
    }

    @Override // U7.f
    public c getGroupComparisonType() {
        return this.f10319e;
    }

    @Override // U7.f
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Subscription." + getSubscriptionId();
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    public final com.onesignal.user.internal.subscriptions.f getStatus() {
        Enum enumValueOf = null;
        Object objT = g.T(this, "status", null, 2, null);
        if (objT != null) {
            if (objT instanceof com.onesignal.user.internal.subscriptions.f) {
                enumValueOf = (Enum) objT;
            } else {
                enumValueOf = objT instanceof String ? com.onesignal.user.internal.subscriptions.f.valueOf((String) objT) : (com.onesignal.user.internal.subscriptions.f) objT;
            }
        }
        if (enumValueOf != null) {
            return (com.onesignal.user.internal.subscriptions.f) enumValueOf;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionStatus");
    }

    public final String getSubscriptionId() {
        return g.k0(this, "subscriptionId", null, 2, null);
    }

    public final com.onesignal.user.internal.subscriptions.g getType() {
        Enum enumValueOf = null;
        Object objT = g.T(this, "type", null, 2, null);
        if (objT != null) {
            if (objT instanceof com.onesignal.user.internal.subscriptions.g) {
                enumValueOf = (Enum) objT;
            } else {
                enumValueOf = objT instanceof String ? com.onesignal.user.internal.subscriptions.g.valueOf((String) objT) : (com.onesignal.user.internal.subscriptions.g) objT;
            }
        }
        if (enumValueOf != null) {
            return (com.onesignal.user.internal.subscriptions.g) enumValueOf;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.onesignal.user.internal.subscriptions.SubscriptionType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public q(String appId, String onesignalId, String str, String subscriptionId, com.onesignal.user.internal.subscriptions.g type, boolean z10, String address, com.onesignal.user.internal.subscriptions.f status) {
        this();
        kotlin.jvm.internal.q.g(appId, "appId");
        kotlin.jvm.internal.q.g(onesignalId, "onesignalId");
        kotlin.jvm.internal.q.g(subscriptionId, "subscriptionId");
        kotlin.jvm.internal.q.g(type, "type");
        kotlin.jvm.internal.q.g(address, "address");
        kotlin.jvm.internal.q.g(status, "status");
        b1(appId);
        d1(onesignalId);
        X0(str);
        f1(subscriptionId);
        g1(type);
        c1(z10);
        a1(address);
        e1(status);
    }
}
