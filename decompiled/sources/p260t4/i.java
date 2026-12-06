package p260t4;

import com.facebook.react.views.text.internal.span.SetSpanOperation;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.q;
import p293vb.E;
import p306wb.AbstractC2392i;
import p306wb.I;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f35937a = new i();

    private i() {
    }

    private final boolean a(byte[] bArr, String str) {
        if (bArr.length != str.length()) {
            return false;
        }
        Iterable iterableD = AbstractC2392i.D(bArr);
        if ((iterableD instanceof Collection) && ((Collection) iterableD).isEmpty()) {
            return true;
        }
        Iterator it = iterableD.iterator();
        while (it.hasNext()) {
            int iB = ((I) it).b();
            if (((byte) str.charAt(iB)) != bArr[iB]) {
                return false;
            }
        }
        return true;
    }

    public static final int b(InputStream stream) {
        q.g(stream, "stream");
        i iVar = f35937a;
        return (iVar.e(stream) << 8) | iVar.e(stream);
    }

    private final String c(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder();
        for (byte b10 : bArr) {
            sb2.append((char) (E.b(b10) & 65535));
        }
        String string = sb2.toString();
        q.f(string, "toString(...)");
        return string;
    }

    private final int d(InputStream inputStream) {
        int iE = e(inputStream);
        int iE2 = e(inputStream);
        return (e(inputStream) << 24) | (e(inputStream) << 16) | (iE2 << 8) | iE;
    }

    private final int e(InputStream inputStream) {
        return inputStream.read() & SetSpanOperation.SPAN_MAX_PRIORITY;
    }

    public static final p293vb.q f(InputStream stream) {
        q.g(stream, "stream");
        byte[] bArr = new byte[4];
        try {
            try {
                try {
                    stream.read(bArr);
                    i iVar = f35937a;
                    if (!iVar.a(bArr, "RIFF")) {
                        try {
                            stream.close();
                            return null;
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            return null;
                        }
                    }
                    iVar.d(stream);
                    stream.read(bArr);
                    if (!iVar.a(bArr, "WEBP")) {
                        try {
                            stream.close();
                            return null;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                            return null;
                        }
                    }
                    stream.read(bArr);
                    String strC = iVar.c(bArr);
                    int iHashCode = strC.hashCode();
                    if (iHashCode != 2640674) {
                        if (iHashCode != 2640718) {
                            if (iHashCode == 2640730 && strC.equals("VP8X")) {
                                p293vb.q qVarI = iVar.i(stream);
                                try {
                                    stream.close();
                                    return qVarI;
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                    return qVarI;
                                }
                            }
                        } else if (strC.equals("VP8L")) {
                            p293vb.q qVarH = iVar.h(stream);
                            try {
                                stream.close();
                                return qVarH;
                            } catch (IOException e13) {
                                e13.printStackTrace();
                                return qVarH;
                            }
                        }
                    } else if (strC.equals("VP8 ")) {
                        p293vb.q qVarG = iVar.g(stream);
                        try {
                            stream.close();
                            return qVarG;
                        } catch (IOException e14) {
                            e14.printStackTrace();
                            return qVarG;
                        }
                    }
                    stream.close();
                    return null;
                } catch (IOException e15) {
                    e15.printStackTrace();
                    stream.close();
                }
            } catch (Throwable th) {
                try {
                    stream.close();
                } catch (IOException e16) {
                    e16.printStackTrace();
                }
                throw th;
            }
        } catch (IOException e17) {
            e17.printStackTrace();
        }
    }

    private final p293vb.q g(InputStream inputStream) throws IOException {
        inputStream.skip(7L);
        int iE = e(inputStream);
        int iE2 = e(inputStream);
        int iE3 = e(inputStream);
        if (iE == 157 && iE2 == 1 && iE3 == 42) {
            return new p293vb.q(Integer.valueOf(b(inputStream)), Integer.valueOf(b(inputStream)));
        }
        return null;
    }

    private final p293vb.q h(InputStream inputStream) throws IOException {
        d(inputStream);
        if (e(inputStream) != 47) {
            return null;
        }
        int i10 = inputStream.read() & SetSpanOperation.SPAN_MAX_PRIORITY;
        int i11 = inputStream.read();
        return new p293vb.q(Integer.valueOf((i10 | ((i11 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & SetSpanOperation.SPAN_MAX_PRIORITY) << 2) | ((i11 & 192) >> 6)) + 1));
    }

    private final p293vb.q i(InputStream inputStream) throws IOException {
        inputStream.skip(8L);
        return new p293vb.q(Integer.valueOf(j(inputStream) + 1), Integer.valueOf(j(inputStream) + 1));
    }

    private final int j(InputStream inputStream) {
        return (e(inputStream) << 16) | (e(inputStream) << 8) | e(inputStream);
    }
}
