package p199o8;

import L7.f;
import android.location.Location;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.jvm.internal.q;
import p225q8.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements b, p186n8.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f33413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X7.a f33414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p238r8.a f33415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f33416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p225q8.a f33417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f33418f;

    public a(f _applicationService, X7.a _time, p238r8.a _prefs, com.onesignal.user.internal.properties.b _propertiesModelStore, p225q8.a _controller) {
        q.g(_applicationService, "_applicationService");
        q.g(_time, "_time");
        q.g(_prefs, "_prefs");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_controller, "_controller");
        this.f33413a = _applicationService;
        this.f33414b = _time;
        this.f33415c = _prefs;
        this.f33416d = _propertiesModelStore;
        this.f33417e = _controller;
        _controller.B(this);
    }

    private final void d(Location location) {
        p212p8.a aVar = new p212p8.a();
        aVar.g(Float.valueOf(location.getAccuracy()));
        aVar.h(Boolean.valueOf(!this.f33413a.a()));
        aVar.l(e() ? 0 : 1);
        aVar.k(Long.valueOf(location.getTime()));
        if (e()) {
            BigDecimal bigDecimal = new BigDecimal(location.getLatitude());
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            aVar.i(Double.valueOf(bigDecimal.setScale(7, roundingMode).doubleValue()));
            aVar.j(Double.valueOf(new BigDecimal(location.getLongitude()).setScale(7, roundingMode).doubleValue()));
        } else {
            aVar.i(Double.valueOf(location.getLatitude()));
            aVar.j(Double.valueOf(location.getLongitude()));
        }
        com.onesignal.user.internal.properties.a aVar2 = (com.onesignal.user.internal.properties.a) this.f33416d.a();
        aVar2.c1(aVar.d());
        aVar2.b1(aVar.c());
        aVar2.Z0(aVar.a());
        aVar2.a1(aVar.b());
        aVar2.e1(aVar.f());
        aVar2.d1(aVar.e());
        this.f33415c.b(this.f33414b.getCurrentTimeMillis());
    }

    @Override // p225q8.b
    public void a(Location location) {
        q.g(location, "location");
        com.onesignal.debug.internal.logging.a.d("LocationController fireCompleteForLocation with location: " + location, null, 2, null);
        d(location);
    }

    @Override // p186n8.a
    public void b(boolean z10) {
        this.f33418f = z10;
    }

    @Override // p186n8.a
    public void c() {
        Location locationH = this.f33417e.H();
        if (locationH != null) {
            d(locationH);
        } else {
            this.f33415c.b(this.f33414b.getCurrentTimeMillis());
        }
    }

    public boolean e() {
        return this.f33418f;
    }
}
