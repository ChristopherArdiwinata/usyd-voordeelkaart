package qm;

/* JADX INFO: compiled from: Mask.java */
/* JADX INFO: loaded from: classes3.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f63418a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final pm.h f63419b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final pm.d f63420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f63421d;

    /* JADX INFO: compiled from: Mask.java */
    public enum a {
        MASK_MODE_ADD,
        MASK_MODE_SUBTRACT,
        MASK_MODE_INTERSECT,
        MASK_MODE_NONE
    }

    public i(a aVar, pm.h hVar, pm.d dVar, boolean z11) {
        this.f63418a = aVar;
        this.f63419b = hVar;
        this.f63420c = dVar;
        this.f63421d = z11;
    }

    public a a() {
        return this.f63418a;
    }

    public pm.h b() {
        return this.f63419b;
    }

    public pm.d c() {
        return this.f63420c;
    }

    public boolean d() {
        return this.f63421d;
    }
}
