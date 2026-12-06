package com.revenuecat.purchases.subscriberattributes;

import Qb.j;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.r;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.q;
import p293vb.w;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class SubscriberAttributesFactoriesKt {

    /* JADX INFO: renamed from: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesFactoriesKt$buildSubscriberAttributesMap$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        final /* synthetic */ JSONObject $this_buildSubscriberAttributesMap;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(JSONObject jSONObject) {
            super(1);
            this.$this_buildSubscriberAttributesMap = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function1
        public final q invoke(String str) throws JSONException {
            Object obj = this.$this_buildSubscriberAttributesMap.get(str);
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            return w.a(str, new SubscriberAttribute((JSONObject) obj));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.subscriberattributes.SubscriberAttributesFactoriesKt$buildSubscriberAttributesMapPerUser$1, reason: invalid class name and case insensitive filesystem */
    static final class C19371 extends r implements Function1 {
        final /* synthetic */ JSONObject $attributesJSONObject;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C19371(JSONObject jSONObject) {
            super(1);
            this.$attributesJSONObject = jSONObject;
        }

        @Override // kotlin.jvm.functions.Function1
        public final q invoke(String str) throws JSONException {
            Object obj = this.$attributesJSONObject.get(str);
            kotlin.jvm.internal.q.e(obj, "null cannot be cast to non-null type org.json.JSONObject");
            return w.a(str, SubscriberAttributesFactoriesKt.buildSubscriberAttributesMap((JSONObject) obj));
        }
    }

    public static final Map<String, SubscriberAttribute> buildLegacySubscriberAttributes(JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        JSONObject attributesJSONObject = jSONObject.getJSONObject("attributes");
        kotlin.jvm.internal.q.f(attributesJSONObject, "attributesJSONObject");
        return buildSubscriberAttributesMap(attributesJSONObject);
    }

    public static final Map<String, SubscriberAttribute> buildSubscriberAttributesMap(JSONObject jSONObject) {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        Iterator<String> itKeys = jSONObject.keys();
        kotlin.jvm.internal.q.f(itKeys, "this.keys()");
        return L.t(j.r(j.c(itKeys), new AnonymousClass1(jSONObject)));
    }

    public static final Map<String, Map<String, SubscriberAttribute>> buildSubscriberAttributesMapPerUser(JSONObject jSONObject) throws JSONException {
        kotlin.jvm.internal.q.g(jSONObject, "<this>");
        JSONObject jSONObject2 = jSONObject.getJSONObject("attributes");
        Iterator<String> itKeys = jSONObject2.keys();
        kotlin.jvm.internal.q.f(itKeys, "attributesJSONObject.keys()");
        return L.t(j.r(j.c(itKeys), new C19371(jSONObject2)));
    }
}
