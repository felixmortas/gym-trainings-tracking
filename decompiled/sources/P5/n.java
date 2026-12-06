package P5;

import S5.AbstractC0905q;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Log;
import com.revenuecat.purchases.google.history.BillingConstants;

/* JADX INFO: loaded from: classes2.dex */
public class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static n f5767b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5768a;

    public n(Context context) {
        this.f5768a = context.getApplicationContext();
    }

    public static n a(Context context) {
        AbstractC0905q.l(context);
        synchronized (n.class) {
            try {
                if (f5767b == null) {
                    D.a(context);
                    f5767b = new n(context);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f5767b;
    }

    static final z c(PackageInfo packageInfo, z... zVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            A a10 = new A(packageInfo.signatures[0].toByteArray());
            for (int i10 = 0; i10 < zVarArr.length; i10++) {
                if (zVarArr[i10].equals(a10)) {
                    return zVarArr[i10];
                }
            }
        }
        return null;
    }

    public static final boolean d(PackageInfo packageInfo, boolean z10) {
        PackageInfo packageInfo2;
        if (!z10) {
            packageInfo2 = packageInfo;
        } else if (packageInfo != null) {
            if (BillingConstants.VENDING_PACKAGE.equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z10 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
            }
            packageInfo2 = packageInfo;
        } else {
            packageInfo2 = null;
        }
        if (packageInfo != null && packageInfo2.signatures != null) {
            if ((z10 ? c(packageInfo2, C.f5733a) : c(packageInfo2, C.f5733a[0])) != null) {
                return true;
            }
        }
        return false;
    }

    public boolean b(PackageInfo packageInfo) {
        if (packageInfo == null) {
            return false;
        }
        if (d(packageInfo, false)) {
            return true;
        }
        if (d(packageInfo, true)) {
            if (m.f(this.f5768a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
        }
        return false;
    }
}
