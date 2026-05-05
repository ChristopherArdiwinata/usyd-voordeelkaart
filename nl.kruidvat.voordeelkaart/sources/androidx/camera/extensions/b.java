package androidx.camera.extensions;

import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import b1.r;
import w1.g;

/* JADX INFO: compiled from: ExtensionsInfo.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g f4140e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f4141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f4142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c f4143c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w1.b f4144d;

    /* JADX INFO: compiled from: ExtensionsInfo.java */
    class a implements g {
        a() {
        }
    }

    b(r rVar, Context context) {
        this.f4141a = rVar;
        if (Build.VERSION.SDK_INT >= 31) {
            this.f4144d = new w1.b((CameraManager) context.getSystemService(CameraManager.class));
        } else {
            this.f4144d = null;
        }
        this.f4142b = w1.c.a(rVar.a());
        this.f4143c = new c() { // from class: androidx.camera.extensions.a
        };
    }
}
