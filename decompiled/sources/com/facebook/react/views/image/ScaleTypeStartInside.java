package com.facebook.react.views.image;

import Ob.k;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.facebook.drawee.drawable.p;
import com.facebook.drawee.drawable.q;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class ScaleTypeStartInside extends p {
    public static final Companion Companion = new Companion(null);
    private static final q INSTANCE = new ScaleTypeStartInside();

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final q getINSTANCE() {
            return ScaleTypeStartInside.INSTANCE;
        }

        private Companion() {
        }
    }

    @Override // com.facebook.drawee.drawable.p
    public void getTransformImpl(Matrix outTransform, Rect parentRect, int i10, int i11, float f10, float f11, float f12, float f13) {
        kotlin.jvm.internal.q.g(outTransform, "outTransform");
        kotlin.jvm.internal.q.g(parentRect, "parentRect");
        float f14 = k.f(Math.min(f12, f13), 1.0f);
        float f15 = parentRect.left;
        float f16 = parentRect.top;
        outTransform.setScale(f14, f14);
        outTransform.postTranslate(Math.round(f15), Math.round(f16));
    }

    public String toString() {
        return "start_inside";
    }
}
