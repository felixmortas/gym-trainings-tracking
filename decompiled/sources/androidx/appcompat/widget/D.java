package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AbstractC1099b0;
import com.facebook.react.uimanager.ViewDefaults;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class D {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final RectF f11357l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static ConcurrentHashMap f11358m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static ConcurrentHashMap f11359n = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f11360a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f11361b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f11362c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f11363d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f11364e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f11365f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11366g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextPaint f11367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TextView f11368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Context f11369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final f f11370k;

    private static final class a {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, TextView textView, TextPaint textPaint) {
            return new StaticLayout(charSequence, textPaint, i10, alignment, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), textView.getIncludeFontPadding());
        }

        static int b(TextView textView) {
            return textView.getMaxLines();
        }
    }

    private static final class b {
        static boolean a(View view) {
            return view.isInLayout();
        }
    }

    private static final class c {
        static StaticLayout a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, f fVar) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = ViewDefaults.NUMBER_OF_LINES;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                fVar.a(builderObtain, textView);
            } catch (ClassCastException unused) {
                Log.w("ACTVAutoSizeHelper", "Failed to obtain TextDirectionHeuristic, auto size may be incorrect");
            }
            return builderObtain.build();
        }
    }

    private static class d extends f {
        d() {
        }

        @Override // androidx.appcompat.widget.D.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) D.m(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    private static class e extends d {
        e() {
        }

        @Override // androidx.appcompat.widget.D.d, androidx.appcompat.widget.D.f
        void a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }

        @Override // androidx.appcompat.widget.D.f
        boolean b(TextView textView) {
            return textView.isHorizontallyScrollable();
        }
    }

    private static class f {
        f() {
        }

        abstract void a(StaticLayout.Builder builder, TextView textView);

        boolean b(TextView textView) {
            return ((Boolean) D.m(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }
    }

    D(TextView textView) {
        this.f11368i = textView;
        this.f11369j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.f11370k = new e();
        } else {
            this.f11370k = new d();
        }
    }

    private int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    private void c() {
        this.f11360a = 0;
        this.f11363d = -1.0f;
        this.f11364e = -1.0f;
        this.f11362c = -1.0f;
        this.f11365f = new int[0];
        this.f11361b = false;
    }

    private int e(RectF rectF) {
        int length = this.f11365f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (x(this.f11365f[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.f11365f[i12];
    }

    private static Method k(String str) {
        try {
            Method declaredMethod = (Method) f11358m.get(str);
            if (declaredMethod != null || (declaredMethod = TextView.class.getDeclaredMethod(str, new Class[0])) == null) {
                return declaredMethod;
            }
            declaredMethod.setAccessible(true);
            f11358m.put(str, declaredMethod);
            return declaredMethod;
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to retrieve TextView#" + str + "() method", e10);
            return null;
        }
    }

    static Object m(Object obj, String str, Object obj2) {
        try {
            return k(str).invoke(obj, new Object[0]);
        } catch (Exception e10) {
            Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#" + str + "() method", e10);
            return obj2;
        }
    }

    private void s(float f10) {
        if (f10 != this.f11368i.getPaint().getTextSize()) {
            this.f11368i.getPaint().setTextSize(f10);
            boolean zA = b.a(this.f11368i);
            if (this.f11368i.getLayout() != null) {
                this.f11361b = false;
                try {
                    Method methodK = k("nullLayouts");
                    if (methodK != null) {
                        methodK.invoke(this.f11368i, new Object[0]);
                    }
                } catch (Exception e10) {
                    Log.w("ACTVAutoSizeHelper", "Failed to invoke TextView#nullLayouts() method", e10);
                }
                if (zA) {
                    this.f11368i.forceLayout();
                } else {
                    this.f11368i.requestLayout();
                }
                this.f11368i.invalidate();
            }
        }
    }

    private boolean u() {
        if (y() && this.f11360a == 1) {
            if (!this.f11366g || this.f11365f.length == 0) {
                int iFloor = ((int) Math.floor((this.f11364e - this.f11363d) / this.f11362c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.f11363d + (i10 * this.f11362c));
                }
                this.f11365f = b(iArr);
            }
            this.f11361b = true;
        } else {
            this.f11361b = false;
        }
        return this.f11361b;
    }

    private void v(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.f11365f = b(iArr);
            w();
        }
    }

    private boolean w() {
        int[] iArr = this.f11365f;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.f11366g = z10;
        if (z10) {
            this.f11360a = 1;
            this.f11363d = iArr[0];
            this.f11364e = iArr[length - 1];
            this.f11362c = -1.0f;
        }
        return z10;
    }

    private boolean x(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.f11368i.getText();
        TransformationMethod transformationMethod = this.f11368i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.f11368i)) != null) {
            text = transformation;
        }
        int iB = a.b(this.f11368i);
        l(i10);
        StaticLayout staticLayoutD = d(text, (Layout.Alignment) m(this.f11368i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), iB);
        return (iB == -1 || (staticLayoutD.getLineCount() <= iB && staticLayoutD.getLineEnd(staticLayoutD.getLineCount() - 1) == text.length())) && ((float) staticLayoutD.getHeight()) <= rectF.bottom;
    }

    private boolean y() {
        return !(this.f11368i instanceof C1082l);
    }

    private void z(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f11360a = 1;
        this.f11363d = f10;
        this.f11364e = f11;
        this.f11362c = f12;
        this.f11366g = false;
    }

    void a() {
        if (n()) {
            if (this.f11361b) {
                if (this.f11368i.getMeasuredHeight() <= 0 || this.f11368i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.f11370k.b(this.f11368i) ? 1048576 : (this.f11368i.getMeasuredWidth() - this.f11368i.getTotalPaddingLeft()) - this.f11368i.getTotalPaddingRight();
                int height = (this.f11368i.getHeight() - this.f11368i.getCompoundPaddingBottom()) - this.f11368i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = f11357l;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fE = e(rectF);
                        if (fE != this.f11368i.getTextSize()) {
                            t(0, fE);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f11361b = true;
        }
    }

    StaticLayout d(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return c.a(charSequence, alignment, i10, i11, this.f11368i, this.f11367h, this.f11370k);
    }

    int f() {
        return Math.round(this.f11364e);
    }

    int g() {
        return Math.round(this.f11363d);
    }

    int h() {
        return Math.round(this.f11362c);
    }

    int[] i() {
        return this.f11365f;
    }

    int j() {
        return this.f11360a;
    }

    void l(int i10) {
        TextPaint textPaint = this.f11367h;
        if (textPaint == null) {
            this.f11367h = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.f11367h.set(this.f11368i.getPaint());
        this.f11367h.setTextSize(i10);
    }

    boolean n() {
        return y() && this.f11360a != 0;
    }

    void o(AttributeSet attributeSet, int i10) {
        int resourceId;
        TypedArray typedArrayObtainStyledAttributes = this.f11369j.obtainStyledAttributes(attributeSet, p098h.j.f29179g0, i10, 0);
        TextView textView = this.f11368i;
        AbstractC1099b0.l0(textView, textView.getContext(), p098h.j.f29179g0, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        if (typedArrayObtainStyledAttributes.hasValue(p098h.j.f29204l0)) {
            this.f11360a = typedArrayObtainStyledAttributes.getInt(p098h.j.f29204l0, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(p098h.j.f29199k0) ? typedArrayObtainStyledAttributes.getDimension(p098h.j.f29199k0, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(p098h.j.f29189i0) ? typedArrayObtainStyledAttributes.getDimension(p098h.j.f29189i0, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(p098h.j.f29184h0) ? typedArrayObtainStyledAttributes.getDimension(p098h.j.f29184h0, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(p098h.j.f29194j0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(p098h.j.f29194j0, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            v(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!y()) {
            this.f11360a = 0;
            return;
        }
        if (this.f11360a == 1) {
            if (!this.f11366g) {
                DisplayMetrics displayMetrics = this.f11369j.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                z(dimension2, dimension3, dimension);
            }
            u();
        }
    }

    void p(int i10, int i11, int i12, int i13) {
        if (y()) {
            DisplayMetrics displayMetrics = this.f11369j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (u()) {
                a();
            }
        }
    }

    void q(int[] iArr, int i10) {
        if (y()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.f11369j.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.f11365f = b(iArrCopyOf);
                if (!w()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.f11366g = false;
            }
            if (u()) {
                a();
            }
        }
    }

    void r(int i10) {
        if (y()) {
            if (i10 == 0) {
                c();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.f11369j.getResources().getDisplayMetrics();
            z(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (u()) {
                a();
            }
        }
    }

    void t(int i10, float f10) {
        Context context = this.f11369j;
        s(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }
}
