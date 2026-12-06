package com.horcrux.svg;

import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.ViewProps;

/* JADX INFO: loaded from: classes2.dex */
class FontData {
    static final double DEFAULT_FONT_SIZE = 12.0d;
    private static final double DEFAULT_KERNING = 0.0d;
    private static final double DEFAULT_LETTER_SPACING = 0.0d;
    private static final double DEFAULT_WORD_SPACING = 0.0d;
    static final FontData Defaults = new FontData();
    private static final String FONT_DATA = "fontData";
    private static final String FONT_FEATURE_SETTINGS = "fontFeatureSettings";
    private static final String FONT_VARIANT_LIGATURES = "fontVariantLigatures";
    private static final String FONT_VARIATION_SETTINGS = "fontVariationSettings";
    private static final String KERNING = "kerning";
    private static final String LETTER_SPACING = "letterSpacing";
    private static final String TEXT_ANCHOR = "textAnchor";
    private static final String TEXT_DECORATION = "textDecoration";
    private static final String WORD_SPACING = "wordSpacing";
    int absoluteFontWeight;
    final ReadableMap fontData;
    final String fontFamily;
    final String fontFeatureSettings;
    final double fontSize;
    final TextProperties.FontStyle fontStyle;
    final TextProperties.FontVariantLigatures fontVariantLigatures;
    final String fontVariationSettings;
    TextProperties.FontWeight fontWeight;
    final double kerning;
    final double letterSpacing;
    final boolean manualKerning;
    final TextProperties.TextAnchor textAnchor;
    private final TextProperties.TextDecoration textDecoration;
    final double wordSpacing;

    static class AbsoluteFontWeight {
        private static final TextProperties.FontWeight[] WEIGHTS;
        private static final int[] absoluteFontWeights;
        static final int normal = 400;

        static {
            TextProperties.FontWeight fontWeight = TextProperties.FontWeight.w100;
            TextProperties.FontWeight fontWeight2 = TextProperties.FontWeight.w200;
            TextProperties.FontWeight fontWeight3 = TextProperties.FontWeight.w300;
            TextProperties.FontWeight fontWeight4 = TextProperties.FontWeight.Normal;
            TextProperties.FontWeight fontWeight5 = TextProperties.FontWeight.w500;
            TextProperties.FontWeight fontWeight6 = TextProperties.FontWeight.w600;
            TextProperties.FontWeight fontWeight7 = TextProperties.FontWeight.Bold;
            TextProperties.FontWeight fontWeight8 = TextProperties.FontWeight.w800;
            TextProperties.FontWeight fontWeight9 = TextProperties.FontWeight.w900;
            WEIGHTS = new TextProperties.FontWeight[]{fontWeight, fontWeight, fontWeight2, fontWeight3, fontWeight4, fontWeight5, fontWeight6, fontWeight7, fontWeight8, fontWeight9, fontWeight9};
            absoluteFontWeights = new int[]{400, ReactFontManager.TypefaceStyle.BOLD, 100, 200, 300, 400, 500, 600, ReactFontManager.TypefaceStyle.BOLD, 800, 900};
        }

        AbsoluteFontWeight() {
        }

        private static int bolder(int i10) {
            if (i10 < 350) {
                return 400;
            }
            if (i10 < 550) {
                return ReactFontManager.TypefaceStyle.BOLD;
            }
            if (i10 < 900) {
                return 900;
            }
            return i10;
        }

        static int from(TextProperties.FontWeight fontWeight, FontData fontData) {
            if (fontWeight == TextProperties.FontWeight.Bolder) {
                return bolder(fontData.absoluteFontWeight);
            }
            return fontWeight == TextProperties.FontWeight.Lighter ? lighter(fontData.absoluteFontWeight) : absoluteFontWeights[fontWeight.ordinal()];
        }

        private static int lighter(int i10) {
            if (i10 < 100) {
                return i10;
            }
            if (i10 < 550) {
                return 100;
            }
            if (i10 < 750) {
                return 400;
            }
            return ReactFontManager.TypefaceStyle.BOLD;
        }

        static TextProperties.FontWeight nearestFontWeight(int i10) {
            return WEIGHTS[Math.round(i10 / 100.0f)];
        }
    }

    private FontData() {
        this.fontData = null;
        this.fontFamily = "";
        this.fontStyle = TextProperties.FontStyle.normal;
        this.fontWeight = TextProperties.FontWeight.Normal;
        this.absoluteFontWeight = 400;
        this.fontFeatureSettings = "";
        this.fontVariationSettings = "";
        this.fontVariantLigatures = TextProperties.FontVariantLigatures.normal;
        this.textAnchor = TextProperties.TextAnchor.start;
        this.textDecoration = TextProperties.TextDecoration.None;
        this.manualKerning = false;
        this.kerning = 0.0d;
        this.fontSize = 12.0d;
        this.wordSpacing = 0.0d;
        this.letterSpacing = 0.0d;
    }

    private void handleNumericWeight(FontData fontData, double d10) {
        long jRound = Math.round(d10);
        if (jRound < 1 || jRound > 1000) {
            setInheritedWeight(fontData);
            return;
        }
        int i10 = (int) jRound;
        this.absoluteFontWeight = i10;
        this.fontWeight = AbsoluteFontWeight.nearestFontWeight(i10);
    }

    private void setInheritedWeight(FontData fontData) {
        this.absoluteFontWeight = fontData.absoluteFontWeight;
        this.fontWeight = fontData.fontWeight;
    }

    private double toAbsolute(ReadableMap readableMap, String str, double d10, double d11, double d12) {
        return readableMap.getType(str) == ReadableType.Number ? readableMap.getDouble(str) : PropHelper.fromRelative(readableMap.getString(str), d12, d10, d11);
    }

    FontData(ReadableMap readableMap, FontData fontData, double d10) {
        String string;
        String string2;
        TextProperties.FontVariantLigatures fontVariantLigaturesValueOf;
        TextProperties.TextAnchor textAnchorValueOf;
        TextProperties.TextDecoration textDecoration;
        double absolute;
        double absolute2;
        double d11 = fontData.fontSize;
        if (readableMap.hasKey(ViewProps.FONT_SIZE)) {
            this.fontSize = toAbsolute(readableMap, ViewProps.FONT_SIZE, 1.0d, d11, d11);
        } else {
            this.fontSize = d11;
        }
        if (readableMap.hasKey(ViewProps.FONT_WEIGHT)) {
            if (readableMap.getType(ViewProps.FONT_WEIGHT) == ReadableType.Number) {
                handleNumericWeight(fontData, readableMap.getDouble(ViewProps.FONT_WEIGHT));
            } else {
                String string3 = readableMap.getString(ViewProps.FONT_WEIGHT);
                if (TextProperties.FontWeight.hasEnum(string3)) {
                    int iFrom = AbsoluteFontWeight.from(TextProperties.FontWeight.get(string3), fontData);
                    this.absoluteFontWeight = iFrom;
                    this.fontWeight = AbsoluteFontWeight.nearestFontWeight(iFrom);
                } else if (string3 != null) {
                    handleNumericWeight(fontData, Double.parseDouble(string3));
                } else {
                    setInheritedWeight(fontData);
                }
            }
        } else {
            setInheritedWeight(fontData);
        }
        this.fontData = readableMap.hasKey(FONT_DATA) ? readableMap.getMap(FONT_DATA) : fontData.fontData;
        this.fontFamily = readableMap.hasKey(ViewProps.FONT_FAMILY) ? readableMap.getString(ViewProps.FONT_FAMILY) : fontData.fontFamily;
        this.fontStyle = readableMap.hasKey(ViewProps.FONT_STYLE) ? TextProperties.FontStyle.valueOf(readableMap.getString(ViewProps.FONT_STYLE)) : fontData.fontStyle;
        if (readableMap.hasKey(FONT_FEATURE_SETTINGS)) {
            string = readableMap.getString(FONT_FEATURE_SETTINGS);
        } else {
            string = fontData.fontFeatureSettings;
        }
        this.fontFeatureSettings = string;
        if (readableMap.hasKey(FONT_VARIATION_SETTINGS)) {
            string2 = readableMap.getString(FONT_VARIATION_SETTINGS);
        } else {
            string2 = fontData.fontVariationSettings;
        }
        this.fontVariationSettings = string2;
        if (readableMap.hasKey(FONT_VARIANT_LIGATURES)) {
            fontVariantLigaturesValueOf = TextProperties.FontVariantLigatures.valueOf(readableMap.getString(FONT_VARIANT_LIGATURES));
        } else {
            fontVariantLigaturesValueOf = fontData.fontVariantLigatures;
        }
        this.fontVariantLigatures = fontVariantLigaturesValueOf;
        if (readableMap.hasKey(TEXT_ANCHOR)) {
            textAnchorValueOf = TextProperties.TextAnchor.valueOf(readableMap.getString(TEXT_ANCHOR));
        } else {
            textAnchorValueOf = fontData.textAnchor;
        }
        this.textAnchor = textAnchorValueOf;
        if (readableMap.hasKey(TEXT_DECORATION)) {
            textDecoration = TextProperties.TextDecoration.getEnum(readableMap.getString(TEXT_DECORATION));
        } else {
            textDecoration = fontData.textDecoration;
        }
        this.textDecoration = textDecoration;
        boolean zHasKey = readableMap.hasKey(KERNING);
        this.manualKerning = zHasKey || fontData.manualKerning;
        this.kerning = zHasKey ? toAbsolute(readableMap, KERNING, d10, this.fontSize, 0.0d) : fontData.kerning;
        if (readableMap.hasKey(WORD_SPACING)) {
            absolute = toAbsolute(readableMap, WORD_SPACING, d10, this.fontSize, 0.0d);
        } else {
            absolute = fontData.wordSpacing;
        }
        this.wordSpacing = absolute;
        if (readableMap.hasKey("letterSpacing")) {
            absolute2 = toAbsolute(readableMap, "letterSpacing", d10, this.fontSize, 0.0d);
        } else {
            absolute2 = fontData.letterSpacing;
        }
        this.letterSpacing = absolute2;
    }
}
