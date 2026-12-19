package com.ducthang.rootaim;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class AimService extends Service {
    static {
        System.loadLibrary("rootaim");
    }

    public static native void nativeStart();
    public static native void nativeStop();
    public static native void nativeSetAim(boolean e);
    public static native void nativeSetEsp(boolean e);
    public static native void nativeSetNheTam(boolean e);
    public static native void nativeSetBoneMode(int b);
    public static native void nativeSetFov(int f);
    public static native void nativeSetSmooth(float s);
    public static native int nativeGetEspCount();
    public static native float[] nativeGetEspData();
    public static native float[] nativeGetCamPos();
    public static native int nativeGetPid();

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null) {
            String action = intent.getAction();
            if ("STOP".equals(action)) {
                nativeStop();
                stopSelf();
                return START_NOT_STICKY;
            }
            if ("AIM_ON".equals(action)) nativeSetAim(true);
            if ("AIM_OFF".equals(action)) nativeSetAim(false);
            if ("ESP_ON".equals(action)) nativeSetEsp(true);
            if ("ESP_OFF".equals(action)) nativeSetEsp(false);
            if ("NHETAM_ON".equals(action)) nativeSetNheTam(true);
            if ("NHETAM_OFF".equals(action)) nativeSetNheTam(false);
            if ("BONE_HEAD".equals(action)) nativeSetBoneMode(0);
            if ("BONE_NECK".equals(action)) nativeSetBoneMode(1);
        }
        nativeStart();
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        nativeStop();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
