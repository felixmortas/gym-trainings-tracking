package p297w2;

import E2.h;
import S2.c;
import S2.k;
import android.util.Log;
import com.bumptech.glide.load.data.d;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import nc.B;
import nc.D;
import nc.E;
import nc.InterfaceC2235e;
import nc.InterfaceC2236f;
import p323y2.e;

/* JADX INFO: loaded from: classes.dex */
public class a implements d, InterfaceC2236f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2235e.a f37434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f37435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InputStream f37436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private E f37437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private d.a f37438e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile InterfaceC2235e f37439f;

    public a(InterfaceC2235e.a aVar, h hVar) {
        this.f37434a = aVar;
        this.f37435b = hVar;
    }

    @Override // com.bumptech.glide.load.data.d
    public Class a() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.d
    public void b() {
        try {
            InputStream inputStream = this.f37436c;
            if (inputStream != null) {
                inputStream.close();
            }
        } catch (IOException unused) {
        }
        E e10 = this.f37437d;
        if (e10 != null) {
            e10.close();
        }
        this.f37438e = null;
    }

    @Override // com.bumptech.glide.load.data.d
    public void cancel() {
        InterfaceC2235e interfaceC2235e = this.f37439f;
        if (interfaceC2235e != null) {
            interfaceC2235e.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public p323y2.a d() {
        return p323y2.a.REMOTE;
    }

    @Override // com.bumptech.glide.load.data.d
    public void e(com.bumptech.glide.h hVar, d.a aVar) {
        B.a aVarM = new B.a().m(this.f37435b.f());
        for (Map.Entry entry : this.f37435b.c().entrySet()) {
            aVarM.a((String) entry.getKey(), (String) entry.getValue());
        }
        B b10 = aVarM.b();
        this.f37438e = aVar;
        this.f37439f = this.f37434a.a(b10);
        this.f37439f.Y(this);
    }

    @Override // nc.InterfaceC2236f
    public void onFailure(InterfaceC2235e interfaceC2235e, IOException iOException) {
        if (Log.isLoggable("OkHttpFetcher", 3)) {
            Log.d("OkHttpFetcher", "OkHttp failed to obtain result", iOException);
        }
        this.f37438e.c(iOException);
    }

    @Override // nc.InterfaceC2236f
    public void onResponse(InterfaceC2235e interfaceC2235e, D d10) {
        this.f37437d = d10.a();
        if (!d10.isSuccessful()) {
            this.f37438e.c(new e(d10.Y(), d10.j()));
            return;
        }
        InputStream inputStreamB = c.b(this.f37437d.byteStream(), ((E) k.d(this.f37437d)).contentLength());
        this.f37436c = inputStreamB;
        this.f37438e.f(inputStreamB);
    }
}
