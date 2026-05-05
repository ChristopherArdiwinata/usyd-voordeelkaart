package a1;

import a1.l;
import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.r;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v;
import b1.g0;

/* JADX INFO: compiled from: CaptureRequestOptions.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements v {
    private final androidx.camera.core.impl.k P;

    /* JADX INFO: compiled from: CaptureRequestOptions.java */
    public static final class a implements g0<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s f491a = s.k0();

        public static /* synthetic */ boolean c(a aVar, androidx.camera.core.impl.k kVar, k.a aVar2) {
            aVar.a().q(aVar2, kVar.h(aVar2), kVar.a(aVar2));
            return true;
        }

        public static a e(final androidx.camera.core.impl.k kVar) {
            final a aVar = new a();
            kVar.c("camera2.captureRequest.option.", new k.b() { // from class: a1.k
                @Override // androidx.camera.core.impl.k.b
                public final boolean a(k.a aVar2) {
                    return l.a.c(this.f489a, kVar, aVar2);
                }
            });
            return aVar;
        }

        @Override // b1.g0
        public r a() {
            return this.f491a;
        }

        public l d() {
            return new l(t.j0(this.f491a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> a f(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f491a.t(t0.a.h0(key), valuet);
            return this;
        }
    }

    public l(androidx.camera.core.impl.k kVar) {
        this.P = kVar;
    }

    @Override // androidx.camera.core.impl.v
    public androidx.camera.core.impl.k m() {
        return this.P;
    }
}
