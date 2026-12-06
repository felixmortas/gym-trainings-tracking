package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.core.view.AbstractC1099b0;
import androidx.core.view.L0;
import com.facebook.react.R;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class LogBoxDialog extends Dialog {
    private final View reactRootView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LogBoxDialog(Activity context, View view) {
        super(context, R.style.Theme_Catalyst_LogBox);
        kotlin.jvm.internal.q.g(context, "context");
        this.reactRootView = view;
        requestWindowFeature(1);
        if (view != null) {
            setContentView(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L0 onCreate$lambda$3$lambda$1(int i10, View view, L0 windowInsets) {
        kotlin.jvm.internal.q.g(view, "view");
        kotlin.jvm.internal.q.g(windowInsets, "windowInsets");
        C.d dVarF = windowInsets.f(i10);
        kotlin.jvm.internal.q.f(dVarF, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.q.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).setMargins(dVarF.f900a, dVarF.f901b, dVarF.f902c, dVarF.f903d);
        return L0.f12903b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final L0 onCreate$lambda$3$lambda$2(Function2 function2, View p10, L0 p11) {
        kotlin.jvm.internal.q.g(p10, "p0");
        kotlin.jvm.internal.q.g(p11, "p1");
        return (L0) function2.invoke(p10, p11);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(-16777216));
        }
        View view = this.reactRootView;
        if (view != null) {
            final int iG = L0.n.g() | L0.n.a();
            final Function2 function2 = new Function2() { // from class: com.facebook.react.devsupport.F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LogBoxDialog.onCreate$lambda$3$lambda$1(iG, (View) obj, (L0) obj2);
                }
            };
            AbstractC1099b0.B0(view, new androidx.core.view.I() { // from class: com.facebook.react.devsupport.G
                @Override // androidx.core.view.I
                public final L0 b(View view2, L0 l10) {
                    return LogBoxDialog.onCreate$lambda$3$lambda$2(function2, view2, l10);
                }
            });
        }
    }
}
