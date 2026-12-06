package p010a9;

import U7.c;
import U7.f;
import com.onesignal.common.modeling.g;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class m extends f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c f10315e;

    public m() {
        super("track-purchase");
        this.f10315e = c.ALTER;
    }

    private final void a1(BigDecimal bigDecimal) {
        g.s0(this, "amountSpent", bigDecimal, null, false, 12, null);
    }

    private final void b1(String str) {
        g.T0(this, "appId", str, null, false, 12, null);
    }

    private final void c1(String str) {
        g.T0(this, "onesignalId", str, null, false, 12, null);
    }

    private final void d1(List list) {
        g.z0(this, "purchases", list, null, false, 12, null);
    }

    private final void e1(boolean z10) {
        g.u0(this, "treatNewAsExisting", z10, null, false, 12, null);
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

    @Override // com.onesignal.common.modeling.g
    protected List a(String property, JSONArray jsonArray) throws JSONException {
        q.g(property, "property");
        q.g(jsonArray, "jsonArray");
        if (!q.b(property, "purchases")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int length = jsonArray.length();
        for (int i10 = 0; i10 < length; i10++) {
            g gVar = new g();
            JSONObject jSONObject = jsonArray.getJSONObject(i10);
            q.f(jSONObject, "getJSONObject(...)");
            gVar.m0(jSONObject);
            arrayList.add(gVar);
        }
        return arrayList;
    }

    public final BigDecimal getAmountSpent() {
        return g.j(this, "amountSpent", null, 2, null);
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
        return this.f10315e;
    }

    @Override // U7.f
    public String getModifyComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    public final List<g> getPurchases() {
        return g.O(this, "purchases", null, 2, null);
    }

    public final boolean getTreatNewAsExisting() {
        return g.y(this, "treatNewAsExisting", null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(String appId, String onesignalId, String str, boolean z10, BigDecimal amountSpent, List<g> purchases) {
        this();
        q.g(appId, "appId");
        q.g(onesignalId, "onesignalId");
        q.g(amountSpent, "amountSpent");
        q.g(purchases, "purchases");
        b1(appId);
        c1(onesignalId);
        X0(str);
        e1(z10);
        a1(amountSpent);
        d1(purchases);
    }
}
