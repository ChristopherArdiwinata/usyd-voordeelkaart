package com.modiface.mfecommon.camera;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
interface d {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        SurfaceTexture f20637a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20638b;
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        MFEAndroidCameraParameters f20639a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SurfaceTexture.OnFrameAvailableListener f20640b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        MFEAndroidCameraParametersCallback f20641c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f20642d;
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f20643a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f20644b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Throwable f20645c;
    }

    /* JADX INFO: renamed from: com.modiface.mfecommon.camera.d$d, reason: collision with other inner class name */
    public interface InterfaceC0280d {
        void a(Bitmap bitmap, @NonNull com.modiface.mfecommon.camera.b bVar);

        void a(@NonNull Camera.Parameters parameters);
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f20646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Throwable f20647b;
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f20649b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f20650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NonNull
        Matrix f20651d = new Matrix();

        boolean a() {
            return this.f20648a != 0 && this.f20649b > 0 && this.f20650c > 0;
        }
    }

    @NonNull
    c a(@NonNull b bVar);

    @NonNull
    e a(boolean z11, @NonNull InterfaceC0280d interfaceC0280d);

    void a();

    void a(@NonNull Context context);

    boolean b();

    void c();

    f d();

    a e();

    void f();
}
