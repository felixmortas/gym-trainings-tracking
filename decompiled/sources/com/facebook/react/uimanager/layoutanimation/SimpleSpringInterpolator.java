package com.facebook.react.uimanager.layoutanimation;

import android.view.animation.Interpolator;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class SimpleSpringInterpolator implements Interpolator {
    public static final Companion Companion = new Companion(null);
    private static final float FACTOR = 0.5f;
    public static final String PARAM_SPRING_DAMPING = "springDamping";
    private final float _springDamping;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final float getSpringDamping(ReadableMap params) {
            q.g(params, "params");
            return params.getType(SimpleSpringInterpolator.PARAM_SPRING_DAMPING) == ReadableType.Number ? (float) params.getDouble(SimpleSpringInterpolator.PARAM_SPRING_DAMPING) : SimpleSpringInterpolator.FACTOR;
        }

        private Companion() {
        }
    }

    public SimpleSpringInterpolator() {
        this(0.0f, 1, null);
    }

    public static final float getSpringDamping(ReadableMap readableMap) {
        return Companion.getSpringDamping(readableMap);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        double dPow = Math.pow(2.0d, (-10) * f10);
        float f11 = this._springDamping;
        return (float) (((double) 1) + (dPow * Math.sin(((((double) (f10 - (f11 / 4))) * 3.141592653589793d) * ((double) 2)) / ((double) f11))));
    }

    public /* synthetic */ SimpleSpringInterpolator(float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? FACTOR : f10);
    }

    public SimpleSpringInterpolator(float f10) {
        this._springDamping = f10;
    }
}
