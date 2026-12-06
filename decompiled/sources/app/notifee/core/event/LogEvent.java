package app.notifee.core.event;

import app.notifee.core.KeepForSdk;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class LogEvent {

    @KeepForSdk
    public static final String LEVEL_DEBUG = "debug";

    @KeepForSdk
    public static final String LEVEL_ERROR = "error";

    @KeepForSdk
    public static final String LEVEL_INFO = "info";

    @KeepForSdk
    public static final String LEVEL_VERBOSE = "verbose";

    @KeepForSdk
    public static final String LEVEL_WARN = "warn";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f16805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f16806d;

    public LogEvent(String str, String str2, String str3) {
        this.f16803a = str2;
        this.f16804b = str;
        this.f16805c = str3;
        this.f16806d = null;
    }

    @KeepForSdk
    public String getLevel() {
        return this.f16804b;
    }

    @KeepForSdk
    public String getMessage() {
        return this.f16805c;
    }

    @KeepForSdk
    public String getTag() {
        return this.f16803a;
    }

    @KeepForSdk
    public Throwable getThrowable() {
        return this.f16806d;
    }

    public LogEvent(String str, String str2, String str3, Throwable th) {
        this.f16803a = str2;
        this.f16804b = str;
        this.f16805c = str3;
        this.f16806d = th;
    }
}
