package com.onesignal.common.modeling;

import Rb.m;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONObject;
import p293vb.H;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public class g implements com.onesignal.common.events.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f23690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f23691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f23692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.onesignal.common.events.b f23693d;

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f23694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23695b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(h hVar, String str) {
            super(1);
            this.f23694a = hVar;
            this.f23695b = str;
        }

        public final void a(com.onesignal.common.modeling.a it) {
            q.g(it, "it");
            it.a(this.f23694a, this.f23695b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.common.modeling.a) obj);
            return H.f36859a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public g() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void B0(g gVar, String str, long j10, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setLongProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        String str3 = str2;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.A0(str, j10, str3, z10);
    }

    public static /* synthetic */ void D0(g gVar, String str, Object obj, String str2, boolean z10, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOptAnyProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.C0(str, obj, str2, z10);
    }

    public static /* synthetic */ void G0(g gVar, String str, Boolean bool, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOptBooleanProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.F0(str, bool, str2, z10);
    }

    public static /* synthetic */ void I0(g gVar, String str, Double d10, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOptDoubleProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.H0(str, d10, str2, z10);
    }

    public static /* synthetic */ void K0(g gVar, String str, Float f10, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOptFloatProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.J0(str, f10, str2, z10);
    }

    public static /* synthetic */ void M0(g gVar, String str, Integer num, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOptIntProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.L0(str, num, str2, z10);
    }

    public static /* synthetic */ List O(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getListProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.N(str, function0);
    }

    public static /* synthetic */ void P0(g gVar, String str, Long l10, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOptLongProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.O0(str, l10, str2, z10);
    }

    public static /* synthetic */ long Q(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLongProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.P(str, function0);
    }

    public static /* synthetic */ void R0(g gVar, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOptStringProperty");
        }
        if ((i10 & 4) != 0) {
            str3 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.Q0(str, str2, str3, z10);
    }

    public static /* synthetic */ Object T(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOptAnyProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.S(str, function0);
    }

    public static /* synthetic */ void T0(g gVar, String str, String str2, String str3, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStringProperty");
        }
        if ((i10 & 4) != 0) {
            str3 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.S0(str, str2, str3, z10);
    }

    public static /* synthetic */ Boolean W(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOptBooleanProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.V(str, function0);
    }

    public static /* synthetic */ Double Y(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOptDoubleProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.X(str, function0);
    }

    public static /* synthetic */ Float a0(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOptFloatProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.Z(str, function0);
    }

    public static /* synthetic */ Integer c0(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOptIntProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.b0(str, function0);
    }

    public static /* synthetic */ Long f0(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOptLongProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.e0(str, function0);
    }

    public static /* synthetic */ String i0(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOptStringProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.h0(str, function0);
    }

    public static /* synthetic */ BigDecimal j(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBigDecimalProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.i(str, function0);
    }

    public static /* synthetic */ String k0(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getStringProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.j0(str, function0);
    }

    private final void o0(String str, String str2, String str3, Object obj, Object obj2) {
        this.f23693d.d(new a(new h(this, str, str2, obj, obj2), str3));
        if (this.f23690a != null) {
            String str4 = this.f23691b + com.amazon.a.a.o.c.a.b.f17916a + str;
            g gVar = this.f23690a;
            q.d(gVar);
            gVar.o0(str4, str2, str3, obj, obj2);
        }
    }

    public static /* synthetic */ void q0(g gVar, String str, Object obj, String str2, boolean z10, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAnyProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.p0(str, obj, str2, z10);
    }

    public static /* synthetic */ void s0(g gVar, String str, BigDecimal bigDecimal, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBigDecimalProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.r0(str, bigDecimal, str2, z10);
    }

    public static /* synthetic */ void u0(g gVar, String str, boolean z10, String str2, boolean z11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setBooleanProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        gVar.t0(str, z10, str2, z11);
    }

    public static /* synthetic */ void x0(g gVar, String str, int i10, String str2, boolean z10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setIntProperty");
        }
        if ((i11 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        gVar.w0(str, i10, str2, z10);
    }

    public static /* synthetic */ boolean y(g gVar, String str, Function0 function0, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getBooleanProperty");
        }
        if ((i10 & 2) != 0) {
            function0 = null;
        }
        return gVar.v(str, function0);
    }

    public static /* synthetic */ void z0(g gVar, String str, List list, String str2, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setListProperty");
        }
        if ((i10 & 4) != 0) {
            str2 = "NORMAL";
        }
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        gVar.y0(str, list, str2, z10);
    }

    public final void A0(String name, long j10, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        O0(name, Long.valueOf(j10), tag, z10);
    }

    public final void C0(String name, Object obj, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        Object obj2 = this.f23692c.get(name);
        synchronized (this.f23692c) {
            try {
                if (!q.b(obj2, obj) || z10) {
                    if (obj != null) {
                        this.f23692c.put(name, obj);
                    } else if (this.f23692c.containsKey(name)) {
                        this.f23692c.remove(name);
                    }
                    H h10 = H.f36859a;
                    o0(name, name, tag, obj2, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void E0(String name, BigDecimal bigDecimal, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, bigDecimal != null ? bigDecimal.toString() : null, tag, z10);
    }

    protected final int F(String name, Function0 function0) {
        q.g(name, "name");
        Integer numB0 = b0(name, function0);
        q.e(numB0, "null cannot be cast to non-null type kotlin.Int");
        return numB0.intValue();
    }

    public final void F0(String name, Boolean bool, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, bool, tag, z10);
    }

    public final void H0(String name, Double d10, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, d10, tag, z10);
    }

    public final void J0(String name, Float f10, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, f10, tag, z10);
    }

    public final void L0(String name, Integer num, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, num, tag, z10);
    }

    protected final List N(String name, Function0 function0) {
        q.g(name, "name");
        List listD0 = d0(name, function0);
        q.e(listD0, "null cannot be cast to non-null type kotlin.collections.List<T of com.onesignal.common.modeling.Model.getListProperty>");
        return listD0;
    }

    public final void N0(String name, List list, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, list, tag, z10);
    }

    public final void O0(String name, Long l10, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, l10, tag, z10);
    }

    protected final long P(String name, Function0 function0) {
        q.g(name, "name");
        Long lE0 = e0(name, function0);
        q.e(lE0, "null cannot be cast to non-null type kotlin.Long");
        return lE0.longValue();
    }

    public final void Q0(String name, String str, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        C0(name, str, tag, z10);
    }

    protected final f R(String name, Function0 function0) {
        q.g(name, "name");
        f fVarG0 = g0(name, function0);
        q.e(fVarG0, "null cannot be cast to non-null type com.onesignal.common.modeling.MapModel<T of com.onesignal.common.modeling.Model.getMapModelProperty>");
        return fVarG0;
    }

    protected final Object S(String name, Function0 function0) {
        Object objInvoke;
        q.g(name, "name");
        synchronized (this.f23692c) {
            try {
                if (this.f23692c.containsKey(name) || function0 == null) {
                    objInvoke = this.f23692c.get(name);
                } else {
                    objInvoke = function0.invoke();
                    this.f23692c.put(name, objInvoke);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objInvoke;
    }

    public final void S0(String name, String value, String tag, boolean z10) {
        q.g(name, "name");
        q.g(value, "value");
        q.g(tag, "tag");
        Q0(name, value, tag, z10);
    }

    protected final BigDecimal U(String name, Function0 function0) {
        q.g(name, "name");
        Object objS = S(name, function0);
        if (objS == null) {
            return null;
        }
        if (objS instanceof Integer) {
            return new BigDecimal(((Number) objS).intValue());
        }
        if (objS instanceof Long) {
            return new BigDecimal(((Number) objS).longValue());
        }
        if (objS instanceof Float) {
            return new BigDecimal(((Number) objS).floatValue());
        }
        if (objS instanceof Double) {
            return new BigDecimal(((Number) objS).doubleValue());
        }
        return objS instanceof String ? new BigDecimal((String) objS) : (BigDecimal) objS;
    }

    public void U0(com.onesignal.common.modeling.a handler) {
        q.g(handler, "handler");
        this.f23693d.B(handler);
    }

    protected final Boolean V(String name, Function0 function0) {
        q.g(name, "name");
        return (Boolean) S(name, function0);
    }

    public final JSONObject V0() {
        JSONObject jSONObject = new JSONObject();
        synchronized (this.f23692c) {
            try {
                for (Map.Entry entry : this.f23692c.entrySet()) {
                    Object value = entry.getValue();
                    if (value instanceof g) {
                        jSONObject.put((String) entry.getKey(), ((g) value).V0());
                    } else if (value instanceof List) {
                        JSONArray jSONArray = new JSONArray();
                        for (Object obj : (List) value) {
                            if (obj instanceof g) {
                                jSONArray.put(((g) obj).V0());
                            } else {
                                jSONArray.put(obj);
                            }
                        }
                        jSONObject.put((String) entry.getKey(), jSONArray);
                    } else {
                        jSONObject.put((String) entry.getKey(), value);
                    }
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject;
    }

    public void W0(com.onesignal.common.modeling.a handler) {
        q.g(handler, "handler");
        this.f23693d.k(handler);
    }

    protected final Double X(String name, Function0 function0) {
        q.g(name, "name");
        Object objS = S(name, function0);
        if (objS == null) {
            return null;
        }
        if (objS instanceof Double) {
            return (Double) objS;
        }
        if (objS instanceof Float) {
            return Double.valueOf(((Number) objS).floatValue());
        }
        if (objS instanceof Integer) {
            return Double.valueOf(((Number) objS).intValue());
        }
        return objS instanceof Long ? Double.valueOf(((Number) objS).longValue()) : (Double) objS;
    }

    protected final Float Z(String name, Function0 function0) {
        q.g(name, "name");
        Object objS = S(name, function0);
        if (objS == null) {
            return null;
        }
        if (objS instanceof Float) {
            return (Float) objS;
        }
        if (objS instanceof Double) {
            return Float.valueOf((float) ((Number) objS).doubleValue());
        }
        if (objS instanceof Integer) {
            return Float.valueOf(((Number) objS).intValue());
        }
        return objS instanceof Long ? Float.valueOf(((Number) objS).longValue()) : (Float) objS;
    }

    protected List a(String property, JSONArray jsonArray) {
        q.g(property, "property");
        q.g(jsonArray, "jsonArray");
        return null;
    }

    protected final Integer b0(String name, Function0 function0) {
        q.g(name, "name");
        Object objS = S(name, function0);
        if (objS == null) {
            return null;
        }
        if (objS instanceof Integer) {
            return (Integer) objS;
        }
        if (objS instanceof Long) {
            return Integer.valueOf((int) ((Number) objS).longValue());
        }
        if (objS instanceof Float) {
            return Integer.valueOf((int) ((Number) objS).floatValue());
        }
        return objS instanceof Double ? Integer.valueOf((int) ((Number) objS).doubleValue()) : (Integer) objS;
    }

    protected g d(String property, JSONObject jsonObject) {
        q.g(property, "property");
        q.g(jsonObject, "jsonObject");
        return null;
    }

    protected final List d0(String name, Function0 function0) {
        q.g(name, "name");
        return (List) S(name, function0);
    }

    protected final Long e0(String name, Function0 function0) {
        q.g(name, "name");
        Object objS = S(name, function0);
        if (objS == null) {
            return null;
        }
        if (objS instanceof Long) {
            return (Long) objS;
        }
        if (objS instanceof Integer) {
            return Long.valueOf(((Number) objS).intValue());
        }
        if (objS instanceof Float) {
            return Long.valueOf((long) ((Number) objS).floatValue());
        }
        return objS instanceof Double ? Long.valueOf((long) ((Number) objS).doubleValue()) : (Long) objS;
    }

    protected final f g0(String name, Function0 function0) {
        q.g(name, "name");
        return (f) S(name, function0);
    }

    protected final Map<String, Object> getData() {
        return this.f23692c;
    }

    public boolean getHasSubscribers() {
        return this.f23693d.i();
    }

    public final String getId() {
        return k0(this, "id", null, 2, null);
    }

    protected final Object h(String name, Function0 function0) {
        q.g(name, "name");
        Object objS = S(name, function0);
        q.e(objS, "null cannot be cast to non-null type kotlin.Any");
        return objS;
    }

    protected final String h0(String name, Function0 function0) {
        q.g(name, "name");
        return (String) S(name, function0);
    }

    protected final BigDecimal i(String name, Function0 function0) {
        q.g(name, "name");
        BigDecimal bigDecimalU = U(name, function0);
        q.e(bigDecimalU, "null cannot be cast to non-null type java.math.BigDecimal");
        return bigDecimalU;
    }

    protected final String j0(String name, Function0 function0) {
        q.g(name, "name");
        String strH0 = h0(name, function0);
        q.e(strH0, "null cannot be cast to non-null type kotlin.String");
        return strH0;
    }

    public final boolean l0(String name) {
        q.g(name, "name");
        return this.f23692c.containsKey(name);
    }

    public final void m0(JSONObject jsonObject) {
        Method method;
        q.g(jsonObject, "jsonObject");
        synchronized (this.f23692c) {
            try {
                this.f23692c.clear();
                Iterator<String> itKeys = jsonObject.keys();
                q.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object obj = jsonObject.get(next);
                    if (obj instanceof JSONObject) {
                        q.d(next);
                        g gVarD = d(next, (JSONObject) obj);
                        if (gVarD != null) {
                            this.f23692c.put(next, gVarD);
                        }
                    } else if (obj instanceof JSONArray) {
                        q.d(next);
                        List listA = a(next, (JSONArray) obj);
                        if (listA != null) {
                            this.f23692c.put(next, listA);
                        }
                    } else {
                        Method[] methods = getClass().getMethods();
                        q.f(methods, "getMethods(...)");
                        int length = methods.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                method = null;
                                break;
                            }
                            method = methods[i10];
                            if (!q.b(method.getReturnType(), Void.class)) {
                                if (m.x(method.getName(), com.amazon.a.a.o.b.au + next, true)) {
                                    break;
                                }
                            }
                            i10++;
                        }
                        Class<?> returnType = method != null ? method.getReturnType() : null;
                        if (q.b(returnType, Double.TYPE) ? true : q.b(returnType, Double.class)) {
                            Map map = this.f23692c;
                            q.d(next);
                            map.put(next, Double.valueOf(jsonObject.getDouble(next)));
                        } else {
                            if (q.b(returnType, Long.TYPE) ? true : q.b(returnType, Long.class)) {
                                Map map2 = this.f23692c;
                                q.d(next);
                                map2.put(next, Long.valueOf(jsonObject.getLong(next)));
                            } else {
                                if (q.b(returnType, Float.TYPE) ? true : q.b(returnType, Float.class)) {
                                    Map map3 = this.f23692c;
                                    q.d(next);
                                    map3.put(next, Float.valueOf((float) jsonObject.getDouble(next)));
                                } else {
                                    if (q.b(returnType, Integer.TYPE) ? true : q.b(returnType, Integer.class)) {
                                        Map map4 = this.f23692c;
                                        q.d(next);
                                        map4.put(next, Integer.valueOf(jsonObject.getInt(next)));
                                    } else {
                                        if (q.b(returnType, Boolean.TYPE) ? true : q.b(returnType, Boolean.class)) {
                                            Map map5 = this.f23692c;
                                            q.d(next);
                                            map5.put(next, Boolean.valueOf(jsonObject.getBoolean(next)));
                                        } else {
                                            if (q.b(returnType, String.class) ? true : q.b(returnType, String.class)) {
                                                Map map6 = this.f23692c;
                                                q.d(next);
                                                map6.put(next, jsonObject.getString(next));
                                            } else {
                                                Map map7 = this.f23692c;
                                                q.d(next);
                                                map7.put(next, jsonObject.get(next));
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void n0(String str, g model) {
        Map mapX;
        q.g(model, "model");
        synchronized (model.f23692c) {
            mapX = L.x(model.f23692c);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapX.entrySet()) {
            String str2 = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof g) {
                ((g) value).f23690a = this;
                linkedHashMap.put(str2, value);
            } else {
                linkedHashMap.put(str2, value);
            }
        }
        if (str != null) {
            linkedHashMap.put("id", str);
        }
        synchronized (this.f23692c) {
            this.f23692c.clear();
            this.f23692c.putAll(linkedHashMap);
            H h10 = H.f36859a;
        }
    }

    public final void p0(String name, Object value, String tag, boolean z10) {
        q.g(name, "name");
        q.g(value, "value");
        q.g(tag, "tag");
        C0(name, value, tag, z10);
    }

    public final void r0(String name, BigDecimal value, String tag, boolean z10) {
        q.g(name, "name");
        q.g(value, "value");
        q.g(tag, "tag");
        E0(name, value, tag, z10);
    }

    public final void t0(String name, boolean z10, String tag, boolean z11) {
        q.g(name, "name");
        q.g(tag, "tag");
        F0(name, Boolean.valueOf(z10), tag, z11);
    }

    protected final boolean v(String name, Function0 function0) {
        q.g(name, "name");
        Boolean boolV = V(name, function0);
        q.e(boolV, "null cannot be cast to non-null type kotlin.Boolean");
        return boolV.booleanValue();
    }

    public final void v0(String value) {
        q.g(value, "value");
        T0(this, "id", value, null, false, 12, null);
    }

    public final void w0(String name, int i10, String tag, boolean z10) {
        q.g(name, "name");
        q.g(tag, "tag");
        L0(name, Integer.valueOf(i10), tag, z10);
    }

    public final void y0(String name, List value, String tag, boolean z10) {
        q.g(name, "name");
        q.g(value, "value");
        q.g(tag, "tag");
        N0(name, value, tag, z10);
    }

    public g(g gVar, String str) throws Exception {
        this.f23690a = gVar;
        this.f23691b = str;
        Map mapSynchronizedMap = Collections.synchronizedMap(new LinkedHashMap());
        q.f(mapSynchronizedMap, "synchronizedMap(...)");
        this.f23692c = mapSynchronizedMap;
        this.f23693d = new com.onesignal.common.events.b();
        g gVar2 = this.f23690a;
        if (gVar2 != null && str == null) {
            throw new Exception("If parent model is set, parent property must also be set.");
        }
        if (gVar2 == null && str != null) {
            throw new Exception("If parent property is set, parent model must also be set.");
        }
    }

    public /* synthetic */ g(g gVar, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : gVar, (i10 & 2) != 0 ? null : str);
    }
}
