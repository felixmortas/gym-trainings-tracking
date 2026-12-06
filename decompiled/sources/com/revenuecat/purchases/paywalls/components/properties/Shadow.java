package com.revenuecat.purchases.paywalls.components.properties;

import androidx.compose.runtime.Immutable;
import com.revenuecat.purchases.InternalRevenueCatAPI;
import ic.AbstractC2036a0;
import ic.k0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p069ec.b;
import p097gc.e;
import p111hc.d;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@InternalRevenueCatAPI
public final class Shadow {
    public static final Companion Companion = new Companion(null);
    private final ColorScheme color;
    private final double radius;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final double f26456x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final double f26457y;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b serializer() {
            return Shadow$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Shadow(int i10, ColorScheme colorScheme, double d10, double d11, double d12, k0 k0Var) {
        if (15 != (i10 & 15)) {
            AbstractC2036a0.a(i10, 15, Shadow$$serializer.INSTANCE.getDescriptor());
        }
        this.color = colorScheme;
        this.radius = d10;
        this.f26456x = d11;
        this.f26457y = d12;
    }

    public static final /* synthetic */ void write$Self$purchases_defaultsBc8Release(Shadow shadow, d dVar, e eVar) {
        dVar.e(eVar, 0, ColorScheme$$serializer.INSTANCE, shadow.color);
        dVar.E(eVar, 1, shadow.radius);
        dVar.E(eVar, 2, shadow.f26456x);
        dVar.E(eVar, 3, shadow.f26457y);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Shadow)) {
            return false;
        }
        Shadow shadow = (Shadow) obj;
        return q.b(this.color, shadow.color) && Double.compare(this.radius, shadow.radius) == 0 && Double.compare(this.f26456x, shadow.f26456x) == 0 && Double.compare(this.f26457y, shadow.f26457y) == 0;
    }

    public final /* synthetic */ ColorScheme getColor() {
        return this.color;
    }

    public final /* synthetic */ double getRadius() {
        return this.radius;
    }

    public final /* synthetic */ double getX() {
        return this.f26456x;
    }

    public final /* synthetic */ double getY() {
        return this.f26457y;
    }

    public int hashCode() {
        return (((((this.color.hashCode() * 31) + Double.hashCode(this.radius)) * 31) + Double.hashCode(this.f26456x)) * 31) + Double.hashCode(this.f26457y);
    }

    public String toString() {
        return "Shadow(color=" + this.color + ", radius=" + this.radius + ", x=" + this.f26456x + ", y=" + this.f26457y + ')';
    }

    public Shadow(ColorScheme color, double d10, double d11, double d12) {
        q.g(color, "color");
        this.color = color;
        this.radius = d10;
        this.f26456x = d11;
        this.f26457y = d12;
    }
}
