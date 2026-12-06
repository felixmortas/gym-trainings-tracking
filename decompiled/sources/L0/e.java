package L0;

import J0.C0807y;
import android.net.Uri;
import java.util.Map;
import p152l0.C2212t;
import p191o0.AbstractC2240a;
import p230r0.A;

/* JADX INFO: loaded from: classes.dex */
public abstract class e implements O0.l.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4365a = C0807y.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p230r0.k f4366b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2212t f4368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4369e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f4370f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f4371g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f4372h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final A f4373i;

    public e(p230r0.g gVar, p230r0.k kVar, int i10, C2212t c2212t, int i11, Object obj, long j10, long j11) {
        this.f4373i = new A(gVar);
        this.f4366b = (p230r0.k) AbstractC2240a.e(kVar);
        this.f4367c = i10;
        this.f4368d = c2212t;
        this.f4369e = i11;
        this.f4370f = obj;
        this.f4371g = j10;
        this.f4372h = j11;
    }

    public final long a() {
        return this.f4373i.o();
    }

    public final long c() {
        return this.f4372h - this.f4371g;
    }

    public final Map d() {
        return this.f4373i.q();
    }

    public final Uri e() {
        return this.f4373i.p();
    }
}
