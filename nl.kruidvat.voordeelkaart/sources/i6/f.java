package i6;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LineBreak.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087@\u0018\u0000 \u00192\u00020\u0001:\u0004\u000e\u0019\u001a\u0004B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005R\u0011\u0010\u0015\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u0011\u0010\u0018\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0005\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001b"}, d2 = {"Li6/f;", "", "", "mask", "d", "(I)I", "", "k", "(I)Ljava/lang/String;", "j", "other", "", "e", "(ILjava/lang/Object;)Z", "a", "I", "Li6/f$b;", "g", "strategy", "Li6/f$c;", "h", "strictness", "Li6/f$d;", "i", "wordBreak", "b", "c", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
@y30.b
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f36618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f36619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f36620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f36621f;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int mask;

    /* JADX INFO: renamed from: i6.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\b¨\u0006\r"}, d2 = {"Li6/f$a;", "", "<init>", "()V", "Li6/f;", "Simple", "I", "a", "()I", "getSimple-rAG3T2k$annotations", "Unspecified", "b", "getUnspecified-rAG3T2k$annotations", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return f.f36618c;
        }

        public final int b() {
            return f.f36621f;
        }

        private Companion() {
        }
    }

    static {
        b.Companion companion = b.INSTANCE;
        int iC = companion.c();
        c.Companion companion2 = c.INSTANCE;
        int iC2 = companion2.c();
        d.Companion companion3 = d.INSTANCE;
        f36618c = d(g.e(iC, iC2, companion3.a()));
        f36619d = d(g.e(companion.a(), companion2.b(), companion3.b()));
        f36620e = d(g.e(companion.b(), companion2.d(), companion3.a()));
        f36621f = d(0);
    }

    private /* synthetic */ f(int i11) {
        this.mask = i11;
    }

    public static final /* synthetic */ f c(int i11) {
        return new f(i11);
    }

    public static boolean e(int i11, Object obj) {
        return (obj instanceof f) && i11 == ((f) obj).getMask();
    }

    public static final boolean f(int i11, int i12) {
        return i11 == i12;
    }

    public static final int g(int i11) {
        return b.d(g.f(i11));
    }

    public static final int h(int i11) {
        return c.e(g.g(i11));
    }

    public static final int i(int i11) {
        return d.c(g.h(i11));
    }

    public static int j(int i11) {
        return Integer.hashCode(i11);
    }

    public static String k(int i11) {
        return "LineBreak(strategy=" + ((Object) b.f(g(i11))) + ", strictness=" + ((Object) c.g(h(i11))) + ", wordBreak=" + ((Object) d.e(i(i11))) + ')';
    }

    public boolean equals(Object obj) {
        return e(this.mask, obj);
    }

    public int hashCode() {
        return j(this.mask);
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final /* synthetic */ int getMask() {
        return this.mask;
    }

    public String toString() {
        return k(this.mask);
    }

    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\n"}, d2 = {"Li6/f$b;", "", "", "value", "d", "(I)I", "", "f", "(I)Ljava/lang/String;", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @y30.b
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f36624b = d(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f36625c = d(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f36626d = d(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f36627e = d(0);

        /* JADX INFO: renamed from: i6.f$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: LineBreak.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Li6/f$b$a;", "", "<init>", "()V", "Li6/f$b;", "Simple", "I", "c", "()I", "HighQuality", "b", "Balanced", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return b.f36626d;
            }

            public final int b() {
                return b.f36625c;
            }

            public final int c() {
                return b.f36624b;
            }

            private Companion() {
            }
        }

        public static final boolean e(int i11, int i12) {
            return i11 == i12;
        }

        public static String f(int i11) {
            return e(i11, f36624b) ? "Strategy.Simple" : e(i11, f36625c) ? "Strategy.HighQuality" : e(i11, f36626d) ? "Strategy.Balanced" : e(i11, f36627e) ? "Strategy.Unspecified" : "Invalid";
        }

        public static int d(int i11) {
            return i11;
        }
    }

    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\n"}, d2 = {"Li6/f$c;", "", "", "value", "e", "(I)I", "", "g", "(I)Ljava/lang/String;", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @y30.b
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f36629b = e(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f36630c = e(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f36631d = e(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f36632e = e(4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f36633f = e(0);

        /* JADX INFO: renamed from: i6.f$c$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: LineBreak.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Li6/f$c$a;", "", "<init>", "()V", "Li6/f$c;", "Default", "I", "a", "()I", "Loose", "b", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.f21707z2, "c", "Strict", "d", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return c.f36629b;
            }

            public final int b() {
                return c.f36630c;
            }

            public final int c() {
                return c.f36631d;
            }

            public final int d() {
                return c.f36632e;
            }

            private Companion() {
            }
        }

        public static final boolean f(int i11, int i12) {
            return i11 == i12;
        }

        public static String g(int i11) {
            return f(i11, f36629b) ? "Strictness.None" : f(i11, f36630c) ? "Strictness.Loose" : f(i11, f36631d) ? "Strictness.Normal" : f(i11, f36632e) ? "Strictness.Strict" : f(i11, f36633f) ? "Strictness.Unspecified" : "Invalid";
        }

        public static int e(int i11) {
            return i11;
        }
    }

    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\n"}, d2 = {"Li6/f$d;", "", "", "value", "c", "(I)I", "", "e", "(I)Ljava/lang/String;", "a", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    @y30.b
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final int f36635b = c(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f36636c = c(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f36637d = c(0);

        /* JADX INFO: renamed from: i6.f$d$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: LineBreak.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Li6/f$d$a;", "", "<init>", "()V", "Li6/f$d;", "Default", "I", "a", "()I", "Phrase", "b", "ui-text"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final int a() {
                return d.f36635b;
            }

            public final int b() {
                return d.f36636c;
            }

            private Companion() {
            }
        }

        public static final boolean d(int i11, int i12) {
            return i11 == i12;
        }

        public static String e(int i11) {
            return d(i11, f36635b) ? "WordBreak.None" : d(i11, f36636c) ? "WordBreak.Phrase" : d(i11, f36637d) ? "WordBreak.Unspecified" : "Invalid";
        }

        public static int c(int i11) {
            return i11;
        }
    }

    public static int d(int i11) {
        return i11;
    }
}
