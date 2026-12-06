package p286v4;

import Rb.m;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.util.HashSet;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2399p;
import p306wb.U;

/* JADX INFO: renamed from: v4.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2313p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2313p f36636a = new C2313p();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashSet f36637b = U.f("8a3c4b262d721acd49a4bf97d5213199c86fa2b9", "cc2751449a350f668590264ed76692694a80308a", "a4b7452e2ed8f5f191058ca7bbfd26b0d3214bfc", "df6b721c8b4d3b6eb44c861d4415007e5a35fc95", "9b8f518b086098de3d77736f9458a3d2f6f95a37", "2438bce1ddb7bd026d5ff89f598b3b5e5bb824b3", "c56fb7d591ba6704df047fd98f535372fea00211");

    private C2313p() {
    }

    public static final boolean a(Context context, String packageName) {
        q.g(context, "context");
        q.g(packageName, "packageName");
        String brand = Build.BRAND;
        int i10 = context.getApplicationInfo().flags;
        q.f(brand, "brand");
        if (m.I(brand, "generic", false, 2, null) && (i10 & 2) != 0) {
            return true;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 64);
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr != null) {
                q.f(signatureArr, "packageInfo.signatures");
                if (signatureArr.length != 0) {
                    Signature[] signatureArr2 = packageInfo.signatures;
                    q.f(signatureArr2, "packageInfo.signatures");
                    for (Signature signature : signatureArr2) {
                        HashSet hashSet = f36637b;
                        byte[] byteArray = signature.toByteArray();
                        q.f(byteArray, "it.toByteArray()");
                        if (!AbstractC2399p.V(hashSet, Y.I0(byteArray))) {
                            return false;
                        }
                    }
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }
}
