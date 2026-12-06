package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class C extends TextView {
    private final C1075e mBackgroundTintHelper;
    private C1084n mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<K.m> mPrecomputedTextFuture;
    private a mSuperCaller;
    private final A mTextClassifierHelper;
    private final B mTextHelper;

    private interface a {
        void a(int[] iArr, int i10);

        void b(int i10);

        int c();

        int d();

        int[] e();

        TextClassifier f();

        int g();

        void h(TextClassifier textClassifier);

        void i(int i10, int i11, int i12, int i13);

        void j(int i10);

        int k();

        void l(int i10);
    }

    class b implements a {
        b() {
        }

        @Override // androidx.appcompat.widget.C.a
        public void a(int[] iArr, int i10) {
            C.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // androidx.appcompat.widget.C.a
        public void b(int i10) {
        }

        @Override // androidx.appcompat.widget.C.a
        public int c() {
            return C.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.C.a
        public int d() {
            return C.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.C.a
        public int[] e() {
            return C.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.C.a
        public TextClassifier f() {
            return C.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.C.a
        public int g() {
            return C.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.C.a
        public void h(TextClassifier textClassifier) {
            C.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.C.a
        public void i(int i10, int i11, int i12, int i13) {
            C.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @Override // androidx.appcompat.widget.C.a
        public void j(int i10) {
        }

        @Override // androidx.appcompat.widget.C.a
        public int k() {
            return C.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.C.a
        public void l(int i10) {
            C.super.setAutoSizeTextTypeWithDefaults(i10);
        }
    }

    class c extends b {
        c() {
            super();
        }

        @Override // androidx.appcompat.widget.C.b, androidx.appcompat.widget.C.a
        public void b(int i10) {
            C.super.setLastBaselineToBottomHeight(i10);
        }

        @Override // androidx.appcompat.widget.C.b, androidx.appcompat.widget.C.a
        public void j(int i10) {
            C.super.setFirstBaselineToTopHeight(i10);
        }
    }

    public C(Context context) {
        this(context, null);
    }

    private void d() {
        Future<K.m> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                android.support.v4.media.session.b.a(future.get());
                androidx.core.widget.i.m(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    private C1084n getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new C1084n(this);
        }
        return this.mEmojiTextViewHelper;
    }

    @Override // android.widget.TextView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        C1075e c1075e = this.mBackgroundTintHelper;
        if (c1075e != null) {
            c1075e.b();
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.b();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (r0.f11823b) {
            return getSuperCaller().g();
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            return b10.e();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (r0.f11823b) {
            return getSuperCaller().d();
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            return b10.f();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (r0.f11823b) {
            return getSuperCaller().k();
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            return b10.g();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (r0.f11823b) {
            return getSuperCaller().e();
        }
        B b10 = this.mTextHelper;
        return b10 != null ? b10.h() : new int[0];
    }

    @Override // android.widget.TextView
    @SuppressLint({"WrongConstant"})
    public int getAutoSizeTextType() {
        if (r0.f11823b) {
            return getSuperCaller().c() == 1 ? 1 : 0;
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            return b10.i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.i.p(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return androidx.core.widget.i.b(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return androidx.core.widget.i.c(this);
    }

    a getSuperCaller() {
        if (this.mSuperCaller == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 28) {
                this.mSuperCaller = new c();
            } else if (i10 >= 26) {
                this.mSuperCaller = new b();
            }
        }
        return this.mSuperCaller;
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1075e c1075e = this.mBackgroundTintHelper;
        if (c1075e != null) {
            return c1075e.c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1075e c1075e = this.mBackgroundTintHelper;
        if (c1075e != null) {
            return c1075e.d();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.j();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.k();
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        d();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        A a10;
        return (Build.VERSION.SDK_INT >= 28 || (a10 = this.mTextClassifierHelper) == null) ? getSuperCaller().f() : a10.a();
    }

    public K.m.a getTextMetricsParamsCompat() {
        return androidx.core.widget.i.f(this);
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().b();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.r(this, inputConnectionOnCreateInputConnection, editorInfo);
        return AbstractC1085o.a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.o(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i10, int i11) {
        d();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        B b10 = this.mTextHelper;
        if (b10 == null || r0.f11823b || !b10.l()) {
            return;
        }
        this.mTextHelper.c();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) {
        if (r0.f11823b) {
            getSuperCaller().i(i10, i11, i12, i13);
            return;
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.t(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) {
        if (r0.f11823b) {
            getSuperCaller().a(iArr, i10);
            return;
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.u(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (r0.f11823b) {
            getSuperCaller().l(i10);
            return;
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.v(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1075e c1075e = this.mBackgroundTintHelper;
        if (c1075e != null) {
            c1075e.f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        C1075e c1075e = this.mBackgroundTintHelper;
        if (c1075e != null) {
            c1075e.g(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.i.q(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().e(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().j(i10);
        } else {
            androidx.core.widget.i.j(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().b(i10);
        } else {
            androidx.core.widget.i.k(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        androidx.core.widget.i.l(this, i10);
    }

    public void setPrecomputedText(K.m mVar) {
        androidx.core.widget.i.m(this, mVar);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1075e c1075e = this.mBackgroundTintHelper;
        if (c1075e != null) {
            c1075e.i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1075e c1075e = this.mBackgroundTintHelper;
        if (c1075e != null) {
            c1075e.j(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.w(colorStateList);
        this.mTextHelper.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.x(mode);
        this.mTextHelper.b();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.q(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        A a10;
        if (Build.VERSION.SDK_INT >= 28 || (a10 = this.mTextClassifierHelper) == null) {
            getSuperCaller().h(textClassifier);
        } else {
            a10.b(textClassifier);
        }
    }

    public void setTextFuture(Future<K.m> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(K.m.a aVar) {
        androidx.core.widget.i.o(this, aVar);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (r0.f11823b) {
            super.setTextSize(i10, f10);
            return;
        }
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.A(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i10) {
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        Typeface typefaceA = (typeface == null || i10 <= 0) ? null : C.j.a(getContext(), typeface, i10);
        this.mIsSetTypefaceProcessing = true;
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    public C(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public C(Context context, AttributeSet attributeSet, int i10) {
        super(d0.b(context), attributeSet, i10);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        c0.a(this, getContext());
        C1075e c1075e = new C1075e(this);
        this.mBackgroundTintHelper = c1075e;
        c1075e.e(attributeSet, i10);
        B b10 = new B(this);
        this.mTextHelper = b10;
        b10.m(attributeSet, i10);
        b10.b();
        this.mTextClassifierHelper = new A(this);
        getEmojiTextViewHelper().c(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? p112i.a.b(context, i10) : null, i11 != 0 ? p112i.a.b(context, i11) : null, i12 != 0 ? p112i.a.b(context, i12) : null, i13 != 0 ? p112i.a.b(context, i13) : null);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.p();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? p112i.a.b(context, i10) : null, i11 != 0 ? p112i.a.b(context, i11) : null, i12 != 0 ? p112i.a.b(context, i12) : null, i13 != 0 ? p112i.a.b(context, i13) : null);
        B b10 = this.mTextHelper;
        if (b10 != null) {
            b10.p();
        }
    }
}
