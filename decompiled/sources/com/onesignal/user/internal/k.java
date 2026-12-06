package com.onesignal.user.internal;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import p293vb.H;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public class k implements V8.a, com.onesignal.common.modeling.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.user.internal.subscriptions.b f25993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.onesignal.user.internal.identity.b f25994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.user.internal.properties.b f25995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Z8.b f25996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final S7.a f25997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.onesignal.common.events.b f25998f;

    static final class a extends r implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ p066e9.c f25999a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p066e9.c cVar) {
            super(1);
            this.f25999a = cVar;
        }

        public final void a(p066e9.a it) {
            q.g(it, "it");
            it.onUserStateChange(new p066e9.b(this.f25999a));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((p066e9.a) obj);
            return H.f36859a;
        }
    }

    public k(com.onesignal.user.internal.subscriptions.b _subscriptionManager, com.onesignal.user.internal.identity.b _identityModelStore, com.onesignal.user.internal.properties.b _propertiesModelStore, Z8.b _customEventController, S7.a _languageContext) {
        q.g(_subscriptionManager, "_subscriptionManager");
        q.g(_identityModelStore, "_identityModelStore");
        q.g(_propertiesModelStore, "_propertiesModelStore");
        q.g(_customEventController, "_customEventController");
        q.g(_languageContext, "_languageContext");
        this.f25993a = _subscriptionManager;
        this.f25994b = _identityModelStore;
        this.f25995c = _propertiesModelStore;
        this.f25996d = _customEventController;
        this.f25997e = _languageContext;
        this.f25998f = new com.onesignal.common.events.b();
        _identityModelStore.B(this);
    }

    private final com.onesignal.user.internal.identity.a t() {
        return (com.onesignal.user.internal.identity.a) this.f25994b.a();
    }

    private final com.onesignal.user.internal.properties.a u() {
        return (com.onesignal.user.internal.properties.a) this.f25995c.a();
    }

    @Override // V8.a
    public String a() {
        return com.onesignal.common.c.f23648a.b(t().getOnesignalId()) ? "" : t().getOnesignalId();
    }

    @Override // V8.a
    public void b(String value) {
        q.g(value, "value");
        this.f25997e.b(value);
    }

    @Override // V8.a
    public void c(Map tags) {
        q.g(tags, "tags");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "setTags(tags: " + tags + ')');
        Iterator it = tags.entrySet().iterator();
        while (it.hasNext()) {
            if (((CharSequence) ((Map.Entry) it.next()).getKey()).length() == 0) {
                com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add tag with empty key");
                return;
            }
        }
        for (Map.Entry entry : tags.entrySet()) {
            u().getTags().put(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.onesignal.common.modeling.e
    public void d(com.onesignal.common.modeling.h args, String tag) {
        q.g(args, "args");
        q.g(tag, "tag");
        if (q.b(args.e(), "onesignal_id")) {
            this.f25998f.d(new a(new p066e9.c(String.valueOf(args.b()), f())));
        }
    }

    @Override // V8.a
    public void e(String sms) {
        q.g(sms, "sms");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "addSms(sms: " + sms + ')');
        if (com.onesignal.common.g.f23679a.d(sms)) {
            this.f25993a.I(sms);
            return;
        }
        com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add invalid sms number as subscription: " + sms);
    }

    @Override // V8.a
    public String f() {
        String externalId = t().getExternalId();
        return externalId == null ? "" : externalId;
    }

    @Override // V8.a
    public void g(String key, String value) {
        q.g(key, "key");
        q.g(value, "value");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "setTag(key: " + key + ", value: " + value + ')');
        if (key.length() == 0) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add tag with empty key");
        } else {
            u().getTags().put(key, value);
        }
    }

    @Override // V8.a
    public Map getTags() {
        return L.x(u().getTags());
    }

    @Override // V8.a
    public void h(p066e9.a observer) {
        q.g(observer, "observer");
        this.f25998f.B(observer);
    }

    @Override // V8.a
    public p080f9.b i() {
        return this.f25993a.J().c();
    }

    @Override // V8.a
    public void j(String email) {
        q.g(email, "email");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "removeEmail(email: " + email + ')');
        if (com.onesignal.common.g.f23679a.c(email)) {
            this.f25993a.z(email);
            return;
        }
        com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove invalid email address as subscription: " + email);
    }

    @Override // V8.a
    public void k(String label, String id) {
        q.g(label, "label");
        q.g(id, "id");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "setAlias(label: " + label + ", id: " + id + ')');
        if (label.length() == 0) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add empty alias");
        } else if (q.b(label, "onesignal_id")) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add 'onesignal_id' alias");
        } else {
            t().put(label, id);
        }
    }

    @Override // V8.a
    public void l(Collection keys) {
        q.g(keys, "keys");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "removeTags(keys: " + keys + ')');
        Iterator it = keys.iterator();
        while (it.hasNext()) {
            if (((String) it.next()).length() == 0) {
                com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove tag with empty key");
                return;
            }
        }
        Iterator it2 = keys.iterator();
        while (it2.hasNext()) {
            u().getTags().remove((String) it2.next());
        }
    }

    @Override // V8.a
    public void m(String name, Map map) {
        q.g(name, "name");
        if (com.onesignal.common.e.f23667a.d(map)) {
            this.f25996d.a(name, map);
        } else {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Custom event properties are not JSON-serializable");
        }
    }

    @Override // V8.a
    public void n(String sms) {
        q.g(sms, "sms");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "removeSms(sms: " + sms + ')');
        if (com.onesignal.common.g.f23679a.d(sms)) {
            this.f25993a.f(sms);
            return;
        }
        com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove invalid sms number as subscription: " + sms);
    }

    @Override // V8.a
    public void o(Collection labels) {
        q.g(labels, "labels");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "removeAliases(labels: " + labels + ')');
        Iterator it = labels.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str.length() == 0) {
                com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove empty alias");
                return;
            } else if (q.b(str, "onesignal_id")) {
                com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove 'onesignal_id' alias");
                return;
            }
        }
        Iterator it2 = labels.iterator();
        while (it2.hasNext()) {
            t().remove((String) it2.next());
        }
    }

    @Override // V8.a
    public void p(Map aliases) {
        q.g(aliases, "aliases");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "addAliases(aliases: " + aliases);
        for (Map.Entry entry : aliases.entrySet()) {
            if (((CharSequence) entry.getKey()).length() == 0) {
                com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add empty alias");
                return;
            } else if (q.b(entry.getKey(), "onesignal_id")) {
                com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add 'onesignal_id' alias");
                return;
            }
        }
        for (Map.Entry entry2 : aliases.entrySet()) {
            t().put(entry2.getKey(), entry2.getValue());
        }
    }

    @Override // V8.a
    public void q(String label) {
        q.g(label, "label");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "removeAlias(label: " + label + ')');
        if (label.length() == 0) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove empty alias");
        } else if (q.b(label, "onesignal_id")) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove 'onesignal_id' alias");
        } else {
            t().remove(label);
        }
    }

    @Override // V8.a
    public void r(p066e9.a observer) {
        q.g(observer, "observer");
        this.f25998f.k(observer);
    }

    @Override // V8.a
    public void removeTag(String key) {
        q.g(key, "key");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "removeTag(key: " + key + ')');
        if (key.length() == 0) {
            com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot remove tag with empty key");
        } else {
            u().getTags().remove(key);
        }
    }

    @Override // V8.a
    public void s(String email) {
        q.g(email, "email");
        com.onesignal.debug.internal.logging.a.l(Z7.b.DEBUG, "addEmail(email: " + email + ')');
        if (com.onesignal.common.g.f23679a.c(email)) {
            this.f25993a.D(email);
            return;
        }
        com.onesignal.debug.internal.logging.a.l(Z7.b.ERROR, "Cannot add invalid email address as subscription: " + email);
    }

    @Override // com.onesignal.common.modeling.e
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void M(com.onesignal.user.internal.identity.a model, String tag) {
        q.g(model, "model");
        q.g(tag, "tag");
    }
}
