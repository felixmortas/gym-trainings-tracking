package com.amazon.device.simplesignin.a.a;

import android.content.Context;
import android.os.Handler;
import android.os.RemoteException;
import com.amazon.a.a.n.a.h;
import com.amazon.device.simplesignin.ISimpleSignInResponseHandler;
import com.amazon.device.simplesignin.SimpleSignInService;
import com.amazon.device.simplesignin.model.RequestStatus;
import com.amazon.device.simplesignin.model.response.GetUserAndLinksResponse;
import com.amazon.device.simplesignin.model.response.LinkUserAccountResponse;
import com.amazon.device.simplesignin.model.response.RecordMetricsEventResponse;
import com.amazon.device.simplesignin.model.response.ShowLoginSelectionResponse;
import lombok.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f18410b = "c";

    public c(d dVar, String str, String str2) {
        super(dVar, str, str2, dVar.e().toString(), SimpleSignInService.SDK_VERSION);
        super.b(false);
    }

    protected abstract void a(RequestStatus requestStatus);

    protected void a(@NonNull final Object obj) {
        if (obj == null) {
            throw new NullPointerException("response is marked non-null but is null");
        }
        String str = f18410b;
        com.amazon.device.simplesignin.a.d.a.a(str, "Response type received: " + obj.getClass().getSimpleName());
        Context contextC = com.amazon.device.simplesignin.a.c.a().c();
        final ISimpleSignInResponseHandler iSimpleSignInResponseHandlerD = com.amazon.device.simplesignin.a.c.a().d();
        if (contextC == null || iSimpleSignInResponseHandlerD == null) {
            com.amazon.device.simplesignin.a.d.a.a(str, "Dropping the response as context of response handler is null.");
        } else {
            new Handler(contextC.getMainLooper()).post(new Runnable() { // from class: com.amazon.device.simplesignin.a.a.c.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Object obj2 = obj;
                        if (obj2 instanceof GetUserAndLinksResponse) {
                            iSimpleSignInResponseHandlerD.onGetUserAndLinksResponse((GetUserAndLinksResponse) obj2);
                            return;
                        }
                        if (obj2 instanceof LinkUserAccountResponse) {
                            iSimpleSignInResponseHandlerD.onLinkUserAccountResponse((LinkUserAccountResponse) obj2);
                            return;
                        }
                        if (obj2 instanceof ShowLoginSelectionResponse) {
                            iSimpleSignInResponseHandlerD.onShowLoginSelectionResponse((ShowLoginSelectionResponse) obj2);
                            return;
                        }
                        if (obj2 instanceof RecordMetricsEventResponse) {
                            iSimpleSignInResponseHandlerD.onRecordMetricsEventResponse((RecordMetricsEventResponse) obj2);
                            return;
                        }
                        com.amazon.device.simplesignin.a.d.a.b(c.f18410b, "Unknown response type:" + obj.getClass().getName());
                    } catch (Exception e10) {
                        com.amazon.device.simplesignin.a.d.a.b(c.f18410b, "Error in sending response to callback: " + e10);
                    }
                }
            });
        }
    }

    @Override // com.amazon.a.a.n.a.h
    public void b(com.amazon.d.a.h hVar) {
        try {
            String strG = hVar.g();
            if (a.f18364F.equals(strG)) {
                a(RequestStatus.NOT_SUPPORTED);
                return;
            }
            if (a.f18367I.equals(strG)) {
                a(RequestStatus.NOT_AVAILABLE);
                return;
            }
            if (a.f18365G.equals(strG)) {
                a(RequestStatus.DUPLICATE_REQUEST);
                return;
            }
            if (a.f18366H.equals(strG)) {
                a(RequestStatus.FEATURE_TURNED_OFF);
                return;
            }
            if (a.f18368J.equals(strG)) {
                a(RequestStatus.RETRYABLE_FAILURE);
                return;
            }
            if (a.f18369K.equals(strG)) {
                a(RequestStatus.INVALID_LINK_SIGNING_KEY_ENCRYPTION);
                return;
            }
            if (a.f18370L.equals(strG)) {
                a(RequestStatus.INVALID_LINK_SIGNING_KEY);
                return;
            }
            a(RequestStatus.FAILURE);
        } catch (RemoteException unused) {
            com.amazon.device.simplesignin.a.d.a.b(f18410b, "Exception while fetching reason for failure");
        }
    }
}
