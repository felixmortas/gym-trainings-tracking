package com.facebook.react.uimanager.style;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.Shader;
import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class BackgroundImageLayer {
    private final Gradient gradient;

    public BackgroundImageLayer(ReadableMap readableMap, Context context) {
        q.g(context, "context");
        Gradient gradient = null;
        if (readableMap != null) {
            try {
                gradient = new Gradient(readableMap, context);
            } catch (IllegalArgumentException unused) {
            }
        }
        this.gradient = gradient;
    }

    public final Shader getShader(Rect bounds) {
        q.g(bounds, "bounds");
        Gradient gradient = this.gradient;
        if (gradient != null) {
            return gradient.getShader(bounds);
        }
        return null;
    }
}
