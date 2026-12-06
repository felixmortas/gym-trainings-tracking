package H9;

import Ob.k;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.facebook.react.uimanager.ThemedReactContext;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.swmansion.rnscreens.J;
import com.swmansion.rnscreens.r;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThemedReactContext f3482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f3484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BottomSheetBehavior.f f3485d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a extends BottomSheetBehavior.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r f3486a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final View f3487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f3488c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f3489d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f3490e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private float f3491f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final ValueAnimator f3492g;

        public a(r screen, View viewToAnimate, float f10) {
            q.g(screen, "screen");
            q.g(viewToAnimate, "viewToAnimate");
            this.f3486a = screen;
            this.f3487b = viewToAnimate;
            this.f3488c = f10;
            this.f3489d = f(screen.getSheetLargestUndimmedDetentIndex());
            float f11 = f(k.j(screen.getSheetLargestUndimmedDetentIndex() + 1, 0, screen.getSheetDetents().size() - 1));
            this.f3490e = f11;
            this.f3491f = f11 - this.f3489d;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f10);
            valueAnimatorOfFloat.setDuration(1L);
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: H9.d
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    e.a.e(this.f3481a, valueAnimator);
                }
            });
            this.f3492g = valueAnimatorOfFloat;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void e(a aVar, ValueAnimator it) {
            q.g(it, "it");
            View view = aVar.f3487b;
            Object animatedValue = it.getAnimatedValue();
            q.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            view.setAlpha(((Float) animatedValue).floatValue());
        }

        private final float f(int i10) {
            int size = this.f3486a.getSheetDetents().size();
            if (size == 1) {
                return (i10 == -1 || i10 != 0) ? -1.0f : 1.0f;
            }
            if (size == 2) {
                if (i10 == -1) {
                    return -1.0f;
                }
                if (i10 != 0) {
                    return i10 != 1 ? -1.0f : 1.0f;
                }
                return 0.0f;
            }
            if (size != 3 || i10 == -1) {
                return -1.0f;
            }
            if (i10 == 0) {
                return 0.0f;
            }
            if (i10 != 1) {
                return i10 != 2 ? -1.0f : 1.0f;
            }
            BottomSheetBehavior<r> sheetBehavior = this.f3486a.getSheetBehavior();
            q.d(sheetBehavior);
            return sheetBehavior.o0();
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View bottomSheet, float f10) {
            q.g(bottomSheet, "bottomSheet");
            float f11 = this.f3489d;
            if (f11 >= f10 || f10 >= this.f3490e) {
                return;
            }
            this.f3492g.setCurrentFraction((f10 - f11) / this.f3491f);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View bottomSheet, int i10) {
            q.g(bottomSheet, "bottomSheet");
            if (i10 == 1 || i10 == 2) {
                this.f3489d = f(this.f3486a.getSheetLargestUndimmedDetentIndex());
                float f10 = f(k.j(this.f3486a.getSheetLargestUndimmedDetentIndex() + 1, 0, this.f3486a.getSheetDetents().size() - 1));
                this.f3490e = f10;
                this.f3491f = f10 - this.f3489d;
            }
        }
    }

    public e(ThemedReactContext reactContext, r screen) {
        q.g(reactContext, "reactContext");
        q.g(screen, "screen");
        this.f3482a = reactContext;
        this.f3483b = b(screen);
        this.f3484c = 0.3f;
    }

    private final b b(final r rVar) {
        b bVar = new b(this.f3482a, this.f3484c);
        bVar.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        bVar.setOnClickListener(new View.OnClickListener() { // from class: H9.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                e.c(rVar, view);
            }
        });
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(r rVar, View view) {
        if (rVar.getSheetClosesOnTouchOutside()) {
            Fragment fragment = rVar.getFragment();
            q.e(fragment, "null cannot be cast to non-null type com.swmansion.rnscreens.ScreenStackFragment");
            ((J) fragment).Z();
        }
    }

    private final BottomSheetBehavior.f h(r rVar) {
        if (this.f3485d == null) {
            this.f3485d = new a(rVar, this.f3483b, this.f3484c);
        }
        BottomSheetBehavior.f fVar = this.f3485d;
        q.d(fVar);
        return fVar;
    }

    public final b d() {
        return this.f3483b;
    }

    public final float e() {
        return this.f3484c;
    }

    public final void f(r screen, BottomSheetBehavior behavior) {
        q.g(screen, "screen");
        q.g(behavior, "behavior");
        behavior.Y(h(screen));
    }

    public final void g(r screen, ViewGroup root) {
        q.g(screen, "screen");
        q.g(root, "root");
        root.addView(this.f3483b, 0);
        if (i(screen, screen.getSheetInitialDetentIndex())) {
            this.f3483b.setAlpha(this.f3484c);
        } else {
            this.f3483b.setAlpha(0.0f);
        }
    }

    public final boolean i(r screen, int i10) {
        q.g(screen, "screen");
        return i10 > screen.getSheetLargestUndimmedDetentIndex();
    }
}
