package Z5;

import X5.j;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f10109a;

    public c(Context context) {
        this.f10109a = context;
    }

    public int a(String str, String str2) {
        return this.f10109a.getPackageManager().checkPermission(str, str2);
    }

    public ApplicationInfo b(String str, int i10) {
        return this.f10109a.getPackageManager().getApplicationInfo(str, i10);
    }

    public CharSequence c(String str) {
        Context context = this.f10109a;
        return context.getPackageManager().getApplicationLabel(context.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo d(String str, int i10) {
        return this.f10109a.getPackageManager().getPackageInfo(str, i10);
    }

    public final boolean e(int i10, String str) {
        if (j.d()) {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) this.f10109a.getSystemService("appops");
                if (appOpsManager == null) {
                    throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
                }
                appOpsManager.checkPackage(i10, str);
                return true;
            } catch (SecurityException unused) {
                return false;
            }
        }
        String[] packagesForUid = this.f10109a.getPackageManager().getPackagesForUid(i10);
        if (str != null && packagesForUid != null) {
            for (String str2 : packagesForUid) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
