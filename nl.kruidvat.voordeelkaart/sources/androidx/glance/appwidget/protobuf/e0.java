package androidx.glance.appwidget.protobuf;

import androidx.glance.appwidget.protobuf.y;
import java.util.List;

/* JADX INFO: compiled from: ListFieldSchemaLite.java */
/* JADX INFO: loaded from: classes3.dex */
final class e0 implements d0 {
    e0() {
    }

    static <E> y.f<E> a(Object obj, long j11) {
        return (y.f) n1.z(obj, j11);
    }

    @Override // androidx.glance.appwidget.protobuf.d0
    public void makeImmutableListAt(Object obj, long j11) {
        a(obj, j11).makeImmutable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r6v1, types: [androidx.glance.appwidget.protobuf.y$f, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v3 */
    @Override // androidx.glance.appwidget.protobuf.d0
    public <E> void mergeListsAt(Object obj, Object obj2, long j11) {
        y.f fVarA = a(obj, j11);
        ?? A = a(obj2, j11);
        int size = fVarA.size();
        int size2 = A.size();
        ?? r02 = fVarA;
        r02 = fVarA;
        if (size > 0 && size2 > 0) {
            boolean zIsModifiable = fVarA.isModifiable();
            ?? MutableCopyWithCapacity = fVarA;
            if (!zIsModifiable) {
                MutableCopyWithCapacity = fVarA.mutableCopyWithCapacity(size2 + size);
            }
            MutableCopyWithCapacity.addAll(A);
            r02 = MutableCopyWithCapacity;
        }
        if (size > 0) {
            A = r02;
        }
        n1.O(obj, j11, A);
    }

    @Override // androidx.glance.appwidget.protobuf.d0
    public <L> List<L> mutableListAt(Object obj, long j11) {
        y.f fVarA = a(obj, j11);
        if (fVarA.isModifiable()) {
            return fVarA;
        }
        int size = fVarA.size();
        y.f fVarMutableCopyWithCapacity = fVarA.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        n1.O(obj, j11, fVarMutableCopyWithCapacity);
        return fVarMutableCopyWithCapacity;
    }
}
