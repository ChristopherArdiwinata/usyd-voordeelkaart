package b5;

import a5.d;
import a5.h;
import a5.j;
import a5.o;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.adyen.threeds2.R;
import d7.k;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import l6.i;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import v4.SolidColor;
import v4.c1;
import v4.h4;
import v4.i4;
import v4.j1;
import v4.k1;
import v4.r1;
import v4.s3;
import v4.t1;

/* JADX INFO: compiled from: XmlVectorParser.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a!\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001aC\u0010\u0016\u001a\u00020\u0000*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\b*\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001a\u001a\u00020\u0013*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001d\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0019\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a9\u0010$\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b$\u0010\u001e\u001a9\u0010%\u001a\u00020\u001c*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0018\u00010\u0011R\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b%\u0010\u001e\"\u0014\u0010'\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010&¨\u0006("}, d2 = {"", "id", "Lv4/h4;", "defValue", "b", "(II)I", "Lv4/i4;", "c", "Lorg/xmlpull/v1/XmlPullParser;", "", "d", "(Lorg/xmlpull/v1/XmlPullParser;)Z", "Lb5/a;", "Landroid/content/res/Resources;", "res", "Landroid/util/AttributeSet;", "attrs", "Landroid/content/res/Resources$Theme;", "theme", "La5/d$a;", "builder", "nestedGroups", "g", "(Lb5/a;Landroid/content/res/Resources;Landroid/util/AttributeSet;Landroid/content/res/Resources$Theme;La5/d$a;I)I", "j", "(Lorg/xmlpull/v1/XmlPullParser;)Lorg/xmlpull/v1/XmlPullParser;", "a", "(Lb5/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;)La5/d$a;", "Ll30/j0;", "i", "(Lb5/a;Landroid/content/res/Resources;Landroid/content/res/Resources$Theme;Landroid/util/AttributeSet;La5/d$a;)V", "Ld7/d;", "complexColor", "Lv4/j1;", "e", "(Ld7/d;)Lv4/j1;", "f", "h", "I", "FILL_TYPE_WINDING", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f9670a = 0;

    public static final d.a a(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet) throws XmlPullParserException {
        long jH;
        int iZ;
        ColorStateList colorStateListF;
        b bVar = b.f9644a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.F());
        boolean zE = androidVectorParser.e(typedArrayL, "autoMirrored", bVar.a(), false);
        float fH = androidVectorParser.h(typedArrayL, "viewportWidth", bVar.H(), 0.0f);
        float fH2 = androidVectorParser.h(typedArrayL, "viewportHeight", bVar.G(), 0.0f);
        if (fH <= 0.0f) {
            throw new XmlPullParserException(typedArrayL.getPositionDescription() + "<VectorGraphic> tag requires viewportWidth > 0");
        }
        if (fH2 <= 0.0f) {
            throw new XmlPullParserException(typedArrayL.getPositionDescription() + "<VectorGraphic> tag requires viewportHeight > 0");
        }
        float fB = androidVectorParser.b(typedArrayL, bVar.I(), 0.0f);
        float fB2 = androidVectorParser.b(typedArrayL, bVar.n(), 0.0f);
        if (typedArrayL.hasValue(bVar.D())) {
            TypedValue typedValue = new TypedValue();
            typedArrayL.getValue(bVar.D(), typedValue);
            jH = (typedValue.type == 2 || (colorStateListF = androidVectorParser.f(typedArrayL, theme, "tint", bVar.D())) == null) ? r1.INSTANCE.h() : t1.b(colorStateListF.getDefaultColor());
        } else {
            jH = r1.INSTANCE.h();
        }
        long j11 = jH;
        int iD = androidVectorParser.d(typedArrayL, bVar.E(), -1);
        if (iD == -1) {
            iZ = c1.INSTANCE.z();
        } else if (iD == 3) {
            iZ = c1.INSTANCE.B();
        } else if (iD == 5) {
            iZ = c1.INSTANCE.z();
        } else if (iD != 9) {
            switch (iD) {
                case 14:
                    iZ = c1.INSTANCE.q();
                    break;
                case 15:
                    iZ = c1.INSTANCE.v();
                    break;
                case 16:
                    iZ = c1.INSTANCE.t();
                    break;
                default:
                    iZ = c1.INSTANCE.z();
                    break;
            }
        } else {
            iZ = c1.INSTANCE.y();
        }
        int i11 = iZ;
        float fJ = i.j(fB / resources.getDisplayMetrics().density);
        float fJ2 = i.j(fB2 / resources.getDisplayMetrics().density);
        typedArrayL.recycle();
        return new d.a(null, fJ, fJ2, fH, fH2, j11, i11, zE, 1, null);
    }

    private static final int b(int i11, int i12) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i12 : h4.INSTANCE.c() : h4.INSTANCE.b() : h4.INSTANCE.a();
    }

    private static final int c(int i11, int i12) {
        return i11 != 0 ? i11 != 1 ? i11 != 2 ? i12 : i4.INSTANCE.a() : i4.INSTANCE.c() : i4.INSTANCE.b();
    }

    public static final boolean d(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 1 || (xmlPullParser.getDepth() < 1 && xmlPullParser.getEventType() == 3);
    }

    private static final j1 e(d7.d dVar) {
        if (!dVar.l()) {
            return null;
        }
        Shader shaderF = dVar.f();
        return shaderF != null ? k1.a(shaderF) : new SolidColor(t1.b(dVar.e()), null);
    }

    public static final void f(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, d.a aVar) {
        b bVar = b.f9644a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.b());
        String strJ = androidVectorParser.j(typedArrayL, bVar.c());
        if (strJ == null) {
            strJ = "";
        }
        String str = strJ;
        String strJ2 = androidVectorParser.j(typedArrayL, bVar.d());
        List listD = strJ2 == null ? o.d() : j.b(androidVectorParser.pathParser, strJ2, null, 2, null);
        typedArrayL.recycle();
        d.a.b(aVar, str, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, listD, 254, null);
    }

    public static final int g(AndroidVectorParser androidVectorParser, Resources resources, AttributeSet attributeSet, Resources.Theme theme, d.a aVar, int i11) throws XmlPullParserException {
        int eventType = androidVectorParser.getXmlParser().getEventType();
        if (eventType != 2) {
            if (eventType != 3 || !s.e("group", androidVectorParser.getXmlParser().getName())) {
                return i11;
            }
            int i12 = i11 + 1;
            for (int i13 = 0; i13 < i12; i13++) {
                aVar.g();
            }
            return 0;
        }
        String name = androidVectorParser.getXmlParser().getName();
        if (name == null) {
            return i11;
        }
        int iHashCode = name.hashCode();
        if (iHashCode == -1649314686) {
            if (!name.equals("clip-path")) {
                return i11;
            }
            f(androidVectorParser, resources, theme, attributeSet, aVar);
            return i11 + 1;
        }
        if (iHashCode == 3433509) {
            if (!name.equals("path")) {
                return i11;
            }
            i(androidVectorParser, resources, theme, attributeSet, aVar);
            return i11;
        }
        if (iHashCode != 98629247 || !name.equals("group")) {
            return i11;
        }
        h(androidVectorParser, resources, theme, attributeSet, aVar);
        return i11;
    }

    public static final void h(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, d.a aVar) {
        b bVar = b.f9644a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.e());
        float fH = androidVectorParser.h(typedArrayL, "rotation", bVar.i(), 0.0f);
        float fC = androidVectorParser.c(typedArrayL, bVar.g(), 0.0f);
        float fC2 = androidVectorParser.c(typedArrayL, bVar.h(), 0.0f);
        float fH2 = androidVectorParser.h(typedArrayL, "scaleX", bVar.j(), 1.0f);
        float fH3 = androidVectorParser.h(typedArrayL, "scaleY", bVar.k(), 1.0f);
        float fH4 = androidVectorParser.h(typedArrayL, "translateX", bVar.l(), 0.0f);
        float fH5 = androidVectorParser.h(typedArrayL, "translateY", bVar.m(), 0.0f);
        String strJ = androidVectorParser.j(typedArrayL, bVar.f());
        if (strJ == null) {
            strJ = "";
        }
        typedArrayL.recycle();
        aVar.a(strJ, fH, fC, fC2, fH2, fH3, fH4, fH5, o.d());
    }

    public static final void i(AndroidVectorParser androidVectorParser, Resources resources, Resources.Theme theme, AttributeSet attributeSet, d.a aVar) throws IllegalArgumentException {
        b bVar = b.f9644a;
        TypedArray typedArrayL = androidVectorParser.l(resources, theme, attributeSet, bVar.o());
        if (!k.r(androidVectorParser.getXmlParser(), "pathData")) {
            throw new IllegalArgumentException("No path data available");
        }
        String strJ = androidVectorParser.j(typedArrayL, bVar.r());
        if (strJ == null) {
            strJ = "";
        }
        String str = strJ;
        String strJ2 = androidVectorParser.j(typedArrayL, bVar.s());
        List<? extends h> listD = strJ2 == null ? o.d() : j.b(androidVectorParser.pathParser, strJ2, null, 2, null);
        d7.d dVarG = androidVectorParser.g(typedArrayL, theme, "fillColor", bVar.q(), 0);
        float fH = androidVectorParser.h(typedArrayL, "fillAlpha", bVar.p(), 1.0f);
        int iB = b(androidVectorParser.i(typedArrayL, "strokeLineCap", bVar.v(), -1), h4.INSTANCE.a());
        int iC = c(androidVectorParser.i(typedArrayL, "strokeLineJoin", bVar.w(), -1), i4.INSTANCE.b());
        float fH2 = androidVectorParser.h(typedArrayL, "strokeMiterLimit", bVar.x(), 4.0f);
        d7.d dVarG2 = androidVectorParser.g(typedArrayL, theme, "strokeColor", bVar.u(), 0);
        float fH3 = androidVectorParser.h(typedArrayL, "strokeAlpha", bVar.t(), 1.0f);
        float fH4 = androidVectorParser.h(typedArrayL, "strokeWidth", bVar.y(), 1.0f);
        float fH5 = androidVectorParser.h(typedArrayL, "trimPathEnd", bVar.z(), 1.0f);
        float fH6 = androidVectorParser.h(typedArrayL, "trimPathOffset", bVar.B(), 0.0f);
        float fH7 = androidVectorParser.h(typedArrayL, "trimPathStart", bVar.C(), 0.0f);
        int i11 = androidVectorParser.i(typedArrayL, "fillType", bVar.A(), f9670a);
        typedArrayL.recycle();
        aVar.c(listD, i11 == 0 ? s3.INSTANCE.b() : s3.INSTANCE.a(), str, e(dVarG), fH, e(dVarG2), fH3, fH4, iB, iC, fH2, fH7, fH5, fH6);
    }

    public static final XmlPullParser j(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next = xmlPullParser.next();
        while (next != 2 && next != 1) {
            next = xmlPullParser.next();
        }
        if (next == 2) {
            return xmlPullParser;
        }
        throw new XmlPullParserException("No start tag found");
    }
}
