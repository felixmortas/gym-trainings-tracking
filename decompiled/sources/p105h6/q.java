package p105h6;

import T5.a;
import T5.c;
import android.app.PendingIntent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import p145k6.g;
import p145k6.h;
import p145k6.j;
import p145k6.k;

/* JADX INFO: loaded from: classes2.dex */
public final class q extends a {
    public static final Parcelable.Creator<q> CREATOR = new r();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f29395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final o f29396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final k f29397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final PendingIntent f29398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final h f29399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final g f29400f;

    q(int i10, o oVar, IBinder iBinder, PendingIntent pendingIntent, IBinder iBinder2, IBinder iBinder3) {
        this.f29395a = i10;
        this.f29396b = oVar;
        g eVar = null;
        this.f29397c = iBinder == null ? null : j.b(iBinder);
        this.f29398d = pendingIntent;
        this.f29399e = iBinder2 == null ? null : g.b(iBinder2);
        if (iBinder3 != null) {
            IInterface iInterfaceQueryLocalInterface = iBinder3.queryLocalInterface("com.google.android.gms.location.internal.IFusedLocationProviderCallback");
            eVar = iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new e(iBinder3);
        }
        this.f29400f = eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder] */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.os.IBinder, k6.k] */
    public static q d(k kVar, g gVar) {
        if (gVar == null) {
            gVar = null;
        }
        return new q(2, null, kVar, null, null, gVar);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iA = c.a(parcel);
        c.h(parcel, 1, this.f29395a);
        c.l(parcel, 2, this.f29396b, i10, false);
        k kVar = this.f29397c;
        c.g(parcel, 3, kVar == null ? null : kVar.asBinder(), false);
        c.l(parcel, 4, this.f29398d, i10, false);
        h hVar = this.f29399e;
        c.g(parcel, 5, hVar == null ? null : hVar.asBinder(), false);
        g gVar = this.f29400f;
        c.g(parcel, 6, gVar != null ? gVar.asBinder() : null, false);
        c.b(parcel, iA);
    }
}
