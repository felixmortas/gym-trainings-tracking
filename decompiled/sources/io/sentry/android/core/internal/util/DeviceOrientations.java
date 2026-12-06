package io.sentry.android.core.internal.util;

import io.sentry.protocol.Device;

/* JADX INFO: loaded from: classes3.dex */
public final class DeviceOrientations {
    private DeviceOrientations() {
    }

    public static Device.DeviceOrientation getOrientation(int i10) {
        if (i10 == 1) {
            return Device.DeviceOrientation.PORTRAIT;
        }
        if (i10 != 2) {
            return null;
        }
        return Device.DeviceOrientation.LANDSCAPE;
    }
}
