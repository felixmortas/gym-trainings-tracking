package D8;

import android.content.Context;
import android.net.Uri;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONObject f1618b;

    public h(Context context, JSONObject fcmPayload) {
        q.g(context, "context");
        q.g(fcmPayload, "fcmPayload");
        this.f1617a = context;
        this.f1618b = fcmPayload;
    }

    public final boolean a() {
        return g.f1616a.a(this.f1617a) && b() == null;
    }

    public final Uri b() {
        g gVar = g.f1616a;
        if (!gVar.a(this.f1617a) || gVar.b(this.f1617a)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(this.f1618b.optString("custom"));
        if (jSONObject.has("u")) {
            String strOptString = jSONObject.optString("u");
            if (!q.b(strOptString, "")) {
                q.d(strOptString);
                int length = strOptString.length() - 1;
                int i10 = 0;
                boolean z10 = false;
                while (i10 <= length) {
                    boolean z11 = q.i(strOptString.charAt(!z10 ? i10 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i10++;
                    } else {
                        z10 = true;
                    }
                }
                return Uri.parse(strOptString.subSequence(i10, length + 1).toString());
            }
        }
        return null;
    }
}
