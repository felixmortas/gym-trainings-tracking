package com.facebook.react.modules.toast;

import android.widget.Toast;
import com.facebook.fbreact.specs.NativeToastAndroidSpec;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.toast.ToastModule;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "ToastAndroid")
public final class ToastModule extends NativeToastAndroidSpec {
    public static final Companion Companion = new Companion(null);
    private static final String DURATION_LONG_KEY = "LONG";
    private static final String DURATION_SHORT_KEY = "SHORT";
    private static final String GRAVITY_BOTTOM_KEY = "BOTTOM";
    private static final String GRAVITY_CENTER = "CENTER";
    private static final String GRAVITY_TOP_KEY = "TOP";
    public static final String NAME = "ToastAndroid";

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToastModule(ReactApplicationContext reactContext) {
        super(reactContext);
        q.g(reactContext, "reactContext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$0(ToastModule toastModule, String str, int i10) {
        Toast.makeText(toastModule.getReactApplicationContext(), str, i10).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWithGravity$lambda$1(ToastModule toastModule, String str, int i10, int i11) {
        Toast toastMakeText = Toast.makeText(toastModule.getReactApplicationContext(), str, i10);
        toastMakeText.setGravity(i11, 0, 0);
        toastMakeText.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWithGravityAndOffset$lambda$2(ToastModule toastModule, String str, int i10, int i11, int i12, int i13) {
        Toast toastMakeText = Toast.makeText(toastModule.getReactApplicationContext(), str, i10);
        toastMakeText.setGravity(i11, i12, i13);
        toastMakeText.show();
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public Map<String, Object> getTypedExportedConstants() {
        return L.m(w.a(DURATION_SHORT_KEY, 0), w.a(DURATION_LONG_KEY, 1), w.a(GRAVITY_TOP_KEY, 49), w.a(GRAVITY_BOTTOM_KEY, 81), w.a(GRAVITY_CENTER, 17));
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void show(final String str, double d10) {
        final int i10 = (int) d10;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: M4.c
            @Override // java.lang.Runnable
            public final void run() {
                ToastModule.show$lambda$0(this.f4710a, str, i10);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void showWithGravity(final String str, double d10, double d11) {
        final int i10 = (int) d10;
        final int i11 = (int) d11;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: M4.b
            @Override // java.lang.Runnable
            public final void run() {
                ToastModule.showWithGravity$lambda$1(this.f4706a, str, i10, i11);
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeToastAndroidSpec
    public void showWithGravityAndOffset(final String str, double d10, double d11, double d12, double d13) {
        final int i10 = (int) d10;
        final int i11 = (int) d11;
        final int i12 = (int) d12;
        final int i13 = (int) d13;
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: M4.a
            @Override // java.lang.Runnable
            public final void run() {
                ToastModule.showWithGravityAndOffset$lambda$2(this.f4700a, str, i10, i11, i12, i13);
            }
        });
    }
}
