package com.google.firebase.messaging;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: ImageDownload.java */
/* JADX INFO: loaded from: classes4.dex */
public class f0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final URL f19740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Future<?> f19741b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private sr.j<Bitmap> f19742c;

    private f0(URL url) {
        this.f19740a = url;
    }

    public static /* synthetic */ void e(f0 f0Var, sr.k kVar) {
        f0Var.getClass();
        try {
            kVar.c(f0Var.f());
        } catch (Exception e11) {
            kVar.b(e11);
        }
    }

    private byte[] g() throws IOException {
        URLConnection uRLConnectionOpenConnection = this.f19740a.openConnection();
        if (uRLConnectionOpenConnection.getContentLength() > 1048576) {
            throw new IOException("Content-Length exceeds max size of 1048576");
        }
        InputStream inputStream = uRLConnectionOpenConnection.getInputStream();
        try {
            byte[] bArrD = b.d(b.b(inputStream, 1048577L));
            if (inputStream != null) {
                inputStream.close();
            }
            if (Log.isLoggable("FirebaseMessaging", 2)) {
                Log.v("FirebaseMessaging", "Downloaded " + bArrD.length + " bytes from " + this.f19740a);
            }
            if (bArrD.length <= 1048576) {
                return bArrD;
            }
            throw new IOException("Image exceeds max size of 1048576");
        } catch (Throwable th2) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    public static f0 k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new f0(new URL(str));
        } catch (MalformedURLException unused) {
            Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + str);
            return null;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f19741b.cancel(true);
    }

    public Bitmap f() throws IOException {
        if (Log.isLoggable("FirebaseMessaging", 4)) {
            Log.i("FirebaseMessaging", "Starting download of: " + this.f19740a);
        }
        byte[] bArrG = g();
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrG, 0, bArrG.length);
        if (bitmapDecodeByteArray == null) {
            throw new IOException("Failed to decode image: " + this.f19740a);
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Successfully downloaded image: " + this.f19740a);
        }
        return bitmapDecodeByteArray;
    }

    public sr.j<Bitmap> s() {
        return (sr.j) kq.q.l(this.f19742c);
    }

    public void u(ExecutorService executorService) {
        final sr.k kVar = new sr.k();
        this.f19741b = executorService.submit(new Runnable() { // from class: com.google.firebase.messaging.e0
            @Override // java.lang.Runnable
            public final void run() {
                f0.e(this.f19732a, kVar);
            }
        });
        this.f19742c = kVar.a();
    }
}
