package com.th3rdwave.safeareacontext;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import java.util.Map;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q {
    public static final Map a(a insets) {
        kotlin.jvm.internal.q.g(insets, "insets");
        return L.k(w.a("top", Float.valueOf(PixelUtil.toDIPFromPixel(insets.d()))), w.a(ViewProps.RIGHT, Float.valueOf(PixelUtil.toDIPFromPixel(insets.c()))), w.a(ViewProps.BOTTOM, Float.valueOf(PixelUtil.toDIPFromPixel(insets.a()))), w.a("left", Float.valueOf(PixelUtil.toDIPFromPixel(insets.b()))));
    }

    public static final WritableMap b(a insets) {
        kotlin.jvm.internal.q.g(insets, "insets");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("top", PixelUtil.toDIPFromPixel(insets.d()));
        writableMapCreateMap.putDouble(ViewProps.RIGHT, PixelUtil.toDIPFromPixel(insets.c()));
        writableMapCreateMap.putDouble(ViewProps.BOTTOM, PixelUtil.toDIPFromPixel(insets.a()));
        writableMapCreateMap.putDouble("left", PixelUtil.toDIPFromPixel(insets.b()));
        kotlin.jvm.internal.q.d(writableMapCreateMap);
        return writableMapCreateMap;
    }

    public static final Map c(c rect) {
        kotlin.jvm.internal.q.g(rect, "rect");
        return L.k(w.a("x", Float.valueOf(PixelUtil.toDIPFromPixel(rect.c()))), w.a("y", Float.valueOf(PixelUtil.toDIPFromPixel(rect.d()))), w.a("width", Float.valueOf(PixelUtil.toDIPFromPixel(rect.b()))), w.a("height", Float.valueOf(PixelUtil.toDIPFromPixel(rect.a()))));
    }

    public static final WritableMap d(c rect) {
        kotlin.jvm.internal.q.g(rect, "rect");
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("x", PixelUtil.toDIPFromPixel(rect.c()));
        writableMapCreateMap.putDouble("y", PixelUtil.toDIPFromPixel(rect.d()));
        writableMapCreateMap.putDouble("width", PixelUtil.toDIPFromPixel(rect.b()));
        writableMapCreateMap.putDouble("height", PixelUtil.toDIPFromPixel(rect.a()));
        kotlin.jvm.internal.q.d(writableMapCreateMap);
        return writableMapCreateMap;
    }
}
