package S5;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f7145a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f7146b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f7147c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f7148d;

    public static int a(Context context) {
        b(context);
        return f7148d;
    }

    private static void b(Context context) {
        synchronized (f7145a) {
            try {
                if (f7146b) {
                    return;
                }
                f7146b = true;
                try {
                    Bundle bundle = Z5.d.a(context).b(context.getPackageName(), CipherStorageKeystoreAesGcm.IV.TAG_LENGTH).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f7147c = bundle.getString("com.google.app.id");
                    f7148d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e10) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
