package yo;

import ip.h;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import yo.d;

/* JADX INFO: compiled from: AnnotatedCreatorCollector.java */
/* JADX INFO: loaded from: classes4.dex */
final class h extends w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j0 f90976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f90977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private f f90978f;

    h(ro.b bVar, j0 j0Var, boolean z11) {
        super(bVar);
        this.f90976d = j0Var;
        this.f90977e = z11;
    }

    private List<f> i(ro.k kVar, Class<?> cls) {
        h.a aVar;
        ArrayList arrayList;
        int i11;
        List<f> list;
        if (kVar.G()) {
            aVar = null;
            arrayList = null;
        } else {
            aVar = null;
            arrayList = null;
            for (h.a aVar2 : ip.h.A(kVar.q())) {
                if (t(aVar2.a())) {
                    if (aVar2.d() == 0) {
                        aVar = aVar2;
                    } else {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(aVar2);
                    }
                }
            }
        }
        if (arrayList == null) {
            list = Collections.EMPTY_LIST;
            if (aVar == null) {
                return list;
            }
            i11 = 0;
        } else {
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i12 = 0; i12 < size; i12++) {
                arrayList2.add(null);
            }
            i11 = size;
            list = arrayList2;
        }
        if (cls != null) {
            b0[] b0VarArr = null;
            for (h.a aVar3 : ip.h.A(cls)) {
                if (aVar3.d() == 0) {
                    if (aVar != null) {
                        this.f90978f = q(aVar, aVar3);
                        aVar = null;
                    }
                } else if (arrayList != null) {
                    if (b0VarArr == null) {
                        b0VarArr = new b0[i11];
                        for (int i13 = 0; i13 < i11; i13++) {
                            b0VarArr[i13] = new b0(((h.a) arrayList.get(i13)).a());
                        }
                    }
                    b0 b0Var = new b0(aVar3.a());
                    int i14 = 0;
                    while (true) {
                        if (i14 >= i11) {
                            break;
                        }
                        if (b0Var.equals(b0VarArr[i14])) {
                            list.set(i14, s((h.a) arrayList.get(i14), aVar3));
                            break;
                        }
                        i14++;
                    }
                }
            }
        }
        if (aVar != null) {
            this.f90978f = q(aVar, null);
        }
        for (int i15 = 0; i15 < i11; i15++) {
            if (list.get(i15) == null) {
                list.set(i15, s((h.a) arrayList.get(i15), null));
            }
        }
        return list;
    }

    private List<l> j(hp.p pVar, ro.k kVar, Class<?> cls) {
        ArrayList arrayList = null;
        for (Method method : ip.h.z(kVar.q())) {
            if (k(method)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(method);
            }
        }
        if (arrayList == null) {
            return Collections.EMPTY_LIST;
        }
        j0 j0Var = this.f90976d;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i11 = 0; i11 < size; i11++) {
            arrayList2.add(null);
        }
        if (cls != null) {
            b0[] b0VarArr = null;
            for (Method method2 : cls.getDeclaredMethods()) {
                if (k(method2)) {
                    if (b0VarArr == null) {
                        b0VarArr = new b0[size];
                        for (int i12 = 0; i12 < size; i12++) {
                            b0VarArr[i12] = new b0((Method) arrayList.get(i12));
                        }
                    }
                    b0 b0Var = new b0(method2);
                    int i13 = 0;
                    while (true) {
                        if (i13 >= size) {
                            break;
                        }
                        if (b0Var.equals(b0VarArr[i13])) {
                            arrayList2.set(i13, r((Method) arrayList.get(i13), j0Var, method2));
                            break;
                        }
                        i13++;
                    }
                }
            }
        }
        for (int i14 = 0; i14 < size; i14++) {
            if (((l) arrayList2.get(i14)) == null) {
                Method method3 = (Method) arrayList.get(i14);
                arrayList2.set(i14, r(method3, c0.e(method3, kVar, pVar, j0Var), null));
            }
        }
        return arrayList2;
    }

    private static boolean k(Method method) {
        return Modifier.isStatic(method.getModifiers()) && !method.isSynthetic();
    }

    private r m(h.a aVar, h.a aVar2) {
        if (!this.f90977e) {
            return w.a();
        }
        q qVarE = e(aVar.b());
        if (aVar2 != null) {
            qVarE = d(qVarE, aVar2.b());
        }
        return qVarE.b();
    }

    private final r n(AnnotatedElement annotatedElement, AnnotatedElement annotatedElement2) {
        q qVarE = e(annotatedElement.getDeclaredAnnotations());
        if (annotatedElement2 != null) {
            qVarE = d(qVarE, annotatedElement2.getDeclaredAnnotations());
        }
        return qVarE.b();
    }

    private r[] o(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        if (!this.f90977e) {
            return w.f91070b;
        }
        int length = annotationArr.length;
        r[] rVarArr = new r[length];
        for (int i11 = 0; i11 < length; i11++) {
            q qVarD = d(q.e(), annotationArr[i11]);
            if (annotationArr2 != null) {
                qVarD = d(qVarD, annotationArr2[i11]);
            }
            rVarArr[i11] = qVarD.b();
        }
        return rVarArr;
    }

    public static d.a p(ro.b bVar, hp.p pVar, j0 j0Var, ro.k kVar, Class<?> cls, boolean z11) {
        return new h(bVar, j0Var, z11 | (cls != null)).l(pVar, kVar, cls);
    }

    private static boolean t(Constructor<?> constructor) {
        return !constructor.isSynthetic();
    }

    d.a l(hp.p pVar, ro.k kVar, Class<?> cls) {
        List<f> listI = i(kVar, cls);
        List<l> listJ = j(pVar, kVar, cls);
        if (this.f90977e) {
            f fVar = this.f90978f;
            if (fVar != null && this.f91072a.q0(fVar)) {
                this.f90978f = null;
            }
            int size = listI.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                if (this.f91072a.q0(listI.get(size))) {
                    listI.remove(size);
                }
            }
            int size2 = listJ.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    break;
                }
                if (this.f91072a.q0(listJ.get(size2))) {
                    listJ.remove(size2);
                }
            }
        }
        return new d.a(this.f90978f, listI, listJ);
    }

    protected f q(h.a aVar, h.a aVar2) {
        return new f(this.f90976d, aVar.a(), m(aVar, aVar2), w.f91070b);
    }

    protected l r(Method method, j0 j0Var, Method method2) {
        int iA = g.a(method);
        if (this.f91072a == null) {
            return new l(j0Var, method, w.a(), w.b(iA));
        }
        if (iA == 0) {
            return new l(j0Var, method, n(method, method2), w.f91070b);
        }
        return new l(j0Var, method, n(method, method2), o(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations()));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected yo.f s(ip.h.a r8, ip.h.a r9) {
        /*
            r7 = this;
            int r0 = r8.d()
            ro.b r1 = r7.f91072a
            if (r1 != 0) goto L1c
            yo.f r9 = new yo.f
            yo.j0 r1 = r7.f90976d
            java.lang.reflect.Constructor r8 = r8.a()
            yo.r r2 = yo.w.a()
            yo.r[] r0 = yo.w.b(r0)
            r9.<init>(r1, r8, r2, r0)
            return r9
        L1c:
            if (r0 != 0) goto L30
            yo.f r0 = new yo.f
            yo.j0 r1 = r7.f90976d
            java.lang.reflect.Constructor r2 = r8.a()
            yo.r r8 = r7.m(r8, r9)
            yo.r[] r9 = yo.w.f91070b
            r0.<init>(r1, r2, r8, r9)
            return r0
        L30:
            java.lang.annotation.Annotation[][] r1 = r8.e()
            int r2 = r1.length
            r3 = 0
            if (r0 == r2) goto L96
            java.lang.Class r2 = r8.c()
            boolean r4 = ip.h.M(r2)
            r5 = 0
            if (r4 == 0) goto L56
            int r4 = r1.length
            r6 = 2
            int r4 = r4 + r6
            if (r0 != r4) goto L56
            int r2 = r1.length
            int r2 = r2 + r6
            java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[r2][]
            int r4 = r1.length
            java.lang.System.arraycopy(r1, r5, r2, r6, r4)
            yo.r[] r3 = r7.o(r2, r3)
        L54:
            r1 = r2
            goto L72
        L56:
            boolean r2 = r2.isMemberClass()
            if (r2 == 0) goto L72
            int r2 = r1.length
            r4 = 1
            int r2 = r2 + r4
            if (r0 != r2) goto L72
            int r2 = r1.length
            int r2 = r2 + r4
            java.lang.annotation.Annotation[][] r2 = new java.lang.annotation.Annotation[r2][]
            int r6 = r1.length
            java.lang.System.arraycopy(r1, r5, r2, r4, r6)
            java.lang.annotation.Annotation[] r1 = yo.w.f91071c
            r2[r5] = r1
            yo.r[] r3 = r7.o(r2, r3)
            goto L54
        L72:
            if (r3 == 0) goto L75
            goto La1
        L75:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.Class r8 = r8.c()
            java.lang.String r8 = r8.getName()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r1 = r1.length
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r8 = new java.lang.Object[]{r8, r0, r1}
            java.lang.String r0 = "Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations"
            java.lang.String r8 = java.lang.String.format(r0, r8)
            r9.<init>(r8)
            throw r9
        L96:
            if (r9 != 0) goto L99
            goto L9d
        L99:
            java.lang.annotation.Annotation[][] r3 = r9.e()
        L9d:
            yo.r[] r3 = r7.o(r1, r3)
        La1:
            yo.f r0 = new yo.f
            yo.j0 r1 = r7.f90976d
            java.lang.reflect.Constructor r2 = r8.a()
            yo.r r8 = r7.m(r8, r9)
            r0.<init>(r1, r2, r8, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: yo.h.s(ip.h$a, ip.h$a):yo.f");
    }
}
