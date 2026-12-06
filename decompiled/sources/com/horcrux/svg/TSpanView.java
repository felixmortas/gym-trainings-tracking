package com.horcrux.svg;

import android.annotation.SuppressLint;
import android.content.res.AssetManager;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewParent;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.Spacing;
import com.facebook.react.views.text.ReactFontManager;
import io.sentry.SentryLockReason;
import java.text.Bidi;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"ViewConstructor"})
class TSpanView extends TextView {
    private static final String FONTS = "fonts/";
    private static final String OTF = ".otf";
    private static final String TTF = ".ttf";
    static final String additionalLigatures = "'hlig', 'cala', ";
    static final String defaultFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', ";
    static final String disableDiscretionaryLigatures = "'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, ";
    static final String fontWeightTag = "'wght' ";
    private static final double radToDeg = 57.29577951308232d;
    static final String requiredFontFeatures = "'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk',";
    private static final double tau = 6.283185307179586d;
    private final AssetManager assets;
    private final ArrayList<String> emoji;
    private final ArrayList<Matrix> emojiTransforms;
    private Path mCachedPath;
    String mContent;
    private TextPathView textPath;

    /* JADX INFO: renamed from: com.horcrux.svg.TSpanView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline;
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor;
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust;

        static {
            int[] iArr = new int[TextProperties.AlignmentBaseline.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline = iArr;
            try {
                iArr[TextProperties.AlignmentBaseline.baseline.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.afterEdge.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textAfterEdge.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.alphabetic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.ideographic.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.middle.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.central.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.mathematical.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.hanging.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textTop.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.beforeEdge.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.textBeforeEdge.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.bottom.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.center.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[TextProperties.AlignmentBaseline.top.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            int[] iArr2 = new int[TextProperties.TextLengthAdjust.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust = iArr2;
            try {
                iArr2[TextProperties.TextLengthAdjust.spacing.ordinal()] = 1;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[TextProperties.TextLengthAdjust.spacingAndGlyphs.ordinal()] = 2;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr3 = new int[TextProperties.TextAnchor.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = iArr3;
            try {
                iArr3[TextProperties.TextAnchor.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
        }
    }

    public TSpanView(ReactContext reactContext) {
        super(reactContext);
        this.emoji = new ArrayList<>();
        this.emojiTransforms = new ArrayList<>();
        this.assets = this.mContext.getResources().getAssets();
    }

    private void applySpacingAndFeatures(Paint paint, FontData fontData) {
        int i10 = Build.VERSION.SDK_INT;
        double d10 = fontData.letterSpacing;
        paint.setLetterSpacing((float) (d10 / (fontData.fontSize * ((double) this.mScale))));
        if (d10 == 0.0d && fontData.fontVariantLigatures == TextProperties.FontVariantLigatures.normal) {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + fontData.fontFeatureSettings);
        } else {
            paint.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + fontData.fontFeatureSettings);
        }
        if (i10 >= 26) {
            paint.setFontVariationSettings(fontWeightTag + fontData.absoluteFontWeight + fontData.fontVariationSettings);
        }
    }

    private void applyTextPropertiesToPaint(Paint paint, FontData fontData) {
        int i10 = 0;
        boolean z10 = fontData.fontWeight == TextProperties.FontWeight.Bold || fontData.absoluteFontWeight >= 550;
        boolean z11 = fontData.fontStyle == TextProperties.FontStyle.italic;
        if (z10 && z11) {
            i10 = 3;
        } else if (z10) {
            i10 = 1;
        } else if (z11) {
            i10 = 2;
        }
        int i11 = fontData.absoluteFontWeight;
        String str = fontData.fontFamily;
        Typeface typeface = null;
        if (str != null && str.length() > 0) {
            String str2 = FONTS + str + OTF;
            String str3 = FONTS + str + TTF;
            if (Build.VERSION.SDK_INT >= 26) {
                h.a();
                Typeface.Builder builderA = g.a(this.assets, str2);
                builderA.setFontVariationSettings(fontWeightTag + i11 + fontData.fontVariationSettings);
                builderA.setWeight(i11);
                builderA.setItalic(z11);
                typeface = builderA.build();
                if (typeface == null) {
                    h.a();
                    Typeface.Builder builderA2 = g.a(this.assets, str3);
                    builderA2.setFontVariationSettings(fontWeightTag + i11 + fontData.fontVariationSettings);
                    builderA2.setWeight(i11);
                    builderA2.setItalic(z11);
                    typeface = builderA2.build();
                }
            } else {
                try {
                    try {
                        typeface = Typeface.create(Typeface.createFromAsset(this.assets, str2), i10);
                    } catch (Exception unused) {
                        typeface = Typeface.create(Typeface.createFromAsset(this.assets, str3), i10);
                    }
                } catch (Exception unused2) {
                }
            }
        }
        if (typeface == null) {
            try {
                typeface = ReactFontManager.getInstance().getTypeface(str, i10, this.assets);
            } catch (Exception unused3) {
            }
        }
        if (Build.VERSION.SDK_INT >= 28) {
            typeface = Typeface.create(typeface, i11, z11);
        }
        paint.setLinearText(true);
        paint.setSubpixelText(true);
        paint.setTypeface(typeface);
        paint.setTextSize((float) (fontData.fontSize * ((double) this.mScale)));
        paint.setLetterSpacing(0.0f);
    }

    private void drawWrappedText(Canvas canvas, Paint paint) {
        Layout.Alignment alignment;
        GlyphContext textRootGlyphContext = getTextRootGlyphContext();
        pushGlyphContext();
        FontData font = textRootGlyphContext.getFont();
        TextPaint textPaint = new TextPaint(paint);
        applyTextPropertiesToPaint(textPaint, font);
        applySpacingAndFeatures(textPaint, font);
        double fontSize = textRootGlyphContext.getFontSize();
        int i10 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[font.textAnchor.ordinal()];
        if (i10 != 2) {
            alignment = i10 != 3 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
        } else {
            alignment = Layout.Alignment.ALIGN_CENTER;
        }
        StaticLayout staticLayout = getStaticLayout(textPaint, alignment, true, new SpannableString(this.mContent), (int) PropHelper.fromRelative(this.mInlineSize, canvas.getWidth(), 0.0d, this.mScale, fontSize));
        int lineAscent = staticLayout.getLineAscent(0);
        float fNextX = (float) textRootGlyphContext.nextX(0.0d);
        float fNextY = (float) (textRootGlyphContext.nextY() + ((double) lineAscent));
        popGlyphContext();
        canvas.save();
        canvas.translate(fNextX, fNextY);
        staticLayout.draw(canvas);
        canvas.restore();
    }

    private double getAbsoluteStartOffset(SVGLength sVGLength, double d10, double d11) {
        return PropHelper.fromRelative(sVGLength, d10, 0.0d, this.mScale, d11);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x029a A[PHI: r3
      0x029a: PHI (r3v10 double) = 
      (r3v9 double)
      (r3v9 double)
      (r3v9 double)
      (r3v9 double)
      (r3v9 double)
      (r3v34 double)
      (r3v35 double)
      (r3v9 double)
      (r3v9 double)
      (r3v9 double)
      (r3v40 double)
      (r3v41 double)
     binds: [B:76:0x023b, B:78:0x0241, B:80:0x024d, B:82:0x0251, B:98:0x0286, B:123:0x0306, B:112:0x02d9, B:101:0x029e, B:103:0x02a4, B:105:0x02aa, B:110:0x02c6, B:99:0x0289] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x02d9 A[PHI: r36
      0x02d9: PHI (r36v4 double) = (r36v3 double), (r36v3 double), (r36v5 double) binds: [B:120:0x02f8, B:122:0x0304, B:111:0x02d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:126:0x032e  */
    /* JADX WARN: Code duplicated, block: B:128:0x0338  */
    /* JADX WARN: Code duplicated, block: B:129:0x033f  */
    /* JADX WARN: Code duplicated, block: B:132:0x034b  */
    /* JADX WARN: Code duplicated, block: B:138:0x037b  */
    /* JADX WARN: Code duplicated, block: B:141:0x0388  */
    /* JADX WARN: Code duplicated, block: B:142:0x038a  */
    /* JADX WARN: Code duplicated, block: B:144:0x038e  */
    /* JADX WARN: Code duplicated, block: B:145:0x0391  */
    /* JADX WARN: Code duplicated, block: B:148:0x0399  */
    /* JADX WARN: Code duplicated, block: B:149:0x039e  */
    /* JADX WARN: Code duplicated, block: B:152:0x03be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:153:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:155:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:157:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:165:0x0403  */
    /* JADX WARN: Code duplicated, block: B:167:0x040e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0412  */
    /* JADX WARN: Code duplicated, block: B:170:0x041f  */
    /* JADX WARN: Code duplicated, block: B:173:0x042e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0439  */
    /* JADX WARN: Code duplicated, block: B:178:0x0485  */
    /* JADX WARN: Code duplicated, block: B:181:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:182:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:185:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:187:0x0510  */
    /* JADX WARN: Code duplicated, block: B:188:0x051b  */
    /* JADX WARN: Code duplicated, block: B:195:0x036e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x0089  */
    /* JADX WARN: Code duplicated, block: B:26:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00be  */
    /* JADX WARN: Code duplicated, block: B:32:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:34:0x0104  */
    /* JADX WARN: Code duplicated, block: B:35:0x0107  */
    /* JADX WARN: Code duplicated, block: B:38:0x0113  */
    /* JADX WARN: Code duplicated, block: B:39:0x0116  */
    /* JADX WARN: Code duplicated, block: B:42:0x013e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0144  */
    /* JADX WARN: Code duplicated, block: B:45:0x0146  */
    /* JADX WARN: Code duplicated, block: B:47:0x0157  */
    /* JADX WARN: Code duplicated, block: B:49:0x0162  */
    /* JADX WARN: Code duplicated, block: B:52:0x017e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0196  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:65:0x0200 A[PHI: r3
      0x0200: PHI (r3v56 double) = (r3v7 double), (r3v48 double), (r3v51 double), (r3v53 double), (r3v54 double), (r3v55 double), (r3v57 double) binds: [B:63:0x01fb, B:72:0x0217, B:70:0x0211, B:68:0x0209, B:67:0x0206, B:66:0x0203, B:64:0x01fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:66:0x0203  */
    /* JADX WARN: Code duplicated, block: B:67:0x0206  */
    /* JADX WARN: Code duplicated, block: B:68:0x0209  */
    /* JADX WARN: Code duplicated, block: B:69:0x020c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0214  */
    /* JADX WARN: Code duplicated, block: B:72:0x0217  */
    /* JADX WARN: Code duplicated, block: B:73:0x021c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0233  */
    /* JADX WARN: Code duplicated, block: B:75:0x0237  */
    /* JADX WARN: Code duplicated, block: B:77:0x023d  */
    /* JADX WARN: Code duplicated, block: B:85:0x0260  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x0089, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x00a2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00be, please report this as an issue */
    private Path getLinePath(String str, Paint paint, Canvas canvas) {
        PathMeasure pathMeasure;
        double length;
        boolean zIsClosed;
        PathMeasure pathMeasure2;
        boolean z10;
        int i10;
        float[] fArr;
        TextProperties.TextAnchor textAnchor;
        double d10;
        double subtreeTextChunksTotalAdvance;
        double textAnchorOffset;
        double fontSize;
        TSpanView tSpanView;
        float[] fArr2;
        boolean z11;
        PathMeasure pathMeasure3;
        double d11;
        double d12;
        double d13;
        GlyphContext glyphContext;
        int i11;
        double d14;
        boolean z12;
        double d15;
        SVGLength sVGLength;
        double d16;
        double d17;
        boolean z13;
        boolean z14;
        double d18;
        Path path;
        int i12;
        double d19;
        double d20;
        double d21;
        double dFromRelative;
        double d22;
        String baselineShift;
        TextProperties.AlignmentBaseline alignmentBaseline;
        int i13;
        double d23;
        Matrix matrix;
        Matrix matrix2;
        Matrix matrix3;
        float[] fArr3;
        float[] fArr4;
        int i14;
        char c10;
        String strValueOf;
        boolean z15;
        int i15;
        int i16;
        float f10;
        int i17;
        int i18;
        double dMeasureText;
        int i19;
        double d24;
        double d25;
        double d26;
        double dNextX;
        double dNextY;
        double dNextDeltaX;
        double dNextDeltaY;
        String str2;
        double dNextRotation;
        Canvas canvas2;
        GlyphPathBag glyphPathBag;
        Path path2;
        Paint paint2;
        double d27;
        double d28;
        String str3;
        float f11;
        Path orCreateAndCache;
        RectF rectF;
        double d29;
        double d30;
        double d31;
        int i20;
        int i21;
        int i22;
        double d32;
        double dFromRelative2;
        boolean z16;
        int i23;
        double absoluteStartOffset;
        double d33;
        double d34;
        double d35;
        Paint paint3 = paint;
        Canvas canvas3 = canvas;
        int length2 = str.length();
        Path path3 = new Path();
        this.emoji.clear();
        this.emojiTransforms.clear();
        if (length2 != 0) {
            boolean z17 = this.textPath != null;
            if (z17) {
                pathMeasure = new PathMeasure(this.textPath.getTextPath(canvas3, paint3), false);
                length = pathMeasure.getLength();
                zIsClosed = length != 0.0d ? pathMeasure.isClosed() : false;
            } else {
                pathMeasure = null;
                length = 0.0d;
            }
            GlyphContext textRootGlyphContext = getTextRootGlyphContext();
            FontData font = textRootGlyphContext.getFont();
            applyTextPropertiesToPaint(paint3, font);
            GlyphPathBag glyphPathBag2 = new GlyphPathBag(paint3);
            double d36 = 0.0d;
            boolean[] zArr = new boolean[length2];
            char[] charArray = str.toCharArray();
            double d37 = font.kerning;
            GlyphPathBag glyphPathBag3 = glyphPathBag2;
            double d38 = font.wordSpacing;
            double d39 = font.letterSpacing;
            boolean z18 = font.manualKerning;
            if (d39 == 0.0d) {
                pathMeasure2 = pathMeasure;
                z10 = font.fontVariantLigatures == TextProperties.FontVariantLigatures.normal;
                i10 = Build.VERSION.SDK_INT;
                if (z10) {
                    paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + font.fontFeatureSettings);
                } else {
                    paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + font.fontFeatureSettings);
                }
                if (i10 >= 26) {
                    paint3.setFontVariationSettings(fontWeightTag + font.absoluteFontWeight + font.fontVariationSettings);
                }
                ReadableMap readableMap = font.fontData;
                fArr = new float[length2];
                paint3.getTextWidths(str, fArr);
                textAnchor = font.textAnchor;
                d10 = d37;
                subtreeTextChunksTotalAdvance = getTextAnchorRoot().getSubtreeTextChunksTotalAdvance(paint3);
                textAnchorOffset = getTextAnchorOffset(textAnchor, subtreeTextChunksTotalAdvance);
                fontSize = textRootGlyphContext.getFontSize();
                if (z17) {
                    if (this.textPath.getMidLine() == TextProperties.TextPathMidLine.sharp) {
                        z16 = true;
                    } else {
                        z16 = false;
                    }
                    if (this.textPath.getSide() == TextProperties.TextPathSide.right) {
                        i23 = -1;
                    } else {
                        i23 = 1;
                    }
                    fArr2 = fArr;
                    z11 = z18;
                    pathMeasure3 = pathMeasure2;
                    glyphContext = textRootGlyphContext;
                    double d40 = length;
                    d13 = subtreeTextChunksTotalAdvance;
                    absoluteStartOffset = getAbsoluteStartOffset(this.textPath.getStartOffset(), d40, fontSize);
                    tSpanView = this;
                    d11 = d40;
                    d33 = textAnchorOffset + absoluteStartOffset;
                    d12 = fontSize;
                    if (zIsClosed) {
                        d34 = d11 / 2.0d;
                        if (textAnchor == TextProperties.TextAnchor.middle) {
                            d35 = -d34;
                        } else {
                            d35 = 0.0d;
                        }
                        double d41 = absoluteStartOffset + d35;
                        d14 = d33;
                        z12 = z16;
                        d36 = d41;
                        d15 = d41 + d11;
                        i11 = i23;
                    } else {
                        d14 = d33;
                        z12 = z16;
                        i11 = i23;
                    }
                    sVGLength = tSpanView.mTextLength;
                    d16 = 1.0d;
                    if (sVGLength != null) {
                        dFromRelative2 = PropHelper.fromRelative(sVGLength, canvas3.getWidth(), 0.0d, tSpanView.mScale, d12);
                        if (dFromRelative2 >= 0.0d) {
                            throw new IllegalArgumentException("Negative textLength value");
                        }
                        if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView.mLengthAdjust.ordinal()] != 2) {
                            d39 += (dFromRelative2 - d13) / ((double) (length2 - 1));
                        } else {
                            d16 = dFromRelative2 / d13;
                        }
                    }
                    d17 = i11;
                    z13 = z12;
                    Paint.FontMetrics fontMetrics = paint3.getFontMetrics();
                    z14 = z17;
                    d18 = fontMetrics.descent;
                    path = path3;
                    float f12 = fontMetrics.leading;
                    i12 = i11;
                    d19 = d16 * d17;
                    d20 = ((double) f12) + d18;
                    d21 = (-fontMetrics.ascent) + f12;
                    dFromRelative = -fontMetrics.top;
                    d22 = dFromRelative + d20;
                    baselineShift = tSpanView.getBaselineShift();
                    alignmentBaseline = tSpanView.getAlignmentBaseline();
                    if (alignmentBaseline != null) {
                        switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) {
                            case 2:
                            case 3:
                            case 4:
                            case 6:
                                i13 = 0;
                                dFromRelative = -d18;
                                break;
                            case 5:
                                i13 = 0;
                                dFromRelative = 0.0d;
                                break;
                            case 7:
                                Rect rect = new Rect();
                                paint3.getTextBounds("x", 0, 1, rect);
                                dFromRelative = ((double) rect.height()) / 2.0d;
                                i13 = 0;
                                break;
                            case 8:
                                dFromRelative = (d21 - d18) / 2.0d;
                                i13 = 0;
                                break;
                            case Spacing.BLOCK /* 9 */:
                                d32 = 0.5d;
                                dFromRelative = d32 * d21;
                                i13 = 0;
                                break;
                            case Spacing.BLOCK_END /* 10 */:
                                d32 = 0.8d;
                                dFromRelative = d32 * d21;
                                i13 = 0;
                                break;
                            case Spacing.BLOCK_START /* 11 */:
                            case 12:
                            case 13:
                                dFromRelative = d21;
                                i13 = 0;
                                break;
                            case 14:
                                dFromRelative = d20;
                                i13 = 0;
                                break;
                            case SentryLockReason.ANY /* 15 */:
                                dFromRelative = d22 / 2.0d;
                                i13 = 0;
                                break;
                            case 16:
                                i13 = 0;
                                break;
                            default:
                                dFromRelative = 0.0d;
                                i13 = 0;
                                break;
                        }
                    } else {
                        i13 = 0;
                        dFromRelative = 0.0d;
                    }
                    if (baselineShift == null && !baselineShift.isEmpty() && (i21 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) != 14 && i21 != 16) {
                        switch (baselineShift.hashCode()) {
                            case -1720785339:
                                if (!baselineShift.equals("baseline")) {
                                    i22 = -1;
                                } else {
                                    i22 = i13;
                                }
                                break;
                            case 114240:
                                if (!baselineShift.equals("sub")) {
                                    i22 = -1;
                                } else {
                                    i22 = 1;
                                }
                                break;
                            case 109801339:
                                if (!baselineShift.equals("super")) {
                                    i22 = -1;
                                } else {
                                    i22 = 2;
                                }
                                break;
                            default:
                                i22 = -1;
                                break;
                        }
                        switch (i22) {
                            case 0:
                                d23 = dFromRelative;
                                break;
                            case 1:
                                d23 = dFromRelative;
                                if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                                    int i24 = readableMap.getInt("unitsPerEm");
                                    ReadableMap map = readableMap.getMap("tables");
                                    if (map.hasKey("os2")) {
                                        ReadableMap map2 = map.getMap("os2");
                                        if (map2.hasKey("ySubscriptYOffset")) {
                                            dFromRelative = d23 + (((((double) tSpanView.mScale) * d12) * map2.getDouble("ySubscriptYOffset")) / ((double) i24));
                                        } else {
                                            dFromRelative = d23;
                                        }
                                    } else {
                                        dFromRelative = d23;
                                    }
                                    d23 = dFromRelative;
                                }
                                break;
                            case 2:
                                if (readableMap != null && readableMap.hasKey("tables") && readableMap.hasKey("unitsPerEm")) {
                                    int i25 = readableMap.getInt("unitsPerEm");
                                    ReadableMap map3 = readableMap.getMap("tables");
                                    if (map3.hasKey("os2")) {
                                        ReadableMap map4 = map3.getMap("os2");
                                        if (map4.hasKey("ySuperscriptYOffset")) {
                                            dFromRelative -= ((((double) tSpanView.mScale) * d12) * map4.getDouble("ySuperscriptYOffset")) / ((double) i25);
                                        }
                                    }
                                    d23 = dFromRelative;
                                    dFromRelative = d23;
                                }
                                d23 = dFromRelative;
                                break;
                            default:
                                float f13 = tSpanView.mScale;
                                dFromRelative -= PropHelper.fromRelative(baselineShift, ((double) f13) * d12, f13, d12);
                                d23 = dFromRelative;
                                break;
                        }
                    } else {
                        d23 = dFromRelative;
                    }
                    matrix = new Matrix();
                    matrix2 = new Matrix();
                    matrix3 = new Matrix();
                    fArr3 = new float[9];
                    fArr4 = new float[9];
                    i14 = i13;
                    while (i14 < length2) {
                        c10 = charArray[i14];
                        strValueOf = String.valueOf(c10);
                        z15 = zArr[i14];
                        if (z15) {
                            strValueOf = "";
                            i16 = i13;
                            f10 = 0.0f;
                        } else {
                            i15 = i14;
                            i16 = i13;
                            f10 = 0.0f;
                            while (true) {
                                i17 = i15 + 1;
                                if (i17 >= length2 && fArr2[i17] <= 0.0f) {
                                    strValueOf = strValueOf + charArray[i17];
                                    zArr[i17] = true;
                                    i15 = i17;
                                    i16 = 1;
                                }
                            }
                        }
                        i18 = i14;
                        dMeasureText = ((double) paint3.measureText(strValueOf)) * d16;
                        if (!z11) {
                            d10 = (((double) fArr2[i18]) * d16) - dMeasureText;
                        }
                        if (c10 == ' ') {
                            i19 = 1;
                        } else {
                            i19 = i13;
                        }
                        if (i19 != 0) {
                            d24 = d38;
                        } else {
                            d24 = 0.0d;
                        }
                        d25 = dMeasureText + d24 + d39;
                        if (z15) {
                            d26 = 0.0d;
                        } else {
                            d26 = d10 + d25;
                        }
                        dNextX = glyphContext.nextX(d26);
                        dNextY = glyphContext.nextY();
                        dNextDeltaX = glyphContext.nextDeltaX();
                        dNextDeltaY = glyphContext.nextDeltaY();
                        str2 = strValueOf;
                        dNextRotation = glyphContext.nextRotation();
                        if (z15) {
                            canvas2 = canvas3;
                            glyphContext = glyphContext;
                            length2 = length2;
                            matrix3 = matrix3;
                            glyphPathBag = glyphPathBag3;
                            this = this;
                            d11 = d11;
                            path2 = path;
                            paint2 = paint;
                        } else {
                            if (i19 != 0) {
                                canvas2 = canvas3;
                            } else {
                                d27 = dMeasureText * d17;
                                d28 = (d14 + ((dNextX + dNextDeltaX) * d17)) - (d25 * d17);
                                if (z14) {
                                    d29 = d28 + d27;
                                    d30 = d27 / 2.0d;
                                    d31 = d28 + d30;
                                    if (d31 <= d15 && d31 >= d36) {
                                        if (z13) {
                                            pathMeasure3.getMatrix((float) d31, matrix2, 3);
                                            length2 = length2;
                                        } else {
                                            if (d28 < 0.0d) {
                                                float f14 = f10;
                                                pathMeasure3.getMatrix(f14, matrix, 3);
                                                matrix.preTranslate((float) d28, f14);
                                                i20 = 1;
                                            } else {
                                                i20 = 1;
                                                pathMeasure3.getMatrix((float) d28, matrix, 1);
                                            }
                                            pathMeasure3.getMatrix((float) d31, matrix2, i20);
                                            if (d29 > d11) {
                                                pathMeasure3.getMatrix((float) d11, matrix3, 3);
                                                matrix3.preTranslate((float) (d29 - d11), 0.0f);
                                            } else {
                                                pathMeasure3.getMatrix((float) d29, matrix3, i20);
                                            }
                                            matrix.getValues(fArr3);
                                            matrix3.getValues(fArr4);
                                            matrix2.preRotate((float) (Math.atan2(((double) fArr4[5]) - ((double) fArr3[5]), ((double) fArr4[2]) - ((double) fArr3[2])) * radToDeg * d17));
                                        }
                                        matrix2.preTranslate((float) (-d30), (float) (dNextDeltaY + d23));
                                        d19 = d19;
                                        i12 = i12;
                                        matrix2.preScale((float) d19, i12);
                                        matrix2.postTranslate(0.0f, (float) dNextY);
                                    } else {
                                        canvas2 = canvas;
                                    }
                                } else {
                                    length2 = length2;
                                    i12 = i12;
                                    d19 = d19;
                                    matrix2.setTranslate((float) d28, (float) (dNextY + dNextDeltaY + d23));
                                }
                                matrix2.preRotate((float) dNextRotation);
                                if (i16 != 0) {
                                    Path path4 = new Path();
                                    f11 = 0.0f;
                                    str3 = str2;
                                    paint2 = paint;
                                    paint2.getTextPath(str3, 0, str2.length(), 0.0f, 0.0f, path4);
                                    orCreateAndCache = path4;
                                    glyphPathBag = glyphPathBag3;
                                } else {
                                    glyphPathBag = glyphPathBag3;
                                    str3 = str2;
                                    paint2 = paint;
                                    f11 = 0.0f;
                                    orCreateAndCache = glyphPathBag.getOrCreateAndCache(c10, str3);
                                }
                                rectF = new RectF();
                                orCreateAndCache.computeBounds(rectF, true);
                                if (rectF.width() == f11) {
                                    canvas.save();
                                    canvas2 = canvas;
                                    canvas2.concat(matrix2);
                                    this.emoji.add(str3);
                                    this.emojiTransforms.add(new Matrix(matrix2));
                                    canvas2.drawText(str3, f11, f11, paint2);
                                    canvas2.restore();
                                    path2 = path;
                                } else {
                                    canvas2 = canvas;
                                    orCreateAndCache.transform(matrix2);
                                    path2 = path;
                                    path2.addPath(orCreateAndCache);
                                }
                            }
                            glyphContext = glyphContext;
                            length2 = length2;
                            matrix3 = matrix3;
                            glyphPathBag = glyphPathBag3;
                            this = this;
                            d11 = d11;
                            path2 = path;
                            paint2 = paint;
                            paint3 = paint2;
                            path = path2;
                            glyphPathBag3 = glyphPathBag;
                            canvas3 = canvas2;
                            i14 = i18 + 1;
                            tSpanView = this;
                            d11 = d11;
                            matrix3 = matrix3;
                            glyphContext = glyphContext;
                            length2 = length2;
                        }
                        paint3 = paint2;
                        path = path2;
                        glyphPathBag3 = glyphPathBag;
                        canvas3 = canvas2;
                        i14 = i18 + 1;
                        tSpanView = this;
                        d11 = d11;
                        matrix3 = matrix3;
                        glyphContext = glyphContext;
                        length2 = length2;
                    }
                    return path;
                }
                tSpanView = this;
                fArr2 = fArr;
                z11 = z18;
                pathMeasure3 = pathMeasure2;
                d11 = length;
                d12 = fontSize;
                d13 = subtreeTextChunksTotalAdvance;
                glyphContext = textRootGlyphContext;
                i11 = 1;
                d14 = textAnchorOffset;
                z12 = false;
                d15 = d11;
                sVGLength = tSpanView.mTextLength;
                d16 = 1.0d;
                if (sVGLength != null) {
                    dFromRelative2 = PropHelper.fromRelative(sVGLength, canvas3.getWidth(), 0.0d, tSpanView.mScale, d12);
                    if (dFromRelative2 >= 0.0d) {
                        throw new IllegalArgumentException("Negative textLength value");
                    }
                    if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView.mLengthAdjust.ordinal()] != 2) {
                        d39 += (dFromRelative2 - d13) / ((double) (length2 - 1));
                    } else {
                        d16 = dFromRelative2 / d13;
                    }
                }
                d17 = i11;
                z13 = z12;
                Paint.FontMetrics fontMetrics2 = paint3.getFontMetrics();
                z14 = z17;
                d18 = fontMetrics2.descent;
                path = path3;
                float f15 = fontMetrics2.leading;
                i12 = i11;
                d19 = d16 * d17;
                d20 = ((double) f15) + d18;
                d21 = (-fontMetrics2.ascent) + f15;
                dFromRelative = -fontMetrics2.top;
                d22 = dFromRelative + d20;
                baselineShift = tSpanView.getBaselineShift();
                alignmentBaseline = tSpanView.getAlignmentBaseline();
                if (alignmentBaseline != null) {
                    switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) {
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                            i13 = 0;
                            dFromRelative = -d18;
                            break;
                        case 5:
                            i13 = 0;
                            dFromRelative = 0.0d;
                            break;
                        case 7:
                            Rect rect2 = new Rect();
                            paint3.getTextBounds("x", 0, 1, rect2);
                            dFromRelative = ((double) rect2.height()) / 2.0d;
                            i13 = 0;
                            break;
                        case 8:
                            dFromRelative = (d21 - d18) / 2.0d;
                            i13 = 0;
                            break;
                        case Spacing.BLOCK /* 9 */:
                            d32 = 0.5d;
                            dFromRelative = d32 * d21;
                            i13 = 0;
                            break;
                        case Spacing.BLOCK_END /* 10 */:
                            d32 = 0.8d;
                            dFromRelative = d32 * d21;
                            i13 = 0;
                            break;
                        case Spacing.BLOCK_START /* 11 */:
                        case 12:
                        case 13:
                            dFromRelative = d21;
                            i13 = 0;
                            break;
                        case 14:
                            dFromRelative = d20;
                            i13 = 0;
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            dFromRelative = d22 / 2.0d;
                            i13 = 0;
                            break;
                        case 16:
                            i13 = 0;
                            break;
                        default:
                            dFromRelative = 0.0d;
                            i13 = 0;
                            break;
                    }
                } else {
                    i13 = 0;
                    dFromRelative = 0.0d;
                }
                if (baselineShift == null) {
                    d23 = dFromRelative;
                } else {
                    d23 = dFromRelative;
                }
                matrix = new Matrix();
                matrix2 = new Matrix();
                matrix3 = new Matrix();
                fArr3 = new float[9];
                fArr4 = new float[9];
                i14 = i13;
                while (i14 < length2) {
                    c10 = charArray[i14];
                    strValueOf = String.valueOf(c10);
                    z15 = zArr[i14];
                    if (z15) {
                        strValueOf = "";
                        i16 = i13;
                        f10 = 0.0f;
                    } else {
                        i15 = i14;
                        i16 = i13;
                        f10 = 0.0f;
                        while (true) {
                            i17 = i15 + 1;
                            if (i17 >= length2) {
                            }
                            strValueOf = strValueOf + charArray[i17];
                            zArr[i17] = true;
                            i15 = i17;
                            i16 = 1;
                        }
                    }
                    i18 = i14;
                    dMeasureText = ((double) paint3.measureText(strValueOf)) * d16;
                    if (!z11) {
                        d10 = (((double) fArr2[i18]) * d16) - dMeasureText;
                    }
                    if (c10 == ' ') {
                        i19 = 1;
                    } else {
                        i19 = i13;
                    }
                    if (i19 != 0) {
                        d24 = d38;
                    } else {
                        d24 = 0.0d;
                    }
                    d25 = dMeasureText + d24 + d39;
                    if (z15) {
                        d26 = 0.0d;
                    } else {
                        d26 = d10 + d25;
                    }
                    dNextX = glyphContext.nextX(d26);
                    dNextY = glyphContext.nextY();
                    dNextDeltaX = glyphContext.nextDeltaX();
                    dNextDeltaY = glyphContext.nextDeltaY();
                    str2 = strValueOf;
                    dNextRotation = glyphContext.nextRotation();
                    if (z15) {
                        if (i19 != 0) {
                            canvas2 = canvas3;
                        } else {
                            d27 = dMeasureText * d17;
                            d28 = (d14 + ((dNextX + dNextDeltaX) * d17)) - (d25 * d17);
                            if (z14) {
                                d29 = d28 + d27;
                                d30 = d27 / 2.0d;
                                d31 = d28 + d30;
                                if (d31 <= d15) {
                                    if (z13) {
                                        pathMeasure3.getMatrix((float) d31, matrix2, 3);
                                        length2 = length2;
                                    } else {
                                        if (d28 < 0.0d) {
                                            float f16 = f10;
                                            pathMeasure3.getMatrix(f16, matrix, 3);
                                            matrix.preTranslate((float) d28, f16);
                                            i20 = 1;
                                        } else {
                                            i20 = 1;
                                            pathMeasure3.getMatrix((float) d28, matrix, 1);
                                        }
                                        pathMeasure3.getMatrix((float) d31, matrix2, i20);
                                        if (d29 > d11) {
                                            pathMeasure3.getMatrix((float) d11, matrix3, 3);
                                            matrix3.preTranslate((float) (d29 - d11), 0.0f);
                                        } else {
                                            pathMeasure3.getMatrix((float) d29, matrix3, i20);
                                        }
                                        matrix.getValues(fArr3);
                                        matrix3.getValues(fArr4);
                                        matrix2.preRotate((float) (Math.atan2(((double) fArr4[5]) - ((double) fArr3[5]), ((double) fArr4[2]) - ((double) fArr3[2])) * radToDeg * d17));
                                    }
                                    matrix2.preTranslate((float) (-d30), (float) (dNextDeltaY + d23));
                                    d19 = d19;
                                    i12 = i12;
                                    matrix2.preScale((float) d19, i12);
                                    matrix2.postTranslate(0.0f, (float) dNextY);
                                }
                                canvas2 = canvas;
                            } else {
                                length2 = length2;
                                i12 = i12;
                                d19 = d19;
                                matrix2.setTranslate((float) d28, (float) (dNextY + dNextDeltaY + d23));
                            }
                            matrix2.preRotate((float) dNextRotation);
                            if (i16 != 0) {
                                Path path5 = new Path();
                                f11 = 0.0f;
                                str3 = str2;
                                paint2 = paint;
                                paint2.getTextPath(str3, 0, str2.length(), 0.0f, 0.0f, path5);
                                orCreateAndCache = path5;
                                glyphPathBag = glyphPathBag3;
                            } else {
                                glyphPathBag = glyphPathBag3;
                                str3 = str2;
                                paint2 = paint;
                                f11 = 0.0f;
                                orCreateAndCache = glyphPathBag.getOrCreateAndCache(c10, str3);
                            }
                            rectF = new RectF();
                            orCreateAndCache.computeBounds(rectF, true);
                            if (rectF.width() == f11) {
                                canvas.save();
                                canvas2 = canvas;
                                canvas2.concat(matrix2);
                                this.emoji.add(str3);
                                this.emojiTransforms.add(new Matrix(matrix2));
                                canvas2.drawText(str3, f11, f11, paint2);
                                canvas2.restore();
                                path2 = path;
                            } else {
                                canvas2 = canvas;
                                orCreateAndCache.transform(matrix2);
                                path2 = path;
                                path2.addPath(orCreateAndCache);
                            }
                        }
                        glyphContext = glyphContext;
                        length2 = length2;
                        matrix3 = matrix3;
                        glyphPathBag = glyphPathBag3;
                        this = this;
                        d11 = d11;
                        path2 = path;
                        paint2 = paint;
                        paint3 = paint2;
                        path = path2;
                        glyphPathBag3 = glyphPathBag;
                        canvas3 = canvas2;
                        i14 = i18 + 1;
                        tSpanView = this;
                        d11 = d11;
                        matrix3 = matrix3;
                        glyphContext = glyphContext;
                        length2 = length2;
                    } else {
                        canvas2 = canvas3;
                        glyphContext = glyphContext;
                        length2 = length2;
                        matrix3 = matrix3;
                        glyphPathBag = glyphPathBag3;
                        this = this;
                        d11 = d11;
                        path2 = path;
                        paint2 = paint;
                    }
                    paint3 = paint2;
                    path = path2;
                    glyphPathBag3 = glyphPathBag;
                    canvas3 = canvas2;
                    i14 = i18 + 1;
                    tSpanView = this;
                    d11 = d11;
                    matrix3 = matrix3;
                    glyphContext = glyphContext;
                    length2 = length2;
                }
                return path;
            }
            pathMeasure2 = pathMeasure;
            i10 = Build.VERSION.SDK_INT;
            if (z10) {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'hlig', 'cala', " + font.fontFeatureSettings);
            } else {
                paint3.setFontFeatureSettings("'rlig', 'liga', 'clig', 'calt', 'locl', 'ccmp', 'mark', 'mkmk','kern', 'liga' 0, 'clig' 0, 'dlig' 0, 'hlig' 0, 'cala' 0, " + font.fontFeatureSettings);
            }
            if (i10 >= 26) {
                paint3.setFontVariationSettings(fontWeightTag + font.absoluteFontWeight + font.fontVariationSettings);
            }
            ReadableMap readableMap2 = font.fontData;
            fArr = new float[length2];
            paint3.getTextWidths(str, fArr);
            textAnchor = font.textAnchor;
            d10 = d37;
            subtreeTextChunksTotalAdvance = getTextAnchorRoot().getSubtreeTextChunksTotalAdvance(paint3);
            textAnchorOffset = getTextAnchorOffset(textAnchor, subtreeTextChunksTotalAdvance);
            fontSize = textRootGlyphContext.getFontSize();
            if (z17) {
                if (this.textPath.getMidLine() == TextProperties.TextPathMidLine.sharp) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (this.textPath.getSide() == TextProperties.TextPathSide.right) {
                    i23 = -1;
                } else {
                    i23 = 1;
                }
                fArr2 = fArr;
                z11 = z18;
                pathMeasure3 = pathMeasure2;
                glyphContext = textRootGlyphContext;
                double d42 = length;
                d13 = subtreeTextChunksTotalAdvance;
                absoluteStartOffset = getAbsoluteStartOffset(this.textPath.getStartOffset(), d42, fontSize);
                tSpanView = this;
                d11 = d42;
                d33 = textAnchorOffset + absoluteStartOffset;
                d12 = fontSize;
                if (zIsClosed) {
                    d34 = d11 / 2.0d;
                    if (textAnchor == TextProperties.TextAnchor.middle) {
                        d35 = -d34;
                    } else {
                        d35 = 0.0d;
                    }
                    double d43 = absoluteStartOffset + d35;
                    d14 = d33;
                    z12 = z16;
                    d36 = d43;
                    d15 = d43 + d11;
                    i11 = i23;
                } else {
                    d14 = d33;
                    z12 = z16;
                    i11 = i23;
                }
                sVGLength = tSpanView.mTextLength;
                d16 = 1.0d;
                if (sVGLength != null) {
                    dFromRelative2 = PropHelper.fromRelative(sVGLength, canvas3.getWidth(), 0.0d, tSpanView.mScale, d12);
                    if (dFromRelative2 >= 0.0d) {
                        throw new IllegalArgumentException("Negative textLength value");
                    }
                    if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView.mLengthAdjust.ordinal()] != 2) {
                        d39 += (dFromRelative2 - d13) / ((double) (length2 - 1));
                    } else {
                        d16 = dFromRelative2 / d13;
                    }
                }
                d17 = i11;
                z13 = z12;
                Paint.FontMetrics fontMetrics3 = paint3.getFontMetrics();
                z14 = z17;
                d18 = fontMetrics3.descent;
                path = path3;
                float f17 = fontMetrics3.leading;
                i12 = i11;
                d19 = d16 * d17;
                d20 = ((double) f17) + d18;
                d21 = (-fontMetrics3.ascent) + f17;
                dFromRelative = -fontMetrics3.top;
                d22 = dFromRelative + d20;
                baselineShift = tSpanView.getBaselineShift();
                alignmentBaseline = tSpanView.getAlignmentBaseline();
                if (alignmentBaseline != null) {
                    switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) {
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                            i13 = 0;
                            dFromRelative = -d18;
                            break;
                        case 5:
                            i13 = 0;
                            dFromRelative = 0.0d;
                            break;
                        case 7:
                            Rect rect3 = new Rect();
                            paint3.getTextBounds("x", 0, 1, rect3);
                            dFromRelative = ((double) rect3.height()) / 2.0d;
                            i13 = 0;
                            break;
                        case 8:
                            dFromRelative = (d21 - d18) / 2.0d;
                            i13 = 0;
                            break;
                        case Spacing.BLOCK /* 9 */:
                            d32 = 0.5d;
                            dFromRelative = d32 * d21;
                            i13 = 0;
                            break;
                        case Spacing.BLOCK_END /* 10 */:
                            d32 = 0.8d;
                            dFromRelative = d32 * d21;
                            i13 = 0;
                            break;
                        case Spacing.BLOCK_START /* 11 */:
                        case 12:
                        case 13:
                            dFromRelative = d21;
                            i13 = 0;
                            break;
                        case 14:
                            dFromRelative = d20;
                            i13 = 0;
                            break;
                        case SentryLockReason.ANY /* 15 */:
                            dFromRelative = d22 / 2.0d;
                            i13 = 0;
                            break;
                        case 16:
                            i13 = 0;
                            break;
                        default:
                            dFromRelative = 0.0d;
                            i13 = 0;
                            break;
                    }
                } else {
                    i13 = 0;
                    dFromRelative = 0.0d;
                }
                if (baselineShift == null) {
                    d23 = dFromRelative;
                } else {
                    d23 = dFromRelative;
                }
                matrix = new Matrix();
                matrix2 = new Matrix();
                matrix3 = new Matrix();
                fArr3 = new float[9];
                fArr4 = new float[9];
                i14 = i13;
                while (i14 < length2) {
                    c10 = charArray[i14];
                    strValueOf = String.valueOf(c10);
                    z15 = zArr[i14];
                    if (z15) {
                        strValueOf = "";
                        i16 = i13;
                        f10 = 0.0f;
                    } else {
                        i15 = i14;
                        i16 = i13;
                        f10 = 0.0f;
                        while (true) {
                            i17 = i15 + 1;
                            if (i17 >= length2) {
                            }
                            strValueOf = strValueOf + charArray[i17];
                            zArr[i17] = true;
                            i15 = i17;
                            i16 = 1;
                        }
                    }
                    i18 = i14;
                    dMeasureText = ((double) paint3.measureText(strValueOf)) * d16;
                    if (!z11) {
                        d10 = (((double) fArr2[i18]) * d16) - dMeasureText;
                    }
                    if (c10 == ' ') {
                        i19 = 1;
                    } else {
                        i19 = i13;
                    }
                    if (i19 != 0) {
                        d24 = d38;
                    } else {
                        d24 = 0.0d;
                    }
                    d25 = dMeasureText + d24 + d39;
                    if (z15) {
                        d26 = 0.0d;
                    } else {
                        d26 = d10 + d25;
                    }
                    dNextX = glyphContext.nextX(d26);
                    dNextY = glyphContext.nextY();
                    dNextDeltaX = glyphContext.nextDeltaX();
                    dNextDeltaY = glyphContext.nextDeltaY();
                    str2 = strValueOf;
                    dNextRotation = glyphContext.nextRotation();
                    if (z15) {
                        if (i19 != 0) {
                            canvas2 = canvas3;
                        } else {
                            d27 = dMeasureText * d17;
                            d28 = (d14 + ((dNextX + dNextDeltaX) * d17)) - (d25 * d17);
                            if (z14) {
                                d29 = d28 + d27;
                                d30 = d27 / 2.0d;
                                d31 = d28 + d30;
                                if (d31 <= d15) {
                                    if (z13) {
                                        pathMeasure3.getMatrix((float) d31, matrix2, 3);
                                        length2 = length2;
                                    } else {
                                        if (d28 < 0.0d) {
                                            float f18 = f10;
                                            pathMeasure3.getMatrix(f18, matrix, 3);
                                            matrix.preTranslate((float) d28, f18);
                                            i20 = 1;
                                        } else {
                                            i20 = 1;
                                            pathMeasure3.getMatrix((float) d28, matrix, 1);
                                        }
                                        pathMeasure3.getMatrix((float) d31, matrix2, i20);
                                        if (d29 > d11) {
                                            pathMeasure3.getMatrix((float) d11, matrix3, 3);
                                            matrix3.preTranslate((float) (d29 - d11), 0.0f);
                                        } else {
                                            pathMeasure3.getMatrix((float) d29, matrix3, i20);
                                        }
                                        matrix.getValues(fArr3);
                                        matrix3.getValues(fArr4);
                                        matrix2.preRotate((float) (Math.atan2(((double) fArr4[5]) - ((double) fArr3[5]), ((double) fArr4[2]) - ((double) fArr3[2])) * radToDeg * d17));
                                    }
                                    matrix2.preTranslate((float) (-d30), (float) (dNextDeltaY + d23));
                                    d19 = d19;
                                    i12 = i12;
                                    matrix2.preScale((float) d19, i12);
                                    matrix2.postTranslate(0.0f, (float) dNextY);
                                }
                                canvas2 = canvas;
                            } else {
                                length2 = length2;
                                i12 = i12;
                                d19 = d19;
                                matrix2.setTranslate((float) d28, (float) (dNextY + dNextDeltaY + d23));
                            }
                            matrix2.preRotate((float) dNextRotation);
                            if (i16 != 0) {
                                Path path6 = new Path();
                                f11 = 0.0f;
                                str3 = str2;
                                paint2 = paint;
                                paint2.getTextPath(str3, 0, str2.length(), 0.0f, 0.0f, path6);
                                orCreateAndCache = path6;
                                glyphPathBag = glyphPathBag3;
                            } else {
                                glyphPathBag = glyphPathBag3;
                                str3 = str2;
                                paint2 = paint;
                                f11 = 0.0f;
                                orCreateAndCache = glyphPathBag.getOrCreateAndCache(c10, str3);
                            }
                            rectF = new RectF();
                            orCreateAndCache.computeBounds(rectF, true);
                            if (rectF.width() == f11) {
                                canvas.save();
                                canvas2 = canvas;
                                canvas2.concat(matrix2);
                                this.emoji.add(str3);
                                this.emojiTransforms.add(new Matrix(matrix2));
                                canvas2.drawText(str3, f11, f11, paint2);
                                canvas2.restore();
                                path2 = path;
                            } else {
                                canvas2 = canvas;
                                orCreateAndCache.transform(matrix2);
                                path2 = path;
                                path2.addPath(orCreateAndCache);
                            }
                        }
                        glyphContext = glyphContext;
                        length2 = length2;
                        matrix3 = matrix3;
                        glyphPathBag = glyphPathBag3;
                        this = this;
                        d11 = d11;
                        path2 = path;
                        paint2 = paint;
                        paint3 = paint2;
                        path = path2;
                        glyphPathBag3 = glyphPathBag;
                        canvas3 = canvas2;
                        i14 = i18 + 1;
                        tSpanView = this;
                        d11 = d11;
                        matrix3 = matrix3;
                        glyphContext = glyphContext;
                        length2 = length2;
                    } else {
                        canvas2 = canvas3;
                        glyphContext = glyphContext;
                        length2 = length2;
                        matrix3 = matrix3;
                        glyphPathBag = glyphPathBag3;
                        this = this;
                        d11 = d11;
                        path2 = path;
                        paint2 = paint;
                    }
                    paint3 = paint2;
                    path = path2;
                    glyphPathBag3 = glyphPathBag;
                    canvas3 = canvas2;
                    i14 = i18 + 1;
                    tSpanView = this;
                    d11 = d11;
                    matrix3 = matrix3;
                    glyphContext = glyphContext;
                    length2 = length2;
                }
                return path;
            }
            tSpanView = this;
            fArr2 = fArr;
            z11 = z18;
            pathMeasure3 = pathMeasure2;
            d11 = length;
            d12 = fontSize;
            d13 = subtreeTextChunksTotalAdvance;
            glyphContext = textRootGlyphContext;
            i11 = 1;
            d14 = textAnchorOffset;
            z12 = false;
            d15 = d11;
            sVGLength = tSpanView.mTextLength;
            d16 = 1.0d;
            if (sVGLength != null) {
                dFromRelative2 = PropHelper.fromRelative(sVGLength, canvas3.getWidth(), 0.0d, tSpanView.mScale, d12);
                if (dFromRelative2 >= 0.0d) {
                    throw new IllegalArgumentException("Negative textLength value");
                }
                if (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextLengthAdjust[tSpanView.mLengthAdjust.ordinal()] != 2) {
                    d39 += (dFromRelative2 - d13) / ((double) (length2 - 1));
                } else {
                    d16 = dFromRelative2 / d13;
                }
            }
            d17 = i11;
            z13 = z12;
            Paint.FontMetrics fontMetrics4 = paint3.getFontMetrics();
            z14 = z17;
            d18 = fontMetrics4.descent;
            path = path3;
            float f19 = fontMetrics4.leading;
            i12 = i11;
            d19 = d16 * d17;
            d20 = ((double) f19) + d18;
            d21 = (-fontMetrics4.ascent) + f19;
            dFromRelative = -fontMetrics4.top;
            d22 = dFromRelative + d20;
            baselineShift = tSpanView.getBaselineShift();
            alignmentBaseline = tSpanView.getAlignmentBaseline();
            if (alignmentBaseline != null) {
                switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$AlignmentBaseline[alignmentBaseline.ordinal()]) {
                    case 2:
                    case 3:
                    case 4:
                    case 6:
                        i13 = 0;
                        dFromRelative = -d18;
                        break;
                    case 5:
                        i13 = 0;
                        dFromRelative = 0.0d;
                        break;
                    case 7:
                        Rect rect4 = new Rect();
                        paint3.getTextBounds("x", 0, 1, rect4);
                        dFromRelative = ((double) rect4.height()) / 2.0d;
                        i13 = 0;
                        break;
                    case 8:
                        dFromRelative = (d21 - d18) / 2.0d;
                        i13 = 0;
                        break;
                    case Spacing.BLOCK /* 9 */:
                        d32 = 0.5d;
                        dFromRelative = d32 * d21;
                        i13 = 0;
                        break;
                    case Spacing.BLOCK_END /* 10 */:
                        d32 = 0.8d;
                        dFromRelative = d32 * d21;
                        i13 = 0;
                        break;
                    case Spacing.BLOCK_START /* 11 */:
                    case 12:
                    case 13:
                        dFromRelative = d21;
                        i13 = 0;
                        break;
                    case 14:
                        dFromRelative = d20;
                        i13 = 0;
                        break;
                    case SentryLockReason.ANY /* 15 */:
                        dFromRelative = d22 / 2.0d;
                        i13 = 0;
                        break;
                    case 16:
                        i13 = 0;
                        break;
                    default:
                        dFromRelative = 0.0d;
                        i13 = 0;
                        break;
                }
            } else {
                i13 = 0;
                dFromRelative = 0.0d;
            }
            if (baselineShift == null) {
                d23 = dFromRelative;
            } else {
                d23 = dFromRelative;
            }
            matrix = new Matrix();
            matrix2 = new Matrix();
            matrix3 = new Matrix();
            fArr3 = new float[9];
            fArr4 = new float[9];
            i14 = i13;
            while (i14 < length2) {
                c10 = charArray[i14];
                strValueOf = String.valueOf(c10);
                z15 = zArr[i14];
                if (z15) {
                    strValueOf = "";
                    i16 = i13;
                    f10 = 0.0f;
                } else {
                    i15 = i14;
                    i16 = i13;
                    f10 = 0.0f;
                    while (true) {
                        i17 = i15 + 1;
                        if (i17 >= length2) {
                        }
                        strValueOf = strValueOf + charArray[i17];
                        zArr[i17] = true;
                        i15 = i17;
                        i16 = 1;
                    }
                }
                i18 = i14;
                dMeasureText = ((double) paint3.measureText(strValueOf)) * d16;
                if (!z11) {
                    d10 = (((double) fArr2[i18]) * d16) - dMeasureText;
                }
                if (c10 == ' ') {
                    i19 = 1;
                } else {
                    i19 = i13;
                }
                if (i19 != 0) {
                    d24 = d38;
                } else {
                    d24 = 0.0d;
                }
                d25 = dMeasureText + d24 + d39;
                if (z15) {
                    d26 = 0.0d;
                } else {
                    d26 = d10 + d25;
                }
                dNextX = glyphContext.nextX(d26);
                dNextY = glyphContext.nextY();
                dNextDeltaX = glyphContext.nextDeltaX();
                dNextDeltaY = glyphContext.nextDeltaY();
                str2 = strValueOf;
                dNextRotation = glyphContext.nextRotation();
                if (z15) {
                    if (i19 != 0) {
                        canvas2 = canvas3;
                    } else {
                        d27 = dMeasureText * d17;
                        d28 = (d14 + ((dNextX + dNextDeltaX) * d17)) - (d25 * d17);
                        if (z14) {
                            d29 = d28 + d27;
                            d30 = d27 / 2.0d;
                            d31 = d28 + d30;
                            if (d31 <= d15) {
                                if (z13) {
                                    pathMeasure3.getMatrix((float) d31, matrix2, 3);
                                    length2 = length2;
                                } else {
                                    if (d28 < 0.0d) {
                                        float f110 = f10;
                                        pathMeasure3.getMatrix(f110, matrix, 3);
                                        matrix.preTranslate((float) d28, f110);
                                        i20 = 1;
                                    } else {
                                        i20 = 1;
                                        pathMeasure3.getMatrix((float) d28, matrix, 1);
                                    }
                                    pathMeasure3.getMatrix((float) d31, matrix2, i20);
                                    if (d29 > d11) {
                                        pathMeasure3.getMatrix((float) d11, matrix3, 3);
                                        matrix3.preTranslate((float) (d29 - d11), 0.0f);
                                    } else {
                                        pathMeasure3.getMatrix((float) d29, matrix3, i20);
                                    }
                                    matrix.getValues(fArr3);
                                    matrix3.getValues(fArr4);
                                    matrix2.preRotate((float) (Math.atan2(((double) fArr4[5]) - ((double) fArr3[5]), ((double) fArr4[2]) - ((double) fArr3[2])) * radToDeg * d17));
                                }
                                matrix2.preTranslate((float) (-d30), (float) (dNextDeltaY + d23));
                                d19 = d19;
                                i12 = i12;
                                matrix2.preScale((float) d19, i12);
                                matrix2.postTranslate(0.0f, (float) dNextY);
                            }
                            canvas2 = canvas;
                        } else {
                            length2 = length2;
                            i12 = i12;
                            d19 = d19;
                            matrix2.setTranslate((float) d28, (float) (dNextY + dNextDeltaY + d23));
                        }
                        matrix2.preRotate((float) dNextRotation);
                        if (i16 != 0) {
                            Path path7 = new Path();
                            f11 = 0.0f;
                            str3 = str2;
                            paint2 = paint;
                            paint2.getTextPath(str3, 0, str2.length(), 0.0f, 0.0f, path7);
                            orCreateAndCache = path7;
                            glyphPathBag = glyphPathBag3;
                        } else {
                            glyphPathBag = glyphPathBag3;
                            str3 = str2;
                            paint2 = paint;
                            f11 = 0.0f;
                            orCreateAndCache = glyphPathBag.getOrCreateAndCache(c10, str3);
                        }
                        rectF = new RectF();
                        orCreateAndCache.computeBounds(rectF, true);
                        if (rectF.width() == f11) {
                            canvas.save();
                            canvas2 = canvas;
                            canvas2.concat(matrix2);
                            this.emoji.add(str3);
                            this.emojiTransforms.add(new Matrix(matrix2));
                            canvas2.drawText(str3, f11, f11, paint2);
                            canvas2.restore();
                            path2 = path;
                        } else {
                            canvas2 = canvas;
                            orCreateAndCache.transform(matrix2);
                            path2 = path;
                            path2.addPath(orCreateAndCache);
                        }
                    }
                    glyphContext = glyphContext;
                    length2 = length2;
                    matrix3 = matrix3;
                    glyphPathBag = glyphPathBag3;
                    this = this;
                    d11 = d11;
                    path2 = path;
                    paint2 = paint;
                    paint3 = paint2;
                    path = path2;
                    glyphPathBag3 = glyphPathBag;
                    canvas3 = canvas2;
                    i14 = i18 + 1;
                    tSpanView = this;
                    d11 = d11;
                    matrix3 = matrix3;
                    glyphContext = glyphContext;
                    length2 = length2;
                } else {
                    canvas2 = canvas3;
                    glyphContext = glyphContext;
                    length2 = length2;
                    matrix3 = matrix3;
                    glyphPathBag = glyphPathBag3;
                    this = this;
                    d11 = d11;
                    path2 = path;
                    paint2 = paint;
                }
                paint3 = paint2;
                path = path2;
                glyphPathBag3 = glyphPathBag;
                canvas3 = canvas2;
                i14 = i18 + 1;
                tSpanView = this;
                d11 = d11;
                matrix3 = matrix3;
                glyphContext = glyphContext;
                length2 = length2;
            }
            return path;
        }
        return path3;
    }

    private StaticLayout getStaticLayout(TextPaint textPaint, Layout.Alignment alignment, boolean z10, SpannableString spannableString, int i10) {
        return StaticLayout.Builder.obtain(spannableString, 0, spannableString.length(), textPaint, i10).setAlignment(alignment).setLineSpacing(0.0f, 1.0f).setIncludePad(z10).setBreakStrategy(1).setHyphenationFrequency(1).build();
    }

    private double getTextAnchorOffset(TextProperties.TextAnchor textAnchor, double d10) {
        int i10 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
        if (i10 == 2) {
            return (-d10) / 2.0d;
        }
        if (i10 != 3) {
            return 0.0d;
        }
        return -d10;
    }

    private void setupTextPath() {
        for (ViewParent parent = getParent(); parent != null; parent = parent.getParent()) {
            if (parent.getClass() == TextPathView.class) {
                this.textPath = (TextPathView) parent;
                return;
            } else {
                if (!(parent instanceof TextView)) {
                    return;
                }
            }
        }
    }

    public static String visualToLogical(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Bidi bidi = new Bidi(str, -2);
        if (bidi.isLeftToRight()) {
            return str;
        }
        int runCount = bidi.getRunCount();
        byte[] bArr = new byte[runCount];
        Integer[] numArr = new Integer[runCount];
        for (int i10 = 0; i10 < runCount; i10++) {
            bArr[i10] = (byte) bidi.getRunLevel(i10);
            numArr[i10] = Integer.valueOf(i10);
        }
        Bidi.reorderVisually(bArr, 0, numArr, 0, runCount);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < runCount; i11++) {
            int iIntValue = numArr[i11].intValue();
            int runStart = bidi.getRunStart(iIntValue);
            int runLimit = bidi.getRunLimit(iIntValue);
            if ((bArr[iIntValue] & 1) != 0) {
                while (true) {
                    runLimit--;
                    if (runLimit >= runStart) {
                        sb2.append(str.charAt(runLimit));
                    }
                }
            } else {
                sb2.append((CharSequence) str, runStart, runLimit);
            }
        }
        return sb2.toString();
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.VirtualView
    void clearCache() {
        this.mCachedPath = null;
        super.clearCache();
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    void draw(Canvas canvas, Paint paint, float f10) {
        if (this.mContent == null) {
            clip(canvas, paint);
            drawGroup(canvas, paint, f10);
            return;
        }
        SVGLength sVGLength = this.mInlineSize;
        if (sVGLength != null && sVGLength.value != 0.0d) {
            if (setupFillPaint(paint, this.fillOpacity * f10)) {
                drawWrappedText(canvas, paint);
            }
            if (setupStrokePaint(paint, f10 * this.strokeOpacity)) {
                drawWrappedText(canvas, paint);
                return;
            }
            return;
        }
        int size = this.emoji.size();
        if (size > 0) {
            applyTextPropertiesToPaint(paint, getTextRootGlyphContext().getFont());
            for (int i10 = 0; i10 < size; i10++) {
                String str = this.emoji.get(i10);
                Matrix matrix = this.emojiTransforms.get(i10);
                canvas.save();
                canvas.concat(matrix);
                canvas.drawText(str, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
        drawPath(canvas, paint, f10);
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    Path getPath(Canvas canvas, Paint paint) {
        Path path = this.mCachedPath;
        if (path != null) {
            return path;
        }
        if (this.mContent == null) {
            Path groupPath = getGroupPath(canvas, paint);
            this.mCachedPath = groupPath;
            return groupPath;
        }
        setupTextPath();
        pushGlyphContext();
        this.mCachedPath = getLinePath(visualToLogical(this.mContent), paint, canvas);
        popGlyphContext();
        return this.mCachedPath;
    }

    @Override // com.horcrux.svg.TextView
    double getSubtreeTextChunksTotalAdvance(Paint paint) {
        if (!Double.isNaN(this.cachedAdvance)) {
            return this.cachedAdvance;
        }
        String str = this.mContent;
        double subtreeTextChunksTotalAdvance = 0.0d;
        if (str == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (childAt instanceof TextView) {
                    subtreeTextChunksTotalAdvance += ((TextView) childAt).getSubtreeTextChunksTotalAdvance(paint);
                }
            }
            this.cachedAdvance = subtreeTextChunksTotalAdvance;
            return subtreeTextChunksTotalAdvance;
        }
        if (str.length() == 0) {
            this.cachedAdvance = 0.0d;
            return 0.0d;
        }
        FontData font = getTextRootGlyphContext().getFont();
        applyTextPropertiesToPaint(paint, font);
        applySpacingAndFeatures(paint, font);
        double dMeasureText = paint.measureText(str);
        this.cachedAdvance = dMeasureText;
        return dMeasureText;
    }

    @Override // com.horcrux.svg.GroupView, com.horcrux.svg.RenderableView, com.horcrux.svg.VirtualView
    int hitTest(float[] fArr) {
        Region region;
        if (this.mContent == null) {
            return super.hitTest(fArr);
        }
        if (this.mPath != null && this.mInvertible) {
            float[] fArr2 = new float[2];
            this.mInvMatrix.mapPoints(fArr2, fArr);
            this.mInvTransform.mapPoints(fArr2);
            int iRound = Math.round(fArr2[0]);
            int iRound2 = Math.round(fArr2[1]);
            initBounds();
            Region region2 = this.mRegion;
            if ((region2 != null && region2.contains(iRound, iRound2)) || ((region = this.mStrokeRegion) != null && region.contains(iRound, iRound2))) {
                if (getClipPath() == null || this.mClipRegion.contains(iRound, iRound2)) {
                    return getId();
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // com.horcrux.svg.TextView, com.horcrux.svg.VirtualView, android.view.View
    public void invalidate() {
        this.mCachedPath = null;
        super.invalidate();
    }

    public void setContent(String str) {
        this.mContent = str;
        invalidate();
    }
}
