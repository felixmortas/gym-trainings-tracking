package com.onesignal.inAppMessages.internal.triggers.impl;

import com.facebook.react.uimanager.Spacing;
import com.onesignal.common.modeling.g;
import com.onesignal.common.modeling.h;
import com.onesignal.inAppMessages.internal.m;
import com.onesignal.inAppMessages.internal.triggers.d;
import java.text.DecimalFormat;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p293vb.o;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements com.onesignal.inAppMessages.internal.triggers.a, com.onesignal.common.modeling.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.onesignal.inAppMessages.internal.triggers.impl.a f24787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f24788b;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24789a;

        static {
            int[] iArr = new int[m.b.values().length];
            try {
                iArr[m.b.EQUAL_TO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m.b.NOT_EQUAL_TO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m.b.EXISTS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[m.b.CONTAINS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[m.b.NOT_EXISTS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[m.b.LESS_THAN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[m.b.GREATER_THAN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[m.b.LESS_THAN_OR_EQUAL_TO.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[m.b.GREATER_THAN_OR_EQUAL_TO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            f24789a = iArr;
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.inAppMessages.internal.triggers.c f24790a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.onesignal.inAppMessages.internal.triggers.c cVar) {
            super(1);
            this.f24790a = cVar;
        }

        public final void a(com.onesignal.inAppMessages.internal.triggers.b it) {
            q.g(it, "it");
            it.z(this.f24790a.getKey());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.inAppMessages.internal.triggers.b) obj);
            return H.f36859a;
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.triggers.impl.c$c, reason: collision with other inner class name */
    static final class C0437c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.onesignal.inAppMessages.internal.triggers.c f24791a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0437c(com.onesignal.inAppMessages.internal.triggers.c cVar) {
            super(1);
            this.f24791a = cVar;
        }

        public final void a(com.onesignal.inAppMessages.internal.triggers.b it) {
            q.g(it, "it");
            it.z(this.f24791a.getKey());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.inAppMessages.internal.triggers.b) obj);
            return H.f36859a;
        }
    }

    public c(d triggerModelStore, com.onesignal.inAppMessages.internal.triggers.impl.a _dynamicTriggerController) {
        q.g(triggerModelStore, "triggerModelStore");
        q.g(_dynamicTriggerController, "_dynamicTriggerController");
        this.f24787a = _dynamicTriggerController;
        this.f24788b = new ConcurrentHashMap();
        triggerModelStore.B(this);
    }

    private final void F(String str) {
        synchronized (this.f24788b) {
            this.f24788b.remove(str);
        }
    }

    private final boolean O(Object obj, Object obj2, m.b bVar) {
        if (obj == null) {
            return false;
        }
        if (!bVar.c()) {
            if ((obj2 instanceof String) && (obj instanceof Number)) {
                return Q((Number) obj, (String) obj2, bVar);
            }
            return false;
        }
        String string = obj.toString();
        String string2 = obj2.toString();
        if (obj2 instanceof Number) {
            string2 = new DecimalFormat("0.#").format(obj2);
            q.f(string2, "format(...)");
        }
        return R(string, string2, bVar);
    }

    private final boolean P(Number number, Number number2, m.b bVar) {
        double dDoubleValue = number.doubleValue();
        double dDoubleValue2 = number2.doubleValue();
        switch (a.f24789a[bVar.ordinal()]) {
            case 1:
                return dDoubleValue2 == dDoubleValue;
            case 2:
                return dDoubleValue2 != dDoubleValue;
            case 3:
            case 4:
            case 5:
                com.onesignal.debug.internal.logging.a.f("Attempted to use an invalid operator with a numeric value: " + bVar, null, 2, null);
                return false;
            case 6:
                return dDoubleValue2 < dDoubleValue;
            case 7:
                return dDoubleValue2 > dDoubleValue;
            case 8:
                return dDoubleValue2 < dDoubleValue || dDoubleValue2 == dDoubleValue;
            case Spacing.BLOCK /* 9 */:
                return dDoubleValue2 > dDoubleValue || dDoubleValue2 == dDoubleValue;
            default:
                throw new o();
        }
    }

    private final boolean Q(Number number, String str, m.b bVar) {
        try {
            return P(Double.valueOf(number.doubleValue()), Double.valueOf(Double.parseDouble(str)), bVar);
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    private final boolean R(String str, String str2, m.b bVar) {
        int i10 = a.f24789a[bVar.ordinal()];
        if (i10 == 1) {
            return q.b(str, str2);
        }
        if (i10 == 2) {
            return !q.b(str, str2);
        }
        com.onesignal.debug.internal.logging.a.f("Attempted to use an invalid operator for a string trigger comparison: " + bVar, null, 2, null);
        return false;
    }

    private final void a(String str, Object obj) {
        synchronized (this.f24788b) {
            this.f24788b.put(str, obj);
            H h10 = H.f36859a;
        }
    }

    private final boolean h(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!i((m) it.next())) {
                return false;
            }
        }
        return true;
    }

    private final boolean i(m mVar) {
        if (mVar.a() == m.a.UNKNOWN) {
            return false;
        }
        if (mVar.a() != m.a.CUSTOM) {
            return this.f24787a.d(mVar);
        }
        m.b bVarB = mVar.b();
        Object obj = this.f24788b.get(mVar.c());
        if (obj == null) {
            return bVarB == m.b.NOT_EXISTS;
        }
        if (bVarB == m.b.EXISTS) {
            return true;
        }
        if (bVarB == m.b.NOT_EXISTS) {
            return false;
        }
        if (bVarB == m.b.CONTAINS) {
            return (obj instanceof Collection) && ((Collection) obj).contains(mVar.e());
        }
        if ((obj instanceof String) && (mVar.e() instanceof String)) {
            String str = (String) mVar.e();
            q.d(str);
            if (R(str, (String) obj, bVarB)) {
                return true;
            }
        }
        if ((mVar.e() instanceof Number) && (obj instanceof Number)) {
            Number number = (Number) mVar.e();
            q.d(number);
            if (P(number, (Number) obj, bVarB)) {
                return true;
            }
        }
        return O(mVar.e(), obj, bVarB);
    }

    @Override // com.onesignal.inAppMessages.internal.triggers.a
    public boolean K(com.onesignal.inAppMessages.internal.a message, Collection triggersKeys) {
        q.g(message, "message");
        q.g(triggersKeys, "triggersKeys");
        if (message.f() == null) {
            return false;
        }
        Iterator it = triggersKeys.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Iterator it2 = message.f().iterator();
            while (it2.hasNext()) {
                for (m mVar : (List) it2.next()) {
                    if (q.b(str, mVar.c()) || q.b(str, mVar.d())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public void B(com.onesignal.inAppMessages.internal.triggers.b handler) {
        q.g(handler, "handler");
        this.f24787a.s(handler);
    }

    @Override // com.onesignal.common.modeling.c
    public void d(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        g gVarA = args.a();
        q.e(gVarA, "null cannot be cast to non-null type com.onesignal.inAppMessages.internal.triggers.TriggerModel");
        com.onesignal.inAppMessages.internal.triggers.c cVar = (com.onesignal.inAppMessages.internal.triggers.c) gVarA;
        a(cVar.getKey(), cVar.getValue());
        this.f24787a.i().d(new C0437c(cVar));
    }

    @Override // com.onesignal.inAppMessages.internal.triggers.a
    public boolean q(com.onesignal.inAppMessages.internal.a message) {
        q.g(message, "message");
        if (message.f().isEmpty()) {
            return true;
        }
        Iterator it = message.f().iterator();
        while (it.hasNext()) {
            if (h((List) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.onesignal.common.modeling.c
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void v(com.onesignal.inAppMessages.internal.triggers.c model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        a(model.getKey(), model.getValue());
        this.f24787a.i().d(new b(model));
    }

    @Override // com.onesignal.inAppMessages.internal.triggers.a
    public boolean t(com.onesignal.inAppMessages.internal.a message) {
        q.g(message, "message");
        if (message.f() == null || message.f().isEmpty()) {
            return false;
        }
        Iterator it = message.f().iterator();
        while (it.hasNext()) {
            for (m mVar : (List) it.next()) {
                if (mVar.a() == m.a.CUSTOM || mVar.a() == m.a.UNKNOWN) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.onesignal.common.modeling.c
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void j(com.onesignal.inAppMessages.internal.triggers.c model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
        F(model.getKey());
    }
}
