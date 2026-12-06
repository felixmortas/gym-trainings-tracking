package com.facebook.drawee.view;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import p285v3.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ImageView {
    private static boolean sGlobalLegacyVisibilityHandlingEnabled = false;
    private float mAspectRatio;
    private b mDraweeHolder;
    private Object mExtraData;
    private boolean mInitialised;
    private boolean mLegacyVisibilityHandlingEnabled;
    private final a.C0350a mMeasureSpec;

    public c(Context context) {
        super(context);
        this.mMeasureSpec = new a.C0350a();
        this.mAspectRatio = 0.0f;
        this.mInitialised = false;
        this.mLegacyVisibilityHandlingEnabled = false;
        this.mExtraData = null;
        a(context);
    }

    private void a(Context context) {
        boolean zD;
        try {
            if (p221q4.b.d()) {
                p221q4.b.a("DraweeView#init");
            }
            if (this.mInitialised) {
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            boolean z10 = true;
            this.mInitialised = true;
            this.mDraweeHolder = b.c(null, context);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                if (zD) {
                    return;
                } else {
                    return;
                }
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!sGlobalLegacyVisibilityHandlingEnabled || context.getApplicationInfo().targetSdkVersion < 24) {
                z10 = false;
            }
            this.mLegacyVisibilityHandlingEnabled = z10;
        } finally {
            if (p221q4.b.d()) {
                p221q4.b.b();
            }
        }
    }

    private void b() {
        Drawable drawable;
        if (!this.mLegacyVisibilityHandlingEnabled || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z10) {
        sGlobalLegacyVisibilityHandlingEnabled = z10;
    }

    protected void doAttach() {
        this.mDraweeHolder.k();
    }

    protected void doDetach() {
        this.mDraweeHolder.l();
    }

    public float getAspectRatio() {
        return this.mAspectRatio;
    }

    public U3.a getController() {
        return this.mDraweeHolder.e();
    }

    public Object getExtraData() {
        return this.mExtraData;
    }

    public U3.b getHierarchy() {
        return this.mDraweeHolder.f();
    }

    public Drawable getTopLevelDrawable() {
        return this.mDraweeHolder.g();
    }

    public boolean hasController() {
        return this.mDraweeHolder.e() != null;
    }

    public boolean hasHierarchy() {
        return this.mDraweeHolder.h();
    }

    protected void onAttach() {
        doAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        onAttach();
    }

    protected void onDetach() {
        doDetach();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        onDetach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
        onAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i10, int i11) {
        a.C0350a c0350a = this.mMeasureSpec;
        c0350a.f19537a = i10;
        c0350a.f19538b = i11;
        a.b(c0350a, this.mAspectRatio, getLayoutParams(), getPaddingLeft() + getPaddingRight(), getPaddingTop() + getPaddingBottom());
        a.C0350a c0350a2 = this.mMeasureSpec;
        super.onMeasure(c0350a2.f19537a, c0350a2.f19538b);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        b();
        onDetach();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.mDraweeHolder.m(motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        b();
    }

    public void resetActualImage() {
        setController(null);
    }

    public void setAspectRatio(float f10) {
        if (f10 == this.mAspectRatio) {
            return;
        }
        this.mAspectRatio = f10;
        requestLayout();
    }

    public void setController(U3.a aVar) {
        this.mDraweeHolder.p(aVar);
        super.setImageDrawable(this.mDraweeHolder.g());
    }

    public void setExtraData(Object obj) {
        this.mExtraData = obj;
    }

    public void setHierarchy(U3.b bVar) {
        this.mDraweeHolder.q(bVar);
        super.setImageDrawable(this.mDraweeHolder.g());
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i10) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageResource(i10);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        a(getContext());
        this.mDraweeHolder.o();
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z10) {
        this.mLegacyVisibilityHandlingEnabled = z10;
    }

    @Override // android.view.View
    public String toString() {
        i.a aVarB = i.b(this);
        b bVar = this.mDraweeHolder;
        return aVarB.b("holder", bVar != null ? bVar.toString() : "<no holder set>").toString();
    }
}
