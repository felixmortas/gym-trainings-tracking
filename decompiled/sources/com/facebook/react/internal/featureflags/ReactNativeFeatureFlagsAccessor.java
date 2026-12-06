package com.facebook.react.internal.featureflags;

/* JADX INFO: loaded from: classes.dex */
public interface ReactNativeFeatureFlagsAccessor extends ReactNativeFeatureFlagsProvider {
    String dangerouslyForceOverride(ReactNativeFeatureFlagsProvider reactNativeFeatureFlagsProvider);

    void dangerouslyReset();

    void override(ReactNativeFeatureFlagsProvider reactNativeFeatureFlagsProvider);
}
