package com.onesignal.session.internal.outcomes.impl;

import Tb.AbstractC0928g;
import Tb.G;
import Tb.J;
import Tb.Y;
import android.content.ContentValues;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.r;
import org.json.JSONArray;
import org.json.JSONException;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements com.onesignal.session.internal.outcomes.impl.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final O7.c f25829a;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f25830a;

        static {
            int[] iArr = new int[R8.d.values().length];
            try {
                iArr[R8.d.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[R8.d.INDIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f25830a = iArr;
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25831a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f25832b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25833c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f25834d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, String str2, j jVar, Ab.d dVar) {
            super(2, dVar);
            this.f25832b = str;
            this.f25833c = str2;
            this.f25834d = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new b(this.f25832b, this.f25833c, this.f25834d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((b) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25831a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("NOT EXISTS(SELECT NULL FROM ");
            sb2.append(this.f25832b);
            sb2.append(" n WHERE n.");
            sb2.append(this.f25833c);
            sb2.append(" = channel_influence_id AND channel_type = \"");
            String string = R8.c.NOTIFICATION.toString();
            Locale ROOT = Locale.ROOT;
            q.f(ROOT, "ROOT");
            String lowerCase = string.toLowerCase(ROOT);
            q.f(lowerCase, "toLowerCase(...)");
            sb2.append(lowerCase);
            sb2.append("\")");
            this.f25834d.f25829a.a().i("cached_unique_outcome", sb2.toString(), null);
            return H.f36859a;
        }
    }

    static final class c extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25835a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.onesignal.session.internal.outcomes.impl.f f25837c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.onesignal.session.internal.outcomes.impl.f fVar, Ab.d dVar) {
            super(2, dVar);
            this.f25837c = fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return j.this.new c(this.f25837c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((c) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25835a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            j.this.f25829a.a().i("outcome", "timestamp = ?", new String[]{String.valueOf(this.f25837c.d())});
            return H.f36859a;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25839b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25841d;

        d(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25839b = obj;
            this.f25841d |= androidx.customview.widget.a.INVALID_ID;
            return j.this.c(this);
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25842a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f25844c;

        static final class a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ j f25845a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ List f25846b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j jVar, List<com.onesignal.session.internal.outcomes.impl.f> list) {
                super(1);
                this.f25845a = jVar;
                this.f25846b = list;
            }

            public final void a(O7.a cursor) {
                q.g(cursor, "cursor");
                if (cursor.moveToFirst()) {
                    do {
                        String string = cursor.getString("notification_influence_type");
                        R8.d.a aVar = R8.d.Companion;
                        R8.d dVarA = aVar.a(string);
                        R8.d dVarA2 = aVar.a(cursor.getString("iam_influence_type"));
                        String strA = cursor.a("notification_ids");
                        if (strA == null) {
                            strA = "[]";
                        }
                        String strA2 = cursor.a("iam_ids");
                        String str = strA2 == null ? "[]" : strA2;
                        String string2 = cursor.getString("name");
                        float fB = cursor.b("weight");
                        long j10 = cursor.getLong("timestamp");
                        long j11 = cursor.getLong("session_time");
                        try {
                            l lVar = new l(null, null, 3, null);
                            l lVar2 = new l(null, null, 3, null);
                            k kVarN = this.f25845a.n(dVarA, lVar, lVar2, strA);
                            this.f25845a.m(dVarA2, lVar, lVar2, str, kVarN);
                            if (kVarN == null) {
                                kVarN = new k(null, null);
                            }
                            this.f25846b.add(new com.onesignal.session.internal.outcomes.impl.f(string2, kVarN, fB, j11, j10));
                        } catch (JSONException e10) {
                            com.onesignal.debug.internal.logging.a.e("Generating JSONArray from notifications ids outcome:JSON Failed.", e10);
                        }
                    } while (cursor.moveToNext());
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(List<com.onesignal.session.internal.outcomes.impl.f> list, Ab.d dVar) {
            super(2, dVar);
            this.f25844c = list;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return j.this.new e(this.f25844c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((e) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25842a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            U8.a.f8477a.a(j.this.f25829a);
            O7.b.a.a(j.this.f25829a.a(), "outcome", null, null, null, null, null, null, null, new a(j.this, this.f25844c), 254, null);
            return H.f36859a;
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f25848b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f25850d;

        f(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25848b = obj;
            this.f25850d |= androidx.customview.widget.a.INVALID_ID;
            return j.this.a(null, null, this);
        }
    }

    static final class g extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25851a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f25852b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f25853c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j f25854d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f25855e;

        static final class a extends r implements Function1 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ JSONArray f25856a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f25857b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(JSONArray jSONArray, String str) {
                super(1);
                this.f25856a = jSONArray;
                this.f25857b = str;
            }

            public final void a(O7.a it) {
                q.g(it, "it");
                if (it.getCount() == 0) {
                    this.f25856a.put(this.f25857b);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((O7.a) obj);
                return H.f36859a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(List<R8.b> list, String str, j jVar, List<R8.b> list2, Ab.d dVar) {
            super(2, dVar);
            this.f25852b = list;
            this.f25853c = str;
            this.f25854d = jVar;
            this.f25855e = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new g(this.f25852b, this.f25853c, this.f25854d, this.f25855e, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((g) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25851a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            try {
                for (R8.b bVar : this.f25852b) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArrayB = bVar.b();
                    if (jSONArrayB != null) {
                        int length = jSONArrayB.length();
                        for (int i10 = 0; i10 < length; i10++) {
                            String string = jSONArrayB.getString(i10);
                            O7.b.a.a(this.f25854d.f25829a.a(), "cached_unique_outcome", new String[0], "channel_influence_id = ? AND channel_type = ? AND name = ?", new String[]{string, bVar.c().toString(), this.f25853c}, null, null, null, "1", new a(jSONArray, string), 112, null);
                        }
                        if (jSONArray.length() > 0) {
                            R8.b bVarA = bVar.a();
                            bVarA.e(jSONArray);
                            this.f25855e.add(bVarA);
                        }
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            return H.f36859a;
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.onesignal.session.internal.outcomes.impl.f f25859b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f25860c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(com.onesignal.session.internal.outcomes.impl.f fVar, j jVar, Ab.d dVar) {
            super(2, dVar);
            this.f25859b = fVar;
            this.f25860c = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new h(this.f25859b, this.f25860c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((h) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            l lVarB;
            l lVarA;
            Bb.b.e();
            if (this.f25858a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            kotlin.jvm.internal.J j10 = new kotlin.jvm.internal.J();
            j10.f30994a = new JSONArray();
            kotlin.jvm.internal.J j11 = new kotlin.jvm.internal.J();
            j11.f30994a = new JSONArray();
            kotlin.jvm.internal.J j12 = new kotlin.jvm.internal.J();
            R8.d dVar = R8.d.UNATTRIBUTED;
            j12.f30994a = dVar;
            kotlin.jvm.internal.J j13 = new kotlin.jvm.internal.J();
            j13.f30994a = dVar;
            k kVarB = this.f25859b.b();
            if (kVarB != null && (lVarA = kVarB.a()) != null) {
                JSONArray jSONArrayB = lVarA.b();
                if (jSONArrayB != null && jSONArrayB.length() > 0) {
                    j12.f30994a = R8.d.DIRECT;
                    j10.f30994a = jSONArrayB;
                }
                JSONArray jSONArrayA = lVarA.a();
                if (jSONArrayA != null && jSONArrayA.length() > 0) {
                    j13.f30994a = R8.d.DIRECT;
                    j11.f30994a = jSONArrayA;
                }
            }
            k kVarB2 = this.f25859b.b();
            if (kVarB2 != null && (lVarB = kVarB2.b()) != null) {
                JSONArray jSONArrayB2 = lVarB.b();
                if (jSONArrayB2 != null && jSONArrayB2.length() > 0) {
                    j12.f30994a = R8.d.INDIRECT;
                    j10.f30994a = jSONArrayB2;
                }
                JSONArray jSONArrayA2 = lVarB.a();
                if (jSONArrayA2 != null && jSONArrayA2.length() > 0) {
                    j13.f30994a = R8.d.INDIRECT;
                    j11.f30994a = jSONArrayA2;
                }
            }
            ContentValues contentValues = new ContentValues();
            com.onesignal.session.internal.outcomes.impl.f fVar = this.f25859b;
            contentValues.put("notification_ids", ((JSONArray) j10.f30994a).toString());
            contentValues.put("iam_ids", ((JSONArray) j11.f30994a).toString());
            String string = ((R8.d) j12.f30994a).toString();
            Locale ROOT = Locale.ROOT;
            q.f(ROOT, "ROOT");
            String lowerCase = string.toLowerCase(ROOT);
            q.f(lowerCase, "toLowerCase(...)");
            contentValues.put("notification_influence_type", lowerCase);
            String string2 = ((R8.d) j13.f30994a).toString();
            q.f(ROOT, "ROOT");
            String lowerCase2 = string2.toLowerCase(ROOT);
            q.f(lowerCase2, "toLowerCase(...)");
            contentValues.put("iam_influence_type", lowerCase2);
            contentValues.put("name", fVar.a());
            contentValues.put("weight", kotlin.coroutines.jvm.internal.b.b(fVar.e()));
            contentValues.put("timestamp", kotlin.coroutines.jvm.internal.b.d(fVar.d()));
            contentValues.put("session_time", kotlin.coroutines.jvm.internal.b.d(fVar.c()));
            this.f25860c.f25829a.a().j("outcome", null, contentValues);
            return contentValues;
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.onesignal.session.internal.outcomes.impl.f f25862b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f25863c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(com.onesignal.session.internal.outcomes.impl.f fVar, j jVar, Ab.d dVar) {
            super(2, dVar);
            this.f25862b = fVar;
            this.f25863c = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return new i(this.f25862b, this.f25863c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((i) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f25861a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            String strA = this.f25862b.a();
            ArrayList<com.onesignal.session.internal.outcomes.impl.a> arrayList = new ArrayList();
            k kVarB = this.f25862b.b();
            l lVarA = kVarB != null ? kVarB.a() : null;
            k kVarB2 = this.f25862b.b();
            l lVarB = kVarB2 != null ? kVarB2.b() : null;
            this.f25863c.l(arrayList, lVarA);
            this.f25863c.l(arrayList, lVarB);
            for (com.onesignal.session.internal.outcomes.impl.a aVar : arrayList) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("channel_influence_id", aVar.b());
                contentValues.put("channel_type", aVar.a().toString());
                contentValues.put("name", strA);
                this.f25863c.f25829a.a().j("cached_unique_outcome", null, contentValues);
            }
            return H.f36859a;
        }
    }

    public j(O7.c _databaseProvider) {
        q.g(_databaseProvider, "_databaseProvider");
        this.f25829a = _databaseProvider;
    }

    private final void k(List list, JSONArray jSONArray, R8.c cVar) {
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArray.getString(i10);
                    q.d(string);
                    list.add(new com.onesignal.session.internal.outcomes.impl.a(string, cVar));
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(List list, l lVar) {
        if (lVar != null) {
            JSONArray jSONArrayA = lVar.a();
            JSONArray jSONArrayB = lVar.b();
            k(list, jSONArrayA, R8.c.IAM);
            k(list, jSONArrayB, R8.c.NOTIFICATION);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k m(R8.d dVar, l lVar, l lVar2, String str, k kVar) {
        k kVarC;
        k kVarD;
        int i10 = a.f25830a[dVar.ordinal()];
        if (i10 == 1) {
            lVar.c(new JSONArray(str));
            return (kVar == null || (kVarC = kVar.c(lVar)) == null) ? new k(lVar, null) : kVarC;
        }
        if (i10 != 2) {
            return kVar;
        }
        lVar2.c(new JSONArray(str));
        return (kVar == null || (kVarD = kVar.d(lVar2)) == null) ? new k(null, lVar2) : kVarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k n(R8.d dVar, l lVar, l lVar2, String str) {
        int i10 = a.f25830a[dVar.ordinal()];
        if (i10 == 1) {
            lVar.d(new JSONArray(str));
            return new k(lVar, null);
        }
        if (i10 != 2) {
            return null;
        }
        lVar2.d(new JSONArray(str));
        return new k(null, lVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.session.internal.outcomes.impl.d
    public Object a(String str, List list, Ab.d dVar) {
        f fVar;
        if (dVar instanceof f) {
            fVar = (f) dVar;
            int i10 = fVar.f25850d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                fVar.f25850d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                fVar = new f(dVar);
            }
        } else {
            fVar = new f(dVar);
        }
        Object obj = fVar.f25848b;
        Object objE = Bb.b.e();
        int i11 = fVar.f25850d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) fVar.f25847a;
            s.b(obj);
            return list2;
        }
        s.b(obj);
        ArrayList arrayList = new ArrayList();
        G gB = Y.b();
        g gVar = new g(list, str, this, arrayList, null);
        fVar.f25847a = arrayList;
        fVar.f25850d = 1;
        return AbstractC0928g.g(gB, gVar, fVar) == objE ? objE : arrayList;
    }

    @Override // com.onesignal.session.internal.outcomes.impl.d
    public Object b(com.onesignal.session.internal.outcomes.impl.f fVar, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new h(fVar, this, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.onesignal.session.internal.outcomes.impl.d
    public Object c(Ab.d dVar) {
        d dVar2;
        if (dVar instanceof d) {
            dVar2 = (d) dVar;
            int i10 = dVar2.f25841d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                dVar2.f25841d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                dVar2 = new d(dVar);
            }
        } else {
            dVar2 = new d(dVar);
        }
        Object obj = dVar2.f25839b;
        Object objE = Bb.b.e();
        int i11 = dVar2.f25841d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list = (List) dVar2.f25838a;
            s.b(obj);
            return list;
        }
        s.b(obj);
        ArrayList arrayList = new ArrayList();
        G gB = Y.b();
        e eVar = new e(arrayList, null);
        dVar2.f25838a = arrayList;
        dVar2.f25841d = 1;
        return AbstractC0928g.g(gB, eVar, dVar2) == objE ? objE : arrayList;
    }

    @Override // com.onesignal.session.internal.outcomes.impl.d
    public Object d(com.onesignal.session.internal.outcomes.impl.f fVar, Ab.d dVar) {
        com.onesignal.debug.internal.logging.a.d("OutcomeEventsCache.saveUniqueOutcomeEventParams(eventParams: " + fVar + ')', null, 2, null);
        Object objG = AbstractC0928g.g(Y.b(), new i(fVar, this, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    @Override // com.onesignal.session.internal.outcomes.impl.d
    public Object e(com.onesignal.session.internal.outcomes.impl.f fVar, Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new c(fVar, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    @Override // com.onesignal.session.internal.outcomes.impl.d
    public Object f(Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.b(), new b("notification", "notification_id", this, null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }
}
