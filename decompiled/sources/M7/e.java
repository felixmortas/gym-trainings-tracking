package M7;

import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f4762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f4763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f4764c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private JSONArray f4765d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Boolean f4766e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f4767f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Boolean f4768g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Boolean f4769h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f4770i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Boolean f4771j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Boolean f4772k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Boolean f4773l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Long f4774m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private d f4775n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f4776o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final h f4777p;

    public e(String str, Boolean bool, Boolean bool2, JSONArray jSONArray, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Long l10, d influenceParams, a fcmParams, h remoteLoggingParams) {
        q.g(influenceParams, "influenceParams");
        q.g(fcmParams, "fcmParams");
        q.g(remoteLoggingParams, "remoteLoggingParams");
        this.f4762a = str;
        this.f4763b = bool;
        this.f4764c = bool2;
        this.f4765d = jSONArray;
        this.f4766e = bool3;
        this.f4767f = bool4;
        this.f4768g = bool5;
        this.f4769h = bool6;
        this.f4770i = bool7;
        this.f4771j = bool8;
        this.f4772k = bool9;
        this.f4773l = bool10;
        this.f4774m = l10;
        this.f4775n = influenceParams;
        this.f4776o = fcmParams;
        this.f4777p = remoteLoggingParams;
    }

    public final Boolean a() {
        return this.f4768g;
    }

    public final Boolean b() {
        return this.f4770i;
    }

    public final Boolean c() {
        return this.f4763b;
    }

    public final a d() {
        return this.f4776o;
    }

    public final Boolean e() {
        return this.f4766e;
    }

    public final String f() {
        return this.f4762a;
    }

    public final d g() {
        return this.f4775n;
    }

    public final Boolean h() {
        return this.f4772k;
    }

    public final JSONArray i() {
        return this.f4765d;
    }

    public final Long j() {
        return this.f4774m;
    }

    public final Boolean k() {
        return this.f4769h;
    }

    public final h l() {
        return this.f4777p;
    }

    public final Boolean m() {
        return this.f4773l;
    }

    public final Boolean n() {
        return this.f4767f;
    }

    public final Boolean o() {
        return this.f4771j;
    }

    public final Boolean p() {
        return this.f4764c;
    }

    public /* synthetic */ e(String str, Boolean bool, Boolean bool2, JSONArray jSONArray, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Boolean bool9, Boolean bool10, Long l10, d dVar, a aVar, h hVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : bool, (i10 & 4) != 0 ? null : bool2, (i10 & 8) != 0 ? null : jSONArray, (i10 & 16) != 0 ? null : bool3, (i10 & 32) != 0 ? null : bool4, (i10 & 64) != 0 ? null : bool5, (i10 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0 ? null : bool6, (i10 & 256) != 0 ? null : bool7, (i10 & 512) != 0 ? null : bool8, (i10 & 1024) != 0 ? null : bool9, (i10 & CipherStorageKeystoreRsaEcb.ENCRYPTION_KEY_SIZE) != 0 ? null : bool10, (i10 & 4096) != 0 ? null : l10, dVar, aVar, hVar);
    }
}
