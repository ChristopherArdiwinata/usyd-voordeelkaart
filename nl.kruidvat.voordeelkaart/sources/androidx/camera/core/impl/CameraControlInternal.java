package androidx.camera.core.impl;

import androidx.camera.core.impl.w;
import b1.p0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface CameraControlInternal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final CameraControlInternal f3875a = new b();

    public static final class CameraControlException extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i1.n f3876a;

        public CameraControlException(i1.n nVar) {
            this.f3876a = nVar;
        }
    }

    class a implements h1.l {
        a() {
        }

        @Override // h1.l
        public com.google.common.util.concurrent.f<Void> a() {
            return l1.n.p(null);
        }

        @Override // h1.l
        public com.google.common.util.concurrent.f<Void> b() {
            return l1.n.p(null);
        }
    }

    public interface c {
        void a();

        void b(List<i> list);
    }

    void a();

    void b(w.b bVar);

    com.google.common.util.concurrent.f<List<Void>> c(List<i> list, int i11, int i12);

    void d(int i11);

    k e();

    void f(k kVar);

    default com.google.common.util.concurrent.f<h1.l> g(int i11, int i12) {
        return l1.n.p(new a());
    }

    void h();

    class b implements CameraControlInternal {
        b() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public com.google.common.util.concurrent.f<List<Void>> c(List<i> list, int i11, int i12) {
            return l1.n.p(Collections.EMPTY_LIST);
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public k e() {
            return null;
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void a() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void h() {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void b(w.b bVar) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void d(int i11) {
        }

        @Override // androidx.camera.core.impl.CameraControlInternal
        public void f(k kVar) {
        }
    }

    default void i(p0.j jVar) {
    }
}
