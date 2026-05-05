package u0;

import android.content.Context;
import android.media.CamcorderProfile;
import android.os.Build;
import android.util.Size;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.impl.CameraUpdateException;
import i1.SurfaceConfig;
import i1.SurfaceStreamSpecQueryResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class k2 implements i1.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f74508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, y4> f74509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f74510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v0.o0 f74511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Context f74512e;

    /* JADX INFO: compiled from: Camera2DeviceSurfaceManager.java */
    class a implements g {
        a() {
        }

        @Override // u0.g
        public CamcorderProfile a(int i11, int i12) {
            return CamcorderProfile.get(i11, i12);
        }

        @Override // u0.g
        public boolean b(int i11, int i12) {
            return CamcorderProfile.hasProfile(i11, i12);
        }
    }

    public k2(Context context, Object obj, Set<String> set) throws CameraUnavailableException {
        this(context, new a(), obj, set);
    }

    private y4 i(String str) throws CameraUnavailableException {
        e1.a qVar = e1.a.f24626b;
        if (Build.VERSION.SDK_INT >= 35) {
            qVar = new t0.q(this.f74512e, str, this.f74511d);
        }
        return new y4(this.f74512e, str, this.f74511d, this.f74510c, qVar);
    }

    @Override // i1.b0
    public SurfaceConfig b(int i11, String str, int i12, Size size, i1.k2 k2Var) {
        y4 y4Var = this.f74509b.get(str);
        n7.g.b(y4Var != null, "No such camera id in supported combination list: " + str);
        return y4Var.a0(i11, i12, size, k2Var);
    }

    @Override // i1.i1
    public void f(List<String> list) throws CameraUpdateException {
        HashSet<String> hashSet;
        HashMap map = new HashMap();
        synchronized (this.f74508a) {
            hashSet = new HashSet(list);
            hashSet.removeAll(this.f74509b.keySet());
        }
        try {
            for (String str : hashSet) {
                map.put(str, i(str));
            }
            synchronized (this.f74508a) {
                try {
                    HashMap map2 = new HashMap();
                    for (String str2 : list) {
                        if (this.f74509b.containsKey(str2)) {
                            map2.put(str2, this.f74509b.get(str2));
                        } else {
                            map2.put(str2, (y4) map.get(str2));
                        }
                    }
                    this.f74509b.clear();
                    this.f74509b.putAll(map2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (CameraUnavailableException | RuntimeException e11) {
            throw new CameraUpdateException("Failed to create SupportedSurfaceCombination", e11);
        }
    }

    @Override // i1.b0
    public SurfaceStreamSpecQueryResult g(int i11, String str, List<androidx.camera.core.impl.a> list, Map<androidx.camera.core.impl.d0<?>, List<Size>> map, boolean z11, boolean z12, boolean z13, boolean z14) {
        n7.g.b(!map.isEmpty(), "No new use cases to be bound.");
        y4 y4Var = this.f74509b.get(str);
        n7.g.b(y4Var != null, "No such camera id in supported combination list: " + str);
        return y4Var.K(i11, list, map, z11, z12, z13, z14);
    }

    k2(Context context, g gVar, Object obj, Set<String> set) throws CameraUnavailableException {
        this.f74508a = new Object();
        this.f74509b = new HashMap();
        n7.g.g(gVar);
        this.f74510c = gVar;
        this.f74512e = context;
        if (obj instanceof v0.o0) {
            this.f74511d = (v0.o0) obj;
        } else {
            this.f74511d = v0.o0.a(context);
        }
        try {
            f(new ArrayList(set));
        } catch (CameraUpdateException e11) {
            if (!(e11.getCause() instanceof CameraUnavailableException)) {
                throw new CameraUnavailableException(3, e11);
            }
            throw ((CameraUnavailableException) e11.getCause());
        }
    }
}
