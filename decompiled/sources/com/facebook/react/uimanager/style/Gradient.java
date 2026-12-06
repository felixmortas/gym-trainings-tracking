package com.facebook.react.uimanager.style;

import Cb.a;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.q;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class Gradient {
    private final LinearGradient linearGradient;
    private final GradientType type;

    private enum GradientType {
        LINEAR_GRADIENT;

        private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GradientType.values().length];
            try {
                iArr[GradientType.LINEAR_GRADIENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Gradient(ReadableMap readableMap, Context context) {
        q.g(context, "context");
        if (readableMap == null) {
            throw new IllegalArgumentException("Gradient cannot be null");
        }
        String string = readableMap.getString("type");
        if (!q.b(string, "linearGradient")) {
            throw new IllegalArgumentException("Unsupported gradient type: " + string);
        }
        this.type = GradientType.LINEAR_GRADIENT;
        ReadableMap map = readableMap.getMap("direction");
        if (map == null) {
            throw new IllegalArgumentException("Gradient must have direction");
        }
        ReadableArray array = readableMap.getArray("colorStops");
        if (array == null) {
            throw new IllegalArgumentException("Invalid colorStops array");
        }
        int size = array.size();
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map2 = array.getMap(i10);
            if (map2 != null) {
                Integer color = map2.getType(ViewProps.COLOR) == ReadableType.Map ? ColorPropConverter.getColor(map2.getMap(ViewProps.COLOR), context) : Integer.valueOf(map2.getInt(ViewProps.COLOR));
                q.d(color);
                iArr[i10] = color.intValue();
                fArr[i10] = (float) map2.getDouble(ViewProps.POSITION);
            }
        }
        this.linearGradient = new LinearGradient(map, iArr, fArr);
    }

    public final Shader getShader(Rect bounds) {
        q.g(bounds, "bounds");
        if (WhenMappings.$EnumSwitchMapping$0[this.type.ordinal()] == 1) {
            return this.linearGradient.getShader(bounds.width(), bounds.height());
        }
        throw new o();
    }
}
