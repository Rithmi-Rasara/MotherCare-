package com.nibm.mothercare;

import android.os.Build;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class RetrofitClient {

    private static final String EMULATOR_URL =
            "http://10.0.2.2:8080/";

    // When connected via USB with "adb reverse tcp:8080 tcp:8080", use 127.0.0.1:8080
    // If testing over shared Wi-Fi router, replace with your PC Wi-Fi IP (e.g. http://10.47.127.186:8080/)
    private static String DEVICE_URL =
            "http://127.0.0.1:8080/";

    private static Retrofit retrofit;

    private RetrofitClient() {
    }

    private static boolean isEmulator() {
        return Build.FINGERPRINT.startsWith("generic")
                || Build.FINGERPRINT.startsWith("unknown")
                || Build.MODEL.contains("google_sdk")
                || Build.MODEL.contains("Emulator")
                || Build.MODEL.contains("Android SDK built for x86")
                || Build.MANUFACTURER.contains("Genymotion")
                || (Build.BRAND.startsWith("generic") && Build.DEVICE.startsWith("generic"))
                || "google_sdk".equals(Build.PRODUCT)
                || Build.PRODUCT.contains("sdk_google")
                || Build.PRODUCT.contains("sdk")
                || Build.PRODUCT.contains("sdk_x86")
                || Build.PRODUCT.contains("vbox86p")
                || Build.PRODUCT.contains("emulator")
                || Build.PRODUCT.contains("simulator")
                || Build.HARDWARE.contains("goldfish")
                || Build.HARDWARE.contains("ranchu");
    }

    public static String getBaseUrl() {
        return isEmulator() ? EMULATOR_URL : DEVICE_URL;
    }

    public static void setCustomBaseUrl(String url) {
        if (!url.endsWith("/")) {
            url += "/";
        }
        DEVICE_URL = url;
        retrofit = null;
    }

    public static Retrofit getRetrofitInstance() {
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(getBaseUrl())
                    .addConverterFactory(
                            GsonConverterFactory.create()
                    )
                    .build();
        }

        return retrofit;
    }

    public static ApiService getApiService() {
        return getRetrofitInstance()
                .create(ApiService.class);
    }
}