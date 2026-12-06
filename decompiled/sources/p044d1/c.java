package p044d1;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteArrayOutputStream f27428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataOutputStream f27429b;

    public c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f27428a = byteArrayOutputStream;
        this.f27429b = new DataOutputStream(byteArrayOutputStream);
    }

    private static void b(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    public byte[] a(a aVar) {
        this.f27428a.reset();
        try {
            b(this.f27429b, aVar.f27422a);
            String str = aVar.f27423b;
            if (str == null) {
                str = "";
            }
            b(this.f27429b, str);
            this.f27429b.writeLong(aVar.f27424c);
            this.f27429b.writeLong(aVar.f27425d);
            this.f27429b.write(aVar.f27426e);
            this.f27429b.flush();
            return this.f27428a.toByteArray();
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }
}
