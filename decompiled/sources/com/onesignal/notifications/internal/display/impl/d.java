package com.onesignal.notifications.internal.display.impl;

import L7.f;
import Rb.m;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.core.app.l;
import androidx.core.app.p;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements F8.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f25214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E8.b f25215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F8.a f25216c;

    static final class a extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25217a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25218b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25219c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25220d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f25221e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f25222f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f25223g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f25224h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f25225i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25226j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f25227k;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f25229m;

        a(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25227k = obj;
            this.f25229m |= androidx.customview.widget.a.INVALID_ID;
            return d.this.a(null, null, 0, 0, this);
        }
    }

    static final class b extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25230a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25231b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25232c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Object f25233d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f25234e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Object f25235f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        Object f25236g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        Object f25237h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        Object f25238i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f25239j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f25240k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f25241l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f25243n;

        b(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f25241l = obj;
            this.f25243n |= androidx.customview.widget.a.INVALID_ID;
            return d.this.c(null, null, 0, this);
        }
    }

    public d(f _applicationService, E8.b _dataController, F8.a _notificationDisplayBuilder) {
        q.g(_applicationService, "_applicationService");
        q.g(_dataController, "_dataController");
        q.g(_notificationDisplayBuilder, "_notificationDisplayBuilder");
        this.f25214a = _applicationService;
        this.f25215b = _dataController;
        this.f25216c = _notificationDisplayBuilder;
    }

    private final Intent f(int i10, com.onesignal.notifications.internal.display.impl.a aVar, JSONObject jSONObject, String str) {
        Intent intentPutExtra = aVar.b(i10).putExtra("onesignalData", jSONObject.toString()).putExtra("summary", str);
        q.f(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    private final Context g() {
        return this.f25214a.g();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // F8.c
    public Object a(D8.d dVar, com.onesignal.notifications.internal.display.impl.a aVar, int i10, int i11, Ab.d dVar2) {
        a aVar2;
        JSONObject jSONObjectD;
        SecureRandom secureRandom;
        String str;
        d dVar3;
        String str2;
        D8.d dVar4;
        int i12;
        if (dVar2 instanceof a) {
            aVar2 = (a) dVar2;
            int i13 = aVar2.f25229m;
            if ((i13 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar2.f25229m = i13 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar2 = new a(dVar2);
            }
        } else {
            aVar2 = new a(dVar2);
        }
        Object obj = aVar2.f25227k;
        Object objE = Bb.b.e();
        int i14 = aVar2.f25229m;
        if (i14 == 0) {
            s.b(obj);
            jSONObjectD = dVar.d();
            q.d(jSONObjectD);
            secureRandom = new SecureRandom();
            str = i10 + " new messages";
            E8.b bVar = this.f25215b;
            aVar2.f25217a = this;
            aVar2.f25218b = dVar;
            aVar2.f25219c = aVar;
            aVar2.f25220d = jSONObjectD;
            aVar2.f25221e = secureRandom;
            aVar2.f25222f = "os_group_undefined";
            aVar2.f25223g = str;
            aVar2.f25224h = i10;
            aVar2.f25225i = i11;
            aVar2.f25226j = -718463522;
            aVar2.f25229m = 1;
            if (bVar.a(-718463522, "os_group_undefined", aVar2) == objE) {
                return objE;
            }
            dVar3 = this;
            str2 = "os_group_undefined";
            dVar4 = dVar;
            i12 = -718463522;
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i12 = aVar2.f25226j;
            i11 = aVar2.f25225i;
            i10 = aVar2.f25224h;
            String str3 = (String) aVar2.f25223g;
            str2 = (String) aVar2.f25222f;
            secureRandom = (SecureRandom) aVar2.f25221e;
            jSONObjectD = (JSONObject) aVar2.f25220d;
            com.onesignal.notifications.internal.display.impl.a aVar3 = (com.onesignal.notifications.internal.display.impl.a) aVar2.f25219c;
            dVar4 = (D8.d) aVar2.f25218b;
            dVar3 = (d) aVar2.f25217a;
            s.b(obj);
            str = str3;
            aVar = aVar3;
        }
        PendingIntent pendingIntentA = aVar.a(secureRandom.nextInt(), dVar3.f(i12, aVar, jSONObjectD, str2));
        F8.a aVar4 = dVar3.f25216c;
        int iNextInt = secureRandom.nextInt();
        Intent intentPutExtra = dVar3.f25216c.i(0).putExtra("summary", str2);
        q.f(intentPutExtra, "putExtra(...)");
        PendingIntent pendingIntentC = aVar4.c(iNextInt, intentPutExtra);
        l.e eVarA = dVar3.f25216c.f(dVar4).a();
        if (dVar4.g() != null) {
            q.d(eVarA);
            eVarA.O(dVar4.g());
        }
        if (dVar4.f() != null) {
            q.d(eVarA);
            Integer numF = dVar4.f();
            q.d(numF);
            eVarA.s(numF.intValue());
        }
        q.d(eVarA);
        l.e eVarT = eVarA.p(pendingIntentA).t(pendingIntentC);
        Context contextG = dVar3.g();
        q.d(contextG);
        PackageManager packageManager = contextG.getPackageManager();
        Context contextG2 = dVar3.g();
        q.d(contextG2);
        eVarT.r(packageManager.getApplicationLabel(contextG2.getApplicationInfo())).q(str).D(i10).L(dVar3.f25216c.b()).A(dVar3.f25216c.d()).F(true).h(false).x(str2).z(true);
        try {
            eVarA.y(i11);
        } catch (Throwable unused) {
        }
        l.g gVar = new l.g();
        gVar.i(str);
        eVarA.P(gVar);
        Notification notificationD = eVarA.d();
        q.f(notificationD, "build(...)");
        Context contextG3 = dVar3.g();
        q.d(contextG3);
        p.i(contextG3).o(i12, notificationD);
        return H.f36859a;
    }

    @Override // F8.c
    public Object b(D8.d dVar, Ab.d dVar2) {
        Object objC = c(dVar, null, this.f25216c.e(), dVar2);
        return objC == Bb.b.e() ? objC : H.f36859a;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x0233 A[EDGE_INSN: B:115:0x0233->B:55:0x0233 BREAK  A[LOOP:0: B:35:0x01b9->B:53:0x022b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:39:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:41:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x01da  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:49:0x0214  */
    /* JADX WARN: Code duplicated, block: B:52:0x0227  */
    /* JADX WARN: Code duplicated, block: B:54:0x0230 A[PHI: r24 r26
      0x0230: PHI (r24v2 java.lang.String) = (r24v1 java.lang.String), (r24v3 java.lang.String) binds: [B:51:0x0225, B:41:0x01d7] A[DONT_GENERATE, DONT_INLINE]
      0x0230: PHI (r26v5 java.lang.Integer) = (r26v3 java.lang.Integer), (r26v6 java.lang.Integer) binds: [B:51:0x0225, B:41:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x024f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0256 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:66:0x028a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Instruction removed from duplicated block: B:46:0x01e3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:66:0x028a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // F8.c
    public Object c(D8.d dVar, com.onesignal.notifications.internal.display.impl.b.a aVar, int i10, Ab.d dVar2) {
        b bVar;
        com.onesignal.notifications.internal.display.impl.a aVar2;
        SecureRandom secureRandom;
        D8.d dVar3;
        com.onesignal.notifications.internal.display.impl.b.a aVar3;
        int i11;
        JSONObject jSONObject;
        boolean z10;
        PendingIntent pendingIntent;
        String str;
        d dVar4;
        PendingIntent pendingIntent2;
        com.onesignal.notifications.internal.display.impl.b.a aVar4;
        JSONObject jSONObject2;
        String str2;
        D8.d dVar5;
        com.onesignal.notifications.internal.display.impl.a aVar5;
        SecureRandom secureRandom2;
        Integer num;
        SecureRandom secureRandom3;
        D8.d dVar6;
        int i12;
        com.onesignal.notifications.internal.display.impl.a aVar6;
        com.onesignal.notifications.internal.display.impl.b.a aVar7;
        String str3;
        Integer num2;
        boolean z11;
        d dVar7;
        int i13;
        com.onesignal.notifications.internal.display.impl.b.a aVar8;
        ArrayList arrayList;
        Iterator it;
        String strC;
        String str4;
        Integer num3;
        PendingIntent pendingIntentA;
        Notification notificationD;
        String strE;
        String str5;
        String string;
        E8.b.C0043b c0043b;
        Integer num4;
        String strF;
        SpannableString spannableString;
        String str6;
        if (dVar2 instanceof b) {
            bVar = (b) dVar2;
            int i14 = bVar.f25243n;
            if ((i14 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f25243n = i14 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(dVar2);
            }
        } else {
            bVar = new b(dVar2);
        }
        Object objG = bVar.f25241l;
        Object objE = Bb.b.e();
        int i15 = bVar.f25243n;
        if (i15 == 0) {
            s.b(objG);
            boolean zL = dVar.l();
            JSONObject jSONObjectD = dVar.d();
            q.d(jSONObjectD);
            Context contextG = g();
            q.d(contextG);
            aVar2 = new com.onesignal.notifications.internal.display.impl.a(contextG);
            String strOptString = jSONObjectD.optString("grp", null);
            secureRandom = new SecureRandom();
            F8.a aVar9 = this.f25216c;
            int iNextInt = secureRandom.nextInt();
            Intent intentPutExtra = this.f25216c.i(0).putExtra("summary", strOptString);
            q.f(intentPutExtra, "putExtra(...)");
            PendingIntent pendingIntentC = aVar9.c(iNextInt, intentPutExtra);
            E8.b bVar2 = this.f25215b;
            q.d(strOptString);
            bVar.f25230a = this;
            dVar3 = dVar;
            bVar.f25231b = dVar3;
            aVar3 = aVar;
            bVar.f25232c = aVar3;
            bVar.f25233d = jSONObjectD;
            bVar.f25234e = aVar2;
            bVar.f25235f = strOptString;
            bVar.f25236g = secureRandom;
            bVar.f25237h = pendingIntentC;
            i11 = i10;
            bVar.f25239j = i11;
            bVar.f25240k = zL;
            bVar.f25243n = 1;
            Object objI = bVar2.i(strOptString, true, bVar);
            if (objI != objE) {
                jSONObject = jSONObjectD;
                z10 = zL;
                objG = objI;
                pendingIntent = pendingIntentC;
                str = strOptString;
                dVar4 = this;
            }
            return objE;
        }
        if (i15 == 1) {
            z10 = bVar.f25240k;
            int i16 = bVar.f25239j;
            PendingIntent pendingIntent3 = (PendingIntent) bVar.f25237h;
            secureRandom = (SecureRandom) bVar.f25236g;
            str = (String) bVar.f25235f;
            com.onesignal.notifications.internal.display.impl.a aVar10 = (com.onesignal.notifications.internal.display.impl.a) bVar.f25234e;
            JSONObject jSONObject3 = (JSONObject) bVar.f25233d;
            aVar3 = (com.onesignal.notifications.internal.display.impl.b.a) bVar.f25232c;
            D8.d dVar8 = (D8.d) bVar.f25231b;
            d dVar9 = (d) bVar.f25230a;
            s.b(objG);
            i11 = i16;
            aVar2 = aVar10;
            pendingIntent = pendingIntent3;
            dVar4 = dVar9;
            jSONObject = jSONObject3;
            dVar3 = dVar8;
        } else {
            if (i15 == 2) {
                z10 = bVar.f25240k;
                i12 = bVar.f25239j;
                num2 = (Integer) bVar.f25238i;
                pendingIntent = (PendingIntent) bVar.f25237h;
                secureRandom3 = (SecureRandom) bVar.f25236g;
                str3 = (String) bVar.f25235f;
                aVar6 = (com.onesignal.notifications.internal.display.impl.a) bVar.f25234e;
                jSONObject = (JSONObject) bVar.f25233d;
                aVar7 = (com.onesignal.notifications.internal.display.impl.b.a) bVar.f25232c;
                dVar6 = (D8.d) bVar.f25231b;
                dVar4 = (d) bVar.f25230a;
                s.b(objG);
                aVar4 = aVar7;
                num = num2;
                secureRandom2 = secureRandom3;
                aVar5 = aVar6;
                i11 = i12;
                pendingIntent2 = pendingIntent;
                str2 = str3;
                jSONObject2 = jSONObject;
                dVar5 = dVar6;
                E8.b bVar3 = dVar4.f25215b;
                q.d(str2);
                bVar.f25230a = dVar4;
                bVar.f25231b = dVar5;
                bVar.f25232c = aVar4;
                bVar.f25233d = jSONObject2;
                bVar.f25234e = aVar5;
                bVar.f25235f = str2;
                bVar.f25236g = secureRandom2;
                bVar.f25237h = pendingIntent2;
                bVar.f25238i = num;
                bVar.f25239j = i11;
                bVar.f25240k = z10;
                bVar.f25243n = 3;
                objG = bVar3.g(str2, bVar);
                if (objG != objE) {
                    z11 = z10;
                    dVar7 = dVar4;
                    i13 = i11;
                    aVar8 = aVar4;
                }
                return objE;
            }
            if (i15 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean z12 = bVar.f25240k;
            i13 = bVar.f25239j;
            num = (Integer) bVar.f25238i;
            pendingIntent2 = (PendingIntent) bVar.f25237h;
            secureRandom2 = (SecureRandom) bVar.f25236g;
            str2 = (String) bVar.f25235f;
            aVar5 = (com.onesignal.notifications.internal.display.impl.a) bVar.f25234e;
            jSONObject2 = (JSONObject) bVar.f25233d;
            aVar8 = (com.onesignal.notifications.internal.display.impl.b.a) bVar.f25232c;
            dVar5 = (D8.d) bVar.f25231b;
            dVar7 = (d) bVar.f25230a;
            s.b(objG);
            z11 = z12;
        }
        arrayList = new ArrayList();
        it = ((List) objG).iterator();
        strC = null;
        while (true) {
            str4 = "";
            if (!it.hasNext()) {
                break;
            }
            c0043b = (E8.b.C0043b) it.next();
            Iterator it2 = it;
            if (z11 == 0) {
                num4 = num;
                if (c0043b.a() == dVar5.a()) {
                    str6 = strC;
                }
                strC = str6;
                it = it2;
                num = num4;
            } else {
                num4 = num;
            }
            strF = c0043b.f();
            if (strF != null) {
                str4 = strF + ' ';
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str4);
            str6 = strC;
            sb2.append(c0043b.e());
            spannableString = new SpannableString(sb2.toString());
            if (str4.length() > 0) {
                spannableString.setSpan(new StyleSpan(1), 0, str4.length(), 0);
            }
            arrayList.add(spannableString);
            if (str6 == null) {
                strC = c0043b.c();
            } else {
                strC = str6;
            }
            it = it2;
            num = num4;
        }
        num3 = num;
        int iNextInt2 = secureRandom2.nextInt();
        q.d(num3);
        int iIntValue = num3.intValue();
        q.d(str2);
        pendingIntentA = aVar5.a(iNextInt2, dVar7.f(iIntValue, aVar5, jSONObject2, str2));
        if ((z11 != 0 || arrayList.size() <= 1) && (z11 != 0 || arrayList.size() <= 0)) {
            q.d(aVar8);
            l.e eVarA = aVar8.a();
            q.d(eVarA);
            eVarA.f12770b.clear();
            dVar7.f25216c.j(jSONObject2, aVar5, eVarA, num3.intValue(), str2);
            eVarA.p(pendingIntentA).t(pendingIntent2).F(z11).h(false).x(str2).z(true);
            try {
                eVarA.y(i13);
            } catch (Throwable unused) {
            }
            notificationD = eVarA.d();
            q.f(notificationD, "build(...)");
            dVar7.f25216c.g(aVar8, notificationD);
        } else {
            int size = arrayList.size() + (!z11);
            String strM = com.onesignal.common.d.m(jSONObject2, "grp_msg");
            if (strM != null) {
                strE = m.E(strM, "$[notif_count]", "" + size, false, 4, null);
                if (strE == null) {
                    strE = size + " new messages";
                }
            } else {
                strE = size + " new messages";
            }
            l.e eVarA2 = dVar7.f25216c.f(dVar5).a();
            if (z11 != 0) {
                dVar7.f25216c.h(eVarA2);
            } else {
                if (dVar5.g() != null) {
                    q.d(eVarA2);
                    eVarA2.O(dVar5.g());
                }
                if (dVar5.f() != null) {
                    q.d(eVarA2);
                    Integer numF = dVar5.f();
                    q.d(numF);
                    eVarA2.s(numF.intValue());
                }
            }
            q.d(eVarA2);
            l.e eVarT = eVarA2.p(pendingIntentA).t(pendingIntent2);
            Context contextG2 = dVar7.g();
            q.d(contextG2);
            PackageManager packageManager = contextG2.getPackageManager();
            Context contextG3 = dVar7.g();
            q.d(contextG3);
            eVarT.r(packageManager.getApplicationLabel(contextG3.getApplicationInfo())).q(strE).D(size).L(dVar7.f25216c.b()).A(dVar7.f25216c.d()).F(z11).h(false).x(str2).z(true);
            try {
                eVarA2.y(i13);
            } catch (Throwable unused2) {
            }
            if (z11 == 0) {
                eVarA2.R(strE);
            }
            l.g gVar = new l.g();
            if (z11 == 0) {
                String strValueOf = dVar5.i() != null ? String.valueOf(dVar5.i()) : null;
                if (strValueOf == null) {
                    str5 = "";
                } else {
                    str5 = strValueOf + ' ';
                }
                CharSequence charSequenceC = dVar5.c();
                if (charSequenceC != null && (string = charSequenceC.toString()) != null) {
                    str4 = string;
                }
                SpannableString spannableString2 = new SpannableString(str5 + str4);
                if (str5.length() > 0) {
                    spannableString2.setSpan(new StyleSpan(1), 0, str5.length(), 0);
                }
                gVar.h(spannableString2);
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                gVar.h((SpannableString) it3.next());
            }
            gVar.i(strE);
            eVarA2.P(gVar);
            notificationD = eVarA2.d();
            q.f(notificationD, "build(...)");
        }
        Context contextG4 = dVar7.g();
        q.d(contextG4);
        p.i(contextG4).o(num3.intValue(), notificationD);
        return H.f36859a;
        Integer num5 = (Integer) objG;
        if (num5 == null) {
            Integer numC = kotlin.coroutines.jvm.internal.b.c(secureRandom.nextInt());
            E8.b bVar4 = dVar4.f25215b;
            int iIntValue2 = numC.intValue();
            q.d(str);
            bVar.f25230a = dVar4;
            bVar.f25231b = dVar3;
            bVar.f25232c = aVar3;
            bVar.f25233d = jSONObject;
            bVar.f25234e = aVar2;
            bVar.f25235f = str;
            bVar.f25236g = secureRandom;
            bVar.f25237h = pendingIntent;
            bVar.f25238i = numC;
            bVar.f25239j = i11;
            bVar.f25240k = z10;
            bVar.f25243n = 2;
            if (bVar4.a(iIntValue2, str, bVar) != objE) {
                D8.d dVar10 = dVar3;
                secureRandom3 = secureRandom;
                dVar6 = dVar10;
                i12 = i11;
                aVar6 = aVar2;
                aVar7 = aVar3;
                str3 = str;
                num2 = numC;
                aVar4 = aVar7;
                num = num2;
                secureRandom2 = secureRandom3;
                aVar5 = aVar6;
                i11 = i12;
                pendingIntent2 = pendingIntent;
                str2 = str3;
                jSONObject2 = jSONObject;
                dVar5 = dVar6;
                E8.b bVar5 = dVar4.f25215b;
                q.d(str2);
                bVar.f25230a = dVar4;
                bVar.f25231b = dVar5;
                bVar.f25232c = aVar4;
                bVar.f25233d = jSONObject2;
                bVar.f25234e = aVar5;
                bVar.f25235f = str2;
                bVar.f25236g = secureRandom2;
                bVar.f25237h = pendingIntent2;
                bVar.f25238i = num;
                bVar.f25239j = i11;
                bVar.f25240k = z10;
                bVar.f25243n = 3;
                objG = bVar5.g(str2, bVar);
                if (objG != objE) {
                    z11 = z10;
                    dVar7 = dVar4;
                    i13 = i11;
                    aVar8 = aVar4;
                    arrayList = new ArrayList();
                    it = ((List) objG).iterator();
                    strC = null;
                    while (true) {
                        str4 = "";
                        if (!it.hasNext()) {
                            break;
                            break;
                        }
                        c0043b = (E8.b.C0043b) it.next();
                        Iterator it4 = it;
                        if (z11 == 0) {
                            num4 = num;
                            if (c0043b.a() == dVar5.a()) {
                                str6 = strC;
                            }
                            strC = str6;
                            it = it4;
                            num = num4;
                        } else {
                            num4 = num;
                        }
                        strF = c0043b.f();
                        if (strF != null) {
                            str4 = strF + ' ';
                        }
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(str4);
                        str6 = strC;
                        sb3.append(c0043b.e());
                        spannableString = new SpannableString(sb3.toString());
                        if (str4.length() > 0) {
                            spannableString.setSpan(new StyleSpan(1), 0, str4.length(), 0);
                        }
                        arrayList.add(spannableString);
                        if (str6 == null) {
                            strC = c0043b.c();
                        } else {
                            strC = str6;
                        }
                        it = it4;
                        num = num4;
                    }
                    num3 = num;
                    int iNextInt3 = secureRandom2.nextInt();
                    q.d(num3);
                    int iIntValue3 = num3.intValue();
                    q.d(str2);
                    pendingIntentA = aVar5.a(iNextInt3, dVar7.f(iIntValue3, aVar5, jSONObject2, str2));
                    if (z11 != 0) {
                        q.d(aVar8);
                        l.e eVarA3 = aVar8.a();
                        q.d(eVarA3);
                        eVarA3.f12770b.clear();
                        dVar7.f25216c.j(jSONObject2, aVar5, eVarA3, num3.intValue(), str2);
                        eVarA3.p(pendingIntentA).t(pendingIntent2).F(z11).h(false).x(str2).z(true);
                        eVarA3.y(i13);
                        notificationD = eVarA3.d();
                        q.f(notificationD, "build(...)");
                        dVar7.f25216c.g(aVar8, notificationD);
                    } else {
                        q.d(aVar8);
                        l.e eVarA4 = aVar8.a();
                        q.d(eVarA4);
                        eVarA4.f12770b.clear();
                        dVar7.f25216c.j(jSONObject2, aVar5, eVarA4, num3.intValue(), str2);
                        eVarA4.p(pendingIntentA).t(pendingIntent2).F(z11).h(false).x(str2).z(true);
                        eVarA4.y(i13);
                        notificationD = eVarA4.d();
                        q.f(notificationD, "build(...)");
                        dVar7.f25216c.g(aVar8, notificationD);
                    }
                    Context contextG5 = dVar7.g();
                    q.d(contextG5);
                    p.i(contextG5).o(num3.intValue(), notificationD);
                    return H.f36859a;
                }
            }
        } else {
            pendingIntent2 = pendingIntent;
            aVar4 = aVar3;
            jSONObject2 = jSONObject;
            str2 = str;
            dVar5 = dVar3;
            aVar5 = aVar2;
            secureRandom2 = secureRandom;
            num = num5;
            E8.b bVar6 = dVar4.f25215b;
            q.d(str2);
            bVar.f25230a = dVar4;
            bVar.f25231b = dVar5;
            bVar.f25232c = aVar4;
            bVar.f25233d = jSONObject2;
            bVar.f25234e = aVar5;
            bVar.f25235f = str2;
            bVar.f25236g = secureRandom2;
            bVar.f25237h = pendingIntent2;
            bVar.f25238i = num;
            bVar.f25239j = i11;
            bVar.f25240k = z10;
            bVar.f25243n = 3;
            objG = bVar6.g(str2, bVar);
            if (objG != objE) {
                z11 = z10;
                dVar7 = dVar4;
                i13 = i11;
                aVar8 = aVar4;
                arrayList = new ArrayList();
                it = ((List) objG).iterator();
                strC = null;
                while (true) {
                    str4 = "";
                    if (!it.hasNext()) {
                        break;
                        break;
                    }
                    c0043b = (E8.b.C0043b) it.next();
                    Iterator it5 = it;
                    if (z11 == 0) {
                        num4 = num;
                        if (c0043b.a() == dVar5.a()) {
                            str6 = strC;
                        }
                        strC = str6;
                        it = it5;
                        num = num4;
                    } else {
                        num4 = num;
                    }
                    strF = c0043b.f();
                    if (strF != null) {
                        str4 = strF + ' ';
                    }
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str4);
                    str6 = strC;
                    sb4.append(c0043b.e());
                    spannableString = new SpannableString(sb4.toString());
                    if (str4.length() > 0) {
                        spannableString.setSpan(new StyleSpan(1), 0, str4.length(), 0);
                    }
                    arrayList.add(spannableString);
                    if (str6 == null) {
                        strC = c0043b.c();
                    } else {
                        strC = str6;
                    }
                    it = it5;
                    num = num4;
                }
                num3 = num;
                int iNextInt4 = secureRandom2.nextInt();
                q.d(num3);
                int iIntValue4 = num3.intValue();
                q.d(str2);
                pendingIntentA = aVar5.a(iNextInt4, dVar7.f(iIntValue4, aVar5, jSONObject2, str2));
                if (z11 != 0) {
                    q.d(aVar8);
                    l.e eVarA5 = aVar8.a();
                    q.d(eVarA5);
                    eVarA5.f12770b.clear();
                    dVar7.f25216c.j(jSONObject2, aVar5, eVarA5, num3.intValue(), str2);
                    eVarA5.p(pendingIntentA).t(pendingIntent2).F(z11).h(false).x(str2).z(true);
                    eVarA5.y(i13);
                    notificationD = eVarA5.d();
                    q.f(notificationD, "build(...)");
                    dVar7.f25216c.g(aVar8, notificationD);
                } else {
                    q.d(aVar8);
                    l.e eVarA6 = aVar8.a();
                    q.d(eVarA6);
                    eVarA6.f12770b.clear();
                    dVar7.f25216c.j(jSONObject2, aVar5, eVarA6, num3.intValue(), str2);
                    eVarA6.p(pendingIntentA).t(pendingIntent2).F(z11).h(false).x(str2).z(true);
                    eVarA6.y(i13);
                    notificationD = eVarA6.d();
                    q.f(notificationD, "build(...)");
                    dVar7.f25216c.g(aVar8, notificationD);
                }
                Context contextG6 = dVar7.g();
                q.d(contextG6);
                p.i(contextG6).o(num3.intValue(), notificationD);
                return H.f36859a;
            }
        }
        return objE;
    }

    @Override // F8.c
    public void d(l.e eVar, com.onesignal.notifications.internal.display.impl.a intentGenerator, JSONObject gcmBundle, String group, int i10) {
        q.g(intentGenerator, "intentGenerator");
        q.g(gcmBundle, "gcmBundle");
        q.g(group, "group");
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt();
        Intent intentPutExtra = intentGenerator.b(i10).putExtra("onesignalData", gcmBundle.toString()).putExtra("grp", group);
        q.f(intentPutExtra, "putExtra(...)");
        PendingIntent pendingIntentA = intentGenerator.a(iNextInt, intentPutExtra);
        q.d(eVar);
        eVar.p(pendingIntentA);
        F8.a aVar = this.f25216c;
        int iNextInt2 = secureRandom.nextInt();
        Intent intentPutExtra2 = this.f25216c.i(i10).putExtra("grp", group);
        q.f(intentPutExtra2, "putExtra(...)");
        eVar.t(aVar.c(iNextInt2, intentPutExtra2));
        eVar.x(group);
        try {
            eVar.y(this.f25216c.e());
        } catch (Throwable unused) {
        }
    }

    @Override // F8.c
    public Notification e(D8.d notificationJob, l.e eVar) {
        q.g(notificationJob, "notificationJob");
        q.d(eVar);
        Notification notificationD = eVar.d();
        q.f(notificationD, "build(...)");
        return notificationD;
    }
}
