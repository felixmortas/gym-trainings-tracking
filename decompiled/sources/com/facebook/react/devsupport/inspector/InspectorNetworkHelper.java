package com.facebook.react.devsupport.inspector;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import nc.B;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import nc.t;
import nc.z;

/* JADX INFO: loaded from: classes.dex */
public class InspectorNetworkHelper {
    private static z client;

    private InspectorNetworkHelper() {
    }

    public static void loadNetworkResource(String str, final InspectorNetworkRequestListener inspectorNetworkRequestListener) {
        if (client == null) {
            z.a aVar = new z.a();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            client = aVar.g(10L, timeUnit).W(10L, timeUnit).T(0L, TimeUnit.MINUTES).c();
        }
        try {
            client.a(new B.a().m(str).b()).Y(new InterfaceC2236f() { // from class: com.facebook.react.devsupport.inspector.InspectorNetworkHelper.1
                @Override // nc.InterfaceC2236f
                public void onFailure(InterfaceC2235e interfaceC2235e, IOException iOException) {
                    if (interfaceC2235e.f0()) {
                        return;
                    }
                    inspectorNetworkRequestListener.onError(iOException.getMessage());
                }

                @Override // nc.InterfaceC2236f
                public void onResponse(InterfaceC2235e interfaceC2235e, D d10) {
                    t tVarX = d10.X();
                    HashMap map = new HashMap();
                    for (String str2 : tVarX.e()) {
                        map.put(str2, tVarX.b(str2));
                    }
                    inspectorNetworkRequestListener.onHeaders(d10.j(), map);
                    try {
                        E eA = d10.a();
                        if (eA != null) {
                            try {
                                InputStream inputStreamByteStream = eA.byteStream();
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    try {
                                        int i10 = inputStreamByteStream.read(bArr);
                                        if (i10 == -1) {
                                            break;
                                        }
                                        inspectorNetworkRequestListener.onData(new String(bArr, 0, i10));
                                    } catch (Throwable th) {
                                        inputStreamByteStream.close();
                                        throw th;
                                    }
                                }
                                inputStreamByteStream.close();
                            } catch (Throwable th2) {
                                if (eA != null) {
                                    try {
                                        eA.close();
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                    }
                                }
                                throw th2;
                            }
                        }
                        inspectorNetworkRequestListener.onCompletion();
                        if (eA != null) {
                            eA.close();
                        }
                    } catch (IOException e10) {
                        inspectorNetworkRequestListener.onError(e10.getMessage());
                    }
                }
            });
        } catch (IllegalArgumentException unused) {
            inspectorNetworkRequestListener.onError("Not a valid URL: " + str);
        }
    }
}
