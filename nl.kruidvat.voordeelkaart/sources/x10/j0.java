package x10;

import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: VerticalOriginTable.java */
/* JADX INFO: loaded from: classes5.dex */
public class j0 extends e0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f85203g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f85204h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Map<Integer, Integer> f85205i;

    j0(g0 g0Var) {
        super(g0Var);
    }

    @Override // x10.e0
    void e(g0 g0Var, c0 c0Var) throws IOException {
        this.f85203g = c0Var.k();
        this.f85204h = c0Var.A();
        int iD0 = c0Var.d0();
        this.f85205i = new ConcurrentHashMap(iD0);
        for (int i11 = 0; i11 < iD0; i11++) {
            this.f85205i.put(Integer.valueOf(c0Var.d0()), Integer.valueOf(c0Var.A()));
        }
        this.f85114e = true;
    }
}
