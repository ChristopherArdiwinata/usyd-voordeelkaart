package u0;

import android.util.Size;
import java.util.List;
import u0.y4;

/* JADX INFO: compiled from: AutoValue_SupportedSurfaceCombination_BestSizesAndMaxFpsForConfigs.java */
/* JADX INFO: loaded from: classes.dex */
final class e extends y4.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Size> f74332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Size> f74333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f74334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f74335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f74336e;

    e(List<Size> list, List<Size> list2, int i11, int i12, int i13) {
        this.f74332a = list;
        this.f74333b = list2;
        this.f74334c = i11;
        this.f74335d = i12;
        this.f74336e = i13;
    }

    @Override // u0.y4.b
    List<Size> a() {
        return this.f74332a;
    }

    @Override // u0.y4.b
    List<Size> b() {
        return this.f74333b;
    }

    @Override // u0.y4.b
    int c() {
        return this.f74336e;
    }

    @Override // u0.y4.b
    int d() {
        return this.f74334c;
    }

    @Override // u0.y4.b
    int e() {
        return this.f74335d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof y4.b) {
            y4.b bVar = (y4.b) obj;
            List<Size> list = this.f74332a;
            if (list != null ? list.equals(bVar.a()) : bVar.a() == null) {
                List<Size> list2 = this.f74333b;
                if (list2 != null ? list2.equals(bVar.b()) : bVar.b() == null) {
                    if (this.f74334c == bVar.d() && this.f74335d == bVar.e() && this.f74336e == bVar.c()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public int hashCode() {
        List<Size> list = this.f74332a;
        int iHashCode = ((list == null ? 0 : list.hashCode()) ^ 1000003) * 1000003;
        List<Size> list2 = this.f74333b;
        return ((((((iHashCode ^ (list2 != null ? list2.hashCode() : 0)) * 1000003) ^ this.f74334c) * 1000003) ^ this.f74335d) * 1000003) ^ this.f74336e;
    }

    public String toString() {
        return "BestSizesAndMaxFpsForConfigs{bestSizes=" + this.f74332a + ", bestSizesForStreamUseCase=" + this.f74333b + ", maxFpsForBestSizes=" + this.f74334c + ", maxFpsForStreamUseCase=" + this.f74335d + ", maxFpsForAllSizes=" + this.f74336e + "}";
    }
}
