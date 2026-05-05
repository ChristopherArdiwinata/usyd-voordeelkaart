package v0;

import android.hardware.camera2.params.StreamConfigurationMap;
import android.util.Range;
import android.util.Size;
import b1.y0;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f77072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y0.n f77073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<Integer, Size[]> f77074c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<Integer, Size[]> f77075d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<Class<?>, Size[]> f77076e = new HashMap();

    /* JADX INFO: compiled from: StreamConfigurationMapCompat.java */
    interface a {
        StreamConfigurationMap a();

        long b(int i11, Size size);

        Size[] c(int i11);

        int[] d();

        Size[] e();

        Range<Integer>[] f(Size size) throws IllegalArgumentException;

        Size[] g(int i11);
    }

    private t0(StreamConfigurationMap streamConfigurationMap, y0.n nVar) {
        this.f77072a = new u0(streamConfigurationMap);
        this.f77073b = nVar;
    }

    static t0 h(StreamConfigurationMap streamConfigurationMap, y0.n nVar) {
        return new t0(streamConfigurationMap, nVar);
    }

    public Size[] a(int i11) {
        if (this.f77075d.containsKey(Integer.valueOf(i11))) {
            if (this.f77075d.get(Integer.valueOf(i11)) == null) {
                return null;
            }
            return (Size[]) this.f77075d.get(Integer.valueOf(i11)).clone();
        }
        Size[] sizeArrG = this.f77072a.g(i11);
        if (sizeArrG != null && sizeArrG.length > 0) {
            sizeArrG = this.f77073b.b(sizeArrG, i11);
        }
        this.f77075d.put(Integer.valueOf(i11), sizeArrG);
        if (sizeArrG != null) {
            return (Size[]) sizeArrG.clone();
        }
        return null;
    }

    public Range<Integer>[] b(Size size) throws IllegalArgumentException {
        return this.f77072a.f(size);
    }

    public Size[] c() {
        return this.f77072a.e();
    }

    public int[] d() {
        int[] iArrD = this.f77072a.d();
        if (iArrD == null) {
            return null;
        }
        return (int[]) iArrD.clone();
    }

    public long e(int i11, Size size) {
        try {
            return this.f77072a.b(i11, size);
        } catch (RuntimeException e11) {
            y0.m("StreamConfigurationMapCompat", "Failed to get min frame duration for format = " + i11 + " and size = " + size, e11);
            return 0L;
        }
    }

    public Size[] f(int i11) {
        Size[] sizeArrC = null;
        if (this.f77074c.containsKey(Integer.valueOf(i11))) {
            if (this.f77074c.get(Integer.valueOf(i11)) == null) {
                return null;
            }
            return (Size[]) this.f77074c.get(Integer.valueOf(i11)).clone();
        }
        try {
            sizeArrC = this.f77072a.c(i11);
        } catch (Throwable th2) {
            y0.m("StreamConfigurationMapCompat", "Failed to get output sizes for " + i11, th2);
        }
        if (sizeArrC != null && sizeArrC.length != 0) {
            Size[] sizeArrB = this.f77073b.b(sizeArrC, i11);
            this.f77074c.put(Integer.valueOf(i11), sizeArrB);
            return (Size[]) sizeArrB.clone();
        }
        y0.l("StreamConfigurationMapCompat", "Retrieved output sizes array is null or empty for format " + i11);
        return sizeArrC;
    }

    public StreamConfigurationMap g() {
        return this.f77072a.a();
    }
}
