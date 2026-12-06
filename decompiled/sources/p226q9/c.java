package p226q9;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.ThemedReactContext;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p148k9.f;
import p161l9.i;
import p200o9.g;
import p200o9.k;
import p200o9.q;
import p291v9.d;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f34767c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private q f34768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ThemedReactContext f34769b;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final d a(ThemedReactContext reactContext) {
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        q qVar = this.f34768a;
        if (qVar == null || this.f34769b != reactContext) {
            if (qVar != null) {
                qVar.d();
            }
            q qVar2 = new q(reactContext);
            this.f34768a = qVar2;
            qVar2.b();
            this.f34769b = reactContext;
        }
        return new d(reactContext);
    }

    public final Map b() {
        f.a aVar = f.f30846f;
        Map mapOf = MapBuilder.of(aVar.c().b(), MapBuilder.of("registrationName", "onKeyboardMove"), aVar.d().b(), MapBuilder.of("registrationName", "onKeyboardMoveStart"), aVar.a().b(), MapBuilder.of("registrationName", "onKeyboardMoveEnd"), aVar.b().b(), MapBuilder.of("registrationName", "onKeyboardMoveInteractive"), "topFocusedInputLayoutChanged", MapBuilder.of("registrationName", "onFocusedInputLayoutChanged"), "topFocusedInputTextChanged", MapBuilder.of("registrationName", "onFocusedInputTextChanged"), "topFocusedInputSelectionChanged", MapBuilder.of("registrationName", "onFocusedInputSelectionChanged"));
        kotlin.jvm.internal.q.f(mapOf, "of(...)");
        return mapOf;
    }

    public final void c() {
        q qVar = this.f34768a;
        if (qVar != null) {
            qVar.d();
        }
        this.f34768a = null;
        this.f34769b = null;
    }

    public final void d(d view) {
        kotlin.jvm.internal.q.g(view, "view");
        view.m();
    }

    public final void e(d view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setActive(z10);
    }

    public final void f(d view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setNavigationBarTranslucent(z10);
    }

    public final void g(d view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setPreserveEdgeToEdge(z10);
    }

    public final void h(d view, boolean z10) {
        kotlin.jvm.internal.q.g(view, "view");
        view.setStatusBarTranslucent(z10);
    }

    public final void i(d view) {
        g gVarK;
        kotlin.jvm.internal.q.g(view, "view");
        k callback$react_native_keyboard_controller_release = view.getCallback$react_native_keyboard_controller_release();
        if (callback$react_native_keyboard_controller_release != null && (gVarK = callback$react_native_keyboard_controller_release.k()) != null) {
            gVarK.l();
        }
        ThemedReactContext reactContext = view.getReactContext();
        WritableMap writableMapCreateMap = Arguments.createMap();
        kotlin.jvm.internal.q.f(writableMapCreateMap, "createMap(...)");
        i.b(reactContext, "KeyboardController::layoutDidSynchronize", writableMapCreateMap);
    }
}
