package p051d8;

import com.facebook.hermes.intl.Constants;
import io.sentry.ProfileChunk;
import io.sentry.protocol.App;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f27503a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f27504b = AbstractC2399p.n(ProfileChunk.PLATFORM_ANDROID, App.TYPE, "all");

    private a() {
    }

    public final String a(com.onesignal.inAppMessages.internal.a message, S7.a languageContext) {
        q.g(message, "message");
        q.g(languageContext, "languageContext");
        String strC = languageContext.c();
        for (String str : f27504b) {
            if (message.g().containsKey(str)) {
                Object obj = message.g().get(str);
                q.d(obj);
                Map map = (Map) obj;
                if (!map.containsKey(strC)) {
                    strC = Constants.COLLATION_DEFAULT;
                }
                return (String) map.get(strC);
            }
        }
        return null;
    }
}
