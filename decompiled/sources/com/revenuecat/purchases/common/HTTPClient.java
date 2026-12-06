package com.revenuecat.purchases.common;

import Rb.m;
import android.os.Build;
import com.facebook.react.uimanager.Spacing;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import com.revenuecat.purchases.ForceServerErrorStrategy;
import com.revenuecat.purchases.LogHandler;
import com.revenuecat.purchases.LogLevel;
import com.revenuecat.purchases.Store;
import com.revenuecat.purchases.VerificationResult;
import com.revenuecat.purchases.api.BuildConfig;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import com.revenuecat.purchases.common.networking.ConnectionErrorReason;
import com.revenuecat.purchases.common.networking.ETagManager;
import com.revenuecat.purchases.common.networking.Endpoint;
import com.revenuecat.purchases.common.networking.HTTPRequest;
import com.revenuecat.purchases.common.networking.HTTPResult;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import com.revenuecat.purchases.common.networking.MapConverter;
import com.revenuecat.purchases.common.networking.NullPointerReadingErrorStreamException;
import com.revenuecat.purchases.common.networking.RCHTTPStatusCodes;
import com.revenuecat.purchases.common.verification.SignatureVerificationException;
import com.revenuecat.purchases.common.verification.SignatureVerificationMode;
import com.revenuecat.purchases.common.verification.SigningManager;
import com.revenuecat.purchases.interfaces.StorefrontProvider;
import com.revenuecat.purchases.strings.NetworkStrings;
import com.revenuecat.purchases.utils.MapExtensionsKt;
import io.sentry.ProfileChunk;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p293vb.C2331i;
import p293vb.w;
import p306wb.AbstractC2399p;
import p306wb.L;

/* JADX INFO: loaded from: classes2.dex */
public final class HTTPClient {
    public static final Companion Companion = new Companion(null);
    public static final int NO_STATUS_CODE = -1;
    private final AppConfig appConfig;
    private final DateProvider dateProvider;
    private final DiagnosticsTracker diagnosticsTrackerIfEnabled;
    private final ETagManager eTagManager;
    private final boolean enableExtraRequestLogging;
    private final ForceServerErrorStrategy forceServerErrorStrategy;
    private final LocaleProvider localeProvider;
    private final MapConverter mapConverter;
    private final RequestResponseListener requestResponseListener;
    private final SigningManager signingManager;
    private final StorefrontProvider storefrontProvider;
    private final HTTPTimeoutManager timeoutManager;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Store.values().length];
            try {
                iArr[Store.AMAZON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public HTTPClient(AppConfig appConfig, ETagManager eTagManager, DiagnosticsTracker diagnosticsTracker, SigningManager signingManager, StorefrontProvider storefrontProvider, DateProvider dateProvider, MapConverter mapConverter, LocaleProvider localeProvider, ForceServerErrorStrategy forceServerErrorStrategy, RequestResponseListener requestResponseListener, HTTPTimeoutManager timeoutManager) {
        q.g(appConfig, "appConfig");
        q.g(eTagManager, "eTagManager");
        q.g(signingManager, "signingManager");
        q.g(storefrontProvider, "storefrontProvider");
        q.g(dateProvider, "dateProvider");
        q.g(mapConverter, "mapConverter");
        q.g(localeProvider, "localeProvider");
        q.g(timeoutManager, "timeoutManager");
        this.appConfig = appConfig;
        this.eTagManager = eTagManager;
        this.diagnosticsTrackerIfEnabled = diagnosticsTracker;
        this.signingManager = signingManager;
        this.storefrontProvider = storefrontProvider;
        this.dateProvider = dateProvider;
        this.mapConverter = mapConverter;
        this.localeProvider = localeProvider;
        this.forceServerErrorStrategy = forceServerErrorStrategy;
        this.requestResponseListener = requestResponseListener;
        this.timeoutManager = timeoutManager;
        this.enableExtraRequestLogging = false;
    }

    private final BufferedReader buffer(InputStream inputStream) {
        return new BufferedReader(new InputStreamReader(inputStream));
    }

    private final HttpURLConnection getConnection(HTTPRequest hTTPRequest, long j10) throws IOException {
        URLConnection uRLConnectionOpenConnection = hTTPRequest.getFullURL().openConnection();
        q.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        httpURLConnection.setConnectTimeout((int) j10);
        for (Map.Entry<String, String> entry : hTTPRequest.getHeaders().entrySet()) {
            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
        }
        JSONObject body = hTTPRequest.getBody();
        if (body != null) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestMethod("POST");
            OutputStream os = httpURLConnection.getOutputStream();
            q.f(os, "os");
            BufferedWriter bufferedWriterBuffer = buffer(os);
            String string = body.toString();
            q.f(string, "body.toString()");
            writeFully(bufferedWriterBuffer, string);
        }
        return httpURLConnection;
    }

    private final String getETagHeader(URLConnection uRLConnection) {
        return uRLConnection.getHeaderField("X-RevenueCat-ETag");
    }

    private final Map<String, String> getHeaders(Map<String, String> map, URL url, boolean z10, String str, boolean z11, String str2) {
        Map mapO = L.o(L.k(w.a("Content-Type", "application/json"), w.a("X-Platform", getXPlatformHeader()), w.a("X-Platform-Flavor", this.appConfig.getPlatformInfo().getFlavor()), w.a("X-Platform-Flavor-Version", this.appConfig.getPlatformInfo().getVersion()), w.a("X-Platform-Version", String.valueOf(Build.VERSION.SDK_INT)), w.a("X-Platform-Device", Build.MODEL), w.a("X-Platform-Brand", Build.BRAND), w.a("X-Version", "9.29.0"), w.a("X-Preferred-Locales", m.D(this.localeProvider.getCurrentLocalesLanguageTags(), '-', '_', false, 4, null)), w.a("X-Client-Locale", this.appConfig.getLanguageTag()), w.a("X-Client-Version", this.appConfig.getVersionName()), w.a("X-Client-Bundle-ID", this.appConfig.getPackageName()), w.a("X-Observer-Mode-Enabled", this.appConfig.getFinishTransactions() ? "false" : com.amazon.a.a.o.b.af), w.a("X-Nonce", str), w.a(HTTPRequest.POST_PARAMS_HASH, str2), w.a("X-Custom-Entitlements-Computation", this.appConfig.getCustomEntitlementComputation() ? com.amazon.a.a.o.b.af : null), w.a("X-UI-Preview-Mode", this.appConfig.getUiPreviewMode() ? com.amazon.a.a.o.b.af : null), w.a("X-Storefront", this.storefrontProvider.getStorefront()), w.a("X-Is-Debug-Build", String.valueOf(this.appConfig.isDebugBuild())), w.a("X-Kotlin-Version", C2331i.f36870f.toString()), w.a("X-Is-Backgrounded", String.valueOf(this.appConfig.isAppBackgrounded())), w.a("X-Billing-Client-Sdk-Version", BuildConfig.BILLING_CLIENT_VERSION)), map);
        ETagManager eTagManager = this.eTagManager;
        String string = url.toString();
        q.f(string, "fullURL.toString()");
        return MapExtensionsKt.filterNotNullValues(L.o(mapO, eTagManager.getETagHeaders$purchases_defaultsBc8Release(string, z11, z10)));
    }

    private final InputStream getInputStream(HttpURLConnection httpURLConnection) throws Exception {
        LogHandler currentLogHandler;
        String str;
        String str2;
        try {
            return httpURLConnection.getInputStream();
        } catch (Exception e10) {
            if (!(e10 instanceof IllegalArgumentException ? true : e10 instanceof IOException)) {
                throw e10;
            }
            LogIntent logIntent = LogIntent.WARNING;
            HTTPClient$getInputStream$$inlined$log$1 hTTPClient$getInputStream$$inlined$log$1 = new HTTPClient$getInputStream$$inlined$log$1(logIntent, e10);
            switch (LogWrapperKt.WhenMappings.$EnumSwitchMapping$0[logIntent.ordinal()]) {
                case 1:
                    LogLevel logLevel = LogLevel.DEBUG;
                    currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                        str = "[Purchases] - " + logLevel.name();
                        str2 = (String) hTTPClient$getInputStream$$inlined$log$1.invoke();
                        currentLogHandler.d(str, str2);
                    }
                    break;
                case 2:
                    LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$getInputStream$$inlined$log$1.invoke(), null);
                    break;
                case 3:
                    LogLevel logLevel2 = LogLevel.WARN;
                    LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                        currentLogHandler2.w("[Purchases] - " + logLevel2.name(), (String) hTTPClient$getInputStream$$inlined$log$1.invoke());
                    }
                    break;
                case 4:
                    LogLevel logLevel3 = LogLevel.INFO;
                    LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                        currentLogHandler3.i("[Purchases] - " + logLevel3.name(), (String) hTTPClient$getInputStream$$inlined$log$1.invoke());
                    }
                    break;
                case 5:
                    LogLevel logLevel4 = LogLevel.DEBUG;
                    currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel4) <= 0) {
                        str = "[Purchases] - " + logLevel4.name();
                        str2 = (String) hTTPClient$getInputStream$$inlined$log$1.invoke();
                        currentLogHandler.d(str, str2);
                    }
                    break;
                case 6:
                    LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$getInputStream$$inlined$log$1.invoke(), null);
                    break;
                case 7:
                    LogLevel logLevel5 = LogLevel.INFO;
                    LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel5) <= 0) {
                        currentLogHandler4.i("[Purchases] - " + logLevel5.name(), (String) hTTPClient$getInputStream$$inlined$log$1.invoke());
                    }
                    break;
                case 8:
                    LogLevel logLevel6 = LogLevel.DEBUG;
                    currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel6) <= 0) {
                        str = "[Purchases] - " + logLevel6.name();
                        str2 = (String) hTTPClient$getInputStream$$inlined$log$1.invoke();
                        currentLogHandler.d(str, str2);
                    }
                    break;
                case Spacing.BLOCK /* 9 */:
                    LogLevel logLevel7 = LogLevel.DEBUG;
                    currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel7) <= 0) {
                        str = "[Purchases] - " + logLevel7.name();
                        str2 = (String) hTTPClient$getInputStream$$inlined$log$1.invoke();
                        currentLogHandler.d(str, str2);
                    }
                    break;
                case Spacing.BLOCK_END /* 10 */:
                    LogLevel logLevel8 = LogLevel.WARN;
                    LogHandler currentLogHandler5 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel8) <= 0) {
                        currentLogHandler5.w("[Purchases] - " + logLevel8.name(), (String) hTTPClient$getInputStream$$inlined$log$1.invoke());
                    }
                    break;
                case Spacing.BLOCK_START /* 11 */:
                    LogLevel logLevel9 = LogLevel.WARN;
                    LogHandler currentLogHandler6 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel9) <= 0) {
                        currentLogHandler6.w("[Purchases] - " + logLevel9.name(), (String) hTTPClient$getInputStream$$inlined$log$1.invoke());
                    }
                    break;
                case 12:
                    LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$getInputStream$$inlined$log$1.invoke(), null);
                    break;
                case 13:
                    LogLevel logLevel10 = LogLevel.WARN;
                    LogHandler currentLogHandler7 = LogWrapperKt.getCurrentLogHandler();
                    if (Config.INSTANCE.getLogLevel().compareTo(logLevel10) <= 0) {
                        currentLogHandler7.w("[Purchases] - " + logLevel10.name(), (String) hTTPClient$getInputStream$$inlined$log$1.invoke());
                    }
                    break;
                case 14:
                    LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$getInputStream$$inlined$log$1.invoke(), null);
                    break;
            }
            try {
                return httpURLConnection.getErrorStream();
            } catch (NullPointerException e11) {
                throw new NullPointerReadingErrorStreamException(e11.getMessage(), e11);
            }
        }
    }

    private final boolean getLoadShedderHeader(URLConnection uRLConnection) {
        String lowerCase;
        String headerField = uRLConnection.getHeaderField(HTTPResult.LOAD_SHEDDER_HEADER_NAME);
        if (headerField != null) {
            lowerCase = headerField.toLowerCase(Locale.ROOT);
            q.f(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return q.b(lowerCase, com.amazon.a.a.o.b.af);
    }

    private final Date getRequestDateHeader(URLConnection uRLConnection) {
        String requestTimeHeader = getRequestTimeHeader(uRLConnection);
        if (requestTimeHeader != null) {
            return new Date(Long.parseLong(requestTimeHeader));
        }
        return null;
    }

    private final String getRequestTimeHeader(URLConnection uRLConnection) {
        String headerField = uRLConnection.getHeaderField(HTTPResult.REQUEST_TIME_HEADER_NAME);
        if (headerField == null || m.b0(headerField)) {
            return null;
        }
        return headerField;
    }

    private final String getXPlatformHeader() {
        return WhenMappings.$EnumSwitchMapping$0[this.appConfig.getStore().ordinal()] == 1 ? "amazon" : ProfileChunk.PLATFORM_ANDROID;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0108  */
    /* JADX WARN: Code duplicated, block: B:83:0x0229  */
    private final HTTPResult performCall(URL url, boolean z10, Endpoint endpoint, Map<String, ? extends Object> map, List<p293vb.q> list, Map<String, String> map2, boolean z11) throws Exception {
        URL url2;
        String postParamsForSigningHeaderIfNeeded;
        InputStream inputStream;
        String str;
        boolean z12;
        URL url3;
        String str2;
        HTTPClient hTTPClient;
        String str3;
        HttpURLConnection httpURLConnection;
        String str4;
        VerificationResult verificationResultVerifyResponse;
        RequestResponseListener requestResponseListener;
        ForceServerErrorStrategy forceServerErrorStrategy;
        ForceServerErrorStrategy forceServerErrorStrategy2;
        HTTPResult hTTPResultFakeResponseWithoutPerformingRequest;
        JSONObject jSONObjectConvertToJSON$purchases_defaultsBc8Release = map != null ? this.mapConverter.convertToJSON$purchases_defaultsBc8Release(map) : null;
        String path = endpoint.getPath(z10);
        boolean zShouldVerifyEndpoint = this.signingManager.shouldVerifyEndpoint(endpoint);
        boolean z13 = zShouldVerifyEndpoint && endpoint.getNeedsNonceToPerformSigning();
        if (this.appConfig.getRunningTests() && (forceServerErrorStrategy2 = this.forceServerErrorStrategy) != null && (hTTPResultFakeResponseWithoutPerformingRequest = forceServerErrorStrategy2.fakeResponseWithoutPerformingRequest(url, endpoint)) != null) {
            LogLevel logLevel = LogLevel.WARN;
            LogHandler currentLogHandler = LogWrapperKt.getCurrentLogHandler();
            if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                currentLogHandler.w("[Purchases] - " + logLevel.name(), "Faking response for request to " + Endpoint.getPath$default(endpoint, false, 1, null));
            }
            return hTTPResultFakeResponseWithoutPerformingRequest;
        }
        try {
            if (this.appConfig.getRunningTests() && (forceServerErrorStrategy = this.forceServerErrorStrategy) != null && forceServerErrorStrategy.shouldForceServerError(url, endpoint)) {
                LogLevel logLevel2 = LogLevel.WARN;
                LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                    currentLogHandler2.w("[Purchases] - " + logLevel2.name(), "Forcing server error for request to " + new URL(url, path));
                }
                url2 = new URL(this.forceServerErrorStrategy.getServerErrorURL());
            } else {
                url2 = new URL(url, path);
            }
            String strCreateRandomNonce = z13 ? this.signingManager.createRandomNonce() : null;
            if (list == null) {
                postParamsForSigningHeaderIfNeeded = null;
            } else if ((zShouldVerifyEndpoint ? list : null) != null) {
                postParamsForSigningHeaderIfNeeded = this.signingManager.getPostParamsForSigningHeaderIfNeeded(endpoint, list);
            } else {
                postParamsForSigningHeaderIfNeeded = null;
            }
            URL url4 = url2;
            HTTPRequest hTTPRequest = new HTTPRequest(url4, getHeaders(map2, url2, z11, strCreateRandomNonce, zShouldVerifyEndpoint, postParamsForSigningHeaderIfNeeded), jSONObjectConvertToJSON$purchases_defaultsBc8Release);
            if (this.enableExtraRequestLogging) {
                LogLevel logLevel3 = LogLevel.DEBUG;
                LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                    currentLogHandler3.d("[Purchases] - " + logLevel3.name(), "HTTP request:\\n " + toCurlRequest(hTTPRequest));
                }
            }
            HttpURLConnection connection = getConnection(hTTPRequest, this.timeoutManager.getTimeoutForRequest(z10, endpoint.getSupportsFallbackBaseURLs() && !this.appConfig.getFallbackBaseURLs().isEmpty()));
            InputStream inputStream2 = getInputStream(connection);
            try {
                LogLevel logLevel4 = LogLevel.DEBUG;
                LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                Config config = Config.INSTANCE;
                if (config.getLogLevel().compareTo(logLevel4) <= 0) {
                    String str5 = "[Purchases] - " + logLevel4.name();
                    String str6 = String.format(NetworkStrings.API_REQUEST_STARTED, Arrays.copyOf(new Object[]{connection.getRequestMethod(), path}, 2));
                    q.f(str6, "format(...)");
                    currentLogHandler4.d(str5, str6);
                }
                int responseCode = connection.getResponseCode();
                String fully = inputStream2 != null ? readFully(inputStream2) : null;
                if (this.enableExtraRequestLogging) {
                    try {
                        LogHandler currentLogHandler5 = LogWrapperKt.getCurrentLogHandler();
                        if (config.getLogLevel().compareTo(logLevel4) <= 0) {
                            String str7 = "[Purchases] - " + logLevel4.name();
                            StringBuilder sb2 = new StringBuilder();
                            inputStream = inputStream2;
                            try {
                                sb2.append("HTTP response:\\n  status code: ");
                                sb2.append(responseCode);
                                sb2.append(" \\n  body: ");
                                sb2.append(fully);
                                currentLogHandler5.d(str7, sb2.toString());
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    if (this.enableExtraRequestLogging) {
                                        LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", "HTTP request failed", th);
                                    }
                                    throw th;
                                } catch (Throwable th2) {
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    connection.disconnect();
                                    throw th2;
                                }
                            }
                        } else {
                            inputStream = inputStream2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStream = inputStream2;
                    }
                } else {
                    inputStream = inputStream2;
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                connection.disconnect();
                LogHandler currentLogHandler6 = LogWrapperKt.getCurrentLogHandler();
                if (config.getLogLevel().compareTo(logLevel4) <= 0) {
                    String str8 = "[Purchases] - " + logLevel4.name();
                    String str9 = String.format(NetworkStrings.API_REQUEST_COMPLETED, Arrays.copyOf(new Object[]{connection.getRequestMethod(), path, Integer.valueOf(responseCode)}, 3));
                    q.f(str9, "format(...)");
                    currentLogHandler6.d(str8, str9);
                }
                if (fully == null) {
                    throw new IOException(NetworkStrings.HTTP_RESPONSE_PAYLOAD_NULL);
                }
                if (!this.appConfig.getRunningTests() || (requestResponseListener = this.requestResponseListener) == null) {
                    str = strCreateRandomNonce;
                    z12 = zShouldVerifyEndpoint;
                    fully = fully;
                    url3 = url4;
                    str2 = postParamsForSigningHeaderIfNeeded;
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Map<String, List<String>> headerFields = connection.getHeaderFields();
                    q.f(headerFields, "connection.headerFields");
                    for (Map.Entry<String, List<String>> entry : headerFields.entrySet()) {
                        String key = entry.getKey();
                        List<String> values = entry.getValue();
                        if (key != null) {
                            q.f(values, "values");
                            if (!values.isEmpty()) {
                                linkedHashMap.put(key, AbstractC2399p.k0(values, ", ", null, null, 0, null, null, 62, null));
                            }
                        }
                    }
                    try {
                        URL url5 = new URL(url, path);
                        String string = url5.toString();
                        q.f(string, "fullURL.toString()");
                        String requestMethod = connection.getRequestMethod();
                        q.f(requestMethod, "connection.requestMethod");
                        z12 = zShouldVerifyEndpoint;
                        url3 = url4;
                        str2 = postParamsForSigningHeaderIfNeeded;
                        str = strCreateRandomNonce;
                        try {
                            try {
                                requestResponseListener.onRequestResponse(string, requestMethod, getHeaders(map2, url5, z11, str, z12, str2), jSONObjectConvertToJSON$purchases_defaultsBc8Release != null ? jSONObjectConvertToJSON$purchases_defaultsBc8Release.toString() : null, responseCode, linkedHashMap, fully);
                                responseCode = responseCode;
                                fully = fully;
                            } catch (Throwable th4) {
                                th = th4;
                                responseCode = responseCode;
                                LogLevel logLevel5 = LogLevel.WARN;
                                LogHandler currentLogHandler7 = LogWrapperKt.getCurrentLogHandler();
                                if (Config.INSTANCE.getLogLevel().compareTo(logLevel5) <= 0) {
                                    currentLogHandler7.w("[Purchases] - " + logLevel5.name(), "RequestResponseListener error: " + th.getMessage());
                                }
                            }
                        } catch (Throwable th5) {
                            th = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str = strCreateRandomNonce;
                        z12 = zShouldVerifyEndpoint;
                        url3 = url4;
                        str2 = postParamsForSigningHeaderIfNeeded;
                    }
                }
                if (z12 && RCHTTPStatusCodes.INSTANCE.isSuccessful(responseCode)) {
                    str3 = fully;
                    httpURLConnection = connection;
                    str4 = path;
                    verificationResultVerifyResponse = verifyResponse(str4, httpURLConnection, str3, str, str2);
                    hTTPClient = this;
                } else {
                    hTTPClient = this;
                    str3 = fully;
                    httpURLConnection = connection;
                    str4 = path;
                    verificationResultVerifyResponse = VerificationResult.NOT_REQUESTED;
                }
                VerificationResult verificationResult = verificationResultVerifyResponse;
                if (verificationResult == VerificationResult.FAILED && (hTTPClient.signingManager.getSignatureVerificationMode() instanceof SignatureVerificationMode.Enforced)) {
                    throw new SignatureVerificationException(str4);
                }
                boolean loadShedderHeader = hTTPClient.getLoadShedderHeader(httpURLConnection);
                ETagManager eTagManager = hTTPClient.eTagManager;
                String eTagHeader = hTTPClient.getETagHeader(httpURLConnection);
                String string2 = url3.toString();
                q.f(string2, "fullURL.toString()");
                return eTagManager.getHTTPResultFromCacheOrBackend$purchases_defaultsBc8Release(responseCode, str3, eTagHeader, string2, z11, hTTPClient.getRequestDateHeader(httpURLConnection), verificationResult, loadShedderHeader, z10);
            } catch (Throwable th7) {
                th = th7;
                inputStream = inputStream2;
            }
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    private static final boolean performRequest$canUseFallback(Endpoint endpoint, int i10, List<URL> list) {
        return endpoint.getSupportsFallbackBaseURLs() && i10 >= 0 && i10 < list.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ HTTPResult performRequest$default(HTTPClient hTTPClient, URL url, Endpoint endpoint, Map map, List list, Map map2, boolean z10, List list2, int i10, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            z10 = false;
        }
        if ((i11 & 64) != 0) {
            list2 = AbstractC2399p.k();
        }
        if ((i11 & CipherStorageKeystoreAesGcm.IV.TAG_LENGTH) != 0) {
            i10 = 0;
        }
        return hTTPClient.performRequest(url, endpoint, map, list, map2, z10, list2, i10);
    }

    private static final HTTPResult performRequest$performRequestToFallbackURL(List<URL> list, int i10, HTTPClient hTTPClient, Endpoint endpoint, Map<String, ? extends Object> map, List<p293vb.q> list2, Map<String, String> map2, boolean z10) {
        LogHandler currentLogHandler;
        String str;
        String str2;
        URL url = list.get(i10);
        LogIntent logIntent = LogIntent.DEBUG;
        HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1 hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1 = new HTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1(logIntent, endpoint, url);
        switch (LogWrapperKt.WhenMappings.$EnumSwitchMapping$0[logIntent.ordinal()]) {
            case 1:
                LogLevel logLevel = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                    str = "[Purchases] - " + logLevel.name();
                    str2 = (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case 2:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke(), null);
                break;
            case 3:
                LogLevel logLevel2 = LogLevel.WARN;
                LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                    currentLogHandler2.w("[Purchases] - " + logLevel2.name(), (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke());
                }
                break;
            case 4:
                LogLevel logLevel3 = LogLevel.INFO;
                LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                    currentLogHandler3.i("[Purchases] - " + logLevel3.name(), (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke());
                }
                break;
            case 5:
                LogLevel logLevel4 = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel4) <= 0) {
                    str = "[Purchases] - " + logLevel4.name();
                    str2 = (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case 6:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke(), null);
                break;
            case 7:
                LogLevel logLevel5 = LogLevel.INFO;
                LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel5) <= 0) {
                    currentLogHandler4.i("[Purchases] - " + logLevel5.name(), (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke());
                }
                break;
            case 8:
                LogLevel logLevel6 = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel6) <= 0) {
                    str = "[Purchases] - " + logLevel6.name();
                    str2 = (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case Spacing.BLOCK /* 9 */:
                LogLevel logLevel7 = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel7) <= 0) {
                    str = "[Purchases] - " + logLevel7.name();
                    str2 = (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case Spacing.BLOCK_END /* 10 */:
                LogLevel logLevel8 = LogLevel.WARN;
                LogHandler currentLogHandler5 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel8) <= 0) {
                    currentLogHandler5.w("[Purchases] - " + logLevel8.name(), (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke());
                }
                break;
            case Spacing.BLOCK_START /* 11 */:
                LogLevel logLevel9 = LogLevel.WARN;
                LogHandler currentLogHandler6 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel9) <= 0) {
                    currentLogHandler6.w("[Purchases] - " + logLevel9.name(), (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke());
                }
                break;
            case 12:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke(), null);
                break;
            case 13:
                LogLevel logLevel10 = LogLevel.WARN;
                LogHandler currentLogHandler7 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel10) <= 0) {
                    currentLogHandler7.w("[Purchases] - " + logLevel10.name(), (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke());
                }
                break;
            case 14:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$performRequestToFallbackURL$$inlined$log$1.invoke(), null);
                break;
        }
        return hTTPClient.performRequest(url, endpoint, map, list2, map2, z10, list, i10 + 1);
    }

    private final String readFully(InputStream inputStream) {
        return Gb.q.d(buffer(inputStream));
    }

    private final String toCurlRequest(HTTPRequest hTTPRequest) {
        StringBuilder sb2 = new StringBuilder("curl -v ");
        String str = hTTPRequest.getBody() == null ? "GET" : "POST";
        sb2.append("-X ");
        sb2.append(str);
        sb2.append(" \\\n  ");
        for (Map.Entry<String, String> entry : hTTPRequest.getHeaders().entrySet()) {
            sb2.append("-H \"");
            sb2.append(entry.getKey());
            sb2.append(Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR);
            sb2.append(entry.getValue());
            sb2.append("\" \\\n  ");
        }
        if (hTTPRequest.getBody() != null) {
            sb2.append("-d '");
            sb2.append(hTTPRequest.getBody().toString());
            sb2.append("' \\\n  ");
        }
        sb2.append("\"");
        sb2.append(hTTPRequest.getFullURL());
        sb2.append("\"");
        String string = sb2.toString();
        q.f(string, "builder.toString()");
        return string;
    }

    private final void trackHttpRequestPerformedIfNeeded(URL url, Endpoint endpoint, Date date, boolean z10, HTTPResult hTTPResult, boolean z11, IOException iOException) {
        int responseCode;
        VerificationResult verificationResult;
        DiagnosticsTracker diagnosticsTracker = this.diagnosticsTrackerIfEnabled;
        if (diagnosticsTracker != null) {
            long jBetween = DurationExtensionsKt.between(Sb.a.f7295b, date, this.dateProvider.getNow());
            if (z10) {
                responseCode = hTTPResult != null ? hTTPResult.getResponseCode() : RCHTTPStatusCodes.NOT_MODIFIED;
            } else {
                responseCode = -1;
            }
            int i10 = responseCode;
            HTTPResult.Origin origin = hTTPResult != null ? hTTPResult.getOrigin() : null;
            if (hTTPResult == null || (verificationResult = hTTPResult.getVerificationResult()) == null) {
                verificationResult = VerificationResult.NOT_REQUESTED;
            }
            VerificationResult verificationResult2 = verificationResult;
            boolean z12 = z10 && RCHTTPStatusCodes.INSTANCE.isSuccessful(i10);
            ConnectionErrorReason connectionErrorReasonFromIOException = iOException != null ? ConnectionErrorReason.Companion.fromIOException(iOException) : null;
            String host = url.getHost();
            q.f(host, "baseURL.host");
            diagnosticsTracker.m175trackHttpRequestPerformedXzGXFE(host, endpoint, jBetween, z12, i10, hTTPResult != null ? hTTPResult.getBackendErrorCode() : null, origin, verificationResult2, z11, connectionErrorReasonFromIOException);
        }
    }

    private final VerificationResult verifyResponse(String str, URLConnection uRLConnection, String str2, String str3, String str4) {
        return this.signingManager.verifyResponse(str, uRLConnection.getHeaderField(HTTPResult.SIGNATURE_HEADER_NAME), str3, str2, getRequestTimeHeader(uRLConnection), getETagHeader(uRLConnection), str4);
    }

    private final void writeFully(BufferedWriter bufferedWriter, String str) throws IOException {
        bufferedWriter.write(str);
        bufferedWriter.flush();
    }

    public final void clearCaches() {
        this.eTagManager.clearCaches$purchases_defaultsBc8Release();
    }

    public final SigningManager getSigningManager() {
        return this.signingManager;
    }

    public final HTTPResult performRequest(URL baseURL, Endpoint endpoint, Map<String, ? extends Object> map, List<p293vb.q> list, Map<String, String> requestHeaders, boolean z10, List<URL> fallbackBaseURLs, int i10) throws Throwable {
        IOException iOException;
        boolean z11;
        HTTPResult hTTPResult;
        Endpoint endpoint2;
        IOException iOException2;
        HTTPResult hTTPResult2;
        IOException iOException3;
        HTTPResult hTTPResult3;
        LogHandler currentLogHandler;
        String str;
        String str2;
        IOException iOException4;
        HTTPResult hTTPResultPerformRequest$performRequestToFallbackURL;
        HTTPClient hTTPClient = this;
        q.g(baseURL, "baseURL");
        q.g(endpoint, "endpoint");
        q.g(requestHeaders, "requestHeaders");
        q.g(fallbackBaseURLs, "fallbackBaseURLs");
        boolean z12 = i10 == 0;
        Date now = hTTPClient.dateProvider.getNow();
        HTTPTimeoutManager.RequestResult requestResult = HTTPTimeoutManager.RequestResult.OTHER_RESULT;
        try {
            HTTPResult hTTPResultPerformCall = hTTPClient.performCall(baseURL, i10 > 0, endpoint, map, list, requestHeaders, z10);
            z11 = true;
            if (z12 && hTTPResultPerformCall != null) {
                try {
                    if (RCHTTPStatusCodes.INSTANCE.isSuccessful(hTTPResultPerformCall.getResponseCode())) {
                        requestResult = HTTPTimeoutManager.RequestResult.SUCCESS_ON_MAIN_BACKEND;
                    }
                } catch (IOException e10) {
                    iOException2 = e10;
                    hTTPResult2 = hTTPResultPerformCall;
                    z11 = true;
                    endpoint2 = endpoint;
                    try {
                        try {
                            if ((iOException2 instanceof SocketTimeoutException) && z12) {
                                try {
                                    if (performRequest$canUseFallback(endpoint2, i10, fallbackBaseURLs)) {
                                        requestResult = HTTPTimeoutManager.RequestResult.TIMEOUT_ON_MAIN_BACKEND_FOR_FALLBACK_SUPPORTED_ENDPOINT;
                                        iOException4 = iOException2;
                                        try {
                                            hTTPResultPerformRequest$performRequestToFallbackURL = performRequest$performRequestToFallbackURL(fallbackBaseURLs, i10, this, endpoint2, map, list, requestHeaders, z10);
                                            hTTPClient = this;
                                        } catch (Throwable th) {
                                            th = th;
                                            hTTPClient = this;
                                            iOException = iOException4;
                                            hTTPResult = hTTPResult2;
                                            now = now;
                                            z11 = z11;
                                            hTTPClient.timeoutManager.recordRequestResult(requestResult);
                                            hTTPClient.trackHttpRequestPerformedIfNeeded(baseURL, endpoint, now, z11, hTTPResult, z10, iOException);
                                            throw th;
                                        }
                                    }
                                    hTTPResult3 = hTTPResultPerformRequest$performRequestToFallbackURL;
                                    hTTPClient.timeoutManager.recordRequestResult(requestResult);
                                    iOException3 = iOException4;
                                    z11 = z11;
                                } catch (Throwable th2) {
                                    th = th2;
                                    iOException4 = iOException2;
                                }
                            }
                            if (!performRequest$canUseFallback(endpoint2, i10, fallbackBaseURLs)) {
                                hTTPClient = this;
                                iOException = iOException4;
                                try {
                                    throw iOException;
                                } catch (Throwable th3) {
                                    th = th3;
                                    hTTPResult = hTTPResult2;
                                    hTTPClient.timeoutManager.recordRequestResult(requestResult);
                                    hTTPClient.trackHttpRequestPerformedIfNeeded(baseURL, endpoint, now, z11, hTTPResult, z10, iOException);
                                    throw th;
                                }
                            }
                            try {
                                hTTPResultPerformRequest$performRequestToFallbackURL = performRequest$performRequestToFallbackURL(fallbackBaseURLs, i10, this, endpoint2, map, list, requestHeaders, z10);
                                hTTPClient = this;
                                hTTPResult3 = hTTPResultPerformRequest$performRequestToFallbackURL;
                                hTTPClient.timeoutManager.recordRequestResult(requestResult);
                                iOException3 = iOException4;
                                z11 = z11;
                            } catch (Throwable th4) {
                                th = th4;
                                hTTPClient = this;
                                iOException = iOException4;
                                hTTPResult = hTTPResult2;
                                hTTPClient.timeoutManager.recordRequestResult(requestResult);
                                hTTPClient.trackHttpRequestPerformedIfNeeded(baseURL, endpoint, now, z11, hTTPResult, z10, iOException);
                                throw th;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            hTTPClient = this;
                        }
                        iOException4 = iOException2;
                    } catch (Throwable th6) {
                        th = th6;
                        iOException = iOException2;
                        hTTPClient = this;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    hTTPResult = hTTPResultPerformCall;
                    now = now;
                    iOException = null;
                    hTTPClient.timeoutManager.recordRequestResult(requestResult);
                    hTTPClient.trackHttpRequestPerformedIfNeeded(baseURL, endpoint, now, z11, hTTPResult, z10, iOException);
                    throw th;
                }
            }
            hTTPClient.timeoutManager.recordRequestResult(requestResult);
            hTTPResult3 = hTTPResultPerformCall;
            iOException3 = null;
        } catch (IOException e11) {
            endpoint2 = endpoint;
            iOException2 = e11;
            z11 = false;
            hTTPResult2 = null;
        } catch (Throwable th8) {
            th = th8;
            iOException = null;
            hTTPClient = this;
            z11 = false;
            now = now;
            hTTPResult = null;
        }
        hTTPClient.trackHttpRequestPerformedIfNeeded(baseURL, endpoint, now, z11, hTTPResult3, z10, iOException3);
        HTTPResult hTTPResult4 = hTTPResult3;
        if (hTTPResult4 != null) {
            return (RCHTTPStatusCodes.INSTANCE.isServerError(hTTPResult4.getResponseCode()) && performRequest$canUseFallback(endpoint, i10, fallbackBaseURLs)) ? performRequest$performRequestToFallbackURL(fallbackBaseURLs, i10, this, endpoint, map, list, requestHeaders, z10) : hTTPResult4;
        }
        LogIntent logIntent = LogIntent.WARNING;
        HTTPClient$performRequest$$inlined$log$1 hTTPClient$performRequest$$inlined$log$1 = new HTTPClient$performRequest$$inlined$log$1(logIntent);
        switch (LogWrapperKt.WhenMappings.$EnumSwitchMapping$0[logIntent.ordinal()]) {
            case 1:
                LogLevel logLevel = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel) <= 0) {
                    str = "[Purchases] - " + logLevel.name();
                    str2 = (String) hTTPClient$performRequest$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case 2:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$$inlined$log$1.invoke(), null);
                break;
            case 3:
                LogLevel logLevel2 = LogLevel.WARN;
                LogHandler currentLogHandler2 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel2) <= 0) {
                    currentLogHandler2.w("[Purchases] - " + logLevel2.name(), (String) hTTPClient$performRequest$$inlined$log$1.invoke());
                }
                break;
            case 4:
                LogLevel logLevel3 = LogLevel.INFO;
                LogHandler currentLogHandler3 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel3) <= 0) {
                    currentLogHandler3.i("[Purchases] - " + logLevel3.name(), (String) hTTPClient$performRequest$$inlined$log$1.invoke());
                }
                break;
            case 5:
                LogLevel logLevel4 = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel4) <= 0) {
                    str = "[Purchases] - " + logLevel4.name();
                    str2 = (String) hTTPClient$performRequest$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case 6:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$$inlined$log$1.invoke(), null);
                break;
            case 7:
                LogLevel logLevel5 = LogLevel.INFO;
                LogHandler currentLogHandler4 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel5) <= 0) {
                    currentLogHandler4.i("[Purchases] - " + logLevel5.name(), (String) hTTPClient$performRequest$$inlined$log$1.invoke());
                }
                break;
            case 8:
                LogLevel logLevel6 = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel6) <= 0) {
                    str = "[Purchases] - " + logLevel6.name();
                    str2 = (String) hTTPClient$performRequest$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case Spacing.BLOCK /* 9 */:
                LogLevel logLevel7 = LogLevel.DEBUG;
                currentLogHandler = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel7) <= 0) {
                    str = "[Purchases] - " + logLevel7.name();
                    str2 = (String) hTTPClient$performRequest$$inlined$log$1.invoke();
                    currentLogHandler.d(str, str2);
                }
                break;
            case Spacing.BLOCK_END /* 10 */:
                LogLevel logLevel8 = LogLevel.WARN;
                LogHandler currentLogHandler5 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel8) <= 0) {
                    currentLogHandler5.w("[Purchases] - " + logLevel8.name(), (String) hTTPClient$performRequest$$inlined$log$1.invoke());
                }
                break;
            case Spacing.BLOCK_START /* 11 */:
                LogLevel logLevel9 = LogLevel.WARN;
                LogHandler currentLogHandler6 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel9) <= 0) {
                    currentLogHandler6.w("[Purchases] - " + logLevel9.name(), (String) hTTPClient$performRequest$$inlined$log$1.invoke());
                }
                break;
            case 12:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$$inlined$log$1.invoke(), null);
                break;
            case 13:
                LogLevel logLevel10 = LogLevel.WARN;
                LogHandler currentLogHandler7 = LogWrapperKt.getCurrentLogHandler();
                if (Config.INSTANCE.getLogLevel().compareTo(logLevel10) <= 0) {
                    currentLogHandler7.w("[Purchases] - " + logLevel10.name(), (String) hTTPClient$performRequest$$inlined$log$1.invoke());
                }
                break;
            case 14:
                LogWrapperKt.getCurrentLogHandler().e("[Purchases] - ERROR", (String) hTTPClient$performRequest$$inlined$log$1.invoke(), null);
                break;
        }
        return performRequest(baseURL, endpoint, map, list, requestHeaders, true, fallbackBaseURLs, i10);
    }

    private final BufferedWriter buffer(OutputStream outputStream) {
        return new BufferedWriter(new OutputStreamWriter(outputStream));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HTTPClient(AppConfig appConfig, ETagManager eTagManager, DiagnosticsTracker diagnosticsTracker, SigningManager signingManager, StorefrontProvider storefrontProvider, DateProvider dateProvider, MapConverter mapConverter, LocaleProvider localeProvider, ForceServerErrorStrategy forceServerErrorStrategy, RequestResponseListener requestResponseListener, HTTPTimeoutManager hTTPTimeoutManager, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        DateProvider defaultDateProvider = (i10 & 32) != 0 ? new DefaultDateProvider() : dateProvider;
        this(appConfig, eTagManager, diagnosticsTracker, signingManager, storefrontProvider, defaultDateProvider, (i10 & 64) != 0 ? new MapConverter() : mapConverter, localeProvider, (i10 & 256) != 0 ? null : forceServerErrorStrategy, (i10 & 512) != 0 ? null : requestResponseListener, (i10 & 1024) != 0 ? new HTTPTimeoutManager(appConfig, defaultDateProvider) : hTTPTimeoutManager);
    }
}
