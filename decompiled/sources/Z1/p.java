package Z1;

import android.content.ComponentName;
import android.content.Context;
import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10013a = T1.k.i("PackageManagerHelper");

    public static void a(Context context, Class cls, boolean z10) {
        try {
            context.getPackageManager().setComponentEnabledSetting(new ComponentName(context, cls.getName()), z10 ? 1 : 2, 1);
            T1.k kVarE = T1.k.e();
            String str = f10013a;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls.getName());
            sb2.append(" ");
            sb2.append(z10 ? ViewProps.ENABLED : "disabled");
            kVarE.a(str, sb2.toString());
        } catch (Exception e10) {
            T1.k kVarE2 = T1.k.e();
            String str2 = f10013a;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(cls.getName());
            sb3.append("could not be ");
            sb3.append(z10 ? ViewProps.ENABLED : "disabled");
            kVarE2.b(str2, sb3.toString(), e10);
        }
    }
}
