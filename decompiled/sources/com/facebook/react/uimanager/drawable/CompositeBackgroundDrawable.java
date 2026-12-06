package com.facebook.react.uimanager.drawable;

import Pb.g;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.style.BorderInsets;
import com.facebook.react.uimanager.style.BorderRadiusStyle;
import com.facebook.react.uimanager.style.ComputedBorderRadius;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.u;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class CompositeBackgroundDrawable extends LayerDrawable {
    private static final int BACKGROUND_ID = 3;
    private static final int BORDER_ID = 4;
    private static final int CSS_BACKGROUND_ID = 2;
    private static final Companion Companion = new Companion(null);
    private static final int FEEDBACK_UNDERLAY_ID = 5;
    private static final int INNER_SHADOWS_ID = 6;
    private static final int ORIGINAL_BACKGROUND_ID = 0;
    private static final int OUTER_SHADOWS_ID = 1;
    private static final int OUTLINE_ID = 7;
    private BackgroundDrawable background;
    private BorderDrawable border;
    private BorderInsets borderInsets;
    private BorderRadiusStyle borderRadius;
    private final Context context;
    private final CSSBackgroundDrawable cssBackground;
    private Drawable feedbackUnderlay;
    private LayerDrawable innerShadows;
    private final Drawable originalBackground;
    private LayerDrawable outerShadows;
    private OutlineDrawable outline;

    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable$withNewBackground$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 extends AbstractC2192n implements Function1 {
        AnonymousClass1(Object obj) {
            super(1, obj, g.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((BackgroundDrawable) obj);
            return H.f36859a;
        }

        public final void invoke(BackgroundDrawable backgroundDrawable) {
            ((g) this.receiver).set(backgroundDrawable);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable$withNewBorder$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14761 extends AbstractC2192n implements Function1 {
        C14761(Object obj) {
            super(1, obj, g.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((BorderDrawable) obj);
            return H.f36859a;
        }

        public final void invoke(BorderDrawable borderDrawable) {
            ((g) this.receiver).set(borderDrawable);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable$withNewFeedbackUnderlay$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14781 extends AbstractC2192n implements Function1 {
        C14781(Object obj) {
            super(1, obj, g.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Drawable) obj);
            return H.f36859a;
        }

        public final void invoke(Drawable drawable) {
            ((g) this.receiver).set(drawable);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable$withNewInnerShadow$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14801 extends AbstractC2192n implements Function1 {
        C14801(Object obj) {
            super(1, obj, g.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LayerDrawable) obj);
            return H.f36859a;
        }

        public final void invoke(LayerDrawable layerDrawable) {
            ((g) this.receiver).set(layerDrawable);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable$withNewOuterShadow$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14821 extends AbstractC2192n implements Function1 {
        C14821(Object obj) {
            super(1, obj, g.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((LayerDrawable) obj);
            return H.f36859a;
        }

        public final void invoke(LayerDrawable layerDrawable) {
            ((g) this.receiver).set(layerDrawable);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable$withNewOutline$1, reason: invalid class name and case insensitive filesystem */
    /* synthetic */ class C14841 extends AbstractC2192n implements Function1 {
        C14841(Object obj) {
            super(1, obj, g.class, "set", "set(Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((OutlineDrawable) obj);
            return H.f36859a;
        }

        public final void invoke(OutlineDrawable outlineDrawable) {
            ((g) this.receiver).set(outlineDrawable);
        }
    }

    public /* synthetic */ CompositeBackgroundDrawable(Context context, Drawable drawable, LayerDrawable layerDrawable, CSSBackgroundDrawable cSSBackgroundDrawable, BackgroundDrawable backgroundDrawable, BorderDrawable borderDrawable, Drawable drawable2, LayerDrawable layerDrawable2, OutlineDrawable outlineDrawable, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : drawable, (i10 & 4) != 0 ? null : layerDrawable, (i10 & 8) != 0 ? null : cSSBackgroundDrawable, (i10 & 16) != 0 ? null : backgroundDrawable, (i10 & 32) != 0 ? null : borderDrawable, (i10 & 64) != 0 ? null : drawable2, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : layerDrawable2, (i10 & 256) != 0 ? null : outlineDrawable);
    }

    private final void addLayer(Drawable drawable, int i10) {
        if (drawable == null) {
            return;
        }
        addLayer(drawable);
        drawable.setCallback(this);
        setId(getNumberOfLayers() - 1, i10);
        invalidateSelf();
    }

    private final void insertNewLayer(Drawable drawable, int i10) {
        if (drawable == null) {
            return;
        }
        if (getNumberOfLayers() == 0) {
            addLayer(drawable, i10);
            return;
        }
        int numberOfLayers = getNumberOfLayers();
        for (int i11 = 0; i11 < numberOfLayers; i11++) {
            if (i10 < getId(i11)) {
                Drawable drawable2 = getDrawable(i11);
                q.f(drawable2, "getDrawable(...)");
                int id = getId(i11);
                setDrawable(i11, drawable);
                setId(i11, i10);
                insertNewLayer(drawable2, id);
                return;
            }
            if (i11 == getNumberOfLayers() - 1) {
                addLayer(drawable, i10);
                return;
            }
        }
    }

    private final boolean updateLayer(Drawable drawable, int i10) {
        if (drawable == null) {
            return findDrawableByLayerId(i10) == null;
        }
        if (findDrawableByLayerId(i10) == null) {
            insertNewLayer(drawable, i10);
        } else {
            setDrawableByLayerId(i10, drawable);
        }
        invalidateSelf();
        return true;
    }

    private final <T extends Drawable> CompositeBackgroundDrawable withNewLayer(T t10, int i10, Function1 function1) {
        function1.invoke(t10);
        if (ReactNativeFeatureFlags.enableNewBackgroundAndBorderDrawables() && updateLayer(t10, i10)) {
            return this;
        }
        CompositeBackgroundDrawable compositeBackgroundDrawable = new CompositeBackgroundDrawable(this.context, this.originalBackground, this.outerShadows, this.cssBackground, this.background, this.border, this.feedbackUnderlay, this.innerShadows, this.outline);
        compositeBackgroundDrawable.borderInsets = this.borderInsets;
        compositeBackgroundDrawable.borderRadius = this.borderRadius;
        return compositeBackgroundDrawable;
    }

    public final BackgroundDrawable getBackground() {
        return this.background;
    }

    public final BorderDrawable getBorder() {
        return this.border;
    }

    public final BorderInsets getBorderInsets() {
        return this.borderInsets;
    }

    public final BorderRadiusStyle getBorderRadius() {
        return this.borderRadius;
    }

    public final CSSBackgroundDrawable getCssBackground() {
        return this.cssBackground;
    }

    public final Drawable getFeedbackUnderlay() {
        return this.feedbackUnderlay;
    }

    public final LayerDrawable getInnerShadows() {
        return this.innerShadows;
    }

    public final Drawable getOriginalBackground() {
        return this.originalBackground;
    }

    public final LayerDrawable getOuterShadows() {
        return this.outerShadows;
    }

    public final OutlineDrawable getOutline() {
        return this.outline;
    }

    public final void setBorderInsets(BorderInsets borderInsets) {
        this.borderInsets = borderInsets;
    }

    public final void setBorderRadius(BorderRadiusStyle borderRadiusStyle) {
        this.borderRadius = borderRadiusStyle;
    }

    public final CompositeBackgroundDrawable withNewBackground(BackgroundDrawable backgroundDrawable) {
        return withNewLayer(backgroundDrawable, 3, new AnonymousClass1(new u(this) { // from class: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable.withNewBackground.2
            @Override // kotlin.jvm.internal.u, Pb.j
            public Object get() {
                return ((CompositeBackgroundDrawable) this.receiver).getBackground();
            }

            @Override // kotlin.jvm.internal.u, Pb.g
            public void set(Object obj) {
                ((CompositeBackgroundDrawable) this.receiver).background = (BackgroundDrawable) obj;
            }
        }));
    }

    public final CompositeBackgroundDrawable withNewBorder(BorderDrawable borderDrawable) {
        return withNewLayer(borderDrawable, 4, new C14761(new u(this) { // from class: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable.withNewBorder.2
            @Override // kotlin.jvm.internal.u, Pb.j
            public Object get() {
                return ((CompositeBackgroundDrawable) this.receiver).getBorder();
            }

            @Override // kotlin.jvm.internal.u, Pb.g
            public void set(Object obj) {
                ((CompositeBackgroundDrawable) this.receiver).border = (BorderDrawable) obj;
            }
        }));
    }

    public final CompositeBackgroundDrawable withNewCssBackground(CSSBackgroundDrawable cSSBackgroundDrawable) {
        CompositeBackgroundDrawable compositeBackgroundDrawable = new CompositeBackgroundDrawable(this.context, this.originalBackground, this.outerShadows, cSSBackgroundDrawable, this.background, this.border, this.feedbackUnderlay, this.innerShadows, this.outline);
        compositeBackgroundDrawable.borderInsets = this.borderInsets;
        compositeBackgroundDrawable.borderRadius = this.borderRadius;
        return compositeBackgroundDrawable;
    }

    public final CompositeBackgroundDrawable withNewFeedbackUnderlay(Drawable drawable) {
        return withNewLayer(drawable, 5, new C14781(new u(this) { // from class: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable.withNewFeedbackUnderlay.2
            @Override // kotlin.jvm.internal.u, Pb.j
            public Object get() {
                return ((CompositeBackgroundDrawable) this.receiver).getFeedbackUnderlay();
            }

            @Override // kotlin.jvm.internal.u, Pb.g
            public void set(Object obj) {
                ((CompositeBackgroundDrawable) this.receiver).feedbackUnderlay = (Drawable) obj;
            }
        }));
    }

    public final CompositeBackgroundDrawable withNewInnerShadow(LayerDrawable layerDrawable) {
        return withNewLayer(layerDrawable, 6, new C14801(new u(this) { // from class: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable.withNewInnerShadow.2
            @Override // kotlin.jvm.internal.u, Pb.j
            public Object get() {
                return ((CompositeBackgroundDrawable) this.receiver).getInnerShadows();
            }

            @Override // kotlin.jvm.internal.u, Pb.g
            public void set(Object obj) {
                ((CompositeBackgroundDrawable) this.receiver).innerShadows = (LayerDrawable) obj;
            }
        }));
    }

    public final CompositeBackgroundDrawable withNewOuterShadow(LayerDrawable layerDrawable) {
        return withNewLayer(layerDrawable, 1, new C14821(new u(this) { // from class: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable.withNewOuterShadow.2
            @Override // kotlin.jvm.internal.u, Pb.j
            public Object get() {
                return ((CompositeBackgroundDrawable) this.receiver).getOuterShadows();
            }

            @Override // kotlin.jvm.internal.u, Pb.g
            public void set(Object obj) {
                ((CompositeBackgroundDrawable) this.receiver).outerShadows = (LayerDrawable) obj;
            }
        }));
    }

    public final CompositeBackgroundDrawable withNewOutline(OutlineDrawable outlineDrawable) {
        return withNewLayer(outlineDrawable, 7, new C14841(new u(this) { // from class: com.facebook.react.uimanager.drawable.CompositeBackgroundDrawable.withNewOutline.2
            @Override // kotlin.jvm.internal.u, Pb.j
            public Object get() {
                return ((CompositeBackgroundDrawable) this.receiver).getOutline();
            }

            @Override // kotlin.jvm.internal.u, Pb.g
            public void set(Object obj) {
                ((CompositeBackgroundDrawable) this.receiver).outline = (OutlineDrawable) obj;
            }
        }));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeBackgroundDrawable(Context context, Drawable drawable, LayerDrawable layerDrawable, CSSBackgroundDrawable cSSBackgroundDrawable, BackgroundDrawable backgroundDrawable, BorderDrawable borderDrawable, Drawable drawable2, LayerDrawable layerDrawable2, OutlineDrawable outlineDrawable) {
        super(new Drawable[0]);
        q.g(context, "context");
        this.context = context;
        this.originalBackground = drawable;
        this.cssBackground = cSSBackgroundDrawable;
        this.outerShadows = layerDrawable;
        this.background = backgroundDrawable;
        this.border = borderDrawable;
        this.feedbackUnderlay = drawable2;
        this.innerShadows = layerDrawable2;
        this.outline = outlineDrawable;
        setPaddingMode(1);
        addLayer(drawable, 0);
        addLayer(layerDrawable, 1);
        addLayer(cSSBackgroundDrawable, 2);
        addLayer(backgroundDrawable, 3);
        addLayer(borderDrawable, 4);
        addLayer(drawable2, 5);
        addLayer(layerDrawable2, 6);
        addLayer(outlineDrawable, 7);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        q.g(outline, "outline");
        BorderRadiusStyle borderRadiusStyle = this.borderRadius;
        if (borderRadiusStyle == null || !borderRadiusStyle.hasRoundedBorders()) {
            outline.setRect(getBounds());
            return;
        }
        Path path = new Path();
        BorderRadiusStyle borderRadiusStyle2 = this.borderRadius;
        ComputedBorderRadius computedBorderRadiusResolve = borderRadiusStyle2 != null ? borderRadiusStyle2.resolve(getLayoutDirection(), this.context, getBounds().width(), getBounds().height()) : null;
        BorderInsets borderInsets = this.borderInsets;
        RectF rectFResolve = borderInsets != null ? borderInsets.resolve(getLayoutDirection(), this.context) : null;
        if (computedBorderRadiusResolve != null) {
            RectF rectF = new RectF(getBounds());
            PixelUtil pixelUtil = PixelUtil.INSTANCE;
            path.addRoundRect(rectF, new float[]{pixelUtil.dpToPx(computedBorderRadiusResolve.getTopLeft().getHorizontal() + (rectFResolve != null ? rectFResolve.left : 0.0f)), pixelUtil.dpToPx(computedBorderRadiusResolve.getTopLeft().getVertical() + (rectFResolve != null ? rectFResolve.top : 0.0f)), pixelUtil.dpToPx(computedBorderRadiusResolve.getTopRight().getHorizontal() + (rectFResolve != null ? rectFResolve.right : 0.0f)), pixelUtil.dpToPx(computedBorderRadiusResolve.getTopRight().getVertical() + (rectFResolve != null ? rectFResolve.top : 0.0f)), pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomRight().getHorizontal() + (rectFResolve != null ? rectFResolve.right : 0.0f)), pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomRight().getVertical() + (rectFResolve != null ? rectFResolve.bottom : 0.0f)), pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomLeft().getHorizontal() + (rectFResolve != null ? rectFResolve.left : 0.0f)), pixelUtil.dpToPx(computedBorderRadiusResolve.getBottomLeft().getVertical() + (rectFResolve != null ? rectFResolve.bottom : 0.0f))}, Path.Direction.CW);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            outline.setConvexPath(path);
        }
    }
}
