package com.horcrux.svg;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import io.sentry.ProfilingTraceData;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class SVGLength {
    final UnitType unit;
    final double value;

    /* JADX INFO: renamed from: com.horcrux.svg.SVGLength$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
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
            try {
                $SwitchMap$com$facebook$react$bridge$ReadableType[ReadableType.Array.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum UnitType {
        UNKNOWN,
        NUMBER,
        PERCENTAGE,
        EMS,
        EXS,
        PX,
        CM,
        MM,
        IN,
        PT,
        PC
    }

    private SVGLength() {
        this.value = 0.0d;
        this.unit = UnitType.UNKNOWN;
    }

    static ArrayList<SVGLength> arrayFrom(Dynamic dynamic) {
        int i10 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[dynamic.getType().ordinal()];
        if (i10 == 1) {
            ArrayList<SVGLength> arrayList = new ArrayList<>(1);
            arrayList.add(new SVGLength(dynamic.asDouble()));
            return arrayList;
        }
        int i11 = 0;
        if (i10 == 2) {
            String[] strArrSplit = dynamic.asString().trim().replaceAll(com.amazon.a.a.o.b.f.f17904a, " ").split(" ");
            ArrayList<SVGLength> arrayList2 = new ArrayList<>(strArrSplit.length);
            int length = strArrSplit.length;
            while (i11 < length) {
                arrayList2.add(new SVGLength(strArrSplit[i11]));
                i11++;
            }
            return arrayList2;
        }
        if (i10 != 3) {
            return null;
        }
        ReadableArray readableArrayAsArray = dynamic.asArray();
        int size = readableArrayAsArray.size();
        ArrayList<SVGLength> arrayList3 = new ArrayList<>(size);
        while (i11 < size) {
            arrayList3.add(from(readableArrayAsArray.getDynamic(i11)));
            i11++;
        }
        return arrayList3;
    }

    static SVGLength from(Dynamic dynamic) {
        int i10 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[dynamic.getType().ordinal()];
        if (i10 != 1) {
            return i10 != 2 ? new SVGLength() : new SVGLength(dynamic.asString());
        }
        return new SVGLength(dynamic.asDouble());
    }

    static String toString(Dynamic dynamic) {
        int i10 = AnonymousClass1.$SwitchMap$com$facebook$react$bridge$ReadableType[dynamic.getType().ordinal()];
        if (i10 == 1) {
            return String.valueOf(dynamic.asDouble());
        }
        if (i10 != 2) {
            return null;
        }
        return dynamic.asString();
    }

    SVGLength(double d10) {
        this.value = d10;
        this.unit = UnitType.NUMBER;
    }

    static SVGLength from(String str) {
        return str != null ? new SVGLength(str) : new SVGLength();
    }

    static SVGLength from(Double d10) {
        return d10 != null ? new SVGLength(d10.doubleValue()) : new SVGLength();
    }

    SVGLength(String str) {
        byte b10 = 2;
        String strTrim = str.trim();
        int length = strTrim.length();
        int i10 = length - 1;
        if (length != 0 && !strTrim.equals(ProfilingTraceData.TRUNCATION_REASON_NORMAL)) {
            if (strTrim.codePointAt(i10) == 37) {
                this.unit = UnitType.PERCENTAGE;
                this.value = Double.valueOf(strTrim.substring(0, i10)).doubleValue();
                return;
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
                    case 3251:
                        if (!strSubstring.equals("ex")) {
                            b10 = -1;
                        }
                        break;
                    case 3365:
                        b10 = !strSubstring.equals("in") ? (byte) -1 : (byte) 3;
                        break;
                    case 3488:
                        b10 = !strSubstring.equals("mm") ? (byte) -1 : (byte) 4;
                        break;
                    case 3571:
                        b10 = !strSubstring.equals("pc") ? (byte) -1 : (byte) 5;
                        break;
                    case 3588:
                        b10 = !strSubstring.equals("pt") ? (byte) -1 : (byte) 6;
                        break;
                    case 3592:
                        b10 = !strSubstring.equals("px") ? (byte) -1 : (byte) 7;
                        break;
                    default:
                        b10 = -1;
                        break;
                }
                switch (b10) {
                    case 0:
                        this.unit = UnitType.CM;
                        length = i11;
                        break;
                    case 1:
                        this.unit = UnitType.EMS;
                        length = i11;
                        break;
                    case 2:
                        this.unit = UnitType.EXS;
                        length = i11;
                        break;
                    case 3:
                        this.unit = UnitType.IN;
                        length = i11;
                        break;
                    case 4:
                        this.unit = UnitType.MM;
                        length = i11;
                        break;
                    case 5:
                        this.unit = UnitType.PC;
                        length = i11;
                        break;
                    case 6:
                        this.unit = UnitType.PT;
                        length = i11;
                        break;
                    case 7:
                        this.unit = UnitType.NUMBER;
                        length = i11;
                        break;
                    default:
                        this.unit = UnitType.NUMBER;
                        break;
                }
                this.value = Double.valueOf(strTrim.substring(0, length)).doubleValue();
                return;
            }
            this.unit = UnitType.NUMBER;
            this.value = Double.valueOf(strTrim).doubleValue();
            return;
        }
        this.unit = UnitType.UNKNOWN;
        this.value = 0.0d;
    }

    static ArrayList<SVGLength> arrayFrom(ReadableArray readableArray) {
        int size = readableArray.size();
        ArrayList<SVGLength> arrayList = new ArrayList<>(size);
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(from(readableArray.getDynamic(i10)));
        }
        return arrayList;
    }
}
