package fit.epilog.app;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint;
import com.facebook.react.modules.core.HeadlessJsTaskSupportModule;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: fit.epilog.app.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1995h implements ReactPackage {
    @Override // com.facebook.react.ReactPackage
    public List createNativeModules(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        List listC = AbstractC2399p.c();
        listC.add(new EpilogBackgroundSyncModule(reactContext));
        if (DefaultNewArchitectureEntryPoint.getBridgelessEnabled()) {
            listC.add(new HeadlessJsTaskSupportModule(reactContext));
        }
        return AbstractC2399p.a(listC);
    }

    @Override // com.facebook.react.ReactPackage
    public List createViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        return AbstractC2399p.k();
    }
}
