package p059e2;

import android.os.Bundle;
import java.util.concurrent.TimeUnit;
import mc.q;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f27566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TimeUnit f27568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Boolean f27569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f27570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f27571f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f27572g;

    public enum a {
        SET,
        SET_AND_ALLOW_WHILE_IDLE,
        SET_EXACT,
        SET_EXACT_AND_ALLOW_WHILE_IDLE,
        SET_ALARM_CLOCK
    }

    public d(Bundle bundle) {
        this.f27567b = -1;
        this.f27568c = null;
        this.f27569d = Boolean.FALSE;
        a aVar = a.SET_EXACT;
        this.f27570e = aVar;
        this.f27571f = null;
        this.f27572g = null;
        this.f27566a = bundle;
        if (bundle.containsKey("repeatFrequency")) {
            int iA = q.a(this.f27566a.get("repeatFrequency"));
            this.f27572g = Long.valueOf(q.d(this.f27566a.get("timestamp")));
            if (iA == 0) {
                this.f27567b = 1;
                this.f27568c = TimeUnit.HOURS;
                this.f27571f = "HOURLY";
            } else if (iA == 1) {
                this.f27567b = 1;
                this.f27568c = TimeUnit.DAYS;
                this.f27571f = "DAILY";
            } else if (iA == 2) {
                this.f27567b = 7;
                this.f27568c = TimeUnit.DAYS;
                this.f27571f = "WEEKLY";
            }
        }
        if (!this.f27566a.containsKey("alarmManager")) {
            if (this.f27566a.containsKey("allowWhileIdle")) {
                this.f27569d = Boolean.TRUE;
                this.f27570e = a.SET_EXACT_AND_ALLOW_WHILE_IDLE;
                return;
            }
            return;
        }
        this.f27569d = Boolean.TRUE;
        Bundle bundle2 = this.f27566a.getBundle("alarmManager");
        Object obj = bundle2.get("type");
        int iA2 = obj != null ? q.a(obj) : 2;
        if (bundle2.containsKey("allowWhileIdle") && bundle2.getBoolean("allowWhileIdle")) {
            iA2 = 3;
        }
        if (iA2 == 0) {
            this.f27570e = a.SET;
            return;
        }
        if (iA2 == 1) {
            this.f27570e = a.SET_AND_ALLOW_WHILE_IDLE;
            return;
        }
        if (iA2 == 3) {
            this.f27570e = a.SET_EXACT_AND_ALLOW_WHILE_IDLE;
        } else if (iA2 != 4) {
            this.f27570e = aVar;
        } else {
            this.f27570e = a.SET_ALARM_CLOCK;
        }
    }

    public void a() {
        long j10;
        if (this.f27571f == null) {
            return;
        }
        long jLongValue = this.f27572g.longValue();
        String str = this.f27571f;
        str.getClass();
        switch (str) {
            case "WEEKLY":
                j10 = 604800000;
                break;
            case "DAILY":
                j10 = 86400000;
                break;
            case "HOURLY":
                j10 = 3600000;
                break;
            default:
                j10 = 0;
                break;
        }
        while (jLongValue < System.currentTimeMillis()) {
            jLongValue += j10;
        }
        this.f27572g = Long.valueOf(jLongValue);
    }
}
