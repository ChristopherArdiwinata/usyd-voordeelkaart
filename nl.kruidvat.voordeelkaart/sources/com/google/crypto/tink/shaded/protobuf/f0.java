package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes4.dex */
abstract class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f0 f18746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f18747b;

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class b extends f0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Class<?> f18748c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j11) {
            return (List) o1.C(obj, j11);
        }

        private static <L> List<L> g(Object obj, long j11, int i11) {
            List<L> listF = f(obj, j11);
            if (listF.isEmpty()) {
                List<L> d0Var = listF instanceof e0 ? new d0(i11) : ((listF instanceof y0) && (listF instanceof z.i)) ? ((z.i) listF).mutableCopyWithCapacity(i11) : new ArrayList<>(i11);
                o1.R(obj, j11, d0Var);
                return d0Var;
            }
            if (f18748c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i11);
                arrayList.addAll(listF);
                o1.R(obj, j11, arrayList);
                return arrayList;
            }
            if (listF instanceof n1) {
                d0 d0Var2 = new d0(listF.size() + i11);
                d0Var2.addAll((n1) listF);
                o1.R(obj, j11, d0Var2);
                return d0Var2;
            }
            if ((listF instanceof y0) && (listF instanceof z.i)) {
                z.i iVar = (z.i) listF;
                if (!iVar.isModifiable()) {
                    z.i iVarMutableCopyWithCapacity = iVar.mutableCopyWithCapacity(listF.size() + i11);
                    o1.R(obj, j11, iVarMutableCopyWithCapacity);
                    return iVarMutableCopyWithCapacity;
                }
            }
            return listF;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.f0
        void c(Object obj, long j11) {
            Object objUnmodifiableList;
            List list = (List) o1.C(obj, j11);
            if (list instanceof e0) {
                objUnmodifiableList = ((e0) list).getUnmodifiableView();
            } else {
                if (f18748c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof y0) && (list instanceof z.i)) {
                    z.i iVar = (z.i) list;
                    if (iVar.isModifiable()) {
                        iVar.makeImmutable();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            o1.R(obj, j11, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.f0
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
            o1.R(obj, j11, listF);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.f0
        <L> List<L> e(Object obj, long j11) {
            return g(obj, j11, 10);
        }
    }

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class c extends f0 {
        private c() {
            super();
        }

        static <E> z.i<E> f(Object obj, long j11) {
            return (z.i) o1.C(obj, j11);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.f0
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
        /* JADX WARN: Type inference failed for: r6v1, types: [com.google.crypto.tink.shaded.protobuf.z$i, java.util.Collection, java.util.List] */
        /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r6v3 */
        @Override // com.google.crypto.tink.shaded.protobuf.f0
        <E> void d(Object obj, Object obj2, long j11) {
            z.i iVarF = f(obj, j11);
            ?? F = f(obj2, j11);
            int size = iVarF.size();
            int size2 = F.size();
            ?? r02 = iVarF;
            r02 = iVarF;
            if (size > 0 && size2 > 0) {
                boolean zIsModifiable = iVarF.isModifiable();
                ?? MutableCopyWithCapacity = iVarF;
                if (!zIsModifiable) {
                    MutableCopyWithCapacity = iVarF.mutableCopyWithCapacity(size2 + size);
                }
                MutableCopyWithCapacity.addAll(F);
                r02 = MutableCopyWithCapacity;
            }
            if (size > 0) {
                F = r02;
            }
            o1.R(obj, j11, F);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.f0
        <L> List<L> e(Object obj, long j11) {
            z.i iVarF = f(obj, j11);
            if (iVarF.isModifiable()) {
                return iVarF;
            }
            int size = iVarF.size();
            z.i iVarMutableCopyWithCapacity = iVarF.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
            o1.R(obj, j11, iVarMutableCopyWithCapacity);
            return iVarMutableCopyWithCapacity;
        }
    }

    static {
        f18746a = new b();
        f18747b = new c();
    }

    static f0 a() {
        return f18746a;
    }

    static f0 b() {
        return f18747b;
    }

    abstract void c(Object obj, long j11);

    abstract <L> void d(Object obj, Object obj2, long j11);

    abstract <L> List<L> e(Object obj, long j11);

    private f0() {
    }
}
