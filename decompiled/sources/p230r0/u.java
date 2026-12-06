package p230r0;

import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class u extends s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f35000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f35002f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f35003g;

    public u(int i10, String str, IOException iOException, Map map, k kVar, byte[] bArr) {
        super("Response code: " + i10, iOException, kVar, 2004, 1);
        this.f35000d = i10;
        this.f35001e = str;
        this.f35002f = map;
        this.f35003g = bArr;
    }
}
