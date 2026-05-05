package x10;

import java.util.List;

/* JADX INFO: compiled from: SubstitutingCmapLookup.java */
/* JADX INFO: loaded from: classes5.dex */
public class a0 implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f85091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f85092b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f85093c;

    public a0(d dVar, h hVar, List<String> list) {
        this.f85091a = dVar;
        this.f85092b = hVar;
        this.f85093c = list;
    }

    @Override // x10.c
    public List<Integer> a(int i11) {
        return this.f85091a.a(this.f85092b.p(i11));
    }

    @Override // x10.c
    public int b(int i11) {
        return this.f85092b.o(this.f85091a.b(i11), x.b(i11), this.f85093c);
    }
}
