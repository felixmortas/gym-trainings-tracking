package com.onesignal.inAppMessages.internal.display.impl;

import Rb.m;
import Tb.AbstractC0928g;
import Tb.J;
import Tb.Y;
import android.app.Activity;
import android.os.Build;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.q;
import io.sentry.SentryLogEvent;
import java.util.Arrays;
import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.N;
import org.json.JSONException;
import org.json.JSONObject;
import p293vb.H;
import p293vb.s;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements L7.d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final a f24481n = new a(null);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f24482o = q.f23723a.a(24);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.onesignal.inAppMessages.internal.a f24483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f24484b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.onesignal.inAppMessages.internal.d f24485c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p093g8.b f24486d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final L7.f f24487e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p134j8.a f24488f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p041cc.a f24489g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private com.onesignal.inAppMessages.internal.display.impl.e f24490h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.onesignal.inAppMessages.internal.display.impl.c f24491i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f24492j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f24493k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f24494l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f24495m;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final class b {
        public b() {
        }

        private final c a(JSONObject jSONObject) {
            c cVar = c.FULL_SCREEN;
            try {
                if (jSONObject.has("displayLocation") && !kotlin.jvm.internal.q.b(jSONObject.get("displayLocation"), "")) {
                    String strOptString = jSONObject.optString("displayLocation", "FULL_SCREEN");
                    kotlin.jvm.internal.q.f(strOptString, "optString(...)");
                    Locale locale = Locale.getDefault();
                    kotlin.jvm.internal.q.f(locale, "getDefault(...)");
                    String upperCase = strOptString.toUpperCase(locale);
                    kotlin.jvm.internal.q.f(upperCase, "toUpperCase(...)");
                    return c.valueOf(upperCase);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            return cVar;
        }

        private final boolean b(JSONObject jSONObject) {
            try {
                return jSONObject.getBoolean("dragToDismissDisabled");
            } catch (JSONException unused) {
                return false;
            }
        }

        private final int c(JSONObject jSONObject) {
            try {
                j jVar = j.this;
                Activity activity = jVar.f24484b;
                JSONObject jSONObject2 = jSONObject.getJSONObject("pageMetaData");
                kotlin.jvm.internal.q.f(jSONObject2, "getJSONObject(...)");
                return jVar.A(activity, jSONObject2);
            } catch (JSONException unused) {
                return -1;
            }
        }

        private final void d(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObject2 = jSONObject.getJSONObject(SentryLogEvent.JsonKeys.BODY);
            kotlin.jvm.internal.q.d(jSONObject2);
            String strM = com.onesignal.common.d.m(jSONObject2, "id");
            j.this.f24495m = jSONObject2.getBoolean("close");
            if (j.this.f24483a.k()) {
                j.this.f24486d.c(j.this.f24483a, new com.onesignal.inAppMessages.internal.c(jSONObject2, j.this.f24488f));
            } else if (strM != null) {
                j.this.f24486d.E(j.this.f24483a, new com.onesignal.inAppMessages.internal.c(jSONObject2, j.this.f24488f));
            }
            if (j.this.f24495m) {
                j.this.r();
            }
        }

        private final void e(JSONObject jSONObject) {
            j.this.f24486d.M(j.this.f24483a, new com.onesignal.inAppMessages.internal.g(jSONObject));
        }

        private final void f(JSONObject jSONObject) {
            c cVarA = a(jSONObject);
            int iC = cVarA == c.FULL_SCREEN ? -1 : c(jSONObject);
            boolean zB = b(jSONObject);
            j.this.f24485c.i(cVarA);
            j.this.f24485c.j(iC);
            j.this.v(zB);
        }

        @JavascriptInterface
        public final void postMessage(String message) {
            com.onesignal.inAppMessages.internal.display.impl.c cVar;
            kotlin.jvm.internal.q.g(message, "message");
            try {
                com.onesignal.debug.internal.logging.a.d("OSJavaScriptInterface:postMessage: " + message, null, 2, null);
                JSONObject jSONObject = new JSONObject(message);
                String string = jSONObject.getString("type");
                if (string != null) {
                    switch (string.hashCode()) {
                        case -1484226720:
                            if (string.equals("page_change")) {
                                e(jSONObject);
                            }
                            break;
                        case -934437708:
                            string.equals("resize");
                            break;
                        case 42998156:
                            if (string.equals("rendering_complete")) {
                                f(jSONObject);
                            }
                            break;
                        case 1851145598:
                            if (string.equals("action_taken") && (cVar = j.this.f24491i) != null && !cVar.N()) {
                                d(jSONObject);
                            }
                            break;
                        default:
                            break;
                    }
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
        }
    }

    public enum c {
        TOP_BANNER,
        BOTTOM_BANNER,
        CENTER_MODAL,
        FULL_SCREEN;

        private static final /* synthetic */ EnumEntries $ENTRIES = Cb.a.a(a());

        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f24497a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.TOP_BANNER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.BOTTOM_BANNER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f24497a = iArr;
            }
        }

        public final boolean b() {
            int i10 = a.f24497a[ordinal()];
            return i10 == 1 || i10 == 2;
        }
    }

    static final class d extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24498a;

        d(Ab.d dVar) {
            super(1, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return j.this.new d(dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((d) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24498a;
            if (i10 == 0) {
                s.b(obj);
                j jVar = j.this;
                this.f24498a = 1;
                if (jVar.w(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    static final class e extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24500a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24501b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24503d;

        e(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24501b = obj;
            this.f24503d |= androidx.customview.widget.a.INVALID_ID;
            return j.this.t(this);
        }
    }

    static final class f extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24504a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f24506c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(int i10, Ab.d dVar) {
            super(1, dVar);
            this.f24506c = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return j.this.new f(this.f24506c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((f) create(dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Object objE = Bb.b.e();
            int i10 = this.f24504a;
            if (i10 == 0) {
                s.b(obj);
                j jVar = j.this;
                Integer numC = kotlin.coroutines.jvm.internal.b.c(this.f24506c);
                this.f24504a = 1;
                if (jVar.G(numC, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s.b(obj);
            }
            return H.f36859a;
        }
    }

    public static final class g implements com.onesignal.inAppMessages.internal.display.impl.c.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ j f24508b;

        g(j jVar) {
            this.f24508b = jVar;
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.c.b
        public void a() {
            j.this.f24486d.n(j.this.f24483a);
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.c.b
        public void b() {
            j.this.f24486d.r(j.this.f24483a);
            j.this.f24487e.i(this.f24508b);
        }

        @Override // com.onesignal.inAppMessages.internal.display.impl.c.b
        public void c() {
            j.this.f24486d.u(j.this.f24483a);
        }
    }

    static final class h extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24509a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f24510b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f24512d;

        h(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24510b = obj;
            this.f24512d |= androidx.customview.widget.a.INVALID_ID;
            return j.this.w(this);
        }
    }

    static final class i extends kotlin.coroutines.jvm.internal.l implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24513a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f24514b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f24515c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(String str, j jVar, Ab.d dVar) {
            super(1, dVar);
            this.f24514b = str;
            this.f24515c = jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Ab.d dVar) {
            return new i(this.f24514b, this.f24515c, dVar);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Ab.d dVar) {
            return ((i) create(dVar)).invokeSuspend(H.f36859a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        
            if (r6.G(null, r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0065, code lost:
        
            if (r6.G(r1, r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x0070, code lost:
        
            if (r6.t(r5) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
        
            return r0;
         */
        @Override // kotlin.coroutines.jvm.internal.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = Bb.b.e()
                int r1 = r5.f24513a
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L1e
                if (r1 == r4) goto L1a
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                goto L1a
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                p293vb.s.b(r6)
                goto L73
            L1e:
                p293vb.s.b(r6)
                java.lang.String r6 = r5.f24514b
                if (r6 != 0) goto L31
                com.onesignal.inAppMessages.internal.display.impl.j r6 = r5.f24515c
                r5.f24513a = r4
                r1 = 0
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.j.q(r6, r1, r5)
                if (r6 != r0) goto L73
                goto L72
            L31:
                com.onesignal.inAppMessages.internal.display.impl.j r1 = r5.f24515c
                java.lang.String r1 = com.onesignal.inAppMessages.internal.display.impl.j.f(r1)
                boolean r6 = kotlin.jvm.internal.q.b(r6, r1)
                if (r6 != 0) goto L68
                com.onesignal.inAppMessages.internal.display.impl.j r6 = r5.f24515c
                boolean r6 = com.onesignal.inAppMessages.internal.display.impl.j.e(r6)
                if (r6 != 0) goto L73
                com.onesignal.inAppMessages.internal.display.impl.j r6 = r5.f24515c
                com.onesignal.inAppMessages.internal.display.impl.c r6 = com.onesignal.inAppMessages.internal.display.impl.j.j(r6)
                if (r6 == 0) goto L59
                com.onesignal.inAppMessages.internal.display.impl.j r6 = r5.f24515c
                com.onesignal.inAppMessages.internal.display.impl.c r6 = com.onesignal.inAppMessages.internal.display.impl.j.j(r6)
                kotlin.jvm.internal.q.d(r6)
                r6.O()
            L59:
                com.onesignal.inAppMessages.internal.display.impl.j r6 = r5.f24515c
                java.lang.Integer r1 = com.onesignal.inAppMessages.internal.display.impl.j.g(r6)
                r5.f24513a = r3
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.j.q(r6, r1, r5)
                if (r6 != r0) goto L73
                goto L72
            L68:
                com.onesignal.inAppMessages.internal.display.impl.j r6 = r5.f24515c
                r5.f24513a = r2
                java.lang.Object r6 = com.onesignal.inAppMessages.internal.display.impl.j.c(r6, r5)
                if (r6 != r0) goto L73
            L72:
                return r0
            L73:
                vb.H r6 = p293vb.H.f36859a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.j.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.onesignal.inAppMessages.internal.display.impl.j$j, reason: collision with other inner class name */
    static final class C0426j extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24516a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24517b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24519d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24521f;

        C0426j(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24519d = obj;
            this.f24521f |= androidx.customview.widget.a.INVALID_ID;
            return j.this.F(null, null, false, this);
        }
    }

    static final class k extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f24522a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f24523b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f24524c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f24525d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        int f24527f;

        k(Ab.d dVar) {
            super(dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f24525d = obj;
            this.f24527f |= androidx.customview.widget.a.INVALID_ID;
            return j.this.G(null, this);
        }
    }

    static final class l extends kotlin.coroutines.jvm.internal.l implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f24528a;

        l(Ab.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Ab.d create(Object obj, Ab.d dVar) {
            return j.this.new l(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(J j10, Ab.d dVar) {
            return ((l) create(j10, dVar)).invokeSuspend(H.f36859a);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            Bb.b.e();
            if (this.f24528a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s.b(obj);
            int[] iArrB = q.f23723a.b(j.this.f24484b);
            N n10 = N.f30998a;
            String str = String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Arrays.copyOf(new Object[]{kotlin.coroutines.jvm.internal.b.c(iArrB[0]), kotlin.coroutines.jvm.internal.b.c(iArrB[1]), kotlin.coroutines.jvm.internal.b.c(iArrB[2]), kotlin.coroutines.jvm.internal.b.c(iArrB[3])}, 4));
            kotlin.jvm.internal.q.f(str, "format(...)");
            String str2 = String.format("setSafeAreaInsets(%s)", Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.q.f(str2, "format(...)");
            com.onesignal.inAppMessages.internal.display.impl.e eVar = j.this.f24490h;
            kotlin.jvm.internal.q.d(eVar);
            eVar.evaluateJavascript(str2, null);
            return H.f36859a;
        }
    }

    public j(com.onesignal.inAppMessages.internal.a message, Activity activity, com.onesignal.inAppMessages.internal.d messageContent, p093g8.b _lifecycle, L7.f _applicationService, p134j8.a _promptFactory) {
        kotlin.jvm.internal.q.g(message, "message");
        kotlin.jvm.internal.q.g(activity, "activity");
        kotlin.jvm.internal.q.g(messageContent, "messageContent");
        kotlin.jvm.internal.q.g(_lifecycle, "_lifecycle");
        kotlin.jvm.internal.q.g(_applicationService, "_applicationService");
        kotlin.jvm.internal.q.g(_promptFactory, "_promptFactory");
        this.f24483a = message;
        this.f24484b = activity;
        this.f24485c = messageContent;
        this.f24486d = _lifecycle;
        this.f24487e = _applicationService;
        this.f24488f = _promptFactory;
        this.f24489g = p041cc.c.b(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int A(Activity activity, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rect");
        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height", -1) : -1;
        if (iOptInt < 0) {
            com.onesignal.debug.internal.logging.a.x("pageRectToViewHeight could not get page height (missing/invalid 'rect.height'); snippet=" + s(jSONObject.toString()), null, 2, null);
            return -1;
        }
        int iA = q.f23723a.a(iOptInt);
        com.onesignal.debug.internal.logging.a.d("getPageHeightData:pxHeight: " + iA, null, 2, null);
        int iZ = z(activity);
        if (iA <= iZ) {
            return iA;
        }
        com.onesignal.debug.internal.logging.a.d("getPageHeightData:pxHeight is over screen max: " + iZ, null, 2, null);
        return iZ;
    }

    private final void D(com.onesignal.inAppMessages.internal.display.impl.c cVar) {
        this.f24491i = cVar;
    }

    private final void E(Activity activity) {
        com.onesignal.inAppMessages.internal.display.impl.e eVar = this.f24490h;
        kotlin.jvm.internal.q.d(eVar);
        eVar.layout(0, 0, y(activity), z(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0033, B:57:0x00f8, B:22:0x004b, B:52:0x00e5, B:54:0x00e9, B:25:0x0058, B:47:0x00d0, B:49:0x00d4, B:32:0x0085, B:34:0x0089, B:37:0x0094, B:39:0x00ac, B:41:0x00b6, B:43:0x00bc), top: B:62:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5 A[Catch: all -> 0x0038, PHI: r2 r10
      0x00e5: PHI (r2v7 com.onesignal.inAppMessages.internal.display.impl.j) = 
      (r2v6 com.onesignal.inAppMessages.internal.display.impl.j)
      (r2v6 com.onesignal.inAppMessages.internal.display.impl.j)
      (r2v13 com.onesignal.inAppMessages.internal.display.impl.j)
     binds: [B:48:0x00d2, B:50:0x00e2, B:22:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r10v4 cc.a) = (r10v3 cc.a), (r10v3 cc.a), (r10v13 cc.a) binds: [B:48:0x00d2, B:50:0x00e2, B:22:0x004b] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0033, B:57:0x00f8, B:22:0x004b, B:52:0x00e5, B:54:0x00e9, B:25:0x0058, B:47:0x00d0, B:49:0x00d4, B:32:0x0085, B:34:0x0089, B:37:0x0094, B:39:0x00ac, B:41:0x00b6, B:43:0x00bc), top: B:62:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0033, B:57:0x00f8, B:22:0x004b, B:52:0x00e5, B:54:0x00e9, B:25:0x0058, B:47:0x00d0, B:49:0x00d4, B:32:0x0085, B:34:0x0089, B:37:0x0094, B:39:0x00ac, B:41:0x00b6, B:43:0x00bc), top: B:62:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f5, code lost:
    
        if (r11.y(r0) == r1) goto L56;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object G(java.lang.Integer r10, Ab.d r11) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.j.G(java.lang.Integer, Ab.d):java.lang.Object");
    }

    private final Object H(Ab.d dVar) {
        Object objG = AbstractC0928g.g(Y.c(), new l(null), dVar);
        return objG == Bb.b.e() ? objG : H.f36859a;
    }

    private final String s(String str) {
        if (str == null || str.length() == 0) {
            return "<empty>";
        }
        String strD = m.D(m.D(str, '\n', ' ', false, 4, null), '\r', ' ', false, 4, null);
        if (strD.length() <= 200) {
            return strD;
        }
        return m.a1(strD, 200) + (char) 8230;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0092  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        if (G(null, r0) == r1) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(Ab.d r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.onesignal.inAppMessages.internal.display.impl.j.e
            if (r0 == 0) goto L13
            r0 = r8
            com.onesignal.inAppMessages.internal.display.impl.j$e r0 = (com.onesignal.inAppMessages.internal.display.impl.j.e) r0
            int r1 = r0.f24503d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f24503d = r1
            goto L18
        L13:
            com.onesignal.inAppMessages.internal.display.impl.j$e r0 = new com.onesignal.inAppMessages.internal.display.impl.j$e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f24501b
            java.lang.Object r1 = Bb.b.e()
            int r2 = r0.f24503d
            r3 = 3
            r4 = 1
            r5 = 2
            if (r2 == 0) goto L48
            if (r2 == r4) goto L44
            if (r2 == r5) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r0 = r0.f24500a
            com.onesignal.inAppMessages.internal.display.impl.j r0 = (com.onesignal.inAppMessages.internal.display.impl.j) r0
            p293vb.s.b(r8)
            goto L9e
        L34:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3c:
            java.lang.Object r2 = r0.f24500a
            com.onesignal.inAppMessages.internal.display.impl.j r2 = (com.onesignal.inAppMessages.internal.display.impl.j) r2
            p293vb.s.b(r8)
            goto L85
        L44:
            p293vb.s.b(r8)
            goto L6f
        L48:
            p293vb.s.b(r8)
            com.onesignal.inAppMessages.internal.display.impl.c r8 = r7.f24491i
            if (r8 != 0) goto L52
            vb.H r8 = p293vb.H.f36859a
            return r8
        L52:
            kotlin.jvm.internal.q.d(r8)
            com.onesignal.inAppMessages.internal.display.impl.j$c r8 = r8.J()
            com.onesignal.inAppMessages.internal.display.impl.j$c r2 = com.onesignal.inAppMessages.internal.display.impl.j.c.FULL_SCREEN
            r6 = 0
            if (r8 != r2) goto L72
            com.onesignal.inAppMessages.internal.d r8 = r7.f24485c
            boolean r8 = r8.g()
            if (r8 != 0) goto L72
            r0.f24503d = r4
            java.lang.Object r8 = r7.G(r6, r0)
            if (r8 != r1) goto L6f
            goto L9c
        L6f:
            vb.H r8 = p293vb.H.f36859a
            return r8
        L72:
            java.lang.String r8 = "In app message new activity, calculate height and show "
            com.onesignal.debug.internal.logging.a.d(r8, r6, r5, r6)
            L7.f r8 = r7.f24487e
            r0.f24500a = r7
            r0.f24503d = r5
            java.lang.Object r8 = r8.c(r0)
            if (r8 != r1) goto L84
            goto L9c
        L84:
            r2 = r7
        L85:
            android.app.Activity r8 = r2.f24484b
            r2.E(r8)
            com.onesignal.inAppMessages.internal.d r8 = r2.f24485c
            boolean r8 = r8.g()
            if (r8 == 0) goto L9f
            r0.f24500a = r2
            r0.f24503d = r3
            java.lang.Object r8 = r2.H(r0)
            if (r8 != r1) goto L9d
        L9c:
            return r1
        L9d:
            r0 = r2
        L9e:
            r2 = r0
        L9f:
            com.onesignal.inAppMessages.internal.display.impl.e r8 = r2.f24490h
            kotlin.jvm.internal.q.d(r8)
            com.onesignal.inAppMessages.internal.display.impl.i r0 = new com.onesignal.inAppMessages.internal.display.impl.i
            r0.<init>()
            java.lang.String r1 = "getPageMetaData()"
            r8.evaluateJavascript(r1, r0)
            vb.H r8 = p293vb.H.f36859a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.inAppMessages.internal.display.impl.j.t(Ab.d):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(j this$0, String str) {
        kotlin.jvm.internal.q.g(this$0, "this$0");
        if (str == null || m.b0(str) || kotlin.jvm.internal.q.b(str, "null")) {
            com.onesignal.debug.internal.logging.a.x("calculateHeightAndShowWebViewAfterNewActivity: empty/null page metadata from WebView; skipping height update", null, 2, null);
            return;
        }
        try {
            com.onesignal.common.threading.c.d(this$0.new f(this$0.A(this$0.f24484b, new JSONObject(str)), null));
        } catch (JSONException e10) {
            com.onesignal.debug.internal.logging.a.w("calculateHeightAndShowWebViewAfterNewActivity: could not parse page metadata; snippet=" + this$0.s(str), e10);
        }
    }

    private final void x() {
        if (com.onesignal.debug.internal.logging.a.a(Z7.b.DEBUG)) {
            WebView.setWebContentsDebuggingEnabled(true);
        }
    }

    private final int y(Activity activity) {
        if (this.f24485c.g()) {
            return q.f23723a.c(activity);
        }
        return q.f23723a.g(activity) - (f24482o * 2);
    }

    private final int z(Activity activity) {
        return q.f23723a.d(activity) - (this.f24485c.g() ? 0 : f24482o * 2);
    }

    public final void B(WebView webView) {
        kotlin.jvm.internal.q.g(webView, "webView");
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(false);
        settings.setAllowFileAccessFromFileURLs(false);
        settings.setAllowUniversalAccessFromFileURLs(false);
        settings.setMixedContentMode(1);
    }

    public final void C(com.onesignal.inAppMessages.internal.d content, Activity activity) {
        kotlin.jvm.internal.q.g(content, "content");
        kotlin.jvm.internal.q.g(activity, "activity");
        String strA = content.a();
        int[] iArrB = q.f23723a.b(activity);
        N n10 = N.f30998a;
        String str = String.format("{\n   top: %d,\n   bottom: %d,\n   right: %d,\n   left: %d,\n}", Arrays.copyOf(new Object[]{Integer.valueOf(iArrB[0]), Integer.valueOf(iArrB[1]), Integer.valueOf(iArrB[2]), Integer.valueOf(iArrB[3])}, 4));
        kotlin.jvm.internal.q.f(str, "format(...)");
        String str2 = String.format("\n\n<script>\n    setSafeAreaInsets(%s);\n</script>", Arrays.copyOf(new Object[]{str}, 1));
        kotlin.jvm.internal.q.f(str2, "format(...)");
        content.h(strA + str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(Activity activity, String str, boolean z10, Ab.d dVar) {
        C0426j c0426j;
        j jVar;
        if (dVar instanceof C0426j) {
            c0426j = (C0426j) dVar;
            int i10 = c0426j.f24521f;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                c0426j.f24521f = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                c0426j = new C0426j(dVar);
            }
        } else {
            c0426j = new C0426j(dVar);
        }
        Object obj = c0426j.f24519d;
        Object objE = Bb.b.e();
        int i11 = c0426j.f24521f;
        if (i11 == 0) {
            s.b(obj);
            x();
            com.onesignal.inAppMessages.internal.display.impl.e eVar = new com.onesignal.inAppMessages.internal.display.impl.e(activity);
            this.f24490h = eVar;
            kotlin.jvm.internal.q.d(eVar);
            eVar.setOverScrollMode(2);
            com.onesignal.inAppMessages.internal.display.impl.e eVar2 = this.f24490h;
            kotlin.jvm.internal.q.d(eVar2);
            eVar2.setVerticalScrollBarEnabled(false);
            com.onesignal.inAppMessages.internal.display.impl.e eVar3 = this.f24490h;
            kotlin.jvm.internal.q.d(eVar3);
            eVar3.setHorizontalScrollBarEnabled(false);
            com.onesignal.inAppMessages.internal.display.impl.e eVar4 = this.f24490h;
            kotlin.jvm.internal.q.d(eVar4);
            B(eVar4);
            com.onesignal.inAppMessages.internal.display.impl.e eVar5 = this.f24490h;
            kotlin.jvm.internal.q.d(eVar5);
            eVar5.addJavascriptInterface(new b(), "OSAndroid");
            if (z10) {
                com.onesignal.inAppMessages.internal.display.impl.e eVar6 = this.f24490h;
                kotlin.jvm.internal.q.d(eVar6);
                eVar6.setSystemUiVisibility(3074);
                if (Build.VERSION.SDK_INT >= 30) {
                    com.onesignal.inAppMessages.internal.display.impl.e eVar7 = this.f24490h;
                    kotlin.jvm.internal.q.d(eVar7);
                    eVar7.setFitsSystemWindows(false);
                }
            }
            this.f24486d.o(this.f24483a);
            L7.f fVar = this.f24487e;
            c0426j.f24516a = this;
            c0426j.f24517b = activity;
            c0426j.f24518c = str;
            c0426j.f24521f = 1;
            if (fVar.c(c0426j) == objE) {
                return objE;
            }
            jVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c0426j.f24518c;
            activity = (Activity) c0426j.f24517b;
            jVar = (j) c0426j.f24516a;
            s.b(obj);
        }
        jVar.E(activity);
        com.onesignal.inAppMessages.internal.display.impl.e eVar8 = jVar.f24490h;
        kotlin.jvm.internal.q.d(eVar8);
        eVar8.loadData(str, "text/html; charset=utf-8", "base64");
        return H.f36859a;
    }

    @Override // L7.d
    public void a(Activity activity) {
        kotlin.jvm.internal.q.g(activity, "activity");
        String str = this.f24492j;
        this.f24484b = activity;
        this.f24492j = activity.getLocalClassName();
        com.onesignal.debug.internal.logging.a.d("In app message activity available currentActivityName: " + this.f24492j + " lastActivityName: " + str, null, 2, null);
        com.onesignal.common.threading.c.e(new i(str, this, null));
    }

    @Override // L7.d
    public void onActivityStopped(Activity activity) {
        kotlin.jvm.internal.q.g(activity, "activity");
        com.onesignal.debug.internal.logging.a.d(m.f("\n            In app message activity stopped, cleaning views, currentActivityName: " + this.f24492j + "\n            activity: " + this.f24484b + "\n            messageView: " + this.f24491i + "\n            "), null, 2, null);
        if (this.f24491i == null || !kotlin.jvm.internal.q.b(activity.getLocalClassName(), this.f24492j)) {
            return;
        }
        com.onesignal.inAppMessages.internal.display.impl.c cVar = this.f24491i;
        kotlin.jvm.internal.q.d(cVar);
        cVar.O();
    }

    public final void r() {
        com.onesignal.common.threading.c.c(new d(null));
    }

    public final void v(boolean z10) {
        this.f24493k = Integer.valueOf(this.f24485c.d());
        boolean zF = AndroidUtils.f23642a.f(this.f24487e.g(), "com.onesignal.inAppMessageHideGrayOverlay");
        com.onesignal.inAppMessages.internal.display.impl.e eVar = this.f24490h;
        kotlin.jvm.internal.q.d(eVar);
        D(new com.onesignal.inAppMessages.internal.display.impl.c(eVar, this.f24485c, z10, zF));
        com.onesignal.inAppMessages.internal.display.impl.c cVar = this.f24491i;
        kotlin.jvm.internal.q.d(cVar);
        cVar.Q(new g(this));
        this.f24487e.k(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(Ab.d dVar) {
        h hVar;
        j jVar;
        if (dVar instanceof h) {
            hVar = (h) dVar;
            int i10 = hVar.f24512d;
            if ((i10 & androidx.customview.widget.a.INVALID_ID) != 0) {
                hVar.f24512d = i10 - androidx.customview.widget.a.INVALID_ID;
            } else {
                hVar = new h(dVar);
            }
        } else {
            hVar = new h(dVar);
        }
        Object obj = hVar.f24510b;
        Object objE = Bb.b.e();
        int i11 = hVar.f24512d;
        if (i11 == 0) {
            s.b(obj);
            com.onesignal.inAppMessages.internal.display.impl.c cVar = this.f24491i;
            if (cVar == null || this.f24494l) {
                return H.f36859a;
            }
            this.f24494l = true;
            this.f24486d.u(this.f24483a);
            hVar.f24509a = this;
            hVar.f24512d = 1;
            if (cVar.H(hVar) == objE) {
                return objE;
            }
            jVar = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jVar = (j) hVar.f24509a;
            s.b(obj);
        }
        jVar.f24494l = false;
        jVar.D(null);
        return H.f36859a;
    }
}
