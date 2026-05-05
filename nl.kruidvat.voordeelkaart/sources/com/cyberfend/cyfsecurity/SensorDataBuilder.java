package com.cyberfend.cyfsecurity;

import android.util.Pair;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
final class SensorDataBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final FpX f14728a = new SensorDataBuilder();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f14729b;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (SensorDataBuilder.f14729b) {
                return;
            }
            SensorDataBuilder.this.initializeKeyN();
        }
    }

    static {
        f14729b = false;
        try {
            System.loadLibrary(CircleProgressBar.h("xn~bL@NFR"));
        } catch (Exception | UnsatisfiedLinkError unused) {
            f14729b = true;
        }
    }

    SensorDataBuilder() {
    }

    static SensorDataBuilder a() {
        return f14728a;
    }

    public final void b() {
        new Thread(new a()).start();
    }

    public native synchronized String buildN(ArrayList<Pair<String, String>> arrayList);

    public native synchronized void decryptN();

    public native synchronized void encryptKeyN();

    public native synchronized void initializeKeyN();
}
