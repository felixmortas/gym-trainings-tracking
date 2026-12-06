package p066e9;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f27673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27674b;

    public c(String onesignalId, String externalId) {
        q.g(onesignalId, "onesignalId");
        q.g(externalId, "externalId");
        this.f27673a = onesignalId;
        this.f27674b = externalId;
    }

    public final String a() {
        return this.f27674b;
    }

    public final String b() {
        return this.f27673a;
    }
}
