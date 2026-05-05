package xq;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes4.dex */
final class g extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final transient i f87801d;

    g(i iVar) {
        this.f87801d = iVar;
    }

    private final int o(int i11) {
        return (this.f87801d.size() - 1) - i11;
    }

    @Override // xq.i, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f87801d.contains(obj);
    }

    @Override // xq.i
    public final i f() {
        return this.f87801d;
    }

    @Override // xq.i
    /* JADX INFO: renamed from: g */
    public final i subList(int i11, int i12) {
        i iVar = this.f87801d;
        t.d(i11, i12, iVar.size());
        return iVar.subList(iVar.size() - i12, iVar.size() - i11).f();
    }

    @Override // java.util.List
    public final Object get(int i11) {
        i iVar = this.f87801d;
        t.b(i11, iVar.size(), "index");
        return iVar.get(o(i11));
    }

    @Override // xq.i, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f87801d.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return o(iLastIndexOf);
        }
        return -1;
    }

    @Override // xq.i, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f87801d.indexOf(obj);
        if (iIndexOf >= 0) {
            return o(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f87801d.size();
    }

    @Override // xq.i, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i11, int i12) {
        return subList(i11, i12);
    }
}
