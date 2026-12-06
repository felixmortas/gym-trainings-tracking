package p046d3;

import Rb.m;
import V2.C1001e;
import android.adservices.common.AdData;
import android.adservices.common.AdSelectionSignals;
import android.adservices.common.AdTechIdentifier;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.OutcomeReceiver;
import android.util.Log;
import com.facebook.M;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.q;
import org.json.JSONException;
import org.json.JSONObject;
import p032c3.d;
import p293vb.H;
import p306wb.AbstractC2399p;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C f27446a = new C();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f27447b = "Fledge: " + C.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f27448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f27449d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static CustomAudienceManager f27450e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static p018b3.a f27451f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f27452g;

    public static final class a implements OutcomeReceiver {
        a() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onError(Exception error) {
            q.g(error, "error");
            Log.e(C.b(), error.toString());
            p018b3.a aVarA = C.a();
            if (aVarA == null) {
                q.v("gpsDebugLogger");
                aVarA = null;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", error.toString());
            H h10 = H.f36859a;
            aVarA.b("gps_pa_failed", bundle);
        }

        public void onResult(Object result) {
            q.g(result, "result");
            Log.i(C.b(), "Successfully joined custom audience");
            p018b3.a aVarA = C.a();
            if (aVarA == null) {
                q.v("gpsDebugLogger");
                aVarA = null;
            }
            aVarA.b("gps_pa_succeed", null);
        }
    }

    private C() {
    }

    public static final /* synthetic */ p018b3.a a() {
        if (A4.a.c(C.class)) {
            return null;
        }
        try {
            return f27451f;
        } catch (Throwable th) {
            A4.a.b(th, C.class);
            return null;
        }
    }

    public static final /* synthetic */ String b() {
        if (A4.a.c(C.class)) {
            return null;
        }
        try {
            return f27447b;
        } catch (Throwable th) {
            A4.a.b(th, C.class);
            return null;
        }
    }

    public static final void c() {
        String string;
        if (A4.a.c(C.class)) {
            return;
        }
        try {
            f27449d = true;
            Context contextM = M.m();
            f27451f = new p018b3.a(contextM);
            f27452g = "https://www." + M.v() + "/privacy_sandbox/pa/logic";
            p018b3.a aVar = null;
            try {
                try {
                    CustomAudienceManager customAudienceManager = CustomAudienceManager.get(contextM);
                    f27450e = customAudienceManager;
                    if (customAudienceManager != null) {
                        f27448c = true;
                    }
                    string = null;
                } catch (Exception e10) {
                    string = e10.toString();
                    Log.w(f27447b, "Failed to get CustomAudienceManager: " + e10);
                }
            } catch (Error e11) {
                string = e11.toString();
                Log.w(f27447b, "Failed to get CustomAudienceManager: " + e11);
            }
            if (f27448c) {
                return;
            }
            p018b3.a aVar2 = f27451f;
            if (aVar2 == null) {
                q.v("gpsDebugLogger");
            } else {
                aVar = aVar2;
            }
            Bundle bundle = new Bundle();
            bundle.putString("gps_pa_failed_reason", string);
            H h10 = H.f36859a;
            aVar.b("gps_pa_failed", bundle);
        } catch (Throwable th) {
            A4.a.b(th, C.class);
        }
    }

    private final void f(String str, String str2) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            String strG = g(str, str2);
            if (strG == null) {
                return;
            }
            p018b3.a aVar = null;
            try {
                OutcomeReceiver outcomeReceiverA = d.a(new a());
                q.a();
                AdData.Builder builderA = m.a();
                StringBuilder sb2 = new StringBuilder();
                String str3 = f27452g;
                if (str3 == null) {
                    q.v("baseUri");
                    str3 = null;
                }
                sb2.append(str3);
                sb2.append("/ad");
                Uri uri = Uri.parse(sb2.toString());
                q.c(uri, "Uri.parse(this)");
                AdData adDataBuild = builderA.setRenderUri(uri).setMetadata("{'isRealAd': false}").build();
                q.f(adDataBuild, "Builder()\n              …\n                .build()");
                r.a();
                TrustedBiddingData.Builder builderA2 = n.a();
                StringBuilder sb3 = new StringBuilder();
                String str4 = f27452g;
                if (str4 == null) {
                    q.v("baseUri");
                    str4 = null;
                }
                sb3.append(str4);
                sb3.append("?trusted_bidding");
                Uri uri2 = Uri.parse(sb3.toString());
                q.c(uri2, "Uri.parse(this)");
                TrustedBiddingData trustedBiddingDataBuild = builderA2.setTrustedBiddingUri(uri2).setTrustedBiddingKeys(AbstractC2399p.e("")).build();
                q.f(trustedBiddingDataBuild, "Builder()\n              …\n                .build()");
                s.a();
                CustomAudience.Builder buyer = o.a().setName(strG).setBuyer(AdTechIdentifier.fromString("facebook.com"));
                StringBuilder sb4 = new StringBuilder();
                String str5 = f27452g;
                if (str5 == null) {
                    q.v("baseUri");
                    str5 = null;
                }
                sb4.append(str5);
                sb4.append("?daily&app_id=");
                sb4.append(str);
                Uri uri3 = Uri.parse(sb4.toString());
                q.c(uri3, "Uri.parse(this)");
                CustomAudience.Builder dailyUpdateUri = buyer.setDailyUpdateUri(uri3);
                StringBuilder sb5 = new StringBuilder();
                String str6 = f27452g;
                if (str6 == null) {
                    q.v("baseUri");
                    str6 = null;
                }
                sb5.append(str6);
                sb5.append("?bidding");
                Uri uri4 = Uri.parse(sb5.toString());
                q.c(uri4, "Uri.parse(this)");
                CustomAudience customAudienceBuild = dailyUpdateUri.setBiddingLogicUri(uri4).setTrustedBiddingData(trustedBiddingDataBuild).setUserBiddingSignals(AdSelectionSignals.fromString("{}")).setAds(AbstractC2399p.e(adDataBuild)).build();
                q.f(customAudienceBuild, "Builder()\n              …(listOf(dummyAd)).build()");
                t.a();
                JoinCustomAudienceRequest joinCustomAudienceRequestBuild = p.a().setCustomAudience(customAudienceBuild).build();
                q.f(joinCustomAudienceRequestBuild, "Builder().setCustomAudience(ca).build()");
                CustomAudienceManager customAudienceManager = f27450e;
                if (customAudienceManager != null) {
                    customAudienceManager.joinCustomAudience(joinCustomAudienceRequestBuild, Executors.newSingleThreadExecutor(), outcomeReceiverA);
                }
            } catch (Error e10) {
                Log.w(f27447b, "Failed to join Custom Audience: " + e10);
                p018b3.a aVar2 = f27451f;
                if (aVar2 == null) {
                    q.v("gpsDebugLogger");
                } else {
                    aVar = aVar2;
                }
                Bundle bundle = new Bundle();
                bundle.putString("gps_pa_failed_reason", e10.toString());
                H h10 = H.f36859a;
                aVar.b("gps_pa_failed", bundle);
            } catch (Exception e11) {
                Log.w(f27447b, "Failed to join Custom Audience: " + e11);
                p018b3.a aVar3 = f27451f;
                if (aVar3 == null) {
                    q.v("gpsDebugLogger");
                } else {
                    aVar = aVar3;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("gps_pa_failed_reason", e11.toString());
                H h11 = H.f36859a;
                aVar.b("gps_pa_failed", bundle2);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    private final String g(String str, String str2) {
        if (!A4.a.c(this) && str != null && str2 != null) {
            try {
                if (!q.b(str2, "_removed_") && !m.N(str2, "gps", false, 2, null)) {
                    return str + '@' + str2 + '@' + (System.currentTimeMillis() / ((long) 1000)) + "@1";
                }
                return null;
            } catch (Throwable th) {
                A4.a.b(th, this);
            }
        }
        return null;
    }

    public final void d(String str, C1001e c1001e) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (!f27449d) {
                c();
            }
            if (f27448c) {
                String string = null;
                if (c1001e != null) {
                    try {
                        JSONObject jSONObjectC = c1001e.c();
                        if (jSONObjectC != null) {
                            string = jSONObjectC.getString("_eventName");
                        }
                    } catch (JSONException unused) {
                        Log.w(f27447b, "Failed to get event name from event.");
                    }
                }
                f(str, string);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }

    public final void e(String str, String str2) {
        if (A4.a.c(this)) {
            return;
        }
        try {
            if (!f27449d) {
                c();
            }
            if (f27448c) {
                f(str, str2);
            }
        } catch (Throwable th) {
            A4.a.b(th, this);
        }
    }
}
