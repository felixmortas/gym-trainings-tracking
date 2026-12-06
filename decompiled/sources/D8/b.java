package D8;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.onesignal.common.AndroidUtils;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1601a = new b();

    private b() {
    }

    private final Intent b(Uri uri) {
        if (uri == null) {
            return null;
        }
        return AndroidUtils.f23642a.w(uri);
    }

    public final a a(Context context, JSONObject fcmPayload) {
        q.g(context, "context");
        q.g(fcmPayload, "fcmPayload");
        h hVar = new h(context, fcmPayload);
        return new a(context, b(hVar.b()), hVar.a());
    }
}
