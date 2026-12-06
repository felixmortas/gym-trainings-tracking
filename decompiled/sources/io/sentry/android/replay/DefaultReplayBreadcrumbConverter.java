package io.sentry.android.replay;

import Rb.h;
import Rb.j;
import Rb.m;
import androidx.compose.runtime.internal.StabilityInferred;
import com.facebook.hermes.intl.Constants;
import com.facebook.react.uimanager.ViewProps;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.ReplayBreadcrumbConverter;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryLogEvent;
import io.sentry.SentryOptions;
import io.sentry.SpanDataConvention;
import io.sentry.TypeCheckHint;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import io.sentry.protocol.Response;
import io.sentry.protocol.SentryThread;
import io.sentry.rrweb.RRWebBreadcrumbEvent;
import io.sentry.rrweb.RRWebEvent;
import io.sentry.rrweb.RRWebSpanEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import io.sentry.util.network.NetworkBody;
import io.sentry.util.network.NetworkRequestData;
import io.sentry.util.network.ReplayNetworkRequestOrResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.k;
import p293vb.n;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred(parameters = 0)
public class DefaultReplayBreadcrumbConverter implements ReplayBreadcrumbConverter {
    private static final int MAX_HTTP_NETWORK_DETAILS = 32;
    private static final HashSet<String> supportedNetworkData;
    private final Map<Breadcrumb, NetworkRequestData> httpNetworkDetails;
    private String lastConnectivityState;
    private SentryOptions options;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy snakecasePattern$delegate = k.b(n.NONE, DefaultReplayBreadcrumbConverter$Companion$snakecasePattern$2.INSTANCE);

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final j getSnakecasePattern() {
            return (j) DefaultReplayBreadcrumbConverter.snakecasePattern$delegate.getValue();
        }

        private Companion() {
        }
    }

    private final class ReplayBeforeBreadcrumbCallback implements SentryOptions.BeforeBreadcrumbCallback {
        private final SentryOptions.BeforeBreadcrumbCallback delegate;

        public ReplayBeforeBreadcrumbCallback(SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback) {
            this.delegate = beforeBreadcrumbCallback;
        }

        private final NetworkRequestData extractNetworkRequestDataFromHint(Breadcrumb breadcrumb, Hint hint) {
            if (!q.b(breadcrumb.getType(), "http") && !q.b(breadcrumb.getCategory(), "http")) {
                return null;
            }
            Object obj = hint.get(TypeCheckHint.SENTRY_REPLAY_NETWORK_DETAILS);
            if (obj instanceof NetworkRequestData) {
                return (NetworkRequestData) obj;
            }
            return null;
        }

        @Override // io.sentry.SentryOptions.BeforeBreadcrumbCallback
        public Breadcrumb execute(Breadcrumb breadcrumb, Hint hint) {
            q.g(breadcrumb, "breadcrumb");
            q.g(hint, "hint");
            SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback = this.delegate;
            if (beforeBreadcrumbCallback != null) {
                breadcrumb = beforeBreadcrumbCallback.execute(breadcrumb, hint);
            }
            if (breadcrumb != null) {
                DefaultReplayBreadcrumbConverter defaultReplayBreadcrumbConverter = DefaultReplayBreadcrumbConverter.this;
                NetworkRequestData networkRequestDataExtractNetworkRequestDataFromHint = extractNetworkRequestDataFromHint(breadcrumb, hint);
                if (networkRequestDataExtractNetworkRequestDataFromHint != null) {
                    Map map = defaultReplayBreadcrumbConverter.httpNetworkDetails;
                    q.f(map, "access$getHttpNetworkDetails$p(...)");
                    map.put(breadcrumb, networkRequestDataExtractNetworkRequestDataFromHint);
                }
            }
            return breadcrumb;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$snakeToCamelCase$1, reason: invalid class name */
    static final class AnonymousClass1 extends r implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final CharSequence invoke(h it) {
            q.g(it, "it");
            String upperCase = String.valueOf(m.Y0(it.getValue())).toUpperCase(Locale.ROOT);
            q.f(upperCase, "toUpperCase(...)");
            return upperCase;
        }
    }

    static {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add(Response.JsonKeys.STATUS_CODE);
        hashSet.add(Request.JsonKeys.METHOD);
        hashSet.add("response_content_length");
        hashSet.add("request_content_length");
        hashSet.add(SpanDataConvention.HTTP_RESPONSE_CONTENT_LENGTH_KEY);
        hashSet.add("http.request_content_length");
        supportedNetworkData = hashSet;
    }

    public DefaultReplayBreadcrumbConverter() {
        this.httpNetworkDetails = Collections.synchronizedMap(new LinkedHashMap<Breadcrumb, NetworkRequestData>() { // from class: io.sentry.android.replay.DefaultReplayBreadcrumbConverter$httpNetworkDetails$1
            public /* bridge */ boolean containsKey(Breadcrumb breadcrumb) {
                return super.containsKey((Object) breadcrumb);
            }

            public /* bridge */ boolean containsValue(NetworkRequestData networkRequestData) {
                return super.containsValue((Object) networkRequestData);
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Map.Entry<Breadcrumb, NetworkRequestData>> entrySet() {
                return getEntries();
            }

            public /* bridge */ NetworkRequestData get(Breadcrumb breadcrumb) {
                return (NetworkRequestData) super.get((Object) breadcrumb);
            }

            public /* bridge */ Set<Map.Entry<Breadcrumb, NetworkRequestData>> getEntries() {
                return super.entrySet();
            }

            public /* bridge */ Set<Breadcrumb> getKeys() {
                return super.keySet();
            }

            public /* bridge */ NetworkRequestData getOrDefault(Breadcrumb breadcrumb, NetworkRequestData networkRequestData) {
                return (NetworkRequestData) super.getOrDefault((Object) breadcrumb, networkRequestData);
            }

            public /* bridge */ int getSize() {
                return super.size();
            }

            public /* bridge */ Collection<NetworkRequestData> getValues() {
                return super.values();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Set<Breadcrumb> keySet() {
                return getKeys();
            }

            public /* bridge */ NetworkRequestData remove(Breadcrumb breadcrumb) {
                return (NetworkRequestData) super.remove((Object) breadcrumb);
            }

            @Override // java.util.LinkedHashMap
            protected boolean removeEldestEntry(Map.Entry<Breadcrumb, NetworkRequestData> entry) {
                return size() > 32;
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ int size() {
                return getSize();
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ Collection<NetworkRequestData> values() {
                return getValues();
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsKey(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return containsKey((Breadcrumb) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ boolean containsValue(Object obj) {
                if (obj instanceof NetworkRequestData) {
                    return containsValue((NetworkRequestData) obj);
                }
                return false;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ NetworkRequestData get(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return get((Breadcrumb) obj);
                }
                return null;
            }

            public final /* bridge */ NetworkRequestData getOrDefault(Object obj, NetworkRequestData networkRequestData) {
                return !(obj instanceof Breadcrumb) ? networkRequestData : getOrDefault((Breadcrumb) obj, networkRequestData);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ NetworkRequestData remove(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return remove((Breadcrumb) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object get(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return get((Breadcrumb) obj);
                }
                return null;
            }

            @Override // java.util.LinkedHashMap, java.util.HashMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
                return !(obj instanceof Breadcrumb) ? obj2 : getOrDefault((Breadcrumb) obj, (NetworkRequestData) obj2);
            }

            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public final /* bridge */ /* synthetic */ Object remove(Object obj) {
                if (obj instanceof Breadcrumb) {
                    return remove((Breadcrumb) obj);
                }
                return null;
            }

            public /* bridge */ boolean remove(Breadcrumb breadcrumb, NetworkRequestData networkRequestData) {
                return super.remove((Object) breadcrumb, (Object) networkRequestData);
            }

            @Override // java.util.HashMap, java.util.Map
            public final /* bridge */ boolean remove(Object obj, Object obj2) {
                if ((obj instanceof Breadcrumb) && (obj2 instanceof NetworkRequestData)) {
                    return remove((Breadcrumb) obj, (NetworkRequestData) obj2);
                }
                return false;
            }
        });
    }

    private final boolean isValidForRRWebSpan(Breadcrumb breadcrumb) {
        Object obj = breadcrumb.getData().get("url");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null || str.length() == 0) {
            return false;
        }
        Map<String, Object> data = breadcrumb.getData();
        q.f(data, "getData(...)");
        if (!data.containsKey(SpanDataConvention.HTTP_START_TIMESTAMP)) {
            return false;
        }
        Map<String, Object> data2 = breadcrumb.getData();
        q.f(data2, "getData(...)");
        return data2.containsKey(SpanDataConvention.HTTP_END_TIMESTAMP);
    }

    private final String snakeToCamelCase(String str) {
        return Companion.getSnakecasePattern().f(str, AnonymousClass1.INSTANCE);
    }

    private final RRWebSpanEvent toRRWebSpanEvent(Breadcrumb breadcrumb) {
        double dLongValue;
        double dLongValue2;
        Object obj = breadcrumb.getData().get(SpanDataConvention.HTTP_START_TIMESTAMP);
        Object obj2 = breadcrumb.getData().get(SpanDataConvention.HTTP_END_TIMESTAMP);
        RRWebSpanEvent rRWebSpanEvent = new RRWebSpanEvent();
        rRWebSpanEvent.setTimestamp(breadcrumb.getTimestamp().getTime());
        rRWebSpanEvent.setOp("resource.http");
        Object obj3 = breadcrumb.getData().get("url");
        q.e(obj3, "null cannot be cast to non-null type kotlin.String");
        rRWebSpanEvent.setDescription((String) obj3);
        if (obj instanceof Double) {
            dLongValue = ((Number) obj).doubleValue();
        } else {
            q.e(obj, "null cannot be cast to non-null type kotlin.Long");
            dLongValue = ((Long) obj).longValue();
        }
        rRWebSpanEvent.setStartTimestamp(dLongValue / 1000.0d);
        if (obj2 instanceof Double) {
            dLongValue2 = ((Number) obj2).doubleValue();
        } else {
            q.e(obj2, "null cannot be cast to non-null type kotlin.Long");
            dLongValue2 = ((Long) obj2).longValue();
        }
        rRWebSpanEvent.setEndTimestamp(dLongValue2 / 1000.0d);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        NetworkRequestData networkRequestDataRemove = this.httpNetworkDetails.remove(breadcrumb);
        if (networkRequestDataRemove != null) {
            String method = networkRequestDataRemove.getMethod();
            if (method != null) {
                linkedHashMap.put(Request.JsonKeys.METHOD, method);
            }
            Integer statusCode = networkRequestDataRemove.getStatusCode();
            if (statusCode != null) {
                linkedHashMap.put("statusCode", statusCode);
            }
            Long requestBodySize = networkRequestDataRemove.getRequestBodySize();
            if (requestBodySize != null) {
                linkedHashMap.put("requestBodySize", requestBodySize);
            }
            Long responseBodySize = networkRequestDataRemove.getResponseBodySize();
            if (responseBodySize != null) {
                linkedHashMap.put("responseBodySize", responseBodySize);
            }
            ReplayNetworkRequestOrResponse request = networkRequestDataRemove.getRequest();
            if (request != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Long size = request.getSize();
                if (size != null) {
                    linkedHashMap2.put(RRWebVideoEvent.JsonKeys.SIZE, size);
                }
                NetworkBody body = request.getBody();
                if (body != null) {
                    linkedHashMap2.put(SentryLogEvent.JsonKeys.BODY, body.getBody());
                    List<NetworkBody.NetworkBodyWarning> warnings = body.getWarnings();
                    if (warnings != null) {
                        q.d(warnings);
                        ArrayList arrayList = new ArrayList(AbstractC2399p.u(warnings, 10));
                        Iterator<T> it = warnings.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((NetworkBody.NetworkBodyWarning) it.next()).getValue());
                        }
                        linkedHashMap2.put("warnings", arrayList);
                    }
                }
                Map<String, String> headers = request.getHeaders();
                q.f(headers, "getHeaders(...)");
                if (!headers.isEmpty()) {
                    linkedHashMap2.put("headers", request.getHeaders());
                }
                if (!linkedHashMap2.isEmpty()) {
                    linkedHashMap.put(SentryBaseEvent.JsonKeys.REQUEST, linkedHashMap2);
                }
            }
            ReplayNetworkRequestOrResponse response = networkRequestDataRemove.getResponse();
            if (response != null) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                Long size2 = response.getSize();
                if (size2 != null) {
                    linkedHashMap3.put(RRWebVideoEvent.JsonKeys.SIZE, size2);
                }
                NetworkBody body2 = response.getBody();
                if (body2 != null) {
                    linkedHashMap3.put(SentryLogEvent.JsonKeys.BODY, body2.getBody());
                    List<NetworkBody.NetworkBodyWarning> warnings2 = body2.getWarnings();
                    if (warnings2 != null) {
                        q.d(warnings2);
                        ArrayList arrayList2 = new ArrayList(AbstractC2399p.u(warnings2, 10));
                        Iterator<T> it2 = warnings2.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(((NetworkBody.NetworkBodyWarning) it2.next()).getValue());
                        }
                        linkedHashMap3.put("warnings", arrayList2);
                    }
                }
                Map<String, String> headers2 = response.getHeaders();
                q.f(headers2, "getHeaders(...)");
                if (!headers2.isEmpty()) {
                    linkedHashMap3.put("headers", response.getHeaders());
                }
                if (!linkedHashMap3.isEmpty()) {
                    linkedHashMap.put(Response.TYPE, linkedHashMap3);
                }
            }
        }
        Map<String, Object> data = breadcrumb.getData();
        q.f(data, "getData(...)");
        for (Map.Entry<String, Object> entry : data.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (supportedNetworkData.contains(key)) {
                q.d(key);
                linkedHashMap.put(snakeToCamelCase(m.K0(m.E(key, "content_length", "body_size", false, 4, null), ".", null, 2, null)), value);
            }
        }
        rRWebSpanEvent.setData(linkedHashMap);
        return rRWebSpanEvent;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    @Override // io.sentry.ReplayBreadcrumbConverter
    public RRWebEvent convert(Breadcrumb breadcrumb) {
        String message;
        SentryLevel level;
        Object obj;
        String strM0;
        q.g(breadcrumb, "breadcrumb");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (q.b(breadcrumb.getCategory(), "http")) {
            if (isValidForRRWebSpan(breadcrumb)) {
                return toRRWebSpanEvent(breadcrumb);
            }
            return null;
        }
        String category = "navigation";
        if (q.b(breadcrumb.getType(), "navigation") && q.b(breadcrumb.getCategory(), "app.lifecycle")) {
            category = "app." + breadcrumb.getData().get(SentryThread.JsonKeys.STATE);
        } else if (q.b(breadcrumb.getType(), "navigation") && q.b(breadcrumb.getCategory(), "device.orientation")) {
            category = breadcrumb.getCategory();
            q.d(category);
            Object obj2 = breadcrumb.getData().get(ViewProps.POSITION);
            if (!q.b(obj2, "landscape") && !q.b(obj2, "portrait")) {
                return null;
            }
            linkedHashMap.put(ViewProps.POSITION, obj2);
        } else {
            if (!q.b(breadcrumb.getType(), "navigation")) {
                if (q.b(breadcrumb.getCategory(), "ui.click")) {
                    Object obj3 = breadcrumb.getData().get("view.id");
                    if (obj3 == null && (obj3 = breadcrumb.getData().get("view.tag")) == null) {
                        obj3 = breadcrumb.getData().get("view.class");
                    }
                    message = obj3 instanceof String ? (String) obj3 : null;
                    if (message == null) {
                        return null;
                    }
                    Map<String, Object> data = breadcrumb.getData();
                    q.f(data, "getData(...)");
                    linkedHashMap.putAll(data);
                    category = "ui.tap";
                    level = null;
                } else if (q.b(breadcrumb.getType(), "system") && q.b(breadcrumb.getCategory(), "network.event")) {
                    if (!q.b(breadcrumb.getData().get("action"), "NETWORK_LOST")) {
                        Map<String, Object> data2 = breadcrumb.getData();
                        q.f(data2, "getData(...)");
                        if (data2.containsKey("network_type")) {
                            Object obj4 = breadcrumb.getData().get("network_type");
                            String str = obj4 instanceof String ? (String) obj4 : null;
                            obj = (str == null || str.length() == 0) ? "offline" : breadcrumb.getData().get("network_type");
                        }
                        return null;
                    }
                    linkedHashMap.put(SentryThread.JsonKeys.STATE, obj);
                    if (q.b(this.lastConnectivityState, linkedHashMap.get(SentryThread.JsonKeys.STATE))) {
                        return null;
                    }
                    Object obj5 = linkedHashMap.get(SentryThread.JsonKeys.STATE);
                    this.lastConnectivityState = obj5 instanceof String ? (String) obj5 : null;
                    category = "device.connectivity";
                } else if (q.b(breadcrumb.getData().get("action"), "BATTERY_CHANGED")) {
                    Map<String, Object> data3 = breadcrumb.getData();
                    q.f(data3, "getData(...)");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : data3.entrySet()) {
                        String key = entry.getKey();
                        if (q.b(key, "level") || q.b(key, Device.JsonKeys.CHARGING)) {
                            linkedHashMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                    linkedHashMap.putAll(linkedHashMap2);
                    category = "device.battery";
                } else {
                    category = breadcrumb.getCategory();
                    message = breadcrumb.getMessage();
                    level = breadcrumb.getLevel();
                    Map<String, Object> data4 = breadcrumb.getData();
                    q.f(data4, "getData(...)");
                    linkedHashMap.putAll(data4);
                }
                if (category == null && category.length() != 0) {
                    RRWebBreadcrumbEvent rRWebBreadcrumbEvent = new RRWebBreadcrumbEvent();
                    rRWebBreadcrumbEvent.setTimestamp(breadcrumb.getTimestamp().getTime());
                    rRWebBreadcrumbEvent.setBreadcrumbTimestamp(breadcrumb.getTimestamp().getTime() / 1000.0d);
                    rRWebBreadcrumbEvent.setBreadcrumbType(Constants.COLLATION_DEFAULT);
                    rRWebBreadcrumbEvent.setCategory(category);
                    rRWebBreadcrumbEvent.setMessage(message);
                    rRWebBreadcrumbEvent.setLevel(level);
                    rRWebBreadcrumbEvent.setData(linkedHashMap);
                    return rRWebBreadcrumbEvent;
                }
            }
            if (q.b(breadcrumb.getData().get(SentryThread.JsonKeys.STATE), "resumed")) {
                Object obj6 = breadcrumb.getData().get("screen");
                String str2 = obj6 instanceof String ? (String) obj6 : null;
                if (str2 != null) {
                    strM0 = m.M0(str2, com.amazon.a.a.o.c.a.b.f17916a, null, 2, null);
                } else {
                    strM0 = null;
                }
            } else {
                Map<String, Object> data5 = breadcrumb.getData();
                q.f(data5, "getData(...)");
                if (data5.containsKey("to")) {
                    Object obj7 = breadcrumb.getData().get("to");
                    if (obj7 instanceof String) {
                        strM0 = (String) obj7;
                    } else {
                        strM0 = null;
                    }
                } else {
                    strM0 = null;
                }
            }
            if (strM0 == null) {
                return null;
            }
            linkedHashMap.put("to", strM0);
        }
        message = null;
        level = null;
        return category == null ? null : null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DefaultReplayBreadcrumbConverter(SentryOptions options) {
        this();
        q.g(options, "options");
        this.options = options;
        if (options == null) {
            return;
        }
        options.setBeforeBreadcrumb(new ReplayBeforeBreadcrumbCallback(options.getBeforeBreadcrumb()));
    }
}
