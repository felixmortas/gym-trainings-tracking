package fit.epilog.app;

import com.facebook.hermes.intl.Constants;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogNetworkEnvironmentModule extends ReactContextBaseJavaModule {
    public static final a Companion = new a(null);
    private static final Lazy qaConfiguration$delegate = p293vb.k.a(new Function0() { // from class: fit.epilog.app.k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return EpilogNetworkEnvironmentModule.qaConfiguration_delegate$lambda$1();
        }
    });

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Map c() {
            return (Map) EpilogNetworkEnvironmentModule.qaConfiguration$delegate.getValue();
        }

        public final String b() {
            return C1988a.f28149a.b(false, BuildConfig.EPILOG_NETWORK_MODE, BuildConfig.EPILOG_API_ORIGIN, BuildConfig.APPLICATION_ID);
        }

        private a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpilogNetworkEnvironmentModule(ReactApplicationContext context) {
        super(context);
        kotlin.jvm.internal.q.g(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map qaConfiguration_delegate$lambda$1() {
        return null;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        String str;
        a aVar = Companion;
        String strB = aVar.b();
        Boolean bool = Boolean.FALSE;
        p293vb.q qVarA = p293vb.w.a("isDebug", bool);
        p293vb.q qVarA2 = p293vb.w.a("isQaBuild", bool);
        p293vb.q qVarA3 = p293vb.w.a("applicationId", BuildConfig.APPLICATION_ID);
        p293vb.q qVarA4 = p293vb.w.a("apiOrigin", strB);
        p293vb.q qVarA5 = p293vb.w.a("qaApprovedApiOrigin", null);
        p293vb.q qVarA6 = p293vb.w.a("qaConfig", aVar.c());
        if (strB == null) {
            str = Constants.COLLATION_INVALID;
        } else {
            str = kotlin.jvm.internal.q.b(strB, BuildConfig.EPILOG_API_ORIGIN) ? BuildConfig.EPILOG_NETWORK_MODE : "recipe";
        }
        return L.k(qVarA, qVarA2, qVarA3, qVarA4, qVarA5, qVarA6, p293vb.w.a("mode", str));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "EpilogNetworkEnvironment";
    }
}
