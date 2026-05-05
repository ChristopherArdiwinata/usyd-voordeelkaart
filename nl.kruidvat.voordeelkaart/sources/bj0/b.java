package bj0;

import aj0.f;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.jsoup.nodes.m;

/* JADX INFO: compiled from: Safelist.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<d> f10549a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<d, Set<a>> f10550b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<d, Map<a, C0166b>> f10551c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<d, Map<a, Set<c>>> f10552d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f10553e = false;

    /* JADX INFO: compiled from: Safelist.java */
    static class a extends e {
        a(String str) {
            super(str);
        }

        static a a(String str) {
            return new a(f.a(str));
        }
    }

    /* JADX INFO: renamed from: bj0.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Safelist.java */
    static class C0166b extends e {
    }

    /* JADX INFO: compiled from: Safelist.java */
    static class c extends e {
    }

    /* JADX INFO: compiled from: Safelist.java */
    static class d extends e {
        d(String str) {
            super(str);
        }

        static d a(String str) {
            return new d(f.a(str));
        }
    }

    /* JADX INFO: compiled from: Safelist.java */
    static abstract class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f10554a;

        e(String str) {
            zi0.b.i(str);
            this.f10554a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return Objects.equals(this.f10554a, ((e) obj).f10554a);
        }

        public int hashCode() {
            return this.f10554a.hashCode();
        }

        public String toString() {
            return this.f10554a;
        }
    }

    private static boolean d(String str) {
        return str.startsWith("#") && !str.matches(".*\\s.*");
    }

    public static b e() {
        return new b();
    }

    private boolean g(m mVar, org.jsoup.nodes.a aVar, Set<c> set) {
        String strA = mVar.a(aVar.getKey());
        if (strA.length() == 0) {
            strA = aVar.getValue();
        }
        if (!this.f10553e) {
            aVar.setValue(strA);
        }
        Iterator<c> it = set.iterator();
        while (it.hasNext()) {
            String string = it.next().toString();
            if (!string.equals("#")) {
                if (f.a(strA).startsWith(string + ":")) {
                    return true;
                }
            } else if (d(strA)) {
                return true;
            }
        }
        return false;
    }

    public org.jsoup.nodes.b a(String str) {
        org.jsoup.nodes.b bVar = new org.jsoup.nodes.b();
        d dVarA = d.a(str);
        if (this.f10551c.containsKey(dVarA)) {
            for (Map.Entry<a, C0166b> entry : this.f10551c.get(dVarA).entrySet()) {
                bVar.G(entry.getKey().toString(), entry.getValue().toString());
            }
        }
        return bVar;
    }

    public boolean b(String str, m mVar, org.jsoup.nodes.a aVar) {
        d dVarA = d.a(str);
        a aVarA = a.a(aVar.getKey());
        Set<a> set = this.f10550b.get(dVarA);
        if (set == null || !set.contains(aVarA)) {
            if (this.f10551c.get(dVarA) != null) {
                org.jsoup.nodes.b bVarA = a(str);
                String key = aVar.getKey();
                if (bVarA.t(key)) {
                    return bVarA.p(key).equals(aVar.getValue());
                }
            }
            return !str.equals(":all") && b(":all", mVar, aVar);
        }
        if (this.f10552d.containsKey(dVarA)) {
            Map<a, Set<c>> map = this.f10552d.get(dVarA);
            if (map.containsKey(aVarA) && !g(mVar, aVar, map.get(aVarA))) {
                return false;
            }
        }
        return true;
    }

    public boolean c(String str) {
        return this.f10549a.contains(d.a(str));
    }

    public boolean f() {
        return this.f10553e;
    }
}
