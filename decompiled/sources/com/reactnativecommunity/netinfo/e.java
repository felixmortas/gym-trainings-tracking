package com.reactnativecommunity.netinfo;

import android.net.ConnectivityManager;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConnectivityManager f26275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WifiManager f26276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TelephonyManager f26277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ReactApplicationContext f26278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26279e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private p122i9.b f26280f = p122i9.b.UNKNOWN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private p122i9.a f26281g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f26282h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Boolean f26283i;

    e(ReactApplicationContext reactApplicationContext) {
        this.f26278d = reactApplicationContext;
        this.f26275a = (ConnectivityManager) reactApplicationContext.getSystemService("connectivity");
        this.f26276b = (WifiManager) reactApplicationContext.getApplicationContext().getSystemService("wifi");
        this.f26277c = (TelephonyManager) reactApplicationContext.getSystemService("phone");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private WritableMap b(String str) {
        WifiManager wifiManager;
        WifiInfo connectionInfo;
        WritableMap writableMapCreateMap = Arguments.createMap();
        str.getClass();
        switch (str) {
            case "ethernet":
                try {
                    Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                    while (networkInterfaces.hasMoreElements()) {
                        Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                        while (inetAddresses.hasMoreElements()) {
                            InetAddress inetAddressNextElement = inetAddresses.nextElement();
                            if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                writableMapCreateMap.putString("ipAddress", inetAddressNextElement.getHostAddress());
                                writableMapCreateMap.putString("subnet", f(inetAddressNextElement));
                                return writableMapCreateMap;
                            }
                        }
                    }
                } catch (Exception e10) {
                    e10.printStackTrace();
                }
                return writableMapCreateMap;
            case "cellular":
                p122i9.a aVar = this.f26281g;
                if (aVar != null) {
                    writableMapCreateMap.putString("cellularGeneration", aVar.f29604a);
                }
                String networkOperatorName = this.f26277c.getNetworkOperatorName();
                if (networkOperatorName != null) {
                    writableMapCreateMap.putString("carrier", networkOperatorName);
                    return writableMapCreateMap;
                }
                return writableMapCreateMap;
            case "wifi":
                if (i.b(e()) && (wifiManager = this.f26276b) != null && (connectionInfo = wifiManager.getConnectionInfo()) != null) {
                    try {
                        String ssid = connectionInfo.getSSID();
                        if (ssid != null && !ssid.contains("<unknown ssid>")) {
                            writableMapCreateMap.putString("ssid", ssid.replace("\"", ""));
                        }
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        String bssid = connectionInfo.getBSSID();
                        if (bssid != null) {
                            writableMapCreateMap.putString("bssid", bssid);
                        }
                        break;
                    } catch (Exception unused2) {
                    }
                    try {
                        writableMapCreateMap.putInt("strength", WifiManager.calculateSignalLevel(connectionInfo.getRssi(), 100));
                        break;
                    } catch (Exception unused3) {
                    }
                    try {
                        writableMapCreateMap.putInt("frequency", connectionInfo.getFrequency());
                        break;
                    } catch (Exception unused4) {
                    }
                    try {
                        byte[] byteArray = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        i.c(byteArray);
                        writableMapCreateMap.putString("ipAddress", InetAddress.getByAddress(byteArray).getHostAddress());
                        break;
                    } catch (Exception unused5) {
                    }
                    try {
                        byte[] byteArray2 = BigInteger.valueOf(connectionInfo.getIpAddress()).toByteArray();
                        i.c(byteArray2);
                        writableMapCreateMap.putString("subnet", f(InetAddress.getByAddress(byteArray2)));
                        break;
                    } catch (Exception unused6) {
                    }
                    try {
                        writableMapCreateMap.putInt("linkSpeed", connectionInfo.getLinkSpeed());
                        break;
                    } catch (Exception unused7) {
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            writableMapCreateMap.putInt("rxLinkSpeed", connectionInfo.getRxLinkSpeedMbps());
                        }
                        break;
                    } catch (Exception unused8) {
                    }
                    try {
                        if (Build.VERSION.SDK_INT >= 29) {
                            writableMapCreateMap.putInt("txLinkSpeed", connectionInfo.getTxLinkSpeedMbps());
                        }
                        break;
                    } catch (Exception unused9) {
                    }
                }
                return writableMapCreateMap;
            default:
                return writableMapCreateMap;
        }
    }

    private static String f(InetAddress inetAddress) {
        short networkPrefixLength;
        for (InterfaceAddress interfaceAddress : NetworkInterface.getByInetAddress(inetAddress).getInterfaceAddresses()) {
            if (interfaceAddress.getAddress().getAddress().length == 4) {
                networkPrefixLength = interfaceAddress.getNetworkPrefixLength();
                int i10 = (-1) << (32 - networkPrefixLength);
                return String.format(Locale.US, "%d.%d.%d.%d", Integer.valueOf((i10 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY), Integer.valueOf((i10 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY), Integer.valueOf((i10 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY), Integer.valueOf(i10 & SetSpanOperation.SPAN_MAX_PRIORITY));
            }
        }
        networkPrefixLength = 0;
        int i11 = (-1) << (32 - networkPrefixLength);
        return String.format(Locale.US, "%d.%d.%d.%d", Integer.valueOf((i11 >> 24) & SetSpanOperation.SPAN_MAX_PRIORITY), Integer.valueOf((i11 >> 16) & SetSpanOperation.SPAN_MAX_PRIORITY), Integer.valueOf((i11 >> 8) & SetSpanOperation.SPAN_MAX_PRIORITY), Integer.valueOf(i11 & SetSpanOperation.SPAN_MAX_PRIORITY));
    }

    protected WritableMap a(String str) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        boolean z10 = false;
        if (i.b(e())) {
            WifiManager wifiManager = this.f26276b;
            writableMapCreateMap.putBoolean("isWifiEnabled", wifiManager != null ? wifiManager.isWifiEnabled() : false);
        }
        writableMapCreateMap.putString("type", str != null ? str : this.f26280f.f29614a);
        boolean z11 = (this.f26280f.equals(p122i9.b.NONE) || this.f26280f.equals(p122i9.b.UNKNOWN)) ? false : true;
        writableMapCreateMap.putBoolean("isConnected", z11);
        if (this.f26282h && (str == null || str.equals(this.f26280f.f29614a))) {
            z10 = true;
        }
        writableMapCreateMap.putBoolean("isInternetReachable", z10);
        if (str == null) {
            str = this.f26280f.f29614a;
        }
        WritableMap writableMapB = b(str);
        if (z11) {
            writableMapB.putBoolean("isConnectionExpensive", c() != null ? c().isActiveNetworkMetered() : true);
        }
        writableMapCreateMap.putMap("details", writableMapB);
        return writableMapCreateMap;
    }

    ConnectivityManager c() {
        return this.f26275a;
    }

    public void d(String str, Promise promise) {
        promise.resolve(a(str));
    }

    ReactApplicationContext e() {
        return this.f26278d;
    }

    public abstract void g();

    protected void h() {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) e().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("netInfo.networkStatusDidChange", a(null));
    }

    public void i(boolean z10) {
        this.f26283i = Boolean.valueOf(z10);
        k(this.f26280f, this.f26281g, this.f26282h);
    }

    public abstract void j();

    void k(p122i9.b bVar, p122i9.a aVar, boolean z10) {
        Boolean bool = this.f26283i;
        if (bool != null) {
            z10 = bool.booleanValue();
        }
        boolean z11 = bVar != this.f26280f;
        boolean z12 = aVar != this.f26281g;
        boolean z13 = z10 != this.f26282h;
        if (z11 || z12 || z13) {
            this.f26280f = bVar;
            this.f26281g = aVar;
            this.f26282h = z10;
            if (this.f26279e) {
                h();
            }
        }
    }
}
