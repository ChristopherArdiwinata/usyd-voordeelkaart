package org.jsoup.nodes;

import java.util.Objects;

/* JADX INFO: compiled from: Range.java */
/* JADX INFO: loaded from: classes6.dex */
public class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b f58791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final y f58792d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f58793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f58794b;

    /* JADX INFO: compiled from: Range.java */
    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final a f58795c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final y f58796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f58797b;

        static {
            y yVar = y.f58792d;
            f58795c = new a(yVar, yVar);
        }

        public a(y yVar, y yVar2) {
            this.f58796a = yVar;
            this.f58797b = yVar2;
        }

        public y a() {
            return this.f58796a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f58796a.equals(aVar.f58796a)) {
                return this.f58797b.equals(aVar.f58797b);
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(this.f58796a, this.f58797b);
        }

        public String toString() {
            StringBuilder sbE = aj0.t.e();
            sbE.append(this.f58796a);
            sbE.append('=');
            sbE.append(this.f58797b);
            return aj0.t.v(sbE);
        }
    }

    /* JADX INFO: compiled from: Range.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f58798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f58799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f58800c;

        public b(int i11, int i12, int i13) {
            this.f58798a = i11;
            this.f58799b = i12;
            this.f58800c = i13;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                b bVar = (b) obj;
                if (this.f58798a == bVar.f58798a && this.f58799b == bVar.f58799b && this.f58800c == bVar.f58800c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Integer.valueOf(this.f58798a), Integer.valueOf(this.f58799b), Integer.valueOf(this.f58800c));
        }

        public String toString() {
            return this.f58799b + "," + this.f58800c + ":" + this.f58798a;
        }
    }

    static {
        b bVar = new b(-1, -1, -1);
        f58791c = bVar;
        f58792d = new y(bVar, bVar);
    }

    public y(b bVar, b bVar2) {
        this.f58793a = bVar;
        this.f58794b = bVar2;
    }

    static y b(t tVar, boolean z11) {
        String str = z11 ? "jsoup.start" : "jsoup.end";
        if (!tVar.C()) {
            return f58792d;
        }
        Object objO = tVar.i().O(str);
        return objO != null ? (y) objO : f58792d;
    }

    public boolean a() {
        return this != f58792d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f58793a.equals(yVar.f58793a)) {
            return this.f58794b.equals(yVar.f58794b);
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.f58793a, this.f58794b);
    }

    public String toString() {
        return this.f58793a + "-" + this.f58794b;
    }
}
