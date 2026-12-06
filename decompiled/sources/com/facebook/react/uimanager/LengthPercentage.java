package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.uimanager.style.CornerRadii;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class LengthPercentage {
    public static final Companion Companion = new Companion(null);
    private final LengthPercentageType type;
    private final float value;

    public static final class Companion {

        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final LengthPercentage setFromDynamic(Dynamic dynamic) {
            kotlin.jvm.internal.q.g(dynamic, "dynamic");
            int i10 = WhenMappings.$EnumSwitchMapping$0[dynamic.getType().ordinal()];
            if (i10 == 1) {
                double dAsDouble = dynamic.asDouble();
                if (dAsDouble >= 0.0d) {
                    return new LengthPercentage((float) dAsDouble, LengthPercentageType.POINT);
                }
                return null;
            }
            if (i10 != 2) {
                p298w3.a.I(ReactConstants.TAG, "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String strAsString = dynamic.asString();
            if (!Rb.m.w(strAsString, "%", false, 2, null)) {
                p298w3.a.I(ReactConstants.TAG, "Invalid string value: " + strAsString);
                return null;
            }
            try {
                String strSubstring = strAsString.substring(0, strAsString.length() - 1);
                kotlin.jvm.internal.q.f(strSubstring, "substring(...)");
                float f10 = Float.parseFloat(strSubstring);
                if (f10 >= 0.0f) {
                    return new LengthPercentage(f10, LengthPercentageType.PERCENT);
                }
                return null;
            } catch (NumberFormatException unused) {
                p298w3.a.I(ReactConstants.TAG, "Invalid percentage format: " + strAsString);
                return null;
            }
        }

        private Companion() {
        }
    }

    public LengthPercentage(float f10, LengthPercentageType type) {
        kotlin.jvm.internal.q.g(type, "type");
        this.value = f10;
        this.type = type;
    }

    private final float component1() {
        return this.value;
    }

    public static /* synthetic */ LengthPercentage copy$default(LengthPercentage lengthPercentage, float f10, LengthPercentageType lengthPercentageType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = lengthPercentage.value;
        }
        if ((i10 & 2) != 0) {
            lengthPercentageType = lengthPercentage.type;
        }
        return lengthPercentage.copy(f10, lengthPercentageType);
    }

    public static final LengthPercentage setFromDynamic(Dynamic dynamic) {
        return Companion.setFromDynamic(dynamic);
    }

    public final LengthPercentageType component2() {
        return this.type;
    }

    public final LengthPercentage copy(float f10, LengthPercentageType type) {
        kotlin.jvm.internal.q.g(type, "type");
        return new LengthPercentage(f10, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LengthPercentage)) {
            return false;
        }
        LengthPercentage lengthPercentage = (LengthPercentage) obj;
        return Float.compare(this.value, lengthPercentage.value) == 0 && this.type == lengthPercentage.type;
    }

    public final LengthPercentageType getType() {
        return this.type;
    }

    public int hashCode() {
        return (Float.hashCode(this.value) * 31) + this.type.hashCode();
    }

    public final CornerRadii resolve(float f10, float f11) {
        if (this.type != LengthPercentageType.PERCENT) {
            float f12 = this.value;
            return new CornerRadii(f12, f12);
        }
        float f13 = this.value;
        float f14 = 100;
        return new CornerRadii((f13 / f14) * f10, (f13 / f14) * f11);
    }

    public String toString() {
        return "LengthPercentage(value=" + this.value + ", type=" + this.type + ")";
    }

    public LengthPercentage() {
        this(0.0f, LengthPercentageType.POINT);
    }
}
