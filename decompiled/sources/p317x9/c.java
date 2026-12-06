package p317x9;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.uimanager.JSPointerDispatcher;
import com.facebook.react.uimanager.events.EventDispatcher;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.k;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f38250c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final JSPointerDispatcher f38251a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f38252b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c(ViewGroup viewGroup) {
        q.g(viewGroup, "viewGroup");
        this.f38251a = new JSPointerDispatcher(viewGroup);
        this.f38252b = k.a(new Function0() { // from class: x9.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return c.d();
            }
        });
    }

    private final Method b() {
        return (Method) this.f38252b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Method d() {
        try {
            try {
                return JSPointerDispatcher.class.getMethod("handleMotionEvent", MotionEvent.class, EventDispatcher.class, Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (NoSuchMethodException unused2) {
            return JSPointerDispatcher.class.getMethod("handleMotionEvent", MotionEvent.class, EventDispatcher.class);
        }
    }

    public final void c(MotionEvent motionEvent, EventDispatcher eventDispatcher, boolean z10) {
        Method methodB = b();
        if (methodB != null) {
            if (p317x9.a.a(methodB) == 3) {
                methodB.invoke(this.f38251a, motionEvent, eventDispatcher, Boolean.valueOf(z10));
            } else {
                methodB.invoke(this.f38251a, motionEvent, eventDispatcher);
            }
        }
    }

    public final void e() {
        this.f38251a.onChildEndedNativeGesture();
    }

    public final void f(View view, MotionEvent ev, EventDispatcher eventDispatcher) {
        q.g(ev, "ev");
        q.g(eventDispatcher, "eventDispatcher");
        this.f38251a.onChildStartedNativeGesture(view, ev, eventDispatcher);
    }
}
