package fit.epilog.app;

import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.List;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements ReactPackage {
    @Override // com.facebook.react.ReactPackage
    public List createNativeModules(ReactApplicationContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        return AbstractC2399p.n(new EpilogPrivatePhotosModule(context), new EpilogNetworkEnvironmentModule(context));
    }

    @Override // com.facebook.react.ReactPackage
    public List createViewManagers(ReactApplicationContext context) {
        kotlin.jvm.internal.q.g(context, "context");
        return AbstractC2399p.e(new EpilogPrivatePhotoViewManager());
    }
}
