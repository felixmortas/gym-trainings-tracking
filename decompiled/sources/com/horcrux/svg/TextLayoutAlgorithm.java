package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class TextLayoutAlgorithm {

    /* JADX INFO: renamed from: com.horcrux.svg.TextLayoutAlgorithm$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor;

        static {
            int[] iArr = new int[TextProperties.TextAnchor.values().length];
            $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor = iArr;
            try {
                iArr[TextProperties.TextAnchor.start.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.middle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[TextProperties.TextAnchor.end.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: com.horcrux.svg.TextLayoutAlgorithm$1CharacterPositioningResolver, reason: invalid class name */
    class C1CharacterPositioningResolver {
        private int global;
        private boolean horizontal;
        private boolean in_text_path;
        private String[] resolve_dx;
        private String[] resolve_dy;
        private String[] resolve_x;
        private String[] resolve_y;
        private CharacterInformation[] result;

        private void resolveCharacterPositioning(TextView textView) {
            boolean z10 = false;
            if (textView.getClass() != TextView.class && textView.getClass() != TSpanView.class) {
                if (textView.getClass() == TextPathView.class) {
                    this.result[this.global].anchoredChunk = true;
                    this.in_text_path = true;
                    for (int i10 = 0; i10 < textView.getChildCount(); i10++) {
                        resolveCharacterPositioning((TextView) textView.getChildAt(i10));
                    }
                    if (textView instanceof TextPathView) {
                        this.in_text_path = false;
                        return;
                    }
                    return;
                }
                return;
            }
            int i11 = this.global;
            String[] strArr = new String[0];
            String[] strArr2 = new String[0];
            String[] strArr3 = new String[0];
            String[] strArr4 = new String[0];
            double[] dArr = new double[0];
            int iMax = !this.in_text_path ? Math.max(0, 0) : 0;
            String str = ((TSpanView) textView).mContent;
            int length = str == null ? 0 : str.length();
            int i12 = 0;
            int i13 = 0;
            while (i12 < length) {
                CharacterInformation[] characterInformationArr = this.result;
                int i14 = i11 + i12;
                CharacterInformation characterInformation = characterInformationArr[i14];
                if (characterInformation.addressable) {
                    characterInformation.anchoredChunk = i13 < iMax ? true : z10;
                    if (i13 < 0) {
                        this.resolve_x[i14] = strArr[i13];
                    }
                    boolean z11 = this.in_text_path;
                    if (z11 && !this.horizontal) {
                        this.resolve_x[i11] = "";
                    }
                    if (i13 < 0) {
                        this.resolve_y[i14] = strArr2[i13];
                    }
                    if (z11 && this.horizontal) {
                        this.resolve_y[i11] = "";
                    }
                    if (i13 < 0) {
                        this.resolve_dx[i14] = strArr3[i13];
                    }
                    if (i13 < 0) {
                        this.resolve_dy[i14] = strArr4[i13];
                    }
                    if (i13 < 0) {
                        characterInformationArr[i14].rotate = dArr[i13];
                    }
                }
                i13++;
                i12++;
                z10 = false;
            }
        }

        private C1CharacterPositioningResolver(CharacterInformation[] characterInformationArr, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4) {
            this.global = 0;
            this.horizontal = true;
            this.in_text_path = false;
            this.result = characterInformationArr;
            this.resolve_x = strArr;
            this.resolve_y = strArr2;
            this.resolve_dx = strArr3;
            this.resolve_dy = strArr4;
        }
    }

    class CharacterInformation {
        double advance;
        char character;
        TextView element;
        int index;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        double f23600x = 0.0d;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        double f23601y = 0.0d;
        double rotate = 0.0d;
        boolean hidden = false;
        boolean middle = false;
        boolean resolved = false;
        boolean xSpecified = false;
        boolean ySpecified = false;
        boolean addressable = true;
        boolean anchoredChunk = false;
        boolean rotateSpecified = false;
        boolean firstCharacterInResolvedDescendant = false;

        CharacterInformation(int i10, char c10) {
            this.index = i10;
            this.character = c10;
        }
    }

    class LayoutInput {
        boolean horizontal;
        TextView text;

        LayoutInput() {
        }
    }

    TextLayoutAlgorithm() {
    }

    private void getSubTreeTypographicCharacterPositions(ArrayList<TextPathView> arrayList, ArrayList<TextView> arrayList2, StringBuilder sb2, View view, TextPathView textPathView) {
        int i10 = 0;
        if (!(view instanceof TSpanView)) {
            TextPathView textPathView2 = view instanceof TextPathView ? (TextPathView) view : textPathView;
            while (i10 < textPathView2.getChildCount()) {
                getSubTreeTypographicCharacterPositions(arrayList, arrayList2, sb2, textPathView2.getChildAt(i10), textPathView2);
                i10++;
            }
            return;
        }
        TSpanView tSpanView = (TSpanView) view;
        String str = tSpanView.mContent;
        if (str == null) {
            while (i10 < tSpanView.getChildCount()) {
                getSubTreeTypographicCharacterPositions(arrayList, arrayList2, sb2, tSpanView.getChildAt(i10), textPathView);
                i10++;
            }
        } else {
            while (i10 < str.length()) {
                arrayList2.add(tSpanView);
                arrayList.add(textPathView);
                i10++;
            }
            sb2.append(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:127:0x028c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [com.horcrux.svg.TextLayoutAlgorithm$1TextLengthResolver] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [android.graphics.Canvas, android.graphics.Paint] */
    /* JADX WARN: Type inference failed for: r4v7 */
    CharacterInformation[] layoutText(LayoutInput layoutInput) {
        int i10;
        boolean z10;
        boolean z11;
        Object obj;
        boolean z12;
        boolean z13;
        boolean z14;
        double d10;
        char c10;
        double d11;
        int i11;
        int i12 = 1;
        TextView textView = layoutInput.text;
        StringBuilder sb2 = new StringBuilder();
        ArrayList<TextView> arrayList = new ArrayList<>();
        ArrayList<TextPathView> arrayList2 = new ArrayList<>();
        getSubTreeTypographicCharacterPositions(arrayList2, arrayList, sb2, textView, null);
        char[] charArray = sb2.toString().toCharArray();
        int length = charArray.length;
        final CharacterInformation[] characterInformationArr = new CharacterInformation[length];
        for (int i13 = 0; i13 < length; i13++) {
            characterInformationArr[i13] = new CharacterInformation(i13, charArray[i13]);
        }
        if (length != 0) {
            PointF[] pointFArr = new PointF[length];
            for (int i14 = 0; i14 < length; i14++) {
                pointFArr[i14] = new PointF(0.0f, 0.0f);
            }
            int i15 = 0;
            while (i15 < length) {
                CharacterInformation characterInformation = characterInformationArr[i15];
                characterInformation.addressable = true;
                characterInformation.middle = false;
                characterInformation.anchoredChunk = i15 == 0;
                pointFArr[i15].set(0.0f, 0.0f);
                i15++;
            }
            String[] strArr = new String[length];
            String[] strArr2 = new String[length];
            new C1CharacterPositioningResolver(characterInformationArr, strArr, strArr2, new String[length], new String[length]);
            PointF pointF = new PointF(0.0f, 0.0f);
            int i16 = 0;
            while (i16 < length) {
                if (strArr[i16].equals("")) {
                    strArr[i16] = "0";
                }
                if (strArr2[i16].equals("")) {
                    strArr2[i16] = "0";
                }
                pointF.x += Float.parseFloat(strArr[i16]);
                float f10 = pointF.y + Float.parseFloat(strArr2[i16]);
                pointF.y = f10;
                CharacterInformation characterInformation2 = characterInformationArr[i16];
                PointF pointF2 = pointFArr[i16];
                characterInformation2.f23600x = pointF2.x + pointF.x;
                characterInformation2.f23601y = pointF2.y + f10;
                i16++;
                strArr = strArr;
                i12 = i12;
                strArr2 = strArr2;
            }
            String[] strArr3 = strArr;
            String[] strArr4 = strArr2;
            int i17 = i12;
            new Object() { // from class: com.horcrux.svg.TextLayoutAlgorithm.1TextLengthResolver
                int global;

                /* JADX INFO: Access modifiers changed from: private */
                public void resolveTextLength(TextView textView2) {
                    Class<?> cls = textView2.getClass();
                    boolean z15 = textView2.mTextLength != null;
                    if (cls == TSpanView.class && z15) {
                        TSpanView tSpanView = (TSpanView) textView2;
                        String str = tSpanView.mContent;
                        int i18 = this.global;
                        int length2 = (str == null ? 0 : str.length()) + i18;
                        double dMax = Double.NEGATIVE_INFINITY;
                        int i19 = i18;
                        double dMin = Double.POSITIVE_INFINITY;
                        while (i19 <= length2) {
                            CharacterInformation[] characterInformationArr2 = characterInformationArr;
                            CharacterInformation characterInformation3 = characterInformationArr2[i18];
                            if (characterInformation3.addressable) {
                                char c11 = characterInformation3.character;
                                if (c11 == '\n' || c11 == '\r') {
                                    return;
                                }
                                CharacterInformation characterInformation4 = characterInformationArr2[i19];
                                double d12 = characterInformation4.f23600x;
                                double d13 = characterInformation4.advance + d12;
                                dMin = Math.min(dMin, Math.min(d12, d13));
                                dMax = Math.max(dMax, Math.max(d12, d13));
                            }
                            i19++;
                            i18 = i18;
                        }
                        int i20 = i18;
                        if (dMin != Double.POSITIVE_INFINITY) {
                            double d14 = textView2.mTextLength.value - (dMax - dMin);
                            int length3 = 0;
                            int i21 = 0;
                            for (int i22 = 0; i22 < textView2.getChildCount(); i22++) {
                                if (((TextPathView) textView2.getChildAt(i22)).mTextLength == null) {
                                    String str2 = tSpanView.mContent;
                                    length3 += str2 == null ? 0 : str2.length();
                                } else {
                                    characterInformationArr[length3].firstCharacterInResolvedDescendant = true;
                                    i21++;
                                }
                            }
                            double d15 = d14 / ((double) (length3 + (i21 - 1)));
                            double d16 = 0.0d;
                            for (int i23 = i20; i23 <= length2; i23++) {
                                CharacterInformation characterInformation5 = characterInformationArr[i23];
                                characterInformation5.f23600x += d16;
                                if (!characterInformation5.middle && (!characterInformation5.resolved || characterInformation5.firstCharacterInResolvedDescendant)) {
                                    d16 += d15;
                                }
                            }
                        }
                    }
                }
            }.resolveTextLength(textView);
            pointF.set(0.0f, 0.0f);
            int i18 = i17;
            while (i18 < length) {
                String str = strArr3[i18];
                if (str != null) {
                    pointF.x = (float) (Double.parseDouble(str) - characterInformationArr[i18].f23600x);
                }
                String str2 = strArr4[i18];
                if (str2 != null) {
                    pointF.y = (float) (Double.parseDouble(str2) - characterInformationArr[i18].f23601y);
                }
                CharacterInformation characterInformation3 = characterInformationArr[i18];
                characterInformation3.f23600x += (double) pointF.x;
                characterInformation3.f23601y += (double) pointF.y;
                if (characterInformation3.middle && characterInformation3.anchoredChunk) {
                    characterInformation3.anchoredChunk = false;
                }
                i18++;
                if (i18 < length) {
                    characterInformationArr[i18].anchoredChunk = i17;
                }
                i17 = 1;
            }
            int i19 = 0;
            int i20 = 0;
            double dMin = Double.POSITIVE_INFINITY;
            double dMax = Double.NEGATIVE_INFINITY;
            double d12 = Double.POSITIVE_INFINITY;
            double d13 = Double.NEGATIVE_INFINITY;
            while (i19 < length) {
                CharacterInformation characterInformation4 = characterInformationArr[i19];
                if (characterInformation4.addressable) {
                    if (characterInformation4.anchoredChunk) {
                        d12 = dMin;
                        d13 = dMax;
                        dMin = Double.POSITIVE_INFINITY;
                        dMax = Double.NEGATIVE_INFINITY;
                    }
                    double d14 = characterInformation4.f23600x;
                    double d15 = characterInformation4.advance + d14;
                    dMin = Math.min(dMin, Math.min(d14, d15));
                    dMax = Math.max(dMax, Math.max(d14, d15));
                    if (i19 <= 0 || !characterInformationArr[i19].anchoredChunk || d12 == Double.POSITIVE_INFINITY) {
                        i11 = 1;
                        if (i19 == length - 1) {
                        }
                    } else {
                        i11 = 1;
                    }
                    TextProperties.TextAnchor textAnchor = TextProperties.TextAnchor.start;
                    TextProperties.Direction direction = TextProperties.Direction.ltr;
                    int i21 = length - 1;
                    if (i19 == i21) {
                        d12 = dMin;
                        d13 = dMax;
                    }
                    double d16 = characterInformationArr[i20].f23600x;
                    int i22 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor.ordinal()];
                    if (i22 == i11) {
                        d16 -= d12;
                    } else if (i22 == 2) {
                        d16 -= (d12 + d13) / 2.0d;
                    } else if (i22 == 3) {
                        d16 -= d13;
                    }
                    int i23 = i19 == i21 ? i19 : i19 - 1;
                    while (i20 <= i23) {
                        characterInformationArr[i20].f23600x += d16;
                        i20++;
                    }
                    i20 = i19;
                }
                i19++;
            }
            PointF pointF3 = new PointF(0.0f, 0.0f);
            PathMeasure pathMeasure = new PathMeasure();
            ?? r10 = 0;
            Path textPath = null;
            int i24 = 0;
            boolean z15 = false;
            boolean z16 = false;
            while (i24 < length) {
                TextPathView textPathView = arrayList2.get(i24);
                if (textPathView == 0 || !characterInformationArr[i24].addressable) {
                    i10 = i24;
                    z10 = z15;
                    z11 = z16;
                } else {
                    textPath = textPathView.getTextPath(r10, r10);
                    CharacterInformation characterInformation5 = characterInformationArr[i24];
                    if (characterInformation5.middle) {
                        i10 = i24;
                        z10 = z15;
                        CharacterInformation characterInformation6 = characterInformationArr[i10 - 1];
                        characterInformation5.f23600x = characterInformation6.f23600x;
                        characterInformation5.f23601y = characterInformation6.f23601y;
                        characterInformation5.rotate = characterInformation6.rotate;
                    } else {
                        textPathView.getSide();
                        TextProperties.TextPathSide textPathSide = TextProperties.TextPathSide.left;
                        pathMeasure.setPath(textPath, false);
                        double length2 = pathMeasure.getLength();
                        i10 = i24;
                        double d17 = textPathView.getStartOffset().value;
                        CharacterInformation characterInformation7 = characterInformationArr[i10];
                        double d18 = characterInformation7.advance;
                        double d19 = characterInformation7.f23600x;
                        double d20 = characterInformation7.f23601y;
                        double d21 = characterInformation7.rotate;
                        double d22 = d19 + (d18 / 2.0d) + d17;
                        if (!pathMeasure.isClosed() && (d22 < 0.0d || d22 > length2)) {
                            characterInformationArr[i10].hidden = true;
                        }
                        if (pathMeasure.isClosed()) {
                            TextProperties.TextAnchor textAnchor2 = TextProperties.TextAnchor.start;
                            TextProperties.Direction direction2 = TextProperties.Direction.ltr;
                            d10 = d22;
                            double d23 = characterInformationArr[i20].f23600x;
                            int i25 = AnonymousClass1.$SwitchMap$com$horcrux$svg$TextProperties$TextAnchor[textAnchor2.ordinal()];
                            if (i25 == 1) {
                                c10 = 1;
                                z10 = z15;
                                if (d10 < 0.0d || d10 > length2) {
                                    characterInformationArr[i10].hidden = true;
                                }
                            } else if (i25 != 2) {
                                if (i25 == 3) {
                                    z10 = z15;
                                    if (d10 < (-length2) || d10 > 0.0d) {
                                        c10 = 1;
                                        characterInformationArr[i10].hidden = true;
                                    }
                                }
                                c10 = 1;
                            } else {
                                z10 = z15;
                                if (d10 < (-length2) / 2.0d || d10 > length2 / 2.0d) {
                                    c10 = 1;
                                    characterInformationArr[i10].hidden = true;
                                } else {
                                    c10 = 1;
                                }
                            }
                            d11 = d10 % length2;
                            if (!characterInformationArr[i10].hidden) {
                                float[] fArr = new float[2];
                                pathMeasure.getPosTan((float) d11, new float[2], fArr);
                                double dAtan2 = Math.atan2(fArr[c10], fArr[0]) * 57.29577951308232d;
                                double d24 = 90.0d + dAtan2;
                                Math.cos(d24);
                                Math.sin(d24);
                                characterInformationArr[i10].rotate += dAtan2;
                            }
                        } else {
                            d10 = d22;
                        }
                        z10 = z15;
                        c10 = 1;
                        d11 = d10 % length2;
                        if (!characterInformationArr[i10].hidden) {
                            float[] fArr2 = new float[2];
                            pathMeasure.getPosTan((float) d11, new float[2], fArr2);
                            double dAtan3 = Math.atan2(fArr2[c10], fArr2[0]) * 57.29577951308232d;
                            double d25 = 90.0d + dAtan3;
                            Math.cos(d25);
                            Math.sin(d25);
                            characterInformationArr[i10].rotate += dAtan3;
                        }
                    }
                    z11 = true;
                }
                if (textPathView == 0 && characterInformationArr[i10].addressable) {
                    if (z11) {
                        z12 = false;
                        pathMeasure.setPath(textPath, false);
                        float[] fArr3 = new float[2];
                        obj = null;
                        pathMeasure.getPosTan(pathMeasure.getLength(), fArr3, null);
                        pointF3.set(fArr3[0], fArr3[1]);
                        z14 = false;
                        z13 = true;
                    } else {
                        z12 = false;
                        obj = null;
                        boolean z17 = z11;
                        z13 = z10;
                        z14 = z17;
                    }
                    if (z13) {
                        CharacterInformation characterInformation8 = characterInformationArr[i10];
                        if (characterInformation8.anchoredChunk) {
                            z15 = z12;
                            textPath = textPath;
                            z16 = z14;
                        } else {
                            characterInformation8.f23600x += (double) pointF3.x;
                            characterInformation8.f23601y += (double) pointF3.y;
                        }
                        i24 = i10 + 1;
                        r10 = obj;
                        textPath = textPath;
                    }
                    z16 = z14;
                    z15 = z13;
                } else {
                    textPath = textPath;
                    obj = null;
                    z15 = z10;
                    z16 = z11;
                }
                i24 = i10 + 1;
                r10 = obj;
                textPath = textPath;
            }
        }
        return characterInformationArr;
    }
}
