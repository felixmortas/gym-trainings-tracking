package p317x9;

import android.view.MotionEvent;
import com.facebook.react.uimanager.RootView;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public interface h extends RootView {

    public static final class a {
        public static void a(h hVar, MotionEvent ev) {
            q.g(ev, "ev");
            hVar.onChildStartedNativeGesture(null, ev);
        }
    }
}
