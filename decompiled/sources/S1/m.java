package S1;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;

/* JADX INFO: loaded from: classes.dex */
public abstract class m implements WebMessageBoundaryInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f6801a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    private static R1.c[] a(InvocationHandler[] invocationHandlerArr) {
        R1.c[] cVarArr = new R1.c[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            cVarArr[i10] = new o(invocationHandlerArr[i10]);
        }
        return cVarArr;
    }

    public static R1.b b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        R1.c[] cVarArrA = a(webMessageBoundaryInterface.getPorts());
        if (!r.f6807C.d()) {
            return new R1.b(webMessageBoundaryInterface.getData(), cVarArrA);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) Ec.a.a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new R1.b(webMessagePayloadBoundaryInterface.getAsString(), cVarArrA);
        }
        if (type != 1) {
            return null;
        }
        return new R1.b(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), cVarArrA);
    }
}
