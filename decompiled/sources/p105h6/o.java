package p105h6;

import S5.AbstractC0903o;
import T5.a;
import T5.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.location.LocationRequest;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final LocationRequest f29384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List f29385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f29386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final boolean f29387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f29388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f29389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final String f29390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final boolean f29391h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f29392i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f29393j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    long f29394k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final List f29383l = Collections.EMPTY_LIST;
    public static final Parcelable.Creator<o> CREATOR = new p();

    o(LocationRequest locationRequest, List list, String str, boolean z10, boolean z11, boolean z12, String str2, boolean z13, boolean z14, String str3, long j10) {
        this.f29384a = locationRequest;
        this.f29385b = list;
        this.f29386c = str;
        this.f29387d = z10;
        this.f29388e = z11;
        this.f29389f = z12;
        this.f29390g = str2;
        this.f29391h = z13;
        this.f29392i = z14;
        this.f29393j = str3;
        this.f29394k = j10;
    }

    public static o d(String str, LocationRequest locationRequest) {
        return new o(locationRequest, f29383l, null, false, false, false, null, false, false, null, Long.MAX_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (AbstractC0903o.a(this.f29384a, oVar.f29384a) && AbstractC0903o.a(this.f29385b, oVar.f29385b) && AbstractC0903o.a(this.f29386c, oVar.f29386c) && this.f29387d == oVar.f29387d && this.f29388e == oVar.f29388e && this.f29389f == oVar.f29389f && AbstractC0903o.a(this.f29390g, oVar.f29390g) && this.f29391h == oVar.f29391h && this.f29392i == oVar.f29392i && AbstractC0903o.a(this.f29393j, oVar.f29393j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f29384a.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f29384a);
        if (this.f29386c != null) {
            sb2.append(" tag=");
            sb2.append(this.f29386c);
        }
        if (this.f29390g != null) {
            sb2.append(" moduleId=");
            sb2.append(this.f29390g);
        }
        if (this.f29393j != null) {
            sb2.append(" contextAttributionTag=");
            sb2.append(this.f29393j);
        }
        sb2.append(" hideAppOps=");
        sb2.append(this.f29387d);
        sb2.append(" clients=");
        sb2.append(this.f29385b);
        sb2.append(" forceCoarseLocation=");
        sb2.append(this.f29388e);
        if (this.f29389f) {
            sb2.append(" exemptFromBackgroundThrottle");
        }
        if (this.f29391h) {
            sb2.append(" locationSettingsIgnored");
        }
        if (this.f29392i) {
            sb2.append(" inaccurateLocationsDelayed");
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.l(parcel, 1, this.f29384a, i10, false);
        c.p(parcel, 5, this.f29385b, false);
        c.m(parcel, 6, this.f29386c, false);
        c.c(parcel, 7, this.f29387d);
        c.c(parcel, 8, this.f29388e);
        c.c(parcel, 9, this.f29389f);
        c.m(parcel, 10, this.f29390g, false);
        c.c(parcel, 11, this.f29391h);
        c.c(parcel, 12, this.f29392i);
        c.m(parcel, 13, this.f29393j, false);
        c.j(parcel, 14, this.f29394k);
        c.b(parcel, iA);
    }
}
