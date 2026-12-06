package com.facebook.react.uimanager.style;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class BoxShadow {
    public static final Companion Companion = new Companion(null);
    private final Float blurRadius;
    private final Integer color;
    private final Boolean inset;
    private final float offsetX;
    private final float offsetY;
    private final Float spreadDistance;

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
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final BoxShadow parse(ReadableMap readableMap, Context context) {
            Integer num;
            Integer numValueOf;
            q.g(context, "context");
            if (readableMap == null || !readableMap.hasKey("offsetX") || !readableMap.hasKey("offsetY")) {
                return null;
            }
            float f10 = (float) readableMap.getDouble("offsetX");
            float f11 = (float) readableMap.getDouble("offsetY");
            if (readableMap.hasKey(ViewProps.COLOR)) {
                ReadableType type = readableMap.getType(ViewProps.COLOR);
                int i10 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                if (i10 == 1) {
                    numValueOf = Integer.valueOf(readableMap.getInt(ViewProps.COLOR));
                } else {
                    if (i10 != 2) {
                        throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                    }
                    numValueOf = ColorPropConverter.getColor(readableMap.getMap(ViewProps.COLOR), context);
                }
                num = numValueOf;
            } else {
                num = null;
            }
            return new BoxShadow(f10, f11, num, readableMap.hasKey("blurRadius") ? Float.valueOf((float) readableMap.getDouble("blurRadius")) : null, readableMap.hasKey("spreadDistance") ? Float.valueOf((float) readableMap.getDouble("spreadDistance")) : null, readableMap.hasKey("inset") ? Boolean.valueOf(readableMap.getBoolean("inset")) : null);
        }

        private Companion() {
        }
    }

    public BoxShadow(float f10, float f11, Integer num, Float f12, Float f13, Boolean bool) {
        this.offsetX = f10;
        this.offsetY = f11;
        this.color = num;
        this.blurRadius = f12;
        this.spreadDistance = f13;
        this.inset = bool;
    }

    public static /* synthetic */ BoxShadow copy$default(BoxShadow boxShadow, float f10, float f11, Integer num, Float f12, Float f13, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = boxShadow.offsetX;
        }
        if ((i10 & 2) != 0) {
            f11 = boxShadow.offsetY;
        }
        if ((i10 & 4) != 0) {
            num = boxShadow.color;
        }
        if ((i10 & 8) != 0) {
            f12 = boxShadow.blurRadius;
        }
        if ((i10 & 16) != 0) {
            f13 = boxShadow.spreadDistance;
        }
        if ((i10 & 32) != 0) {
            bool = boxShadow.inset;
        }
        Float f14 = f13;
        Boolean bool2 = bool;
        return boxShadow.copy(f10, f11, num, f12, f14, bool2);
    }

    public static final BoxShadow parse(ReadableMap readableMap, Context context) {
        return Companion.parse(readableMap, context);
    }

    public final float component1() {
        return this.offsetX;
    }

    public final float component2() {
        return this.offsetY;
    }

    public final Integer component3() {
        return this.color;
    }

    public final Float component4() {
        return this.blurRadius;
    }

    public final Float component5() {
        return this.spreadDistance;
    }

    public final Boolean component6() {
        return this.inset;
    }

    public final BoxShadow copy(float f10, float f11, Integer num, Float f12, Float f13, Boolean bool) {
        return new BoxShadow(f10, f11, num, f12, f13, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BoxShadow)) {
            return false;
        }
        BoxShadow boxShadow = (BoxShadow) obj;
        return Float.compare(this.offsetX, boxShadow.offsetX) == 0 && Float.compare(this.offsetY, boxShadow.offsetY) == 0 && q.b(this.color, boxShadow.color) && q.b(this.blurRadius, boxShadow.blurRadius) && q.b(this.spreadDistance, boxShadow.spreadDistance) && q.b(this.inset, boxShadow.inset);
    }

    public final Float getBlurRadius() {
        return this.blurRadius;
    }

    public final Integer getColor() {
        return this.color;
    }

    public final Boolean getInset() {
        return this.inset;
    }

    public final float getOffsetX() {
        return this.offsetX;
    }

    public final float getOffsetY() {
        return this.offsetY;
    }

    public final Float getSpreadDistance() {
        return this.spreadDistance;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.offsetX) * 31) + Float.hashCode(this.offsetY)) * 31;
        Integer num = this.color;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f10 = this.blurRadius;
        int iHashCode3 = (iHashCode2 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.spreadDistance;
        int iHashCode4 = (iHashCode3 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Boolean bool = this.inset;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BoxShadow(offsetX=" + this.offsetX + ", offsetY=" + this.offsetY + ", color=" + this.color + ", blurRadius=" + this.blurRadius + ", spreadDistance=" + this.spreadDistance + ", inset=" + this.inset + ")";
    }

    public /* synthetic */ BoxShadow(float f10, float f11, Integer num, Float f12, Float f13, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, (i10 & 4) != 0 ? null : num, (i10 & 8) != 0 ? null : f12, (i10 & 16) != 0 ? null : f13, (i10 & 32) != 0 ? null : bool);
    }
}
