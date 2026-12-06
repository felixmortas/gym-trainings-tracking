package E4;

import Rb.C0867d;
import Rb.m;
import android.util.Base64;
import android.util.Log;
import com.facebook.M;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreRsaEcb;
import com.revenuecat.purchases.common.networking.HTTPTimeoutManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.J;
import kotlin.jvm.internal.q;
import org.json.JSONObject;
import p293vb.H;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f1988a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f1989b = "/.well-known/oauth/openid/keys/";

    private b() {
    }

    public static final PublicKey b(String key) throws InvalidKeySpecException {
        q.g(key, "key");
        byte[] bArrDecode = Base64.decode(m.E(m.E(m.E(key, ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, "", false, 4, null), "-----BEGIN PUBLIC KEY-----", "", false, 4, null), "-----END PUBLIC KEY-----", "", false, 4, null), 0);
        q.f(bArrDecode, "decode(pubKeyString, Base64.DEFAULT)");
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(CipherStorageKeystoreRsaEcb.ALGORITHM_RSA).generatePublic(new X509EncodedKeySpec(bArrDecode));
        q.f(publicKeyGeneratePublic, "kf.generatePublic(x509publicKey)");
        return publicKeyGeneratePublic;
    }

    public static final String c(final String kid) {
        q.g(kid, "kid");
        final URL url = new URL("https", "www." + M.v(), f1989b);
        final ReentrantLock reentrantLock = new ReentrantLock();
        final Condition conditionNewCondition = reentrantLock.newCondition();
        final J j10 = new J();
        M.u().execute(new Runnable() { // from class: E4.a
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                b.d(url, j10, kid, reentrantLock, conditionNewCondition);
            }
        });
        reentrantLock.lock();
        try {
            conditionNewCondition.await(HTTPTimeoutManager.SUPPORTED_FALLBACK_TIMEOUT_MS, TimeUnit.MILLISECONDS);
            return (String) j10.f30994a;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(URL openIdKeyUrl, J result, String kid, ReentrantLock lock, Condition condition) throws IOException {
        q.g(openIdKeyUrl, "$openIdKeyUrl");
        q.g(result, "$result");
        q.g(kid, "$kid");
        q.g(lock, "$lock");
        URLConnection uRLConnectionOpenConnection = openIdKeyUrl.openConnection();
        q.e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                q.f(inputStream, "connection.inputStream");
                String strD = Gb.q.d(new BufferedReader(new InputStreamReader(inputStream, C0867d.f6524b), 8192));
                httpURLConnection.getInputStream().close();
                result.f30994a = new JSONObject(strD).optString(kid);
                httpURLConnection.disconnect();
                lock.lock();
                try {
                    condition.signal();
                    H h10 = H.f36859a;
                } finally {
                    lock.unlock();
                }
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                lock.lock();
                try {
                    condition.signal();
                    H h11 = H.f36859a;
                    throw th;
                } finally {
                    lock.unlock();
                }
            }
        } catch (Exception e10) {
            String name = f1988a.getClass().getName();
            String message = e10.getMessage();
            if (message == null) {
                message = "Error getting public key";
            }
            Log.d(name, message);
            httpURLConnection.disconnect();
            lock.lock();
            try {
                condition.signal();
                H h12 = H.f36859a;
            } finally {
                lock.unlock();
            }
        }
    }

    public static final boolean e(PublicKey publicKey, String data, String signature) {
        q.g(publicKey, "publicKey");
        q.g(data, "data");
        q.g(signature, "signature");
        try {
            Signature signature2 = Signature.getInstance("SHA256withRSA");
            signature2.initVerify(publicKey);
            byte[] bytes = data.getBytes(C0867d.f6524b);
            q.f(bytes, "this as java.lang.String).getBytes(charset)");
            signature2.update(bytes);
            byte[] bArrDecode = Base64.decode(signature, 8);
            q.f(bArrDecode, "decode(signature, Base64.URL_SAFE)");
            return signature2.verify(bArrDecode);
        } catch (Exception unused) {
            return false;
        }
    }
}
