package b60;

import com.modiface.mfecommon.utils.h;

/* JADX INFO: compiled from: JvmClassName.java */
/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t50.c f9819b;

    private d(String str) {
        if (str == null) {
            a(7);
        }
        this.f9818a = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void a(int r9) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b60.d.a(int):void");
    }

    public static d b(t50.b bVar) {
        if (bVar == null) {
            a(1);
        }
        return new d(h(bVar));
    }

    public static d c(t50.c cVar) {
        if (cVar == null) {
            a(4);
        }
        d dVar = new d(cVar.a().replace(h.f20778d, '/'));
        dVar.f9819b = cVar;
        return dVar;
    }

    public static d d(String str) {
        if (str == null) {
            a(0);
        }
        return new d(str);
    }

    public static String h(t50.b bVar) {
        if (bVar == null) {
            a(2);
        }
        t50.c cVarF = bVar.f();
        String strReplace = bVar.g().a().replace(h.f20778d, '$');
        if (!cVarF.c()) {
            strReplace = cVarF.a().replace(h.f20778d, '/') + "/" + strReplace;
        }
        if (strReplace == null) {
            a(3);
        }
        return strReplace;
    }

    public t50.c e() {
        return new t50.c(this.f9818a.replace('/', h.f20778d));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f9818a.equals(((d) obj).f9818a);
    }

    public String f() {
        String str = this.f9818a;
        if (str == null) {
            a(10);
        }
        return str;
    }

    public t50.c g() {
        int iLastIndexOf = this.f9818a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new t50.c(this.f9818a.substring(0, iLastIndexOf).replace('/', h.f20778d));
        }
        t50.c cVar = t50.c.f71093d;
        if (cVar == null) {
            a(9);
        }
        return cVar;
    }

    public int hashCode() {
        return this.f9818a.hashCode();
    }

    public String toString() {
        return this.f9818a;
    }
}
