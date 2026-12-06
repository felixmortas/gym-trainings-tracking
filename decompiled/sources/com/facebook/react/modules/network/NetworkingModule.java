package com.facebook.react.modules.network;

import Cc.C0717h;
import Cc.C0725p;
import Cc.H;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.facebook.fbreact.specs.NativeNetworkingAndroidSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.network.OkHttpCallUtil;
import com.facebook.react.module.annotations.ReactModule;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import nc.B;
import nc.C;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import nc.n;
import nc.t;
import nc.v;
import nc.w;
import nc.x;
import nc.y;
import nc.z;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = "Networking")
public final class NetworkingModule extends NativeNetworkingAndroidSpec {
    private static final int CHUNK_TIMEOUT_NS = 100000000;
    private static final String CONTENT_ENCODING_HEADER_NAME = "content-encoding";
    private static final String CONTENT_TYPE_HEADER_NAME = "content-type";
    private static final int MAX_CHUNK_SIZE_BETWEEN_FLUSHES = 8192;
    private static final String REQUEST_BODY_KEY_BASE64 = "base64";
    private static final String REQUEST_BODY_KEY_FORMDATA = "formData";
    private static final String REQUEST_BODY_KEY_STRING = "string";
    private static final String REQUEST_BODY_KEY_URI = "uri";
    private static final String TAG = "Networking";
    private static final String USER_AGENT_HEADER_NAME = "user-agent";
    private static com.facebook.react.modules.network.CustomClientBuilder customClientBuilder;
    private final z mClient;
    private final ForwardingCookieHandler mCookieHandler;
    private final CookieJarContainer mCookieJarContainer;
    private final String mDefaultUserAgent;
    private final List<RequestBodyHandler> mRequestBodyHandlers;
    private final Set<Integer> mRequestIds;
    private final List<ResponseHandler> mResponseHandlers;
    private boolean mShuttingDown;
    private final List<UriHandler> mUriHandlers;

    @Deprecated
    public interface CustomClientBuilder extends com.facebook.react.modules.network.CustomClientBuilder {
    }

    public interface RequestBodyHandler {
        boolean supports(ReadableMap readableMap);

        C toRequestBody(ReadableMap readableMap, String str);
    }

    public interface ResponseHandler {
        boolean supports(String str);

        WritableMap toResponseData(E e10);
    }

    public interface UriHandler {
        WritableMap fetch(Uri uri);

        boolean supports(Uri uri, String str);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str, z zVar, List<NetworkInterceptorCreator> list) {
        super(reactApplicationContext);
        this.mRequestBodyHandlers = new ArrayList();
        this.mUriHandlers = new ArrayList();
        this.mResponseHandlers = new ArrayList();
        if (list != null) {
            z.a aVarZ = zVar.z();
            Iterator<NetworkInterceptorCreator> it = list.iterator();
            while (it.hasNext()) {
                aVarZ.b(it.next().create());
            }
            zVar = aVarZ.c();
        }
        this.mClient = zVar;
        this.mCookieHandler = new ForwardingCookieHandler(reactApplicationContext);
        this.mCookieJarContainer = (CookieJarContainer) zVar.o();
        this.mShuttingDown = false;
        this.mDefaultUserAgent = str;
        this.mRequestIds = new HashSet();
    }

    private synchronized void addRequest(int i10) {
        this.mRequestIds.add(Integer.valueOf(i10));
    }

    private static void applyCustomBuilder(z.a aVar) {
        com.facebook.react.modules.network.CustomClientBuilder customClientBuilder2 = customClientBuilder;
        if (customClientBuilder2 != null) {
            customClientBuilder2.apply(aVar);
        }
    }

    private synchronized void cancelAllRequests() {
        try {
            Iterator<Integer> it = this.mRequestIds.iterator();
            while (it.hasNext()) {
                cancelRequest(it.next().intValue());
            }
            this.mRequestIds.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    private void cancelRequest(final int i10) {
        new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.facebook.react.modules.network.NetworkingModule.4
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.react.bridge.GuardedAsyncTask
            public void doInBackgroundGuarded(Void... voidArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
                OkHttpCallUtil.cancelTag(NetworkingModule.this.mClient, Integer.valueOf(i10));
            }
        }.execute(new Void[0]);
    }

    private y.a constructMultipartBody(ReadableArray readableArray, String str, int i10) {
        x xVarF;
        y.a aVar = new y.a();
        aVar.d(x.f(str));
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        int size = readableArray.size();
        for (int i11 = 0; i11 < size; i11++) {
            ReadableMap map = readableArray.getMap(i11);
            t tVarExtractHeaders = extractHeaders(map.getArray("headers"), null);
            if (tVarExtractHeaders == null) {
                ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Missing or invalid header format for FormData part.", null);
                return null;
            }
            String strB = tVarExtractHeaders.b(CONTENT_TYPE_HEADER_NAME);
            if (strB != null) {
                xVarF = x.f(strB);
                tVarExtractHeaders = tVarExtractHeaders.f().h(CONTENT_TYPE_HEADER_NAME).e();
            } else {
                xVarF = null;
            }
            if (map.hasKey(REQUEST_BODY_KEY_STRING)) {
                aVar.a(tVarExtractHeaders, C.create(xVarF, map.getString(REQUEST_BODY_KEY_STRING)));
            } else if (!map.hasKey(REQUEST_BODY_KEY_URI)) {
                ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Unrecognized FormData part.", null);
            } else {
                if (xVarF == null) {
                    ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Binary FormData part needs a content-type header.", null);
                    return null;
                }
                String string = map.getString(REQUEST_BODY_KEY_URI);
                InputStream fileInputStream = RequestBodyUtil.getFileInputStream(getReactApplicationContext(), string);
                if (fileInputStream == null) {
                    ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Could not retrieve file for uri " + string, null);
                    return null;
                }
                aVar.a(tVarExtractHeaders, RequestBodyUtil.create(xVarF, fileInputStream));
            }
        }
        return aVar;
    }

    private t extractHeaders(ReadableArray readableArray, ReadableMap readableMap) {
        String str;
        if (readableArray == null) {
            return null;
        }
        t.a aVar = new t.a();
        int size = readableArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableArray array = readableArray.getArray(i10);
            if (array != null && array.size() == 2) {
                String strStripHeaderName = HeaderUtil.stripHeaderName(array.getString(0));
                String string = array.getString(1);
                if (strStripHeaderName != null && string != null) {
                    aVar.d(strStripHeaderName, string);
                }
            }
            return null;
        }
        if (aVar.f(USER_AGENT_HEADER_NAME) == null && (str = this.mDefaultUserAgent) != null) {
            aVar.a(USER_AGENT_HEADER_NAME, str);
        }
        if (readableMap == null || !readableMap.hasKey(REQUEST_BODY_KEY_STRING)) {
            aVar.h(CONTENT_ENCODING_HEADER_NAME);
        }
        return aVar.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ D lambda$sendRequestInternal$0(final String str, final ReactApplicationContext reactApplicationContext, final int i10, v.a aVar) {
        D dA = aVar.a(aVar.i());
        return dA.b0().b(new ProgressResponseBody(dA.a(), new ProgressListener() { // from class: com.facebook.react.modules.network.NetworkingModule.1
            long last = System.nanoTime();

            @Override // com.facebook.react.modules.network.ProgressListener
            public void onProgress(long j10, long j11, boolean z10) {
                long jNanoTime = System.nanoTime();
                if ((z10 || NetworkingModule.shouldDispatch(jNanoTime, this.last)) && !str.equals("text")) {
                    ResponseUtil.onDataReceivedProgress(reactApplicationContext, i10, j10, j11);
                    this.last = jNanoTime;
                }
            }
        })).c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void readWithProgress(int i10, E e10) throws IOException {
        long j10;
        long j11;
        long j12;
        ProgressiveStringDecoder progressiveStringDecoder;
        InputStream inputStreamByteStream;
        byte[] bArr;
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        long jContentLength = -1;
        try {
            try {
                ProgressResponseBody progressResponseBody = (ProgressResponseBody) e10;
                j10 = progressResponseBody.totalBytesRead();
                try {
                    jContentLength = progressResponseBody.contentLength();
                    while (true) {
                        int i11 = inputStreamByteStream.read(bArr);
                        if (i11 == -1) {
                            inputStreamByteStream.close();
                            return;
                        } else {
                            int i12 = i10;
                            ResponseUtil.onIncrementalDataReceived(reactApplicationContextIfActiveOrWarn, i12, progressiveStringDecoder.decodeNext(bArr, i11), j12, j11);
                            i10 = i12;
                        }
                    }
                } catch (ClassCastException unused) {
                }
            } catch (ClassCastException unused2) {
                j10 = -1;
            }
            bArr = new byte[MAX_CHUNK_SIZE_BETWEEN_FLUSHES];
            reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        } catch (Throwable th) {
            inputStreamByteStream.close();
            throw th;
        }
        j11 = jContentLength;
        j12 = j10;
        progressiveStringDecoder = new ProgressiveStringDecoder(e10.contentType() == null ? StandardCharsets.UTF_8 : e10.contentType().c(StandardCharsets.UTF_8));
        inputStreamByteStream = e10.byteStream();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void removeRequest(int i10) {
        this.mRequestIds.remove(Integer.valueOf(i10));
    }

    public static void setCustomClientBuilder(com.facebook.react.modules.network.CustomClientBuilder customClientBuilder2) {
        customClientBuilder = customClientBuilder2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean shouldDispatch(long j10, long j11) {
        return j11 + 100000000 < j10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static WritableMap translateHeaders(t tVar) {
        Bundle bundle = new Bundle();
        for (int i10 = 0; i10 < tVar.size(); i10++) {
            String strC = tVar.c(i10);
            if (bundle.containsKey(strC)) {
                bundle.putString(strC, bundle.getString(strC) + ", " + tVar.i(i10));
            } else {
                bundle.putString(strC, tVar.i(i10));
            }
        }
        return Arguments.fromBundle(bundle);
    }

    private C wrapRequestBodyWithProgressEmitter(C c10, final int i10) {
        if (c10 == null) {
            return null;
        }
        final ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        return RequestBodyUtil.createProgressRequest(c10, new ProgressListener() { // from class: com.facebook.react.modules.network.NetworkingModule.3
            long last = System.nanoTime();

            @Override // com.facebook.react.modules.network.ProgressListener
            public void onProgress(long j10, long j11, boolean z10) {
                long jNanoTime = System.nanoTime();
                if (z10 || NetworkingModule.shouldDispatch(jNanoTime, this.last)) {
                    ResponseUtil.onDataSend(reactApplicationContextIfActiveOrWarn, i10, j10, j11);
                    this.last = jNanoTime;
                }
            }
        });
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void abortRequest(double d10) {
        int i10 = (int) d10;
        cancelRequest(i10);
        removeRequest(i10);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void addListener(String str) {
    }

    public void addRequestBodyHandler(RequestBodyHandler requestBodyHandler) {
        this.mRequestBodyHandlers.add(requestBodyHandler);
    }

    public void addResponseHandler(ResponseHandler responseHandler) {
        this.mResponseHandlers.add(responseHandler);
    }

    public void addUriHandler(UriHandler uriHandler) {
        this.mUriHandlers.add(uriHandler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    @ReactMethod
    public void clearCookies(Callback callback) {
        this.mCookieHandler.clearCookies(callback);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        this.mCookieJarContainer.setCookieJar(new w(this.mCookieHandler));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.mShuttingDown = true;
        cancelAllRequests();
        this.mCookieHandler.destroy();
        this.mCookieJarContainer.removeCookieJar();
        this.mRequestBodyHandlers.clear();
        this.mResponseHandlers.clear();
        this.mUriHandlers.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void removeListeners(double d10) {
    }

    public void removeRequestBodyHandler(RequestBodyHandler requestBodyHandler) {
        this.mRequestBodyHandlers.remove(requestBodyHandler);
    }

    public void removeResponseHandler(ResponseHandler responseHandler) {
        this.mResponseHandlers.remove(responseHandler);
    }

    public void removeUriHandler(UriHandler uriHandler) {
        this.mUriHandlers.remove(uriHandler);
    }

    @Override // com.facebook.fbreact.specs.NativeNetworkingAndroidSpec
    public void sendRequest(String str, String str2, double d10, ReadableArray readableArray, ReadableMap readableMap, String str3, boolean z10, double d11, boolean z11) {
        int i10 = (int) d10;
        try {
            sendRequestInternal(str, str2, i10, readableArray, readableMap, str3, z10, (int) d11, z11);
        } catch (Throwable th) {
            p298w3.a.n("Networking", "Failed to send url request: " + str2, th);
            ResponseUtil.onRequestError(getReactApplicationContextIfActiveOrWarn(), i10, th.getMessage(), th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:85:0x0185  */
    public void sendRequestInternal(String str, String str2, final int i10, ReadableArray readableArray, ReadableMap readableMap, final String str3, final boolean z10, int i11, boolean z11) {
        RequestBodyHandler next;
        C emptyBody;
        final ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        try {
            Uri uri = Uri.parse(str2);
            for (UriHandler uriHandler : this.mUriHandlers) {
                if (uriHandler.supports(uri, str3)) {
                    ResponseUtil.onDataReceived(reactApplicationContextIfActiveOrWarn, i10, uriHandler.fetch(uri));
                    ResponseUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, i10);
                    return;
                }
            }
            try {
                B.a aVarM = new B.a().m(str2);
                if (i10 != 0) {
                    aVarM.l(Integer.valueOf(i10));
                }
                z.a aVarZ = this.mClient.z();
                applyCustomBuilder(aVarZ);
                if (!z11) {
                    aVarZ.j(n.f32944b);
                }
                if (z10) {
                    aVarZ.b(new v() { // from class: com.facebook.react.modules.network.b
                        @Override // nc.v
                        public final D intercept(v.a aVar) {
                            return this.f20290a.lambda$sendRequestInternal$0(str3, reactApplicationContextIfActiveOrWarn, i10, aVar);
                        }
                    });
                }
                if (i11 != this.mClient.h()) {
                    aVarZ.e(i11, TimeUnit.MILLISECONDS);
                }
                z zVarC = aVarZ.c();
                t tVarExtractHeaders = extractHeaders(readableArray, readableMap);
                if (tVarExtractHeaders == null) {
                    ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Unrecognized headers format", null);
                    return;
                }
                String strB = tVarExtractHeaders.b(CONTENT_TYPE_HEADER_NAME);
                String strB2 = tVarExtractHeaders.b(CONTENT_ENCODING_HEADER_NAME);
                aVarM.f(tVarExtractHeaders);
                if (readableMap == null) {
                    next = null;
                    break;
                }
                Iterator<RequestBodyHandler> it = this.mRequestBodyHandlers.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!next.supports(readableMap));
                if (readableMap != null) {
                    Locale locale = Locale.ROOT;
                    if (str.toLowerCase(locale).equals(com.amazon.a.a.o.b.au) || str.toLowerCase(locale).equals("head")) {
                        emptyBody = RequestBodyUtil.getEmptyBody(str);
                    } else if (next != null) {
                        emptyBody = next.toRequestBody(readableMap, strB);
                    } else if (readableMap.hasKey(REQUEST_BODY_KEY_STRING)) {
                        if (strB == null) {
                            ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Payload is set but no content-type header specified", null);
                            return;
                        }
                        String string = readableMap.getString(REQUEST_BODY_KEY_STRING);
                        x xVarF = x.f(strB);
                        if (RequestBodyUtil.isGzipEncoding(strB2)) {
                            emptyBody = RequestBodyUtil.createGzip(xVarF, string);
                            if (emptyBody == null) {
                                ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Failed to gzip request body", null);
                                return;
                            }
                        } else {
                            emptyBody = C.create(xVarF, string.getBytes(xVarF == null ? StandardCharsets.UTF_8 : xVarF.c(StandardCharsets.UTF_8)));
                        }
                    } else if (readableMap.hasKey(REQUEST_BODY_KEY_BASE64)) {
                        if (strB == null) {
                            ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Payload is set but no content-type header specified", null);
                            return;
                        }
                        emptyBody = C.create(x.f(strB), C0717h.e(readableMap.getString(REQUEST_BODY_KEY_BASE64)));
                    } else if (readableMap.hasKey(REQUEST_BODY_KEY_URI)) {
                        if (strB == null) {
                            ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Payload is set but no content-type header specified", null);
                            return;
                        }
                        String string2 = readableMap.getString(REQUEST_BODY_KEY_URI);
                        InputStream fileInputStream = RequestBodyUtil.getFileInputStream(getReactApplicationContext(), string2);
                        if (fileInputStream == null) {
                            ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, "Could not retrieve file for uri " + string2, null);
                            return;
                        }
                        emptyBody = RequestBodyUtil.create(x.f(strB), fileInputStream);
                    } else if (readableMap.hasKey(REQUEST_BODY_KEY_FORMDATA)) {
                        if (strB == null) {
                            strB = "multipart/form-data";
                        }
                        y.a aVarConstructMultipartBody = constructMultipartBody(readableMap.getArray(REQUEST_BODY_KEY_FORMDATA), strB, i10);
                        if (aVarConstructMultipartBody == null) {
                            return;
                        } else {
                            emptyBody = aVarConstructMultipartBody.c();
                        }
                    } else {
                        emptyBody = RequestBodyUtil.getEmptyBody(str);
                    }
                } else {
                    emptyBody = RequestBodyUtil.getEmptyBody(str);
                }
                aVarM.g(str, wrapRequestBodyWithProgressEmitter(emptyBody, i10));
                addRequest(i10);
                zVarC.a(aVarM.b()).Y(new InterfaceC2236f() { // from class: com.facebook.react.modules.network.NetworkingModule.2
                    @Override // nc.InterfaceC2236f
                    public void onFailure(InterfaceC2235e interfaceC2235e, IOException iOException) {
                        String message;
                        if (NetworkingModule.this.mShuttingDown) {
                            return;
                        }
                        NetworkingModule.this.removeRequest(i10);
                        if (iOException.getMessage() != null) {
                            message = iOException.getMessage();
                        } else {
                            message = "Error while executing request: " + iOException.getClass().getSimpleName();
                        }
                        ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, message, iOException);
                    }

                    @Override // nc.InterfaceC2236f
                    public void onResponse(InterfaceC2235e interfaceC2235e, D d10) {
                        if (NetworkingModule.this.mShuttingDown) {
                            return;
                        }
                        NetworkingModule.this.removeRequest(i10);
                        ResponseUtil.onResponseReceived(reactApplicationContextIfActiveOrWarn, i10, d10.j(), NetworkingModule.translateHeaders(d10.X()), d10.j0().l().toString());
                        try {
                            E eA = d10.a();
                            if ("gzip".equalsIgnoreCase(d10.v("Content-Encoding")) && eA != null) {
                                C0725p c0725p = new C0725p(eA.source());
                                String strV = d10.v("Content-Type");
                                eA = E.create(strV != null ? x.f(strV) : null, -1L, H.d(c0725p));
                            }
                            for (ResponseHandler responseHandler : NetworkingModule.this.mResponseHandlers) {
                                if (responseHandler.supports(str3)) {
                                    ResponseUtil.onDataReceived(reactApplicationContextIfActiveOrWarn, i10, responseHandler.toResponseData(eA));
                                    ResponseUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, i10);
                                    return;
                                }
                            }
                            if (z10 && str3.equals("text")) {
                                NetworkingModule.this.readWithProgress(i10, eA);
                                ResponseUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, i10);
                                return;
                            }
                            String strString = "";
                            if (str3.equals("text")) {
                                try {
                                    strString = eA.string();
                                } catch (IOException e10) {
                                    if (!d10.j0().h().equalsIgnoreCase("HEAD")) {
                                        ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, e10.getMessage(), e10);
                                    }
                                }
                            } else if (str3.equals(NetworkingModule.REQUEST_BODY_KEY_BASE64)) {
                                strString = Base64.encodeToString(eA.bytes(), 2);
                            }
                            ResponseUtil.onDataReceived(reactApplicationContextIfActiveOrWarn, i10, strString);
                            ResponseUtil.onRequestSuccess(reactApplicationContextIfActiveOrWarn, i10);
                        } catch (IOException e11) {
                            ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, e11.getMessage(), e11);
                        }
                    }
                });
            } catch (Exception e10) {
                ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, e10.getMessage(), null);
            }
        } catch (IOException e11) {
            ResponseUtil.onRequestError(reactApplicationContextIfActiveOrWarn, i10, e11.getMessage(), e11);
        }
    }

    NetworkingModule(ReactApplicationContext reactApplicationContext, String str, z zVar) {
        this(reactApplicationContext, str, zVar, null);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, null, OkHttpClientProvider.createClient(reactApplicationContext), null);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, List<NetworkInterceptorCreator> list) {
        this(reactApplicationContext, null, OkHttpClientProvider.createClient(reactApplicationContext), list);
    }

    public NetworkingModule(ReactApplicationContext reactApplicationContext, String str) {
        this(reactApplicationContext, str, OkHttpClientProvider.createClient(reactApplicationContext), null);
    }
}
