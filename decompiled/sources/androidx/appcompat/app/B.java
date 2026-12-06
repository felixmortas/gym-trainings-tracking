package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class B {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static B f10728d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f10729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LocationManager f10730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f10731c = new a();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f10732a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f10733b;

        a() {
        }
    }

    B(Context context, LocationManager locationManager) {
        this.f10729a = context;
        this.f10730b = locationManager;
    }

    static B a(Context context) {
        if (f10728d == null) {
            Context applicationContext = context.getApplicationContext();
            f10728d = new B(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f10728d;
    }

    private Location b() {
        Location locationC = androidx.core.content.g.b(this.f10729a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.g.b(this.f10729a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        if (locationC2 == null || locationC == null) {
            return locationC2 != null ? locationC2 : locationC;
        }
        return locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f10730b.isProviderEnabled(str)) {
                return this.f10730b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    private boolean e() {
        return this.f10731c.f10733b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j10;
        a aVar = this.f10731c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        A aB = A.b();
        aB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        aB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = aB.f10625c == 1;
        long j11 = aB.f10624b;
        long j12 = aB.f10623a;
        aB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = aB.f10624b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f10732a = z10;
        aVar.f10733b = j10;
    }

    boolean d() {
        a aVar = this.f10731c;
        if (e()) {
            return aVar.f10732a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f10732a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }
}
