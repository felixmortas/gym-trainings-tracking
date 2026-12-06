package com.facebook.react.uimanager.style;

import android.content.Context;
import android.graphics.RectF;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class BorderInsets {
    private final Float[] edgeInsets = new Float[LogicalEdge.values().length];

    public final RectF resolve(int i10, Context context) {
        q.g(context, "context");
        if (i10 == 0) {
            Float f10 = this.edgeInsets[LogicalEdge.START.ordinal()];
            float fFloatValue = (f10 == null && (f10 = this.edgeInsets[LogicalEdge.LEFT.ordinal()]) == null && (f10 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f10 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f10.floatValue();
            Float f11 = this.edgeInsets[LogicalEdge.BLOCK_START.ordinal()];
            float fFloatValue2 = (f11 == null && (f11 = this.edgeInsets[LogicalEdge.TOP.ordinal()]) == null && (f11 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f11 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f11 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f11.floatValue();
            Float f12 = this.edgeInsets[LogicalEdge.END.ordinal()];
            float fFloatValue3 = (f12 == null && (f12 = this.edgeInsets[LogicalEdge.RIGHT.ordinal()]) == null && (f12 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f12 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f12.floatValue();
            Float f13 = this.edgeInsets[LogicalEdge.BLOCK_END.ordinal()];
            return new RectF(fFloatValue, fFloatValue2, fFloatValue3, (f13 == null && (f13 = this.edgeInsets[LogicalEdge.BOTTOM.ordinal()]) == null && (f13 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f13 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f13 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f13.floatValue());
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Expected resolved layout direction");
        }
        if (I18nUtil.Companion.getInstance().doLeftAndRightSwapInRTL(context)) {
            Float f14 = this.edgeInsets[LogicalEdge.END.ordinal()];
            float fFloatValue4 = (f14 == null && (f14 = this.edgeInsets[LogicalEdge.RIGHT.ordinal()]) == null && (f14 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f14 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f14.floatValue();
            Float f15 = this.edgeInsets[LogicalEdge.BLOCK_START.ordinal()];
            float fFloatValue5 = (f15 == null && (f15 = this.edgeInsets[LogicalEdge.TOP.ordinal()]) == null && (f15 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f15 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f15 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f15.floatValue();
            Float f16 = this.edgeInsets[LogicalEdge.START.ordinal()];
            float fFloatValue6 = (f16 == null && (f16 = this.edgeInsets[LogicalEdge.LEFT.ordinal()]) == null && (f16 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f16 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f16.floatValue();
            Float f17 = this.edgeInsets[LogicalEdge.BLOCK_END.ordinal()];
            return new RectF(fFloatValue4, fFloatValue5, fFloatValue6, (f17 == null && (f17 = this.edgeInsets[LogicalEdge.BOTTOM.ordinal()]) == null && (f17 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f17 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f17 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f17.floatValue());
        }
        Float f18 = this.edgeInsets[LogicalEdge.END.ordinal()];
        float fFloatValue7 = (f18 == null && (f18 = this.edgeInsets[LogicalEdge.LEFT.ordinal()]) == null && (f18 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f18 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f18.floatValue();
        Float f19 = this.edgeInsets[LogicalEdge.BLOCK_START.ordinal()];
        float fFloatValue8 = (f19 == null && (f19 = this.edgeInsets[LogicalEdge.TOP.ordinal()]) == null && (f19 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f19 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f19 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f19.floatValue();
        Float f20 = this.edgeInsets[LogicalEdge.START.ordinal()];
        float fFloatValue9 = (f20 == null && (f20 = this.edgeInsets[LogicalEdge.RIGHT.ordinal()]) == null && (f20 = this.edgeInsets[LogicalEdge.HORIZONTAL.ordinal()]) == null && (f20 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f20.floatValue();
        Float f21 = this.edgeInsets[LogicalEdge.BLOCK_END.ordinal()];
        return new RectF(fFloatValue7, fFloatValue8, fFloatValue9, (f21 == null && (f21 = this.edgeInsets[LogicalEdge.BOTTOM.ordinal()]) == null && (f21 = this.edgeInsets[LogicalEdge.BLOCK.ordinal()]) == null && (f21 = this.edgeInsets[LogicalEdge.VERTICAL.ordinal()]) == null && (f21 = this.edgeInsets[LogicalEdge.ALL.ordinal()]) == null) ? 0.0f : f21.floatValue());
    }

    public final void setBorderWidth(LogicalEdge edge, Float f10) {
        q.g(edge, "edge");
        this.edgeInsets[edge.ordinal()] = f10;
    }
}
