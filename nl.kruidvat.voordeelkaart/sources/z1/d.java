package z1;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: CameraDeviceSetupCompat.java */
/* JADX INFO: loaded from: classes.dex */
public interface d {

    /* JADX INFO: compiled from: CameraDeviceSetupCompat.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f91324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f91325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f91326c;

        public a(int i11, int i12, long j11) {
            this.f91324a = i11;
            this.f91325b = i12;
            this.f91326c = j11;
        }

        public int a() {
            return this.f91324a;
        }
    }

    a a(SessionConfiguration sessionConfiguration) throws CameraAccessException;
}
