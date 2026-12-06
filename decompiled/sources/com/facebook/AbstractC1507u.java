package com.facebook;

import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import androidx.fragment.app.Fragment;

/* JADX INFO: renamed from: com.facebook.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1507u extends Button {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f20585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private View.OnClickListener f20586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View.OnClickListener f20587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f20588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f20589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f20590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private p286v4.B f20591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f20592i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC1507u(Context context, AttributeSet attributeSet, int i10, int i11, String analyticsButtonCreatedEventName, String analyticsButtonTappedEventName) {
        super(context, attributeSet, 0);
        kotlin.jvm.internal.q.g(context, "context");
        kotlin.jvm.internal.q.g(analyticsButtonCreatedEventName, "analyticsButtonCreatedEventName");
        kotlin.jvm.internal.q.g(analyticsButtonTappedEventName, "analyticsButtonTappedEventName");
        i11 = i11 == 0 ? getDefaultStyleResource() : i11;
        c(context, attributeSet, i10, i11 == 0 ? p233r3.f.f35113c : i11);
        this.f20584a = analyticsButtonCreatedEventName;
        this.f20585b = analyticsButtonTappedEventName;
        setClickable(true);
        setFocusable(true);
    }

    private final void g(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (isInEditMode()) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.background}, i10, i11);
            kotlin.jvm.internal.q.f(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                if (typedArrayObtainStyledAttributes.hasValue(0)) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                    if (resourceId != 0) {
                        setBackgroundResource(resourceId);
                    } else {
                        setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
                    }
                } else {
                    setBackgroundColor(androidx.core.content.c.c(context, p233r3.a.f35091a));
                }
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void h(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.drawableLeft, R.attr.drawableTop, R.attr.drawableRight, R.attr.drawableBottom, R.attr.drawablePadding}, i10, i11);
            kotlin.jvm.internal.q.f(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                setCompoundDrawablesWithIntrinsicBounds(typedArrayObtainStyledAttributes.getResourceId(0, 0), typedArrayObtainStyledAttributes.getResourceId(1, 0), typedArrayObtainStyledAttributes.getResourceId(2, 0), typedArrayObtainStyledAttributes.getResourceId(3, 0));
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
                typedArrayObtainStyledAttributes.recycle();
                setCompoundDrawablePadding(dimensionPixelSize);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            A4.a.b(th2, this);
        }
    }

    private final void i(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.paddingLeft, R.attr.paddingTop, R.attr.paddingRight, R.attr.paddingBottom}, i10, i11);
            kotlin.jvm.internal.q.f(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                setPadding(typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0), typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final void j(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textColor}, i10, i11);
            kotlin.jvm.internal.q.f(typedArrayObtainStyledAttributes, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
            try {
                setTextColor(typedArrayObtainStyledAttributes.getColorStateList(0));
                typedArrayObtainStyledAttributes.recycle();
                TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.gravity}, i10, i11);
                kotlin.jvm.internal.q.f(typedArrayObtainStyledAttributes2, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
                try {
                    int i12 = typedArrayObtainStyledAttributes2.getInt(0, 17);
                    typedArrayObtainStyledAttributes2.recycle();
                    setGravity(i12);
                    TypedArray typedArrayObtainStyledAttributes3 = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.textSize, R.attr.textStyle, R.attr.text}, i10, i11);
                    kotlin.jvm.internal.q.f(typedArrayObtainStyledAttributes3, "context.theme.obtainStyl…efStyleAttr, defStyleRes)");
                    try {
                        setTextSize(0, typedArrayObtainStyledAttributes3.getDimensionPixelSize(0, 0));
                        setTypeface(Typeface.create(getTypeface(), 1));
                        String string = typedArrayObtainStyledAttributes3.getString(2);
                        typedArrayObtainStyledAttributes3.recycle();
                        setText(string);
                    } catch (Throwable th) {
                        typedArrayObtainStyledAttributes3.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            } catch (Throwable th3) {
                typedArrayObtainStyledAttributes.recycle();
                throw th3;
            }
        } catch (Throwable th4) {
            A4.a.b(th4, this);
        }
    }

    private final void k() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            super.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbstractC1507u.l(this.f20583a, view);
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(AbstractC1507u this$0, View view) {
        if (A4.a.c(AbstractC1507u.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(this$0, "this$0");
            this$0.e(this$0.getContext());
            View.OnClickListener onClickListener = this$0.f20587d;
            if (onClickListener != null) {
                onClickListener.onClick(view);
                return;
            }
            View.OnClickListener onClickListener2 = this$0.f20586c;
            if (onClickListener2 != null) {
                onClickListener2.onClick(view);
            }
        } catch (Throwable th) {
            A4.a.b(th, AbstractC1507u.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b(View view) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            View.OnClickListener onClickListener = this.f20586c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected void c(Context context, AttributeSet attributeSet, int i10, int i11) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(context, "context");
            g(context, attributeSet, i10, i11);
            h(context, attributeSet, i10, i11);
            i(context, attributeSet, i10, i11);
            j(context, attributeSet, i10, i11);
            k();
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected void d(Context context) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            V2.P.f8611b.a(context, null).f(this.f20584a);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected void e(Context context) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            V2.P.f8611b.a(context, null).f(this.f20585b);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected int f(String str) {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return (int) Math.ceil(getPaint().measureText(str));
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    protected Activity getActivity() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            Context context = getContext();
            while (!(context instanceof Activity) && (context instanceof ContextWrapper)) {
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (context instanceof Activity) {
                return (Activity) context;
            }
            throw new C1512z("Unable to get Activity.");
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    protected final String getAnalyticsButtonCreatedEventName() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f20584a;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    protected final String getAnalyticsButtonTappedEventName() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return this.f20585b;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final p070f.f getAndroidxActivityResultRegistryOwner() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            ComponentCallbacks2 activity = getActivity();
            if (activity instanceof p070f.f) {
                return (p070f.f) activity;
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return this.f20588e ? this.f20589f : super.getCompoundPaddingLeft();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return this.f20588e ? this.f20590g : super.getCompoundPaddingRight();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    protected abstract int getDefaultRequestCode();

    protected int getDefaultStyleResource() {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return this.f20592i;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    public final Fragment getFragment() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            p286v4.B b10 = this.f20591h;
            if (b10 != null) {
                return b10.c();
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public final android.app.Fragment getNativeFragment() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            p286v4.B b10 = this.f20591h;
            if (b10 != null) {
                return b10.b();
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public int getRequestCode() {
        if (A4.a.c(this)) {
            return 0;
        }
        try {
            return getDefaultRequestCode();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return 0;
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            super.onAttachedToWindow();
            if (isInEditMode()) {
                return;
            }
            d(getContext());
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(canvas, "canvas");
            if ((getGravity() & 1) != 0) {
                int compoundPaddingLeft = getCompoundPaddingLeft();
                int compoundPaddingRight = getCompoundPaddingRight();
                int iMin = Math.min((((getWidth() - (getCompoundDrawablePadding() + compoundPaddingLeft)) - compoundPaddingRight) - f(getText().toString())) / 2, (compoundPaddingLeft - getPaddingLeft()) / 2);
                this.f20589f = compoundPaddingLeft - iMin;
                this.f20590g = compoundPaddingRight + iMin;
                this.f20588e = true;
            }
            super.onDraw(canvas);
            this.f20588e = false;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void setFragment(android.app.Fragment fragment) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(fragment, "fragment");
            this.f20591h = new p286v4.B(fragment);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    protected void setInternalOnClickListener(View.OnClickListener onClickListener) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            this.f20587d = onClickListener;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            this.f20586c = onClickListener;
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void setFragment(Fragment fragment) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            kotlin.jvm.internal.q.g(fragment, "fragment");
            this.f20591h = new p286v4.B(fragment);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
