package com.onesignal.common.modeling;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONObject;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class i implements com.onesignal.common.events.c, com.onesignal.common.modeling.b, com.onesignal.common.modeling.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f23701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final W7.a f23702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.common.events.b f23703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f23704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23705e;

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f23706a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23707b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g gVar, String str) {
            super(1);
            this.f23706a = gVar;
            this.f23707b = str;
        }

        public final void a(com.onesignal.common.modeling.c it) {
            q.g(it, "it");
            it.v(this.f23706a, this.f23707b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.common.modeling.c) obj);
            return H.f36859a;
        }
    }

    static final class b extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f23708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23709b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(g gVar, String str) {
            super(1);
            this.f23708a = gVar;
            this.f23709b = str;
        }

        public final void a(com.onesignal.common.modeling.c it) {
            q.g(it, "it");
            it.j(this.f23708a, this.f23709b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.common.modeling.c) obj);
            return H.f36859a;
        }
    }

    static final class c extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ h f23710a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23711b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(h hVar, String str) {
            super(1);
            this.f23710a = hVar;
            this.f23711b = str;
        }

        public final void a(com.onesignal.common.modeling.c it) {
            q.g(it, "it");
            it.d(this.f23710a, this.f23711b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.common.modeling.c) obj);
            return H.f36859a;
        }
    }

    static final class d extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ g f23712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f23713b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(g gVar, String str) {
            super(1);
            this.f23712a = gVar;
            this.f23713b = str;
        }

        public final void a(com.onesignal.common.modeling.c it) {
            q.g(it, "it");
            it.j(this.f23712a, this.f23713b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((com.onesignal.common.modeling.c) obj);
            return H.f36859a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final void d(g gVar, String str, Integer num) {
        synchronized (this.f23704d) {
            try {
                if (num != null) {
                    this.f23704d.add(num.intValue(), gVar);
                } else {
                    this.f23704d.add(gVar);
                }
                gVar.U0(this);
                v();
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f23703c.d(new a(gVar, str));
    }

    static /* synthetic */ void h(i iVar, g gVar, String str, Integer num, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addItem");
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        iVar.d(gVar, str, num);
    }

    private final void y(g gVar, String str) {
        synchronized (this.f23704d) {
            this.f23704d.remove(gVar);
            gVar.W0(this);
            v();
            H h10 = H.f36859a;
        }
        this.f23703c.d(new d(gVar, str));
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void B(com.onesignal.common.modeling.c handler) {
        q.g(handler, "handler");
        this.f23703c.B(handler);
    }

    @Override // com.onesignal.common.modeling.b
    public void L(int i10, g model, String tag) {
        Object next;
        q.g(model, "model");
        q.g(tag, "tag");
        synchronized (this.f23704d) {
            try {
                Iterator it = this.f23704d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!q.b(((g) next).getId(), model.getId()));
                g gVar = (g) next;
                if (gVar != null) {
                    y(gVar, tag);
                }
                d(model, tag, Integer.valueOf(i10));
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected JSONObject N(g model, JSONObject json) {
        q.g(model, "model");
        q.g(json, "json");
        return json;
    }

    @Override // com.onesignal.common.events.c
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public void k(com.onesignal.common.modeling.c handler) {
        q.g(handler, "handler");
        this.f23703c.k(handler);
    }

    @Override // com.onesignal.common.modeling.a
    public void a(h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        v();
        this.f23703c.d(new c(args, tag));
    }

    @Override // com.onesignal.common.modeling.b
    public void g(g model, String tag) {
        Object next;
        q.g(model, "model");
        q.g(tag, "tag");
        synchronized (this.f23704d) {
            try {
                Iterator it = this.f23704d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!q.b(((g) next).getId(), model.getId()));
                g gVar = (g) next;
                if (gVar != null) {
                    y(gVar, tag);
                }
                h(this, model, tag, null, 4, null);
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public g i(String id) {
        Object next;
        q.g(id, "id");
        Iterator it = this.f23704d.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (q.b(((g) next).getId(), id)) {
                return (g) next;
            }
        }
        next = null;
        return (g) next;
    }

    public Collection j() {
        List listF0;
        synchronized (this.f23704d) {
            listF0 = AbstractC2399p.F0(this.f23704d);
        }
        return listF0;
    }

    @Override // com.onesignal.common.modeling.b
    public void l(String id, String tag) {
        Object next;
        q.g(id, "id");
        q.g(tag, "tag");
        synchronized (this.f23704d) {
            try {
                Iterator it = this.f23704d.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!q.b(((g) next).getId(), id));
                g gVar = (g) next;
                if (gVar == null) {
                    return;
                }
                y(gVar, tag);
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.onesignal.common.modeling.b
    public void p(List models, String tag) {
        q.g(models, "models");
        q.g(tag, "tag");
        synchronized (models) {
            try {
                w(tag);
                Iterator it = models.iterator();
                while (it.hasNext()) {
                    g((g) it.next(), tag);
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void s() {
        W7.a aVar;
        if (this.f23701a == null || (aVar = this.f23702b) == null) {
            return;
        }
        JSONArray jSONArray = new JSONArray(aVar.c("OneSignal", "MODEL_STORE_" + this.f23701a, "[]"));
        synchronized (this.f23704d) {
            try {
                boolean zIsEmpty = this.f23704d.isEmpty();
                for (int length = jSONArray.length() - 1; -1 < length; length--) {
                    g gVarC = C(jSONArray.getJSONObject(length));
                    if (gVarC != null) {
                        List list = this.f23704d;
                        if (list == null || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (q.b(((g) it.next()).getId(), gVarC.getId())) {
                                        com.onesignal.debug.internal.logging.a.d("ModelStore<" + this.f23701a + ">: load - operation.id: " + gVarC.getId() + " already exists in the store.", null, 2, null);
                                        break;
                                    }
                                }
                            }
                        }
                        this.f23704d.add(0, gVarC);
                        gVarC.U0(this);
                        break;
                    }
                }
                this.f23705e = true;
                if (!zIsEmpty) {
                    v();
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void v() {
        if (this.f23701a == null || this.f23702b == null || !this.f23705e) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        synchronized (this.f23704d) {
            try {
                for (g gVar : this.f23704d) {
                    jSONArray.put(N(gVar, gVar.V0()));
                }
                H h10 = H.f36859a;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f23702b.f("OneSignal", "MODEL_STORE_" + this.f23701a, jSONArray.toString());
    }

    @Override // com.onesignal.common.modeling.b
    public void w(String tag) {
        q.g(tag, "tag");
        List<g> listF0 = AbstractC2399p.F0(this.f23704d);
        synchronized (this.f23704d) {
            this.f23704d.clear();
            v();
            H h10 = H.f36859a;
        }
        for (g gVar : listF0) {
            gVar.W0(this);
            this.f23703c.d(new b(gVar, tag));
        }
    }

    public i(String str, W7.a aVar) {
        this.f23701a = str;
        this.f23702b = aVar;
        this.f23703c = new com.onesignal.common.events.b();
        this.f23704d = new ArrayList();
    }

    public /* synthetic */ i(String str, W7.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : aVar);
    }
}
