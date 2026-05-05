package i1;

import androidx.camera.core.impl.CameraControlInternal;
import b1.a2;
import java.util.Collection;

/* JADX INFO: compiled from: CameraInternal.java */
/* JADX INFO: loaded from: classes.dex */
public interface e0 extends b1.i, a2.c {

    /* JADX INFO: compiled from: CameraInternal.java */
    public enum a {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);

        private final boolean mHoldsCameraSlot;

        a(boolean z11) {
            this.mHoldsCameraSlot = z11;
        }

        boolean b() {
            return this.mHoldsCameraSlot;
        }
    }

    com.google.common.util.concurrent.f<Void> a();

    @Override // b1.i
    default b1.p b() {
        return m();
    }

    v1<a> c();

    CameraControlInternal h();

    default androidx.camera.core.impl.f i() {
        return a0.a();
    }

    void k(Collection<b1.a2> collection);

    void l(Collection<b1.a2> collection);

    d0 m();

    default boolean o() {
        return b().h() == 0;
    }

    default boolean q() {
        return true;
    }

    default void d() {
    }

    default void j(boolean z11) {
    }

    default void p(androidx.camera.core.impl.f fVar) {
    }

    default void r(boolean z11) {
    }
}
