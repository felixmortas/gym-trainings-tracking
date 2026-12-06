package p146k7;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import p036c7.c;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f30821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f30822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f30823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30824d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f30821a = contextA;
        this.f30822b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f30823c = cVar;
        this.f30824d = c();
    }

    private static Context a(Context context) {
        return androidx.core.content.c.b(context);
    }

    private boolean c() {
        return this.f30822b.contains("firebase_data_collection_default_enabled") ? this.f30822b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f30821a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f30821a.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public synchronized boolean b() {
        return this.f30824d;
    }
}
