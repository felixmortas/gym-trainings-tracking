package com.facebook.react.uimanager;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.common.ReactConstants;

/* JADX INFO: loaded from: classes2.dex */
public class TransformHelper {
    private static ThreadLocal<double[]> sHelperMatrix = new ThreadLocal<double[]>() { // from class: com.facebook.react.uimanager.TransformHelper.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        public double[] initialValue() {
            return new double[16];
        }
    };

    /* JADX INFO: renamed from: com.facebook.react.uimanager.TransformHelper$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$facebook$react$bridge$ReadableType;

        static {
            int[] iArr = new int[ReadableType.values().length];
            $SwitchMap$com$facebook$react$bridge$ReadableType = iArr;
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.String.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static double convertToRadians(ReadableMap readableMap, String str) {
        double d10;
        boolean z10 = true;
        if (readableMap.getType(str) == ReadableType.String) {
            String string = readableMap.getString(str);
            if (string.endsWith("rad")) {
                string = string.substring(0, string.length() - 3);
            } else if (string.endsWith("deg")) {
                string = string.substring(0, string.length() - 3);
                z10 = false;
            }
            d10 = Float.parseFloat(string);
        } else {
            d10 = readableMap.getDouble(str);
        }
        return z10 ? d10 : MatrixMathHelper.degreesToRadians(d10);
    }

    private static float[] getTranslateForTransformOrigin(float f10, float f11, ReadableArray readableArray, boolean z10) {
        if (readableArray == null) {
            return null;
        }
        if (f11 == 0.0f && f10 == 0.0f) {
            return null;
        }
        float f12 = f10 / 2.0f;
        float f13 = f11 / 2.0f;
        float[] fArr = new float[3];
        fArr[0] = f12;
        fArr[1] = f13;
        fArr[2] = 0.0f;
        int i10 = 0;
        while (i10 < readableArray.size() && i10 < 3) {
            int i11 = AnonymousClass2.$SwitchMap$com$facebook$react$bridge$ReadableType[readableArray.getType(i10).ordinal()];
            if (i11 == 1) {
                fArr[i10] = (float) readableArray.getDouble(i10);
            } else if (i11 == 2 && z10) {
                String string = readableArray.getString(i10);
                if (string.endsWith("%")) {
                    fArr[i10] = ((i10 == 0 ? f10 : f11) * Float.parseFloat(string.substring(0, string.length() - 1))) / 100.0f;
                }
            }
            i10++;
        }
        return new float[]{(-f12) + fArr[0], (-f13) + fArr[1], fArr[2]};
    }

    private static double parseTranslateValue(String str, double d10) {
        try {
            return str.endsWith("%") ? (Double.parseDouble(str.substring(0, str.length() - 1)) * d10) / 100.0d : Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            p298w3.a.I(ReactConstants.TAG, "Invalid translate value: " + str);
            return 0.0d;
        }
    }

    @Deprecated(forRemoval = true, since = "0.75")
    public static void processTransform(ReadableArray readableArray, double[] dArr) {
        processTransform(readableArray, dArr, 0.0f, 0.0f, null, false);
    }

    @Deprecated(forRemoval = true, since = "0.75")
    public static void processTransform(ReadableArray readableArray, double[] dArr, float f10, float f11, ReadableArray readableArray2) {
        processTransform(readableArray, dArr, f10, f11, readableArray2, false);
    }

    public static void processTransform(ReadableArray readableArray, double[] dArr, float f10, float f11, ReadableArray readableArray2, boolean z10) {
        double translateValue;
        double translateValue2;
        double translateValue3;
        double translateValue4;
        double[] dArr2 = sHelperMatrix.get();
        MatrixMathHelper.resetIdentityMatrix(dArr);
        float[] translateForTransformOrigin = getTranslateForTransformOrigin(f10, f11, readableArray2, z10);
        int i10 = 0;
        if (translateForTransformOrigin != null) {
            MatrixMathHelper.resetIdentityMatrix(dArr2);
            MatrixMathHelper.applyTranslate3D(dArr2, translateForTransformOrigin[0], translateForTransformOrigin[1], translateForTransformOrigin[2]);
            MatrixMathHelper.multiplyInto(dArr, dArr, dArr2);
        }
        int i11 = 16;
        if (readableArray.size() == 16 && readableArray.getType(0) == ReadableType.Number) {
            MatrixMathHelper.resetIdentityMatrix(dArr2);
            for (int i12 = 0; i12 < readableArray.size(); i12++) {
                dArr2[i12] = readableArray.getDouble(i12);
            }
            MatrixMathHelper.multiplyInto(dArr, dArr, dArr2);
        } else {
            int size = readableArray.size();
            int i13 = 0;
            while (i13 < size) {
                ReadableMap map = readableArray.getMap(i13);
                String strNextKey = map.keySetIterator().nextKey();
                MatrixMathHelper.resetIdentityMatrix(dArr2);
                if ("matrix".equals(strNextKey)) {
                    ReadableArray array = map.getArray(strNextKey);
                    for (int i14 = i10; i14 < i11; i14++) {
                        dArr2[i14] = array.getDouble(i14);
                    }
                } else if ("perspective".equals(strNextKey)) {
                    MatrixMathHelper.applyPerspective(dArr2, map.getDouble(strNextKey));
                } else if ("rotateX".equals(strNextKey)) {
                    MatrixMathHelper.applyRotateX(dArr2, convertToRadians(map, strNextKey));
                } else if ("rotateY".equals(strNextKey)) {
                    MatrixMathHelper.applyRotateY(dArr2, convertToRadians(map, strNextKey));
                } else {
                    if (!"rotate".equals(strNextKey) && !"rotateZ".equals(strNextKey)) {
                        if ("scale".equals(strNextKey)) {
                            double d10 = map.getDouble(strNextKey);
                            MatrixMathHelper.applyScaleX(dArr2, d10);
                            MatrixMathHelper.applyScaleY(dArr2, d10);
                        } else if (ViewProps.SCALE_X.equals(strNextKey)) {
                            MatrixMathHelper.applyScaleX(dArr2, map.getDouble(strNextKey));
                        } else if (ViewProps.SCALE_Y.equals(strNextKey)) {
                            MatrixMathHelper.applyScaleY(dArr2, map.getDouble(strNextKey));
                        } else if ("translate".equals(strNextKey)) {
                            ReadableArray array2 = map.getArray(strNextKey);
                            ReadableType type = array2.getType(i10);
                            ReadableType readableType = ReadableType.String;
                            if (type == readableType && z10) {
                                translateValue3 = parseTranslateValue(array2.getString(i10), f10);
                            } else {
                                translateValue3 = array2.getDouble(i10);
                            }
                            if (array2.getType(1) == readableType && z10) {
                                translateValue4 = parseTranslateValue(array2.getString(1), f11);
                            } else {
                                translateValue4 = array2.getDouble(1);
                            }
                            MatrixMathHelper.applyTranslate3D(dArr2, translateValue3, translateValue4, array2.size() > 2 ? array2.getDouble(2) : 0.0d);
                        } else {
                            size = size;
                            i10 = i10;
                            i13 = i13;
                            if (ViewProps.TRANSLATE_X.equals(strNextKey)) {
                                if (map.getType(strNextKey) == ReadableType.String && z10) {
                                    translateValue2 = parseTranslateValue(map.getString(strNextKey), f10);
                                } else {
                                    translateValue2 = map.getDouble(strNextKey);
                                }
                                MatrixMathHelper.applyTranslate2D(dArr2, translateValue2, 0.0d);
                            } else if (ViewProps.TRANSLATE_Y.equals(strNextKey)) {
                                if (map.getType(strNextKey) == ReadableType.String && z10) {
                                    translateValue = parseTranslateValue(map.getString(strNextKey), f11);
                                } else {
                                    translateValue = map.getDouble(strNextKey);
                                }
                                MatrixMathHelper.applyTranslate2D(dArr2, 0.0d, translateValue);
                            } else if ("skewX".equals(strNextKey)) {
                                MatrixMathHelper.applySkewX(dArr2, convertToRadians(map, strNextKey));
                            } else if ("skewY".equals(strNextKey)) {
                                MatrixMathHelper.applySkewY(dArr2, convertToRadians(map, strNextKey));
                            } else {
                                p298w3.a.I(ReactConstants.TAG, "Unsupported transform type: " + strNextKey);
                            }
                        }
                    } else {
                        size = size;
                        i10 = i10;
                        i13 = i13;
                        MatrixMathHelper.applyRotateZ(dArr2, convertToRadians(map, strNextKey));
                    }
                    MatrixMathHelper.multiplyInto(dArr, dArr, dArr2);
                    i13++;
                    size = size;
                    i10 = i10;
                    i11 = 16;
                }
                size = size;
                i10 = i10;
                i13 = i13;
                MatrixMathHelper.multiplyInto(dArr, dArr, dArr2);
                i13++;
                size = size;
                i10 = i10;
                i11 = 16;
            }
        }
        int i15 = i10;
        if (translateForTransformOrigin != null) {
            MatrixMathHelper.resetIdentityMatrix(dArr2);
            MatrixMathHelper.applyTranslate3D(dArr2, -translateForTransformOrigin[i15], -translateForTransformOrigin[1], -translateForTransformOrigin[2]);
            MatrixMathHelper.multiplyInto(dArr, dArr, dArr2);
        }
    }
}
