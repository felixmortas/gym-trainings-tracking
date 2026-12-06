package fit.epilog.app;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Window;
import androidx.core.view.AbstractC1127p0;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class EpilogThemeModule extends ReactContextBaseJavaModule {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpilogThemeModule(ReactApplicationContext reactContext) {
        super(reactContext);
        kotlin.jvm.internal.q.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setWindowBackgroundColor$lambda$0(Activity activity, int i10, Promise promise) {
        Window window = activity.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(i10));
        AbstractC1127p0.a(window, window.getDecorView()).d(Color.luminance(i10) > 0.5f);
        promise.resolve(Boolean.TRUE);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "EpilogTheme";
    }

    @ReactMethod
    public final void setWindowBackgroundColor(double d10, final Promise promise) {
        kotlin.jvm.internal.q.g(promise, "promise");
        final Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(Boolean.FALSE);
        } else {
            final int i10 = (int) d10;
            UiThreadUtil.runOnUiThread(new Runnable() { // from class: fit.epilog.app.A
                @Override // java.lang.Runnable
                public final void run() {
                    EpilogThemeModule.setWindowBackgroundColor$lambda$0(currentActivity, i10, promise);
                }
            });
        }
    }
}
