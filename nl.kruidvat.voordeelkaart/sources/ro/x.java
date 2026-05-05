package ro;

import java.io.Serializable;

/* JADX INFO: compiled from: PropertyNamingStrategy.java */
/* JADX INFO: loaded from: classes4.dex */
public class x implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final x f66188a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Deprecated
    public static final x f66189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Deprecated
    public static final x f66190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Deprecated
    public static final x f66191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Deprecated
    public static final x f66192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Deprecated
    public static final x f66193f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Deprecated
    public static final x f66194g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Deprecated
    public static final x f66195h;

    /* JADX INFO: compiled from: PropertyNamingStrategy.java */
    @Deprecated
    public static class a extends d {
        @Override // ro.x.d
        public String e(String str) {
            return d.f(str, '-');
        }
    }

    /* JADX INFO: compiled from: PropertyNamingStrategy.java */
    @Deprecated
    public static class b extends d {
        @Override // ro.x.d
        public String e(String str) {
            return str.toLowerCase();
        }
    }

    /* JADX INFO: compiled from: PropertyNamingStrategy.java */
    @Deprecated
    public static class c extends d {
        @Override // ro.x.d
        public String e(String str) {
            return d.f(str, com.modiface.mfecommon.utils.h.f20778d);
        }
    }

    /* JADX INFO: compiled from: PropertyNamingStrategy.java */
    @Deprecated
    public static abstract class d extends x {
        protected static String f(String str, char c11) {
            int length;
            if (str == null || (length = str.length()) == 0) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder((length >> 1) + length);
            int i11 = 0;
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = str.charAt(i12);
                char lowerCase = Character.toLowerCase(cCharAt);
                if (lowerCase == cCharAt) {
                    if (i11 > 1) {
                        sb2.insert(sb2.length() - 1, c11);
                    }
                    i11 = 0;
                } else {
                    if (i11 == 0 && i12 > 0) {
                        sb2.append(c11);
                    }
                    i11++;
                }
                sb2.append(lowerCase);
            }
            return sb2.toString();
        }

        @Override // ro.x
        public String a(to.q<?> qVar, yo.o oVar, String str) {
            return e(str);
        }

        @Override // ro.x
        public String b(to.q<?> qVar, yo.i iVar, String str) {
            return e(str);
        }

        @Override // ro.x
        public String c(to.q<?> qVar, yo.l lVar, String str) {
            return e(str);
        }

        @Override // ro.x
        public String d(to.q<?> qVar, yo.l lVar, String str) {
            return e(str);
        }

        public abstract String e(String str);
    }

    /* JADX INFO: compiled from: PropertyNamingStrategy.java */
    @Deprecated
    public static class e extends d {
        @Override // ro.x.d
        public String e(String str) {
            if (str == null) {
                return str;
            }
            int length = str.length();
            StringBuilder sb2 = new StringBuilder(length * 2);
            int i11 = 0;
            boolean z11 = false;
            for (int i12 = 0; i12 < length; i12++) {
                char cCharAt = str.charAt(i12);
                if (i12 > 0 || cCharAt != '_') {
                    if (Character.isUpperCase(cCharAt)) {
                        if (!z11 && i11 > 0 && sb2.charAt(i11 - 1) != '_') {
                            sb2.append('_');
                            i11++;
                        }
                        cCharAt = Character.toLowerCase(cCharAt);
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    sb2.append(cCharAt);
                    i11++;
                }
            }
            return i11 > 0 ? sb2.toString() : str;
        }
    }

    /* JADX INFO: compiled from: PropertyNamingStrategy.java */
    @Deprecated
    public static class f extends d {
        @Override // ro.x.d
        public String e(String str) {
            char cCharAt;
            char upperCase;
            if (str == null || str.isEmpty() || cCharAt == (upperCase = Character.toUpperCase((cCharAt = str.charAt(0))))) {
                return str;
            }
            StringBuilder sb2 = new StringBuilder(str);
            sb2.setCharAt(0, upperCase);
            return sb2.toString();
        }
    }

    static {
        f fVar = new f();
        f66189b = fVar;
        e eVar = new e();
        f66190c = eVar;
        f66191d = new b();
        f66192e = new a();
        f66193f = new c();
        f66194g = eVar;
        f66195h = fVar;
    }

    public String a(to.q<?> qVar, yo.o oVar, String str) {
        return str;
    }

    public String b(to.q<?> qVar, yo.i iVar, String str) {
        return str;
    }

    public String c(to.q<?> qVar, yo.l lVar, String str) {
        return str;
    }

    public String d(to.q<?> qVar, yo.l lVar, String str) {
        return str;
    }
}
