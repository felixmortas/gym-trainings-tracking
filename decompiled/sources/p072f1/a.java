package p072f1;

import K6.d;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p016b1.b;
import p016b1.c;
import p152l0.A;

/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f27827c = Pattern.compile("(.+?)='(.*?)';", 32);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharsetDecoder f27828a = d.f4284c.newDecoder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharsetDecoder f27829b = d.f4283b.newDecoder();

    private String c(ByteBuffer byteBuffer) {
        try {
            String string = this.f27828a.decode(byteBuffer).toString();
            this.f27828a.reset();
            byteBuffer.rewind();
            return string;
        } catch (CharacterCodingException unused) {
            this.f27828a.reset();
            byteBuffer.rewind();
            try {
                return this.f27829b.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                return null;
            } finally {
                this.f27829b.reset();
                byteBuffer.rewind();
            }
        } catch (Throwable th) {
            this.f27828a.reset();
            byteBuffer.rewind();
            throw th;
        }
    }

    @Override // p016b1.c
    protected A b(b bVar, ByteBuffer byteBuffer) {
        String strC = c(byteBuffer);
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (strC == null) {
            return new A(new c(bArr, null, null));
        }
        Matcher matcher = f27827c.matcher(strC);
        String str2 = null;
        for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup != null) {
                String strE = K6.b.e(strGroup);
                strE.getClass();
                if (strE.equals("streamurl")) {
                    str2 = strGroup2;
                } else if (strE.equals("streamtitle")) {
                    str = strGroup2;
                }
            }
        }
        return new A(new c(bArr, str, str2));
    }
}
