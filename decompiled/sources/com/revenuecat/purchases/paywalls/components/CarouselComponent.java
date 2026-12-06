package com.revenuecat.purchases.paywalls.components;

import androidx.compose.runtime.Immutable;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.paywalls.components.common.Background;
import com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer;
import com.revenuecat.purchases.paywalls.components.common.ComponentOverride;
import com.revenuecat.purchases.paywalls.components.properties.Border;
import com.revenuecat.purchases.paywalls.components.properties.Border$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shadow;
import com.revenuecat.purchases.paywalls.components.properties.Shadow$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shape;
import com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.SizeConstraint;
import com.revenuecat.purchases.paywalls.components.properties.VerticalAlignment;
import com.revenuecat.purchases.paywalls.components.properties.VerticalAlignmentDeserializer;
import ic.AbstractC2036a0;
import ic.B;
import ic.C2043e;
import ic.C2046h;
import ic.H;
import ic.k0;
import ic.w0;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p111hc.d;
import p293vb.z;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@InternalRevenueCatAPI
public final class CarouselComponent implements PaywallComponent {
    private final AutoAdvancePages autoAdvance;
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Border border;
    private final Integer initialPageIndex;
    private final Boolean loop;
    private final Padding margin;
    private final List<ComponentOverride<PartialCarouselComponent>> overrides;
    private final Padding padding;
    private final VerticalAlignment pageAlignment;
    private final PageControl pageControl;
    private final Integer pagePeek;
    private final Float pageSpacing;
    private final List<StackComponent> pages;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final Boolean visible;
    public static final Companion Companion = new Companion(null);
    private static final b[] $childSerializers = {new C2043e(StackComponent$$serializer.INSTANCE), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, new C2043e(ComponentOverride.Companion.serializer(PartialCarouselComponent$$serializer.INSTANCE))};

    public static final class AutoAdvancePages {
        public static final Companion Companion = new Companion(null);
        private final int msTimePerPage;
        private final int msTransitionTime;
        private final TransitionType transitionType;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b serializer() {
                return CarouselComponent$AutoAdvancePages$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public enum TransitionType {
            FADE,
            SLIDE;

            public static final Companion Companion = new Companion(null);

            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final b serializer() {
                    return CarouselTransitionTypeDeserializer.INSTANCE;
                }

                private Companion() {
                }
            }
        }

        public /* synthetic */ AutoAdvancePages(int i10, int i11, int i12, TransitionType transitionType, k0 k0Var) {
            if (3 != (i10 & 3)) {
                AbstractC2036a0.a(i10, 3, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE.getDescriptor());
            }
            this.msTimePerPage = i11;
            this.msTransitionTime = i12;
            if ((i10 & 4) == 0) {
                this.transitionType = null;
            } else {
                this.transitionType = transitionType;
            }
        }

        public static /* synthetic */ void getMsTimePerPage$annotations() {
        }

        public static /* synthetic */ void getMsTransitionTime$annotations() {
        }

        public static /* synthetic */ void getTransitionType$annotations() {
        }

        public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(AutoAdvancePages autoAdvancePages, d dVar, e eVar) {
            dVar.C(eVar, 0, autoAdvancePages.msTimePerPage);
            dVar.C(eVar, 1, autoAdvancePages.msTransitionTime);
            if (!dVar.s(eVar, 2) && autoAdvancePages.transitionType == null) {
                return;
            }
            dVar.f(eVar, 2, CarouselTransitionTypeDeserializer.INSTANCE, autoAdvancePages.transitionType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AutoAdvancePages)) {
                return false;
            }
            AutoAdvancePages autoAdvancePages = (AutoAdvancePages) obj;
            return this.msTimePerPage == autoAdvancePages.msTimePerPage && this.msTransitionTime == autoAdvancePages.msTransitionTime && this.transitionType == autoAdvancePages.transitionType;
        }

        public final /* synthetic */ int getMsTimePerPage() {
            return this.msTimePerPage;
        }

        public final /* synthetic */ int getMsTransitionTime() {
            return this.msTransitionTime;
        }

        public final /* synthetic */ TransitionType getTransitionType() {
            return this.transitionType;
        }

        public int hashCode() {
            int i10 = ((this.msTimePerPage * 31) + this.msTransitionTime) * 31;
            TransitionType transitionType = this.transitionType;
            return i10 + (transitionType == null ? 0 : transitionType.hashCode());
        }

        public String toString() {
            return "AutoAdvancePages(msTimePerPage=" + this.msTimePerPage + ", msTransitionTime=" + this.msTransitionTime + ", transitionType=" + this.transitionType + ')';
        }

        public AutoAdvancePages(int i10, int i11, TransitionType transitionType) {
            this.msTimePerPage = i10;
            this.msTransitionTime = i11;
            this.transitionType = transitionType;
        }

        public /* synthetic */ AutoAdvancePages(int i10, int i11, TransitionType transitionType, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, (i12 & 4) != 0 ? null : transitionType);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return CarouselComponent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ CarouselComponent(int i10, List list, Boolean bool, Integer num, VerticalAlignment verticalAlignment, Size size, Integer num2, Float f10, ColorScheme colorScheme, Background background, Padding padding, Padding padding2, Shape shape, Border border, Shadow shadow, PageControl pageControl, Boolean bool2, AutoAdvancePages autoAdvancePages, List list2, k0 k0Var) {
        if (9 != (i10 & 9)) {
            AbstractC2036a0.a(i10, 9, CarouselComponent$$serializer.INSTANCE.getDescriptor());
        }
        this.pages = list;
        if ((i10 & 2) == 0) {
            this.visible = null;
        } else {
            this.visible = bool;
        }
        if ((i10 & 4) == 0) {
            this.initialPageIndex = null;
        } else {
            this.initialPageIndex = num;
        }
        this.pageAlignment = verticalAlignment;
        if ((i10 & 16) == 0) {
            SizeConstraint.Fit fit2 = SizeConstraint.Fit.INSTANCE;
            this.size = new Size(fit2, fit2);
        } else {
            this.size = size;
        }
        if ((i10 & 32) == 0) {
            this.pagePeek = null;
        } else {
            this.pagePeek = num2;
        }
        if ((i10 & 64) == 0) {
            this.pageSpacing = null;
        } else {
            this.pageSpacing = f10;
        }
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
            this.backgroundColor = null;
        } else {
            this.backgroundColor = colorScheme;
        }
        if ((i10 & 256) == 0) {
            this.background = null;
        } else {
            this.background = background;
        }
        if ((i10 & 512) == 0) {
            this.padding = Padding.Companion.getZero();
        } else {
            this.padding = padding;
        }
        if ((i10 & 1024) == 0) {
            this.margin = Padding.Companion.getZero();
        } else {
            this.margin = padding2;
        }
        if ((i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) == 0) {
            this.shape = null;
        } else {
            this.shape = shape;
        }
        if ((i10 & 4096) == 0) {
            this.border = null;
        } else {
            this.border = border;
        }
        if ((i10 & 8192) == 0) {
            this.shadow = null;
        } else {
            this.shadow = shadow;
        }
        if ((i10 & 16384) == 0) {
            this.pageControl = null;
        } else {
            this.pageControl = pageControl;
        }
        if ((32768 & i10) == 0) {
            this.loop = null;
        } else {
            this.loop = bool2;
        }
        if ((65536 & i10) == 0) {
            this.autoAdvance = null;
        } else {
            this.autoAdvance = autoAdvancePages;
        }
        this.overrides = (i10 & 131072) == 0 ? AbstractC2399p.k() : list2;
    }

    public static /* synthetic */ void getAutoAdvance$annotations() {
    }

    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    public static /* synthetic */ void getInitialPageIndex$annotations() {
    }

    public static /* synthetic */ void getPageAlignment$annotations() {
    }

    public static /* synthetic */ void getPageControl$annotations() {
    }

    public static /* synthetic */ void getPagePeek$annotations() {
    }

    public static /* synthetic */ void getPageSpacing$annotations() {
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(CarouselComponent carouselComponent, d dVar, e eVar) {
        b[] bVarArr = $childSerializers;
        dVar.e(eVar, 0, bVarArr[0], carouselComponent.pages);
        if (dVar.s(eVar, 1) || carouselComponent.visible != null) {
            dVar.f(eVar, 1, C2046h.f29720a, carouselComponent.visible);
        }
        if (dVar.s(eVar, 2) || carouselComponent.initialPageIndex != null) {
            dVar.f(eVar, 2, H.f29665a, carouselComponent.initialPageIndex);
        }
        dVar.e(eVar, 3, VerticalAlignmentDeserializer.INSTANCE, carouselComponent.pageAlignment);
        if (dVar.s(eVar, 4)) {
            dVar.e(eVar, 4, Size$$serializer.INSTANCE, carouselComponent.size);
        } else {
            Size size = carouselComponent.size;
            SizeConstraint.Fit fit2 = SizeConstraint.Fit.INSTANCE;
            if (!q.b(size, new Size(fit2, fit2))) {
                dVar.e(eVar, 4, Size$$serializer.INSTANCE, carouselComponent.size);
            }
        }
        if (dVar.s(eVar, 5) || carouselComponent.pagePeek != null) {
            dVar.f(eVar, 5, H.f29665a, carouselComponent.pagePeek);
        }
        if (dVar.s(eVar, 6) || carouselComponent.pageSpacing != null) {
            dVar.f(eVar, 6, B.f29653a, carouselComponent.pageSpacing);
        }
        if (dVar.s(eVar, 7) || carouselComponent.backgroundColor != null) {
            dVar.f(eVar, 7, ColorScheme$$serializer.INSTANCE, carouselComponent.backgroundColor);
        }
        if (dVar.s(eVar, 8) || carouselComponent.background != null) {
            dVar.f(eVar, 8, BackgroundDeserializer.INSTANCE, carouselComponent.background);
        }
        if (dVar.s(eVar, 9) || !q.b(carouselComponent.padding, Padding.Companion.getZero())) {
            dVar.e(eVar, 9, Padding$$serializer.INSTANCE, carouselComponent.padding);
        }
        if (dVar.s(eVar, 10) || !q.b(carouselComponent.margin, Padding.Companion.getZero())) {
            dVar.e(eVar, 10, Padding$$serializer.INSTANCE, carouselComponent.margin);
        }
        if (dVar.s(eVar, 11) || carouselComponent.shape != null) {
            dVar.f(eVar, 11, ShapeDeserializer.INSTANCE, carouselComponent.shape);
        }
        if (dVar.s(eVar, 12) || carouselComponent.border != null) {
            dVar.f(eVar, 12, Border$$serializer.INSTANCE, carouselComponent.border);
        }
        if (dVar.s(eVar, 13) || carouselComponent.shadow != null) {
            dVar.f(eVar, 13, Shadow$$serializer.INSTANCE, carouselComponent.shadow);
        }
        if (dVar.s(eVar, 14) || carouselComponent.pageControl != null) {
            dVar.f(eVar, 14, CarouselComponent$PageControl$$serializer.INSTANCE, carouselComponent.pageControl);
        }
        if (dVar.s(eVar, 15) || carouselComponent.loop != null) {
            dVar.f(eVar, 15, C2046h.f29720a, carouselComponent.loop);
        }
        if (dVar.s(eVar, 16) || carouselComponent.autoAdvance != null) {
            dVar.f(eVar, 16, CarouselComponent$AutoAdvancePages$$serializer.INSTANCE, carouselComponent.autoAdvance);
        }
        if (!dVar.s(eVar, 17) && q.b(carouselComponent.overrides, AbstractC2399p.k())) {
            return;
        }
        dVar.e(eVar, 17, bVarArr[17], carouselComponent.overrides);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CarouselComponent)) {
            return false;
        }
        CarouselComponent carouselComponent = (CarouselComponent) obj;
        return q.b(this.pages, carouselComponent.pages) && q.b(this.visible, carouselComponent.visible) && q.b(this.initialPageIndex, carouselComponent.initialPageIndex) && this.pageAlignment == carouselComponent.pageAlignment && q.b(this.size, carouselComponent.size) && q.b(this.pagePeek, carouselComponent.pagePeek) && q.b(this.pageSpacing, carouselComponent.pageSpacing) && q.b(this.backgroundColor, carouselComponent.backgroundColor) && q.b(this.background, carouselComponent.background) && q.b(this.padding, carouselComponent.padding) && q.b(this.margin, carouselComponent.margin) && q.b(this.shape, carouselComponent.shape) && q.b(this.border, carouselComponent.border) && q.b(this.shadow, carouselComponent.shadow) && q.b(this.pageControl, carouselComponent.pageControl) && q.b(this.loop, carouselComponent.loop) && q.b(this.autoAdvance, carouselComponent.autoAdvance) && q.b(this.overrides, carouselComponent.overrides);
    }

    public final /* synthetic */ AutoAdvancePages getAutoAdvance() {
        return this.autoAdvance;
    }

    public final /* synthetic */ Background getBackground() {
        return this.background;
    }

    public final /* synthetic */ ColorScheme getBackgroundColor() {
        return this.backgroundColor;
    }

    public final /* synthetic */ Border getBorder() {
        return this.border;
    }

    public final /* synthetic */ Integer getInitialPageIndex() {
        return this.initialPageIndex;
    }

    public final /* synthetic */ Boolean getLoop() {
        return this.loop;
    }

    public final /* synthetic */ Padding getMargin() {
        return this.margin;
    }

    public final /* synthetic */ List getOverrides() {
        return this.overrides;
    }

    public final /* synthetic */ Padding getPadding() {
        return this.padding;
    }

    public final /* synthetic */ VerticalAlignment getPageAlignment() {
        return this.pageAlignment;
    }

    public final /* synthetic */ PageControl getPageControl() {
        return this.pageControl;
    }

    public final /* synthetic */ Integer getPagePeek() {
        return this.pagePeek;
    }

    public final /* synthetic */ Float getPageSpacing() {
        return this.pageSpacing;
    }

    public final /* synthetic */ List getPages() {
        return this.pages;
    }

    public final /* synthetic */ Shadow getShadow() {
        return this.shadow;
    }

    public final /* synthetic */ Shape getShape() {
        return this.shape;
    }

    public final /* synthetic */ Size getSize() {
        return this.size;
    }

    public final /* synthetic */ Boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        int iHashCode = this.pages.hashCode() * 31;
        Boolean bool = this.visible;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.initialPageIndex;
        int iHashCode3 = (((((iHashCode2 + (num == null ? 0 : num.hashCode())) * 31) + this.pageAlignment.hashCode()) * 31) + this.size.hashCode()) * 31;
        Integer num2 = this.pagePeek;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f10 = this.pageSpacing;
        int iHashCode5 = (iHashCode4 + (f10 == null ? 0 : f10.hashCode())) * 31;
        ColorScheme colorScheme = this.backgroundColor;
        int iHashCode6 = (iHashCode5 + (colorScheme == null ? 0 : colorScheme.hashCode())) * 31;
        Background background = this.background;
        int iHashCode7 = (((((iHashCode6 + (background == null ? 0 : background.hashCode())) * 31) + this.padding.hashCode()) * 31) + this.margin.hashCode()) * 31;
        Shape shape = this.shape;
        int iHashCode8 = (iHashCode7 + (shape == null ? 0 : shape.hashCode())) * 31;
        Border border = this.border;
        int iHashCode9 = (iHashCode8 + (border == null ? 0 : border.hashCode())) * 31;
        Shadow shadow = this.shadow;
        int iHashCode10 = (iHashCode9 + (shadow == null ? 0 : shadow.hashCode())) * 31;
        PageControl pageControl = this.pageControl;
        int iHashCode11 = (iHashCode10 + (pageControl == null ? 0 : pageControl.hashCode())) * 31;
        Boolean bool2 = this.loop;
        int iHashCode12 = (iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        AutoAdvancePages autoAdvancePages = this.autoAdvance;
        return ((iHashCode12 + (autoAdvancePages != null ? autoAdvancePages.hashCode() : 0)) * 31) + this.overrides.hashCode();
    }

    public String toString() {
        return "CarouselComponent(pages=" + this.pages + ", visible=" + this.visible + ", initialPageIndex=" + this.initialPageIndex + ", pageAlignment=" + this.pageAlignment + ", size=" + this.size + ", pagePeek=" + this.pagePeek + ", pageSpacing=" + this.pageSpacing + ", backgroundColor=" + this.backgroundColor + ", background=" + this.background + ", padding=" + this.padding + ", margin=" + this.margin + ", shape=" + this.shape + ", border=" + this.border + ", shadow=" + this.shadow + ", pageControl=" + this.pageControl + ", loop=" + this.loop + ", autoAdvance=" + this.autoAdvance + ", overrides=" + this.overrides + ')';
    }

    @Immutable
    public static final class PageControl {
        public static final Companion Companion = new Companion(null);
        private final Indicator active;
        private final ColorScheme backgroundColor;
        private final Border border;

        /* JADX INFO: renamed from: default, reason: not valid java name */
        private final Indicator f1default;
        private final Padding margin;
        private final Padding padding;
        private final Position position;
        private final Shadow shadow;
        private final Shape shape;
        private final Integer spacing;

        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final b serializer() {
                return CarouselComponent$PageControl$$serializer.INSTANCE;
            }

            private Companion() {
            }
        }

        public static final class Indicator {
            public static final Companion Companion = new Companion(null);
            private final ColorScheme color;
            private final int height;
            private final ColorScheme strokeColor;
            private final z strokeWidth;
            private final int width;

            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final b serializer() {
                    return CarouselComponent$PageControl$Indicator$$serializer.INSTANCE;
                }

                private Companion() {
                }
            }

            public /* synthetic */ Indicator(int i10, int i11, ColorScheme colorScheme, ColorScheme colorScheme2, z zVar, DefaultConstructorMarker defaultConstructorMarker) {
                this(i10, i11, colorScheme, colorScheme2, zVar);
            }

            public static /* synthetic */ void getStrokeColor$annotations() {
            }

            /* JADX INFO: renamed from: getStrokeWidth-0hXNFcg$annotations, reason: not valid java name */
            public static /* synthetic */ void m217getStrokeWidth0hXNFcg$annotations() {
            }

            public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(Indicator indicator, d dVar, e eVar) {
                w0 w0Var = w0.f29781a;
                dVar.e(eVar, 0, w0Var, z.a(indicator.width));
                dVar.e(eVar, 1, w0Var, z.a(indicator.height));
                ColorScheme$$serializer colorScheme$$serializer = ColorScheme$$serializer.INSTANCE;
                dVar.e(eVar, 2, colorScheme$$serializer, indicator.color);
                if (dVar.s(eVar, 3) || indicator.strokeColor != null) {
                    dVar.f(eVar, 3, colorScheme$$serializer, indicator.strokeColor);
                }
                if (!dVar.s(eVar, 4) && indicator.strokeWidth == null) {
                    return;
                }
                dVar.f(eVar, 4, w0Var, indicator.strokeWidth);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Indicator)) {
                    return false;
                }
                Indicator indicator = (Indicator) obj;
                return this.width == indicator.width && this.height == indicator.height && q.b(this.color, indicator.color) && q.b(this.strokeColor, indicator.strokeColor) && q.b(this.strokeWidth, indicator.strokeWidth);
            }

            public final /* synthetic */ ColorScheme getColor() {
                return this.color;
            }

            /* JADX INFO: renamed from: getHeight-pVg5ArA, reason: not valid java name */
            public final /* synthetic */ int m218getHeightpVg5ArA() {
                return this.height;
            }

            public final /* synthetic */ ColorScheme getStrokeColor() {
                return this.strokeColor;
            }

            /* JADX INFO: renamed from: getStrokeWidth-0hXNFcg, reason: not valid java name */
            public final /* synthetic */ z m219getStrokeWidth0hXNFcg() {
                return this.strokeWidth;
            }

            /* JADX INFO: renamed from: getWidth-pVg5ArA, reason: not valid java name */
            public final /* synthetic */ int m220getWidthpVg5ArA() {
                return this.width;
            }

            public int hashCode() {
                int iHashCode = ((((this.width * 31) + this.height) * 31) + this.color.hashCode()) * 31;
                ColorScheme colorScheme = this.strokeColor;
                int iHashCode2 = (iHashCode + (colorScheme == null ? 0 : colorScheme.hashCode())) * 31;
                z zVar = this.strokeWidth;
                return iHashCode2 + (zVar != null ? z.e(zVar.g()) : 0);
            }

            public String toString() {
                return "Indicator(width=" + ((Object) z.f(this.width)) + ", height=" + ((Object) z.f(this.height)) + ", color=" + this.color + ", strokeColor=" + this.strokeColor + ", strokeWidth=" + this.strokeWidth + ')';
            }

            public /* synthetic */ Indicator(int i10, z zVar, z zVar2, ColorScheme colorScheme, ColorScheme colorScheme2, z zVar3, k0 k0Var, DefaultConstructorMarker defaultConstructorMarker) {
                this(i10, zVar, zVar2, colorScheme, colorScheme2, zVar3, k0Var);
            }

            private Indicator(int i10, int i11, ColorScheme color, ColorScheme colorScheme, z zVar) {
                q.g(color, "color");
                this.width = i10;
                this.height = i11;
                this.color = color;
                this.strokeColor = colorScheme;
                this.strokeWidth = zVar;
            }

            private Indicator(int i10, z zVar, z zVar2, ColorScheme colorScheme, ColorScheme colorScheme2, z zVar3, k0 k0Var) {
                if (7 != (i10 & 7)) {
                    AbstractC2036a0.a(i10, 7, CarouselComponent$PageControl$Indicator$$serializer.INSTANCE.getDescriptor());
                }
                this.width = zVar.g();
                this.height = zVar2.g();
                this.color = colorScheme;
                if ((i10 & 8) == 0) {
                    this.strokeColor = null;
                } else {
                    this.strokeColor = colorScheme2;
                }
                if ((i10 & 16) == 0) {
                    this.strokeWidth = null;
                } else {
                    this.strokeWidth = zVar3;
                }
            }

            public /* synthetic */ Indicator(int i10, int i11, ColorScheme colorScheme, ColorScheme colorScheme2, z zVar, int i12, DefaultConstructorMarker defaultConstructorMarker) {
                this(i10, i11, colorScheme, (i12 & 8) != 0 ? null : colorScheme2, (i12 & 16) != 0 ? null : zVar, null);
            }
        }

        public enum Position {
            TOP,
            BOTTOM;

            public static final Companion Companion = new Companion(null);

            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                public final b serializer() {
                    return CarouselPageControlPositionDeserializer.INSTANCE;
                }

                private Companion() {
                }
            }
        }

        public /* synthetic */ PageControl(int i10, Position position, Integer num, Padding padding, Padding padding2, ColorScheme colorScheme, Shape shape, Border border, Shadow shadow, Indicator indicator, Indicator indicator2, k0 k0Var) {
            if (769 != (i10 & 769)) {
                AbstractC2036a0.a(i10, 769, CarouselComponent$PageControl$$serializer.INSTANCE.getDescriptor());
            }
            this.position = position;
            if ((i10 & 2) == 0) {
                this.spacing = null;
            } else {
                this.spacing = num;
            }
            if ((i10 & 4) == 0) {
                this.padding = Padding.Companion.getZero();
            } else {
                this.padding = padding;
            }
            if ((i10 & 8) == 0) {
                this.margin = Padding.Companion.getZero();
            } else {
                this.margin = padding2;
            }
            if ((i10 & 16) == 0) {
                this.backgroundColor = null;
            } else {
                this.backgroundColor = colorScheme;
            }
            if ((i10 & 32) == 0) {
                this.shape = null;
            } else {
                this.shape = shape;
            }
            if ((i10 & 64) == 0) {
                this.border = null;
            } else {
                this.border = border;
            }
            if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
                this.shadow = null;
            } else {
                this.shadow = shadow;
            }
            this.active = indicator;
            this.f1default = indicator2;
        }

        public static /* synthetic */ void getBackgroundColor$annotations() {
        }

        public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(PageControl pageControl, d dVar, e eVar) {
            dVar.e(eVar, 0, CarouselPageControlPositionDeserializer.INSTANCE, pageControl.position);
            if (dVar.s(eVar, 1) || pageControl.spacing != null) {
                dVar.f(eVar, 1, H.f29665a, pageControl.spacing);
            }
            if (dVar.s(eVar, 2) || !q.b(pageControl.padding, Padding.Companion.getZero())) {
                dVar.e(eVar, 2, Padding$$serializer.INSTANCE, pageControl.padding);
            }
            if (dVar.s(eVar, 3) || !q.b(pageControl.margin, Padding.Companion.getZero())) {
                dVar.e(eVar, 3, Padding$$serializer.INSTANCE, pageControl.margin);
            }
            if (dVar.s(eVar, 4) || pageControl.backgroundColor != null) {
                dVar.f(eVar, 4, ColorScheme$$serializer.INSTANCE, pageControl.backgroundColor);
            }
            if (dVar.s(eVar, 5) || pageControl.shape != null) {
                dVar.f(eVar, 5, ShapeDeserializer.INSTANCE, pageControl.shape);
            }
            if (dVar.s(eVar, 6) || pageControl.border != null) {
                dVar.f(eVar, 6, Border$$serializer.INSTANCE, pageControl.border);
            }
            if (dVar.s(eVar, 7) || pageControl.shadow != null) {
                dVar.f(eVar, 7, Shadow$$serializer.INSTANCE, pageControl.shadow);
            }
            CarouselComponent$PageControl$Indicator$$serializer carouselComponent$PageControl$Indicator$$serializer = CarouselComponent$PageControl$Indicator$$serializer.INSTANCE;
            dVar.e(eVar, 8, carouselComponent$PageControl$Indicator$$serializer, pageControl.active);
            dVar.e(eVar, 9, carouselComponent$PageControl$Indicator$$serializer, pageControl.f1default);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PageControl)) {
                return false;
            }
            PageControl pageControl = (PageControl) obj;
            return this.position == pageControl.position && q.b(this.spacing, pageControl.spacing) && q.b(this.padding, pageControl.padding) && q.b(this.margin, pageControl.margin) && q.b(this.backgroundColor, pageControl.backgroundColor) && q.b(this.shape, pageControl.shape) && q.b(this.border, pageControl.border) && q.b(this.shadow, pageControl.shadow) && q.b(this.active, pageControl.active) && q.b(this.f1default, pageControl.f1default);
        }

        public final /* synthetic */ Indicator getActive() {
            return this.active;
        }

        public final /* synthetic */ ColorScheme getBackgroundColor() {
            return this.backgroundColor;
        }

        public final /* synthetic */ Border getBorder() {
            return this.border;
        }

        public final /* synthetic */ Indicator getDefault() {
            return this.f1default;
        }

        public final /* synthetic */ Padding getMargin() {
            return this.margin;
        }

        public final /* synthetic */ Padding getPadding() {
            return this.padding;
        }

        public final /* synthetic */ Position getPosition() {
            return this.position;
        }

        public final /* synthetic */ Shadow getShadow() {
            return this.shadow;
        }

        public final /* synthetic */ Shape getShape() {
            return this.shape;
        }

        public final /* synthetic */ Integer getSpacing() {
            return this.spacing;
        }

        public int hashCode() {
            int iHashCode = this.position.hashCode() * 31;
            Integer num = this.spacing;
            int iHashCode2 = (((((iHashCode + (num == null ? 0 : num.hashCode())) * 31) + this.padding.hashCode()) * 31) + this.margin.hashCode()) * 31;
            ColorScheme colorScheme = this.backgroundColor;
            int iHashCode3 = (iHashCode2 + (colorScheme == null ? 0 : colorScheme.hashCode())) * 31;
            Shape shape = this.shape;
            int iHashCode4 = (iHashCode3 + (shape == null ? 0 : shape.hashCode())) * 31;
            Border border = this.border;
            int iHashCode5 = (iHashCode4 + (border == null ? 0 : border.hashCode())) * 31;
            Shadow shadow = this.shadow;
            return ((((iHashCode5 + (shadow != null ? shadow.hashCode() : 0)) * 31) + this.active.hashCode()) * 31) + this.f1default.hashCode();
        }

        public String toString() {
            return "PageControl(position=" + this.position + ", spacing=" + this.spacing + ", padding=" + this.padding + ", margin=" + this.margin + ", backgroundColor=" + this.backgroundColor + ", shape=" + this.shape + ", border=" + this.border + ", shadow=" + this.shadow + ", active=" + this.active + ", default=" + this.f1default + ')';
        }

        public PageControl(Position position, Integer num, Padding padding, Padding margin, ColorScheme colorScheme, Shape shape, Border border, Shadow shadow, Indicator active, Indicator indicator) {
            q.g(position, "position");
            q.g(padding, "padding");
            q.g(margin, "margin");
            q.g(active, "active");
            q.g(indicator, "default");
            this.position = position;
            this.spacing = num;
            this.padding = padding;
            this.margin = margin;
            this.backgroundColor = colorScheme;
            this.shape = shape;
            this.border = border;
            this.shadow = shadow;
            this.active = active;
            this.f1default = indicator;
        }

        public /* synthetic */ PageControl(Position position, Integer num, Padding padding, Padding padding2, ColorScheme colorScheme, Shape shape, Border border, Shadow shadow, Indicator indicator, Indicator indicator2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(position, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? Padding.Companion.getZero() : padding, (i10 & 8) != 0 ? Padding.Companion.getZero() : padding2, (i10 & 16) != 0 ? null : colorScheme, (i10 & 32) != 0 ? null : shape, (i10 & 64) != 0 ? null : border, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : shadow, indicator, indicator2);
        }
    }

    public CarouselComponent(List<StackComponent> pages, Boolean bool, Integer num, VerticalAlignment pageAlignment, Size size, Integer num2, Float f10, ColorScheme colorScheme, Background background, Padding padding, Padding margin, Shape shape, Border border, Shadow shadow, PageControl pageControl, Boolean bool2, AutoAdvancePages autoAdvancePages, List<ComponentOverride<PartialCarouselComponent>> overrides) {
        q.g(pages, "pages");
        q.g(pageAlignment, "pageAlignment");
        q.g(size, "size");
        q.g(padding, "padding");
        q.g(margin, "margin");
        q.g(overrides, "overrides");
        this.pages = pages;
        this.visible = bool;
        this.initialPageIndex = num;
        this.pageAlignment = pageAlignment;
        this.size = size;
        this.pagePeek = num2;
        this.pageSpacing = f10;
        this.backgroundColor = colorScheme;
        this.background = background;
        this.padding = padding;
        this.margin = margin;
        this.shape = shape;
        this.border = border;
        this.shadow = shadow;
        this.pageControl = pageControl;
        this.loop = bool2;
        this.autoAdvance = autoAdvancePages;
        this.overrides = overrides;
    }

    public /* synthetic */ CarouselComponent(List list, Boolean bool, Integer num, VerticalAlignment verticalAlignment, Size size, Integer num2, Float f10, ColorScheme colorScheme, Background background, Padding padding, Padding padding2, Shape shape, Border border, Shadow shadow, PageControl pageControl, Boolean bool2, AutoAdvancePages autoAdvancePages, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        Size size2;
        Boolean bool3 = (i10 & 2) != 0 ? null : bool;
        Integer num3 = (i10 & 4) != 0 ? null : num;
        if ((i10 & 16) != 0) {
            SizeConstraint.Fit fit2 = SizeConstraint.Fit.INSTANCE;
            size2 = new Size(fit2, fit2);
        } else {
            size2 = size;
        }
        this(list, bool3, num3, verticalAlignment, size2, (i10 & 32) != 0 ? null : num2, (i10 & 64) != 0 ? null : f10, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : colorScheme, (i10 & 256) != 0 ? null : background, (i10 & 512) != 0 ? Padding.Companion.getZero() : padding, (i10 & 1024) != 0 ? Padding.Companion.getZero() : padding2, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? null : shape, (i10 & 4096) != 0 ? null : border, (i10 & 8192) != 0 ? null : shadow, (i10 & 16384) != 0 ? null : pageControl, (32768 & i10) != 0 ? null : bool2, (65536 & i10) != 0 ? null : autoAdvancePages, (i10 & 131072) != 0 ? AbstractC2399p.k() : list2);
    }
}
