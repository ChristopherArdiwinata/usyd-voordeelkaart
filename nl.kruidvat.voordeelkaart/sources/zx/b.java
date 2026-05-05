package zx;

import com.adyen.threeds2.R;
import java.util.HashMap;

/* JADX INFO: compiled from: CharGroup.java */
/* JADX INFO: loaded from: classes4.dex */
class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f93695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f93696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int[] f93697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final HashMap<String, b> f93698f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f93699g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f93700h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f93701i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f93702j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f93703k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f93704l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f93705m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f93706n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int[] f93707o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int[] f93708p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f93709q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f93710r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int[] f93711s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f93712t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final HashMap<String, b> f93713u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f93714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int[] f93715b;

    static {
        int[] iArr = {48, 57};
        f93695c = iArr;
        int[] iArr2 = {9, 10, 12, 13, 32, 32};
        f93696d = iArr2;
        int[] iArr3 = {48, 57, 65, 90, 95, 95, 97, R.styleable.AppCompatTheme_windowFixedWidthMajor};
        f93697e = iArr3;
        HashMap<String, b> map = new HashMap<>();
        f93698f = map;
        map.put("\\d", new b(1, iArr));
        map.put("\\D", new b(-1, iArr));
        map.put("\\s", new b(1, iArr2));
        map.put("\\S", new b(-1, iArr2));
        map.put("\\w", new b(1, iArr3));
        map.put("\\W", new b(-1, iArr3));
        int[] iArr4 = {48, 57, 65, 90, 97, R.styleable.AppCompatTheme_windowFixedWidthMajor};
        f93699g = iArr4;
        int[] iArr5 = {65, 90, 97, R.styleable.AppCompatTheme_windowFixedWidthMajor};
        f93700h = iArr5;
        int[] iArr6 = {0, 127};
        f93701i = iArr6;
        int[] iArr7 = {9, 9, 32, 32};
        f93702j = iArr7;
        int[] iArr8 = {0, 31, 127, 127};
        f93703k = iArr8;
        int[] iArr9 = {48, 57};
        f93704l = iArr9;
        int[] iArr10 = {33, R.styleable.AppCompatTheme_windowNoTitle};
        f93705m = iArr10;
        int[] iArr11 = {97, R.styleable.AppCompatTheme_windowFixedWidthMajor};
        f93706n = iArr11;
        int[] iArr12 = {32, R.styleable.AppCompatTheme_windowNoTitle};
        f93707o = iArr12;
        int[] iArr13 = {33, 47, 58, 64, 91, 96, R.styleable.AppCompatTheme_windowFixedWidthMinor, R.styleable.AppCompatTheme_windowNoTitle};
        f93708p = iArr13;
        int[] iArr14 = {9, 13, 32, 32};
        f93709q = iArr14;
        int[] iArr15 = {65, 90};
        f93710r = iArr15;
        int[] iArr16 = {48, 57, 65, 90, 95, 95, 97, R.styleable.AppCompatTheme_windowFixedWidthMajor};
        f93711s = iArr16;
        int[] iArr17 = {48, 57, 65, 70, 97, 102};
        f93712t = iArr17;
        HashMap<String, b> map2 = new HashMap<>();
        f93713u = map2;
        map2.put("[:alnum:]", new b(1, iArr4));
        map2.put("[:^alnum:]", new b(-1, iArr4));
        map2.put("[:alpha:]", new b(1, iArr5));
        map2.put("[:^alpha:]", new b(-1, iArr5));
        map2.put("[:ascii:]", new b(1, iArr6));
        map2.put("[:^ascii:]", new b(-1, iArr6));
        map2.put("[:blank:]", new b(1, iArr7));
        map2.put("[:^blank:]", new b(-1, iArr7));
        map2.put("[:cntrl:]", new b(1, iArr8));
        map2.put("[:^cntrl:]", new b(-1, iArr8));
        map2.put("[:digit:]", new b(1, iArr9));
        map2.put("[:^digit:]", new b(-1, iArr9));
        map2.put("[:graph:]", new b(1, iArr10));
        map2.put("[:^graph:]", new b(-1, iArr10));
        map2.put("[:lower:]", new b(1, iArr11));
        map2.put("[:^lower:]", new b(-1, iArr11));
        map2.put("[:print:]", new b(1, iArr12));
        map2.put("[:^print:]", new b(-1, iArr12));
        map2.put("[:punct:]", new b(1, iArr13));
        map2.put("[:^punct:]", new b(-1, iArr13));
        map2.put("[:space:]", new b(1, iArr14));
        map2.put("[:^space:]", new b(-1, iArr14));
        map2.put("[:upper:]", new b(1, iArr15));
        map2.put("[:^upper:]", new b(-1, iArr15));
        map2.put("[:word:]", new b(1, iArr16));
        map2.put("[:^word:]", new b(-1, iArr16));
        map2.put("[:xdigit:]", new b(1, iArr17));
        map2.put("[:^xdigit:]", new b(-1, iArr17));
    }

    private b(int i11, int[] iArr) {
        this.f93714a = i11;
        this.f93715b = iArr;
    }
}
