package B4;

import Rb.j;
import com.facebook.M;
import com.facebook.Q;
import com.facebook.W;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import kotlin.jvm.internal.N;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p286v4.Y;
import p306wb.AbstractC2399p;
import p312x4.k;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f729a = new e();

    private e() {
    }

    public static final void d() {
        if (M.q()) {
            h();
        }
    }

    public static final File[] e() {
        File fileF = k.f();
        if (fileF == null) {
            return new File[0];
        }
        File[] fileArrListFiles = fileF.listFiles(new FilenameFilter() { // from class: B4.d
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return e.f(file, str);
            }
        });
        q.f(fileArrListFiles, "reportDir.listFiles { _,…OR_REPORT_PREFIX)))\n    }");
        return fileArrListFiles;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(File file, String name) {
        q.f(name, "name");
        N n10 = N.f30998a;
        String str = String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1));
        q.f(str, "format(format, *args)");
        return new j(str).d(name);
    }

    public static final void g(String str) {
        try {
            new a(str).e();
        } catch (Exception unused) {
        }
    }

    public static final void h() {
        if (Y.b0()) {
            return;
        }
        File[] fileArrE = e();
        final ArrayList arrayList = new ArrayList();
        for (File file : fileArrE) {
            a aVar = new a(file);
            if (aVar.d()) {
                arrayList.add(aVar);
            }
        }
        AbstractC2399p.x(arrayList, new Comparator() { // from class: B4.b
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.i((a) obj, (a) obj2);
            }
        });
        JSONArray jSONArray = new JSONArray();
        for (int i10 = 0; i10 < arrayList.size() && i10 < 1000; i10++) {
            jSONArray.put(arrayList.get(i10));
        }
        k.s("error_reports", jSONArray, new Q.b() { // from class: B4.c
            @Override // com.facebook.Q.b
            public final void a(W w10) {
                e.j(arrayList, w10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(a aVar, a o10) {
        q.f(o10, "o2");
        return aVar.b(o10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(ArrayList validReports, W response) {
        JSONObject jSONObjectD;
        q.g(validReports, "$validReports");
        q.g(response, "response");
        try {
            if (response.b() == null && (jSONObjectD = response.d()) != null && jSONObjectD.getBoolean(com.amazon.device.simplesignin.a.a.a.f18389s)) {
                Iterator it = validReports.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a();
                }
            }
        } catch (JSONException unused) {
        }
    }
}
