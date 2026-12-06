package p010a9;

import U7.c;
import U7.f;
import com.onesignal.common.modeling.g;
import com.reactcommunity.rndatetimepicker.Common;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f10311e;

    public i() {
        super("set-alias");
        this.f10311e = c.ALTER;
    }

    private final void a1(String str) {
        g.T0(this, "appId", str, null, false, 12, null);
    }

    private final void b1(String str) {
        g.T0(this, Common.LABEL, str, null, false, 12, null);
    }

    private final void c1(String str) {
        g.T0(this, "onesignalId", str, null, false, 12, null);
    }

    private final void d1(String str) {
        g.T0(this, "value", str, null, false, 12, null);
    }

    @Override // U7.f
    public void Z0(Map map) {
        q.g(map, "map");
        if (map.containsKey(getOnesignalId())) {
            Object obj = map.get(getOnesignalId());
            q.d(obj);
            c1((String) obj);
        }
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
        return "";
    }

    @Override // U7.f
    public c getGroupComparisonType() {
        return this.f10311e;
    }

    public final String getLabel() {
        return g.k0(this, Common.LABEL, null, 2, null);
    }

    @Override // U7.f
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId() + ".Identity." + getLabel();
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    public final String getValue() {
        return g.k0(this, "value", null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public i(String appId, String onesignalId, String str, String label, String value) {
        this();
        q.g(appId, "appId");
        q.g(onesignalId, "onesignalId");
        q.g(label, "label");
        q.g(value, "value");
        a1(appId);
        c1(onesignalId);
        X0(str);
        b1(label);
        d1(value);
    }
}
