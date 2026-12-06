package com.google.android.gms.location;

import S5.AbstractC0903o;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import com.facebook.react.uimanager.ViewDefaults;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;

/* JADX INFO: loaded from: classes2.dex */
public final class LocationRequest extends T5.a implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationRequest> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f21835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f21836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f21837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f21838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f21839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f21840f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float f21841g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    long f21842h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f21843i;

    @Deprecated
    public LocationRequest() {
        this.f21835a = 102;
        this.f21836b = 3600000L;
        this.f21837c = HTTPTimeoutManager.TIMEOUT_RESET_INTERVAL_MS;
        this.f21838d = false;
        this.f21839e = Long.MAX_VALUE;
        this.f21840f = ViewDefaults.NUMBER_OF_LINES;
        this.f21841g = 0.0f;
        this.f21842h = 0L;
        this.f21843i = false;
    }

    public static LocationRequest d() {
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.y(true);
        return locationRequest;
    }

    private static void z(long j10) {
        if (j10 >= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("invalid interval: ");
        sb2.append(j10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.f21835a == locationRequest.f21835a && this.f21836b == locationRequest.f21836b && this.f21837c == locationRequest.f21837c && this.f21838d == locationRequest.f21838d && this.f21839e == locationRequest.f21839e && this.f21840f == locationRequest.f21840f && this.f21841g == locationRequest.f21841g && j() == locationRequest.j() && this.f21843i == locationRequest.f21843i) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC0903o.b(Integer.valueOf(this.f21835a), Long.valueOf(this.f21836b), Float.valueOf(this.f21841g), Long.valueOf(this.f21842h));
    }

    public long j() {
        long j10 = this.f21842h;
        long j11 = this.f21836b;
        return j10 < j11 ? j11 : j10;
    }

    public LocationRequest o(long j10) {
        z(j10);
        this.f21838d = true;
        this.f21837c = j10;
        return this;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Request[");
        int i10 = this.f21835a;
        if (i10 == 100) {
            str = "PRIORITY_HIGH_ACCURACY";
        } else if (i10 == 102) {
            str = "PRIORITY_BALANCED_POWER_ACCURACY";
        } else if (i10 != 104) {
            str = i10 != 105 ? "???" : "PRIORITY_NO_POWER";
        } else {
            str = "PRIORITY_LOW_POWER";
        }
        sb2.append(str);
        if (this.f21835a != 105) {
            sb2.append(" requested=");
            sb2.append(this.f21836b);
            sb2.append("ms");
        }
        sb2.append(" fastest=");
        sb2.append(this.f21837c);
        sb2.append("ms");
        if (this.f21842h > this.f21836b) {
            sb2.append(" maxWait=");
            sb2.append(this.f21842h);
            sb2.append("ms");
        }
        if (this.f21841g > 0.0f) {
            sb2.append(" smallestDisplacement=");
            sb2.append(this.f21841g);
            sb2.append("m");
        }
        long j10 = this.f21839e;
        if (j10 != Long.MAX_VALUE) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            sb2.append(" expireIn=");
            sb2.append(j10 - jElapsedRealtime);
            sb2.append("ms");
        }
        if (this.f21840f != Integer.MAX_VALUE) {
            sb2.append(" num=");
            sb2.append(this.f21840f);
        }
        sb2.append(']');
        return sb2.toString();
    }

    public LocationRequest v(long j10) {
        z(j10);
        this.f21836b = j10;
        if (!this.f21838d) {
            this.f21837c = (long) (j10 / 6.0d);
        }
        return this;
    }

    public LocationRequest w(long j10) {
        z(j10);
        this.f21842h = j10;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 1, this.f21835a);
        c.j(parcel, 2, this.f21836b);
        c.j(parcel, 3, this.f21837c);
        c.c(parcel, 4, this.f21838d);
        c.j(parcel, 5, this.f21839e);
        c.h(parcel, 6, this.f21840f);
        c.f(parcel, 7, this.f21841g);
        c.j(parcel, 8, this.f21842h);
        c.c(parcel, 9, this.f21843i);
        c.b(parcel, iA);
    }

    public LocationRequest x(int i10) {
        if (i10 == 100 || i10 == 102 || i10 == 104 || i10 == 105) {
            this.f21835a = i10;
            return this;
        }
        StringBuilder sb2 = new StringBuilder(28);
        sb2.append("invalid quality: ");
        sb2.append(i10);
        throw new IllegalArgumentException(sb2.toString());
    }

    public LocationRequest y(boolean z10) {
        this.f21843i = z10;
        return this;
    }

    LocationRequest(int i10, long j10, long j11, boolean z10, long j12, int i11, float f10, long j13, boolean z11) {
        this.f21835a = i10;
        this.f21836b = j10;
        this.f21837c = j11;
        this.f21838d = z10;
        this.f21839e = j12;
        this.f21840f = i11;
        this.f21841g = f10;
        this.f21842h = j13;
        this.f21843i = z11;
    }
}
