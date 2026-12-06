package p012ab;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public enum A {
    SPAN("otel.sdk.exporter.span", "span"),
    METRIC("otel.sdk.exporter.metric_data_point", "data_point"),
    LOG("otel.sdk.exporter.log", "log_record"),
    PROFILE("TBD", "TBD");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f10332b;

    A(String str, String str2) {
        this.f10331a = str;
        this.f10332b = str2;
    }

    public String b() {
        return this.f10331a;
    }

    public String c() {
        return this.f10332b;
    }

    public String e() {
        return name().toLowerCase(Locale.ENGLISH);
    }
}
