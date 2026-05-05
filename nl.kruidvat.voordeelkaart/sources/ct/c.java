package ct;

/* JADX INFO: compiled from: CharMatcher.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class c {

    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class a extends c {
        a() {
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final char f22714a;

        b(char c11) {
            this.f22714a = c11;
        }

        @Override // ct.c
        public boolean c(char c11) {
            return c11 == this.f22714a;
        }

        public String toString() {
            return "CharMatcher.is('" + c.e(this.f22714a) + "')";
        }
    }

    /* JADX INFO: renamed from: ct.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CharMatcher.java */
    static abstract class AbstractC0301c extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f22715a;

        AbstractC0301c(String str) {
            this.f22715a = (String) o.n(str);
        }

        public final String toString() {
            return this.f22715a;
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    private static final class d extends AbstractC0301c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final c f22716b = new d();

        private d() {
            super("CharMatcher.none()");
        }

        @Override // ct.c
        public boolean c(char c11) {
            return false;
        }

        @Override // ct.c
        public String f(CharSequence charSequence) {
            return charSequence.toString();
        }
    }

    /* JADX INFO: compiled from: CharMatcher.java */
    static final class e extends AbstractC0301c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final int f22717b = Integer.numberOfLeadingZeros(31);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f22718c = new e();

        e() {
            super("CharMatcher.whitespace()");
        }

        @Override // ct.c
        public boolean c(char c11) {
            return "\u2002\u3000\r\u0085\u200a\u2005\u2000\u3000\u2029\u000b\u3000\u2008\u2003\u205f\u3000\u1680\t \u2006\u2001  \f\u2009\u3000\u2004\u3000\u3000\u2028\n \u3000".charAt((48906 * c11) >>> f22717b) == c11;
        }
    }

    protected c() {
    }

    public static c b(char c11) {
        return new b(c11);
    }

    public static c d() {
        return d.f22716b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(char c11) {
        char[] cArr = new char[6];
        cArr[0] = '\\';
        cArr[1] = 'u';
        cArr[2] = 0;
        cArr[3] = 0;
        cArr[4] = 0;
        cArr[5] = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            cArr[5 - i11] = "0123456789ABCDEF".charAt(c11 & 15);
            c11 = (char) (c11 >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public static c g() {
        return e.f22718c;
    }

    public abstract boolean c(char c11);

    public String f(CharSequence charSequence) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length && c(charSequence.charAt(i11))) {
            i11++;
        }
        int i12 = length - 1;
        while (i12 > i11 && c(charSequence.charAt(i12))) {
            i12--;
        }
        return charSequence.subSequence(i11, i12 + 1).toString();
    }
}
