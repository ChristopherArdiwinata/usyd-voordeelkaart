package e7;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.text.PositionedGlyphs;
import android.graphics.text.TextRunShaper;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import d7.e;
import d7.h;
import f2.c0;
import java.util.List;
import k7.g;

/* JADX INFO: compiled from: TypefaceCompat.java */
/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s f25015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c0<String, Typeface> f25016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Paint f25017c;

    /* JADX INFO: compiled from: TypefaceCompat.java */
    public static class a extends g.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private h.e f25018a;

        public a(h.e eVar) {
            this.f25018a = eVar;
        }

        @Override // k7.g.c
        public void a(int i11) {
            h.e eVar = this.f25018a;
            if (eVar != null) {
                eVar.f(i11);
            }
        }

        @Override // k7.g.c
        public void b(Typeface typeface) {
            h.e eVar = this.f25018a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        ka.a.c("TypefaceCompat static init");
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 31) {
            f25015a = new r();
        } else if (i11 >= 29) {
            f25015a = new q();
        } else if (i11 >= 28) {
            f25015a = new p();
        } else if (i11 >= 26) {
            f25015a = new o();
        } else if (n.k()) {
            f25015a = new n();
        } else {
            f25015a = new m();
        }
        f25016b = new c0<>(16);
        f25017c = null;
        ka.a.f();
    }

    public static Typeface a(Context context, Typeface typeface, int i11) {
        if (context != null) {
            return Typeface.create(typeface, i11);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, g.b[] bVarArr, int i11) {
        ka.a.c("TypefaceCompat.createFromFontInfo");
        try {
            return f25015a.b(context, cancellationSignal, bVarArr, i11);
        } finally {
            ka.a.f();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List<g.b[]> list, int i11) {
        ka.a.c("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f25015a.c(context, cancellationSignal, list, i11);
        } finally {
            ka.a.f();
        }
    }

    public static Typeface d(Context context, e.b bVar, Resources resources, int i11, String str, int i12, int i13, h.e eVar, Handler handler, boolean z11) {
        Typeface typefaceA;
        if (bVar instanceof e.C0324e) {
            e.C0324e c0324e = (e.C0324e) bVar;
            Typeface typefaceI = i(c0324e);
            if (typefaceI != null) {
                if (eVar != null) {
                    eVar.d(typefaceI, handler);
                }
                f25016b.e(f(resources, i11, str, i12, i13), typefaceI);
                return typefaceI;
            }
            typefaceA = k7.g.c(context, c0324e.b(), i13, !z11 ? eVar != null : c0324e.a() != 0, z11 ? c0324e.d() : -1, h.e.e(handler), new a(eVar));
        } else {
            typefaceA = f25015a.a(context, (e.c) bVar, resources, i13);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f25016b.e(f(resources, i11, str, i12, i13), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i11, String str, int i12, int i13) {
        Typeface typefaceE = f25015a.e(context, resources, i11, str, i13);
        if (typefaceE != null) {
            f25016b.e(f(resources, i11, str, i12, i13), typefaceE);
        }
        return typefaceE;
    }

    private static String f(Resources resources, int i11, String str, int i12, int i13) {
        return resources.getResourcePackageName(i11) + '-' + str + '-' + i12 + '-' + i11 + '-' + i13;
    }

    public static Typeface g(Resources resources, int i11, String str, int i12, int i13) {
        return f25016b.d(f(resources, i11, str, i12, i13));
    }

    public static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ec, code lost:
    
        return r0.build();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.graphics.Typeface i(d7.e.C0324e r8) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e7.l.i(d7.e$e):android.graphics.Typeface");
    }

    public static Font j(Typeface typeface) {
        if (f25017c == null) {
            f25017c = new Paint();
        }
        f25017c.setTextSize(10.0f);
        f25017c.setTypeface(typeface);
        PositionedGlyphs positionedGlyphsShapeTextRun = TextRunShaper.shapeTextRun((CharSequence) " ", 0, 1, 0, 1, 0.0f, 0.0f, false, f25017c);
        if (positionedGlyphsShapeTextRun.glyphCount() == 0) {
            return null;
        }
        return positionedGlyphsShapeTextRun.getFont(0);
    }
}
