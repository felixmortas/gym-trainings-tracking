package H9;

import com.google.android.material.bottomsheet.BottomSheetBehavior;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final BottomSheetBehavior a(BottomSheetBehavior bottomSheetBehavior, Integer num, boolean z10) {
        q.g(bottomSheetBehavior, "<this>");
        bottomSheetBehavior.S0(true);
        bottomSheetBehavior.I0(true);
        if (z10) {
            bottomSheetBehavior.T0(3);
        }
        if (num != null) {
            bottomSheetBehavior.M0(num.intValue());
        }
        return bottomSheetBehavior;
    }

    public static /* synthetic */ BottomSheetBehavior b(BottomSheetBehavior bottomSheetBehavior, Integer num, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return a(bottomSheetBehavior, num, z10);
    }

    public static final BottomSheetBehavior c(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Float f10, Integer num3) {
        q.g(bottomSheetBehavior, "<this>");
        bottomSheetBehavior.S0(false);
        bottomSheetBehavior.I0(false);
        if (num != null) {
            bottomSheetBehavior.T0(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.O0(num2.intValue());
        }
        if (f10 != null) {
            bottomSheetBehavior.K0(f10.floatValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.H0(num3.intValue());
        }
        return bottomSheetBehavior;
    }

    public static /* synthetic */ BottomSheetBehavior d(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Float f10, Integer num3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            num2 = null;
        }
        if ((i10 & 4) != 0) {
            f10 = null;
        }
        if ((i10 & 8) != 0) {
            num3 = null;
        }
        return c(bottomSheetBehavior, num, num2, f10, num3);
    }

    public static final BottomSheetBehavior e(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3) {
        q.g(bottomSheetBehavior, "<this>");
        bottomSheetBehavior.S0(false);
        bottomSheetBehavior.I0(true);
        if (num != null) {
            bottomSheetBehavior.T0(num.intValue());
        }
        if (num2 != null) {
            bottomSheetBehavior.O0(num2.intValue());
        }
        if (num3 != null) {
            bottomSheetBehavior.M0(num3.intValue());
        }
        return bottomSheetBehavior;
    }

    public static /* synthetic */ BottomSheetBehavior f(BottomSheetBehavior bottomSheetBehavior, Integer num, Integer num2, Integer num3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = null;
        }
        if ((i10 & 2) != 0) {
            num2 = null;
        }
        if ((i10 & 4) != 0) {
            num3 = null;
        }
        return e(bottomSheetBehavior, num, num2, num3);
    }
}
