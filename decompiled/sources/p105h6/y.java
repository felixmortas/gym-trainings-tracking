package p105h6;

import Q5.a;
import Q5.f;
import com.google.android.gms.common.api.internal.C1517e;
import com.google.android.gms.location.LocationRequest;
import p145k6.c;

/* JADX INFO: loaded from: classes2.dex */
final class y extends A {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ LocationRequest f29405p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ c f29406q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    y(C c10, f fVar, LocationRequest locationRequest, c cVar) {
        super(fVar);
        this.f29405p = locationRequest;
        this.f29406q = cVar;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC1514b
    protected final /* bridge */ /* synthetic */ void p(a.b bVar) {
        ((m) bVar).o0(this.f29405p, C1517e.a(this.f29406q, u.a(), c.class.getSimpleName()), new B(this));
    }
}
