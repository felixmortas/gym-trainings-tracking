package p116i3;

import Ob.g;
import Ob.k;
import Rb.m;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.M;
import com.facebook.Q;
import io.sentry.SentryLockReason;
import io.sentry.protocol.Request;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p155l3.e;
import p286v4.C2315s;
import p286v4.Y;
import p293vb.o;
import p306wb.AbstractC2399p;
import p306wb.I;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f29508a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map f29509b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f29510c = AbstractC2399p.n(Request.JsonKeys.OTHER, "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f29511d = AbstractC2399p.n("none", SentryLockReason.JsonKeys.ADDRESS, "health");

    public enum a {
        MTML_INTEGRITY_DETECT,
        MTML_APP_EVENT_PREDICTION;

        /* JADX INFO: renamed from: i3.f$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C0557a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f29515a;

            static {
                int[] iArr = new int[a.values().length];
                try {
                    iArr[a.MTML_INTEGRITY_DETECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[a.MTML_APP_EVENT_PREDICTION.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f29515a = iArr;
            }
        }

        public final String b() {
            int i10 = C0557a.f29515a[ordinal()];
            if (i10 == 1) {
                return "integrity_detect";
            }
            if (i10 == 2) {
                return "app_event_pred";
            }
            throw new o();
        }

        public final String c() {
            int i10 = C0557a.f29515a[ordinal()];
            if (i10 == 1) {
                return "MTML_INTEGRITY_DETECT";
            }
            if (i10 == 2) {
                return "MTML_APP_EVENT_PRED";
            }
            throw new o();
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final a f29516i = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f29517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f29518b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f29519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f29520d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float[] f29521e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private File f29522f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p116i3.b f29523g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private Runnable f29524h;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private final void d(String str, int i10) {
                File[] fileArrListFiles;
                File fileA = j.a();
                if (fileA == null || (fileArrListFiles = fileA.listFiles()) == null || fileArrListFiles.length == 0) {
                    return;
                }
                String str2 = str + '_' + i10;
                for (File file : fileArrListFiles) {
                    String name = file.getName();
                    q.f(name, "name");
                    if (m.I(name, str, false, 2, null) && !m.I(name, str2, false, 2, null)) {
                        file.delete();
                    }
                }
            }

            private final void e(String str, String str2, h3.m.a aVar) {
                File file = new File(j.a(), str2);
                if (str == null || file.exists()) {
                    aVar.a(file);
                } else {
                    new p102h3.m(str, file, aVar).execute(new String[0]);
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void g(List slaves, File file) {
                q.g(slaves, "$slaves");
                q.g(file, "file");
                final p116i3.b bVarA = p116i3.b.f29494m.a(file);
                if (bVarA != null) {
                    Iterator it = slaves.iterator();
                    while (it.hasNext()) {
                        final b bVar = (b) it.next();
                        b.f29516i.e(bVar.e(), bVar.g() + '_' + bVar.h() + "_rule", new h3.m.a() { // from class: i3.h
                            @Override // h3.m.a
                            public final void a(File file2) {
                                f.b.a.h(bVar, bVarA, file2);
                            }
                        });
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void h(b slave, p116i3.b bVar, File file) {
                q.g(slave, "$slave");
                q.g(file, "file");
                slave.i(bVar);
                slave.k(file);
                Runnable runnable = slave.f29524h;
                if (runnable != null) {
                    runnable.run();
                }
            }

            public final b c(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return null;
                }
                try {
                    String useCase = jSONObject.getString("use_case");
                    String assetUri = jSONObject.getString("asset_uri");
                    String strOptString = jSONObject.optString("rules_uri", null);
                    int i10 = jSONObject.getInt("version_id");
                    float[] fArrD = f.d(f.f29508a, jSONObject.getJSONArray("thresholds"));
                    q.f(useCase, "useCase");
                    q.f(assetUri, "assetUri");
                    return new b(useCase, assetUri, strOptString, i10, fArrD);
                } catch (Exception unused) {
                    return null;
                }
            }

            public final void f(b master, final List slaves) {
                q.g(master, "master");
                q.g(slaves, "slaves");
                d(master.g(), master.h());
                e(master.b(), master.g() + '_' + master.h(), new h3.m.a() { // from class: i3.g
                    @Override // h3.m.a
                    public final void a(File file) {
                        f.b.a.g(slaves, file);
                    }
                });
            }

            private a() {
            }
        }

        public b(String useCase, String assetUri, String str, int i10, float[] fArr) {
            q.g(useCase, "useCase");
            q.g(assetUri, "assetUri");
            this.f29517a = useCase;
            this.f29518b = assetUri;
            this.f29519c = str;
            this.f29520d = i10;
            this.f29521e = fArr;
        }

        public final String b() {
            return this.f29518b;
        }

        public final p116i3.b c() {
            return this.f29523g;
        }

        public final File d() {
            return this.f29522f;
        }

        public final String e() {
            return this.f29519c;
        }

        public final float[] f() {
            return this.f29521e;
        }

        public final String g() {
            return this.f29517a;
        }

        public final int h() {
            return this.f29520d;
        }

        public final void i(p116i3.b bVar) {
            this.f29523g = bVar;
        }

        public final b j(Runnable runnable) {
            this.f29524h = runnable;
            return this;
        }

        public final void k(File file) {
            this.f29522f = file;
        }
    }

    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29525a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.MTML_APP_EVENT_PREDICTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.MTML_INTEGRITY_DETECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f29525a = iArr;
        }
    }

    private f() {
    }

    public static final /* synthetic */ float[] d(f fVar, JSONArray jSONArray) {
        if (A4.a.c(f.class)) {
            return null;
        }
        try {
            return fVar.o(jSONArray);
        } catch (Throwable th) {
            A4.a.b(th, f.class);
            return null;
        }
    }

    private final void e(JSONObject jSONObject) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    b bVarC = b.f29516i.c(jSONObject.getJSONObject(itKeys.next()));
                    if (bVarC != null) {
                        f29509b.put(bVarC.g(), bVarC);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public static final void f() {
        if (A4.a.c(f.class)) {
            return;
        }
        try {
            Y.F0(new Runnable() { // from class: i3.c
                @Override // java.lang.Runnable
                public final void run() {
                    f.g();
                }
            });
        } catch (Throwable th) {
            A4.a.b(th, f.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g() {
        if (A4.a.c(f.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = M.m().getSharedPreferences("com.facebook.internal.MODEL_STORE", 0);
            String string = sharedPreferences.getString("models", null);
            JSONObject jSONObject = (string == null || string.length() == 0) ? new JSONObject() : new JSONObject(string);
            long j10 = sharedPreferences.getLong("model_request_timestamp", 0L);
            if (!C2315s.g(C2315s.b.ModelRequest) || jSONObject.length() == 0 || !f29508a.n(j10)) {
                jSONObject = f29508a.k();
                if (jSONObject == null) {
                    return;
                } else {
                    sharedPreferences.edit().putString("models", jSONObject.toString()).putLong("model_request_timestamp", System.currentTimeMillis()).apply();
                }
            }
            f fVar = f29508a;
            fVar.e(jSONObject);
            fVar.h();
        } catch (Exception unused) {
        } catch (Throwable th) {
            A4.a.b(th, f.class);
        }
    }

    private final void h() {
        if (A4.a.c(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            String strB = null;
            int iMax = 0;
            for (Map.Entry entry : f29509b.entrySet()) {
                String str = (String) entry.getKey();
                b bVar = (b) entry.getValue();
                if (q.b(str, a.MTML_APP_EVENT_PREDICTION.c())) {
                    String strB2 = bVar.b();
                    int iMax2 = Math.max(iMax, bVar.h());
                    if (C2315s.g(C2315s.b.SuggestedEvents) && m()) {
                        arrayList.add(bVar.j(new Runnable() { // from class: i3.d
                            @Override // java.lang.Runnable
                            public final void run() {
                                f.i();
                            }
                        }));
                    }
                    strB = strB2;
                    iMax = iMax2;
                }
                if (q.b(str, a.MTML_INTEGRITY_DETECT.c())) {
                    strB = bVar.b();
                    iMax = Math.max(iMax, bVar.h());
                    if (C2315s.g(C2315s.b.IntelligentIntegrity)) {
                        arrayList.add(bVar.j(new Runnable() { // from class: i3.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                f.j();
                            }
                        }));
                    }
                }
            }
            if (strB == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            b.f29516i.f(new b("MTML", strB, null, iMax, null), arrayList);
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i() {
        if (A4.a.c(f.class)) {
            return;
        }
        try {
            e.b();
        } catch (Throwable th) {
            A4.a.b(th, f.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j() {
        if (A4.a.c(f.class)) {
            return;
        }
        try {
            p088g3.c.a();
        } catch (Throwable th) {
            A4.a.b(th, f.class);
        }
    }

    private final JSONObject k() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("fields", TextUtils.join(com.amazon.a.a.o.b.f.f17904a, new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
            Q qX = Q.f19280n.x(null, "app/model_asset", null);
            qX.J(bundle);
            JSONObject jSONObjectC = qX.k().c();
            if (jSONObjectC == null) {
                return null;
            }
            return p(jSONObjectC);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final File l(a task) {
        if (A4.a.c(f.class)) {
            return null;
        }
        try {
            q.g(task, "task");
            b bVar = (b) f29509b.get(task.c());
            if (bVar == null) {
                return null;
            }
            return bVar.d();
        } catch (Throwable th) {
            A4.a.b(th, f.class);
            return null;
        }
    }

    private final boolean m() {
        if (A4.a.c(this)) {
            return false;
        }
        try {
            Locale localeO = Y.O();
            if (localeO == null) {
                return true;
            }
            String language = localeO.getLanguage();
            q.f(language, "locale.language");
            return m.N(language, "en", false, 2, null);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final boolean n(long j10) {
        if (A4.a.c(this) || j10 == 0) {
            return false;
        }
        try {
            return System.currentTimeMillis() - j10 < 259200000;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return false;
        }
    }

    private final float[] o(JSONArray jSONArray) {
        if (A4.a.c(this) || jSONArray == null) {
            return null;
        }
        try {
            float[] fArr = new float[jSONArray.length()];
            int length = jSONArray.length();
            for (int i10 = 0; i10 < length; i10++) {
                try {
                    String string = jSONArray.getString(i10);
                    q.f(string, "jsonArray.getString(i)");
                    fArr[i10] = Float.parseFloat(string);
                } catch (JSONException unused) {
                }
            }
            return fArr;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final JSONObject p(JSONObject jSONObject) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                for (int i10 = 0; i10 < length; i10++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i10);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final String[] q(a task, float[][] denses, String[] texts) {
        p116i3.b bVarC;
        if (A4.a.c(f.class)) {
            return null;
        }
        try {
            q.g(task, "task");
            q.g(denses, "denses");
            q.g(texts, "texts");
            b bVar = (b) f29509b.get(task.c());
            if (bVar != null && (bVarC = bVar.c()) != null) {
                float[] fArrF = bVar.f();
                int length = texts.length;
                int length2 = denses[0].length;
                p116i3.a aVar = new p116i3.a(new int[]{length, length2});
                for (int i10 = 0; i10 < length; i10++) {
                    System.arraycopy(denses[i10], 0, aVar.a(), i10 * length2, length2);
                }
                p116i3.a aVarB = bVarC.b(aVar, texts, task.b());
                if (aVarB != null && fArrF != null && aVarB.a().length != 0 && fArrF.length != 0) {
                    int i11 = c.f29525a[task.ordinal()];
                    if (i11 == 1) {
                        return f29508a.s(aVarB, fArrF);
                    }
                    if (i11 == 2) {
                        return f29508a.r(aVarB, fArrF);
                    }
                    throw new o();
                }
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, f.class);
            return null;
        }
    }

    private final String[] r(p116i3.a aVar, float[] fArr) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            float[] fArrA = aVar.a();
            if (iB2 != fArr.length) {
                return null;
            }
            g gVarQ = k.q(0, iB);
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(gVarQ, 10));
            Iterator it = gVarQ.iterator();
            while (it.hasNext()) {
                int iB3 = ((I) it).b();
                Object obj = "none";
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrA[(iB3 * iB2) + i11] >= fArr[i10]) {
                        obj = f29511d.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final String[] s(p116i3.a aVar, float[] fArr) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            int iB = aVar.b(0);
            int iB2 = aVar.b(1);
            float[] fArrA = aVar.a();
            if (iB2 != fArr.length) {
                return null;
            }
            g gVarQ = k.q(0, iB);
            ArrayList arrayList = new ArrayList(AbstractC2399p.u(gVarQ, 10));
            Iterator it = gVarQ.iterator();
            while (it.hasNext()) {
                int iB3 = ((I) it).b();
                Object obj = Request.JsonKeys.OTHER;
                int length = fArr.length;
                int i10 = 0;
                int i11 = 0;
                while (i10 < length) {
                    int i12 = i11 + 1;
                    if (fArrA[(iB3 * iB2) + i11] >= fArr[i10]) {
                        obj = f29510c.get(i11);
                    }
                    i10++;
                    i11 = i12;
                }
                arrayList.add((String) obj);
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }
}
