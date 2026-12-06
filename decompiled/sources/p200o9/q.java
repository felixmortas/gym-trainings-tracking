package p200o9;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.ThemedReactContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p161l9.f;
import p161l9.h;
import p161l9.i;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f33471e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f33472f = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ThemedReactContext f33473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p200o9.a f33474b = new p200o9.a(0.0d, 0.0d);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ViewTreeObserver.OnGlobalLayoutListener f33475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ViewGroup f33476d;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public q(ThemedReactContext themedReactContext) {
        this.f33473a = themedReactContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(q qVar, ViewGroup viewGroup) {
        qVar.e(viewGroup);
    }

    private final void e(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        p200o9.a aVar = new p200o9.a(f.a(viewGroup.getWidth()), f.a(viewGroup.getHeight()));
        if (kotlin.jvm.internal.q.b(aVar, this.f33474b)) {
            return;
        }
        this.f33474b = aVar;
        ThemedReactContext themedReactContext = this.f33473a;
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putDouble("height", aVar.a());
        writableMapCreateMap.putDouble("width", aVar.b());
        H h10 = H.f36859a;
        kotlin.jvm.internal.q.f(writableMapCreateMap, "apply(...)");
        i.b(themedReactContext, "KeyboardController::windowDidResize", writableMapCreateMap);
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver;
        ThemedReactContext themedReactContext = this.f33473a;
        if (themedReactContext == null || f33472f == themedReactContext.hashCode()) {
            return;
        }
        f33472f = this.f33473a.hashCode();
        final ViewGroup viewGroupA = h.a(this.f33473a);
        this.f33476d = viewGroupA;
        e(viewGroupA);
        this.f33475c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: o9.p
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                q.c(this.f33469a, viewGroupA);
            }
        };
        if (viewGroupA == null || (viewTreeObserver = viewGroupA.getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(this.f33475c);
    }

    public final void d() {
        ViewTreeObserver viewTreeObserver;
        ViewGroup viewGroup = this.f33476d;
        if (viewGroup != null && (viewTreeObserver = viewGroup.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this.f33475c);
        }
        this.f33476d = null;
        this.f33475c = null;
        f33472f = -1;
    }
}
