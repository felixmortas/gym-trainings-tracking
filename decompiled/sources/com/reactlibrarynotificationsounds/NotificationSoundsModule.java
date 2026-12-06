package com.reactlibrarynotificationsounds;

import android.database.Cursor;
import android.media.MediaPlayer;
import android.media.RingtoneManager;
import android.net.Uri;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationSoundsModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;
    private MediaPlayer thePlayer;

    public NotificationSoundsModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NotificationSounds";
    }

    @ReactMethod
    public void getNotifications(String str, Promise promise) {
        Integer num;
        RingtoneManager ringtoneManager = new RingtoneManager(this.reactContext);
        if (str.equals("alarm")) {
            num = 4;
        } else if (str.equals("ringtone")) {
            num = 1;
        } else {
            num = str.equals("notification") ? 2 : 7;
        }
        ringtoneManager.setType(num.intValue());
        Cursor cursor = ringtoneManager.getCursor();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        while (cursor.moveToNext()) {
            String string = cursor.getString(1);
            String string2 = cursor.getString(2);
            String string3 = cursor.getString(0);
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("title", string);
            writableMapCreateMap.putString("url", string2 + "/" + string3);
            writableMapCreateMap.putString("soundID", string3);
            writableArrayCreateArray.pushMap(writableMapCreateMap);
            Log.d("getNotifications: ", string2 + string3);
        }
        promise.resolve(writableArrayCreateArray);
    }

    @ReactMethod
    public void playSample(String str) {
        Uri defaultUri;
        if (str != null) {
            try {
                defaultUri = str.length() == 0 ? RingtoneManager.getDefaultUri(2) : Uri.parse(str);
            } catch (Exception e10) {
                e10.printStackTrace();
                return;
            }
        }
        MediaPlayer mediaPlayer = this.thePlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.reactContext, defaultUri);
        this.thePlayer = mediaPlayerCreate;
        mediaPlayerCreate.start();
    }

    @ReactMethod
    public void stopSample() {
        try {
            MediaPlayer mediaPlayer = this.thePlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }
}
