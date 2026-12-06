package E9;

import Qb.j;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.AbstractC1111h0;
import com.horcrux.svg.SvgView;
import com.horcrux.svg.VirtualView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2018a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final SvgView b(View view) {
            SvgView svgView;
            if (view instanceof VirtualView) {
                svgView = ((VirtualView) view).getSvgView();
                q.d(svgView);
            } else {
                q.e(view, "null cannot be cast to non-null type com.horcrux.svg.SvgView");
                svgView = (SvgView) view;
            }
            while (true) {
                ViewParent parent = svgView.getParent();
                q.f(parent, "getParent(...)");
                if (!e(parent)) {
                    return svgView;
                }
                if (svgView.getParent() instanceof VirtualView) {
                    ViewParent parent2 = svgView.getParent();
                    q.e(parent2, "null cannot be cast to non-null type com.horcrux.svg.VirtualView");
                    svgView = ((VirtualView) parent2).getSvgView();
                    q.d(svgView);
                } else {
                    ViewParent parent3 = svgView.getParent();
                    q.e(parent3, "null cannot be cast to non-null type com.horcrux.svg.SvgView");
                    svgView = (SvgView) parent3;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int d(View it) {
            q.g(it, "it");
            return it.getId();
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0056  */
        public final boolean c(View view, float f10, float f11) {
            boolean z10;
            q.g(view, "view");
            SvgView svgViewB = b(view);
            int[] iArr = {0, 0};
            int[] iArr2 = {0, 0};
            view.getLocationOnScreen(iArr);
            svgViewB.getLocationOnScreen(iArr2);
            int iReactTagForTouch = svgViewB.reactTagForTouch((iArr[0] + f10) - iArr2[0], (iArr[1] + f11) - iArr2[1]);
            boolean z11 = view.getId() == iReactTagForTouch;
            double width = view.getWidth();
            double d10 = f10;
            if (0.0d > d10 || d10 > width) {
                z10 = false;
            } else {
                double height = view.getHeight();
                double d11 = f11;
                if (0.0d > d11 || d11 > height) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
            if (view instanceof SvgView) {
                return (z11 || j.h(j.r(AbstractC1111h0.a((ViewGroup) view), new Function1() { // from class: E9.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(g.a.d((View) obj));
                    }
                }), Integer.valueOf(iReactTagForTouch))) && z10;
            }
            return z11 && z10;
        }

        public final boolean e(Object view) {
            q.g(view, "view");
            return (view instanceof VirtualView) || (view instanceof SvgView);
        }

        private a() {
        }
    }
}
