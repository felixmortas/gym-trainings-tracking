package p173m8;

import Ab.d;
import L7.f;
import N7.b;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import kotlin.jvm.internal.q;
import p293vb.H;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f32257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.location.a f32258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p238r8.a f32259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p186n8.a f32260d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final X7.a f32261e;

    public a(f _applicationService, com.onesignal.location.a _locationManager, p238r8.a _prefs, p186n8.a _capturer, X7.a _time) {
        q.g(_applicationService, "_applicationService");
        q.g(_locationManager, "_locationManager");
        q.g(_prefs, "_prefs");
        q.g(_capturer, "_capturer");
        q.g(_time, "_time");
        this.f32257a = _applicationService;
        this.f32258b = _locationManager;
        this.f32259c = _prefs;
        this.f32260d = _capturer;
        this.f32261e = _time;
    }

    @Override // N7.b
    public Long a() {
        if (!this.f32258b.d()) {
            com.onesignal.debug.internal.logging.a.d("LocationController scheduleUpdate not possible, location shared not enabled", null, 2, null);
            return null;
        }
        if (p212p8.b.f34550a.c(this.f32257a.g())) {
            return Long.valueOf(HTTPTimeoutManager.TIMEOUT_RESET_INTERVAL_MS - (this.f32261e.getCurrentTimeMillis() - this.f32259c.a()));
        }
        com.onesignal.debug.internal.logging.a.d("LocationController scheduleUpdate not possible, location permission not enabled", null, 2, null);
        return null;
    }

    @Override // N7.b
    public Object d(d dVar) {
        this.f32260d.c();
        return H.f36859a;
    }
}
