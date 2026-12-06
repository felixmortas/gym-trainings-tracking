package p102h3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.facebook.M;
import java.util.UUID;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f29352g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Long f29353a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Long f29354b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UUID f29355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f29357e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p f29358f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(M.m()).edit();
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
            editorEdit.apply();
            p.f29362c.a();
        }

        public final n b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(M.m());
            long j10 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j11 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j10 == 0 || j11 == 0 || string == null) {
                return null;
            }
            n nVar = new n(Long.valueOf(j10), Long.valueOf(j11), null, 4, null);
            nVar.f29356d = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            nVar.l(p.f29362c.b());
            nVar.i(Long.valueOf(System.currentTimeMillis()));
            UUID uuidFromString = UUID.fromString(string);
            q.f(uuidFromString, "fromString(sessionIDStr)");
            nVar.j(uuidFromString);
            return nVar;
        }

        private a() {
        }
    }

    public n(Long l10, Long l11, UUID sessionId) {
        q.g(sessionId, "sessionId");
        this.f29353a = l10;
        this.f29354b = l11;
        this.f29355c = sessionId;
    }

    public final Long b() {
        Long l10 = this.f29357e;
        if (l10 == null) {
            return 0L;
        }
        return l10;
    }

    public final int c() {
        return this.f29356d;
    }

    public final UUID d() {
        return this.f29355c;
    }

    public final Long e() {
        return this.f29354b;
    }

    public final long f() {
        Long l10;
        if (this.f29353a == null || (l10 = this.f29354b) == null) {
            return 0L;
        }
        if (l10 != null) {
            return l10.longValue() - this.f29353a.longValue();
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final p g() {
        return this.f29358f;
    }

    public final void h() {
        this.f29356d++;
    }

    public final void i(Long l10) {
        this.f29357e = l10;
    }

    public final void j(UUID uuid) {
        q.g(uuid, "<set-?>");
        this.f29355c = uuid;
    }

    public final void k(Long l10) {
        this.f29354b = l10;
    }

    public final void l(p pVar) {
        this.f29358f = pVar;
    }

    public final void m() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(M.m()).edit();
        Long l10 = this.f29353a;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l10 != null ? l10.longValue() : 0L);
        Long l11 = this.f29354b;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l11 != null ? l11.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.f29356d);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.f29355c.toString());
        editorEdit.apply();
        p pVar = this.f29358f;
        if (pVar == null || pVar == null) {
            return;
        }
        pVar.a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ n(Long l10, Long l11, UUID uuid, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 4) != 0) {
            uuid = UUID.randomUUID();
            q.f(uuid, "randomUUID()");
        }
        this(l10, l11, uuid);
    }
}
