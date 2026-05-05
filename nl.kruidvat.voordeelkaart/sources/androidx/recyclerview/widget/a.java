package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AdapterHelper.java */
/* JADX INFO: loaded from: classes3.dex */
final class a implements p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n7.d<b> f8215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<b> f8216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ArrayList<b> f8217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final InterfaceC0109a f8218d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Runnable f8219e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f8220f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final p f8221g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f8222h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdapterHelper.java */
    interface InterfaceC0109a {
        void a(int i11, int i12);

        void b(b bVar);

        void c(b bVar);

        void d(int i11, int i12);

        void e(int i11, int i12, Object obj);

        RecyclerView.g0 f(int i11);

        void g(int i11, int i12);

        void h(int i11, int i12);
    }

    /* JADX INFO: compiled from: AdapterHelper.java */
    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8223a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f8224b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f8225c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f8226d;

        b(int i11, int i12, int i13, Object obj) {
            this.f8223a = i11;
            this.f8224b = i12;
            this.f8226d = i13;
            this.f8225c = obj;
        }

        String a() {
            int i11 = this.f8223a;
            return i11 != 1 ? i11 != 2 ? i11 != 4 ? i11 != 8 ? "??" : "mv" : "up" : "rm" : "add";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i11 = this.f8223a;
            if (i11 != bVar.f8223a) {
                return false;
            }
            if (i11 == 8 && Math.abs(this.f8226d - this.f8224b) == 1 && this.f8226d == bVar.f8224b && this.f8224b == bVar.f8226d) {
                return true;
            }
            if (this.f8226d != bVar.f8226d || this.f8224b != bVar.f8224b) {
                return false;
            }
            Object obj2 = this.f8225c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f8225c)) {
                    return false;
                }
            } else if (bVar.f8225c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f8223a * 31) + this.f8224b) * 31) + this.f8226d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + a() + ",s:" + this.f8224b + "c:" + this.f8226d + ",p:" + this.f8225c + "]";
        }
    }

    a(InterfaceC0109a interfaceC0109a) {
        this(interfaceC0109a, false);
    }

    private void c(b bVar) {
        v(bVar);
    }

    private void d(b bVar) {
        v(bVar);
    }

    private void f(b bVar) {
        boolean z11;
        byte b11;
        int i11 = bVar.f8224b;
        int i12 = bVar.f8226d + i11;
        byte b12 = -1;
        int i13 = i11;
        int i14 = 0;
        while (i13 < i12) {
            if (this.f8218d.f(i13) != null || h(i13)) {
                if (b12 == 0) {
                    k(a(2, i11, i14, null));
                    z11 = true;
                } else {
                    z11 = false;
                }
                b11 = 1;
            } else {
                if (b12 == 1) {
                    v(a(2, i11, i14, null));
                    z11 = true;
                } else {
                    z11 = false;
                }
                b11 = 0;
            }
            if (z11) {
                i13 -= i14;
                i12 -= i14;
                i14 = 1;
            } else {
                i14++;
            }
            i13++;
            b12 = b11;
        }
        if (i14 != bVar.f8226d) {
            b(bVar);
            bVar = a(2, i11, i14, null);
        }
        if (b12 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private void g(b bVar) {
        int i11 = bVar.f8224b;
        int i12 = bVar.f8226d + i11;
        int i13 = 0;
        byte b11 = -1;
        int i14 = i11;
        while (i11 < i12) {
            if (this.f8218d.f(i11) != null || h(i11)) {
                if (b11 == 0) {
                    k(a(4, i14, i13, bVar.f8225c));
                    i14 = i11;
                    i13 = 0;
                }
                b11 = 1;
            } else {
                if (b11 == 1) {
                    v(a(4, i14, i13, bVar.f8225c));
                    i14 = i11;
                    i13 = 0;
                }
                b11 = 0;
            }
            i13++;
            i11++;
        }
        if (i13 != bVar.f8226d) {
            Object obj = bVar.f8225c;
            b(bVar);
            bVar = a(4, i14, i13, obj);
        }
        if (b11 == 0) {
            k(bVar);
        } else {
            v(bVar);
        }
    }

    private boolean h(int i11) {
        int size = this.f8217c.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = this.f8217c.get(i12);
            int i13 = bVar.f8223a;
            if (i13 == 8) {
                if (n(bVar.f8226d, i12 + 1) == i11) {
                    return true;
                }
            } else if (i13 == 1) {
                int i14 = bVar.f8224b;
                int i15 = bVar.f8226d + i14;
                while (i14 < i15) {
                    if (n(i14, i12 + 1) == i11) {
                        return true;
                    }
                    i14++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    private void k(b bVar) {
        int i11;
        int i12 = bVar.f8223a;
        if (i12 == 1 || i12 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iZ = z(bVar.f8224b, i12);
        int i13 = bVar.f8224b;
        int i14 = bVar.f8223a;
        if (i14 == 2) {
            i11 = 0;
        } else {
            if (i14 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i11 = 1;
        }
        int i15 = 1;
        for (int i16 = 1; i16 < bVar.f8226d; i16++) {
            int iZ2 = z(bVar.f8224b + (i11 * i16), bVar.f8223a);
            int i17 = bVar.f8223a;
            if (i17 == 2 ? iZ2 != iZ : !(i17 == 4 && iZ2 == iZ + 1)) {
                b bVarA = a(i17, iZ, i15, bVar.f8225c);
                l(bVarA, i13);
                b(bVarA);
                if (bVar.f8223a == 4) {
                    i13 += i15;
                }
                i15 = 1;
                iZ = iZ2;
            } else {
                i15++;
            }
        }
        Object obj = bVar.f8225c;
        b(bVar);
        if (i15 > 0) {
            b bVarA2 = a(bVar.f8223a, iZ, i15, obj);
            l(bVarA2, i13);
            b(bVarA2);
        }
    }

    private void v(b bVar) {
        this.f8217c.add(bVar);
        int i11 = bVar.f8223a;
        if (i11 == 1) {
            this.f8218d.g(bVar.f8224b, bVar.f8226d);
            return;
        }
        if (i11 == 2) {
            this.f8218d.d(bVar.f8224b, bVar.f8226d);
            return;
        }
        if (i11 == 4) {
            this.f8218d.e(bVar.f8224b, bVar.f8226d, bVar.f8225c);
        } else {
            if (i11 == 8) {
                this.f8218d.a(bVar.f8224b, bVar.f8226d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    private int z(int i11, int i12) {
        int i13;
        int i14;
        for (int size = this.f8217c.size() - 1; size >= 0; size--) {
            b bVar = this.f8217c.get(size);
            int i15 = bVar.f8223a;
            if (i15 == 8) {
                int i16 = bVar.f8224b;
                int i17 = bVar.f8226d;
                if (i16 < i17) {
                    i14 = i16;
                    i13 = i17;
                } else {
                    i13 = i16;
                    i14 = i17;
                }
                if (i11 < i14 || i11 > i13) {
                    if (i11 < i16) {
                        if (i12 == 1) {
                            bVar.f8224b = i16 + 1;
                            bVar.f8226d = i17 + 1;
                        } else if (i12 == 2) {
                            bVar.f8224b = i16 - 1;
                            bVar.f8226d = i17 - 1;
                        }
                    }
                } else if (i14 == i16) {
                    if (i12 == 1) {
                        bVar.f8226d = i17 + 1;
                    } else if (i12 == 2) {
                        bVar.f8226d = i17 - 1;
                    }
                    i11++;
                } else {
                    if (i12 == 1) {
                        bVar.f8224b = i16 + 1;
                    } else if (i12 == 2) {
                        bVar.f8224b = i16 - 1;
                    }
                    i11--;
                }
            } else {
                int i18 = bVar.f8224b;
                if (i18 <= i11) {
                    if (i15 == 1) {
                        i11 -= bVar.f8226d;
                    } else if (i15 == 2) {
                        i11 += bVar.f8226d;
                    }
                } else if (i12 == 1) {
                    bVar.f8224b = i18 + 1;
                } else if (i12 == 2) {
                    bVar.f8224b = i18 - 1;
                }
            }
        }
        for (int size2 = this.f8217c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = this.f8217c.get(size2);
            if (bVar2.f8223a == 8) {
                int i19 = bVar2.f8226d;
                if (i19 == bVar2.f8224b || i19 < 0) {
                    this.f8217c.remove(size2);
                    b(bVar2);
                }
            } else if (bVar2.f8226d <= 0) {
                this.f8217c.remove(size2);
                b(bVar2);
            }
        }
        return i11;
    }

    @Override // androidx.recyclerview.widget.p.a
    public b a(int i11, int i12, int i13, Object obj) {
        b bVarB = this.f8215a.b();
        if (bVarB == null) {
            return new b(i11, i12, i13, obj);
        }
        bVarB.f8223a = i11;
        bVarB.f8224b = i12;
        bVarB.f8226d = i13;
        bVarB.f8225c = obj;
        return bVarB;
    }

    @Override // androidx.recyclerview.widget.p.a
    public void b(b bVar) {
        if (this.f8220f) {
            return;
        }
        bVar.f8225c = null;
        this.f8215a.a(bVar);
    }

    public int e(int i11) {
        int size = this.f8216b.size();
        for (int i12 = 0; i12 < size; i12++) {
            b bVar = this.f8216b.get(i12);
            int i13 = bVar.f8223a;
            if (i13 != 1) {
                if (i13 == 2) {
                    int i14 = bVar.f8224b;
                    if (i14 <= i11) {
                        int i15 = bVar.f8226d;
                        if (i14 + i15 > i11) {
                            return -1;
                        }
                        i11 -= i15;
                    } else {
                        continue;
                    }
                } else if (i13 == 8) {
                    int i16 = bVar.f8224b;
                    if (i16 == i11) {
                        i11 = bVar.f8226d;
                    } else {
                        if (i16 < i11) {
                            i11--;
                        }
                        if (bVar.f8226d <= i11) {
                            i11++;
                        }
                    }
                }
            } else if (bVar.f8224b <= i11) {
                i11 += bVar.f8226d;
            }
        }
        return i11;
    }

    void i() {
        int size = this.f8217c.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f8218d.c(this.f8217c.get(i11));
        }
        x(this.f8217c);
        this.f8222h = 0;
    }

    void j() {
        i();
        int size = this.f8216b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f8216b.get(i11);
            int i12 = bVar.f8223a;
            if (i12 == 1) {
                this.f8218d.c(bVar);
                this.f8218d.g(bVar.f8224b, bVar.f8226d);
            } else if (i12 == 2) {
                this.f8218d.c(bVar);
                this.f8218d.h(bVar.f8224b, bVar.f8226d);
            } else if (i12 == 4) {
                this.f8218d.c(bVar);
                this.f8218d.e(bVar.f8224b, bVar.f8226d, bVar.f8225c);
            } else if (i12 == 8) {
                this.f8218d.c(bVar);
                this.f8218d.a(bVar.f8224b, bVar.f8226d);
            }
            Runnable runnable = this.f8219e;
            if (runnable != null) {
                runnable.run();
            }
        }
        x(this.f8216b);
        this.f8222h = 0;
    }

    void l(b bVar, int i11) {
        this.f8218d.b(bVar);
        int i12 = bVar.f8223a;
        if (i12 == 2) {
            this.f8218d.h(i11, bVar.f8226d);
        } else {
            if (i12 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f8218d.e(i11, bVar.f8226d, bVar.f8225c);
        }
    }

    int m(int i11) {
        return n(i11, 0);
    }

    int n(int i11, int i12) {
        int size = this.f8217c.size();
        while (i12 < size) {
            b bVar = this.f8217c.get(i12);
            int i13 = bVar.f8223a;
            if (i13 == 8) {
                int i14 = bVar.f8224b;
                if (i14 == i11) {
                    i11 = bVar.f8226d;
                } else {
                    if (i14 < i11) {
                        i11--;
                    }
                    if (bVar.f8226d <= i11) {
                        i11++;
                    }
                }
            } else {
                int i15 = bVar.f8224b;
                if (i15 > i11) {
                    continue;
                } else if (i13 == 2) {
                    int i16 = bVar.f8226d;
                    if (i11 < i15 + i16) {
                        return -1;
                    }
                    i11 -= i16;
                } else if (i13 == 1) {
                    i11 += bVar.f8226d;
                }
            }
            i12++;
        }
        return i11;
    }

    boolean o(int i11) {
        return (i11 & this.f8222h) != 0;
    }

    boolean p() {
        return this.f8216b.size() > 0;
    }

    boolean q() {
        return (this.f8217c.isEmpty() || this.f8216b.isEmpty()) ? false : true;
    }

    boolean r(int i11, int i12, Object obj) {
        if (i12 < 1) {
            return false;
        }
        this.f8216b.add(a(4, i11, i12, obj));
        this.f8222h |= 4;
        return this.f8216b.size() == 1;
    }

    boolean s(int i11, int i12) {
        if (i12 < 1) {
            return false;
        }
        this.f8216b.add(a(1, i11, i12, null));
        this.f8222h |= 1;
        return this.f8216b.size() == 1;
    }

    boolean t(int i11, int i12, int i13) {
        if (i11 == i12) {
            return false;
        }
        if (i13 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f8216b.add(a(8, i11, i12, null));
        this.f8222h |= 8;
        return this.f8216b.size() == 1;
    }

    boolean u(int i11, int i12) {
        if (i12 < 1) {
            return false;
        }
        this.f8216b.add(a(2, i11, i12, null));
        this.f8222h |= 2;
        return this.f8216b.size() == 1;
    }

    void w() {
        this.f8221g.b(this.f8216b);
        int size = this.f8216b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = this.f8216b.get(i11);
            int i12 = bVar.f8223a;
            if (i12 == 1) {
                c(bVar);
            } else if (i12 == 2) {
                f(bVar);
            } else if (i12 == 4) {
                g(bVar);
            } else if (i12 == 8) {
                d(bVar);
            }
            Runnable runnable = this.f8219e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f8216b.clear();
    }

    void x(List<b> list) {
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            b(list.get(i11));
        }
        list.clear();
    }

    void y() {
        x(this.f8216b);
        x(this.f8217c);
        this.f8222h = 0;
    }

    a(InterfaceC0109a interfaceC0109a, boolean z11) {
        this.f8215a = new n7.e(30);
        this.f8216b = new ArrayList<>();
        this.f8217c = new ArrayList<>();
        this.f8222h = 0;
        this.f8218d = interfaceC0109a;
        this.f8220f = z11;
        this.f8221g = new p(this);
    }
}
