package com.facebook.react.views.text;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.views.text.internal.span.ReactAbsoluteSizeSpan;
import com.facebook.react.views.text.internal.span.ReactTextPaintHolderSpan;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import com.facebook.react.views.text.internal.span.TextInlineViewPlaceholderSpan;
import com.facebook.yoga.g;
import com.facebook.yoga.p;
import com.facebook.yoga.q;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TextLayoutManager {
    public static final short AS_KEY_BASE_ATTRIBUTES = 4;
    public static final short AS_KEY_CACHE_ID = 3;
    public static final short AS_KEY_FRAGMENTS = 2;
    public static final short AS_KEY_HASH = 0;
    public static final short AS_KEY_STRING = 1;
    private static final boolean DEFAULT_ADJUST_FONT_SIZE_TO_FIT = false;
    private static final boolean DEFAULT_INCLUDE_FONT_PADDING = true;
    private static final boolean ENABLE_MEASURE_LOGGING;
    public static final short FR_KEY_HEIGHT = 4;
    public static final short FR_KEY_IS_ATTACHMENT = 2;
    public static final short FR_KEY_REACT_TAG = 1;
    public static final short FR_KEY_STRING = 0;
    public static final short FR_KEY_TEXT_ATTRIBUTES = 5;
    public static final short FR_KEY_WIDTH = 3;
    private static final String INLINE_VIEW_PLACEHOLDER = "0";
    public static final short PA_KEY_ADJUST_FONT_SIZE_TO_FIT = 3;
    public static final short PA_KEY_ELLIPSIZE_MODE = 1;
    public static final short PA_KEY_HYPHENATION_FREQUENCY = 5;
    public static final short PA_KEY_INCLUDE_FONT_PADDING = 4;
    public static final short PA_KEY_MAXIMUM_FONT_SIZE = 7;
    public static final short PA_KEY_MAX_NUMBER_OF_LINES = 0;
    public static final short PA_KEY_MINIMUM_FONT_SIZE = 6;
    public static final short PA_KEY_TEXT_BREAK_STRATEGY = 2;
    private static final String TAG;
    private static final ConcurrentHashMap<Integer, Spannable> sTagToSpannableCache;
    private static final ThreadLocal<TextPaint> sTextPaintInstance;

    static {
        ReactBuildConfig reactBuildConfig = ReactBuildConfig.INSTANCE;
        ENABLE_MEASURE_LOGGING = false;
        TAG = TextLayoutManager.class.getSimpleName();
        sTextPaintInstance = new ThreadLocal<TextPaint>() { // from class: com.facebook.react.views.text.TextLayoutManager.1
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.lang.ThreadLocal
            public TextPaint initialValue() {
                return new TextPaint(1);
            }
        };
        sTagToSpannableCache = new ConcurrentHashMap<>();
    }

    static void adjustSpannableFontToFit(Spannable spannable, float f10, p pVar, float f11, p pVar2, double d10, int i10, boolean z10, int i11, int i12, Layout.Alignment alignment, int i13, TextPaint textPaint) {
        Spannable spannable2 = spannable;
        TextPaint textPaint2 = textPaint;
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(spannable2, textPaint2);
        Layout layoutCreateLayout = createLayout(spannable2, metricsIsBoring, f10, pVar, z10, i11, i12, alignment, i13, textPaint2);
        int pixelFromDIP = (int) (Double.isNaN(d10) ? PixelUtil.toPixelFromDIP(4.0f) : d10);
        int i14 = 0;
        int iMax = pixelFromDIP;
        for (ReactAbsoluteSizeSpan reactAbsoluteSizeSpan : (ReactAbsoluteSizeSpan[]) spannable2.getSpans(0, spannable2.length(), ReactAbsoluteSizeSpan.class)) {
            iMax = Math.max(iMax, reactAbsoluteSizeSpan.getSize());
        }
        int i15 = iMax;
        while (i15 > pixelFromDIP) {
            if ((i10 == -1 || i10 == 0 || layoutCreateLayout.getLineCount() <= i10) && (pVar2 == p.UNDEFINED || layoutCreateLayout.getHeight() <= f11)) {
                return;
            }
            int iMax2 = i15 - Math.max(1, (int) PixelUtil.toPixelFromDIP(1.0f));
            float f12 = iMax2 / iMax;
            float f13 = pixelFromDIP;
            textPaint2.setTextSize(Math.max(textPaint2.getTextSize() * f12, f13));
            ReactAbsoluteSizeSpan[] reactAbsoluteSizeSpanArr = (ReactAbsoluteSizeSpan[]) spannable2.getSpans(i14, spannable2.length(), ReactAbsoluteSizeSpan.class);
            int length = reactAbsoluteSizeSpanArr.length;
            int i16 = i14;
            while (i16 < length) {
                ReactAbsoluteSizeSpan reactAbsoluteSizeSpan2 = reactAbsoluteSizeSpanArr[i16];
                spannable2.setSpan(new ReactAbsoluteSizeSpan((int) Math.max(reactAbsoluteSizeSpan2.getSize() * f12, f13)), spannable2.getSpanStart(reactAbsoluteSizeSpan2), spannable2.getSpanEnd(reactAbsoluteSizeSpan2), spannable2.getSpanFlags(reactAbsoluteSizeSpan2));
                spannable2.removeSpan(reactAbsoluteSizeSpan2);
                i16++;
                reactAbsoluteSizeSpanArr = reactAbsoluteSizeSpanArr;
                metricsIsBoring = metricsIsBoring;
            }
            Layout layoutCreateLayout2 = createLayout(spannable2, metricsIsBoring, f10, pVar, z10, i11, i12, alignment, i13, textPaint2);
            spannable2 = spannable;
            textPaint2 = textPaint;
            i15 = iMax2;
            layoutCreateLayout = layoutCreateLayout2;
            i14 = 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0088, code lost:
    
        r21.add(new com.facebook.react.views.text.internal.span.SetSpanOperation(r6, r8, new com.facebook.react.views.text.internal.span.ReactClickableSpan(r11)));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void buildSpannableFromFragments(android.content.Context r18, com.facebook.react.common.mapbuffer.MapBuffer r19, android.text.SpannableStringBuilder r20, java.util.List<com.facebook.react.views.text.internal.span.SetSpanOperation> r21) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.text.TextLayoutManager.buildSpannableFromFragments(android.content.Context, com.facebook.react.common.mapbuffer.MapBuffer, android.text.SpannableStringBuilder, java.util.List):void");
    }

    private static Layout createLayout(Spannable spannable, BoringLayout.Metrics metrics, float f10, p pVar, boolean z10, int i10, int i11, Layout.Alignment alignment, int i12, TextPaint textPaint) {
        int i13;
        int length = spannable.length();
        boolean z11 = pVar == p.UNDEFINED || f10 < 0.0f;
        float desiredWidth = metrics == null ? Layout.getDesiredWidth(spannable, textPaint) : Float.NaN;
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, length);
        if (metrics == null && (z11 || (!g.a(desiredWidth) && desiredWidth <= f10))) {
            if (pVar == p.EXACTLY) {
                desiredWidth = f10;
            }
            StaticLayout.Builder textDirection = StaticLayout.Builder.obtain(spannable, 0, length, textPaint, (int) Math.ceil(desiredWidth)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(zIsRtl ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            if (Build.VERSION.SDK_INT >= 28) {
                textDirection.setUseLineSpacingFromFallbacks(true);
            }
            return textDirection.build();
        }
        if (metrics == null || (!z11 && metrics.width > f10)) {
            StaticLayout.Builder textDirection2 = StaticLayout.Builder.obtain(spannable, 0, length, textPaint, (int) Math.ceil(f10)).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(i10).setHyphenationFrequency(i11).setTextDirection(zIsRtl ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
            int i14 = Build.VERSION.SDK_INT;
            if (i14 >= 26) {
                textDirection2.setJustificationMode(i12);
            }
            if (i14 >= 28) {
                textDirection2.setUseLineSpacingFromFallbacks(true);
            }
            return textDirection2.build();
        }
        int iCeil = metrics.width;
        if (pVar == p.EXACTLY) {
            iCeil = (int) Math.ceil(f10);
        }
        if (metrics.width < 0) {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("Text width is invalid: " + metrics.width));
            i13 = 0;
        } else {
            i13 = iCeil;
        }
        return BoringLayout.make(spannable, textPaint, i13, alignment, 1.0f, 0.0f, metrics, z10);
    }

    private static Spannable createSpannableFromAttributedString(Context context, MapBuffer mapBuffer, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList = new ArrayList();
        buildSpannableFromFragments(context, mapBuffer.getMapBuffer(2), spannableStringBuilder, arrayList);
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            ((SetSpanOperation) arrayList.get((arrayList.size() - i10) - 1)).execute(spannableStringBuilder, i10);
        }
        if (reactTextViewManagerCallback != null) {
            reactTextViewManagerCallback.onPostProcessSpannable(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    public static void deleteCachedSpannableForTag(int i10) {
        if (ENABLE_MEASURE_LOGGING) {
            p298w3.a.m(TAG, "Delete cached spannable for tag[" + i10 + "]");
        }
        sTagToSpannableCache.remove(Integer.valueOf(i10));
    }

    public static Spannable getOrCreateSpannableForText(Context context, MapBuffer mapBuffer, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        if (!mapBuffer.contains(3)) {
            return createSpannableFromAttributedString(context, mapBuffer, reactTextViewManagerCallback);
        }
        return sTagToSpannableCache.get(Integer.valueOf(mapBuffer.getInt(3)));
    }

    private static Layout.Alignment getTextAlignment(MapBuffer mapBuffer, Spannable spannable, String str) {
        boolean z10 = isRTL(mapBuffer) != TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        Layout.Alignment alignment = z10 ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        if (str == null) {
            return alignment;
        }
        if (str.equals("center")) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (str.equals(ViewProps.RIGHT)) {
            return z10 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        }
        return alignment;
    }

    private static String getTextAlignmentAttr(MapBuffer mapBuffer) {
        if (!mapBuffer.contains(2)) {
            return null;
        }
        MapBuffer mapBuffer2 = mapBuffer.getMapBuffer(2);
        if (mapBuffer2.getCount() != 0) {
            MapBuffer mapBuffer3 = mapBuffer2.getMapBuffer(0).getMapBuffer(5);
            if (mapBuffer3.contains(12)) {
                return mapBuffer3.getString(12);
            }
        }
        return null;
    }

    public static int getTextGravity(MapBuffer mapBuffer, Spannable spannable, int i10) {
        Layout.Alignment textAlignment = getTextAlignment(mapBuffer, spannable, getTextAlignmentAttr(mapBuffer));
        boolean zIsRtl = TextDirectionHeuristics.FIRSTSTRONG_LTR.isRtl(spannable, 0, spannable.length());
        if (textAlignment == Layout.Alignment.ALIGN_NORMAL) {
            return zIsRtl ? 5 : 3;
        }
        if (textAlignment == Layout.Alignment.ALIGN_OPPOSITE) {
            return zIsRtl ? 3 : 5;
        }
        if (textAlignment == Layout.Alignment.ALIGN_CENTER) {
            return 1;
        }
        return i10;
    }

    private static int getTextJustificationMode(String str) {
        if (Build.VERSION.SDK_INT < 26) {
            return -1;
        }
        return (str == null || !str.equals("justified")) ? 0 : 1;
    }

    public static boolean isRTL(MapBuffer mapBuffer) {
        if (!mapBuffer.contains(2)) {
            return false;
        }
        MapBuffer mapBuffer2 = mapBuffer.getMapBuffer(2);
        if (mapBuffer2.getCount() == 0) {
            return false;
        }
        MapBuffer mapBuffer3 = mapBuffer2.getMapBuffer(0).getMapBuffer(5);
        return mapBuffer3.contains(23) && TextAttributeProps.getLayoutDirection(mapBuffer3.getString(23)) == 1;
    }

    public static WritableArray measureLines(Context context, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f10, float f11) {
        Layout layoutCreateLayout = createLayout(context, mapBuffer, mapBuffer2, f10, f11, null);
        return FontMetricsUtil.getFontMetrics(layoutCreateLayout.getText(), layoutCreateLayout, (TextPaint) L.g.g(sTextPaintInstance.get()), context);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0130  */
    /* JADX WARN: Code duplicated, block: B:80:0x0133  */
    public static long measureText(Context context, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f10, p pVar, float f11, p pVar2, ReactTextViewManagerCallback reactTextViewManagerCallback, float[] fArr) {
        float fCeil;
        float lineBottom;
        boolean z10;
        char c10;
        float lineRight;
        char c11;
        float lineWidth;
        Layout layoutCreateLayout = createLayout(context, mapBuffer, mapBuffer2, f10, f11, reactTextViewManagerCallback);
        Spannable spannable = (Spannable) layoutCreateLayout.getText();
        if (spannable == null) {
            return 0L;
        }
        int i10 = 0;
        int i11 = -1;
        int i12 = mapBuffer2.contains(0) ? mapBuffer2.getInt(0) : -1;
        int lineCount = (i12 == -1 || i12 == 0) ? layoutCreateLayout.getLineCount() : Math.min(i12, layoutCreateLayout.getLineCount());
        char c12 = '\n';
        boolean z11 = true;
        if (pVar == p.EXACTLY) {
            fCeil = f10;
        } else {
            fCeil = 0.0f;
            for (int i13 = 0; i13 < lineCount; i13++) {
                boolean z12 = spannable.length() > 0 && spannable.charAt(layoutCreateLayout.getLineEnd(i13) - 1) == '\n';
                if (!z12 && i13 + 1 < layoutCreateLayout.getLineCount()) {
                    fCeil = f10;
                    break;
                }
                float lineMax = z12 ? layoutCreateLayout.getLineMax(i13) : layoutCreateLayout.getLineWidth(i13);
                if (lineMax > fCeil) {
                    fCeil = lineMax;
                }
            }
            if (pVar == p.AT_MOST && fCeil > f10) {
                fCeil = f10;
            }
        }
        if (Build.VERSION.SDK_INT > 29) {
            fCeil = (float) Math.ceil(fCeil);
        }
        if (pVar2 != p.EXACTLY) {
            lineBottom = layoutCreateLayout.getLineBottom(lineCount - 1);
            if (pVar2 == p.AT_MOST && lineBottom > f11) {
                lineBottom = f11;
            }
        } else {
            lineBottom = f11;
        }
        int i14 = 0;
        int i15 = 0;
        while (i14 < spannable.length()) {
            int iNextSpanTransition = spannable.nextSpanTransition(i14, spannable.length(), TextInlineViewPlaceholderSpan.class);
            TextInlineViewPlaceholderSpan[] textInlineViewPlaceholderSpanArr = (TextInlineViewPlaceholderSpan[]) spannable.getSpans(i14, iNextSpanTransition, TextInlineViewPlaceholderSpan.class);
            int length = textInlineViewPlaceholderSpanArr.length;
            int i16 = i10;
            while (i16 < length) {
                TextInlineViewPlaceholderSpan textInlineViewPlaceholderSpan = textInlineViewPlaceholderSpanArr[i16];
                int spanStart = spannable.getSpanStart(textInlineViewPlaceholderSpan);
                int lineForOffset = layoutCreateLayout.getLineForOffset(spanStart);
                if (layoutCreateLayout.getEllipsisCount(lineForOffset) <= 0 || spanStart < layoutCreateLayout.getLineStart(lineForOffset) + layoutCreateLayout.getEllipsisStart(lineForOffset) || spanStart >= layoutCreateLayout.getLineEnd(lineForOffset)) {
                    float width = textInlineViewPlaceholderSpan.getWidth();
                    float height = textInlineViewPlaceholderSpan.getHeight();
                    z10 = z11;
                    boolean zIsRtlCharAt = layoutCreateLayout.isRtlCharAt(spanStart);
                    boolean z13 = layoutCreateLayout.getParagraphDirection(lineForOffset) == i11 ? z10 : false;
                    if (spanStart == spannable.length() - 1) {
                        if (spannable.length() > 0) {
                            c11 = '\n';
                            if (spannable.charAt(layoutCreateLayout.getLineEnd(lineForOffset) - 1) == '\n') {
                                lineWidth = layoutCreateLayout.getLineMax(lineForOffset);
                            }
                            if (z13) {
                                lineRight = fCeil - lineWidth;
                            } else {
                                lineRight = layoutCreateLayout.getLineRight(lineForOffset) - width;
                            }
                            c10 = c11;
                        } else {
                            c11 = '\n';
                        }
                        lineWidth = layoutCreateLayout.getLineWidth(lineForOffset);
                        if (z13) {
                            lineRight = fCeil - lineWidth;
                        } else {
                            lineRight = layoutCreateLayout.getLineRight(lineForOffset) - width;
                        }
                        c10 = c11;
                    } else {
                        c10 = '\n';
                        float primaryHorizontal = z13 == zIsRtlCharAt ? layoutCreateLayout.getPrimaryHorizontal(spanStart) : layoutCreateLayout.getSecondaryHorizontal(spanStart);
                        float lineRight2 = (!z13 || zIsRtlCharAt) ? primaryHorizontal : fCeil - (layoutCreateLayout.getLineRight(lineForOffset) - primaryHorizontal);
                        lineRight = zIsRtlCharAt ? lineRight2 - width : lineRight2;
                    }
                    int i17 = i15 * 2;
                    fArr[i17] = PixelUtil.toDIPFromPixel(layoutCreateLayout.getLineBaseline(lineForOffset) - height);
                    fArr[i17 + 1] = PixelUtil.toDIPFromPixel(lineRight);
                    i15++;
                } else {
                    c10 = c12;
                    z10 = z11;
                }
                i16++;
                z11 = z10;
                c12 = c10;
                i10 = 0;
                i11 = -1;
            }
            i14 = iNextSpanTransition;
        }
        float dIPFromPixel = PixelUtil.toDIPFromPixel(fCeil);
        float dIPFromPixel2 = PixelUtil.toDIPFromPixel(lineBottom);
        if (ENABLE_MEASURE_LOGGING) {
            p298w3.a.m(TAG, "TextMeasure call ('" + ((Object) spannable) + "'): w: " + fCeil + " px - h: " + lineBottom + " px - w : " + dIPFromPixel + " sp - h: " + dIPFromPixel2 + " sp");
        }
        return q.a(dIPFromPixel, dIPFromPixel2);
    }

    public static void setCachedSpannableForTag(int i10, Spannable spannable) {
        if (ENABLE_MEASURE_LOGGING) {
            p298w3.a.m(TAG, "Set cached spannable for tag[" + i10 + "]: " + spannable.toString());
        }
        sTagToSpannableCache.put(Integer.valueOf(i10), spannable);
    }

    private static void updateTextPaint(TextPaint textPaint, TextAttributeProps textAttributeProps, Context context) {
        textPaint.reset();
        textPaint.setAntiAlias(true);
        if (textAttributeProps.getEffectiveFontSize() != -1) {
            textPaint.setTextSize(textAttributeProps.getEffectiveFontSize());
        }
        if (textAttributeProps.getFontStyle() == -1 && textAttributeProps.getFontWeight() == -1 && textAttributeProps.getFontFamily() == null) {
            textPaint.setTypeface(null);
            return;
        }
        Typeface typefaceApplyStyles = ReactTypefaceUtils.applyStyles(null, textAttributeProps.getFontStyle(), textAttributeProps.getFontWeight(), textAttributeProps.getFontFamily(), context.getAssets());
        textPaint.setTypeface(typefaceApplyStyles);
        if (textAttributeProps.getFontStyle() == -1 || textAttributeProps.getFontStyle() == typefaceApplyStyles.getStyle()) {
            return;
        }
        int fontStyle = textAttributeProps.getFontStyle() & (~typefaceApplyStyles.getStyle());
        textPaint.setFakeBoldText((fontStyle & 1) != 0);
        textPaint.setTextSkewX((fontStyle & 2) != 0 ? -0.25f : 0.0f);
    }

    private static Layout createLayout(Context context, MapBuffer mapBuffer, MapBuffer mapBuffer2, float f10, float f11, ReactTextViewManagerCallback reactTextViewManagerCallback) {
        TextPaint textPaint;
        Spannable spannable;
        boolean z10;
        Spannable orCreateSpannableForText = getOrCreateSpannableForText(context, mapBuffer, reactTextViewManagerCallback);
        if (mapBuffer.contains(3)) {
            textPaint = ((ReactTextPaintHolderSpan[]) orCreateSpannableForText.getSpans(0, 0, ReactTextPaintHolderSpan.class))[0].getTextPaint();
        } else {
            TextAttributeProps textAttributePropsFromMapBuffer = TextAttributeProps.fromMapBuffer(mapBuffer.getMapBuffer(4));
            TextPaint textPaint2 = (TextPaint) L.g.g(sTextPaintInstance.get());
            updateTextPaint(textPaint2, textAttributePropsFromMapBuffer, context);
            textPaint = textPaint2;
        }
        BoringLayout.Metrics metricsIsBoring = BoringLayout.isBoring(orCreateSpannableForText, textPaint);
        int textBreakStrategy = TextAttributeProps.getTextBreakStrategy(mapBuffer2.getString(2));
        boolean z11 = mapBuffer2.contains(4) ? mapBuffer2.getBoolean(4) : true;
        int hyphenationFrequency = TextAttributeProps.getHyphenationFrequency(mapBuffer2.getString(5));
        boolean z12 = mapBuffer2.contains(3) ? mapBuffer2.getBoolean(3) : false;
        int i10 = mapBuffer2.contains(0) ? mapBuffer2.getInt(0) : -1;
        String textAlignmentAttr = getTextAlignmentAttr(mapBuffer);
        Layout.Alignment textAlignment = getTextAlignment(mapBuffer, orCreateSpannableForText, textAlignmentAttr);
        int textJustificationMode = getTextJustificationMode(textAlignmentAttr);
        if (z12) {
            spannable = orCreateSpannableForText;
            z10 = z11;
            adjustSpannableFontToFit(spannable, f10, p.EXACTLY, f11, p.UNDEFINED, mapBuffer2.contains(6) ? mapBuffer2.getDouble(6) : Double.NaN, i10, z10, textBreakStrategy, hyphenationFrequency, textAlignment, textJustificationMode, textPaint);
        } else {
            spannable = orCreateSpannableForText;
            z10 = z11;
        }
        return createLayout(spannable, metricsIsBoring, f10, p.EXACTLY, z10, textBreakStrategy, hyphenationFrequency, textAlignment, textJustificationMode, textPaint);
    }
}
