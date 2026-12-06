package R5;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.internal.AbstractC1514b;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends AbstractC0863p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Q5.e f6458c;

    public w(Q5.e eVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f6458c = eVar;
    }

    @Override // Q5.f
    public final AbstractC1514b e(AbstractC1514b abstractC1514b) {
        return this.f6458c.j(abstractC1514b);
    }

    @Override // Q5.f
    public final AbstractC1514b f(AbstractC1514b abstractC1514b) {
        return this.f6458c.l(abstractC1514b);
    }

    @Override // Q5.f
    public final Context i() {
        return this.f6458c.q();
    }

    @Override // Q5.f
    public final Looper j() {
        return this.f6458c.s();
    }
}
