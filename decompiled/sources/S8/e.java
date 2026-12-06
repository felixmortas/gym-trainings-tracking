package S8;

import kotlin.jvm.internal.q;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W7.a f7256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.core.internal.config.b f7257b;

    public e(W7.a preferences, com.onesignal.core.internal.config.b _configModelStore) {
        q.g(preferences, "preferences");
        q.g(_configModelStore, "_configModelStore");
        this.f7256a = preferences;
        this.f7257b = _configModelStore;
    }

    public void a(R8.d influenceType) {
        q.g(influenceType, "influenceType");
        this.f7256a.f("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", influenceType.toString());
    }

    public void b(R8.d influenceType) {
        q.g(influenceType, "influenceType");
        this.f7256a.f("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_SESSION", influenceType.toString());
    }

    public void c(String str) {
        this.f7256a.f("OneSignal", "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", str);
    }

    public String d() {
        return this.f7256a.c("OneSignal", "PREFS_OS_LAST_ATTRIBUTED_NOTIFICATION_OPEN", null);
    }

    public R8.d e() {
        return R8.d.Companion.a(this.f7256a.c("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_IAM_INFLUENCE", R8.d.UNATTRIBUTED.toString()));
    }

    public int f() {
        return ((com.onesignal.core.internal.config.a) this.f7257b.a()).getInfluenceParams().getIndirectIAMAttributionWindow();
    }

    public int g() {
        return ((com.onesignal.core.internal.config.a) this.f7257b.a()).getInfluenceParams().getIamLimit();
    }

    public JSONArray h() {
        String strC = this.f7256a.c("OneSignal", "PREFS_OS_LAST_IAMS_RECEIVED", "[]");
        return strC != null ? new JSONArray(strC) : new JSONArray();
    }

    public JSONArray i() {
        String strC = this.f7256a.c("OneSignal", "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED", "[]");
        return strC != null ? new JSONArray(strC) : new JSONArray();
    }

    public R8.d j() {
        return R8.d.Companion.a(this.f7256a.c("OneSignal", "PREFS_OS_OUTCOMES_CURRENT_SESSION", R8.d.UNATTRIBUTED.toString()));
    }

    public int k() {
        return ((com.onesignal.core.internal.config.a) this.f7257b.a()).getInfluenceParams().getIndirectNotificationAttributionWindow();
    }

    public int l() {
        return ((com.onesignal.core.internal.config.a) this.f7257b.a()).getInfluenceParams().getNotificationLimit();
    }

    public boolean m() {
        return ((com.onesignal.core.internal.config.a) this.f7257b.a()).getInfluenceParams().isDirectEnabled();
    }

    public boolean n() {
        return ((com.onesignal.core.internal.config.a) this.f7257b.a()).getInfluenceParams().isIndirectEnabled();
    }

    public boolean o() {
        return ((com.onesignal.core.internal.config.a) this.f7257b.a()).getInfluenceParams().isUnattributedEnabled();
    }

    public void p(JSONArray iams) {
        q.g(iams, "iams");
        this.f7256a.f("OneSignal", "PREFS_OS_LAST_IAMS_RECEIVED", iams.toString());
    }

    public void q(JSONArray notifications) {
        q.g(notifications, "notifications");
        this.f7256a.f("OneSignal", "PREFS_OS_LAST_NOTIFICATIONS_RECEIVED", notifications.toString());
    }
}
