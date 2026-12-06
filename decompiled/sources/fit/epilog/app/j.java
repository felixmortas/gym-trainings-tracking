package fit.epilog.app;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements ReactPackage {
    @Override // com.facebook.react.ReactPackage
    public List createNativeModules(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        return AbstractC2399p.e(new EpilogMonotonicClockModule(reactContext));
    }

    @Override // com.facebook.react.ReactPackage
    public List createViewManagers(ReactApplicationContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        return AbstractC2399p.k();
    }
}
