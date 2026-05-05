package u6;

import androidx.annotation.NonNull;
import java.util.HashMap;
import t6.g;

/* JADX INFO: compiled from: ChainReference.java */
/* JADX INFO: loaded from: classes.dex */
public class d extends t6.e {

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    protected float f75265q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @NonNull
    @Deprecated
    protected HashMap<String, Float> f75266r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    @NonNull
    @Deprecated
    protected HashMap<String, Float> f75267s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    @NonNull
    @Deprecated
    protected HashMap<String, Float> f75268t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private HashMap<String, Float> f75269u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private HashMap<String, Float> f75270v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    @NonNull
    protected g.a f75271w0;

    public d(@NonNull t6.g gVar, @NonNull g.d dVar) {
        super(gVar, dVar);
        this.f75265q0 = 0.5f;
        this.f75266r0 = new HashMap<>();
        this.f75267s0 = new HashMap<>();
        this.f75268t0 = new HashMap<>();
        this.f75271w0 = g.a.SPREAD;
    }

    float A0(@NonNull String str) {
        HashMap<String, Float> map = this.f75269u0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f75269u0.get(str).floatValue();
    }

    protected float B0(@NonNull String str) {
        if (this.f75267s0.containsKey(str)) {
            return this.f75267s0.get(str).floatValue();
        }
        return 0.0f;
    }

    protected float C0(@NonNull String str) {
        if (this.f75266r0.containsKey(str)) {
            return this.f75266r0.get(str).floatValue();
        }
        return -1.0f;
    }

    @NonNull
    public d D0(@NonNull g.a aVar) {
        this.f75271w0 = aVar;
        return this;
    }

    public void w0(@NonNull Object obj, float f11, float f12, float f13, float f14, float f15) {
        super.s0(obj);
        String string = obj.toString();
        if (!Float.isNaN(f11)) {
            this.f75266r0.put(string, Float.valueOf(f11));
        }
        if (!Float.isNaN(f12)) {
            this.f75267s0.put(string, Float.valueOf(f12));
        }
        if (!Float.isNaN(f13)) {
            this.f75268t0.put(string, Float.valueOf(f13));
        }
        if (!Float.isNaN(f14)) {
            if (this.f75269u0 == null) {
                this.f75269u0 = new HashMap<>();
            }
            this.f75269u0.put(string, Float.valueOf(f14));
        }
        if (Float.isNaN(f15)) {
            return;
        }
        if (this.f75270v0 == null) {
            this.f75270v0 = new HashMap<>();
        }
        this.f75270v0.put(string, Float.valueOf(f15));
    }

    @NonNull
    public d x0(float f11) {
        this.f75265q0 = f11;
        return this;
    }

    float y0(@NonNull String str) {
        HashMap<String, Float> map = this.f75270v0;
        if (map == null || !map.containsKey(str)) {
            return 0.0f;
        }
        return this.f75270v0.get(str).floatValue();
    }

    protected float z0(@NonNull String str) {
        if (this.f75268t0.containsKey(str)) {
            return this.f75268t0.get(str).floatValue();
        }
        return 0.0f;
    }
}
