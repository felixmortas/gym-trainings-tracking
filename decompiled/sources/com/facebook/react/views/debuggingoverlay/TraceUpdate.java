package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class TraceUpdate {
    private final int color;
    private final int id;
    private final RectF rectangle;

    public TraceUpdate(int i10, RectF rectangle, int i11) {
        q.g(rectangle, "rectangle");
        this.id = i10;
        this.rectangle = rectangle;
        this.color = i11;
    }

    public final int getColor() {
        return this.color;
    }

    public final int getId() {
        return this.id;
    }

    public final RectF getRectangle() {
        return this.rectangle;
    }
}
