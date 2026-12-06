package com.facebook.react.defaults;

import Rb.m;
import android.content.Context;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactNativeHost;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.runtime.JSCInstance;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.hermes.HermesInstance;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultReactHost {
    public static final DefaultReactHost INSTANCE = new DefaultReactHost();
    private static ReactHost reactHost;

    private DefaultReactHost() {
    }

    public static final ReactHost getDefaultReactHost(Context context, List<? extends ReactPackage> packageList, String jsMainModulePath, String jsBundleAssetPath, String str, boolean z10, boolean z11, List<? extends Function1> cxxReactPackageProviders) {
        q.g(context, "context");
        q.g(packageList, "packageList");
        q.g(jsMainModulePath, "jsMainModulePath");
        q.g(jsBundleAssetPath, "jsBundleAssetPath");
        q.g(cxxReactPackageProviders, "cxxReactPackageProviders");
        return getDefaultReactHost(context, packageList, jsMainModulePath, jsBundleAssetPath, str, z10, z11, cxxReactPackageProviders, new Function1() { // from class: com.facebook.react.defaults.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DefaultReactHost.getDefaultReactHost$lambda$0((Exception) obj);
            }
        });
    }

    public static /* synthetic */ ReactHost getDefaultReactHost$default(Context context, List list, String str, String str2, String str3, boolean z10, boolean z11, List list2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "index";
        }
        if ((i10 & 8) != 0) {
            str2 = "index";
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            z10 = true;
        }
        if ((i10 & 64) != 0) {
            z11 = ReactBuildConfig.DEBUG;
        }
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            list2 = AbstractC2399p.k();
        }
        return getDefaultReactHost(context, list, str, str2, str3, z10, z11, list2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H getDefaultReactHost$lambda$0(Exception it) throws Exception {
        q.g(it, "it");
        throw it;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final H getDefaultReactHost$lambda$1(Exception it) throws Exception {
        q.g(it, "it");
        throw it;
    }

    public static final ReactHost getDefaultReactHost(Context context, List<? extends ReactPackage> packageList, String jsMainModulePath, String jsBundleAssetPath, String str, boolean z10, boolean z11, List<? extends Function1> cxxReactPackageProviders, Function1 exceptionHandler) {
        JSBundleLoader jSBundleLoaderCreateAssetLoader;
        q.g(context, "context");
        q.g(packageList, "packageList");
        q.g(jsMainModulePath, "jsMainModulePath");
        q.g(jsBundleAssetPath, "jsBundleAssetPath");
        q.g(cxxReactPackageProviders, "cxxReactPackageProviders");
        q.g(exceptionHandler, "exceptionHandler");
        if (reactHost == null) {
            if (str != null) {
                if (m.I(str, "assets://", false, 2, null)) {
                    jSBundleLoaderCreateAssetLoader = JSBundleLoader.createAssetLoader(context, str, true);
                } else {
                    jSBundleLoaderCreateAssetLoader = JSBundleLoader.createFileLoader(str);
                }
            } else {
                jSBundleLoaderCreateAssetLoader = JSBundleLoader.createAssetLoader(context, "assets://" + jsBundleAssetPath, true);
            }
            JSBundleLoader jSBundleLoader = jSBundleLoaderCreateAssetLoader;
            JSRuntimeFactory hermesInstance = z10 ? new HermesInstance() : new JSCInstance();
            DefaultTurboModuleManagerDelegate.Builder builder = new DefaultTurboModuleManagerDelegate.Builder();
            Iterator<T> it = cxxReactPackageProviders.iterator();
            while (it.hasNext()) {
                builder.addCxxReactPackage((Function1) it.next());
            }
            q.d(jSBundleLoader);
            DefaultReactHostDelegate defaultReactHostDelegate = new DefaultReactHostDelegate(jsMainModulePath, jSBundleLoader, packageList, hermesInstance, null, null, exceptionHandler, builder, 48, null);
            ComponentFactory componentFactory = new ComponentFactory();
            DefaultComponentsRegistry.register(componentFactory);
            reactHost = new ReactHostImpl(context, defaultReactHostDelegate, componentFactory, true, z11);
        }
        ReactHost reactHost2 = reactHost;
        q.e(reactHost2, "null cannot be cast to non-null type com.facebook.react.ReactHost");
        return reactHost2;
    }

    public static /* synthetic */ ReactHost getDefaultReactHost$default(Context context, List list, String str, String str2, String str3, boolean z10, boolean z11, List list2, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str = "index";
        }
        if ((i10 & 8) != 0) {
            str2 = "index";
        }
        if ((i10 & 16) != 0) {
            str3 = null;
        }
        if ((i10 & 32) != 0) {
            z10 = true;
        }
        if ((i10 & 64) != 0) {
            z11 = ReactBuildConfig.DEBUG;
        }
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            list2 = AbstractC2399p.k();
        }
        if ((i10 & 256) != 0) {
            function1 = new Function1() { // from class: com.facebook.react.defaults.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return DefaultReactHost.getDefaultReactHost$lambda$1((Exception) obj2);
                }
            };
        }
        return getDefaultReactHost(context, list, str, str2, str3, z10, z11, list2, function1);
    }

    public static final ReactHost getDefaultReactHost(Context context, ReactNativeHost reactNativeHost) {
        q.g(context, "context");
        q.g(reactNativeHost, "reactNativeHost");
        if (reactNativeHost instanceof DefaultReactNativeHost) {
            return ((DefaultReactNativeHost) reactNativeHost).toReactHost$ReactAndroid_release(context);
        }
        throw new IllegalArgumentException("You can call getDefaultReactHost only with instances of DefaultReactNativeHost");
    }
}
