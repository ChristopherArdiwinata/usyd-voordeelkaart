package ns;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextPaint;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.NonNull;
import d7.h;
import h0.j;
import xr.l;

/* JADX INFO: compiled from: TextAppearance.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f55198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ColorStateList f55199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ColorStateList f55200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f55201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f55202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f55203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f55204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f55205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f55206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f55207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f55208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f55209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f55210m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ColorStateList f55211n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f55212o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f55213p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f55214q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f55215r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Typeface f55216s;

    /* JADX INFO: compiled from: TextAppearance.java */
    class a extends h.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f f55217a;

        a(f fVar) {
            this.f55217a = fVar;
        }

        @Override // d7.h.e
        public void f(int i11) {
            d.this.f55214q = true;
            this.f55217a.a(i11);
        }

        @Override // d7.h.e
        public void g(@NonNull Typeface typeface) {
            d dVar = d.this;
            dVar.f55216s = Typeface.create(typeface, dVar.f55203f);
            d.this.f55214q = true;
            this.f55217a.b(d.this.f55216s, false);
        }
    }

    /* JADX INFO: compiled from: TextAppearance.java */
    class b extends f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f55219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextPaint f55220b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f55221c;

        b(Context context, TextPaint textPaint, f fVar) {
            this.f55219a = context;
            this.f55220b = textPaint;
            this.f55221c = fVar;
        }

        @Override // ns.f
        public void a(int i11) {
            this.f55221c.a(i11);
        }

        @Override // ns.f
        public void b(@NonNull Typeface typeface, boolean z11) {
            d.this.r(this.f55219a, this.f55220b, typeface);
            this.f55221c.b(typeface, z11);
        }
    }

    public d(@NonNull Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, j.f33251a3);
        o(typedArrayObtainStyledAttributes.getDimension(j.f33257b3, 0.0f));
        n(c.a(context, typedArrayObtainStyledAttributes, j.f33275e3));
        this.f55198a = c.a(context, typedArrayObtainStyledAttributes, j.f33281f3);
        this.f55199b = c.a(context, typedArrayObtainStyledAttributes, j.f33287g3);
        this.f55203f = typedArrayObtainStyledAttributes.getInt(j.f33269d3, 0);
        this.f55204g = typedArrayObtainStyledAttributes.getInt(j.f33263c3, 1);
        int iE = c.e(typedArrayObtainStyledAttributes, j.f33322n3, j.f33312l3);
        this.f55213p = typedArrayObtainStyledAttributes.getResourceId(iE, 0);
        this.f55201d = typedArrayObtainStyledAttributes.getString(iE);
        this.f55205h = typedArrayObtainStyledAttributes.getBoolean(j.f33332p3, false);
        this.f55200c = c.a(context, typedArrayObtainStyledAttributes, j.f33292h3);
        this.f55206i = typedArrayObtainStyledAttributes.getFloat(j.f33297i3, 0.0f);
        this.f55207j = typedArrayObtainStyledAttributes.getFloat(j.f33302j3, 0.0f);
        this.f55208k = typedArrayObtainStyledAttributes.getFloat(j.f33307k3, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i11, l.O4);
        int i12 = l.P4;
        this.f55209l = typedArrayObtainStyledAttributes2.hasValue(i12);
        this.f55210m = typedArrayObtainStyledAttributes2.getFloat(i12, 0.0f);
        if (Build.VERSION.SDK_INT >= 26) {
            this.f55202e = typedArrayObtainStyledAttributes2.getString(c.e(typedArrayObtainStyledAttributes2, l.S4, l.Q4));
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    private void d() {
        String str;
        if (this.f55216s == null && (str = this.f55201d) != null) {
            this.f55216s = Typeface.create(str, this.f55203f);
        }
        if (this.f55216s == null) {
            int i11 = this.f55204g;
            if (i11 == 1) {
                this.f55216s = Typeface.SANS_SERIF;
            } else if (i11 == 2) {
                this.f55216s = Typeface.SERIF;
            } else if (i11 != 3) {
                this.f55216s = Typeface.DEFAULT;
            } else {
                this.f55216s = Typeface.MONOSPACE;
            }
            this.f55216s = Typeface.create(this.f55216s, this.f55203f);
        }
    }

    private Typeface i(Context context) {
        Typeface typefaceCreate;
        if (this.f55215r) {
            return null;
        }
        this.f55215r = true;
        String strM = m(context, this.f55213p);
        if (strM == null || (typefaceCreate = Typeface.create(strM, 0)) == Typeface.DEFAULT) {
            return null;
        }
        return Typeface.create(typefaceCreate, this.f55203f);
    }

    private boolean l(Context context) {
        if (e.a()) {
            f(context);
            return true;
        }
        if (this.f55214q) {
            return true;
        }
        int i11 = this.f55213p;
        if (i11 == 0) {
            return false;
        }
        Typeface typefaceC = h.c(context, i11);
        if (typefaceC != null) {
            this.f55216s = typefaceC;
            this.f55214q = true;
            return true;
        }
        Typeface typefaceI = i(context);
        if (typefaceI == null) {
            return false;
        }
        this.f55216s = typefaceI;
        this.f55214q = true;
        return true;
    }

    private static String m(Context context, int i11) {
        Resources resources = context.getResources();
        if (i11 != 0 && resources.getResourceTypeName(i11).equals("font")) {
            try {
                XmlResourceParser xml = resources.getXml(i11);
                while (xml.getEventType() != 1) {
                    if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), a7.g.f957h);
                        String string = typedArrayObtainAttributes.getString(a7.g.f965p);
                        typedArrayObtainAttributes.recycle();
                        return string;
                    }
                    xml.next();
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public Typeface e() {
        d();
        return this.f55216s;
    }

    @NonNull
    public Typeface f(@NonNull Context context) {
        if (this.f55214q) {
            return this.f55216s;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceH = h.h(context, this.f55213p);
                this.f55216s = typefaceH;
                if (typefaceH != null) {
                    this.f55216s = Typeface.create(typefaceH, this.f55203f);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e11) {
                Log.d("TextAppearance", "Error loading font " + this.f55201d, e11);
            }
        }
        d();
        this.f55214q = true;
        return this.f55216s;
    }

    public void g(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        r(context, textPaint, e());
        h(context, new b(context, textPaint, fVar));
    }

    public void h(@NonNull Context context, @NonNull f fVar) {
        if (!l(context)) {
            d();
        }
        int i11 = this.f55213p;
        if (i11 == 0) {
            this.f55214q = true;
        }
        if (this.f55214q) {
            fVar.b(this.f55216s, true);
            return;
        }
        try {
            h.j(context, i11, new a(fVar), null);
        } catch (Resources.NotFoundException unused) {
            this.f55214q = true;
            fVar.a(1);
        } catch (Exception e11) {
            Log.d("TextAppearance", "Error loading font " + this.f55201d, e11);
            this.f55214q = true;
            fVar.a(-3);
        }
    }

    public ColorStateList j() {
        return this.f55211n;
    }

    public float k() {
        return this.f55212o;
    }

    public void n(ColorStateList colorStateList) {
        this.f55211n = colorStateList;
    }

    public void o(float f11) {
        this.f55212o = f11;
    }

    public void p(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        q(context, textPaint, fVar);
        ColorStateList colorStateList = this.f55211n;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        float f11 = this.f55208k;
        float f12 = this.f55206i;
        float f13 = this.f55207j;
        ColorStateList colorStateList2 = this.f55200c;
        textPaint.setShadowLayer(f11, f12, f13, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public void q(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull f fVar) {
        Typeface typeface;
        if (l(context) && this.f55214q && (typeface = this.f55216s) != null) {
            r(context, textPaint, typeface);
        } else {
            g(context, textPaint, fVar);
        }
    }

    public void r(@NonNull Context context, @NonNull TextPaint textPaint, @NonNull Typeface typeface) {
        Typeface typefaceA = g.a(context, typeface);
        if (typefaceA != null) {
            typeface = typefaceA;
        }
        textPaint.setTypeface(typeface);
        int i11 = this.f55203f & (~typeface.getStyle());
        textPaint.setFakeBoldText((i11 & 1) != 0);
        textPaint.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f55212o);
        if (Build.VERSION.SDK_INT >= 26) {
            textPaint.setFontVariationSettings(this.f55202e);
        }
        if (this.f55209l) {
            textPaint.setLetterSpacing(this.f55210m);
        }
    }
}
