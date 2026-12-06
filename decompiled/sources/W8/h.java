package W8;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f9062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Boolean f9064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f9065e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9066f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f9067g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f9068h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Boolean f9069i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Integer f9070j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f9071k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f9072l;

    public h() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null);
    }

    public final String a() {
        return this.f9072l;
    }

    public final String b() {
        return this.f9071k;
    }

    public final String c() {
        return this.f9067g;
    }

    public final String d() {
        return this.f9068h;
    }

    public final Boolean e() {
        return this.f9064d;
    }

    public final String f() {
        return this.f9061a;
    }

    public final Integer g() {
        return this.f9070j;
    }

    public final Integer h() {
        return this.f9065e;
    }

    public final Boolean i() {
        return this.f9069i;
    }

    public final String j() {
        return this.f9066f;
    }

    public final String k() {
        return this.f9063c;
    }

    public final i l() {
        return this.f9062b;
    }

    public h(String str, i iVar, String str2, Boolean bool, Integer num, String str3, String str4, String str5, Boolean bool2, Integer num2, String str6, String str7) {
        this.f9061a = str;
        this.f9062b = iVar;
        this.f9063c = str2;
        this.f9064d = bool;
        this.f9065e = num;
        this.f9066f = str3;
        this.f9067g = str4;
        this.f9068h = str5;
        this.f9069i = bool2;
        this.f9070j = num2;
        this.f9071k = str6;
        this.f9072l = str7;
    }

    public /* synthetic */ h(String str, i iVar, String str2, Boolean bool, Integer num, String str3, String str4, String str5, Boolean bool2, Integer num2, String str6, String str7, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : iVar, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : bool, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : str5, (i10 & 256) != 0 ? null : bool2, (i10 & 512) != 0 ? null : num2, (i10 & 1024) != 0 ? null : str6, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? null : str7);
    }
}
