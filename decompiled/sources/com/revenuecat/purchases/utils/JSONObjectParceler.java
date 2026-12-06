package com.revenuecat.purchases.utils;

import android.os.Parcel;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONObjectParceler implements p055dc.a {
    public static final JSONObjectParceler INSTANCE = new JSONObjectParceler();

    private JSONObjectParceler() {
    }

    public JSONObject create(Parcel parcel) {
        q.g(parcel, "parcel");
        return new JSONObject(parcel.readString());
    }

    public JSONObject[] newArray(int i10) {
        return (JSONObject[]) p055dc.a.C0522a.a(this, i10);
    }

    public void write(JSONObject jSONObject, Parcel parcel, int i10) {
        q.g(jSONObject, "<this>");
        q.g(parcel, "parcel");
        parcel.writeString(jSONObject.toString());
    }
}
