package v1;

import i1.d0;
import i1.e1;
import j1.w;
import java.util.UUID;

/* JADX INFO: compiled from: VirtualCameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends e1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f77139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f77140c;

    q(d0 d0Var) {
        super(d0Var);
        this.f77139b = "virtual-" + d0Var.f() + "-" + UUID.randomUUID().toString();
    }

    @Override // i1.e1, b1.p
    public int d() {
        return r(0);
    }

    @Override // i1.e1, i1.d0
    public String f() {
        return this.f77139b;
    }

    @Override // i1.e1, b1.p
    public int r(int i11) {
        return w.u(super.r(i11) - this.f77140c);
    }

    void s(int i11) {
        this.f77140c = i11;
    }
}
