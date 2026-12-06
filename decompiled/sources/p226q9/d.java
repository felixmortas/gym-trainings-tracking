package p226q9;

import com.facebook.react.uimanager.ThemedReactContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p291v9.g;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f34770a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final g a(ThemedReactContext reactContext) {
        q.g(reactContext, "reactContext");
        return new g(reactContext);
    }

    public final void b(g view, String interpolator) {
        q.g(view, "view");
        q.g(interpolator, "interpolator");
        view.setInterpolator(interpolator);
    }

    public final void c(g view, double d10) {
        q.g(view, "view");
        view.setOffset(d10);
    }

    public final void d(g view, boolean z10) {
        q.g(view, "view");
        view.setScrollKeyboardOffScreenWhenVisible(z10);
    }

    public final void e(g view, boolean z10) {
        q.g(view, "view");
        view.setScrollKeyboardOnScreenWhenNotVisible(z10);
    }
}
