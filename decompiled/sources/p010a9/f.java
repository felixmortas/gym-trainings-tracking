package p010a9;

import U7.c;
import com.onesignal.common.modeling.g;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends U7.f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f10308e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f10309f;

    public f() {
        super("login-user");
        this.f10308e = "";
        this.f10309f = c.CREATE;
    }

    private final void a1(String str) {
        g.T0(this, "appId", str, null, false, 12, null);
    }

    private final void c1(String str) {
        g.T0(this, "onesignalId", str, null, false, 12, null);
    }

    @Override // U7.f
    public void Z0(Map map) {
        q.g(map, "map");
        if (map.containsKey(getExistingOnesignalId())) {
            Object obj = map.get(getExistingOnesignalId());
            q.d(obj);
            b1((String) obj);
        }
    }

    public final void b1(String str) {
        g.R0(this, "existingOnesignalId", str, null, false, 12, null);
    }

    public final String getAppId() {
        return g.k0(this, "appId", null, 2, null);
    }

    @Override // U7.f
    public String getApplyToRecordId() {
        String existingOnesignalId = getExistingOnesignalId();
        return existingOnesignalId == null ? getOnesignalId() : existingOnesignalId;
    }

    @Override // U7.f
    public boolean getCanStartExecute() {
        if (getExistingOnesignalId() == null) {
            return true;
        }
        com.onesignal.common.c cVar = com.onesignal.common.c.f23648a;
        String existingOnesignalId = getExistingOnesignalId();
        q.d(existingOnesignalId);
        return !cVar.b(existingOnesignalId);
    }

    @Override // U7.f
    public String getCreateComparisonKey() {
        return getAppId() + ".User." + getOnesignalId();
    }

    public final String getExistingOnesignalId() {
        return g.i0(this, "existingOnesignalId", null, 2, null);
    }

    @Override // U7.f
    public c getGroupComparisonType() {
        return this.f10309f;
    }

    @Override // U7.f
    public String getModifyComparisonKey() {
        return this.f10308e;
    }

    public final String getOnesignalId() {
        return g.k0(this, "onesignalId", null, 2, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f(String appId, String onesignalId, String str, String str2) {
        this();
        q.g(appId, "appId");
        q.g(onesignalId, "onesignalId");
        a1(appId);
        c1(onesignalId);
        X0(str);
        b1(str2);
    }

    public /* synthetic */ f(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i10 & 8) != 0 ? null : str4);
    }
}
