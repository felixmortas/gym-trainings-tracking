package com.reactnativecommunity.asyncstorage;

import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.AsyncTask;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.GuardedAsyncTask;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.ReactConstants;
import com.facebook.react.common.annotations.VisibleForTesting;
import com.facebook.react.module.annotations.ReactModule;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
@ReactModule(name = "RNCAsyncStorage")
public final class AsyncStorageModule extends NativeAsyncStorageModuleSpec {
    private static final int MAX_SQL_KEYS = 999;
    public static final String NAME = "RNCAsyncStorage";
    private final SerialExecutor executor;
    private ReactDatabaseSupplier mReactDatabaseSupplier;
    private boolean mShuttingDown;

    public AsyncStorageModule(ReactApplicationContext reactApplicationContext) {
        this(reactApplicationContext, AsyncTask.THREAD_POOL_EXECUTOR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ensureDatabase() {
        return !this.mShuttingDown && this.mReactDatabaseSupplier.ensureDatabase();
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void clear(final Callback callback) {
        new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.reactnativecommunity.asyncstorage.AsyncStorageModule.5
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.react.bridge.GuardedAsyncTask
            public void doInBackgroundGuarded(Void... voidArr) {
                if (!AsyncStorageModule.this.mReactDatabaseSupplier.ensureDatabase()) {
                    callback.invoke(AsyncStorageErrorUtil.getDBError(null));
                    return;
                }
                try {
                    AsyncStorageModule.this.mReactDatabaseSupplier.clear();
                    callback.invoke(new Object[0]);
                } catch (Exception e10) {
                    p298w3.a.J(ReactConstants.TAG, e10.getMessage(), e10);
                    callback.invoke(AsyncStorageErrorUtil.getError(null, e10.getMessage()));
                }
            }
        }.executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void getAllKeys(final Callback callback) {
        new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.reactnativecommunity.asyncstorage.AsyncStorageModule.6
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.facebook.react.bridge.GuardedAsyncTask
            public void doInBackgroundGuarded(Void... voidArr) {
                if (!AsyncStorageModule.this.ensureDatabase()) {
                    callback.invoke(AsyncStorageErrorUtil.getDBError(null), null);
                    return;
                }
                WritableArray writableArrayCreateArray = Arguments.createArray();
                Cursor cursorQuery = AsyncStorageModule.this.mReactDatabaseSupplier.get().query("catalystLocalStorage", new String[]{SubscriberAttributeKt.JSON_NAME_KEY}, null, null, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            do {
                                writableArrayCreateArray.pushString(cursorQuery.getString(0));
                            } while (cursorQuery.moveToNext());
                        }
                        cursorQuery.close();
                        callback.invoke(null, writableArrayCreateArray);
                    } catch (Exception e10) {
                        p298w3.a.J(ReactConstants.TAG, e10.getMessage(), e10);
                        callback.invoke(AsyncStorageErrorUtil.getError(null, e10.getMessage()), null);
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }.executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNCAsyncStorage";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        this.mShuttingDown = false;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        this.mShuttingDown = true;
        this.mReactDatabaseSupplier.closeDatabase();
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiGet(final ReadableArray readableArray, final Callback callback) {
        if (readableArray == null) {
            callback.invoke(AsyncStorageErrorUtil.getInvalidKeyError(null), null);
        } else {
            new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.reactnativecommunity.asyncstorage.AsyncStorageModule.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.facebook.react.bridge.GuardedAsyncTask
                public void doInBackgroundGuarded(Void... voidArr) {
                    if (!AsyncStorageModule.this.ensureDatabase()) {
                        callback.invoke(AsyncStorageErrorUtil.getDBError(null), null);
                        return;
                    }
                    String[] strArr = {SubscriberAttributeKt.JSON_NAME_KEY, "value"};
                    HashSet<String> hashSet = new HashSet();
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i10 = 0; i10 < readableArray.size(); i10 += AsyncStorageModule.MAX_SQL_KEYS) {
                        int iMin = Math.min(readableArray.size() - i10, AsyncStorageModule.MAX_SQL_KEYS);
                        Cursor cursorQuery = AsyncStorageModule.this.mReactDatabaseSupplier.get().query("catalystLocalStorage", strArr, AsyncLocalStorageUtil.buildKeySelection(iMin), AsyncLocalStorageUtil.buildKeySelectionArgs(readableArray, i10, iMin), null, null, null);
                        hashSet.clear();
                        try {
                            try {
                                if (cursorQuery.getCount() != readableArray.size()) {
                                    for (int i11 = i10; i11 < i10 + iMin; i11++) {
                                        hashSet.add(readableArray.getString(i11));
                                    }
                                }
                                if (cursorQuery.moveToFirst()) {
                                    do {
                                        WritableArray writableArrayCreateArray2 = Arguments.createArray();
                                        writableArrayCreateArray2.pushString(cursorQuery.getString(0));
                                        writableArrayCreateArray2.pushString(cursorQuery.getString(1));
                                        writableArrayCreateArray.pushArray(writableArrayCreateArray2);
                                        hashSet.remove(cursorQuery.getString(0));
                                    } while (cursorQuery.moveToNext());
                                }
                                cursorQuery.close();
                                for (String str : hashSet) {
                                    WritableArray writableArrayCreateArray3 = Arguments.createArray();
                                    writableArrayCreateArray3.pushString(str);
                                    writableArrayCreateArray3.pushNull();
                                    writableArrayCreateArray.pushArray(writableArrayCreateArray3);
                                }
                                hashSet.clear();
                            } catch (Exception e10) {
                                p298w3.a.J(ReactConstants.TAG, e10.getMessage(), e10);
                                callback.invoke(AsyncStorageErrorUtil.getError(null, e10.getMessage()), null);
                                cursorQuery.close();
                                return;
                            }
                        } catch (Throwable th) {
                            cursorQuery.close();
                            throw th;
                        }
                    }
                    callback.invoke(null, writableArrayCreateArray);
                }
            }.executeOnExecutor(this.executor, new Void[0]);
        }
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiMerge(final ReadableArray readableArray, final Callback callback) {
        new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.reactnativecommunity.asyncstorage.AsyncStorageModule.4
            /* JADX INFO: Access modifiers changed from: protected */
            /* JADX WARN: Code duplicated, block: B:64:0x0160  */
            /* JADX WARN: Code duplicated, block: B:65:0x016a  */
            @Override // com.facebook.react.bridge.GuardedAsyncTask
            public void doInBackgroundGuarded(Void... voidArr) {
                WritableMap error = null;
                if (!AsyncStorageModule.this.ensureDatabase()) {
                    callback.invoke(AsyncStorageErrorUtil.getDBError(null));
                    return;
                }
                try {
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.get().beginTransaction();
                        for (int i10 = 0; i10 < readableArray.size(); i10++) {
                            if (readableArray.getArray(i10).size() != 2) {
                                WritableMap invalidValueError = AsyncStorageErrorUtil.getInvalidValueError(null);
                                try {
                                    AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                                    return;
                                } catch (Exception e10) {
                                    e = e10;
                                    p298w3.a.J(ReactConstants.TAG, e.getMessage(), e);
                                    if (invalidValueError != null) {
                                        return;
                                    }
                                }
                            } else if (readableArray.getArray(i10).getString(0) == null) {
                                WritableMap invalidKeyError = AsyncStorageErrorUtil.getInvalidKeyError(null);
                                try {
                                    AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                                    return;
                                } catch (Exception e11) {
                                    e = e11;
                                    p298w3.a.J(ReactConstants.TAG, e.getMessage(), e);
                                    if (invalidKeyError != null) {
                                        return;
                                    }
                                }
                            } else if (readableArray.getArray(i10).getString(1) == null) {
                                WritableMap invalidValueError2 = AsyncStorageErrorUtil.getInvalidValueError(null);
                                try {
                                    AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                                    return;
                                } catch (Exception e12) {
                                    e = e12;
                                    p298w3.a.J(ReactConstants.TAG, e.getMessage(), e);
                                    if (invalidValueError2 != null) {
                                        return;
                                    }
                                }
                            } else if (!AsyncLocalStorageUtil.mergeImpl(AsyncStorageModule.this.mReactDatabaseSupplier.get(), readableArray.getArray(i10).getString(0), readableArray.getArray(i10).getString(1))) {
                                WritableMap dBError = AsyncStorageErrorUtil.getDBError(null);
                                try {
                                    AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                                    return;
                                } catch (Exception e13) {
                                    e = e13;
                                    p298w3.a.J(ReactConstants.TAG, e.getMessage(), e);
                                    if (dBError != null) {
                                        return;
                                    }
                                }
                            }
                            AsyncStorageErrorUtil.getError(null, e.getMessage());
                            return;
                        }
                        AsyncStorageModule.this.mReactDatabaseSupplier.get().setTransactionSuccessful();
                        try {
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                        } catch (Exception e14) {
                            p298w3.a.J(ReactConstants.TAG, e14.getMessage(), e14);
                            error = AsyncStorageErrorUtil.getError(null, e14.getMessage());
                        }
                    } catch (Throwable th) {
                        try {
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                        } catch (Exception e15) {
                            p298w3.a.J(ReactConstants.TAG, e15.getMessage(), e15);
                            AsyncStorageErrorUtil.getError(null, e15.getMessage());
                        }
                        throw th;
                    }
                } catch (Exception e16) {
                    p298w3.a.J(ReactConstants.TAG, e16.getMessage(), e16);
                    WritableMap error2 = AsyncStorageErrorUtil.getError(null, e16.getMessage());
                    try {
                        AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                    } catch (Exception e17) {
                        p298w3.a.J(ReactConstants.TAG, e17.getMessage(), e17);
                        if (error2 == null) {
                            error = AsyncStorageErrorUtil.getError(null, e17.getMessage());
                        }
                        if (error != null) {
                            callback.invoke(error);
                        } else {
                            callback.invoke(new Object[0]);
                        }
                    }
                    error = error2;
                }
                if (error != null) {
                    callback.invoke(error);
                } else {
                    callback.invoke(new Object[0]);
                }
            }
        }.executeOnExecutor(this.executor, new Void[0]);
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiRemove(final ReadableArray readableArray, final Callback callback) {
        if (readableArray.size() == 0) {
            callback.invoke(new Object[0]);
        } else {
            new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.reactnativecommunity.asyncstorage.AsyncStorageModule.3
                /* JADX INFO: Access modifiers changed from: protected */
                /* JADX WARN: Code duplicated, block: B:28:0x00bd  */
                /* JADX WARN: Code duplicated, block: B:29:0x00c7  */
                @Override // com.facebook.react.bridge.GuardedAsyncTask
                public void doInBackgroundGuarded(Void... voidArr) {
                    WritableMap error = null;
                    if (!AsyncStorageModule.this.ensureDatabase()) {
                        callback.invoke(AsyncStorageErrorUtil.getDBError(null));
                        return;
                    }
                    try {
                        try {
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().beginTransaction();
                            for (int i10 = 0; i10 < readableArray.size(); i10 += AsyncStorageModule.MAX_SQL_KEYS) {
                                int iMin = Math.min(readableArray.size() - i10, AsyncStorageModule.MAX_SQL_KEYS);
                                AsyncStorageModule.this.mReactDatabaseSupplier.get().delete("catalystLocalStorage", AsyncLocalStorageUtil.buildKeySelection(iMin), AsyncLocalStorageUtil.buildKeySelectionArgs(readableArray, i10, iMin));
                            }
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().setTransactionSuccessful();
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                            } catch (Exception e10) {
                                p298w3.a.J(ReactConstants.TAG, e10.getMessage(), e10);
                                error = AsyncStorageErrorUtil.getError(null, e10.getMessage());
                            }
                        } catch (Exception e11) {
                            p298w3.a.J(ReactConstants.TAG, e11.getMessage(), e11);
                            WritableMap error2 = AsyncStorageErrorUtil.getError(null, e11.getMessage());
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                            } catch (Exception e12) {
                                p298w3.a.J(ReactConstants.TAG, e12.getMessage(), e12);
                                if (error2 == null) {
                                    error = AsyncStorageErrorUtil.getError(null, e12.getMessage());
                                }
                                if (error != null) {
                                    callback.invoke(error);
                                } else {
                                    callback.invoke(new Object[0]);
                                }
                            }
                            error = error2;
                        }
                        if (error != null) {
                            callback.invoke(error);
                        } else {
                            callback.invoke(new Object[0]);
                        }
                    } catch (Throwable th) {
                        try {
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                        } catch (Exception e13) {
                            p298w3.a.J(ReactConstants.TAG, e13.getMessage(), e13);
                            AsyncStorageErrorUtil.getError(null, e13.getMessage());
                        }
                        throw th;
                    }
                }
            }.executeOnExecutor(this.executor, new Void[0]);
        }
    }

    @Override // com.reactnativecommunity.asyncstorage.NativeAsyncStorageModuleSpec
    @ReactMethod
    public void multiSet(final ReadableArray readableArray, final Callback callback) {
        if (readableArray.size() == 0) {
            callback.invoke(new Object[0]);
        } else {
            new GuardedAsyncTask<Void, Void>(getReactApplicationContext()) { // from class: com.reactnativecommunity.asyncstorage.AsyncStorageModule.2
                /* JADX INFO: Access modifiers changed from: protected */
                /* JADX WARN: Code duplicated, block: B:55:0x014e  */
                /* JADX WARN: Code duplicated, block: B:56:0x0158  */
                @Override // com.facebook.react.bridge.GuardedAsyncTask
                public void doInBackgroundGuarded(Void... voidArr) {
                    WritableMap error = null;
                    if (!AsyncStorageModule.this.ensureDatabase()) {
                        callback.invoke(AsyncStorageErrorUtil.getDBError(null));
                        return;
                    }
                    SQLiteStatement sQLiteStatementCompileStatement = AsyncStorageModule.this.mReactDatabaseSupplier.get().compileStatement("INSERT OR REPLACE INTO catalystLocalStorage VALUES (?, ?);");
                    try {
                        try {
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().beginTransaction();
                            for (int i10 = 0; i10 < readableArray.size(); i10++) {
                                if (readableArray.getArray(i10).size() != 2) {
                                    WritableMap invalidValueError = AsyncStorageErrorUtil.getInvalidValueError(null);
                                    try {
                                        AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                                        return;
                                    } catch (Exception e10) {
                                        e = e10;
                                        p298w3.a.J(ReactConstants.TAG, e.getMessage(), e);
                                        if (invalidValueError != null) {
                                            return;
                                        }
                                    }
                                } else if (readableArray.getArray(i10).getString(0) == null) {
                                    WritableMap invalidKeyError = AsyncStorageErrorUtil.getInvalidKeyError(null);
                                    try {
                                        AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                                        return;
                                    } catch (Exception e11) {
                                        e = e11;
                                        p298w3.a.J(ReactConstants.TAG, e.getMessage(), e);
                                        if (invalidKeyError != null) {
                                            return;
                                        }
                                    }
                                } else if (readableArray.getArray(i10).getString(1) == null) {
                                    WritableMap invalidValueError2 = AsyncStorageErrorUtil.getInvalidValueError(null);
                                    try {
                                        AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                                        return;
                                    } catch (Exception e12) {
                                        e = e12;
                                        p298w3.a.J(ReactConstants.TAG, e.getMessage(), e);
                                        if (invalidValueError2 != null) {
                                            return;
                                        }
                                    }
                                } else {
                                    sQLiteStatementCompileStatement.clearBindings();
                                    sQLiteStatementCompileStatement.bindString(1, readableArray.getArray(i10).getString(0));
                                    sQLiteStatementCompileStatement.bindString(2, readableArray.getArray(i10).getString(1));
                                    sQLiteStatementCompileStatement.execute();
                                }
                                AsyncStorageErrorUtil.getError(null, e.getMessage());
                                return;
                            }
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().setTransactionSuccessful();
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                            } catch (Exception e13) {
                                p298w3.a.J(ReactConstants.TAG, e13.getMessage(), e13);
                                error = AsyncStorageErrorUtil.getError(null, e13.getMessage());
                            }
                        } catch (Throwable th) {
                            try {
                                AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                            } catch (Exception e14) {
                                p298w3.a.J(ReactConstants.TAG, e14.getMessage(), e14);
                                AsyncStorageErrorUtil.getError(null, e14.getMessage());
                            }
                            throw th;
                        }
                    } catch (Exception e15) {
                        p298w3.a.J(ReactConstants.TAG, e15.getMessage(), e15);
                        WritableMap error2 = AsyncStorageErrorUtil.getError(null, e15.getMessage());
                        try {
                            AsyncStorageModule.this.mReactDatabaseSupplier.get().endTransaction();
                        } catch (Exception e16) {
                            p298w3.a.J(ReactConstants.TAG, e16.getMessage(), e16);
                            if (error2 == null) {
                                error = AsyncStorageErrorUtil.getError(null, e16.getMessage());
                            }
                            if (error != null) {
                                callback.invoke(error);
                            } else {
                                callback.invoke(new Object[0]);
                            }
                        }
                        error = error2;
                    }
                    if (error != null) {
                        callback.invoke(error);
                    } else {
                        callback.invoke(new Object[0]);
                    }
                }
            }.executeOnExecutor(this.executor, new Void[0]);
        }
    }

    @VisibleForTesting
    AsyncStorageModule(ReactApplicationContext reactApplicationContext, Executor executor) throws Throwable {
        super(reactApplicationContext);
        this.mShuttingDown = false;
        AsyncStorageExpoMigration.migrate(reactApplicationContext);
        this.executor = new SerialExecutor(executor);
        this.mReactDatabaseSupplier = ReactDatabaseSupplier.getInstance(reactApplicationContext);
    }
}
