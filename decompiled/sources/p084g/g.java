package p084g;

import Ob.k;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.c;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p293vb.w;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p084g.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f28243a = new a(null);

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(String[] input) {
            q.g(input, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
            q.f(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent a(Context context, String[] input) {
        q.g(context, "context");
        q.g(input, "input");
        return f28243a.a(input);
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public p084g.a.C0543a b(Context context, String[] input) {
        q.g(context, "context");
        q.g(input, "input");
        if (input.length == 0) {
            return new p084g.a.C0543a(L.h());
        }
        for (String str : input) {
            if (c.a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(k.d(L.e(input.length), 16));
        for (String str2 : input) {
            p293vb.q qVarA = w.a(str2, Boolean.TRUE);
            linkedHashMap.put(qVarA.c(), qVarA.d());
        }
        return new p084g.a.C0543a(linkedHashMap);
    }

    @Override // p084g.a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map c(int i10, Intent intent) {
        if (i10 != -1) {
            return L.h();
        }
        if (intent == null) {
            return L.h();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return L.h();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i11 == 0));
        }
        return L.v(AbstractC2399p.K0(AbstractC2392i.z(stringArrayExtra), arrayList));
    }
}
