package com.onesignal.session.internal.outcomes.impl;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private JSONArray f25866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private JSONArray f25867b;

    /* JADX WARN: Multi-variable type inference failed */
    public l() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final JSONArray a() {
        return this.f25867b;
    }

    public final JSONArray b() {
        return this.f25866a;
    }

    public final void c(JSONArray jSONArray) {
        this.f25867b = jSONArray;
    }

    public final void d(JSONArray jSONArray) {
        this.f25866a = jSONArray;
    }

    public String toString() {
        return "OutcomeSourceBody{notificationIds=" + this.f25866a + ", inAppMessagesIds=" + this.f25867b + '}';
    }

    /* JADX WARN: Multi-variable type inference failed */
    public l(JSONArray jSONArray) {
        this(jSONArray, null, 2, 0 == true ? 1 : 0);
    }

    public l(JSONArray jSONArray, JSONArray jSONArray2) {
        this.f25866a = jSONArray;
        this.f25867b = jSONArray2;
    }

    public /* synthetic */ l(JSONArray jSONArray, JSONArray jSONArray2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new JSONArray() : jSONArray, (i10 & 2) != 0 ? new JSONArray() : jSONArray2);
    }
}
