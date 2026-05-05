package w1;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.core.impl.k;
import androidx.camera.core.impl.s;
import androidx.camera.core.impl.t;
import androidx.camera.core.impl.v;

/* JADX INFO: compiled from: RequestOptionConfig.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements v {
    private k P;

    /* JADX INFO: compiled from: RequestOptionConfig.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f82189a = s.k0();

        public f a() {
            return new f(t.j0(this.f82189a));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <ValueT> b b(CaptureRequest.Key<ValueT> key, ValueT valuet) {
            this.f82189a.t(f.h0(key), valuet);
            return this;
        }
    }

    static k.a<Object> h0(CaptureRequest.Key<?> key) {
        return k.a.b("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }

    @Override // androidx.camera.core.impl.v
    public k m() {
        return this.P;
    }

    private f(k kVar) {
        this.P = kVar;
    }
}
