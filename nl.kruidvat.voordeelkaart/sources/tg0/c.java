package tg0;

import cg0.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.bouncycastle.asn1.t;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Set f73764a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Set f73765b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Set f73766c = new HashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Set f73767d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Set f73768e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Set f73769f = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Set f73770g = new HashSet();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Set f73771h = new HashSet();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Set f73772i = new HashSet();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Set f73773j = new HashSet();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Set f73774k = new HashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static Set f73775l = new HashSet();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static Set f73776m = new HashSet();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Set f73777n = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Map f73778o = new HashMap();

    static {
        f73764a.add("MD5");
        Set set = f73764a;
        t tVar = rf0.a.K;
        set.add(tVar.y());
        f73765b.add("SHA1");
        f73765b.add("SHA-1");
        Set set2 = f73765b;
        t tVar2 = mg0.a.f49856i;
        set2.add(tVar2.y());
        f73766c.add("SHA224");
        f73766c.add("SHA-224");
        Set set3 = f73766c;
        t tVar3 = qf0.a.f63126f;
        set3.add(tVar3.y());
        f73767d.add("SHA256");
        f73767d.add("SHA-256");
        Set set4 = f73767d;
        t tVar4 = qf0.a.f63120c;
        set4.add(tVar4.y());
        f73768e.add("SHA384");
        f73768e.add("SHA-384");
        Set set5 = f73768e;
        t tVar5 = qf0.a.f63122d;
        set5.add(tVar5.y());
        f73769f.add("SHA512");
        f73769f.add("SHA-512");
        Set set6 = f73769f;
        t tVar6 = qf0.a.f63124e;
        set6.add(tVar6.y());
        f73770g.add("SHA512(224)");
        f73770g.add("SHA-512(224)");
        Set set7 = f73770g;
        t tVar7 = qf0.a.f63128g;
        set7.add(tVar7.y());
        f73771h.add("SHA512(256)");
        f73771h.add("SHA-512(256)");
        Set set8 = f73771h;
        t tVar8 = qf0.a.f63130h;
        set8.add(tVar8.y());
        f73772i.add("SHA3-224");
        Set set9 = f73772i;
        t tVar9 = qf0.a.f63132i;
        set9.add(tVar9.y());
        f73773j.add("SHA3-256");
        Set set10 = f73773j;
        t tVar10 = qf0.a.f63134j;
        set10.add(tVar10.y());
        f73774k.add("SHA3-384");
        Set set11 = f73774k;
        t tVar11 = qf0.a.f63136k;
        set11.add(tVar11.y());
        f73775l.add("SHA3-512");
        Set set12 = f73775l;
        t tVar12 = qf0.a.f63138l;
        set12.add(tVar12.y());
        f73776m.add("SHAKE128");
        Set set13 = f73776m;
        t tVar13 = qf0.a.f63140m;
        set13.add(tVar13.y());
        f73777n.add("SHAKE256");
        Set set14 = f73777n;
        t tVar14 = qf0.a.f63142n;
        set14.add(tVar14.y());
        f73778o.put("MD5", tVar);
        f73778o.put(tVar.y(), tVar);
        f73778o.put("SHA1", tVar2);
        f73778o.put("SHA-1", tVar2);
        f73778o.put(tVar2.y(), tVar2);
        f73778o.put("SHA224", tVar3);
        f73778o.put("SHA-224", tVar3);
        f73778o.put(tVar3.y(), tVar3);
        f73778o.put("SHA256", tVar4);
        f73778o.put("SHA-256", tVar4);
        f73778o.put(tVar4.y(), tVar4);
        f73778o.put("SHA384", tVar5);
        f73778o.put("SHA-384", tVar5);
        f73778o.put(tVar5.y(), tVar5);
        f73778o.put("SHA512", tVar6);
        f73778o.put("SHA-512", tVar6);
        f73778o.put(tVar6.y(), tVar6);
        f73778o.put("SHA512(224)", tVar7);
        f73778o.put("SHA-512(224)", tVar7);
        f73778o.put(tVar7.y(), tVar7);
        f73778o.put("SHA512(256)", tVar8);
        f73778o.put("SHA-512(256)", tVar8);
        f73778o.put(tVar8.y(), tVar8);
        f73778o.put("SHA3-224", tVar9);
        f73778o.put(tVar9.y(), tVar9);
        f73778o.put("SHA3-256", tVar10);
        f73778o.put(tVar10.y(), tVar10);
        f73778o.put("SHA3-384", tVar11);
        f73778o.put(tVar11.y(), tVar11);
        f73778o.put("SHA3-512", tVar12);
        f73778o.put(tVar12.y(), tVar12);
        f73778o.put("SHAKE128", tVar13);
        f73778o.put(tVar13.y(), tVar13);
        f73778o.put("SHAKE256", tVar14);
        f73778o.put(tVar14.y(), tVar14);
    }

    public static j a(String str) {
        String strG = ti0.j.g(str);
        if (f73765b.contains(strG)) {
            return jg0.a.b();
        }
        if (f73764a.contains(strG)) {
            return jg0.a.a();
        }
        if (f73766c.contains(strG)) {
            return jg0.a.c();
        }
        if (f73767d.contains(strG)) {
            return jg0.a.d();
        }
        if (f73768e.contains(strG)) {
            return jg0.a.e();
        }
        if (f73769f.contains(strG)) {
            return jg0.a.j();
        }
        if (f73770g.contains(strG)) {
            return jg0.a.k();
        }
        if (f73771h.contains(strG)) {
            return jg0.a.l();
        }
        if (f73772i.contains(strG)) {
            return jg0.a.f();
        }
        if (f73773j.contains(strG)) {
            return jg0.a.g();
        }
        if (f73774k.contains(strG)) {
            return jg0.a.h();
        }
        if (f73775l.contains(strG)) {
            return jg0.a.i();
        }
        if (f73776m.contains(strG)) {
            return jg0.a.m();
        }
        if (f73777n.contains(strG)) {
            return jg0.a.n();
        }
        return null;
    }

    public static boolean b(String str, String str2) {
        if (f73765b.contains(str) && f73765b.contains(str2)) {
            return true;
        }
        if (f73766c.contains(str) && f73766c.contains(str2)) {
            return true;
        }
        if (f73767d.contains(str) && f73767d.contains(str2)) {
            return true;
        }
        if (f73768e.contains(str) && f73768e.contains(str2)) {
            return true;
        }
        if (f73769f.contains(str) && f73769f.contains(str2)) {
            return true;
        }
        if (f73770g.contains(str) && f73770g.contains(str2)) {
            return true;
        }
        if (f73771h.contains(str) && f73771h.contains(str2)) {
            return true;
        }
        if (f73772i.contains(str) && f73772i.contains(str2)) {
            return true;
        }
        if (f73773j.contains(str) && f73773j.contains(str2)) {
            return true;
        }
        if (f73774k.contains(str) && f73774k.contains(str2)) {
            return true;
        }
        if (f73775l.contains(str) && f73775l.contains(str2)) {
            return true;
        }
        return f73764a.contains(str) && f73764a.contains(str2);
    }
}
