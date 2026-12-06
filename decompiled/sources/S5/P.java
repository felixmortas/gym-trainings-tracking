package S5;

import com.google.android.gms.common.api.Status;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class P implements Q5.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Q5.h f7074a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ p197o6.j f7075b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0904p.a f7076c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ S f7077d;

    P(Q5.h hVar, p197o6.j jVar, AbstractC0904p.a aVar, S s10) {
        this.f7074a = hVar;
        this.f7075b = jVar;
        this.f7076c = aVar;
        this.f7077d = s10;
    }

    @Override // Q5.h.a
    public final void a(Status status) {
        if (!status.x()) {
            this.f7075b.b(AbstractC0890b.a(status));
        } else {
            this.f7075b.c(this.f7076c.a(this.f7074a.c(0L, TimeUnit.MILLISECONDS)));
        }
    }
}
