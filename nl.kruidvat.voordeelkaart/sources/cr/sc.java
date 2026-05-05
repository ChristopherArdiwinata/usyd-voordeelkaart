package cr;

import java.util.AbstractMap;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: classes4.dex */
final class sc extends mc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ tc f22399c;

    sc(tc tcVar) {
        this.f22399c = tcVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i11) {
        f4.a(i11, this.f22399c.f22471e, "index");
        tc tcVar = this.f22399c;
        int i12 = i11 + i11;
        Object obj = tcVar.f22470d[i12];
        obj.getClass();
        Object obj2 = tcVar.f22470d[i12 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f22399c.f22471e;
    }
}
