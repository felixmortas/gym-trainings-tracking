package U7;

import com.onesignal.common.modeling.g;
import java.util.Map;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f extends g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(String name) {
        super(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        q.g(name, "name");
        Y0(name);
    }

    private final void Y0(String str) {
        g.T0(this, "name", str, null, false, 12, null);
    }

    public final void X0(String str) {
        g.R0(this, "externalId", str, null, false, 12, null);
    }

    public void Z0(Map map) {
        q.g(map, "map");
    }

    public abstract String getApplyToRecordId();

    public abstract boolean getCanStartExecute();

    public abstract String getCreateComparisonKey();

    public final String getExternalId() {
        return g.i0(this, "externalId", null, 2, null);
    }

    public abstract c getGroupComparisonType();

    public abstract String getModifyComparisonKey();

    public final String getName() {
        return g.k0(this, "name", null, 2, null);
    }

    public boolean getRequiresJwt() {
        return true;
    }

    public String toString() {
        String string = V0().toString();
        q.f(string, "toString(...)");
        return string;
    }
}
