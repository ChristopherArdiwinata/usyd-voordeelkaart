package km;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: MaskKeyframeAnimation.java */
/* JADX INFO: loaded from: classes3.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<a<qm.o, Path>> f44913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<a<Integer, Integer>> f44914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<qm.i> f44915c;

    public h(List<qm.i> list) {
        this.f44915c = list;
        this.f44913a = new ArrayList(list.size());
        this.f44914b = new ArrayList(list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f44913a.add(list.get(i11).b().a());
            this.f44914b.add(list.get(i11).c().a());
        }
    }

    public List<a<qm.o, Path>> a() {
        return this.f44913a;
    }

    public List<qm.i> b() {
        return this.f44915c;
    }

    public List<a<Integer, Integer>> c() {
        return this.f44914b;
    }
}
