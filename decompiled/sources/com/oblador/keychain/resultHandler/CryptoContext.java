package com.oblador.keychain.resultHandler;

import java.security.Key;
import java.util.Arrays;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes2.dex */
public final class CryptoContext {
    private final String alias;
    private final Key key;
    private final CryptoOperation operation;
    private final byte[] password;
    private final byte[] username;

    public CryptoContext(String alias, Key key, byte[] password, byte[] username, CryptoOperation operation) {
        q.g(alias, "alias");
        q.g(key, "key");
        q.g(password, "password");
        q.g(username, "username");
        q.g(operation, "operation");
        this.alias = alias;
        this.key = key;
        this.password = password;
        this.username = username;
        this.operation = operation;
    }

    public static /* synthetic */ CryptoContext copy$default(CryptoContext cryptoContext, String str, Key key, byte[] bArr, byte[] bArr2, CryptoOperation cryptoOperation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cryptoContext.alias;
        }
        if ((i10 & 2) != 0) {
            key = cryptoContext.key;
        }
        if ((i10 & 4) != 0) {
            bArr = cryptoContext.password;
        }
        if ((i10 & 8) != 0) {
            bArr2 = cryptoContext.username;
        }
        if ((i10 & 16) != 0) {
            cryptoOperation = cryptoContext.operation;
        }
        CryptoOperation cryptoOperation2 = cryptoOperation;
        byte[] bArr3 = bArr;
        return cryptoContext.copy(str, key, bArr3, bArr2, cryptoOperation2);
    }

    public final String component1() {
        return this.alias;
    }

    public final Key component2() {
        return this.key;
    }

    public final byte[] component3() {
        return this.password;
    }

    public final byte[] component4() {
        return this.username;
    }

    public final CryptoOperation component5() {
        return this.operation;
    }

    public final CryptoContext copy(String alias, Key key, byte[] password, byte[] username, CryptoOperation operation) {
        q.g(alias, "alias");
        q.g(key, "key");
        q.g(password, "password");
        q.g(username, "username");
        q.g(operation, "operation");
        return new CryptoContext(alias, key, password, username, operation);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CryptoContext)) {
            return false;
        }
        CryptoContext cryptoContext = (CryptoContext) obj;
        return q.b(this.alias, cryptoContext.alias) && q.b(this.key, cryptoContext.key) && q.b(this.password, cryptoContext.password) && q.b(this.username, cryptoContext.username) && this.operation == cryptoContext.operation;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final Key getKey() {
        return this.key;
    }

    public final CryptoOperation getOperation() {
        return this.operation;
    }

    public final byte[] getPassword() {
        return this.password;
    }

    public final byte[] getUsername() {
        return this.username;
    }

    public int hashCode() {
        return (((((((this.alias.hashCode() * 31) + this.key.hashCode()) * 31) + Arrays.hashCode(this.password)) * 31) + Arrays.hashCode(this.username)) * 31) + this.operation.hashCode();
    }

    public String toString() {
        return "CryptoContext(alias=" + this.alias + ", key=" + this.key + ", password=" + Arrays.toString(this.password) + ", username=" + Arrays.toString(this.username) + ", operation=" + this.operation + ")";
    }
}
