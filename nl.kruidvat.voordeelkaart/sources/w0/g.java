package w0;

import android.hardware.camera2.params.DynamicRangeProfiles;
import b1.f0;
import java.util.Collections;
import java.util.Set;
import w0.e;

/* JADX INFO: compiled from: DynamicRangesCompatBaseImpl.java */
/* JADX INFO: loaded from: classes.dex */
class g implements e.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final e f82139a = new e(new g());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Set<f0> f82140b = Collections.singleton(f0.f9409d);

    g() {
    }

    @Override // w0.e.a
    public DynamicRangeProfiles a() {
        return null;
    }

    @Override // w0.e.a
    public Set<f0> b() {
        return f82140b;
    }

    @Override // w0.e.a
    public Set<f0> c(f0 f0Var) {
        n7.g.b(f0.f9409d.equals(f0Var), "DynamicRange is not supported: " + f0Var);
        return f82140b;
    }
}
