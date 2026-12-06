package fit.epilog.app;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogBackgroundSyncModule extends ReactContextBaseJavaModule {
    private static final long BACKOFF_DELAY_SECONDS = 30;
    public static final String NAME = "EpilogBackgroundSync";
    public static final String WORK_NAME = "epilog-sync-queue-flush";
    public static final a Companion = new a(null);
    private static final ConcurrentHashMap<String, String> outcomes = new ConcurrentHashMap<>();

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String a(String runId) {
            kotlin.jvm.internal.q.g(runId, "runId");
            return (String) EpilogBackgroundSyncModule.outcomes.remove(runId);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpilogBackgroundSyncModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
    }

    @ReactMethod
    public final void cancel(Promise promise) {
        kotlin.jvm.internal.q.g(promise, "promise");
        try {
            T1.v.h(getReactApplicationContext()).b(WORK_NAME);
            promise.resolve(null);
        } catch (Exception e10) {
            promise.reject("E_BACKGROUND_SYNC_CANCEL", e10);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public final void reportRun(String runId, String outcome) {
        kotlin.jvm.internal.q.g(runId, "runId");
        kotlin.jvm.internal.q.g(outcome, "outcome");
        outcomes.put(runId, outcome);
    }

    @ReactMethod
    public final void schedule(Promise promise) {
        kotlin.jvm.internal.q.g(promise, "promise");
        try {
            T1.v.h(getReactApplicationContext()).f(WORK_NAME, EpilogSyncFlushWorker.f28126i.a() ? T1.e.APPEND_OR_REPLACE : T1.e.KEEP, (T1.m) ((T1.m.a) ((T1.m.a) ((T1.m.a) new T1.m.a(EpilogSyncFlushWorker.class).j(new T1.b.a().b(T1.l.CONNECTED).a())).i(T1.a.EXPONENTIAL, BACKOFF_DELAY_SECONDS, TimeUnit.SECONDS)).a(WORK_NAME)).b());
            promise.resolve(null);
        } catch (Exception e10) {
            promise.reject("E_BACKGROUND_SYNC_SCHEDULE", e10);
        }
    }
}
