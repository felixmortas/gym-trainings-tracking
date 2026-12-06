package com.facebook.react.devsupport;

import com.facebook.react.common.ReactConstants;
import com.facebook.react.devsupport.interfaces.PackagerStatusCallback;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;

/* JADX INFO: loaded from: classes.dex */
public class PackagerStatusCheck {
    private static final int HTTP_CONNECT_TIMEOUT_MS = 5000;
    private static final String PACKAGER_OK_STATUS = "packager-status:running";
    private static final String PACKAGER_STATUS_URL_TEMPLATE = "http://%s/status";
    private final nc.z mClient;

    public PackagerStatusCheck() {
        nc.z.a aVar = new nc.z.a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.mClient = aVar.g(HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS, timeUnit).T(0L, timeUnit).W(0L, timeUnit).c();
    }

    private static String createPackagerStatusURL(String str) {
        return String.format(Locale.US, PACKAGER_STATUS_URL_TEMPLATE, str);
    }

    public void run(String str, final PackagerStatusCallback packagerStatusCallback) {
        this.mClient.a(new nc.B.a().m(createPackagerStatusURL(str)).b()).Y(new InterfaceC2236f() { // from class: com.facebook.react.devsupport.PackagerStatusCheck.1
            @Override // nc.InterfaceC2236f
            public void onFailure(InterfaceC2235e interfaceC2235e, IOException iOException) {
                p298w3.a.I(ReactConstants.TAG, "The packager does not seem to be running as we got an IOException requesting its status: " + iOException.getMessage());
                packagerStatusCallback.onPackagerStatusFetched(false);
            }

            @Override // nc.InterfaceC2236f
            public void onResponse(InterfaceC2235e interfaceC2235e, nc.D d10) throws IOException {
                if (!d10.isSuccessful()) {
                    p298w3.a.m(ReactConstants.TAG, "Got non-success http code from packager when requesting status: " + d10.j());
                    packagerStatusCallback.onPackagerStatusFetched(false);
                    return;
                }
                nc.E eA = d10.a();
                if (eA == null) {
                    p298w3.a.m(ReactConstants.TAG, "Got null body response from packager when requesting status");
                    packagerStatusCallback.onPackagerStatusFetched(false);
                    return;
                }
                String strString = eA.string();
                if (PackagerStatusCheck.PACKAGER_OK_STATUS.equals(strString)) {
                    packagerStatusCallback.onPackagerStatusFetched(true);
                    return;
                }
                p298w3.a.m(ReactConstants.TAG, "Got unexpected response from packager when requesting status: " + strString);
                packagerStatusCallback.onPackagerStatusFetched(false);
            }
        });
    }

    public PackagerStatusCheck(nc.z zVar) {
        this.mClient = zVar;
    }
}
