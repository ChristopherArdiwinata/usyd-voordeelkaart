package u0;

import android.content.Context;
import android.util.Log;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Camera2CameraFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class z implements i1.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f74891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c1.a f74892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i1.u0 f74893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i1.t0 f74894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v0.o0 f74895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p3 f74896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f74897g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m1.k f74899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final b1.c0 f74900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p2 f74901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b1.s f74902l;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<String, y0> f74898h = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f74903m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private List<String> f74904n = new ArrayList();

    public z(Context context, i1.u0 u0Var, b1.s sVar, long j11, b1.c0 c0Var, m1.k kVar) throws InitializationException {
        this.f74891a = context;
        this.f74893c = u0Var;
        v0.o0 o0VarB = v0.o0.b(context, u0Var.c());
        this.f74895e = o0VarB;
        this.f74896f = p3.c(context);
        z0.a aVar = new z0.a(o0VarB);
        this.f74892b = aVar;
        i1.t0 t0Var = new i1.t0(aVar, 1);
        this.f74894d = t0Var;
        aVar.a(t0Var);
        this.f74897g = j11;
        this.f74899i = kVar;
        this.f74900j = c0Var;
        this.f74902l = sVar;
        try {
            List<String> listAsList = Arrays.asList(o0VarB.d());
            this.f74901k = new p2(listAsList, o0VarB, u0Var.b());
            e(listAsList);
        } catch (CameraAccessExceptionCompat e11) {
            throw new InitializationException(z2.a(e11));
        }
    }

    private List<String> g(List<String> list) throws InitializationException {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (str.equals(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2) || str.equals("1")) {
                arrayList.add(str);
            } else if (w2.a(this.f74895e, str)) {
                arrayList.add(str);
            } else {
                b1.y0.a("Camera2CameraFactory", "Camera " + str + " is filtered out because its capabilities do not contain REQUEST_AVAILABLE_CAPABILITIES_BACKWARD_COMPATIBLE.");
            }
        }
        return arrayList;
    }

    @Override // i1.c0
    public i1.e0 b(String str) throws CameraUnavailableException {
        synchronized (this.f74903m) {
            if (!this.f74904n.contains(str)) {
                throw new IllegalArgumentException("The given camera id is not on the available camera id list.");
            }
        }
        return new t0(this.f74891a, this.f74895e, str, h(str), this.f74892b, this.f74894d, this.f74893c.b(), this.f74893c.c(), this.f74896f, this.f74897g, this.f74900j);
    }

    @Override // i1.c0
    public i1.v1<List<b1.o>> c() {
        return this.f74901k;
    }

    @Override // i1.c0
    public Set<String> d() {
        LinkedHashSet linkedHashSet;
        synchronized (this.f74903m) {
            linkedHashSet = new LinkedHashSet(this.f74904n);
        }
        return linkedHashSet;
    }

    @Override // i1.g0
    public void e(List<String> list) throws InitializationException {
        try {
            List<String> listG = g(x2.b(this, this.f74902l, new ArrayList(list)));
            synchronized (this.f74903m) {
                try {
                    if (this.f74904n.equals(listG)) {
                        return;
                    }
                    b1.y0.a("Camera2CameraFactory", "Updated available camera list: " + this.f74904n + " -> " + listG);
                    this.f74904n = listG;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (InitializationException e11) {
            Log.e("Camera2CameraFactory", "Unable to get backward compatible camera ids", e11);
            throw e11;
        }
    }

    @Override // i1.c0
    public c1.a f() {
        return this.f74892b;
    }

    y0 h(String str) throws CameraUnavailableException {
        try {
            y0 y0Var = this.f74898h.get(str);
            if (y0Var != null) {
                return y0Var;
            }
            y0 y0Var2 = new y0(str, this.f74895e, this.f74899i);
            this.f74898h.put(str, y0Var2);
            return y0Var2;
        } catch (CameraAccessExceptionCompat e11) {
            throw z2.a(e11);
        }
    }

    @Override // i1.c0
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public v0.o0 a() {
        return this.f74895e;
    }

    @Override // i1.c0
    public void shutdown() {
        this.f74892b.shutdown();
        this.f74901k.g();
    }
}
