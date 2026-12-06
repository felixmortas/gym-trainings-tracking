package com.onesignal.session.internal.outcomes.impl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f25768g = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R8.d f25769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final JSONArray f25770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f25771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f25772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f25773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f25774f;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:12:0x0048  */
        /* JADX WARN: Code duplicated, block: B:14:0x004e  */
        /* JADX WARN: Code duplicated, block: B:16:0x005b  */
        /* JADX WARN: Code duplicated, block: B:18:0x006f  */
        /* JADX WARN: Code duplicated, block: B:19:0x007d  */
        public final e a(f outcomeEventParams) {
            JSONArray jSONArrayB;
            l lVarB;
            JSONArray jSONArrayB2;
            q.g(outcomeEventParams, "outcomeEventParams");
            R8.d dVar = R8.d.UNATTRIBUTED;
            if (outcomeEventParams.b() != null) {
                k kVarB = outcomeEventParams.b();
                if (kVarB.a() != null) {
                    l lVarA = kVarB.a();
                    q.d(lVarA);
                    if (lVarA.b() != null) {
                        l lVarA2 = kVarB.a();
                        q.d(lVarA2);
                        JSONArray jSONArrayB3 = lVarA2.b();
                        q.d(jSONArrayB3);
                        if (jSONArrayB3.length() > 0) {
                            dVar = R8.d.DIRECT;
                            l lVarA3 = kVarB.a();
                            q.d(lVarA3);
                            jSONArrayB = lVarA3.b();
                        } else if (kVarB.b() != null) {
                            lVarB = kVarB.b();
                            q.d(lVarB);
                            if (lVarB.b() != null) {
                                l lVarB2 = kVarB.b();
                                q.d(lVarB2);
                                jSONArrayB2 = lVarB2.b();
                                q.d(jSONArrayB2);
                                if (jSONArrayB2.length() > 0) {
                                    dVar = R8.d.INDIRECT;
                                    l lVarB3 = kVarB.b();
                                    q.d(lVarB3);
                                    jSONArrayB = lVarB3.b();
                                } else {
                                    jSONArrayB = null;
                                }
                            } else {
                                jSONArrayB = null;
                            }
                        } else {
                            jSONArrayB = null;
                        }
                    } else if (kVarB.b() != null) {
                        lVarB = kVarB.b();
                        q.d(lVarB);
                        if (lVarB.b() != null) {
                            l lVarB4 = kVarB.b();
                            q.d(lVarB4);
                            jSONArrayB2 = lVarB4.b();
                            q.d(jSONArrayB2);
                            if (jSONArrayB2.length() > 0) {
                                dVar = R8.d.INDIRECT;
                                l lVarB5 = kVarB.b();
                                q.d(lVarB5);
                                jSONArrayB = lVarB5.b();
                            } else {
                                jSONArrayB = null;
                            }
                        } else {
                            jSONArrayB = null;
                        }
                    } else {
                        jSONArrayB = null;
                    }
                } else if (kVarB.b() != null) {
                    lVarB = kVarB.b();
                    q.d(lVarB);
                    if (lVarB.b() != null) {
                        l lVarB6 = kVarB.b();
                        q.d(lVarB6);
                        jSONArrayB2 = lVarB6.b();
                        q.d(jSONArrayB2);
                        if (jSONArrayB2.length() > 0) {
                            dVar = R8.d.INDIRECT;
                            l lVarB7 = kVarB.b();
                            q.d(lVarB7);
                            jSONArrayB = lVarB7.b();
                        } else {
                            jSONArrayB = null;
                        }
                    } else {
                        jSONArrayB = null;
                    }
                } else {
                    jSONArrayB = null;
                }
            } else {
                jSONArrayB = null;
            }
            return new e(dVar, jSONArrayB, outcomeEventParams.a(), outcomeEventParams.d(), outcomeEventParams.c(), outcomeEventParams.e());
        }

        private a() {
        }
    }

    public e(R8.d session, JSONArray jSONArray, String name, long j10, long j11, float f10) {
        q.g(session, "session");
        q.g(name, "name");
        this.f25769a = session;
        this.f25770b = jSONArray;
        this.f25771c = name;
        this.f25772d = j10;
        this.f25773e = j11;
        this.f25774f = f10;
    }

    public String a() {
        return this.f25771c;
    }

    public JSONArray b() {
        return this.f25770b;
    }

    public R8.d c() {
        return this.f25769a;
    }

    public long d() {
        return this.f25773e;
    }

    public long e() {
        return this.f25772d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && q.b(e.class, obj.getClass())) {
            e eVar = (e) obj;
            if (c() == eVar.c() && q.b(b(), eVar.b()) && q.b(a(), eVar.a()) && e() == eVar.e() && d() == eVar.d() && f() == eVar.f()) {
                return true;
            }
        }
        return false;
    }

    public float f() {
        return this.f25774f;
    }

    public int hashCode() {
        Object[] objArr = {c(), b(), a(), Long.valueOf(e()), Long.valueOf(d()), Float.valueOf(f())};
        int iHashCode = 1;
        for (int i10 = 0; i10 < 6; i10++) {
            Object obj = objArr[i10];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        return "OutcomeEvent{session=" + c() + ", notificationIds=" + b() + ", name='" + a() + "', timestamp=" + e() + ", sessionTime=" + d() + ", weight=" + f() + '}';
    }
}
