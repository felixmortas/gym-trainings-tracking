package com.revenuecat.purchases.paywalls.components;

import Pb.c;
import androidx.compose.runtime.Immutable;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import com.revenuecat.purchases.paywalls.components.common.Background;
import com.revenuecat.purchases.paywalls.components.common.BackgroundDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Badge;
import com.revenuecat.purchases.paywalls.components.properties.Badge$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Border;
import com.revenuecat.purchases.paywalls.components.properties.Border$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme;
import com.revenuecat.purchases.paywalls.components.properties.ColorScheme$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Dimension;
import com.revenuecat.purchases.paywalls.components.properties.Dimension$Horizontal$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Dimension$Vertical$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Dimension$ZLayer$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Padding;
import com.revenuecat.purchases.paywalls.components.properties.Padding$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shadow;
import com.revenuecat.purchases.paywalls.components.properties.Shadow$$serializer;
import com.revenuecat.purchases.paywalls.components.properties.Shape;
import com.revenuecat.purchases.paywalls.components.properties.ShapeDeserializer;
import com.revenuecat.purchases.paywalls.components.properties.Size;
import com.revenuecat.purchases.paywalls.components.properties.Size$$serializer;
import ic.B;
import ic.C2046h;
import ic.k0;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.K;
import kotlin.jvm.internal.q;
import p069ec.b;
import p069ec.e;
import p111hc.d;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@InternalRevenueCatAPI
public final class PartialStackComponent implements PartialComponent {
    private final Background background;
    private final ColorScheme backgroundColor;
    private final Badge badge;
    private final Border border;
    private final Dimension dimension;
    private final Padding margin;
    private final StackComponent.Overflow overflow;
    private final Padding padding;
    private final Shadow shadow;
    private final Shape shape;
    private final Size size;
    private final Float spacing;
    private final Boolean visible;
    public static final Companion Companion = new Companion(null);
    private static final b[] $childSerializers = {null, new e("com.revenuecat.purchases.paywalls.components.properties.Dimension", K.b(Dimension.class), new c[]{K.b(Dimension.Horizontal.class), K.b(Dimension.Vertical.class), K.b(Dimension.ZLayer.class)}, new b[]{Dimension$Horizontal$$serializer.INSTANCE, Dimension$Vertical$$serializer.INSTANCE, Dimension$ZLayer$$serializer.INSTANCE}, new Annotation[0]), null, null, null, null, null, null, null, null, null, null, null};

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return PartialStackComponent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public PartialStackComponent() {
        this((Boolean) null, (Dimension) null, (Size) null, (Float) null, (ColorScheme) null, (Background) null, (Padding) null, (Padding) null, (Shape) null, (Border) null, (Shadow) null, (Badge) null, (StackComponent.Overflow) null, 8191, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(PartialStackComponent partialStackComponent, d dVar, p097gc.e eVar) {
        b[] bVarArr = $childSerializers;
        if (dVar.s(eVar, 0) || !q.b(partialStackComponent.visible, Boolean.TRUE)) {
            dVar.f(eVar, 0, C2046h.f29720a, partialStackComponent.visible);
        }
        if (dVar.s(eVar, 1) || partialStackComponent.dimension != null) {
            dVar.f(eVar, 1, bVarArr[1], partialStackComponent.dimension);
        }
        if (dVar.s(eVar, 2) || partialStackComponent.size != null) {
            dVar.f(eVar, 2, Size$$serializer.INSTANCE, partialStackComponent.size);
        }
        if (dVar.s(eVar, 3) || partialStackComponent.spacing != null) {
            dVar.f(eVar, 3, B.f29653a, partialStackComponent.spacing);
        }
        if (dVar.s(eVar, 4) || partialStackComponent.backgroundColor != null) {
            dVar.f(eVar, 4, ColorScheme$$serializer.INSTANCE, partialStackComponent.backgroundColor);
        }
        if (dVar.s(eVar, 5) || partialStackComponent.background != null) {
            dVar.f(eVar, 5, BackgroundDeserializer.INSTANCE, partialStackComponent.background);
        }
        if (dVar.s(eVar, 6) || partialStackComponent.padding != null) {
            dVar.f(eVar, 6, Padding$$serializer.INSTANCE, partialStackComponent.padding);
        }
        if (dVar.s(eVar, 7) || partialStackComponent.margin != null) {
            dVar.f(eVar, 7, Padding$$serializer.INSTANCE, partialStackComponent.margin);
        }
        if (dVar.s(eVar, 8) || partialStackComponent.shape != null) {
            dVar.f(eVar, 8, ShapeDeserializer.INSTANCE, partialStackComponent.shape);
        }
        if (dVar.s(eVar, 9) || partialStackComponent.border != null) {
            dVar.f(eVar, 9, Border$$serializer.INSTANCE, partialStackComponent.border);
        }
        if (dVar.s(eVar, 10) || partialStackComponent.shadow != null) {
            dVar.f(eVar, 10, Shadow$$serializer.INSTANCE, partialStackComponent.shadow);
        }
        if (dVar.s(eVar, 11) || partialStackComponent.badge != null) {
            dVar.f(eVar, 11, Badge$$serializer.INSTANCE, partialStackComponent.badge);
        }
        if (!dVar.s(eVar, 12) && partialStackComponent.overflow == null) {
            return;
        }
        dVar.f(eVar, 12, StackOverflowDeserializer.INSTANCE, partialStackComponent.overflow);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PartialStackComponent)) {
            return false;
        }
        PartialStackComponent partialStackComponent = (PartialStackComponent) obj;
        return q.b(this.visible, partialStackComponent.visible) && q.b(this.dimension, partialStackComponent.dimension) && q.b(this.size, partialStackComponent.size) && q.b(this.spacing, partialStackComponent.spacing) && q.b(this.backgroundColor, partialStackComponent.backgroundColor) && q.b(this.background, partialStackComponent.background) && q.b(this.padding, partialStackComponent.padding) && q.b(this.margin, partialStackComponent.margin) && q.b(this.shape, partialStackComponent.shape) && q.b(this.border, partialStackComponent.border) && q.b(this.shadow, partialStackComponent.shadow) && q.b(this.badge, partialStackComponent.badge) && this.overflow == partialStackComponent.overflow;
    }

    public final /* synthetic */ Background getBackground() {
        return this.background;
    }

    public final /* synthetic */ ColorScheme getBackgroundColor() {
        return this.backgroundColor;
    }

    public final /* synthetic */ Badge getBadge() {
        return this.badge;
    }

    public final /* synthetic */ Border getBorder() {
        return this.border;
    }

    public final /* synthetic */ Dimension getDimension() {
        return this.dimension;
    }

    public final /* synthetic */ Padding getMargin() {
        return this.margin;
    }

    public final /* synthetic */ StackComponent.Overflow getOverflow() {
        return this.overflow;
    }

    public final /* synthetic */ Padding getPadding() {
        return this.padding;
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

    public final /* synthetic */ Float getSpacing() {
        return this.spacing;
    }

    public final /* synthetic */ Boolean getVisible() {
        return this.visible;
    }

    public int hashCode() {
        Boolean bool = this.visible;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Dimension dimension = this.dimension;
        int iHashCode2 = (iHashCode + (dimension == null ? 0 : dimension.hashCode())) * 31;
        Size size = this.size;
        int iHashCode3 = (iHashCode2 + (size == null ? 0 : size.hashCode())) * 31;
        Float f10 = this.spacing;
        int iHashCode4 = (iHashCode3 + (f10 == null ? 0 : f10.hashCode())) * 31;
        ColorScheme colorScheme = this.backgroundColor;
        int iHashCode5 = (iHashCode4 + (colorScheme == null ? 0 : colorScheme.hashCode())) * 31;
        Background background = this.background;
        int iHashCode6 = (iHashCode5 + (background == null ? 0 : background.hashCode())) * 31;
        Padding padding = this.padding;
        int iHashCode7 = (iHashCode6 + (padding == null ? 0 : padding.hashCode())) * 31;
        Padding padding2 = this.margin;
        int iHashCode8 = (iHashCode7 + (padding2 == null ? 0 : padding2.hashCode())) * 31;
        Shape shape = this.shape;
        int iHashCode9 = (iHashCode8 + (shape == null ? 0 : shape.hashCode())) * 31;
        Border border = this.border;
        int iHashCode10 = (iHashCode9 + (border == null ? 0 : border.hashCode())) * 31;
        Shadow shadow = this.shadow;
        int iHashCode11 = (iHashCode10 + (shadow == null ? 0 : shadow.hashCode())) * 31;
        Badge badge = this.badge;
        int iHashCode12 = (iHashCode11 + (badge == null ? 0 : badge.hashCode())) * 31;
        StackComponent.Overflow overflow = this.overflow;
        return iHashCode12 + (overflow != null ? overflow.hashCode() : 0);
    }

    public String toString() {
        return "PartialStackComponent(visible=" + this.visible + ", dimension=" + this.dimension + ", size=" + this.size + ", spacing=" + this.spacing + ", backgroundColor=" + this.backgroundColor + ", background=" + this.background + ", padding=" + this.padding + ", margin=" + this.margin + ", shape=" + this.shape + ", border=" + this.border + ", shadow=" + this.shadow + ", badge=" + this.badge + ", overflow=" + this.overflow + ')';
    }

    public /* synthetic */ PartialStackComponent(int i10, Boolean bool, Dimension dimension, Size size, Float f10, ColorScheme colorScheme, Background background, Padding padding, Padding padding2, Shape shape, Border border, Shadow shadow, Badge badge, StackComponent.Overflow overflow, k0 k0Var) {
        this.visible = (i10 & 1) == 0 ? Boolean.TRUE : bool;
        if ((i10 & 2) == 0) {
            this.dimension = null;
        } else {
            this.dimension = dimension;
        }
        if ((i10 & 4) == 0) {
            this.size = null;
        } else {
            this.size = size;
        }
        if ((i10 & 8) == 0) {
            this.spacing = null;
        } else {
            this.spacing = f10;
        }
        if ((i10 & 16) == 0) {
            this.backgroundColor = null;
        } else {
            this.backgroundColor = colorScheme;
        }
        if ((i10 & 32) == 0) {
            this.background = null;
        } else {
            this.background = background;
        }
        if ((i10 & 64) == 0) {
            this.padding = null;
        } else {
            this.padding = padding;
        }
        if ((i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0) {
            this.margin = null;
        } else {
            this.margin = padding2;
        }
        if ((i10 & 256) == 0) {
            this.shape = null;
        } else {
            this.shape = shape;
        }
        if ((i10 & 512) == 0) {
            this.border = null;
        } else {
            this.border = border;
        }
        if ((i10 & 1024) == 0) {
            this.shadow = null;
        } else {
            this.shadow = shadow;
        }
        if ((i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) == 0) {
            this.badge = null;
        } else {
            this.badge = badge;
        }
        if ((i10 & 4096) == 0) {
            this.overflow = null;
        } else {
            this.overflow = overflow;
        }
    }

    public PartialStackComponent(Boolean bool, Dimension dimension, Size size, Float f10, ColorScheme colorScheme, Background background, Padding padding, Padding padding2, Shape shape, Border border, Shadow shadow, Badge badge, StackComponent.Overflow overflow) {
        this.visible = bool;
        this.dimension = dimension;
        this.size = size;
        this.spacing = f10;
        this.backgroundColor = colorScheme;
        this.background = background;
        this.padding = padding;
        this.margin = padding2;
        this.shape = shape;
        this.border = border;
        this.shadow = shadow;
        this.badge = badge;
        this.overflow = overflow;
    }

    public /* synthetic */ PartialStackComponent(Boolean bool, Dimension dimension, Size size, Float f10, ColorScheme colorScheme, Background background, Padding padding, Padding padding2, Shape shape, Border border, Shadow shadow, Badge badge, StackComponent.Overflow overflow, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? Boolean.TRUE : bool, (i10 & 2) != 0 ? null : dimension, (i10 & 4) != 0 ? null : size, (i10 & 8) != 0 ? null : f10, (i10 & 16) != 0 ? null : colorScheme, (i10 & 32) != 0 ? null : background, (i10 & 64) != 0 ? null : padding, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : padding2, (i10 & 256) != 0 ? null : shape, (i10 & 512) != 0 ? null : border, (i10 & 1024) != 0 ? null : shadow, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? null : badge, (i10 & 4096) != 0 ? null : overflow);
    }
}
