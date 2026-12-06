package Dc;

import Cc.N;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final N f1646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1648c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f1649d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f1650e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f1651f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f1652g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f1653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f1654i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f1655j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Long f1656k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Long f1657l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Long f1658m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Integer f1659n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Integer f1660o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Integer f1661p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final List f1662q;

    public i(N canonicalPath, boolean z10, String comment, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3) {
        q.g(canonicalPath, "canonicalPath");
        q.g(comment, "comment");
        this.f1646a = canonicalPath;
        this.f1647b = z10;
        this.f1648c = comment;
        this.f1649d = j10;
        this.f1650e = j11;
        this.f1651f = j12;
        this.f1652g = i10;
        this.f1653h = j13;
        this.f1654i = i11;
        this.f1655j = i12;
        this.f1656k = l10;
        this.f1657l = l11;
        this.f1658m = l12;
        this.f1659n = num;
        this.f1660o = num2;
        this.f1661p = num3;
        this.f1662q = new ArrayList();
    }

    public final i a(Integer num, Integer num2, Integer num3) {
        return new i(this.f1646a, this.f1647b, this.f1648c, this.f1649d, this.f1650e, this.f1651f, this.f1652g, this.f1653h, this.f1654i, this.f1655j, this.f1656k, this.f1657l, this.f1658m, num, num2, num3);
    }

    public final N b() {
        return this.f1646a;
    }

    public final List c() {
        return this.f1662q;
    }

    public final long d() {
        return this.f1650e;
    }

    public final int e() {
        return this.f1652g;
    }

    public final Long f() {
        Long l10 = this.f1658m;
        if (l10 != null) {
            return Long.valueOf(j.d(l10.longValue()));
        }
        Integer num = this.f1661p;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final Long g() {
        Long l10 = this.f1657l;
        if (l10 != null) {
            return Long.valueOf(j.d(l10.longValue()));
        }
        Integer num = this.f1660o;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        return null;
    }

    public final Long h() {
        Long l10 = this.f1656k;
        if (l10 != null) {
            return Long.valueOf(j.d(l10.longValue()));
        }
        Integer num = this.f1659n;
        if (num != null) {
            return Long.valueOf(((long) num.intValue()) * 1000);
        }
        int i10 = this.f1655j;
        if (i10 != -1) {
            return j.c(this.f1654i, i10);
        }
        return null;
    }

    public final long i() {
        return this.f1653h;
    }

    public final long j() {
        return this.f1651f;
    }

    public final boolean k() {
        return this.f1647b;
    }

    public /* synthetic */ i(N n10, boolean z10, String str, long j10, long j11, long j12, int i10, long j13, int i11, int i12, Long l10, Long l11, Long l12, Integer num, Integer num2, Integer num3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(n10, (i13 & 2) != 0 ? false : z10, (i13 & 4) != 0 ? "" : str, (i13 & 8) != 0 ? -1L : j10, (i13 & 16) != 0 ? -1L : j11, (i13 & 32) != 0 ? -1L : j12, (i13 & 64) != 0 ? -1 : i10, (i13 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) == 0 ? j13 : -1L, (i13 & 256) != 0 ? -1 : i11, (i13 & 512) == 0 ? i12 : -1, (i13 & 1024) != 0 ? null : l10, (i13 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? null : l11, (i13 & 4096) != 0 ? null : l12, (i13 & 8192) != 0 ? null : num, (i13 & 16384) != 0 ? null : num2, (i13 & 32768) != 0 ? null : num3);
    }
}
