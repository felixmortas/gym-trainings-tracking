package com.facebook.react.modules.fresco;

import L3.b;
import android.content.Context;
import com.facebook.imagepipeline.backends.okhttp3.a;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.common.ModuleDataCleaner;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import com.facebook.react.modules.network.OkHttpClientProvider;
import com.facebook.react.modules.network.OkHttpCompat;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.HashSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import nc.w;
import nc.z;
import p089g4.C2015t;
import p089g4.C2016u;
import p089g4.EnumC2010n;
import p130j4.d;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = FrescoModule.NAME, needsEagerInit = true)
public class FrescoModule extends ReactContextBaseJavaModule implements ModuleDataCleaner.Cleanable, LifecycleEventListener, TurboModule {
    public static final Companion Companion = new Companion(null);
    public static final String NAME = "FrescoModule";
    private static boolean hasBeenInitialized;
    private final boolean clearOnDestroy;
    private C2016u config;
    private C2015t pipeline;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C2016u getDefaultConfig(ReactContext reactContext) {
            return getDefaultConfigBuilder(reactContext).a();
        }

        public final C2016u.a getDefaultConfigBuilder(ReactContext context) {
            q.g(context, "context");
            HashSet hashSet = new HashSet();
            hashSet.add(new SystraceRequestListener());
            z zVarCreateClient = OkHttpClientProvider.createClient();
            d.a aVar = new d.a();
            if (ReactNativeFeatureFlags.loadVectorDrawablesOnImages()) {
                XmlFormat.INSTANCE.addDecodingCapability(aVar, context);
            }
            OkHttpCompat.getCookieJarContainer(zVarCreateClient).setCookieJar(new w(new ForwardingCookieHandler(context)));
            Context applicationContext = context.getApplicationContext();
            q.f(applicationContext, "getApplicationContext(...)");
            q.d(zVarCreateClient);
            return a.a(applicationContext, zVarCreateClient).S(new ReactOkHttpNetworkFetcher(zVarCreateClient)).R(aVar.d()).Q(EnumC2010n.AUTO).T(hashSet);
        }

        public final boolean hasBeenInitialized() {
            return FrescoModule.hasBeenInitialized;
        }

        private Companion() {
        }
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, false, null, 6, null);
    }

    public static final C2016u.a getDefaultConfigBuilder(ReactContext reactContext) {
        return Companion.getDefaultConfigBuilder(reactContext);
    }

    private final C2015t getImagePipeline() {
        if (this.pipeline == null) {
            this.pipeline = L3.d.a();
        }
        return this.pipeline;
    }

    public static final boolean hasBeenInitialized() {
        return Companion.hasBeenInitialized();
    }

    @Override // com.facebook.react.modules.common.ModuleDataCleaner.Cleanable
    public void clearSensitiveData() {
        C2015t imagePipeline = getImagePipeline();
        if (imagePipeline != null) {
            imagePipeline.c();
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        reactApplicationContext.addLifecycleEventListener(this);
        Companion companion = Companion;
        if (!companion.hasBeenInitialized()) {
            C2016u defaultConfig = this.config;
            if (defaultConfig == null) {
                q.d(reactApplicationContext);
                defaultConfig = companion.getDefaultConfig(reactApplicationContext);
            }
            b.a aVarE = b.e();
            q.f(aVarE, "newBuilder(...)");
            if (ReactNativeFeatureFlags.loadVectorDrawablesOnImages()) {
                aVarE.e(XmlFormat.INSTANCE.getDrawableFactory());
            }
            L3.d.e(reactApplicationContext.getApplicationContext(), defaultConfig, aVarE.f());
            hasBeenInitialized = true;
        } else if (this.config != null) {
            p298w3.a.I(ReactConstants.TAG, "Fresco has already been initialized with a different config. The new Fresco configuration will be ignored!");
        }
        this.config = null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        getReactApplicationContext().removeLifecycleEventListener(this);
        super.invalidate();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        C2015t imagePipeline;
        if (Companion.hasBeenInitialized() && this.clearOnDestroy && (imagePipeline = getImagePipeline()) != null) {
            imagePipeline.e();
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C2015t c2015t) {
        this(reactApplicationContext, c2015t, false, false, 12, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C2015t c2015t, boolean z10) {
        this(reactApplicationContext, c2015t, z10, false, 8, null);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z10) {
        this(reactApplicationContext, z10, null, 4, null);
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, boolean z10, C2016u c2016u, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, (i10 & 2) != 0 ? true : z10, (i10 & 4) != 0 ? null : c2016u);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, boolean z10, C2016u c2016u) {
        super(reactApplicationContext);
        this.clearOnDestroy = z10;
        this.config = c2016u;
    }

    public /* synthetic */ FrescoModule(ReactApplicationContext reactApplicationContext, C2015t c2015t, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(reactApplicationContext, c2015t, (i10 & 4) != 0 ? true : z10, (i10 & 8) != 0 ? false : z11);
    }

    public FrescoModule(ReactApplicationContext reactApplicationContext, C2015t c2015t, boolean z10, boolean z11) {
        this(reactApplicationContext, z10, null, 4, null);
        this.pipeline = c2015t;
        if (z11) {
            hasBeenInitialized = true;
        }
    }
}
