package j40;

import java.util.Comparator;

/* JADX INFO: loaded from: classes5.dex */
class d1 implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z30.p f41178a;

    public d1(z30.p pVar) {
        this.f41178a = pVar;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return g1.D(this.f41178a, obj, obj2);
    }
}
