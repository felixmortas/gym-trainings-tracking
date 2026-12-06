package com.airbnb.lottie.parser.moshi;

import Cc.C0714e;
import Cc.C0717h;
import Cc.InterfaceC0715f;
import Cc.InterfaceC0716g;
import Cc.K;
import com.oblador.keychain.cipherStorage.CipherStorageKeystoreAesGcm;
import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class JsonReader implements Closeable {
    private static final String[] REPLACEMENT_CHARS = new String[CipherStorageKeystoreAesGcm.IV.TAG_LENGTH];
    boolean failOnUnknown;
    boolean lenient;
    int stackSize;
    int[] scopes = new int[32];
    String[] pathNames = new String[32];
    int[] pathIndices = new int[32];

    public static final class Options {
        final K doubleQuoteSuffix;
        final String[] strings;

        private Options(String[] strArr, K k10) {
            this.strings = strArr;
            this.doubleQuoteSuffix = k10;
        }

        public static Options of(String... strArr) {
            try {
                C0717h[] c0717hArr = new C0717h[strArr.length];
                C0714e c0714e = new C0714e();
                for (int i10 = 0; i10 < strArr.length; i10++) {
                    JsonReader.string(c0714e, strArr[i10]);
                    c0714e.readByte();
                    c0717hArr[i10] = c0714e.U0();
                }
                return new Options((String[]) strArr.clone(), K.l(c0717hArr));
            } catch (IOException e10) {
                throw new AssertionError(e10);
            }
        }
    }

    public enum Token {
        BEGIN_ARRAY,
        END_ARRAY,
        BEGIN_OBJECT,
        END_OBJECT,
        NAME,
        STRING,
        NUMBER,
        BOOLEAN,
        NULL,
        END_DOCUMENT
    }

    static {
        for (int i10 = 0; i10 <= 31; i10++) {
            REPLACEMENT_CHARS[i10] = String.format("\\u%04x", Integer.valueOf(i10));
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    JsonReader() {
    }

    public static JsonReader of(InterfaceC0716g interfaceC0716g) {
        return new JsonUtf8Reader(interfaceC0716g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void string(InterfaceC0715f interfaceC0715f, String str) {
        String str2;
        String[] strArr = REPLACEMENT_CHARS;
        interfaceC0715f.G0(34);
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < 128) {
                str2 = strArr[cCharAt];
                if (str2 != null) {
                    if (i10 < i11) {
                        interfaceC0715f.S(str, i10, i11);
                    }
                    interfaceC0715f.N(str2);
                    i10 = i11 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i10 < i11) {
                    interfaceC0715f.S(str, i10, i11);
                }
                interfaceC0715f.N(str2);
                i10 = i11 + 1;
            }
        }
        if (i10 < length) {
            interfaceC0715f.S(str, i10, length);
        }
        interfaceC0715f.G0(34);
    }

    public abstract void beginArray();

    public abstract void beginObject();

    public abstract void endArray();

    public abstract void endObject();

    public final String getPath() {
        return JsonScope.getPath(this.stackSize, this.scopes, this.pathNames, this.pathIndices);
    }

    public abstract boolean hasNext();

    public abstract boolean nextBoolean();

    public abstract double nextDouble();

    public abstract int nextInt();

    public abstract String nextName();

    public abstract String nextString();

    public abstract Token peek();

    final void pushScope(int i10) {
        int i11 = this.stackSize;
        int[] iArr = this.scopes;
        if (i11 == iArr.length) {
            if (i11 == 256) {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
            this.scopes = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.pathNames;
            this.pathNames = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
            int[] iArr2 = this.pathIndices;
            this.pathIndices = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.scopes;
        int i12 = this.stackSize;
        this.stackSize = i12 + 1;
        iArr3[i12] = i10;
    }

    public abstract int selectName(Options options);

    public abstract void skipName();

    public abstract void skipValue();

    final JsonEncodingException syntaxError(String str) throws JsonEncodingException {
        throw new JsonEncodingException(str + " at path " + getPath());
    }
}
