package com.facebook.react.fabric.mounting;

import android.view.View;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.yoga.p;

/* JADX INFO: loaded from: classes.dex */
public interface LayoutMetricsConversions {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final float getMaxSize(int i10) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode == 0) {
                return Float.POSITIVE_INFINITY;
            }
            return size;
        }

        public final float getMinSize(int i10) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode == 1073741824) {
                return size;
            }
            return 0.0f;
        }

        public final p getYogaMeasureMode(float f10, float f11) {
            if (f10 == f11) {
                return p.EXACTLY;
            }
            return Float.isInfinite(f11) ? p.UNDEFINED : p.AT_MOST;
        }

        public final float getYogaSize(float f10, float f11) {
            if (f10 == f11) {
                return PixelUtil.INSTANCE.dpToPx(f11);
            }
            if (Float.isInfinite(f11)) {
                return Float.POSITIVE_INFINITY;
            }
            return PixelUtil.INSTANCE.dpToPx(f11);
        }
    }

    static float getMaxSize(int i10) {
        return Companion.getMaxSize(i10);
    }

    static float getMinSize(int i10) {
        return Companion.getMinSize(i10);
    }

    static p getYogaMeasureMode(float f10, float f11) {
        return Companion.getYogaMeasureMode(f10, f11);
    }

    static float getYogaSize(float f10, float f11) {
        return Companion.getYogaSize(f10, f11);
    }
}
