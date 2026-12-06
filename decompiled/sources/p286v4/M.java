package p286v4;

import F4.EnumC0751e;
import F4.H;
import Rb.m;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import app.notifee.core.event.LogEvent;
import com.facebook.B;
import com.facebook.C1512z;
import io.sentry.protocol.App;
import io.sentry.protocol.SentryThread;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import p306wb.AbstractC2392i;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f36479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f36480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f36481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f36482d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f36483e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final AtomicBoolean f36484f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Integer[] f36485g;

    private static final class a extends e {
        @Override // v4.M.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // v4.M.e
        public String d() {
            return "com.facebook.arstudio.player";
        }

        public Void g() {
            return null;
        }
    }

    private static final class b extends e {
        @Override // v4.M.e
        public String c() {
            return "com.instagram.platform.AppAuthorizeActivity";
        }

        @Override // v4.M.e
        public String d() {
            return "com.instagram.android";
        }

        @Override // v4.M.e
        public String e() {
            return "token,signed_request,graph_domain,granted_scopes";
        }
    }

    private static final class c extends e {
        private final boolean g() {
            return com.facebook.M.m().getApplicationInfo().targetSdkVersion >= 30;
        }

        @Override // v4.M.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // v4.M.e
        public String d() {
            return "com.facebook.katana";
        }

        @Override // v4.M.e
        public void f() {
            if (g()) {
                Log.w(M.c(), "Apps that target Android API 30+ (Android 11+) cannot call Facebook native apps unless the package visibility needs are declared. Please follow https://developers.facebook.com/docs/android/troubleshooting/#faq_267321845055988 to make the declaration.");
            }
        }
    }

    private static final class d extends e {
        @Override // v4.M.e
        public /* bridge */ /* synthetic */ String c() {
            return (String) g();
        }

        @Override // v4.M.e
        public String d() {
            return "com.facebook.orca";
        }

        public Void g() {
            return null;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f36487c = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f36488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f36489b;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final f a(e eVar, int i10) {
                f fVar = new f(null);
                fVar.f36488a = eVar;
                fVar.f36489b = i10;
                return fVar;
            }

            public final f b() {
                f fVar = new f(null);
                fVar.f36489b = -1;
                return fVar;
            }

            private a() {
            }
        }

        public /* synthetic */ f(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final e c() {
            return this.f36488a;
        }

        public final int d() {
            return this.f36489b;
        }

        private f() {
        }
    }

    private static final class g extends e {
        @Override // v4.M.e
        public String c() {
            return "com.facebook.katana.ProxyAuth";
        }

        @Override // v4.M.e
        public String d() {
            return "com.facebook.wakizashi";
        }
    }

    static {
        M m10 = new M();
        f36479a = m10;
        f36480b = M.class.getName();
        f36481c = m10.f();
        f36482d = m10.e();
        f36483e = m10.d();
        f36484f = new AtomicBoolean(false);
        f36485g = new Integer[]{20210906, 20171115, 20170417, 20170411, 20170213, 20161017, 20160327, 20150702, 20150401, 20141218, 20141107, 20141028, 20141001, 20140701, 20140324, 20140313, 20140204, 20131107, 20131024, 20130618, 20130502, 20121101};
    }

    private M() {
    }

    public static final Bundle A(Intent intent) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(intent, "intent");
            return !E(B(intent)) ? intent.getExtras() : intent.getBundleExtra("com.facebook.platform.protocol.METHOD_ARGS");
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final int B(Intent intent) {
        if (A4.a.c(M.class)) {
            return 0;
        }
        try {
            q.g(intent, "intent");
            return intent.getIntExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", 0);
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return 0;
        }
    }

    public static final Bundle C(Intent resultIntent) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(resultIntent, "resultIntent");
            int iB = B(resultIntent);
            Bundle extras = resultIntent.getExtras();
            if (E(iB) && extras != null) {
                return extras.getBundle("com.facebook.platform.protocol.RESULT_ARGS");
            }
            return extras;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final boolean D(Intent resultIntent) {
        if (A4.a.c(M.class)) {
            return false;
        }
        try {
            q.g(resultIntent, "resultIntent");
            Bundle bundleS = s(resultIntent);
            return bundleS != null ? bundleS.containsKey(LogEvent.LEVEL_ERROR) : resultIntent.hasExtra("com.facebook.platform.status.ERROR_TYPE");
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return false;
        }
    }

    public static final boolean E(int i10) {
        if (A4.a.c(M.class)) {
            return false;
        }
        try {
            return AbstractC2392i.x(f36485g, Integer.valueOf(i10)) && i10 >= 20140701;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return false;
        }
    }

    public static final void F(Intent intent, String str, String str2, int i10, Bundle bundle) {
        if (A4.a.c(M.class)) {
            return;
        }
        try {
            q.g(intent, "intent");
            String strN = com.facebook.M.n();
            String strO = com.facebook.M.o();
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", i10).putExtra("com.facebook.platform.protocol.PROTOCOL_ACTION", str2).putExtra("com.facebook.platform.extra.APPLICATION_ID", strN);
            if (!E(i10)) {
                intent.putExtra("com.facebook.platform.protocol.CALL_ID", str);
                if (!Y.e0(strO)) {
                    intent.putExtra("com.facebook.platform.extra.APPLICATION_NAME", strO);
                }
                if (bundle != null) {
                    intent.putExtras(bundle);
                    return;
                }
                return;
            }
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", str);
            Y.t0(bundle2, App.JsonKeys.APP_NAME, strO);
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle == null) {
                bundle = new Bundle();
            }
            intent.putExtra("com.facebook.platform.protocol.METHOD_ARGS", bundle);
        } catch (Throwable th) {
            A4.a.b(th, M.class);
        }
    }

    public static final void G() {
        if (A4.a.c(M.class)) {
            return;
        }
        try {
            if (f36484f.compareAndSet(false, true)) {
                com.facebook.M.u().execute(new Runnable() { // from class: v4.L
                    @Override // java.lang.Runnable
                    public final void run() {
                        M.H();
                    }
                });
            }
        } catch (Throwable th) {
            A4.a.b(th, M.class);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H() {
        if (A4.a.c(M.class)) {
            return;
        }
        try {
            try {
                Iterator it = f36481c.iterator();
                while (it.hasNext()) {
                    ((e) it.next()).a(true);
                }
                f36484f.set(false);
            } catch (Throwable th) {
                f36484f.set(false);
                throw th;
            }
        } catch (Throwable th2) {
            A4.a.b(th2, M.class);
        }
    }

    public static final Intent I(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveActivity;
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(context, "context");
            if (intent == null || (resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0)) == null) {
                return null;
            }
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            q.f(str, "resolveInfo.activityInfo.packageName");
            if (C2313p.a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final Intent J(Context context, Intent intent, e eVar) {
        ResolveInfo resolveInfoResolveService;
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(context, "context");
            if (intent == null || (resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0)) == null) {
                return null;
            }
            String str = resolveInfoResolveService.serviceInfo.packageName;
            q.f(str, "resolveInfo.serviceInfo.packageName");
            if (C2313p.a(context, str)) {
                return intent;
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final /* synthetic */ TreeSet b(M m10, e eVar) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            return m10.r(eVar);
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final /* synthetic */ String c() {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            return f36480b;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    private final Map d() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            arrayList.add(new d());
            List list = f36481c;
            map.put("com.facebook.platform.action.request.OGACTIONPUBLISH_DIALOG", list);
            map.put("com.facebook.platform.action.request.FEED_DIALOG", list);
            map.put("com.facebook.platform.action.request.LIKE_DIALOG", list);
            map.put("com.facebook.platform.action.request.APPINVITES_DIALOG", list);
            map.put("com.facebook.platform.action.request.MESSAGE_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.OGMESSAGEPUBLISH_DIALOG", arrayList);
            map.put("com.facebook.platform.action.request.CAMERA_EFFECT", f36482d);
            map.put("com.facebook.platform.action.request.SHARE_STORY", list);
            return map;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final List e() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            ArrayList arrayListG = AbstractC2399p.g(new a());
            arrayListG.addAll(f());
            return arrayListG;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final List f() {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return AbstractC2399p.g(new c(), new g());
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final String g(String str) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            return "intent://" + str;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    private final Uri h(e eVar) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            Uri uri = Uri.parse("content://" + eVar.d() + ".provider.PlatformProvider/versions");
            q.f(uri, "parse(CONTENT_SCHEME + a…ATFORM_PROVIDER_VERSIONS)");
            return uri;
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final int i(TreeSet treeSet, int i10, int[] versionSpec) {
        if (A4.a.c(M.class)) {
            return 0;
        }
        try {
            q.g(versionSpec, "versionSpec");
            if (treeSet == null) {
                return -1;
            }
            int length = versionSpec.length - 1;
            Iterator itDescendingIterator = treeSet.descendingIterator();
            int iMax = -1;
            while (itDescendingIterator.hasNext()) {
                Integer fbAppVersion = (Integer) itDescendingIterator.next();
                q.f(fbAppVersion, "fbAppVersion");
                iMax = Math.max(iMax, fbAppVersion.intValue());
                while (length >= 0 && versionSpec[length] > fbAppVersion.intValue()) {
                    length--;
                }
                if (length < 0) {
                    return -1;
                }
                if (versionSpec[length] == fbAppVersion.intValue()) {
                    if (length % 2 != 0) {
                        break;
                    }
                    return Math.min(iMax, i10);
                }
            }
            return -1;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return 0;
        }
    }

    public static final Bundle j(C1512z c1512z) {
        if (A4.a.c(M.class) || c1512z == null) {
            return null;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putString("error_description", c1512z.toString());
            if (!(c1512z instanceof B)) {
                return bundle;
            }
            bundle.putString("error_type", "UserCanceled");
            return bundle;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final Intent k(Context context, String applicationId, Collection permissions, String e2e, boolean z10, boolean z11, EnumC0751e defaultAudience, String clientState, String authType, String str, boolean z12, boolean z13, boolean z14) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(context, "context");
            q.g(applicationId, "applicationId");
            q.g(permissions, "permissions");
            q.g(e2e, "e2e");
            q.g(defaultAudience, "defaultAudience");
            q.g(clientState, "clientState");
            q.g(authType, "authType");
            b bVar = new b();
            return I(context, m(f36479a, bVar, applicationId, permissions, e2e, z11, defaultAudience, clientState, authType, false, str, z12, H.INSTAGRAM, z13, z14, "", null, null, null, null, false, null, null, 3670016, null), bVar);
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    private final Intent l(e eVar, String str, Collection collection, String str2, boolean z10, EnumC0751e enumC0751e, String str3, String str4, boolean z11, String str5, boolean z12, H h10, boolean z13, boolean z14, String str6, String str7, String str8, String str9, String str10, boolean z15, String str11, String str12) {
        String strC;
        if (A4.a.c(this)) {
            return null;
        }
        if (str11 == null) {
            try {
                strC = eVar.c();
                if (strC == null) {
                    return null;
                }
            } catch (Throwable th) {
                A4.a.b(th, this);
                return null;
            }
        } else {
            strC = str11;
        }
        Intent intentPutExtra = new Intent().setClassName(eVar.d(), strC).putExtra("client_id", str);
        q.f(intentPutExtra, "Intent()\n            .se…PP_ID_KEY, applicationId)");
        intentPutExtra.putExtra("facebook_sdk_version", com.facebook.M.E());
        if (!Y.f0(collection)) {
            intentPutExtra.putExtra("scope", TextUtils.join(com.amazon.a.a.o.b.f.f17904a, collection));
        }
        if (!Y.e0(str2)) {
            intentPutExtra.putExtra("e2e", str2);
        }
        intentPutExtra.putExtra(SentryThread.JsonKeys.STATE, str3);
        intentPutExtra.putExtra("response_type", eVar.e());
        intentPutExtra.putExtra("nonce", str6);
        intentPutExtra.putExtra("return_scopes", com.amazon.a.a.o.b.af);
        if (z10) {
            intentPutExtra.putExtra("default_audience", enumC0751e.b());
        }
        intentPutExtra.putExtra("legacy_override", com.facebook.M.x());
        intentPutExtra.putExtra("auth_type", str4);
        if (z11) {
            intentPutExtra.putExtra("fail_on_logged_out", true);
        }
        intentPutExtra.putExtra("messenger_page_id", str5);
        intentPutExtra.putExtra("reset_messenger_state", z12);
        if (z13) {
            intentPutExtra.putExtra("fx_app", h10.toString());
        }
        if (z14) {
            intentPutExtra.putExtra("skip_dedupe", true);
        }
        if (z15) {
            intentPutExtra.putExtra("force_confirmation", true);
        }
        if (str9 != null && str9.length() != 0) {
            intentPutExtra.putExtra("https_redirect_uri", str9);
        } else if (str10 != null && str10.length() != 0) {
            intentPutExtra.putExtra("intent_uri_package_target", g(str10));
        }
        if (str12 != null && str12.length() != 0) {
            intentPutExtra.putExtra("android_sso_context", str12);
        }
        return intentPutExtra;
    }

    static /* synthetic */ Intent m(M m10, e eVar, String str, Collection collection, String str2, boolean z10, EnumC0751e enumC0751e, String str3, String str4, boolean z11, String str5, boolean z12, H h10, boolean z13, boolean z14, String str6, String str7, String str8, String str9, String str10, boolean z15, String str11, String str12, int i10, Object obj) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            return m10.l(eVar, str, collection, str2, z10, enumC0751e, str3, str4, z11, str5, z12, h10, z13, z14, str6, str7, str8, str9, str10, (i10 & 524288) != 0 ? false : z15, (i10 & 1048576) != 0 ? null : str11, (i10 & 2097152) != 0 ? null : str12);
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final Intent n(Context context, String str, String str2, f fVar, Bundle bundle) {
        e eVarC;
        Intent intentI;
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(context, "context");
            if (fVar == null || (eVarC = fVar.c()) == null || (intentI = I(context, new Intent().setAction("com.facebook.platform.PLATFORM_ACTIVITY").setPackage(eVarC.d()).addCategory("android.intent.category.DEFAULT"), eVarC)) == null) {
                return null;
            }
            F(intentI, str, str2, fVar.d(), bundle);
            return intentI;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final Intent o(Context context) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(context, "context");
            for (e eVar : f36481c) {
                Intent intentJ = J(context, new Intent("com.facebook.platform.PLATFORM_SERVICE").setPackage(eVar.d()).addCategory("android.intent.category.DEFAULT"), eVar);
                if (intentJ != null) {
                    return intentJ;
                }
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final Intent p(Intent requestIntent, Bundle bundle, C1512z c1512z) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(requestIntent, "requestIntent");
            UUID uuidT = t(requestIntent);
            if (uuidT == null) {
                return null;
            }
            Intent intent = new Intent();
            intent.putExtra("com.facebook.platform.protocol.PROTOCOL_VERSION", B(requestIntent));
            Bundle bundle2 = new Bundle();
            bundle2.putString("action_id", uuidT.toString());
            if (c1512z != null) {
                bundle2.putBundle(LogEvent.LEVEL_ERROR, j(c1512z));
            }
            intent.putExtra("com.facebook.platform.protocol.BRIDGE_ARGS", bundle2);
            if (bundle != null) {
                intent.putExtra("com.facebook.platform.protocol.RESULT_ARGS", bundle);
            }
            return intent;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final List q(Context context, String str, Collection collection, String str2, boolean z10, boolean z11, EnumC0751e enumC0751e, String str3, String str4, boolean z12, String str5, boolean z13, boolean z14, boolean z15, String str6, String str7, String str8, String str9, String str10, boolean z16, String str11) {
        List list;
        List list2 = null;
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            String applicationId = str;
            q.g(applicationId, "applicationId");
            Collection permissions = collection;
            q.g(permissions, "permissions");
            String e2e = str2;
            q.g(e2e, "e2e");
            EnumC0751e defaultAudience = enumC0751e;
            q.g(defaultAudience, "defaultAudience");
            String clientState = str3;
            q.g(clientState, "clientState");
            String authType = str4;
            q.g(authType, "authType");
            List list3 = f36481c;
            ArrayList arrayList = new ArrayList();
            Iterator it = list3.iterator();
            while (it.hasNext()) {
                ArrayList arrayList2 = arrayList;
                list = list2;
                try {
                    Intent intentM = m(f36479a, (e) it.next(), applicationId, permissions, e2e, z11, defaultAudience, clientState, authType, z12, str5, z13, H.FACEBOOK, z14, z15, str6, str7, str8, str9, str10, z16, null, str11, 1048576, null);
                    if (intentM != null) {
                        arrayList2.add(intentM);
                    }
                    applicationId = str;
                    permissions = collection;
                    e2e = str2;
                    defaultAudience = enumC0751e;
                    clientState = str3;
                    authType = str4;
                    arrayList = arrayList2;
                    list2 = list;
                } catch (Throwable th) {
                    th = th;
                    A4.a.b(th, M.class);
                    return list;
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            list = list2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[Catch: all -> 0x0091, TryCatch #1 {all -> 0x0091, blocks: (B:5:0x000c, B:39:0x0097, B:40:0x009a, B:34:0x008d), top: B:43:0x000c }] */
    /* JADX WARN: Code duplicated, block: B:53:? A[Catch: all -> 0x0091, SYNTHETIC, TRY_LEAVE, TryCatch #1 {all -> 0x0091, blocks: (B:5:0x000c, B:39:0x0097, B:40:0x009a, B:34:0x008d), top: B:43:0x000c }] */
    private final TreeSet r(e eVar) {
        Throwable th;
        Cursor cursor;
        ProviderInfo providerInfoResolveContentProvider;
        Cursor cursorQuery;
        if (A4.a.c(this)) {
            return null;
        }
        try {
            TreeSet treeSet = new TreeSet();
            ContentResolver contentResolver = com.facebook.M.m().getContentResolver();
            String[] strArr = {"version"};
            Uri uriH = h(eVar);
            try {
                try {
                    providerInfoResolveContentProvider = com.facebook.M.m().getPackageManager().resolveContentProvider(eVar.d() + ".provider.PlatformProvider", 0);
                } catch (RuntimeException e10) {
                    Log.e(f36480b, "Failed to query content resolver.", e10);
                    providerInfoResolveContentProvider = null;
                }
                if (providerInfoResolveContentProvider != null) {
                    try {
                        try {
                            cursorQuery = contentResolver.query(uriH, strArr, null, null, null);
                        } catch (NullPointerException unused) {
                            Log.e(f36480b, "Failed to query content resolver.");
                            cursorQuery = null;
                        }
                    } catch (IllegalArgumentException unused2) {
                        Log.e(f36480b, "Failed to query content resolver.");
                        cursorQuery = null;
                    } catch (SecurityException unused3) {
                        Log.e(f36480b, "Failed to query content resolver.");
                        cursorQuery = null;
                    }
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                treeSet.add(Integer.valueOf(cursorQuery.getInt(cursorQuery.getColumnIndex("version"))));
                            } catch (Throwable th2) {
                                cursor = cursorQuery;
                                th = th2;
                                if (cursor != null) {
                                    throw th;
                                }
                                cursor.close();
                                throw th;
                            }
                        }
                    }
                } else {
                    cursorQuery = null;
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return treeSet;
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
                if (cursor != null) {
                    throw th;
                }
                cursor.close();
                throw th;
            }
        } catch (Throwable th4) {
            A4.a.b(th4, this);
            return null;
        }
    }

    public static final Bundle s(Intent intent) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(intent, "intent");
            if (E(B(intent))) {
                return intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final UUID t(Intent intent) {
        String stringExtra;
        if (A4.a.c(M.class) || intent == null) {
            return null;
        }
        try {
            if (E(B(intent))) {
                Bundle bundleExtra = intent.getBundleExtra("com.facebook.platform.protocol.BRIDGE_ARGS");
                stringExtra = bundleExtra != null ? bundleExtra.getString("action_id") : null;
            } else {
                stringExtra = intent.getStringExtra("com.facebook.platform.protocol.CALL_ID");
            }
            if (stringExtra != null) {
                try {
                    return UUID.fromString(stringExtra);
                } catch (IllegalArgumentException e10) {
                    Y.m0(f36480b, "Failed to parse call ID from string: " + stringExtra, e10);
                }
            }
            return null;
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final Bundle u(Intent resultIntent) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(resultIntent, "resultIntent");
            if (!D(resultIntent)) {
                return null;
            }
            Bundle bundleS = s(resultIntent);
            return bundleS != null ? bundleS.getBundle(LogEvent.LEVEL_ERROR) : resultIntent.getExtras();
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final C1512z v(Bundle bundle) {
        if (A4.a.c(M.class) || bundle == null) {
            return null;
        }
        try {
            String string = bundle.getString("error_type");
            if (string == null) {
                string = bundle.getString("com.facebook.platform.status.ERROR_TYPE");
            }
            String string2 = bundle.getString("error_description");
            if (string2 == null) {
                string2 = bundle.getString("com.facebook.platform.status.ERROR_DESCRIPTION");
            }
            return (string == null || !m.x(string, "UserCanceled", true)) ? new C1512z(string2) : new B(string2);
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    public static final f w(String action, int[] versionSpec) {
        if (A4.a.c(M.class)) {
            return null;
        }
        try {
            q.g(action, "action");
            q.g(versionSpec, "versionSpec");
            List listK = (List) f36483e.get(action);
            if (listK == null) {
                listK = AbstractC2399p.k();
            }
            return f36479a.x(listK, versionSpec);
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return null;
        }
    }

    private final f x(List list, int[] iArr) {
        if (A4.a.c(this)) {
            return null;
        }
        try {
            G();
            if (list == null) {
                return f.f36487c.b();
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                e eVar = (e) it.next();
                int i10 = i(eVar.b(), z(), iArr);
                if (i10 != -1) {
                    return f.f36487c.a(eVar, i10);
                }
            }
            return f.f36487c.b();
        } catch (Throwable th) {
            A4.a.b(th, this);
            return null;
        }
    }

    public static final int y(int i10) {
        if (A4.a.c(M.class)) {
            return 0;
        }
        try {
            return f36479a.x(f36481c, new int[]{i10}).d();
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return 0;
        }
    }

    public static final int z() {
        if (A4.a.c(M.class)) {
            return 0;
        }
        try {
            return f36485g[0].intValue();
        } catch (Throwable th) {
            A4.a.b(th, M.class);
            return 0;
        }
    }

    public static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private TreeSet f36486a;

        /* JADX WARN: Code duplicated, block: B:12:0x0012 A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x0003, B:7:0x0009, B:13:0x001a, B:15:0x001e, B:17:0x0024, B:12:0x0012), top: B:22:0x0003 }] */
        public final synchronized void a(boolean z10) {
            if (z10) {
                this.f36486a = M.b(M.f36479a, this);
            } else {
                try {
                    TreeSet treeSet = this.f36486a;
                    if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                        this.f36486a = M.b(M.f36479a, this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            TreeSet treeSet2 = this.f36486a;
            if (treeSet2 == null || treeSet2.isEmpty()) {
                f();
            }
        }

        public final TreeSet b() {
            TreeSet treeSet = this.f36486a;
            if (treeSet == null || treeSet == null || treeSet.isEmpty()) {
                a(false);
            }
            return this.f36486a;
        }

        public abstract String c();

        public abstract String d();

        public String e() {
            return "id_token,token,signed_request,graph_domain";
        }

        public void f() {
        }
    }
}
