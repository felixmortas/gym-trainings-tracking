package p291v9;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.core.widget.NestedScrollView;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p161l9.f;

/* JADX INFO: loaded from: classes2.dex */
public final class a extends ReactViewGroup {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0645a f36796f = new C0645a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThemedReactContext f36797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f36798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f36799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f36800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f36801e;

    /* JADX INFO: renamed from: v9.a$a, reason: collision with other inner class name */
    public static final class C0645a {
        public /* synthetic */ C0645a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0645a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(ThemedReactContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
        this.f36797a = reactContext;
    }

    private final void b() {
        ViewGroup viewGroupD = d(this);
        if (viewGroupD == null) {
            return;
        }
        viewGroupD.setClipToPadding(false);
        int iB = (int) f.b((float) this.f36799c);
        View childAt = viewGroupD.getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setTranslationY(iB);
        viewGroupD.setPadding(viewGroupD.getPaddingLeft(), viewGroupD.getPaddingTop(), viewGroupD.getPaddingRight(), (int) f.b((float) (this.f36798b + this.f36799c)));
        int i10 = iB - this.f36800d;
        if (i10 != 0) {
            viewGroupD.scrollBy(0, i10);
        }
        this.f36800d = iB;
    }

    private final boolean c(ViewGroup viewGroup, MotionEvent motionEvent) {
        View childAt = viewGroup.getChildAt(0);
        int bottom = childAt != null ? childAt.getBottom() : 0;
        int iMax = Math.max(bottom, viewGroup.getHeight() + viewGroup.getScrollY() + 2);
        if (childAt == null || iMax == bottom) {
            return super.dispatchTouchEvent(motionEvent);
        }
        try {
            childAt.setBottom(iMax);
            return super.dispatchTouchEvent(motionEvent);
        } finally {
            childAt.setBottom(bottom);
        }
    }

    private final ViewGroup d(View view) {
        if ((view instanceof ScrollView) || (view instanceof NestedScrollView)) {
            return (ViewGroup) view;
        }
        ViewGroup viewGroupD = null;
        if (view instanceof ViewGroup) {
            int i10 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i10 >= viewGroup.getChildCount() || viewGroupD != null) {
                    break;
                }
                viewGroupD = d(viewGroup.getChildAt(i10));
                i10++;
            }
        }
        return viewGroupD;
    }

    private final boolean e(ViewGroup viewGroup, MotionEvent motionEvent) {
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return false;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr);
        viewGroup.getLocationOnScreen(iArr2);
        float x10 = (motionEvent.getX() + iArr[0]) - iArr2[0];
        float y10 = (motionEvent.getY() + iArr[1]) - iArr2[1];
        int scrollY = viewGroup.getScrollY();
        return y10 >= ((float) (childAt.getTop() - scrollY)) && y10 < ((float) (childAt.getBottom() - scrollY)) && x10 >= ((float) childAt.getLeft()) && x10 < ((float) childAt.getRight());
    }

    private final boolean f(ViewGroup viewGroup, MotionEvent motionEvent) {
        View childAt = viewGroup.getChildAt(0);
        if (childAt == null) {
            return false;
        }
        return viewGroup.getScrollY() == 0 && (childAt.getHeight() > (viewGroup.getHeight() - viewGroup.getPaddingTop()) - viewGroup.getPaddingBottom()) && !viewGroup.canScrollVertically(1) && e(viewGroup, motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        q.g(event, "event");
        ViewGroup viewGroupD = d(this);
        if (viewGroupD == null) {
            return super.dispatchTouchEvent(event);
        }
        if (event.getActionMasked() == 0) {
            this.f36801e = f(viewGroupD, event);
        }
        boolean zC = this.f36801e ? c(viewGroupD, event) : super.dispatchTouchEvent(event);
        if (event.getActionMasked() != 1 && event.getActionMasked() != 3) {
            return zC;
        }
        this.f36801e = false;
        return zC;
    }

    public final ThemedReactContext getReactContext() {
        return this.f36797a;
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
    }

    public final void setContentInsetBottom(double d10) {
        this.f36798b = d10;
        b();
    }

    public final void setContentInsetTop(double d10) {
        this.f36799c = d10;
        b();
    }

    public final void setApplyWorkaroundForContentInsetHitTestBug(boolean z10) {
    }
}
