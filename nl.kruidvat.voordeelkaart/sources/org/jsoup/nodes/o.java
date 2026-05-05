package org.jsoup.nodes;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.function.Supplier;
import org.jsoup.nodes.f;
import org.jsoup.nodes.o;

/* JADX INFO: compiled from: Entities.java */
/* JADX INFO: loaded from: classes6.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char[] f58766a = {',', ';'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HashMap<String, String> f58767b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ArrayList<String> f58768c = new ArrayList<>(106);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<char[]> f58769d = new aj0.m(new Supplier() { // from class: org.jsoup.nodes.n
        @Override // java.util.function.Supplier
        public final Object get() {
            return o.a();
        }
    });

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ThreadLocal<CharsetEncoder> f58770e = new ThreadLocal<>();

    /* JADX INFO: compiled from: Entities.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f58771a;

        static {
            int[] iArr = new int[b.values().length];
            f58771a = iArr;
            try {
                iArr[b.ascii.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58771a[b.utf.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: compiled from: Entities.java */
    enum b {
        ascii,
        utf,
        fallback;

        static b b(String str) {
            return str.equals("US-ASCII") ? ascii : str.startsWith("UTF-") ? utf : fallback;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 org.jsoup.nodes.o$c, still in use, count: 1, list:
      (r0v1 org.jsoup.nodes.o$c) from 0x0033: IGET (r0v1 org.jsoup.nodes.o$c) A[WRAPPED] (LINE:52) org.jsoup.nodes.o.c.nameKeys java.lang.String[]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:99)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:98)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:252)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:180)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: Entities.java */
    public static final class c {
        xhtml(q.f58772a, 4),
        base(q.f58773b, 106),
        extended(q.f58774c, 2125);

        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        static {
            Collections.addAll(o.f58768c, new c(q.f58773b, 106).nameKeys);
            o.f58768c.sort(new Comparator() { // from class: org.jsoup.nodes.p
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return o.c.a((String) obj, (String) obj2);
                }
            });
        }

        private c(String str, int i11) {
            o.q(this, str, i11);
        }

        public static /* synthetic */ int a(String str, String str2) {
            return str2.length() - str.length();
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        int n(String str) {
            int iBinarySearch = Arrays.binarySearch(this.nameKeys, str);
            if (iBinarySearch >= 0) {
                return this.codeVals[iBinarySearch];
            }
            return -1;
        }

        String o(int i11) {
            int iBinarySearch = Arrays.binarySearch(this.codeKeys, i11);
            if (iBinarySearch < 0) {
                return "";
            }
            String[] strArr = this.nameVals;
            if (iBinarySearch < strArr.length - 1) {
                int i12 = iBinarySearch + 1;
                if (this.codeKeys[i12] == i11) {
                    return strArr[i12];
                }
            }
            return strArr[iBinarySearch];
        }
    }

    public static /* synthetic */ char[] a() {
        return new char[2];
    }

    private static void d(aj0.g gVar, int i11, c cVar) {
        if ((i11 & 2) == 0 || (i11 & 1) == 0) {
            gVar.a('\'');
        } else if (cVar == c.xhtml) {
            gVar.b("&#x27;");
        } else {
            gVar.b("&apos;");
        }
    }

    private static void e(aj0.g gVar, c cVar, int i11) {
        String strO = cVar.o(i11);
        if ("".equals(strO)) {
            gVar.b("&#x").b(Integer.toHexString(i11)).a(';');
        } else {
            gVar.a('&').b(strO).a(';');
        }
    }

    private static void f(int i11, aj0.g gVar, int i12, c cVar, b bVar, CharsetEncoder charsetEncoder) {
        if (c.xhtml != cVar || p(i11)) {
            char c11 = (char) i11;
            if (i11 >= 65536) {
                if (!h(bVar, c11, charsetEncoder)) {
                    e(gVar, cVar, i11);
                    return;
                } else {
                    char[] cArr = f58769d.get();
                    gVar.c(cArr, 0, Character.toChars(i11, cArr, 0));
                    return;
                }
            }
            if (c11 == '\t' || c11 == '\n' || c11 == '\r') {
                gVar.a(c11);
                return;
            }
            if (c11 == '\"') {
                if ((i12 & 2) != 0) {
                    gVar.b("&quot;");
                    return;
                } else {
                    gVar.a(c11);
                    return;
                }
            }
            if (c11 == '<') {
                gVar.b("&lt;");
                return;
            }
            if (c11 == '>') {
                gVar.b("&gt;");
                return;
            }
            if (c11 == 160) {
                g(gVar, cVar);
                return;
            }
            if (c11 == '&') {
                gVar.b("&amp;");
                return;
            }
            if (c11 == '\'') {
                d(gVar, i12, cVar);
            } else if (c11 < ' ' || !h(bVar, c11, charsetEncoder)) {
                e(gVar, cVar, i11);
            } else {
                gVar.a(c11);
            }
        }
    }

    private static void g(aj0.g gVar, c cVar) {
        if (cVar != c.xhtml) {
            gVar.b("&nbsp;");
        } else {
            gVar.b("&#xa0;");
        }
    }

    private static boolean h(b bVar, char c11, CharsetEncoder charsetEncoder) {
        int i11 = a.f58771a[bVar.ordinal()];
        return i11 != 1 ? i11 != 2 ? charsetEncoder.canEncode(c11) : c11 < 55296 || c11 >= 57344 : c11 < 128;
    }

    public static int i(String str, int[] iArr) {
        String str2 = f58767b.get(str);
        if (str2 != null) {
            iArr[0] = str2.codePointAt(0);
            iArr[1] = str2.codePointAt(1);
            return 2;
        }
        int iN = c.extended.n(str);
        if (iN == -1) {
            return 0;
        }
        iArr[0] = iN;
        return 1;
    }

    private static void j(String str, aj0.g gVar, c cVar, Charset charset, int i11) {
        boolean z11;
        aj0.g gVar2;
        boolean z12;
        c cVar2;
        boolean z13;
        int i12;
        b bVarB = b.b(charset.name());
        CharsetEncoder charsetEncoderK = k(charset);
        int length = str.length();
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        int iCharCount = 0;
        while (iCharCount < length) {
            boolean z17 = z14;
            int iCodePointAt = str.codePointAt(iCharCount);
            if ((i11 & 4) != 0) {
                z11 = true;
                if (aj0.t.o(iCodePointAt)) {
                    if (((i11 & 8) != 0 && !z15) || z16) {
                        z11 = z15;
                        gVar2 = gVar;
                        z12 = z17;
                    } else if ((i11 & 16) != 0) {
                        boolean z18 = z15;
                        gVar2 = gVar;
                        z12 = true;
                        z11 = z18;
                    } else {
                        gVar.a(' ');
                        boolean z19 = z15;
                        gVar2 = gVar;
                        z12 = z17;
                        cVar2 = cVar;
                        z13 = true;
                        z11 = z19;
                        i12 = i11;
                        iCharCount += Character.charCount(iCodePointAt);
                        z14 = z12;
                        gVar = gVar2;
                        i11 = i12;
                        z15 = z11;
                        z16 = z13;
                        cVar = cVar2;
                    }
                    cVar2 = cVar;
                    z13 = z16;
                    i12 = i11;
                    iCharCount += Character.charCount(iCodePointAt);
                    z14 = z12;
                    gVar = gVar2;
                    i11 = i12;
                    z15 = z11;
                    z16 = z13;
                    cVar = cVar2;
                } else if (z17) {
                    gVar.a(' ');
                    gVar2 = gVar;
                    cVar2 = cVar;
                    i12 = i11;
                    z12 = false;
                    z13 = false;
                } else {
                    gVar2 = gVar;
                    i12 = i11;
                    z12 = z17;
                    cVar2 = cVar;
                    z13 = false;
                }
            } else {
                z11 = z15;
                gVar2 = gVar;
                z12 = z17;
                cVar2 = cVar;
                z13 = z16;
                i12 = i11;
            }
            f(iCodePointAt, gVar2, i12, cVar2, bVarB, charsetEncoderK);
            iCharCount += Character.charCount(iCodePointAt);
            z14 = z12;
            gVar = gVar2;
            i11 = i12;
            z15 = z11;
            z16 = z13;
            cVar = cVar2;
        }
    }

    private static CharsetEncoder k(Charset charset) {
        ThreadLocal<CharsetEncoder> threadLocal = f58770e;
        CharsetEncoder charsetEncoder = threadLocal.get();
        if (charsetEncoder != null && charsetEncoder.charset().equals(charset)) {
            return charsetEncoder;
        }
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        threadLocal.set(charsetEncoderNewEncoder);
        return charsetEncoderNewEncoder;
    }

    static void l(aj0.g gVar, String str, f.a aVar, int i11) {
        j(str, gVar, aVar.e(), aVar.a(), i11);
    }

    public static String m(String str) {
        for (String str2 : f58768c) {
            if (str.startsWith(str2)) {
                return str2;
            }
        }
        return "";
    }

    public static boolean n(String str) {
        return c.base.n(str) != -1;
    }

    public static boolean o(String str) {
        return c.extended.n(str) != -1;
    }

    private static boolean p(int i11) {
        if (i11 == 9 || i11 == 10 || i11 == 13) {
            return true;
        }
        if (i11 >= 32 && i11 <= 55295) {
            return true;
        }
        if (i11 < 57344 || i11 > 65533) {
            return i11 >= 65536 && i11 <= 1114111;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void q(c cVar, String str, int i11) {
        int i12;
        cVar.nameKeys = new String[i11];
        cVar.codeVals = new int[i11];
        cVar.codeKeys = new int[i11];
        cVar.nameVals = new String[i11];
        org.jsoup.parser.l lVar = new org.jsoup.parser.l(str);
        int i13 = 0;
        while (!lVar.T1()) {
            try {
                String strT0 = lVar.T0('=');
                lVar.I();
                int i14 = Integer.parseInt(lVar.X0(f58766a), 36);
                char cR1 = lVar.R1();
                lVar.I();
                if (cR1 == ',') {
                    i12 = Integer.parseInt(lVar.T0(';'), 36);
                    lVar.I();
                } else {
                    i12 = -1;
                }
                int i15 = Integer.parseInt(lVar.T0('&'), 36);
                lVar.I();
                cVar.nameKeys[i13] = strT0;
                cVar.codeVals[i13] = i14;
                cVar.codeKeys[i15] = i14;
                cVar.nameVals[i15] = strT0;
                if (i12 != -1) {
                    f58767b.put(strT0, new String(new int[]{i14, i12}, 0, 2));
                }
                i13++;
            } catch (Throwable th2) {
                try {
                    lVar.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        zi0.b.d(i13 == i11, "Unexpected count of entities loaded");
        lVar.close();
    }
}
