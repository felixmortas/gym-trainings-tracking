package D8;

import android.net.Uri;
import java.security.SecureRandom;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONObject f1603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.notifications.internal.c f1604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1605c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f1606d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Long f1607e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CharSequence f1608f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f1609g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Uri f1610h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Integer f1611i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f1612j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Uri f1613k;

    public d(com.onesignal.notifications.internal.c inNotification, JSONObject jsonPayload) {
        q.g(inNotification, "inNotification");
        q.g(jsonPayload, "jsonPayload");
        this.f1603a = jsonPayload;
        this.f1604b = m(inNotification);
    }

    private final com.onesignal.notifications.internal.c m(com.onesignal.notifications.internal.c cVar) {
        if (cVar != null && !cVar.C()) {
            cVar.H(new SecureRandom().nextInt());
        }
        return cVar;
    }

    public final int a() {
        com.onesignal.notifications.internal.c cVar = this.f1604b;
        q.d(cVar);
        return cVar.f();
    }

    public final String b() {
        String strJ = e.f1614a.j(this.f1603a);
        return strJ == null ? "" : strJ;
    }

    public final CharSequence c() {
        CharSequence charSequence = this.f1608f;
        if (charSequence != null) {
            return charSequence;
        }
        com.onesignal.notifications.internal.c cVar = this.f1604b;
        q.d(cVar);
        return cVar.v();
    }

    public final JSONObject d() {
        return this.f1603a;
    }

    public final com.onesignal.notifications.internal.c e() {
        return this.f1604b;
    }

    public final Integer f() {
        return this.f1611i;
    }

    public final Uri g() {
        return this.f1610h;
    }

    public final Long h() {
        return this.f1607e;
    }

    public final CharSequence i() {
        CharSequence charSequence = this.f1609g;
        if (charSequence != null) {
            return charSequence;
        }
        com.onesignal.notifications.internal.c cVar = this.f1604b;
        q.d(cVar);
        return cVar.getTitle();
    }

    public final boolean j() {
        com.onesignal.notifications.internal.c cVar = this.f1604b;
        q.d(cVar);
        cVar.z();
        return false;
    }

    public final boolean k() {
        return this.f1606d;
    }

    public final boolean l() {
        return this.f1605c;
    }

    public final void n(boolean z10) {
        this.f1606d = z10;
    }

    public final void o(Integer num) {
        this.f1612j = num;
    }

    public final void p(Uri uri) {
        this.f1613k = uri;
    }

    public final void q(CharSequence charSequence) {
        this.f1608f = charSequence;
    }

    public final void r(Integer num) {
        this.f1611i = num;
    }

    public final void s(Uri uri) {
        this.f1610h = uri;
    }

    public final void t(CharSequence charSequence) {
        this.f1609g = charSequence;
    }

    public String toString() {
        return "NotificationGenerationJob{jsonPayload=" + this.f1603a + ", isRestoring=" + this.f1605c + ", isNotificationToDisplay=" + this.f1606d + ", shownTimeStamp=" + this.f1607e + ", overriddenBodyFromExtender=" + ((Object) this.f1608f) + ", overriddenTitleFromExtender=" + ((Object) this.f1609g) + ", overriddenSound=" + this.f1610h + ", overriddenFlags=" + this.f1611i + ", orgFlags=" + this.f1612j + ", orgSound=" + this.f1613k + ", notification=" + this.f1604b + '}';
    }

    public final void u(boolean z10) {
        this.f1605c = z10;
    }

    public final void v(Long l10) {
        this.f1607e = l10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public d(JSONObject jsonPayload, X7.a time) {
        this(new com.onesignal.notifications.internal.c(jsonPayload, time), jsonPayload);
        q.g(jsonPayload, "jsonPayload");
        q.g(time, "time");
    }
}
