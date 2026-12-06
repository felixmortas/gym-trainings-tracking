package jc;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f30589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f30590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f30591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f30592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f30593e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f30594f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f30595g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f30596h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f30597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f30598j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f30599k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f30600l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f30601m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f30602n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private EnumC2153a f30603o;

    public g(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String prettyPrintIndent, boolean z16, boolean z17, String classDiscriminator, boolean z18, boolean z19, s sVar, boolean z20, boolean z21, EnumC2153a classDiscriminatorMode) {
        kotlin.jvm.internal.q.g(prettyPrintIndent, "prettyPrintIndent");
        kotlin.jvm.internal.q.g(classDiscriminator, "classDiscriminator");
        kotlin.jvm.internal.q.g(classDiscriminatorMode, "classDiscriminatorMode");
        this.f30589a = z10;
        this.f30590b = z11;
        this.f30591c = z12;
        this.f30592d = z13;
        this.f30593e = z14;
        this.f30594f = z15;
        this.f30595g = prettyPrintIndent;
        this.f30596h = z16;
        this.f30597i = z17;
        this.f30598j = classDiscriminator;
        this.f30599k = z18;
        this.f30600l = z19;
        this.f30601m = z20;
        this.f30602n = z21;
        this.f30603o = classDiscriminatorMode;
    }

    public final boolean a() {
        return this.f30599k;
    }

    public final boolean b() {
        return this.f30592d;
    }

    public final boolean c() {
        return this.f30602n;
    }

    public final String d() {
        return this.f30598j;
    }

    public final EnumC2153a e() {
        return this.f30603o;
    }

    public final boolean f() {
        return this.f30596h;
    }

    public final boolean g() {
        return this.f30601m;
    }

    public final boolean h() {
        return this.f30589a;
    }

    public final boolean i() {
        return this.f30594f;
    }

    public final boolean j() {
        return this.f30590b;
    }

    public final s k() {
        return null;
    }

    public final boolean l() {
        return this.f30593e;
    }

    public final String m() {
        return this.f30595g;
    }

    public final boolean n() {
        return this.f30600l;
    }

    public final boolean o() {
        return this.f30597i;
    }

    public final boolean p() {
        return this.f30591c;
    }

    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.f30589a + ", ignoreUnknownKeys=" + this.f30590b + ", isLenient=" + this.f30591c + ", allowStructuredMapKeys=" + this.f30592d + ", prettyPrint=" + this.f30593e + ", explicitNulls=" + this.f30594f + ", prettyPrintIndent='" + this.f30595g + "', coerceInputValues=" + this.f30596h + ", useArrayPolymorphism=" + this.f30597i + ", classDiscriminator='" + this.f30598j + "', allowSpecialFloatingPointValues=" + this.f30599k + ", useAlternativeNames=" + this.f30600l + ", namingStrategy=" + ((Object) null) + ", decodeEnumsCaseInsensitive=" + this.f30601m + ", allowTrailingComma=" + this.f30602n + ", classDiscriminatorMode=" + this.f30603o + ')';
    }

    public /* synthetic */ g(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, String str, boolean z16, boolean z17, String str2, boolean z18, boolean z19, s sVar, boolean z20, boolean z21, EnumC2153a enumC2153a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11, (i10 & 4) != 0 ? false : z12, (i10 & 8) != 0 ? false : z13, (i10 & 16) != 0 ? false : z14, (i10 & 32) != 0 ? true : z15, (i10 & 64) != 0 ? "    " : str, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? false : z16, (i10 & 256) != 0 ? false : z17, (i10 & 512) != 0 ? "type" : str2, (i10 & 1024) != 0 ? false : z18, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) == 0 ? z19 : true, (i10 & 4096) != 0 ? null : sVar, (i10 & 8192) != 0 ? false : z20, (i10 & 16384) != 0 ? false : z21, (i10 & 32768) != 0 ? EnumC2153a.POLYMORPHIC : enumC2153a);
    }
}
