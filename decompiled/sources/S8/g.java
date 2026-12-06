package S8;

import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e dataRepository, X7.a timeProvider) {
        super(dataRepository, timeProvider);
        q.g(dataRepository, "dataRepository");
        q.g(timeProvider, "timeProvider");
    }

    @Override // S8.b
    public String b() {
        return "notification_id";
    }

    @Override // S8.b
    public R8.c c() {
        return R8.c.NOTIFICATION;
    }

    @Override // S8.b
    public void i() {
        e eVarO = o();
        R8.d dVarD = d();
        if (dVarD == null) {
            dVarD = R8.d.UNATTRIBUTED;
        }
        eVarO.b(dVarD);
        o().c(h());
    }

    @Override // S8.a
    public int n() {
        return o().l();
    }

    @Override // S8.a
    public int p() {
        return o().k();
    }

    @Override // S8.a
    public JSONArray q() {
        return o().i();
    }

    @Override // S8.a
    public JSONArray r(String str) {
        try {
            return q();
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.a.e("Generating Notification tracker getLastChannelObjects JSONObject ", e10);
            return new JSONArray();
        }
    }

    @Override // S8.a
    public void s() {
        R8.d dVarJ = o().j();
        if (dVarJ.f()) {
            j(k());
        } else if (dVarJ.c()) {
            f(o().d());
        }
        e(dVarJ);
        com.onesignal.debug.internal.logging.a.d("NotificationTracker.initInfluencedTypeFromCache: " + this, null, 2, null);
    }

    @Override // S8.a
    public void w(JSONArray channelObjects) {
        q.g(channelObjects, "channelObjects");
        o().q(channelObjects);
    }
}
