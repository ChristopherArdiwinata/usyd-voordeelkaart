package androidx.recyclerview.widget;

import androidx.recyclerview.widget.a;
import java.util.List;

/* JADX INFO: compiled from: OpReorderer.java */
/* JADX INFO: loaded from: classes3.dex */
class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f8411a;

    /* JADX INFO: compiled from: OpReorderer.java */
    interface a {
        a.b a(int i11, int i12, int i13, Object obj);

        void b(a.b bVar);
    }

    p(a aVar) {
        this.f8411a = aVar;
    }

    private int a(List<a.b> list) {
        boolean z11 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (list.get(size).f8223a != 8) {
                z11 = true;
            } else if (z11) {
                return size;
            }
        }
        return -1;
    }

    private void c(List<a.b> list, int i11, a.b bVar, int i12, a.b bVar2) {
        int i13 = bVar.f8226d;
        int i14 = bVar2.f8224b;
        int i15 = i13 < i14 ? -1 : 0;
        int i16 = bVar.f8224b;
        if (i16 < i14) {
            i15++;
        }
        if (i14 <= i16) {
            bVar.f8224b = i16 + bVar2.f8226d;
        }
        int i17 = bVar2.f8224b;
        if (i17 <= i13) {
            bVar.f8226d = i13 + bVar2.f8226d;
        }
        bVar2.f8224b = i17 + i15;
        list.set(i11, bVar2);
        list.set(i12, bVar);
    }

    private void d(List<a.b> list, int i11, int i12) {
        a.b bVar = list.get(i11);
        a.b bVar2 = list.get(i12);
        int i13 = bVar2.f8223a;
        if (i13 == 1) {
            c(list, i11, bVar, i12, bVar2);
        } else if (i13 == 2) {
            e(list, i11, bVar, i12, bVar2);
        } else {
            if (i13 != 4) {
                return;
            }
            f(list, i11, bVar, i12, bVar2);
        }
    }

    void b(List<a.b> list) {
        while (true) {
            int iA = a(list);
            if (iA == -1) {
                return;
            } else {
                d(list, iA, iA + 1);
            }
        }
    }

    void e(List<a.b> list, int i11, a.b bVar, int i12, a.b bVar2) {
        boolean z11;
        int i13 = bVar.f8224b;
        int i14 = bVar.f8226d;
        boolean z12 = false;
        if (i13 < i14) {
            if (bVar2.f8224b == i13 && bVar2.f8226d == i14 - i13) {
                z11 = false;
                z12 = true;
            } else {
                z11 = false;
            }
        } else if (bVar2.f8224b == i14 + 1 && bVar2.f8226d == i13 - i14) {
            z11 = true;
            z12 = true;
        } else {
            z11 = true;
        }
        int i15 = bVar2.f8224b;
        if (i14 < i15) {
            bVar2.f8224b = i15 - 1;
        } else {
            int i16 = bVar2.f8226d;
            if (i14 < i15 + i16) {
                bVar2.f8226d = i16 - 1;
                bVar.f8223a = 2;
                bVar.f8226d = 1;
                if (bVar2.f8226d == 0) {
                    list.remove(i12);
                    this.f8411a.b(bVar2);
                    return;
                }
                return;
            }
        }
        int i17 = bVar.f8224b;
        int i18 = bVar2.f8224b;
        a.b bVarA = null;
        if (i17 <= i18) {
            bVar2.f8224b = i18 + 1;
        } else {
            int i19 = bVar2.f8226d;
            if (i17 < i18 + i19) {
                bVarA = this.f8411a.a(2, i17 + 1, (i18 + i19) - i17, null);
                bVar2.f8226d = bVar.f8224b - bVar2.f8224b;
            }
        }
        if (z12) {
            list.set(i11, bVar2);
            list.remove(i12);
            this.f8411a.b(bVar);
            return;
        }
        if (z11) {
            if (bVarA != null) {
                int i21 = bVar.f8224b;
                if (i21 > bVarA.f8224b) {
                    bVar.f8224b = i21 - bVarA.f8226d;
                }
                int i22 = bVar.f8226d;
                if (i22 > bVarA.f8224b) {
                    bVar.f8226d = i22 - bVarA.f8226d;
                }
            }
            int i23 = bVar.f8224b;
            if (i23 > bVar2.f8224b) {
                bVar.f8224b = i23 - bVar2.f8226d;
            }
            int i24 = bVar.f8226d;
            if (i24 > bVar2.f8224b) {
                bVar.f8226d = i24 - bVar2.f8226d;
            }
        } else {
            if (bVarA != null) {
                int i25 = bVar.f8224b;
                if (i25 >= bVarA.f8224b) {
                    bVar.f8224b = i25 - bVarA.f8226d;
                }
                int i26 = bVar.f8226d;
                if (i26 >= bVarA.f8224b) {
                    bVar.f8226d = i26 - bVarA.f8226d;
                }
            }
            int i27 = bVar.f8224b;
            if (i27 >= bVar2.f8224b) {
                bVar.f8224b = i27 - bVar2.f8226d;
            }
            int i28 = bVar.f8226d;
            if (i28 >= bVar2.f8224b) {
                bVar.f8226d = i28 - bVar2.f8226d;
            }
        }
        list.set(i11, bVar2);
        if (bVar.f8224b != bVar.f8226d) {
            list.set(i12, bVar);
        } else {
            list.remove(i12);
        }
        if (bVarA != null) {
            list.add(i11, bVarA);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void f(java.util.List<androidx.recyclerview.widget.a.b> r9, int r10, androidx.recyclerview.widget.a.b r11, int r12, androidx.recyclerview.widget.a.b r13) {
        /*
            r8 = this;
            int r0 = r11.f8226d
            int r1 = r13.f8224b
            r2 = 4
            r3 = 1
            r4 = 0
            if (r0 >= r1) goto Ld
            int r1 = r1 - r3
            r13.f8224b = r1
            goto L20
        Ld:
            int r5 = r13.f8226d
            int r1 = r1 + r5
            if (r0 >= r1) goto L20
            int r5 = r5 - r3
            r13.f8226d = r5
            androidx.recyclerview.widget.p$a r0 = r8.f8411a
            int r1 = r11.f8224b
            java.lang.Object r5 = r13.f8225c
            androidx.recyclerview.widget.a$b r0 = r0.a(r2, r1, r3, r5)
            goto L21
        L20:
            r0 = r4
        L21:
            int r1 = r11.f8224b
            int r5 = r13.f8224b
            if (r1 > r5) goto L2b
            int r5 = r5 + r3
            r13.f8224b = r5
            goto L41
        L2b:
            int r6 = r13.f8226d
            int r7 = r5 + r6
            if (r1 >= r7) goto L41
            int r5 = r5 + r6
            int r5 = r5 - r1
            androidx.recyclerview.widget.p$a r4 = r8.f8411a
            int r1 = r1 + r3
            java.lang.Object r3 = r13.f8225c
            androidx.recyclerview.widget.a$b r4 = r4.a(r2, r1, r5, r3)
            int r1 = r13.f8226d
            int r1 = r1 - r5
            r13.f8226d = r1
        L41:
            r9.set(r12, r11)
            int r11 = r13.f8226d
            if (r11 <= 0) goto L4c
            r9.set(r10, r13)
            goto L54
        L4c:
            r9.remove(r10)
            androidx.recyclerview.widget.p$a r11 = r8.f8411a
            r11.b(r13)
        L54:
            if (r0 == 0) goto L59
            r9.add(r10, r0)
        L59:
            if (r4 == 0) goto L5e
            r9.add(r10, r4)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.p.f(java.util.List, int, androidx.recyclerview.widget.a$b, int, androidx.recyclerview.widget.a$b):void");
    }
}
