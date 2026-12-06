package com.horcrux.svg;

import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
class PathParser {
    static ArrayList<PathElement> elements;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static int f23595i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f23596l;
    private static Path mPath;
    private static boolean mPenDown;
    private static float mPenDownX;
    private static float mPenDownY;
    private static float mPenX;
    private static float mPenY;
    private static float mPivotX;
    private static float mPivotY;
    static float mScale;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f23597s;

    PathParser() {
    }

    private static void arc(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        arcTo(f10, f11, f12, z10, z11, f13 + mPenX, f14 + mPenY);
    }

    private static void arcTo(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        float f15;
        float f16;
        float f17;
        float f18;
        float f19 = mPenX;
        float f20 = mPenY;
        if (f11 == 0.0f) {
            f15 = f10 == 0.0f ? f14 - f20 : f10;
        } else {
            f15 = f11;
        }
        float fAbs = Math.abs(f15);
        float fAbs2 = Math.abs(f10 == 0.0f ? f13 - f19 : f10);
        if (fAbs2 == 0.0f || fAbs == 0.0f || (f13 == f19 && f14 == f20)) {
            lineTo(f13, f14);
            return;
        }
        float radians = (float) Math.toRadians(f12);
        double d10 = radians;
        float fCos = (float) Math.cos(d10);
        float fSin = (float) Math.sin(d10);
        float f21 = f13 - f19;
        float f22 = f14 - f20;
        float f23 = ((fCos * f21) / 2.0f) + ((fSin * f22) / 2.0f);
        float f24 = -fSin;
        float f25 = ((f24 * f21) / 2.0f) + ((fCos * f22) / 2.0f);
        float f26 = fAbs2 * fAbs2;
        float f27 = f26 * fAbs * fAbs;
        float f28 = fAbs * fAbs * f23 * f23;
        float f29 = f26 * f25 * f25;
        float f30 = (f27 - f29) - f28;
        if (f30 < 0.0f) {
            float fSqrt = (float) Math.sqrt(1.0f - (f30 / f27));
            fAbs2 *= fSqrt;
            f18 = fAbs * fSqrt;
            f17 = f21 / 2.0f;
            f16 = f22 / 2.0f;
        } else {
            float fSqrt2 = (float) Math.sqrt(f30 / (f29 + f28));
            if (z10 == z11) {
                fSqrt2 = -fSqrt2;
            }
            float f31 = (((-fSqrt2) * f25) * fAbs2) / fAbs;
            float f32 = ((fSqrt2 * f23) * fAbs) / fAbs2;
            f16 = (f22 / 2.0f) + (f31 * fSin) + (f32 * fCos);
            f17 = ((fCos * f31) - (fSin * f32)) + (f21 / 2.0f);
            f18 = fAbs;
        }
        float f33 = fCos / fAbs2;
        float f34 = fSin / fAbs2;
        float f35 = f24 / f18;
        float f36 = fCos / f18;
        float f37 = -f17;
        float f38 = -f16;
        float f39 = f17;
        float fAtan2 = (float) Math.atan2((f35 * f37) + (f36 * f38), (f37 * f33) + (f34 * f38));
        float f40 = f21 - f39;
        float f41 = f22 - f16;
        float fAtan3 = (float) Math.atan2((f35 * f40) + (f36 * f41), (f33 * f40) + (f34 * f41));
        float f42 = f39 + f19;
        float f43 = f16 + f20;
        float f44 = f21 + f19;
        float f45 = f22 + f20;
        setPenDown();
        mPivotX = f44;
        mPenX = f44;
        mPivotY = f45;
        mPenY = f45;
        if (fAbs2 != f18 || radians != 0) {
            arcToBezier(f42, f43, fAbs2, f18, fAtan2, fAtan3, z11, radians);
            return;
        }
        float degrees = (float) Math.toDegrees(fAtan2);
        float fAbs3 = Math.abs((degrees - ((float) Math.toDegrees(fAtan3))) % 360.0f);
        if (!z10 ? fAbs3 > 180.0f : fAbs3 < 180.0f) {
            fAbs3 = 360.0f - fAbs3;
        }
        if (!z11) {
            fAbs3 = -fAbs3;
        }
        float f46 = mScale;
        mPath.arcTo(new RectF((f42 - fAbs2) * f46, (f43 - fAbs2) * f46, (f42 + fAbs2) * f46, (f43 + fAbs2) * f46), degrees, fAbs3);
        elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f44, f45)}));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0067 A[LOOP:0: B:12:0x0065->B:13:0x0067, LOOP_END] */
    private static void arcToBezier(float f10, float f11, float f12, float f13, float f14, float f15, boolean z10, float f16) {
        double d10;
        int iCeil;
        float f17;
        float fTan;
        float fCos;
        float fSin;
        int i10;
        float f18 = f14;
        double d11 = f16;
        float fCos2 = (float) Math.cos(d11);
        float fSin2 = (float) Math.sin(d11);
        float f19 = fCos2 * f12;
        float f20 = (-fSin2) * f13;
        float f21 = fSin2 * f12;
        float f22 = fCos2 * f13;
        float f23 = f15 - f18;
        if (f23 >= 0.0f || !z10) {
            if (f23 > 0.0f && !z10) {
                d10 = ((double) f23) - 6.283185307179586d;
            }
            iCeil = (int) Math.ceil(Math.abs(round(((double) f23) / 1.5707963267948966d)));
            f17 = f23 / iCeil;
            fTan = (float) (Math.tan(f17 / 4.0f) * 1.3333333333333333d);
            double d12 = f18;
            fCos = (float) Math.cos(d12);
            fSin = (float) Math.sin(d12);
            i10 = 0;
            while (i10 < iCeil) {
                float f24 = fCos - (fTan * fSin);
                float f25 = fSin + (fCos * fTan);
                float f26 = f18 + f17;
                double d13 = f26;
                float fCos3 = (float) Math.cos(d13);
                float fSin3 = (float) Math.sin(d13);
                float f27 = (fTan * fSin3) + fCos3;
                float f28 = fSin3 - (fTan * fCos3);
                float f29 = f10 + (f19 * f24) + (f20 * f25);
                float f30 = f11 + (f24 * f21) + (f25 * f22);
                float f31 = f10 + (f19 * f27) + (f20 * f28);
                float f32 = f11 + (f27 * f21) + (f28 * f22);
                float f33 = f10 + (f19 * fCos3) + (f20 * fSin3);
                float f34 = f11 + (f21 * fCos3) + (f22 * fSin3);
                Path path = mPath;
                float f35 = mScale;
                path.cubicTo(f29 * f35, f30 * f35, f31 * f35, f32 * f35, f33 * f35, f35 * f34);
                float f36 = f17;
                elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f29, f30), new Point(f31, f32), new Point(f33, f34)}));
                i10++;
                f18 = f26;
                f22 = f22;
                f17 = f36;
                f21 = f21;
                fSin = fSin3;
                f19 = f19;
                f20 = f20;
                iCeil = iCeil;
                fCos = fCos3;
            }
        }
        d10 = ((double) f23) + 6.283185307179586d;
        f23 = (float) d10;
        iCeil = (int) Math.ceil(Math.abs(round(((double) f23) / 1.5707963267948966d)));
        f17 = f23 / iCeil;
        fTan = (float) (Math.tan(f17 / 4.0f) * 1.3333333333333333d);
        double d14 = f18;
        fCos = (float) Math.cos(d14);
        fSin = (float) Math.sin(d14);
        i10 = 0;
        while (i10 < iCeil) {
            float f210 = fCos - (fTan * fSin);
            float f211 = fSin + (fCos * fTan);
            float f212 = f18 + f17;
            double d15 = f212;
            float fCos4 = (float) Math.cos(d15);
            float fSin4 = (float) Math.sin(d15);
            float f213 = (fTan * fSin4) + fCos4;
            float f214 = fSin4 - (fTan * fCos4);
            float f215 = f10 + (f19 * f210) + (f20 * f211);
            float f37 = f11 + (f210 * f21) + (f211 * f22);
            float f38 = f10 + (f19 * f213) + (f20 * f214);
            float f39 = f11 + (f213 * f21) + (f214 * f22);
            float f310 = f10 + (f19 * fCos4) + (f20 * fSin4);
            float f311 = f11 + (f21 * fCos4) + (f22 * fSin4);
            Path path2 = mPath;
            float f312 = mScale;
            path2.cubicTo(f215 * f312, f37 * f312, f38 * f312, f39 * f312, f310 * f312, f312 * f311);
            float f313 = f17;
            elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f215, f37), new Point(f38, f39), new Point(f310, f311)}));
            i10++;
            f18 = f212;
            f22 = f22;
            f17 = f313;
            f21 = f21;
            fSin = fSin4;
            f19 = f19;
            f20 = f20;
            iCeil = iCeil;
            fCos = fCos4;
        }
    }

    private static void close() {
        if (mPenDown) {
            mPenX = mPenDownX;
            mPenY = mPenDownY;
            mPenDown = false;
            mPath.close();
            elements.add(new PathElement(ElementType.kCGPathElementCloseSubpath, new Point[]{new Point(mPenX, mPenY)}));
        }
    }

    private static void cubicTo(float f10, float f11, float f12, float f13, float f14, float f15) {
        setPenDown();
        mPenX = f14;
        mPenY = f15;
        Path path = mPath;
        float f16 = mScale;
        path.cubicTo(f10 * f16, f11 * f16, f12 * f16, f13 * f16, f14 * f16, f16 * f15);
        elements.add(new PathElement(ElementType.kCGPathElementAddCurveToPoint, new Point[]{new Point(f10, f11), new Point(f12, f13), new Point(f14, f15)}));
    }

    private static void curve(float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = mPenX;
        float f17 = mPenY;
        curveTo(f10 + f16, f11 + f17, f12 + f16, f13 + f17, f14 + f16, f15 + f17);
    }

    private static void curveTo(float f10, float f11, float f12, float f13, float f14, float f15) {
        mPivotX = f12;
        mPivotY = f13;
        cubicTo(f10, f11, f12, f13, f14, f15);
    }

    private static boolean is_absolute(char c10) {
        return Character.isUpperCase(c10);
    }

    private static boolean is_cmd(char c10) {
        switch (c10) {
            case 'A':
            case 'C':
            case 'H':
            case 'L':
            case com.swmansion.reanimated.BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
            case 'Q':
            case 'S':
            case 'T':
            case 'V':
            case 'Z':
            case 'a':
            case 'c':
            case 'h':
            case 'l':
            case 'm':
            case 'q':
            case 's':
            case 't':
            case 'v':
            case 'z':
                return true;
            default:
                return false;
        }
    }

    private static boolean is_number_start(char c10) {
        return (c10 >= '0' && c10 <= '9') || c10 == '.' || c10 == '-' || c10 == '+';
    }

    private static void line(float f10, float f11) {
        lineTo(f10 + mPenX, f11 + mPenY);
    }

    private static void lineTo(float f10, float f11) {
        setPenDown();
        mPenX = f10;
        mPivotX = f10;
        mPenY = f11;
        mPivotY = f11;
        Path path = mPath;
        float f12 = mScale;
        path.lineTo(f10 * f12, f12 * f11);
        elements.add(new PathElement(ElementType.kCGPathElementAddLineToPoint, new Point[]{new Point(f10, f11)}));
    }

    private static void move(float f10, float f11) {
        moveTo(f10 + mPenX, f11 + mPenY);
    }

    private static void moveTo(float f10, float f11) {
        mPenX = f10;
        mPivotX = f10;
        mPenDownX = f10;
        mPenY = f11;
        mPivotY = f11;
        mPenDownY = f11;
        Path path = mPath;
        float f12 = mScale;
        path.moveTo(f10 * f12, f12 * f11);
        elements.add(new PathElement(ElementType.kCGPathElementMoveToPoint, new Point[]{new Point(f10, f11)}));
    }

    static Path parse(String str) {
        elements = new ArrayList<>();
        Path path = new Path();
        mPath = path;
        if (str == null) {
            return path;
        }
        f23596l = str.length();
        f23597s = str;
        f23595i = 0;
        mPenX = 0.0f;
        mPenY = 0.0f;
        mPivotX = 0.0f;
        mPivotY = 0.0f;
        mPenDownX = 0.0f;
        mPenDownY = 0.0f;
        mPenDown = false;
        char c10 = ' ';
        while (f23595i < f23596l) {
            skip_spaces();
            int i10 = f23595i;
            if (i10 >= f23596l) {
                return mPath;
            }
            boolean z10 = true;
            boolean z11 = c10 != ' ';
            char cCharAt = f23597s.charAt(i10);
            if (!z11 && cCharAt != 'M' && cCharAt != 'm') {
                throw new IllegalArgumentException(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f23595i), f23597s));
            }
            if (is_cmd(cCharAt)) {
                f23595i++;
                z10 = false;
                c10 = cCharAt;
            } else {
                if (!is_number_start(cCharAt) || !z11) {
                    throw new IllegalArgumentException(String.format("Unexpected character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f23595i), f23597s));
                }
                if (c10 == 'Z' || c10 == 'z') {
                    throw new IllegalArgumentException(String.format("Unexpected number after 'z' (s=%s)", f23597s));
                }
                if (c10 == 'M' || c10 == 'm') {
                    c10 = is_absolute(c10) ? 'L' : 'l';
                } else {
                    z10 = false;
                }
            }
            boolean zIs_absolute = is_absolute(c10);
            switch (c10) {
                case 'A':
                    arcTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                    break;
                case 'C':
                    curveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'H':
                    lineTo(parse_list_number(), mPenY);
                    break;
                case 'L':
                    lineTo(parse_list_number(), parse_list_number());
                    break;
                case com.swmansion.reanimated.BuildConfig.REACT_NATIVE_MINOR_VERSION /* 77 */:
                    moveTo(parse_list_number(), parse_list_number());
                    break;
                case 'Q':
                    quadraticBezierCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'S':
                    smoothCurveTo(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'T':
                    smoothQuadraticBezierCurveTo(parse_list_number(), parse_list_number());
                    break;
                case 'V':
                    lineTo(mPenX, parse_list_number());
                    break;
                case 'Z':
                case 'z':
                    close();
                    break;
                case 'a':
                    arc(parse_list_number(), parse_list_number(), parse_list_number(), parse_flag(), parse_flag(), parse_list_number(), parse_list_number());
                    break;
                case 'c':
                    curve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 'h':
                    line(parse_list_number(), 0.0f);
                    break;
                case 'l':
                    line(parse_list_number(), parse_list_number());
                    break;
                case 'm':
                    move(parse_list_number(), parse_list_number());
                    break;
                case 'q':
                    quadraticBezierCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 's':
                    smoothCurve(parse_list_number(), parse_list_number(), parse_list_number(), parse_list_number());
                    break;
                case 't':
                    smoothQuadraticBezierCurve(parse_list_number(), parse_list_number());
                    break;
                case 'v':
                    line(0.0f, parse_list_number());
                    break;
                default:
                    throw new IllegalArgumentException(String.format("Unexpected comand '%c' (s=%s)", Character.valueOf(c10), f23597s));
            }
            if (z10) {
                c10 = zIs_absolute ? 'M' : 'm';
            }
        }
        return mPath;
    }

    private static boolean parse_flag() {
        skip_spaces();
        char cCharAt = f23597s.charAt(f23595i);
        if (cCharAt != '0' && cCharAt != '1') {
            throw new Error(String.format("Unexpected flag '%c' (i=%d, s=%s)", Character.valueOf(cCharAt), Integer.valueOf(f23595i), f23597s));
        }
        int i10 = f23595i + 1;
        f23595i = i10;
        if (i10 < f23596l && f23597s.charAt(i10) == ',') {
            f23595i++;
        }
        skip_spaces();
        return cCharAt == '1';
    }

    private static float parse_list_number() {
        if (f23595i == f23596l) {
            throw new Error(String.format("Unexpected end (s=%s)", f23597s));
        }
        float f10 = parse_number();
        skip_spaces();
        parse_list_separator();
        return f10;
    }

    private static void parse_list_separator() {
        int i10 = f23595i;
        if (i10 >= f23596l || f23597s.charAt(i10) != ',') {
            return;
        }
        f23595i++;
    }

    private static float parse_number() {
        char cCharAt;
        skip_spaces();
        int i10 = f23595i;
        if (i10 == f23596l) {
            throw new Error(String.format("Unexpected end (s=%s)", f23597s));
        }
        char cCharAt2 = f23597s.charAt(i10);
        if (cCharAt2 == '-' || cCharAt2 == '+') {
            int i11 = f23595i + 1;
            f23595i = i11;
            cCharAt2 = f23597s.charAt(i11);
        }
        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
            skip_digits();
            int i12 = f23595i;
            if (i12 < f23596l) {
                cCharAt2 = f23597s.charAt(i12);
            }
        } else if (cCharAt2 != '.') {
            throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt2), Integer.valueOf(f23595i), f23597s));
        }
        if (cCharAt2 == '.') {
            f23595i++;
            skip_digits();
            int i13 = f23595i;
            if (i13 < f23596l) {
                cCharAt2 = f23597s.charAt(i13);
            }
        }
        if (cCharAt2 == 'e' || cCharAt2 == 'E') {
            int i14 = f23595i;
            if (i14 + 1 < f23596l && (cCharAt = f23597s.charAt(i14 + 1)) != 'm' && cCharAt != 'x') {
                int i15 = f23595i + 1;
                f23595i = i15;
                char cCharAt3 = f23597s.charAt(i15);
                if (cCharAt3 == '+' || cCharAt3 == '-') {
                    f23595i++;
                    skip_digits();
                } else {
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        throw new IllegalArgumentException(String.format("Invalid number formating character '%c' (i=%d, s=%s)", Character.valueOf(cCharAt3), Integer.valueOf(f23595i), f23597s));
                    }
                    skip_digits();
                }
            }
        }
        String strSubstring = f23597s.substring(i10, f23595i);
        float f10 = Float.parseFloat(strSubstring);
        if (Float.isInfinite(f10) || Float.isNaN(f10)) {
            throw new IllegalArgumentException(String.format("Invalid number '%s' (start=%d, i=%d, s=%s)", strSubstring, Integer.valueOf(i10), Integer.valueOf(f23595i), f23597s));
        }
        return f10;
    }

    private static void quadraticBezierCurve(float f10, float f11, float f12, float f13) {
        float f14 = mPenX;
        float f15 = mPenY;
        quadraticBezierCurveTo(f10 + f14, f11 + f15, f12 + f14, f13 + f15);
    }

    private static void quadraticBezierCurveTo(float f10, float f11, float f12, float f13) {
        mPivotX = f10;
        mPivotY = f11;
        float f14 = f10 * 2.0f;
        float f15 = f11 * 2.0f;
        cubicTo((mPenX + f14) / 3.0f, (mPenY + f15) / 3.0f, (f12 + f14) / 3.0f, (f13 + f15) / 3.0f, f12, f13);
    }

    private static double round(double d10) {
        double dPow = Math.pow(10.0d, 4.0d);
        return Math.round(d10 * dPow) / dPow;
    }

    private static void setPenDown() {
        if (mPenDown) {
            return;
        }
        mPenDownX = mPenX;
        mPenDownY = mPenY;
        mPenDown = true;
    }

    private static void skip_digits() {
        while (true) {
            int i10 = f23595i;
            if (i10 >= f23596l || !Character.isDigit(f23597s.charAt(i10))) {
                return;
            } else {
                f23595i++;
            }
        }
    }

    private static void skip_spaces() {
        while (true) {
            int i10 = f23595i;
            if (i10 >= f23596l || !Character.isWhitespace(f23597s.charAt(i10))) {
                return;
            } else {
                f23595i++;
            }
        }
    }

    private static void smoothCurve(float f10, float f11, float f12, float f13) {
        float f14 = mPenX;
        float f15 = mPenY;
        smoothCurveTo(f10 + f14, f11 + f15, f12 + f14, f13 + f15);
    }

    private static void smoothCurveTo(float f10, float f11, float f12, float f13) {
        float f14 = (mPenX * 2.0f) - mPivotX;
        float f15 = (mPenY * 2.0f) - mPivotY;
        mPivotX = f10;
        mPivotY = f11;
        cubicTo(f14, f15, f10, f11, f12, f13);
    }

    private static void smoothQuadraticBezierCurve(float f10, float f11) {
        smoothQuadraticBezierCurveTo(f10 + mPenX, f11 + mPenY);
    }

    private static void smoothQuadraticBezierCurveTo(float f10, float f11) {
        quadraticBezierCurveTo((mPenX * 2.0f) - mPivotX, (mPenY * 2.0f) - mPivotY, f10, f11);
    }
}
