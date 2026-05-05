package ce0;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import l6.i;
import l6.x;

/* JADX INFO: compiled from: DImens.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001e\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u0017\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0004\"\u0017\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0004\"\u0017\u0010\u001f\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\t\u0010\u001e\"\u0017\u0010!\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b\u000f\u0010\u001e\"\u0017\u0010$\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001e\"\u0017\u0010'\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b&\u0010\u001e\"\u0017\u0010(\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b\u0018\u0010\u001e\"\u0017\u0010*\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b \u0010\u001e\"\u0017\u0010+\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b\u0001\u0010\u001e\"\u0017\u0010,\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\"\u0010\u001e\"\u0017\u0010-\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u0012\u0010\u001e\"\u0017\u0010.\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u0006\u0010\u001e\"\u0017\u00100\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b/\u0010\u001d\u001a\u0004\b%\u0010\u001e\"\u0017\u00102\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b1\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e\"\u0017\u00104\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b3\u0010\u001d\u001a\u0004\b\f\u0010\u001e\"\u0017\u00106\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b5\u0010\u001d\u001a\u0004\b)\u0010\u001e\"\u0017\u00108\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b7\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u00069"}, d2 = {"Ll6/i;", "a", "F", "r", "()F", "radiusXs", "b", "q", "radiusS", "c", "p", "radiusM", "d", "getRadius3Xl", "radius3Xl", "e", "getSpace1x", "space1x", "f", "getSpace2z", "space2z", "g", "getSpace3x", "space3x", "h", "getSpace4x", "space4x", "Ll6/w;", "i", "J", "()J", "fontSizeH1", "j", "fontSizeH3", "k", "m", "lineHeightH1", "l", "o", "lineHeightH3", "letterSpacingH1", "n", "letterSpacingH3", "fontSizeBody", "lineHeightBody", "letterSpacingBody", "fontSizeFootnote1", "s", "lineHeightFootnote1", "t", "letterSpacingFootnote1", "u", "fontSizeH2", "v", "lineHeightH2", "w", "letterSpacingH2", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f12916b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f12917c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f12919e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f12920f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f12915a = i.j(4);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f12918d = i.j(360);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f12921g = i.j(24);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f12922h = i.j(32);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f12923i = x.g(30);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f12924j = x.g(20);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f12925k = x.g(38);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f12926l = x.g(26);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f12927m = x.e(0.3d);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f12928n = x.e(0.2d);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f12929o = x.g(16);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final long f12930p = x.g(24);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final long f12931q = x.e(0.3d);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f12932r = x.g(13);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f12933s = x.g(19);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f12934t = x.e(0.4d);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final long f12935u = x.g(24);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final long f12936v = x.g(32);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final long f12937w = x.e(0.2d);

    static {
        float f11 = 8;
        f12916b = i.j(f11);
        float f12 = 16;
        f12917c = i.j(f12);
        f12919e = i.j(f11);
        f12920f = i.j(f12);
    }

    public static final long a() {
        return f12929o;
    }

    public static final long b() {
        return f12932r;
    }

    public static final long c() {
        return f12923i;
    }

    public static final long d() {
        return f12935u;
    }

    public static final long e() {
        return f12924j;
    }

    public static final long f() {
        return f12931q;
    }

    public static final long g() {
        return f12934t;
    }

    public static final long h() {
        return f12927m;
    }

    public static final long i() {
        return f12937w;
    }

    public static final long j() {
        return f12928n;
    }

    public static final long k() {
        return f12930p;
    }

    public static final long l() {
        return f12933s;
    }

    public static final long m() {
        return f12925k;
    }

    public static final long n() {
        return f12936v;
    }

    public static final long o() {
        return f12926l;
    }

    public static final float p() {
        return f12917c;
    }

    public static final float q() {
        return f12916b;
    }

    public static final float r() {
        return f12915a;
    }
}
