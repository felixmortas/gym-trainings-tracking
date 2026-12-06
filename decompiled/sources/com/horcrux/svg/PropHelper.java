package com.horcrux.svg;

import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.Spacing;
import io.sentry.ProfilingTraceData;

/* JADX INFO: loaded from: classes2.dex */
class PropHelper {
    private static final int inputMatrixDataSize = 6;

    /* JADX INFO: renamed from: com.horcrux.svg.PropHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$horcrux$svg$SVGLength$UnitType;

        static {
            int[] iArr = new int[SVGLength.UnitType.values().length];
            $SwitchMap$com$horcrux$svg$SVGLength$UnitType = iArr;
            try {
                iArr[SVGLength.UnitType.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PERCENTAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.EMS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.EXS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.CM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.MM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.IN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.PC.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$horcrux$svg$SVGLength$UnitType[SVGLength.UnitType.UNKNOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    PropHelper() {
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static double fromRelative(String str, double d10, double d11, double d12) {
        double dDoubleValue;
        byte b10 = 2;
        String strTrim = str.trim();
        int length = strTrim.length();
        int i10 = length - 1;
        if (length == 0 || strTrim.equals(ProfilingTraceData.TRUNCATION_REASON_NORMAL)) {
            return 0.0d;
        }
        if (strTrim.codePointAt(i10) == 37) {
            return (Double.valueOf(strTrim.substring(0, i10)).doubleValue() / 100.0d) * d10;
        }
        int i11 = length - 2;
        if (i11 > 0) {
            String strSubstring = strTrim.substring(i11);
            strSubstring.getClass();
            switch (strSubstring.hashCode()) {
                case 3178:
                    b10 = !strSubstring.equals("cm") ? (byte) -1 : (byte) 0;
                    break;
                case 3240:
                    b10 = !strSubstring.equals("em") ? (byte) -1 : (byte) 1;
                    break;
                case 3365:
                    if (!strSubstring.equals("in")) {
                        b10 = -1;
                    }
                    break;
                case 3488:
                    b10 = !strSubstring.equals("mm") ? (byte) -1 : (byte) 3;
                    break;
                case 3571:
                    b10 = !strSubstring.equals("pc") ? (byte) -1 : (byte) 4;
                    break;
                case 3588:
                    b10 = !strSubstring.equals("pt") ? (byte) -1 : (byte) 5;
                    break;
                case 3592:
                    b10 = !strSubstring.equals("px") ? (byte) -1 : (byte) 6;
                    break;
                default:
                    b10 = -1;
                    break;
            }
            switch (b10) {
                case 0:
                    d12 = 35.43307d;
                    length = i11;
                    break;
                case 1:
                    length = i11;
                    break;
                case 2:
                    d12 = 90.0d;
                    length = i11;
                    break;
                case 3:
                    d12 = 3.543307d;
                    length = i11;
                    break;
                case 4:
                    d12 = 15.0d;
                    length = i11;
                    break;
                case 5:
                    d12 = 1.25d;
                    length = i11;
                    break;
                case 6:
                    length = i11;
                    d12 = 1.0d;
                    break;
                default:
                    d12 = 1.0d;
                    break;
            }
            dDoubleValue = Double.valueOf(strTrim.substring(0, length)).doubleValue() * d12;
        } else {
            dDoubleValue = Double.valueOf(strTrim).doubleValue();
        }
        return dDoubleValue * d11;
    }

    static int toMatrixData(ReadableArray readableArray, float[] fArr, float f10) {
        int size = readableArray.size();
        if (size != 6) {
            return size;
        }
        fArr[0] = (float) readableArray.getDouble(0);
        fArr[1] = (float) readableArray.getDouble(2);
        fArr[2] = ((float) readableArray.getDouble(4)) * f10;
        fArr[3] = (float) readableArray.getDouble(1);
        fArr[4] = (float) readableArray.getDouble(3);
        fArr[5] = ((float) readableArray.getDouble(5)) * f10;
        return 6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    static double fromRelative(SVGLength sVGLength, double d10, double d11, double d12, double d13) {
        double d14;
        if (sVGLength == null) {
            return d11;
        }
        SVGLength.UnitType unitType = sVGLength.unit;
        double d15 = sVGLength.value;
        switch (AnonymousClass1.$SwitchMap$com$horcrux$svg$SVGLength$UnitType[unitType.ordinal()]) {
            case 1:
            case 2:
                d13 = 1.0d;
                d15 *= d13;
                d14 = d15 * d12;
                break;
            case 3:
                d14 = (d15 / 100.0d) * d10;
                break;
            case 4:
                d15 *= d13;
                d14 = d15 * d12;
                break;
            case 5:
                d13 /= 2.0d;
                d15 *= d13;
                d14 = d15 * d12;
                break;
            case 6:
                d13 = 35.43307d;
                d15 *= d13;
                d14 = d15 * d12;
                break;
            case 7:
                d13 = 3.543307d;
                d15 *= d13;
                d14 = d15 * d12;
                break;
            case 8:
                d13 = 90.0d;
                d15 *= d13;
                d14 = d15 * d12;
                break;
            case Spacing.BLOCK /* 9 */:
                d13 = 1.25d;
                d15 *= d13;
                d14 = d15 * d12;
                break;
            case Spacing.BLOCK_END /* 10 */:
                d13 = 15.0d;
                d15 *= d13;
                d14 = d15 * d12;
                break;
            default:
                d14 = d15 * d12;
                break;
        }
        return d14 + d11;
    }
}
