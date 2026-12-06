package B;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
abstract class f {
    private static a a(a aVar, int i10, int i11, boolean z10, int i12) {
        if (aVar != null) {
            return aVar;
        }
        return z10 ? new a(i10, i12, i11) : new a(i10, i11);
    }

    static Shader b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayI = k.i(resources, theme, attributeSet, A.d.f56B);
        float f10 = k.f(typedArrayI, xmlPullParser, "startX", A.d.f65K, 0.0f);
        float f11 = k.f(typedArrayI, xmlPullParser, "startY", A.d.f66L, 0.0f);
        float f12 = k.f(typedArrayI, xmlPullParser, "endX", A.d.f67M, 0.0f);
        float f13 = k.f(typedArrayI, xmlPullParser, "endY", A.d.f68N, 0.0f);
        float f14 = k.f(typedArrayI, xmlPullParser, "centerX", A.d.f60F, 0.0f);
        float f15 = k.f(typedArrayI, xmlPullParser, "centerY", A.d.f61G, 0.0f);
        int iG = k.g(typedArrayI, xmlPullParser, "type", A.d.f59E, 0);
        int iB = k.b(typedArrayI, xmlPullParser, "startColor", A.d.f57C, 0);
        boolean zH = k.h(xmlPullParser, "centerColor");
        int iB2 = k.b(typedArrayI, xmlPullParser, "centerColor", A.d.f64J, 0);
        int iB3 = k.b(typedArrayI, xmlPullParser, "endColor", A.d.f58D, 0);
        int iG2 = k.g(typedArrayI, xmlPullParser, "tileMode", A.d.f63I, 0);
        float f16 = k.f(typedArrayI, xmlPullParser, "gradientRadius", A.d.f62H, 0.0f);
        typedArrayI.recycle();
        a aVarA = a(c(resources, xmlPullParser, attributeSet, theme), iB, iB3, zH, iB2);
        if (iG != 1) {
            return iG != 2 ? new LinearGradient(f10, f11, f12, f13, aVarA.f618a, aVarA.f619b, d(iG2)) : new SweepGradient(f14, f15, aVarA.f618a, aVarA.f619b);
        }
        if (f16 > 0.0f) {
            return new RadialGradient(f14, f15, f16, aVarA.f618a, aVarA.f619b, d(iG2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    private static a c(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayI = k.i(resources, theme, attributeSet, A.d.f69O);
                boolean zHasValue = typedArrayI.hasValue(A.d.f70P);
                boolean zHasValue2 = typedArrayI.hasValue(A.d.f71Q);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayI.getColor(A.d.f70P, 0);
                float f10 = typedArrayI.getFloat(A.d.f71Q, 0.0f);
                typedArrayI.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new a(arrayList2, arrayList);
        }
        return null;
    }

    private static Shader.TileMode d(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int[] f618a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float[] f619b;

        a(List list, List list2) {
            int size = list.size();
            this.f618a = new int[size];
            this.f619b = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.f618a[i10] = ((Integer) list.get(i10)).intValue();
                this.f619b[i10] = ((Float) list2.get(i10)).floatValue();
            }
        }

        a(int i10, int i11) {
            this.f618a = new int[]{i10, i11};
            this.f619b = new float[]{0.0f, 1.0f};
        }

        a(int i10, int i11, int i12) {
            this.f618a = new int[]{i10, i11, i12};
            this.f619b = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
