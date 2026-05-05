package u0;

import android.hardware.camera2.CaptureFailure;
import i1.n;

/* JADX INFO: compiled from: Camera2CameraCaptureFailure.java */
/* JADX INFO: loaded from: classes.dex */
public final class h extends i1.n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CaptureFailure f74435b;

    public h(n.a aVar, CaptureFailure captureFailure) {
        super(aVar);
        this.f74435b = captureFailure;
    }

    @Override // i1.n
    public Object a() {
        return this.f74435b;
    }
}
