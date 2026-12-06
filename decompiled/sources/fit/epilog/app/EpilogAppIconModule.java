package fit.epilog.app;

import android.content.ComponentName;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogAppIconModule extends ReactContextBaseJavaModule {

    @Deprecated
    public static final String ALIAS_PREFIX = "MainActivity";
    private static final a Companion = new a(null);

    @Deprecated
    public static final String DEFAULT_ALIAS = "MainActivityDefault";

    @Deprecated
    public static final String PRIMARY_NAME = "primary";

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public static final class b implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return p345zb.a.a(Boolean.valueOf(((Number) ((p293vb.v) obj2).d()).intValue() == 1), Boolean.valueOf(((Number) ((p293vb.v) obj).d()).intValue() == 1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpilogAppIconModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
    }

    private final ComponentName component(String str) {
        return new ComponentName(getReactApplicationContext(), getReactApplicationContext().getPackageName() + "." + str);
    }

    private final List<String> launcherAliases() {
        PackageManager packageManager = getReactApplicationContext().getPackageManager();
        String packageName = getReactApplicationContext().getPackageName();
        ActivityInfo[] activityInfoArr = (Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(513)) : packageManager.getPackageInfo(packageName, 513)).activities;
        if (activityInfoArr == null) {
            activityInfoArr = new ActivityInfo[0];
        }
        ArrayList arrayList = new ArrayList();
        for (ActivityInfo activityInfo : activityInfoArr) {
            String name = activityInfo.name;
            kotlin.jvm.internal.q.f(name, "name");
            String strQ0 = Rb.m.q0(name, packageName + ".");
            if (!Rb.m.I(strQ0, ALIAS_PREFIX, false, 2, null)) {
                strQ0 = null;
            }
            if (strQ0 != null) {
                arrayList.add(strQ0);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!kotlin.jvm.internal.q.b((String) obj, ALIAS_PREFIX)) {
                arrayList2.add(obj);
            }
        }
        return AbstractC2399p.W(arrayList2);
    }

    @ReactMethod
    public final void getCurrent(Promise promise) {
        Object next;
        kotlin.jvm.internal.q.g(promise, "promise");
        PackageManager packageManager = getReactApplicationContext().getPackageManager();
        Iterator<T> it = launcherAliases().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (packageManager.getComponentEnabledSetting(component((String) next)) != 1);
        String str = (String) next;
        if (str == null || kotlin.jvm.internal.q.b(str, DEFAULT_ALIAS)) {
            str = PRIMARY_NAME;
        }
        promise.resolve(str);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "EpilogAppIcon";
    }

    @ReactMethod
    public final void isSupported(Promise promise) {
        kotlin.jvm.internal.q.g(promise, "promise");
        promise.resolve(Boolean.TRUE);
    }

    @ReactMethod
    public final void setAppIcon(String name, Promise promise) {
        kotlin.jvm.internal.q.g(name, "name");
        kotlin.jvm.internal.q.g(promise, "promise");
        try {
            PackageManager packageManager = getReactApplicationContext().getPackageManager();
            List<String> listLauncherAliases = launcherAliases();
            if (kotlin.jvm.internal.q.b(name, PRIMARY_NAME) || name.length() == 0) {
                name = DEFAULT_ALIAS;
            }
            if (!listLauncherAliases.contains(name)) {
                promise.resolve(Boolean.FALSE);
                return;
            }
            ArrayList<p293vb.v> arrayList = new ArrayList(AbstractC2399p.u(listLauncherAliases, 10));
            for (String str : listLauncherAliases) {
                arrayList.add(new p293vb.v(component(str), Integer.valueOf(kotlin.jvm.internal.q.b(str, name) ? 1 : 2), 1));
            }
            if (Build.VERSION.SDK_INT >= 33) {
                ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(arrayList, 10));
                for (p293vb.v vVar : arrayList) {
                    ComponentName componentName = (ComponentName) vVar.a();
                    int iIntValue = ((Number) vVar.b()).intValue();
                    int iIntValue2 = ((Number) vVar.c()).intValue();
                    AbstractC1993f.a();
                    arrayList2.add(AbstractC1992e.a(componentName, iIntValue, iIntValue2));
                }
                packageManager.setComponentEnabledSettings(arrayList2);
            } else {
                for (p293vb.v vVar2 : AbstractC2399p.y0(arrayList, new b())) {
                    packageManager.setComponentEnabledSetting((ComponentName) vVar2.a(), ((Number) vVar2.b()).intValue(), ((Number) vVar2.c()).intValue());
                }
            }
            promise.resolve(Boolean.TRUE);
        } catch (Exception e10) {
            promise.reject("app_icon_change_failed", e10);
        }
    }
}
