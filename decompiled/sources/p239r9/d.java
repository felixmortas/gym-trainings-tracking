package p239r9;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.core.view.AbstractC1099b0;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.EventDispatcherListener;
import com.facebook.react.views.modal.ReactModalHostView;
import com.facebook.react.views.modal.ShowEvent;
import com.facebook.react.views.view.ReactViewGroup;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p161l9.h;
import p161l9.j;
import p200o9.k;
import p200o9.l;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements EventDispatcherListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f35292g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReactViewGroup f35293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThemedReactContext f35294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f35295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Function0 f35296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final UIManager f35297e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final EventDispatcher f35298f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public d(ReactViewGroup view, ThemedReactContext reactContext, l config, Function0 callback) {
        q.g(view, "view");
        q.g(reactContext, "reactContext");
        q.g(config, "config");
        q.g(callback, "callback");
        this.f35293a = view;
        this.f35294b = reactContext;
        this.f35295c = config;
        this.f35296d = callback;
        this.f35297e = h.d(reactContext);
        this.f35298f = h.b(reactContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(k kVar) {
        kVar.r(Double.valueOf(0.0d), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(k kVar, ReactViewGroup reactViewGroup, final d dVar, DialogInterface dialogInterface) {
        k.s(kVar, null, null, 3, null);
        kVar.e();
        j.a(reactViewGroup);
        dVar.f35293a.post(new Runnable() { // from class: r9.c
            @Override // java.lang.Runnable
            public final void run() {
                d.h(this.f35291a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(d dVar) {
        k kVar = (k) dVar.f35296d.invoke();
        if (kVar != null) {
            kVar.q(false);
        }
    }

    public final void d() {
        EventDispatcher eventDispatcher = this.f35298f;
        if (eventDispatcher != null) {
            eventDispatcher.removeListener(this);
        }
    }

    public final void e() {
        EventDispatcher eventDispatcher = this.f35298f;
        if (eventDispatcher != null) {
            eventDispatcher.addListener(this);
        }
    }

    @Override // com.facebook.react.uimanager.events.EventDispatcherListener
    public void onEventDispatch(Event event) {
        ReactModalHostView reactModalHostView;
        View decorView;
        q.g(event, "event");
        if (q.b(event.getEventName(), ShowEvent.EVENT_NAME)) {
            View rootView = null;
            try {
                UIManager uIManager = this.f35297e;
                View viewResolveView = uIManager != null ? uIManager.resolveView(event.getViewTag()) : null;
                reactModalHostView = viewResolveView instanceof ReactModalHostView ? (ReactModalHostView) viewResolveView : null;
            } catch (Exception e10) {
                p213p9.a.f34551a.c(e.f35299a, "Can not resolve view for Modal#" + event.getViewTag(), e10);
            }
            if (reactModalHostView == null) {
                return;
            }
            Dialog dialog = reactModalHostView.getDialog();
            Window window = dialog != null ? dialog.getWindow() : null;
            if (window != null && (decorView = window.getDecorView()) != null) {
                rootView = decorView.getRootView();
            }
            ViewGroup viewGroup = (ViewGroup) rootView;
            if (viewGroup != null) {
                final ReactViewGroup reactViewGroup = new ReactViewGroup(this.f35294b);
                reactViewGroup.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
                final k kVar = new k(this.f35293a, viewGroup, this.f35294b, this.f35295c);
                viewGroup.addView(reactViewGroup);
                if (e.f35300b) {
                    k kVar2 = (k) this.f35296d.invoke();
                    if (kVar2 != null) {
                        kVar2.q(true);
                    }
                    AbstractC1099b0.I0(viewGroup, kVar);
                    AbstractC1099b0.B0(reactViewGroup, kVar);
                    this.f35293a.post(new Runnable() { // from class: r9.a
                        @Override // java.lang.Runnable
                        public final void run() {
                            d.f(kVar);
                        }
                    });
                }
                if (dialog != null) {
                    dialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: r9.b
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            d.g(kVar, reactViewGroup, this, dialogInterface);
                        }
                    });
                }
                if (window != null) {
                    window.setSoftInputMode(48);
                }
            }
        }
    }
}
