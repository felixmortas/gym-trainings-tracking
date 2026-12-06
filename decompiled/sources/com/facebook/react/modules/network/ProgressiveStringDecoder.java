package com.facebook.react.modules.network;

import com.facebook.react.common.ReactConstants;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: loaded from: classes.dex */
class ProgressiveStringDecoder {
    private static final String EMPTY_STRING = "";
    private final CharsetDecoder mDecoder;
    private byte[] remainder = null;

    public ProgressiveStringDecoder(Charset charset) {
        this.mDecoder = charset.newDecoder();
    }

    public String decodeNext(byte[] bArr, int i10) {
        byte[] bArr2 = this.remainder;
        if (bArr2 != null) {
            byte[] bArr3 = new byte[bArr2.length + i10];
            System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
            System.arraycopy(bArr, 0, bArr3, this.remainder.length, i10);
            i10 += this.remainder.length;
            bArr = bArr3;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, 0, i10);
        boolean z10 = false;
        int i11 = 0;
        CharBuffer charBufferDecode = null;
        while (!z10 && i11 < 4) {
            try {
                charBufferDecode = this.mDecoder.decode(byteBufferWrap);
                z10 = true;
            } catch (CharacterCodingException unused) {
                i11++;
                byteBufferWrap = ByteBuffer.wrap(bArr, 0, i10 - i11);
            }
        }
        if (!z10 || i11 <= 0) {
            this.remainder = null;
        } else {
            byte[] bArr4 = new byte[i11];
            this.remainder = bArr4;
            System.arraycopy(bArr, i10 - i11, bArr4, 0, i11);
        }
        if (z10) {
            return new String(charBufferDecode.array(), 0, charBufferDecode.length());
        }
        p298w3.a.I(ReactConstants.TAG, "failed to decode string from byte array");
        return "";
    }
}
