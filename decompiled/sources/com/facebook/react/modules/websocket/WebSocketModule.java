package com.facebook.react.modules.websocket;

import Cc.C0717h;
import com.amazon.a.a.o.b.f;
import com.facebook.fbreact.specs.NativeWebSocketModuleSpec;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.modules.network.CustomClientBuilder;
import com.facebook.react.modules.network.ForwardingCookieHandler;
import io.sentry.clientreport.DiscardedEvent;
import io.sentry.util.HttpUtils;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import nc.B;
import nc.D;
import nc.H;
import nc.I;
import nc.z;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
@ReactModule(name = NativeWebSocketModuleSpec.NAME)
public final class WebSocketModule extends NativeWebSocketModuleSpec {
    private static CustomClientBuilder customClientBuilder;
    private final Map<Integer, ContentHandler> mContentHandlers;
    private ForwardingCookieHandler mCookieHandler;
    private final Map<Integer, H> mWebSocketConnections;

    public interface ContentHandler {
        void onMessage(C0717h c0717h, WritableMap writableMap);

        void onMessage(String str, WritableMap writableMap);
    }

    public WebSocketModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mWebSocketConnections = new ConcurrentHashMap();
        this.mContentHandlers = new ConcurrentHashMap();
        this.mCookieHandler = new ForwardingCookieHandler(reactApplicationContext);
    }

    private static void applyCustomBuilder(z.a aVar) {
        CustomClientBuilder customClientBuilder2 = customClientBuilder;
        if (customClientBuilder2 != null) {
            customClientBuilder2.apply(aVar);
        }
    }

    private String getCookie(String str) {
        try {
            List<String> list = this.mCookieHandler.get(new URI(getDefaultOrigin(str)), new HashMap()).get(HttpUtils.COOKIE_HEADER_NAME);
            if (list != null && !list.isEmpty()) {
                return list.get(0);
            }
            return null;
        } catch (IOException | URISyntaxException unused) {
            throw new IllegalArgumentException("Unable to get cookie from " + str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    private static String getDefaultOrigin(String str) {
        byte b10;
        try {
            String str2 = "";
            URI uri = new URI(str);
            String scheme = uri.getScheme();
            int iHashCode = scheme.hashCode();
            if (iHashCode != 3804) {
                if (iHashCode != 118039) {
                    if (iHashCode != 3213448) {
                        if (iHashCode == 99617003 && scheme.equals("https")) {
                            b10 = 3;
                        } else {
                            b10 = -1;
                        }
                    } else if (scheme.equals("http")) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                } else if (scheme.equals("wss")) {
                    b10 = 0;
                } else {
                    b10 = -1;
                }
            } else if (scheme.equals("ws")) {
                b10 = 1;
            } else {
                b10 = -1;
            }
            if (b10 == 0) {
                str2 = "https";
            } else if (b10 == 1) {
                str2 = "http";
            } else if (b10 == 2 || b10 == 3) {
                str2 = "" + uri.getScheme();
            }
            return uri.getPort() != -1 ? String.format("%s://%s:%s", str2, uri.getHost(), Integer.valueOf(uri.getPort())) : String.format("%s://%s", str2, uri.getHost());
        } catch (URISyntaxException unused) {
            throw new IllegalArgumentException("Unable to set " + str + " as default origin header");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyWebSocketFailed(int i10, String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i10);
        writableMapCreateMap.putString("message", str);
        sendEvent("websocketFailed", writableMapCreateMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(String str, WritableMap writableMap) {
        ReactApplicationContext reactApplicationContext = getReactApplicationContext();
        if (reactApplicationContext.hasActiveReactInstance()) {
            reactApplicationContext.emitDeviceEvent(str, writableMap);
        }
    }

    public static void setCustomClientBuilder(CustomClientBuilder customClientBuilder2) {
        customClientBuilder = customClientBuilder2;
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void addListener(String str) {
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void close(double d10, String str, double d11) {
        int i10 = (int) d11;
        H h10 = this.mWebSocketConnections.get(Integer.valueOf(i10));
        if (h10 == null) {
            return;
        }
        try {
            h10.d((int) d10, str);
            this.mWebSocketConnections.remove(Integer.valueOf(i10));
            this.mContentHandlers.remove(Integer.valueOf(i10));
        } catch (Exception e10) {
            a.n(ReactConstants.TAG, "Could not close WebSocket connection for id " + i10, e10);
        }
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void connect(String str, ReadableArray readableArray, ReadableMap readableMap, double d10) {
        boolean z10;
        final int i10 = (int) d10;
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        z.a aVarT = aVar.g(10L, timeUnit).W(10L, timeUnit).T(0L, TimeUnit.MINUTES);
        applyCustomBuilder(aVarT);
        z zVarC = aVarT.c();
        B.a aVarM = new B.a().l(Integer.valueOf(i10)).m(str);
        String cookie = getCookie(str);
        if (cookie != null) {
            aVarM.a(HttpUtils.COOKIE_HEADER_NAME, cookie);
        }
        if (readableMap != null && readableMap.hasKey("headers") && readableMap.getType("headers").equals(ReadableType.Map)) {
            ReadableMap map = readableMap.getMap("headers");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            z10 = false;
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                if (ReadableType.String.equals(map.getType(strNextKey))) {
                    if (strNextKey.equalsIgnoreCase("origin")) {
                        z10 = true;
                    }
                    aVarM.a(strNextKey, map.getString(strNextKey));
                } else {
                    a.I(ReactConstants.TAG, "Ignoring: requested " + strNextKey + ", value not a string");
                }
            }
        } else {
            z10 = false;
        }
        if (!z10) {
            aVarM.a("origin", getDefaultOrigin(str));
        }
        if (readableArray != null && readableArray.size() > 0) {
            StringBuilder sb2 = new StringBuilder("");
            for (int i11 = 0; i11 < readableArray.size(); i11++) {
                String strTrim = readableArray.getString(i11).trim();
                if (!strTrim.isEmpty() && !strTrim.contains(f.f17904a)) {
                    sb2.append(strTrim);
                    sb2.append(f.f17904a);
                }
            }
            if (sb2.length() > 0) {
                sb2.replace(sb2.length() - 1, sb2.length(), "");
                aVarM.a("Sec-WebSocket-Protocol", sb2.toString());
            }
        }
        zVarC.A(aVarM.b(), new I() { // from class: com.facebook.react.modules.websocket.WebSocketModule.1
            @Override // nc.I
            public void onClosed(H h10, int i12, String str2) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("id", i10);
                writableMapCreateMap.putInt("code", i12);
                writableMapCreateMap.putString(DiscardedEvent.JsonKeys.REASON, str2);
                WebSocketModule.this.sendEvent("websocketClosed", writableMapCreateMap);
            }

            @Override // nc.I
            public void onClosing(H h10, int i12, String str2) {
                h10.d(i12, str2);
            }

            @Override // nc.I
            public void onFailure(H h10, Throwable th, D d11) {
                WebSocketModule.this.notifyWebSocketFailed(i10, th.getMessage());
            }

            @Override // nc.I
            public void onMessage(H h10, String str2) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("id", i10);
                writableMapCreateMap.putString("type", "text");
                ContentHandler contentHandler = (ContentHandler) WebSocketModule.this.mContentHandlers.get(Integer.valueOf(i10));
                if (contentHandler != null) {
                    contentHandler.onMessage(str2, writableMapCreateMap);
                } else {
                    writableMapCreateMap.putString("data", str2);
                }
                WebSocketModule.this.sendEvent("websocketMessage", writableMapCreateMap);
            }

            @Override // nc.I
            public void onOpen(H h10, D d11) {
                WebSocketModule.this.mWebSocketConnections.put(Integer.valueOf(i10), h10);
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("id", i10);
                writableMapCreateMap.putString("protocol", d11.M("Sec-WebSocket-Protocol", ""));
                WebSocketModule.this.sendEvent("websocketOpen", writableMapCreateMap);
            }

            @Override // nc.I
            public void onMessage(H h10, C0717h c0717h) {
                WritableMap writableMapCreateMap = Arguments.createMap();
                writableMapCreateMap.putInt("id", i10);
                writableMapCreateMap.putString("type", "binary");
                ContentHandler contentHandler = (ContentHandler) WebSocketModule.this.mContentHandlers.get(Integer.valueOf(i10));
                if (contentHandler != null) {
                    contentHandler.onMessage(c0717h, writableMapCreateMap);
                } else {
                    writableMapCreateMap.putString("data", c0717h.a());
                }
                WebSocketModule.this.sendEvent("websocketMessage", writableMapCreateMap);
            }
        });
        zVarC.p().d().shutdown();
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        Iterator<H> it = this.mWebSocketConnections.values().iterator();
        while (it.hasNext()) {
            it.next().d(1001, null);
        }
        this.mWebSocketConnections.clear();
        this.mContentHandlers.clear();
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void ping(double d10) {
        int i10 = (int) d10;
        H h10 = this.mWebSocketConnections.get(Integer.valueOf(i10));
        if (h10 != null) {
            try {
                h10.b(C0717h.f1453e);
                return;
            } catch (Exception e10) {
                notifyWebSocketFailed(i10, e10.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i10);
        writableMapCreateMap.putString("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i10);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString(DiscardedEvent.JsonKeys.REASON, "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i10));
        this.mContentHandlers.remove(Integer.valueOf(i10));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void removeListeners(double d10) {
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void send(String str, double d10) {
        int i10 = (int) d10;
        H h10 = this.mWebSocketConnections.get(Integer.valueOf(i10));
        if (h10 != null) {
            try {
                h10.send(str);
                return;
            } catch (Exception e10) {
                notifyWebSocketFailed(i10, e10.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i10);
        writableMapCreateMap.putString("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i10);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString(DiscardedEvent.JsonKeys.REASON, "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i10));
        this.mContentHandlers.remove(Integer.valueOf(i10));
    }

    @Override // com.facebook.fbreact.specs.NativeWebSocketModuleSpec
    public void sendBinary(String str, double d10) {
        int i10 = (int) d10;
        H h10 = this.mWebSocketConnections.get(Integer.valueOf(i10));
        if (h10 != null) {
            try {
                h10.b(C0717h.e(str));
                return;
            } catch (Exception e10) {
                notifyWebSocketFailed(i10, e10.getMessage());
                return;
            }
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt("id", i10);
        writableMapCreateMap.putString("message", "client is null");
        sendEvent("websocketFailed", writableMapCreateMap);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putInt("id", i10);
        writableMapCreateMap2.putInt("code", 0);
        writableMapCreateMap2.putString(DiscardedEvent.JsonKeys.REASON, "client is null");
        sendEvent("websocketClosed", writableMapCreateMap2);
        this.mWebSocketConnections.remove(Integer.valueOf(i10));
        this.mContentHandlers.remove(Integer.valueOf(i10));
    }

    public void setContentHandler(int i10, ContentHandler contentHandler) {
        if (contentHandler != null) {
            this.mContentHandlers.put(Integer.valueOf(i10), contentHandler);
        } else {
            this.mContentHandlers.remove(Integer.valueOf(i10));
        }
    }

    public void sendBinary(C0717h c0717h, int i10) {
        H h10 = this.mWebSocketConnections.get(Integer.valueOf(i10));
        if (h10 == null) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("id", i10);
            writableMapCreateMap.putString("message", "client is null");
            sendEvent("websocketFailed", writableMapCreateMap);
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putInt("id", i10);
            writableMapCreateMap2.putInt("code", 0);
            writableMapCreateMap2.putString(DiscardedEvent.JsonKeys.REASON, "client is null");
            sendEvent("websocketClosed", writableMapCreateMap2);
            this.mWebSocketConnections.remove(Integer.valueOf(i10));
            this.mContentHandlers.remove(Integer.valueOf(i10));
            return;
        }
        try {
            h10.b(c0717h);
        } catch (Exception e10) {
            notifyWebSocketFailed(i10, e10.getMessage());
        }
    }
}
