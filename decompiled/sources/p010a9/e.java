package p010a9;

import U7.c;
import U7.f;
import com.onesignal.common.modeling.g;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f10306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f10307f;

    public e() {
        super("login-user-from-subscription");
        this.f10306e = c.NONE;
        this.f10307f = true;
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

    public final String getAppId() {
        return g.k0(this, "appId", null, 2, null);
    }

    @Override // U7.f
    public String getApplyToRecordId() {
        return getSubscriptionId();
    }

    @Override // U7.f
    public boolean getCanStartExecute() {
        return this.f10307f;
    }

    @Override // U7.f
    public String getCreateComparisonKey() {
        return getAppId() + ".Subscription." + getSubscriptionId() + ".Login";
    }

    @Override // U7.f
    public c getGroupComparisonType() {
        return this.f10306e;
    }

    @Override // U7.f
    public String getModifyComparisonKey() {
        return getAppId() + ".Subscription." + getSubscriptionId() + ".Login";
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    public final String getSubscriptionId() {
        return g.k0(this, "subscriptionId", null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public e(String appId, String onesignalId, String str, String subscriptionId) {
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
