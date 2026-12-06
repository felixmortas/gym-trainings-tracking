package com.onesignal.inAppMessages.internal.repositories.impl;

import Tb.AbstractC0928g;
import Tb.G;
import Tb.J;
import Tb.Y;
import android.content.ContentValues;
import com.onesignal.inAppMessages.internal.h;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONException;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements p147k8.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0432a f24750d = new C0432a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O7.c f24751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final X7.a f24752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p107h8.a f24753c;

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.repositories.impl.a$a, reason: collision with other inner class name */
    public static final class C0432a {
        public /* synthetic */ C0432a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0432a() {
        }
    }

    static final class b extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24754a;

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.repositories.impl.a$b$a, reason: collision with other inner class name */
        static final class C0433a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Set f24756a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Set f24757b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0433a(Set<String> set, Set<String> set2) {
                super(1);
                this.f24756a = set;
                this.f24757b = set2;
            }

            public final void a(O7.a it) {
                q.g(it, "it");
                if (it.getCount() == 0) {
                    com.onesignal.debug.internal.logging.a.d("Attempted to clean 6 month old IAM data, but none exists!", null, 2, null);
                    return;
                }
                if (it.moveToFirst()) {
                    do {
                        String string = it.getString("message_id");
                        String string2 = it.getString("click_ids");
                        this.f24756a.add(string);
                        this.f24757b.addAll(com.onesignal.common.e.f23667a.g(new JSONArray(string2)));
                    } while (it.moveToNext());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        b(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new b(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24754a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String[] strArr = {"message_id", "click_ids"};
            String[] strArr2 = {String.valueOf((System.currentTimeMillis() / 1000) - 15552000)};
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            try {
                O7.b.a.a(a.this.f24751a.a(), "in_app_message", strArr, "last_display < ?", strArr2, null, null, null, null, new C0433a(linkedHashSet, linkedHashSet2), 240, null);
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            a.this.f24751a.a().i("in_app_message", "last_display < ?", strArr2);
            a.this.f24753c.c(linkedHashSet);
            a.this.f24753c.h(linkedHashSet2);
            return H.f36859a;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24759b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24761d;

        c(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24759b = obj;
            this.f24761d |= androidx.customview.widget.a.INVALID_ID;
            return a.this.c(this);
        }
    }

    static final class d extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24762a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f24764c;

        /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.repositories.impl.a$d$a, reason: collision with other inner class name */
        static final class C0434a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f24765a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f24766b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0434a(a aVar, List<com.onesignal.inAppMessages.internal.a> list) {
                super(1);
                this.f24765a = aVar;
                this.f24766b = list;
            }

            public final void a(O7.a it) {
                q.g(it, "it");
                if (it.moveToFirst()) {
                    do {
                        this.f24766b.add(new com.onesignal.inAppMessages.internal.a(it.getString("message_id"), com.onesignal.common.e.f23667a.g(new JSONArray(it.getString("click_ids"))), it.getInt("displayed_in_session") == 1, new h(it.getInt("display_quantity"), it.getLong("last_display"), this.f24765a.f24752b), this.f24765a.f24752b));
                    } while (it.moveToNext());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(List<com.onesignal.inAppMessages.internal.a> list, Ab.d dVar) {
            super(2, dVar);
            this.f24764c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new d(this.f24764c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((d) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24762a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            try {
                O7.b.a.a(a.this.f24751a.a(), "in_app_message", null, null, null, null, null, null, null, new C0434a(a.this, this.f24764c), 254, null);
            } catch (JSONException e10) {
                com.onesignal.debug.internal.logging.a.e("Generating JSONArray from iam click ids:JSON Failed.", e10);
            }
            return H.f36859a;
        }
    }

    static final class e extends l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24767a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ContentValues f24769c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.onesignal.inAppMessages.internal.a f24770d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(ContentValues contentValues, com.onesignal.inAppMessages.internal.a aVar, Ab.d dVar) {
            super(2, dVar);
            this.f24769c = contentValues;
            this.f24770d = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return a.this.new e(this.f24769c, this.f24770d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((e) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24767a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            if (a.this.f24751a.a().b("in_app_message", this.f24769c, "message_id = ?", new String[]{this.f24770d.a()}) == 0) {
                a.this.f24751a.a().j("in_app_message", null, this.f24769c);
            }
            return H.f36859a;
        }
    }

    public a(O7.c _databaseProvider, X7.a _time, p107h8.a _prefs) {
        q.g(_databaseProvider, "_databaseProvider");
        q.g(_time, "_time");
        q.g(_prefs, "_prefs");
        this.f24751a = _databaseProvider;
        this.f24752b = _time;
        this.f24753c = _prefs;
    }

    @Override // p147k8.a
    public Object a(Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new b(null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    @Override // p147k8.a
    public Object b(com.onesignal.inAppMessages.internal.a aVar, Ab.d dVar) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("message_id", aVar.a());
        contentValues.put("display_quantity", kotlin.coroutines.jvm.internal.b.c(aVar.e().a()));
        contentValues.put("last_display", kotlin.coroutines.jvm.internal.b.d(aVar.e().b()));
        contentValues.put("click_ids", aVar.d().toString());
        contentValues.put("displayed_in_session", kotlin.coroutines.jvm.internal.b.a(aVar.i()));
        Object objG = AbstractC0928g.g(Y.b(), new e(contentValues, aVar, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p147k8.a
    public Object c(Ab.d dVar) {
        c cVar;
        if (dVar instanceof c) {
            cVar = (c) dVar;
            int i10 = cVar.f24761d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                cVar.f24761d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                cVar = new c(dVar);
            }
        } else {
            cVar = new c(dVar);
        }
        Object obj = cVar.f24759b;
        Object objE = Bb.b.e();
        int i11 = cVar.f24761d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) cVar.f24758a;
            s.b(obj);
            return list;
        }
        s.b(obj);
        ArrayList arrayList = new ArrayList();
        G gB = Y.b();
        d dVar2 = new d(arrayList, null);
        cVar.f24758a = arrayList;
        cVar.f24761d = 1;
        return AbstractC0928g.g(gB, dVar2, cVar) == objE ? objE : arrayList;
    }
}
