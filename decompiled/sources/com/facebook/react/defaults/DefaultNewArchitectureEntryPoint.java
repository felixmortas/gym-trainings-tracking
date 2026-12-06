package com.facebook.react.defaults;

import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlagsDefaults;
import p293vb.q;
import p293vb.w;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultNewArchitectureEntryPoint {
    public static final DefaultNewArchitectureEntryPoint INSTANCE = new DefaultNewArchitectureEntryPoint();
    private static boolean privateBridgelessEnabled;
    private static boolean privateConcurrentReactEnabled;
    private static boolean privateFabricEnabled;
    private static boolean privateTurboModulesEnabled;

    private DefaultNewArchitectureEntryPoint() {
    }

    public static final boolean getBridgelessEnabled() {
        return privateBridgelessEnabled;
    }

    public static /* synthetic */ void getBridgelessEnabled$annotations() {
    }

    public static final boolean getConcurrentReactEnabled() {
        return privateConcurrentReactEnabled;
    }

    public static /* synthetic */ void getConcurrentReactEnabled$annotations() {
    }

    public static final boolean getFabricEnabled() {
        return privateFabricEnabled;
    }

    public static /* synthetic */ void getFabricEnabled$annotations() {
    }

    public static final boolean getTurboModulesEnabled() {
        return privateTurboModulesEnabled;
    }

    public static /* synthetic */ void getTurboModulesEnabled$annotations() {
    }

    public static final void load() {
        load$default(false, false, false, 7, null);
    }

    public static /* synthetic */ void load$default(boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            z12 = true;
        }
        load(z10, z11, z12);
    }

    @VisibleForTesting
    public final q isConfigurationValid(boolean z10, boolean z11, boolean z12) {
        if (!z11 || z10) {
            return (!z12 || (z10 && z11)) ? w.a(Boolean.TRUE, "") : w.a(Boolean.FALSE, "bridgelessEnabled=true requires (turboModulesEnabled=true AND fabricEnabled=true) - Please update your DefaultNewArchitectureEntryPoint.load() parameters.");
        }
        return w.a(Boolean.FALSE, "fabricEnabled=true requires turboModulesEnabled=true (is now false) - Please update your DefaultNewArchitectureEntryPoint.load() parameters.");
    }

    public static final void load(boolean z10) {
        load$default(z10, false, false, 6, null);
    }

    public static final void load(boolean z10, boolean z11) {
        load$default(z10, z11, false, 4, null);
    }

    public static final void load(boolean z10, boolean z11, boolean z12) {
        q qVarIsConfigurationValid = INSTANCE.isConfigurationValid(z10, z11, z12);
        boolean zBooleanValue = ((Boolean) qVarIsConfigurationValid.a()).booleanValue();
        String str = (String) qVarIsConfigurationValid.b();
        if (zBooleanValue) {
            ReactNativeFeatureFlags.override(new ReactNativeNewArchitectureFeatureFlagsDefaults(z12, z11, z10) { // from class: com.facebook.react.defaults.DefaultNewArchitectureEntryPoint.load.1
                final /* synthetic */ boolean $bridgelessEnabled;
                final /* synthetic */ boolean $fabricEnabled;
                final /* synthetic */ boolean $turboModulesEnabled;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(z12);
                    this.$bridgelessEnabled = z12;
                    this.$fabricEnabled = z11;
                    this.$turboModulesEnabled = z10;
                }

                @Override // com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
                public boolean enableEventEmitterRetentionDuringGesturesOnAndroid() {
                    return this.$bridgelessEnabled || this.$fabricEnabled;
                }

                @Override // com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
                public boolean enableFabricRenderer() {
                    return this.$bridgelessEnabled || this.$fabricEnabled;
                }

                @Override // com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
                public boolean useFabricInterop() {
                    return this.$bridgelessEnabled || this.$fabricEnabled;
                }

                @Override // com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsDefaults, com.facebook.react.internal.featureflags.ReactNativeFeatureFlagsProvider
                public boolean useTurboModules() {
                    return this.$bridgelessEnabled || this.$turboModulesEnabled;
                }
            });
            privateFabricEnabled = z11;
            privateTurboModulesEnabled = z10;
            privateConcurrentReactEnabled = z11;
            privateBridgelessEnabled = z12;
            DefaultSoLoader.Companion.maybeLoadSoLibrary();
            return;
        }
        throw new IllegalStateException(str.toString());
    }
}
