package p251s8;

import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p238r8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W7.a f35686a;

    public a(W7.a _prefs) {
        q.g(_prefs, "_prefs");
        this.f35686a = _prefs;
    }

    @Override // p238r8.a
    public long a() {
        Long lG = this.f35686a.g("OneSignal", "OS_LAST_LOCATION_TIME", -600000L);
        q.d(lG);
        return lG.longValue();
    }

    @Override // p238r8.a
    public void b(long j10) {
        this.f35686a.e("OneSignal", "OS_LAST_LOCATION_TIME", Long.valueOf(j10));
    }
}
