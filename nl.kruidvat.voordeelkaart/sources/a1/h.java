package a1;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import b1.p;
import i1.d0;
import i1.h2;
import java.util.List;
import u0.m2;
import u0.y0;

/* JADX INFO: compiled from: Camera2CameraInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y0 f485a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m2 f486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Pair<CameraCharacteristics.Key, Object>> f487c;

    public h(y0 y0Var) {
        this.f485a = y0Var;
    }

    public static h a(p pVar) {
        h2 h2VarU;
        if (pVar instanceof m2) {
            return ((m2) pVar).s();
        }
        d0 implementation = ((d0) pVar).getImplementation();
        n7.g.b(implementation instanceof y0, "CameraInfo doesn't contain Camera2 implementation.");
        h hVarS = ((y0) implementation).s();
        return (!(pVar instanceof i1.d) || (h2VarU = ((i1.d) pVar).u()) == null) ? hVarS : new h(hVarS.f485a, h2VarU.h());
    }

    public String b() {
        return this.f485a.f();
    }

    private h(y0 y0Var, List<Pair<CameraCharacteristics.Key, Object>> list) {
        this.f485a = y0Var;
        this.f487c = list;
    }
}
