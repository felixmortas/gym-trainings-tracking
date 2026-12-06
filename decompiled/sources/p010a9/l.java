package p010a9;

import U7.c;
import U7.f;
import com.onesignal.common.modeling.g;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class l extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f10314e;

    public l() {
        super("custom-event");
        this.f10314e = c.NONE;
    }

    private final void a1(String str) {
        g.T0(this, "appId", str, null, false, 12, null);
    }

    private final void d1(String str) {
        g.T0(this, "onesignalId", str, null, false, 12, null);
    }

    private final void e1(long j10) {
        g.B0(this, "timeStamp", j10, null, false, 12, null);
    }

    @Override // U7.f
    public void Z0(Map map) {
        q.g(map, "map");
        if (map.containsKey(getOnesignalId())) {
            Object obj = map.get(getOnesignalId());
            q.d(obj);
            d1((String) obj);
        }
    }

    public final void b1(String value) {
        q.g(value, "value");
        g.q0(this, "eventName", value, null, false, 12, null);
    }

    public final void c1(String str) {
        g.R0(this, "eventProperties", str, null, false, 12, null);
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
        return getAppId() + ".User." + getOnesignalId() + ".CustomEvent." + getEventName();
    }

    public final String getEventName() {
        return g.k0(this, "eventName", null, 2, null);
    }

    public final String getEventProperties() {
        return g.i0(this, "eventProperties", null, 2, null);
    }

    @Override // U7.f
    public c getGroupComparisonType() {
        return this.f10314e;
    }

    @Override // U7.f
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".CustomEvent." + getEventName();
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    public final long getTimeStamp() {
        return g.Q(this, "timeStamp", null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public l(String appId, String onesignalId, String str, long j10, String eventName, String str2) {
        this();
        q.g(appId, "appId");
        q.g(onesignalId, "onesignalId");
        q.g(eventName, "eventName");
        a1(appId);
        d1(onesignalId);
        X0(str);
        e1(j10);
        b1(eventName);
        c1(str2);
    }
}
