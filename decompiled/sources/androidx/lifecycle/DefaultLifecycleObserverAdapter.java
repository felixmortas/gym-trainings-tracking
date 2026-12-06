package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLifecycleObserverAdapter implements InterfaceC1207k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DefaultLifecycleObserver f14024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC1207k f14025b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14026a;

        static {
            int[] iArr = new int[AbstractC1203g.a.values().length];
            try {
                iArr[AbstractC1203g.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC1203g.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC1203g.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC1203g.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AbstractC1203g.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AbstractC1203g.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AbstractC1203g.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f14026a = iArr;
        }
    }

    public DefaultLifecycleObserverAdapter(DefaultLifecycleObserver defaultLifecycleObserver, InterfaceC1207k interfaceC1207k) {
        kotlin.jvm.internal.q.g(defaultLifecycleObserver, "defaultLifecycleObserver");
        this.f14024a = defaultLifecycleObserver;
        this.f14025b = interfaceC1207k;
    }

    @Override // androidx.lifecycle.InterfaceC1207k
    public void a(InterfaceC1211o source, AbstractC1203g.a event) {
        kotlin.jvm.internal.q.g(source, "source");
        kotlin.jvm.internal.q.g(event, "event");
        switch (a.f14026a[event.ordinal()]) {
            case 1:
                this.f14024a.onCreate(source);
                break;
            case 2:
                this.f14024a.onStart(source);
                break;
            case 3:
                this.f14024a.onResume(source);
                break;
            case 4:
                this.f14024a.onPause(source);
                break;
            case 5:
                this.f14024a.onStop(source);
                break;
            case 6:
                this.f14024a.onDestroy(source);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        InterfaceC1207k interfaceC1207k = this.f14025b;
        if (interfaceC1207k != null) {
            interfaceC1207k.a(source, event);
        }
    }
}
