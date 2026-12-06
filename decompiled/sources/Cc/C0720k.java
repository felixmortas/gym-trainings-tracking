package Cc;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p306wb.AbstractC2399p;

/* JADX INFO: renamed from: Cc.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0720k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f1470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f1471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final N f1472c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Long f1473d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Long f1474e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Long f1475f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Long f1476g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f1477h;

    public C0720k(boolean z10, boolean z11, N n10, Long l10, Long l11, Long l12, Long l13, Map extras) {
        kotlin.jvm.internal.q.g(extras, "extras");
        this.f1470a = z10;
        this.f1471b = z11;
        this.f1472c = n10;
        this.f1473d = l10;
        this.f1474e = l11;
        this.f1475f = l12;
        this.f1476g = l13;
        this.f1477h = p306wb.L.x(extras);
    }

    public final boolean a() {
        return this.f1471b;
    }

    public String toString() {
        ArrayList arrayList = new ArrayList();
        if (this.f1470a) {
            arrayList.add("isRegularFile");
        }
        if (this.f1471b) {
            arrayList.add("isDirectory");
        }
        if (this.f1473d != null) {
            arrayList.add("byteCount=" + this.f1473d);
        }
        if (this.f1474e != null) {
            arrayList.add("createdAt=" + this.f1474e);
        }
        if (this.f1475f != null) {
            arrayList.add("lastModifiedAt=" + this.f1475f);
        }
        if (this.f1476g != null) {
            arrayList.add("lastAccessedAt=" + this.f1476g);
        }
        if (!this.f1477h.isEmpty()) {
            arrayList.add("extras=" + this.f1477h);
        }
        return AbstractC2399p.k0(arrayList, ", ", "FileMetadata(", ")", 0, null, null, 56, null);
    }

    public /* synthetic */ C0720k(boolean z10, boolean z11, N n10, Long l10, Long l11, Long l12, Long l13, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? null : n10, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : l11, (i10 & 32) != 0 ? null : l12, (i10 & 64) != 0 ? null : l13, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? p306wb.L.h() : map);
    }
}
