package R5;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: R5.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0857j extends Q5.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BasePendingResult f6454a;

    public C0857j(Q5.h hVar) {
        this.f6454a = (BasePendingResult) hVar;
    }

    @Override // Q5.h
    public final void b(Q5.h.a aVar) {
        this.f6454a.b(aVar);
    }

    @Override // Q5.h
    public final Q5.k c(long j10, TimeUnit timeUnit) {
        return this.f6454a.c(j10, timeUnit);
    }
}
