package t6;

import java.util.ArrayList;
import java.util.Collections;
import t6.g;
import w6.j;

/* JADX INFO: compiled from: HelperReference.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends a implements u6.e {

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    protected final g f71252m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    final g.d f71253n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    protected ArrayList<Object> f71254o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private j f71255p0;

    public e(g gVar, g.d dVar) {
        super(gVar);
        this.f71254o0 = new ArrayList<>();
        this.f71252m0 = gVar;
        this.f71253n0 = dVar;
    }

    @Override // t6.a, t6.f
    public w6.e a() {
        return u0();
    }

    public e s0(Object... objArr) {
        Collections.addAll(this.f71254o0, objArr);
        return this;
    }

    public void t0() {
        super.apply();
    }

    public j u0() {
        return this.f71255p0;
    }

    public g.d v0() {
        return this.f71253n0;
    }

    @Override // t6.a, t6.f
    public void apply() {
    }
}
