package com.facebook.react.packagerconnection;

import Cc.C0717h;
import android.os.Handler;
import android.os.Looper;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.TimeUnit;
import nc.B;
import nc.D;
import nc.H;
import nc.I;
import nc.z;
import p298w3.a;

/* JADX INFO: loaded from: classes.dex */
public final class ReconnectingWebSocket extends I {
    private static final int RECONNECT_DELAY_MS = 2000;
    private static final String TAG = "ReconnectingWebSocket";
    private ConnectionCallback mConnectionCallback;
    private MessageCallback mMessageCallback;
    private final z mOkHttpClient;
    private boolean mSuppressConnectionErrors;
    private final String mUrl;
    private H mWebSocket;
    private boolean mClosed = false;
    private final Handler mHandler = new Handler(Looper.getMainLooper());

    public interface ConnectionCallback {
        void onConnected();

        void onDisconnected();
    }

    public interface MessageCallback {
        void onMessage(C0717h c0717h);

        void onMessage(String str);
    }

    public ReconnectingWebSocket(String str, MessageCallback messageCallback, ConnectionCallback connectionCallback) {
        this.mUrl = str;
        this.mMessageCallback = messageCallback;
        this.mConnectionCallback = connectionCallback;
        z.a aVar = new z.a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.mOkHttpClient = aVar.g(10L, timeUnit).W(10L, timeUnit).T(0L, TimeUnit.MINUTES).c();
    }

    private void abort(String str, Throwable th) {
        a.n(TAG, "Error occurred, shutting down websocket connection: " + str, th);
        closeWebSocketQuietly();
    }

    private void closeWebSocketQuietly() {
        H h10 = this.mWebSocket;
        if (h10 != null) {
            try {
                h10.d(1000, "End of session");
            } catch (Exception unused) {
            }
            this.mWebSocket = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void delayedReconnect() {
        if (!this.mClosed) {
            connect();
        }
    }

    private void reconnect() {
        if (this.mClosed) {
            throw new IllegalStateException("Can't reconnect closed client");
        }
        if (!this.mSuppressConnectionErrors) {
            a.I(TAG, "Couldn't connect to \"" + this.mUrl + "\", will silently retry");
            this.mSuppressConnectionErrors = true;
        }
        this.mHandler.postDelayed(new Runnable() { // from class: com.facebook.react.packagerconnection.ReconnectingWebSocket.1
            @Override // java.lang.Runnable
            public void run() {
                ReconnectingWebSocket.this.delayedReconnect();
            }
        }, HTTPTimeoutManager.REDUCED_TIMEOUT_MS);
    }

    public void closeQuietly() {
        this.mClosed = true;
        closeWebSocketQuietly();
        this.mMessageCallback = null;
        ConnectionCallback connectionCallback = this.mConnectionCallback;
        if (connectionCallback != null) {
            connectionCallback.onDisconnected();
        }
    }

    public void connect() {
        if (this.mClosed) {
            throw new IllegalStateException("Can't connect closed client");
        }
        this.mOkHttpClient.A(new B.a().m(this.mUrl).b(), this);
    }

    @Override // nc.I
    public synchronized void onClosed(H h10, int i10, String str) {
        try {
            this.mWebSocket = null;
            if (!this.mClosed) {
                ConnectionCallback connectionCallback = this.mConnectionCallback;
                if (connectionCallback != null) {
                    connectionCallback.onDisconnected();
                }
                reconnect();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // nc.I
    public synchronized void onFailure(H h10, Throwable th, D d10) {
        try {
            if (this.mWebSocket != null) {
                abort("Websocket exception", th);
            }
            if (!this.mClosed) {
                ConnectionCallback connectionCallback = this.mConnectionCallback;
                if (connectionCallback != null) {
                    connectionCallback.onDisconnected();
                }
                reconnect();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // nc.I
    public synchronized void onMessage(H h10, String str) {
        MessageCallback messageCallback = this.mMessageCallback;
        if (messageCallback != null) {
            messageCallback.onMessage(str);
        }
    }

    @Override // nc.I
    public synchronized void onOpen(H h10, D d10) {
        this.mWebSocket = h10;
        this.mSuppressConnectionErrors = false;
        ConnectionCallback connectionCallback = this.mConnectionCallback;
        if (connectionCallback != null) {
            connectionCallback.onConnected();
        }
    }

    public synchronized void sendMessage(String str) {
        H h10 = this.mWebSocket;
        if (h10 == null) {
            throw new ClosedChannelException();
        }
        h10.send(str);
    }

    @Override // nc.I
    public synchronized void onMessage(H h10, C0717h c0717h) {
        MessageCallback messageCallback = this.mMessageCallback;
        if (messageCallback != null) {
            messageCallback.onMessage(c0717h);
        }
    }

    public synchronized void sendMessage(C0717h c0717h) {
        H h10 = this.mWebSocket;
        if (h10 != null) {
            h10.b(c0717h);
        } else {
            throw new ClosedChannelException();
        }
    }
}
