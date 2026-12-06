package com.onesignal.inAppMessages.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f24538g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X7.a f24539a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f24540b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24541c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f24542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f24543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f24544f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public h(X7.a _time) {
        q.g(_time, "_time");
        this.f24539a = _time;
        this.f24540b = -1L;
        this.f24542d = 1;
    }

    public final int a() {
        return this.f24541c;
    }

    public final long b() {
        return this.f24540b;
    }

    public final void c() {
        this.f24541c++;
    }

    public final boolean d() {
        if (this.f24540b < 0) {
            return true;
        }
        long currentTimeMillis = this.f24539a.getCurrentTimeMillis() / ((long) 1000);
        long j10 = currentTimeMillis - this.f24540b;
        com.onesignal.debug.internal.logging.a.d("OSInAppMessage lastDisplayTime: " + this.f24540b + " currentTimeInSeconds: " + currentTimeMillis + " diffInSeconds: " + j10 + " displayDelay: " + this.f24543e, null, 2, null);
        return j10 >= this.f24543e;
    }

    public final boolean e() {
        return this.f24544f;
    }

    public final void f(h displayStats) {
        q.g(displayStats, "displayStats");
        this.f24540b = displayStats.f24540b;
        this.f24541c = displayStats.f24541c;
    }

    public final void g(long j10) {
        this.f24540b = j10;
    }

    public final boolean h() {
        boolean z10 = this.f24541c < this.f24542d;
        com.onesignal.debug.internal.logging.a.d("OSInAppMessage shouldDisplayAgain: " + z10, null, 2, null);
        return z10;
    }

    public String toString() {
        return "OSInAppMessageDisplayStats{lastDisplayTime=" + this.f24540b + ", displayQuantity=" + this.f24541c + ", displayLimit=" + this.f24542d + ", displayDelay=" + this.f24543e + '}';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(int i10, long j10, X7.a time) {
        this(time);
        q.g(time, "time");
        this.f24541c = i10;
        this.f24540b = j10;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public h(JSONObject json, X7.a time) throws JSONException {
        this(time);
        q.g(json, "json");
        q.g(time, "time");
        this.f24544f = true;
        Object obj = json.get("limit");
        Object obj2 = json.get("delay");
        if (obj instanceof Integer) {
            this.f24542d = ((Number) obj).intValue();
        }
        if (obj2 instanceof Long) {
            this.f24543e = ((Number) obj2).longValue();
        } else if (obj2 instanceof Integer) {
            this.f24543e = ((Number) obj2).intValue();
        }
    }
}
