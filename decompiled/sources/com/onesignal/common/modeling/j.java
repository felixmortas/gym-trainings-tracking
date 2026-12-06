package com.onesignal.common.modeling;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j extends i {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Function0 f23714f;

    public /* synthetic */ j(Function0 function0, String str, W7.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : aVar);
    }

    @Override // com.onesignal.common.modeling.b
    public g C(JSONObject jSONObject) {
        g gVar = (g) this.f23714f.invoke();
        if (jSONObject != null) {
            gVar.m0(jSONObject);
        }
        return gVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Function0 _create, String str, W7.a aVar) {
        super(str, aVar);
        q.g(_create, "_create");
        this.f23714f = _create;
        s();
    }
}
