package fit.epilog.app;

import V2.C1012p;
import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.facebook.M;
import com.facebook.react.PackageList;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.ReactPackage;
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint;
import com.facebook.react.defaults.DefaultReactHost;
import com.facebook.react.defaults.DefaultReactNativeHost;
import com.facebook.react.soloader.OpenSourceMergedSoMapping;
import com.facebook.soloader.SoLoader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class MainApplication extends Application implements ReactApplication {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactNativeHost f28145a = new a(this);

    public static final class a extends DefaultReactNativeHost {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f28146a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f28147b;

        a(MainApplication mainApplication) {
            super(mainApplication);
            this.f28146a = true;
            this.f28147b = true;
        }

        @Override // com.facebook.react.ReactNativeHost
        protected String getJSMainModuleName() {
            return "index";
        }

        @Override // com.facebook.react.ReactNativeHost
        protected List getPackages() {
            ArrayList<ReactPackage> packages = new PackageList(this).getPackages();
            packages.add(new C1994g());
            packages.add(new j());
            packages.add(new w());
            packages.add(new B());
            packages.add(new C1995h());
            kotlin.jvm.internal.q.f(packages, "apply(...)");
            return packages;
        }

        @Override // com.facebook.react.ReactNativeHost
        public boolean getUseDeveloperSupport() {
            return false;
        }

        @Override // com.facebook.react.defaults.DefaultReactNativeHost
        protected Boolean isHermesEnabled() {
            return Boolean.valueOf(this.f28147b);
        }

        @Override // com.facebook.react.defaults.DefaultReactNativeHost
        protected boolean isNewArchEnabled() {
            return this.f28146a;
        }
    }

    private final void a() {
        if (kotlin.jvm.internal.q.b(getPackageName(), BuildConfig.APPLICATION_ID)) {
            String string = getString(C.f28117a);
            kotlin.jvm.internal.q.f(string, "getString(...)");
            if (Rb.m.b0(string)) {
                return;
            }
            String string2 = getString(C.f28118b);
            kotlin.jvm.internal.q.f(string2, "getString(...)");
            if (Rb.m.b0(string2)) {
                return;
            }
            try {
                M.d0(true);
                M.c0(true);
                M.j();
                C1012p.f8694b.a(this);
            } catch (Exception e10) {
                Log.w("EpilogMeta", "Meta SDK start failed", e10);
            }
        }
    }

    @Override // com.facebook.react.ReactApplication
    public ReactHost getReactHost() {
        Context applicationContext = getApplicationContext();
        kotlin.jvm.internal.q.f(applicationContext, "getApplicationContext(...)");
        return DefaultReactHost.getDefaultReactHost(applicationContext, getReactNativeHost());
    }

    @Override // com.facebook.react.ReactApplication
    public ReactNativeHost getReactNativeHost() {
        return this.f28145a;
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        SoLoader.l(this, OpenSourceMergedSoMapping.INSTANCE);
        DefaultNewArchitectureEntryPoint.load$default(false, false, false, 7, null);
        a();
    }
}
