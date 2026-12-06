package app.notifee.core.model;

import android.os.Bundle;
import app.notifee.core.KeepForSdk;
import io.sentry.ProfileChunk;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class NotificationModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f16813a;

    public NotificationModel(Bundle bundle) {
        this.f16813a = bundle;
    }

    public NotificationAndroidModel a() {
        return NotificationAndroidModel.fromBundle(this.f16813a.getBundle(ProfileChunk.PLATFORM_ANDROID));
    }

    public Integer b() {
        return Integer.valueOf(c().hashCode());
    }

    public String c() {
        String string = this.f16813a.getString("id");
        Objects.requireNonNull(string);
        return string;
    }

    @KeepForSdk
    public Bundle toBundle() {
        return (Bundle) this.f16813a.clone();
    }
}
