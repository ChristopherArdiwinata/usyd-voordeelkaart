package aj0;

import aj0.t;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.regex.Pattern;
import java.util.stream.Collector;

/* JADX INFO: compiled from: StringUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f2381a = {"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Pattern f2382b = Pattern.compile("^/(?>(?>\\.\\.?/)+)");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f2383c = Pattern.compile("^[a-zA-Z][a-zA-Z0-9+-.]*:");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f2384d = Pattern.compile("[\\x00-\\x1f]*");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n<StringBuilder> f2385e = new n<>(new Supplier() { // from class: aj0.o
        @Override // java.util.function.Supplier
        public final Object get() {
            return t.c();
        }
    });

    /* JADX INFO: compiled from: StringUtil.java */
    public static class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f2387b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        StringBuilder f2386a = t.e();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f2388c = true;

        public a(String str) {
            this.f2387b = str;
        }

        public a a(Object obj) {
            zi0.b.i(this.f2386a);
            if (!this.f2388c) {
                this.f2386a.append(this.f2387b);
            }
            this.f2386a.append(obj);
            this.f2388c = false;
            return this;
        }

        public a b(Object obj) {
            zi0.b.i(this.f2386a);
            this.f2386a.append(obj);
            return this;
        }

        public String c() {
            String strV = t.v(this.f2386a);
            this.f2386a = null;
            return strV;
        }
    }

    public static /* synthetic */ a a(a aVar, a aVar2) {
        aVar.b(aVar2.c());
        return aVar;
    }

    public static /* synthetic */ a b(String str) {
        return new a(str);
    }

    public static /* synthetic */ StringBuilder c() {
        return new StringBuilder(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT);
    }

    public static void d(StringBuilder sb2, String str, boolean z11) {
        int length = str.length();
        int iCharCount = 0;
        boolean z12 = false;
        boolean z13 = false;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (h(iCodePointAt)) {
                if ((!z11 || z12) && !z13) {
                    sb2.append(' ');
                    z13 = true;
                }
            } else if (!m(iCodePointAt)) {
                sb2.appendCodePoint(iCodePointAt);
                z13 = false;
                z12 = true;
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
    }

    public static StringBuilder e() {
        return f2385e.b();
    }

    public static boolean f(String str, String... strArr) {
        for (String str2 : strArr) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str, String[] strArr) {
        return Arrays.binarySearch(strArr, str) >= 0;
    }

    public static boolean h(int i11) {
        return i11 == 32 || i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13 || i11 == 160;
    }

    public static boolean i(char c11) {
        if (c11 < 'a' || c11 > 'z') {
            return c11 >= 'A' && c11 <= 'Z';
        }
        return true;
    }

    public static boolean j(String str) {
        if (str != null && !str.isEmpty()) {
            int length = str.length();
            for (int i11 = 0; i11 < length; i11++) {
                if (!o(str.codePointAt(i11))) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean k(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    public static boolean l(char c11) {
        if (k(c11)) {
            return true;
        }
        if (c11 < 'a' || c11 > 'f') {
            return c11 >= 'A' && c11 <= 'F';
        }
        return true;
    }

    public static boolean m(int i11) {
        return i11 == 8203 || i11 == 173;
    }

    public static boolean n(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        int length = str.length();
        for (int i11 = 0; i11 < length; i11++) {
            if (!k(str.charAt(i11))) {
                return false;
            }
        }
        return true;
    }

    public static boolean o(int i11) {
        return i11 == 32 || i11 == 9 || i11 == 10 || i11 == 12 || i11 == 13;
    }

    public static String p(Collection<?> collection, String str) {
        return q(collection.iterator(), str);
    }

    public static String q(Iterator<?> it, String str) {
        if (!it.hasNext()) {
            return "";
        }
        String string = it.next().toString();
        if (!it.hasNext()) {
            return string;
        }
        a aVar = new a(str);
        aVar.a(string);
        while (it.hasNext()) {
            aVar.a(it.next());
        }
        return aVar.c();
    }

    public static String r(String[] strArr, String str) {
        return p(Arrays.asList(strArr), str);
    }

    public static Collector<CharSequence, ?, String> s(final String str) {
        return Collector.of(new Supplier() { // from class: aj0.p
            @Override // java.util.function.Supplier
            public final Object get() {
                return t.b(str);
            }
        }, new BiConsumer() { // from class: aj0.q
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                ((t.a) obj).a((CharSequence) obj2);
            }
        }, new BinaryOperator() { // from class: aj0.r
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return t.a((t.a) obj, (t.a) obj2);
            }
        }, new Function() { // from class: aj0.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((t.a) obj).c();
            }
        }, new Collector.Characteristics[0]);
    }

    public static String t(String str) {
        StringBuilder sbE = e();
        d(sbE, str, false);
        return v(sbE);
    }

    public static String u(int i11, int i12) {
        zi0.b.d(i11 >= 0, "width must be >= 0");
        zi0.b.c(i12 >= -1);
        if (i12 != -1) {
            i11 = Math.min(i11, i12);
        }
        String[] strArr = f2381a;
        if (i11 < strArr.length) {
            return strArr[i11];
        }
        char[] cArr = new char[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            cArr[i13] = ' ';
        }
        return String.valueOf(cArr);
    }

    public static String v(StringBuilder sb2) {
        zi0.b.i(sb2);
        String string = sb2.toString();
        w(sb2);
        return string;
    }

    public static void w(StringBuilder sb2) {
        if (sb2.length() <= 8192) {
            sb2.delete(0, sb2.length());
            f2385e.d(sb2);
        }
    }

    public static String x(String str, String str2) {
        String strZ = z(str);
        String strZ2 = z(str2);
        try {
            try {
                return y(new URL(strZ), strZ2).toExternalForm();
            } catch (MalformedURLException unused) {
                return new URL(strZ2).toExternalForm();
            }
        } catch (MalformedURLException unused2) {
            return f2383c.matcher(strZ2).find() ? strZ2 : "";
        }
    }

    public static URL y(URL url, String str) throws MalformedURLException {
        String strZ = z(str);
        if (strZ.startsWith("?")) {
            strZ = url.getPath() + strZ;
        }
        URL url2 = new URL(url, strZ);
        String strReplaceFirst = f2382b.matcher(url2.getFile()).replaceFirst("/");
        if (url2.getRef() != null) {
            strReplaceFirst = strReplaceFirst + "#" + url2.getRef();
        }
        return new URL(url2.getProtocol(), url2.getHost(), url2.getPort(), strReplaceFirst);
    }

    private static String z(String str) {
        return f2384d.matcher(str).replaceAll("");
    }
}
