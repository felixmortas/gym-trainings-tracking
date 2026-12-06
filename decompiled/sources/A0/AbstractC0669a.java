package A0;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: A0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0669a {
    public static byte[] a(byte[] bArr) {
        return p191o0.N.f33109a >= 27 ? bArr : p191o0.N.z0(c(p191o0.N.I(bArr)));
    }

    public static byte[] b(byte[] bArr) {
        if (p191o0.N.f33109a >= 27) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject(p191o0.N.I(bArr));
            StringBuilder sb2 = new StringBuilder("{\"keys\":[");
            JSONArray jSONArray = jSONObject.getJSONArray("keys");
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                if (i10 != 0) {
                    sb2.append(com.amazon.a.a.o.b.f.f17904a);
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                sb2.append("{\"k\":\"");
                sb2.append(d(jSONObject2.getString("k")));
                sb2.append("\",\"kid\":\"");
                sb2.append(d(jSONObject2.getString("kid")));
                sb2.append("\",\"kty\":\"");
                sb2.append(jSONObject2.getString("kty"));
                sb2.append("\"}");
            }
            sb2.append("]}");
            return p191o0.N.z0(sb2.toString());
        } catch (JSONException e10) {
            p191o0.q.d("ClearKeyUtil", "Failed to adjust response data: " + p191o0.N.I(bArr), e10);
            return bArr;
        }
    }

    private static String c(String str) {
        return str.replace('+', '-').replace('/', '_');
    }

    private static String d(String str) {
        return str.replace('-', '+').replace('_', '/');
    }
}
