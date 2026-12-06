package com.onesignal.notifications.internal.open.impl;

import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONArray f25433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONObject f25434b;

    public a(JSONArray dataArray, JSONObject jsonData) {
        q.g(dataArray, "dataArray");
        q.g(jsonData, "jsonData");
        this.f25433a = dataArray;
        this.f25434b = jsonData;
    }

    public final JSONArray a() {
        return this.f25433a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return q.b(this.f25433a, aVar.f25433a) && q.b(this.f25434b, aVar.f25434b);
    }

    public int hashCode() {
        return (this.f25433a.hashCode() * 31) + this.f25434b.hashCode();
    }

    public String toString() {
        return "NotificationIntentExtras(dataArray=" + this.f25433a + ", jsonData=" + this.f25434b + ')';
    }
}
