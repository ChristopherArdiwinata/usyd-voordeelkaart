package i1;

import android.hardware.camera2.CaptureResult;
import j1.h;

/* JADX INFO: compiled from: CameraCaptureResult.java */
/* JADX INFO: loaded from: classes.dex */
public interface v {

    /* JADX INFO: compiled from: CameraCaptureResult.java */
    public static final class a implements v {
        public static v l() {
            return new a();
        }

        @Override // i1.v
        public u a() {
            return u.UNKNOWN;
        }

        @Override // i1.v
        public p2 c() {
            return p2.b();
        }

        @Override // i1.v
        public long d() {
            return -1L;
        }

        @Override // i1.v
        public s e() {
            return s.UNKNOWN;
        }

        @Override // i1.v
        public CaptureResult f() {
            return null;
        }

        @Override // i1.v
        public o g() {
            return o.UNKNOWN;
        }

        @Override // i1.v
        public r h() {
            return r.UNKNOWN;
        }

        @Override // i1.v
        public t i() {
            return t.UNKNOWN;
        }

        @Override // i1.v
        public q j() {
            return q.UNKNOWN;
        }

        @Override // i1.v
        public p k() {
            return p.UNKNOWN;
        }
    }

    u a();

    default void b(h.b bVar) {
        bVar.g(a());
    }

    p2 c();

    long d();

    s e();

    default CaptureResult f() {
        return null;
    }

    o g();

    r h();

    t i();

    q j();

    p k();
}
