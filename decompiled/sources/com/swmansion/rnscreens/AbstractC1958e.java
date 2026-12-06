package com.swmansion.rnscreens;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: com.swmansion.rnscreens.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1958e extends ViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f26913f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private StateWrapper f26914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f26915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f26916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f26917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f26918e;

    /* JADX INFO: renamed from: com.swmansion.rnscreens.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public AbstractC1958e(Context context) {
        super(context);
    }

    public final void a(int i10, int i11, int i12, int i13) {
        b(i10, i11, i12, i13);
    }

    public final void b(int i10, int i11, int i12, int i13) {
        float dIPFromPixel = PixelUtil.toDIPFromPixel(i10);
        float dIPFromPixel2 = PixelUtil.toDIPFromPixel(i11);
        float dIPFromPixel3 = PixelUtil.toDIPFromPixel(i12);
        float dIPFromPixel4 = PixelUtil.toDIPFromPixel(i13);
        if (Math.abs(this.f26915b - dIPFromPixel) >= 0.9f || Math.abs(this.f26916c - dIPFromPixel2) >= 0.9f || Math.abs(this.f26917d - dIPFromPixel3) >= 0.9f || Math.abs(this.f26918e - dIPFromPixel4) >= 0.9f) {
            this.f26915b = dIPFromPixel;
            this.f26916c = dIPFromPixel2;
            this.f26917d = dIPFromPixel3;
            this.f26918e = dIPFromPixel4;
            WritableNativeMap writableNativeMap = new WritableNativeMap();
            writableNativeMap.putDouble("frameWidth", dIPFromPixel);
            writableNativeMap.putDouble("frameHeight", dIPFromPixel2);
            writableNativeMap.putDouble(ViewProps.PADDING_START, dIPFromPixel3);
            writableNativeMap.putDouble(ViewProps.PADDING_END, dIPFromPixel4);
            StateWrapper stateWrapper = this.f26914a;
            if (stateWrapper != null) {
                stateWrapper.updateState(writableNativeMap);
            }
        }
    }

    public final void setStateWrapper(StateWrapper stateWrapper) {
        this.f26914a = stateWrapper;
    }
}
