package mc;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.RingtoneManager;
import android.net.Uri;
import app.notifee.core.Logger;
import com.facebook.hermes.intl.Constants;
import com.google.common.util.concurrent.w;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile Map f32295a;

    public class a extends p103h4.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ w f32296a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f32297b;

        public a(w wVar, String str) {
            this.f32296a = wVar;
            this.f32297b = str;
        }

        @Override // F3.b
        public void onFailureImpl(F3.c cVar) {
            Logger.e("ResourceUtils", "Failed to load an image: " + this.f32297b, cVar.b());
            this.f32296a.D(null);
        }

        @Override // p103h4.b
        public void onNewResultImpl(Bitmap bitmap) {
            this.f32296a.D(bitmap);
        }
    }

    public static int a(String str, String str2) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        String strReplace = str.toLowerCase().replace("-", "_");
        String str3 = strReplace + "_" + str2;
        synchronized (s.class) {
            try {
                if (c().containsKey(str3)) {
                    return ((Integer) c().get(str3)).intValue();
                }
                Context context = f.f32281a;
                int identifier = context.getResources().getIdentifier(strReplace, str2, context.getPackageName());
                c().put(str3, Integer.valueOf(identifier));
                return identifier;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static com.google.common.util.concurrent.p b(String str) {
        Uri uriD;
        String string;
        w wVarH = w.H();
        if (str.contains("/")) {
            try {
                Uri uriD2 = Uri.parse(str);
                if (uriD2.getScheme() == null) {
                    uriD2 = d(str);
                }
                uriD = uriD2;
            } catch (Exception unused) {
                uriD = d(str);
            }
        } else {
            int iA = a(str, "mipmap");
            if (iA == 0) {
                iA = a(str, "drawable");
            }
            if (iA == 0) {
                string = null;
            } else {
                string = iA > 0 ? new Uri.Builder().scheme("res").path(String.valueOf(iA)).build().toString() : Uri.EMPTY.toString();
            }
            if (string == null) {
                wVarH.D(null);
                return wVarH;
            }
            try {
                uriD = Uri.parse(string);
                if (uriD.getScheme() == null) {
                    uriD = d(string);
                }
            } catch (Exception unused2) {
                uriD = d(string);
            }
        }
        com.facebook.imagepipeline.request.b bVarA = com.facebook.imagepipeline.request.c.x(uriD).a();
        if (!L3.d.c()) {
            Logger.w("ResourceUtils", "Fresco initializing natively by Notifee");
            L3.d.d(f.f32281a);
        }
        L3.d.a().k(bVarA, f.f32281a).c(new a(wVarH, str), p259t3.a.a());
        return wVarH;
    }

    public static Map c() {
        if (f32295a == null) {
            synchronized (s.class) {
                try {
                    if (f32295a == null) {
                        f32295a = new HashMap();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f32295a;
    }

    public static Uri d(String str) {
        int iA = a(str, "drawable");
        return iA > 0 ? new Uri.Builder().scheme("res").path(String.valueOf(iA)).build() : Uri.EMPTY;
    }

    public static Uri e(String str) {
        Context context = f.f32281a;
        if (str == null) {
            return null;
        }
        if (str.contains("://")) {
            return Uri.parse(str);
        }
        if (str.equalsIgnoreCase(Constants.COLLATION_DEFAULT)) {
            return RingtoneManager.getDefaultUri(2);
        }
        int iA = a(str, "raw");
        if (iA == 0 && str.contains(".")) {
            iA = a(str.substring(0, str.lastIndexOf(46)), "raw");
        }
        if (iA == 0) {
            return null;
        }
        return Uri.parse("android.resource://" + context.getPackageName() + "/raw/" + str);
    }
}
