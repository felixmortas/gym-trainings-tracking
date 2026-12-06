package S8;

import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e dataRepository, X7.a timeProvider) {
        super(dataRepository, timeProvider);
        q.g(dataRepository, "dataRepository");
        q.g(timeProvider, "timeProvider");
    }

    @Override // S8.b
    public String b() {
        return "iam_id";
    }

    @Override // S8.b
    public R8.c c() {
        return R8.c.IAM;
    }

    @Override // S8.b
    public void i() {
        R8.d dVarD = d();
        if (dVarD == null) {
            dVarD = R8.d.UNATTRIBUTED;
        }
        e eVarO = o();
        if (dVarD == R8.d.DIRECT) {
            dVarD = R8.d.INDIRECT;
        }
        eVarO.a(dVarD);
    }

    @Override // S8.a
    public int n() {
        return o().g();
    }

    @Override // S8.a
    public int p() {
        return o().f();
    }

    @Override // S8.a
    public JSONArray q() {
        return o().h();
    }

    @Override // S8.a
    public JSONArray r(String str) {
        try {
            JSONArray jSONArrayQ = q();
            try {
                JSONArray jSONArray = new JSONArray();
                int length = jSONArrayQ.length();
                for (int i10 = 0; i10 < length; i10++) {
                    if (!q.b(str, jSONArrayQ.getJSONObject(i10).getString(b()))) {
                        jSONArray.put(jSONArrayQ.getJSONObject(i10));
                    }
                }
                return jSONArray;
            } catch (JSONException e10) {
                com.onesignal.debug.internal.logging.a.e("Generating tracker lastChannelObjectReceived get JSONObject ", e10);
                return jSONArrayQ;
            }
        } catch (JSONException e11) {
            com.onesignal.debug.internal.logging.a.e("Generating IAM tracker getLastChannelObjects JSONObject ", e11);
            return new JSONArray();
        }
    }

    @Override // S8.a
    public void s() {
        R8.d dVarE = o().e();
        if (dVarE.f()) {
            j(k());
        }
        e(dVarE);
        com.onesignal.debug.internal.logging.a.d("InAppMessageTracker.initInfluencedTypeFromCache: " + this, null, 2, null);
    }

    @Override // S8.a
    public void w(JSONArray channelObjects) {
        q.g(channelObjects, "channelObjects");
        o().p(channelObjects);
    }
}
