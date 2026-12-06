package B9;

import com.facebook.react.TurboReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.module.model.ReactModuleInfoProvider;
import com.sayem.keepawake.KCKeepAwake;
import com.sayem.keepawake.NativeKCKeepAwakeSpec;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b extends TurboReactPackage {
    public static /* synthetic */ Map a() {
        HashMap map = new HashMap();
        map.put(NativeKCKeepAwakeSpec.NAME, new ReactModuleInfo(NativeKCKeepAwakeSpec.NAME, NativeKCKeepAwakeSpec.NAME, false, false, false, false, true));
        return map;
    }

    @Override // com.facebook.react.BaseReactPackage, com.facebook.react.ReactPackage
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals(NativeKCKeepAwakeSpec.NAME)) {
            return new KCKeepAwake(reactApplicationContext);
        }
        return null;
    }

    @Override // com.facebook.react.BaseReactPackage
    public ReactModuleInfoProvider getReactModuleInfoProvider() {
        return new ReactModuleInfoProvider() { // from class: B9.a
            @Override // com.facebook.react.module.model.ReactModuleInfoProvider
            public final Map getReactModuleInfos() {
                return b.a();
            }
        };
    }
}
