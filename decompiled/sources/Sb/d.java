package Sb;

import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;

/* JADX INFO: loaded from: classes3.dex */
public enum d {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final /* synthetic */ EnumEntries f7310j = Cb.a.a(a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TimeUnit f7311a;

    d(TimeUnit timeUnit) {
        this.f7311a = timeUnit;
    }

    public final TimeUnit b() {
        return this.f7311a;
    }
}
