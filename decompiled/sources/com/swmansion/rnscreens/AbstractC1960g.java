package com.swmansion.rnscreens;

import android.view.ViewGroup;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;

/* JADX INFO: renamed from: com.swmansion.rnscreens.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1960g extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StateWrapper f26928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f26929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f26930c;

    public AbstractC1960g(ReactContext reactContext) {
        super(reactContext);
    }

    protected final void b(int i10, int i11, int i12) {
        c(i10, i11, i12);
    }

    public final void c(int i10, int i11, int i12) {
        float dIPFromPixel = PixelUtil.toDIPFromPixel(i10);
        float dIPFromPixel2 = PixelUtil.toDIPFromPixel(i11);
        float dIPFromPixel3 = PixelUtil.toDIPFromPixel(i12);
        if (Math.abs(this.f26929b - dIPFromPixel) >= 0.9f || Math.abs(this.f26930c - dIPFromPixel2) >= 0.9f) {
            this.f26929b = dIPFromPixel;
            this.f26930c = dIPFromPixel2;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", dIPFromPixel);
            writableNativeMap.putDouble("frameHeight", dIPFromPixel2);
            writableNativeMap.putDouble("contentOffsetX", 0.0d);
            writableNativeMap.putDouble("contentOffsetY", dIPFromPixel3);
            StateWrapper stateWrapper = this.f26928a;
            if (stateWrapper != null) {
                stateWrapper.updateState(writableNativeMap);
            }
        }
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f26928a = stateWrapper;
    }
}
