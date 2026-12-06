package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import com.facebook.soloader.InterfaceC1505g;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1505g
public final class PreverificationHelper {
    @InterfaceC1505g
    @TargetApi(26)
    public final boolean shouldUseHardwareBitmapConfig(Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }
}
