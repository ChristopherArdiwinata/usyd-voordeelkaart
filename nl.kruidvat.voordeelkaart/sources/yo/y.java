package yo;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import so.f;
import yo.a;

/* JADX INFO: compiled from: DefaultAccessorNamingStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public class y extends yo.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final to.q<?> f91075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final d f91076b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final boolean f91077c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final boolean f91078d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final String f91079e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final String f91080f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final String f91081g;

    /* JADX INFO: compiled from: DefaultAccessorNamingStrategy.java */
    public interface a {
    }

    /* JADX INFO: compiled from: DefaultAccessorNamingStrategy.java */
    public static class b extends a.AbstractC1331a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final String f91082a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final String f91083b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        protected final String f91084c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        protected final String f91085d;

        public b() {
            this("set", "with", "get", "is", null);
        }

        @Override // yo.a.AbstractC1331a
        public yo.a a(to.q<?> qVar, d dVar, ro.c cVar) {
            ro.b bVarG = qVar.D() ? qVar.g() : null;
            f.a aVarG = bVarG != null ? bVarG.G(dVar) : null;
            return new y(qVar, dVar, aVarG == null ? this.f91083b : aVarG.f69267b, this.f91084c, this.f91085d, null);
        }

        @Override // yo.a.AbstractC1331a
        public yo.a b(to.q<?> qVar, d dVar) {
            return new y(qVar, dVar, this.f91082a, this.f91084c, this.f91085d, null);
        }

        @Override // yo.a.AbstractC1331a
        public yo.a c(to.q<?> qVar, d dVar) {
            return new c(qVar, dVar);
        }

        protected b(String str, String str2, String str3, String str4, a aVar) {
            this.f91082a = str;
            this.f91083b = str2;
            this.f91084c = str3;
            this.f91085d = str4;
        }
    }

    /* JADX INFO: compiled from: DefaultAccessorNamingStrategy.java */
    public static class c extends y {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        protected final Set<String> f91086h;

        public c(to.q<?> qVar, d dVar) {
            super(qVar, dVar, null, "get", "is", null);
            String[] strArrB = zo.a.b(dVar.e());
            this.f91086h = strArrB == null ? Collections.EMPTY_SET : new HashSet(Arrays.asList(strArrB));
        }

        @Override // yo.y, yo.a
        public String c(l lVar, String str) {
            return this.f91086h.contains(str) ? str : super.c(lVar, str);
        }
    }

    protected y(to.q<?> qVar, d dVar, String str, String str2, String str3, a aVar) {
        this.f91075a = qVar;
        this.f91076b = dVar;
        this.f91077c = qVar.E(ro.q.USE_STD_BEAN_NAMING);
        this.f91078d = qVar.E(ro.q.ALLOW_IS_GETTERS_FOR_NON_BOOLEAN);
        this.f91081g = str;
        this.f91079e = str2;
        this.f91080f = str3;
    }

    private boolean e(ro.k kVar) {
        if (kVar.d()) {
            kVar = kVar.c();
        }
        return kVar.z(Boolean.TYPE) || kVar.z(Boolean.class) || kVar.z(AtomicBoolean.class);
    }

    @Override // yo.a
    public String a(l lVar, String str) {
        if (this.f91080f == null) {
            return null;
        }
        if ((this.f91078d || e(lVar.f())) && str.startsWith(this.f91080f)) {
            return this.f91077c ? i(str, this.f91080f.length()) : h(str, this.f91080f.length());
        }
        return null;
    }

    @Override // yo.a
    public String b(l lVar, String str) {
        String str2 = this.f91081g;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        return this.f91077c ? i(str, this.f91081g.length()) : h(str, this.f91081g.length());
    }

    @Override // yo.a
    public String c(l lVar, String str) {
        String str2 = this.f91079e;
        if (str2 == null || !str.startsWith(str2)) {
            return null;
        }
        if ("getCallbacks".equals(str)) {
            if (f(lVar)) {
                return null;
            }
        } else if ("getMetaClass".equals(str) && g(lVar)) {
            return null;
        }
        return this.f91077c ? i(str, this.f91079e.length()) : h(str, this.f91079e.length());
    }

    protected boolean f(l lVar) {
        Class<?> clsE = lVar.e();
        if (clsE.isArray()) {
            String name = clsE.getComponentType().getName();
            if (name.contains(".cglib")) {
                return name.startsWith("net.sf.cglib") || name.startsWith("org.hibernate.repackage.cglib") || name.startsWith("org.springframework.cglib");
            }
        }
        return false;
    }

    protected boolean g(l lVar) {
        return lVar.e().getName().startsWith("groovy.lang");
    }

    protected String h(String str, int i11) {
        int length = str.length();
        if (length == i11) {
            return null;
        }
        char cCharAt = str.charAt(i11);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i11);
        }
        StringBuilder sb2 = new StringBuilder(length - i11);
        sb2.append(lowerCase);
        while (true) {
            i11++;
            if (i11 >= length) {
                break;
            }
            char cCharAt2 = str.charAt(i11);
            char lowerCase2 = Character.toLowerCase(cCharAt2);
            if (cCharAt2 == lowerCase2) {
                sb2.append((CharSequence) str, i11, length);
                break;
            }
            sb2.append(lowerCase2);
        }
        return sb2.toString();
    }

    protected String i(String str, int i11) {
        int length = str.length();
        if (length == i11) {
            return null;
        }
        char cCharAt = str.charAt(i11);
        char lowerCase = Character.toLowerCase(cCharAt);
        if (cCharAt == lowerCase) {
            return str.substring(i11);
        }
        int i12 = i11 + 1;
        if (i12 < length && Character.isUpperCase(str.charAt(i12))) {
            return str.substring(i11);
        }
        StringBuilder sb2 = new StringBuilder(length - i11);
        sb2.append(lowerCase);
        sb2.append((CharSequence) str, i12, length);
        return sb2.toString();
    }

    @Override // yo.a
    public String d(i iVar, String str) {
        return str;
    }
}
