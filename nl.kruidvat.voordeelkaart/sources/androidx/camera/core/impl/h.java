package androidx.camera.core.impl;

import androidx.camera.core.impl.CameraValidator;
import b1.i1;
import b1.y0;
import i1.f2;
import i1.q2;

/* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements f2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i1 f3960d;

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    class a implements i1 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f3961d;

        a(long j11) {
            this.f3961d = j11;
        }

        @Override // b1.i1
        public i1.c a(i1.b bVar) {
            return bVar.a() == 1 ? i1.c.f9444d : i1.c.f9445e;
        }

        @Override // b1.i1
        public long b() {
            return this.f3961d;
        }
    }

    /* JADX INFO: compiled from: CameraProviderInitRetryPolicy.java */
    public static final class b implements f2 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final i1 f3963d;

        public b(long j11) {
            this.f3963d = new h(j11);
        }

        @Override // b1.i1
        public i1.c a(i1.b bVar) {
            if (this.f3963d.a(bVar).d()) {
                return i1.c.f9445e;
            }
            Throwable thB = bVar.b();
            if (thB instanceof CameraValidator.CameraIdListIncorrectException) {
                y0.c("CameraX", "The device might underreport the amount of the cameras. Finish the initialize task since we are already reaching the maximum number of retries.");
                if (((CameraValidator.CameraIdListIncorrectException) thB).a() > 0) {
                    return i1.c.f9447g;
                }
            }
            return i1.c.f9444d;
        }

        @Override // b1.i1
        public long b() {
            return this.f3963d.b();
        }

        @Override // i1.f2
        public i1 d(long j11) {
            return new b(j11);
        }
    }

    public h(long j11) {
        this.f3960d = new q2(j11, new a(j11));
    }

    @Override // b1.i1
    public i1.c a(i1.b bVar) {
        return this.f3960d.a(bVar);
    }

    @Override // b1.i1
    public long b() {
        return this.f3960d.b();
    }

    @Override // i1.f2
    public i1 d(long j11) {
        return new h(j11);
    }
}
