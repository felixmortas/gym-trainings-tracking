package fit.epilog.app;

import android.os.SystemClock;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogMonotonicClockModule extends ReactContextBaseJavaModule {
    private final Lazy bootId$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpilogMonotonicClockModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
        this.bootId$delegate = p293vb.k.a(new Function0() { // from class: fit.epilog.app.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return EpilogMonotonicClockModule.bootId_delegate$lambda$2(this.f28151a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String bootId_delegate$lambda$2(EpilogMonotonicClockModule epilogMonotonicClockModule) {
        Object objB;
        Object obj = null;
        try {
            vb.r.a aVar = p293vb.r.f36884b;
            objB = p293vb.r.b(Rb.m.U0(Gb.j.g(new File("/proc/sys/kernel/random/boot_id"), null, 1, null)).toString());
        } catch (Throwable th) {
            vb.r.a aVar2 = p293vb.r.f36884b;
            objB = p293vb.r.b(p293vb.s.a(th));
        }
        if (p293vb.r.g(objB)) {
            objB = null;
        }
        String str = (String) objB;
        if (str != null && str.length() != 0) {
            obj = objB;
        }
        String str2 = (String) obj;
        if (str2 != null) {
            return str2;
        }
        return "android-" + (System.currentTimeMillis() - SystemClock.elapsedRealtime());
    }

    private final String getBootId() {
        return (String) this.bootId$delegate.getValue();
    }

    private final String iso8601Now() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        String str = simpleDateFormat.format(new Date());
        kotlin.jvm.internal.q.f(str, "format(...)");
        return str;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "EpilogMonotonicClock";
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final WritableMap observe() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("bootId", getBootId());
        writableMapCreateMap.putDouble("monotonicMs", SystemClock.elapsedRealtime());
        writableMapCreateMap.putString("wallAt", iso8601Now());
        return writableMapCreateMap;
    }
}
