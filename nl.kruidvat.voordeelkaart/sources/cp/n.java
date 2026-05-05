package cp;

import java.io.IOException;

/* JADX INFO: compiled from: MinimalClassNameIdResolver.java */
/* JADX INFO: loaded from: classes4.dex */
public class n extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final String f21795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final String f21796e;

    protected n(ro.k kVar, hp.p pVar, bp.c cVar) {
        super(kVar, pVar, cVar);
        String name = kVar.q().getName();
        int iLastIndexOf = name.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            this.f21795d = "";
            this.f21796e = ".";
        } else {
            this.f21796e = name.substring(0, iLastIndexOf + 1);
            this.f21795d = name.substring(0, iLastIndexOf);
        }
    }

    public static n j(ro.k kVar, to.q<?> qVar, bp.c cVar) {
        return new n(kVar, qVar.A(), cVar);
    }

    @Override // cp.l, bp.f
    public String a(Object obj) {
        String name = obj.getClass().getName();
        return name.startsWith(this.f21796e) ? name.substring(this.f21796e.length() - 1) : name;
    }

    @Override // cp.l
    protected ro.k h(String str, ro.e eVar) throws IOException {
        if (str.startsWith(".")) {
            StringBuilder sb2 = new StringBuilder(str.length() + this.f21795d.length());
            if (this.f21795d.isEmpty()) {
                sb2.append(str.substring(1));
            } else {
                sb2.append(this.f21795d);
                sb2.append(str);
            }
            str = sb2.toString();
        }
        return super.h(str, eVar);
    }
}
