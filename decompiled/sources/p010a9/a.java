package p010a9;

import U7.c;
import U7.f;
import com.facebook.react.uimanager.ViewProps;
import com.onesignal.common.modeling.g;
import io.sentry.SentryLockReason;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f10302e;

    public a() {
        super("create-subscription");
        this.f10302e = c.ALTER;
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
        q.g(map, "map");
        String str = (String) map.get(getOnesignalId());
        if (str != null) {
            d1(str);
        }
        String str2 = (String) map.get(getSubscriptionId());
        if (str2 != null) {
            f1(str2);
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
        return getOnesignalId();
    }

    @Override // U7.f
    public boolean getCanStartExecute() {
        return !com.onesignal.common.c.f23648a.b(getOnesignalId());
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
        return this.f10302e;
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
    public a(String appId, String onesignalId, String str, String subscriptionId, com.onesignal.user.internal.subscriptions.g type, boolean z10, String address, com.onesignal.user.internal.subscriptions.f status) {
        this();
        q.g(appId, "appId");
        q.g(onesignalId, "onesignalId");
        q.g(subscriptionId, "subscriptionId");
        q.g(type, "type");
        q.g(address, "address");
        q.g(status, "status");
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
