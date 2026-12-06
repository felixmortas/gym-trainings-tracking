package com.facebook.react.uimanager.style;

import android.content.Context;
import com.facebook.react.modules.i18nmanager.I18nUtil;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class BorderColors {
    private final Integer[] edgeColors;

    private /* synthetic */ BorderColors(Integer[] numArr) {
        this.edgeColors = numArr;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ BorderColors m31boximpl(Integer[] numArr) {
        return new BorderColors(numArr);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static Integer[] m32constructorimpl(Integer[] edgeColors) {
        q.g(edgeColors, "edgeColors");
        return edgeColors;
    }

    /* JADX INFO: renamed from: constructor-impl$default, reason: not valid java name */
    public static /* synthetic */ Integer[] m33constructorimpl$default(Integer[] numArr, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            numArr = new Integer[LogicalEdge.values().length];
        }
        return m32constructorimpl(numArr);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m34equalsimpl(Integer[] numArr, Object obj) {
        return (obj instanceof BorderColors) && q.b(numArr, ((BorderColors) obj).m39unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m35equalsimpl0(Integer[] numArr, Integer[] numArr2) {
        return q.b(numArr, numArr2);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m36hashCodeimpl(Integer[] numArr) {
        return Arrays.hashCode(numArr);
    }

    /* JADX INFO: renamed from: resolve-impl, reason: not valid java name */
    public static final ColorEdges m37resolveimpl(Integer[] numArr, int i10, Context context) {
        q.g(context, "context");
        int iIntValue = -16777216;
        if (i10 == 0) {
            Integer num = numArr[LogicalEdge.START.ordinal()];
            int iIntValue2 = (num == null && (num = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num.intValue();
            Integer num2 = numArr[LogicalEdge.BLOCK_START.ordinal()];
            int iIntValue3 = (num2 == null && (num2 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num2 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num2 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num2 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num2.intValue();
            Integer num3 = numArr[LogicalEdge.END.ordinal()];
            int iIntValue4 = (num3 == null && (num3 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num3 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num3 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num3.intValue();
            Integer num4 = numArr[LogicalEdge.BLOCK_END.ordinal()];
            if (num4 == null && (num4 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num4 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num4 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                Integer num5 = numArr[LogicalEdge.ALL.ordinal()];
                if (num5 != null) {
                    iIntValue = num5.intValue();
                }
            } else {
                iIntValue = num4.intValue();
            }
            return new ColorEdges(iIntValue2, iIntValue3, iIntValue4, iIntValue);
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Expected resolved layout direction");
        }
        if (I18nUtil.Companion.getInstance().doLeftAndRightSwapInRTL(context)) {
            Integer num6 = numArr[LogicalEdge.END.ordinal()];
            int iIntValue5 = (num6 == null && (num6 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num6 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num6 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num6.intValue();
            Integer num7 = numArr[LogicalEdge.BLOCK_START.ordinal()];
            int iIntValue6 = (num7 == null && (num7 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num7 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num7 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num7 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num7.intValue();
            Integer num8 = numArr[LogicalEdge.START.ordinal()];
            int iIntValue7 = (num8 == null && (num8 = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num8 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num8 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num8.intValue();
            Integer num9 = numArr[LogicalEdge.BLOCK_END.ordinal()];
            if (num9 == null && (num9 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num9 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num9 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
                Integer num10 = numArr[LogicalEdge.ALL.ordinal()];
                if (num10 != null) {
                    iIntValue = num10.intValue();
                }
            } else {
                iIntValue = num9.intValue();
            }
            return new ColorEdges(iIntValue5, iIntValue6, iIntValue7, iIntValue);
        }
        Integer num11 = numArr[LogicalEdge.END.ordinal()];
        int iIntValue8 = (num11 == null && (num11 = numArr[LogicalEdge.LEFT.ordinal()]) == null && (num11 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num11 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num11.intValue();
        Integer num12 = numArr[LogicalEdge.BLOCK_START.ordinal()];
        int iIntValue9 = (num12 == null && (num12 = numArr[LogicalEdge.TOP.ordinal()]) == null && (num12 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num12 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null && (num12 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num12.intValue();
        Integer num13 = numArr[LogicalEdge.START.ordinal()];
        int iIntValue10 = (num13 == null && (num13 = numArr[LogicalEdge.RIGHT.ordinal()]) == null && (num13 = numArr[LogicalEdge.HORIZONTAL.ordinal()]) == null && (num13 = numArr[LogicalEdge.ALL.ordinal()]) == null) ? -16777216 : num13.intValue();
        Integer num14 = numArr[LogicalEdge.BLOCK_END.ordinal()];
        if (num14 == null && (num14 = numArr[LogicalEdge.BOTTOM.ordinal()]) == null && (num14 = numArr[LogicalEdge.BLOCK.ordinal()]) == null && (num14 = numArr[LogicalEdge.VERTICAL.ordinal()]) == null) {
            Integer num15 = numArr[LogicalEdge.ALL.ordinal()];
            if (num15 != null) {
                iIntValue = num15.intValue();
            }
        } else {
            iIntValue = num14.intValue();
        }
        return new ColorEdges(iIntValue8, iIntValue9, iIntValue10, iIntValue);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m38toStringimpl(Integer[] numArr) {
        return "BorderColors(edgeColors=" + Arrays.toString(numArr) + ")";
    }

    public boolean equals(Object obj) {
        return m34equalsimpl(this.edgeColors, obj);
    }

    public final Integer[] getEdgeColors() {
        return this.edgeColors;
    }

    public int hashCode() {
        return m36hashCodeimpl(this.edgeColors);
    }

    public String toString() {
        return m38toStringimpl(this.edgeColors);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Integer[] m39unboximpl() {
        return this.edgeColors;
    }
}
