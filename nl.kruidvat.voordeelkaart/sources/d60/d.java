package d60;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MemberScope.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f23239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f23240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f23241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f23242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f23243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f23244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f23245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f23246j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f23247k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f23248l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f23249m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f23250n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f23251o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f23252p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f23253q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f23254r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f23255s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f23256t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f23257u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f23258v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f23259w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f23260x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List<a.C0323a> f23261y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List<a.C0323a> f23262z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<c> f23263a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23264b;

    /* JADX INFO: compiled from: MemberScope.kt */
    public static final class a {

        /* JADX INFO: renamed from: d60.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MemberScope.kt */
        private static final class C0323a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f23265a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f23266b;

            public C0323a(int i11, String name) {
                kotlin.jvm.internal.s.i(name, "name");
                this.f23265a = i11;
                this.f23266b = name;
            }

            public final int a() {
                return this.f23265a;
            }

            public final String b() {
                return this.f23266b;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int j() {
            int i11 = d.f23240d;
            d.f23240d <<= 1;
            return i11;
        }

        public final int b() {
            return d.f23247k;
        }

        public final int c() {
            return d.f23248l;
        }

        public final int d() {
            return d.f23245i;
        }

        public final int e() {
            return d.f23241e;
        }

        public final int f() {
            return d.f23244h;
        }

        public final int g() {
            return d.f23242f;
        }

        public final int h() {
            return d.f23243g;
        }

        public final int i() {
            return d.f23246j;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C0323a c0323a;
        a.C0323a c0323a2;
        a aVar = new a(null);
        f23239c = aVar;
        f23240d = 1;
        int iJ = aVar.j();
        f23241e = iJ;
        int iJ2 = aVar.j();
        f23242f = iJ2;
        int iJ3 = aVar.j();
        f23243g = iJ3;
        int iJ4 = aVar.j();
        f23244h = iJ4;
        int iJ5 = aVar.j();
        f23245i = iJ5;
        int iJ6 = aVar.j();
        f23246j = iJ6;
        int iJ7 = aVar.j() - 1;
        f23247k = iJ7;
        int i11 = iJ | iJ2 | iJ3;
        f23248l = i11;
        int i12 = iJ2 | iJ5 | iJ6;
        f23249m = i12;
        int i13 = iJ5 | iJ6;
        f23250n = i13;
        int i14 = 2;
        f23251o = new d(iJ7, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23252p = new d(i13, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23253q = new d(iJ, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23254r = new d(iJ2, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23255s = new d(iJ3, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23256t = new d(i11, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23257u = new d(iJ4, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23258v = new d(iJ5, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23259w = new d(iJ6, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        f23260x = new d(i12, 0 == true ? 1 : 0, i14, 0 == true ? 1 : 0);
        Field[] fields = d.class.getFields();
        kotlin.jvm.internal.s.h(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj = field2.get(null);
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                int i15 = dVar.f23264b;
                String name = field2.getName();
                kotlin.jvm.internal.s.h(name, "getName(...)");
                c0323a2 = new a.C0323a(i15, name);
            } else {
                c0323a2 = null;
            }
            if (c0323a2 != null) {
                arrayList2.add(c0323a2);
            }
        }
        f23261y = arrayList2;
        Field[] fields2 = d.class.getFields();
        kotlin.jvm.internal.s.h(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (kotlin.jvm.internal.s.e(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3 = field4.get(null);
            kotlin.jvm.internal.s.g(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                kotlin.jvm.internal.s.h(name2, "getName(...)");
                c0323a = new a.C0323a(iIntValue, name2);
            } else {
                c0323a = null;
            }
            if (c0323a != null) {
                arrayList5.add(c0323a);
            }
        }
        f23262z = arrayList5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(int i11, List<? extends c> excludes) {
        kotlin.jvm.internal.s.i(excludes, "excludes");
        this.f23263a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i11 &= ~((c) it.next()).a();
        }
        this.f23264b = i11;
    }

    public final boolean a(int i11) {
        return (i11 & this.f23264b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.s.e(d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.s.g(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return kotlin.jvm.internal.s.e(this.f23263a, dVar.f23263a) && this.f23264b == dVar.f23264b;
    }

    public int hashCode() {
        return (this.f23263a.hashCode() * 31) + this.f23264b;
    }

    public final List<c> l() {
        return this.f23263a;
    }

    public final int m() {
        return this.f23264b;
    }

    public final d n(int i11) {
        int i12 = i11 & this.f23264b;
        if (i12 == 0) {
            return null;
        }
        return new d(i12, this.f23263a);
    }

    public String toString() {
        Object next;
        Iterator<T> it = f23261y.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((a.C0323a) next).a() == this.f23264b) {
                break;
            }
        }
        a.C0323a c0323a = (a.C0323a) next;
        String strB = c0323a != null ? c0323a.b() : null;
        if (strB == null) {
            List<a.C0323a> list = f23262z;
            ArrayList arrayList = new ArrayList();
            for (a.C0323a c0323a2 : list) {
                String strB2 = a(c0323a2.a()) ? c0323a2.b() : null;
                if (strB2 != null) {
                    arrayList.add(strB2);
                }
            }
            strB = kotlin.collections.u.C0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strB + ", " + this.f23263a + ')';
    }

    public /* synthetic */ d(int i11, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, (i12 & 2) != 0 ? kotlin.collections.u.n() : list);
    }
}
