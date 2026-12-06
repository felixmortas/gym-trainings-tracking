package fit.epilog.app;

import com.facebook.react.ReactApplication;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactInstanceEventListener;
import com.facebook.react.ReactInstanceManager;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.defaults.DefaultNewArchitectureEntryPoint;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC2192n;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class H {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f28140e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Function0 f28141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Function1 f28142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Function1 f28143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Function0 f28144d;

    public static final class a {

        /* JADX INFO: renamed from: fit.epilog.app.H$a$a, reason: collision with other inner class name */
        /* synthetic */ class C0541a extends AbstractC2192n implements Function1 {
            C0541a(Object obj) {
                super(1, obj, ReactHost.class, "addReactInstanceEventListener", "addReactInstanceEventListener(Lcom/facebook/react/ReactInstanceEventListener;)V", 0);
            }

            public final void b(ReactInstanceEventListener p10) {
                kotlin.jvm.internal.q.g(p10, "p0");
                ((ReactHost) this.receiver).addReactInstanceEventListener(p10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((ReactInstanceEventListener) obj);
                return p293vb.H.f36859a;
            }
        }

        /* synthetic */ class b extends AbstractC2192n implements Function1 {
            b(Object obj) {
                super(1, obj, ReactHost.class, "removeReactInstanceEventListener", "removeReactInstanceEventListener(Lcom/facebook/react/ReactInstanceEventListener;)V", 0);
            }

            public final void b(ReactInstanceEventListener p10) {
                kotlin.jvm.internal.q.g(p10, "p0");
                ((ReactHost) this.receiver).removeReactInstanceEventListener(p10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((ReactInstanceEventListener) obj);
                return p293vb.H.f36859a;
            }
        }

        /* synthetic */ class c extends AbstractC2192n implements Function1 {
            c(Object obj) {
                super(1, obj, ReactInstanceManager.class, "addReactInstanceEventListener", "addReactInstanceEventListener(Lcom/facebook/react/ReactInstanceEventListener;)V", 0);
            }

            public final void b(ReactInstanceEventListener reactInstanceEventListener) {
                ((ReactInstanceManager) this.receiver).addReactInstanceEventListener(reactInstanceEventListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((ReactInstanceEventListener) obj);
                return p293vb.H.f36859a;
            }
        }

        /* synthetic */ class d extends AbstractC2192n implements Function1 {
            d(Object obj) {
                super(1, obj, ReactInstanceManager.class, "removeReactInstanceEventListener", "removeReactInstanceEventListener(Lcom/facebook/react/ReactInstanceEventListener;)V", 0);
            }

            public final void b(ReactInstanceEventListener reactInstanceEventListener) {
                ((ReactInstanceManager) this.receiver).removeReactInstanceEventListener(reactInstanceEventListener);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                b((ReactInstanceEventListener) obj);
                return p293vb.H.f36859a;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ReactContext f(ReactHost reactHost) {
            return reactHost.getCurrentReactContext();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p293vb.H g(ReactHost reactHost) {
            reactHost.start();
            return p293vb.H.f36859a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ReactContext h(ReactInstanceManager reactInstanceManager) {
            return reactInstanceManager.getCurrentReactContext();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p293vb.H i(ReactInstanceManager reactInstanceManager) {
            reactInstanceManager.createReactContextInBackground();
            return p293vb.H.f36859a;
        }

        public final H e(ReactApplication application) {
            kotlin.jvm.internal.q.g(application, "application");
            if (!DefaultNewArchitectureEntryPoint.getBridgelessEnabled()) {
                final ReactInstanceManager reactInstanceManager = application.getReactNativeHost().getReactInstanceManager();
                return new H(new Function0() { // from class: fit.epilog.app.F
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return H.a.h(reactInstanceManager);
                    }
                }, new c(reactInstanceManager), new d(reactInstanceManager), new Function0() { // from class: fit.epilog.app.G
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return H.a.i(reactInstanceManager);
                    }
                });
            }
            final ReactHost reactHost = application.getReactHost();
            if (reactHost != null) {
                return new H(new Function0() { // from class: fit.epilog.app.D
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return H.a.f(reactHost);
                    }
                }, new C0541a(reactHost), new b(reactHost), new Function0() { // from class: fit.epilog.app.E
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return H.a.g(reactHost);
                    }
                });
            }
            throw new IllegalStateException("No ReactHost in bridgeless mode");
        }

        private a() {
        }
    }

    public H(Function0 currentContext, Function1 addListener, Function1 removeListener, Function0 start) {
        kotlin.jvm.internal.q.g(currentContext, "currentContext");
        kotlin.jvm.internal.q.g(addListener, "addListener");
        kotlin.jvm.internal.q.g(removeListener, "removeListener");
        kotlin.jvm.internal.q.g(start, "start");
        this.f28141a = currentContext;
        this.f28142b = addListener;
        this.f28143c = removeListener;
        this.f28144d = start;
    }

    public final Function1 a() {
        return this.f28142b;
    }

    public final Function0 b() {
        return this.f28141a;
    }

    public final Function1 c() {
        return this.f28143c;
    }

    public final Function0 d() {
        return this.f28144d;
    }
}
