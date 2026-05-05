package com.google.protobuf;

import com.google.protobuf.b0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k0 f20406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k0 f20407b;

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class b extends k0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?> f20408c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j11) {
            return (List) x1.G(obj, j11);
        }

        private static <L> List<L> g(Object obj, long j11, int i11) {
            List<L> listF = f(obj, j11);
            if (listF.isEmpty()) {
                List<L> i0Var = listF instanceof j0 ? new i0(i11) : ((listF instanceof f1) && (listF instanceof b0.i)) ? ((b0.i) listF).mutableCopyWithCapacity2(i11) : new ArrayList<>(i11);
                x1.V(obj, j11, i0Var);
                return i0Var;
            }
            if (f20408c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i11);
                arrayList.addAll(listF);
                x1.V(obj, j11, arrayList);
                return arrayList;
            }
            if (listF instanceof w1) {
                i0 i0Var2 = new i0(listF.size() + i11);
                i0Var2.addAll((w1) listF);
                x1.V(obj, j11, i0Var2);
                return i0Var2;
            }
            if ((listF instanceof f1) && (listF instanceof b0.i)) {
                b0.i iVar = (b0.i) listF;
                if (!iVar.isModifiable()) {
                    b0.i iVarMutableCopyWithCapacity2 = iVar.mutableCopyWithCapacity2(listF.size() + i11);
                    x1.V(obj, j11, iVarMutableCopyWithCapacity2);
                    return iVarMutableCopyWithCapacity2;
                }
            }
            return listF;
        }

        @Override // com.google.protobuf.k0
        void c(Object obj, long j11) {
            Object objUnmodifiableList;
            List list = (List) x1.G(obj, j11);
            if (list instanceof j0) {
                objUnmodifiableList = ((j0) list).getUnmodifiableView();
            } else {
                if (f20408c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof f1) && (list instanceof b0.i)) {
                    b0.i iVar = (b0.i) list;
                    if (iVar.isModifiable()) {
                        iVar.makeImmutable();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            x1.V(obj, j11, objUnmodifiableList);
        }

        @Override // com.google.protobuf.k0
        <E> void d(Object obj, Object obj2, long j11) {
            List listF = f(obj2, j11);
            List listG = g(obj, j11, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            x1.V(obj, j11, listF);
        }

        @Override // com.google.protobuf.k0
        <L> List<L> e(Object obj, long j11) {
            return g(obj, j11, 10);
        }
    }

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class c extends k0 {
        private c() {
            super();
        }

        static <E> b0.i<E> f(Object obj, long j11) {
            return (b0.i) x1.G(obj, j11);
        }

        @Override // com.google.protobuf.k0
        void c(Object obj, long j11) {
            f(obj, j11).makeImmutable();
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r6v1, types: [com.google.protobuf.b0$i, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v3 */
        @Override // com.google.protobuf.k0
        <E> void d(Object obj, Object obj2, long j11) {
            b0.i iVarF = f(obj, j11);
            ?? F = f(obj2, j11);
            int size = iVarF.size();
            int size2 = F.size();
            ?? r02 = iVarF;
            r02 = iVarF;
            if (size > 0 && size2 > 0) {
                boolean zIsModifiable = iVarF.isModifiable();
                ?? MutableCopyWithCapacity2 = iVarF;
                if (!zIsModifiable) {
                    MutableCopyWithCapacity2 = iVarF.mutableCopyWithCapacity2(size2 + size);
                }
                MutableCopyWithCapacity2.addAll(F);
                r02 = MutableCopyWithCapacity2;
            }
            if (size > 0) {
                F = r02;
            }
            x1.V(obj, j11, F);
        }

        @Override // com.google.protobuf.k0
        <L> List<L> e(Object obj, long j11) {
            b0.i iVarF = f(obj, j11);
            if (iVarF.isModifiable()) {
                return iVarF;
            }
            int size = iVarF.size();
            b0.i iVarMutableCopyWithCapacity2 = iVarF.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            x1.V(obj, j11, iVarMutableCopyWithCapacity2);
            return iVarMutableCopyWithCapacity2;
        }
    }

    static {
        f20406a = new b();
        f20407b = new c();
    }

    static k0 a() {
        return f20406a;
    }

    static k0 b() {
        return f20407b;
    }

    abstract void c(Object obj, long j11);

    abstract <L> void d(Object obj, Object obj2, long j11);

    abstract <L> List<L> e(Object obj, long j11);

    private k0() {
    }
}
