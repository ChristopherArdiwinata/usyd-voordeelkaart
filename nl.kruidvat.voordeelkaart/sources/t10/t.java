package t10;

import android.graphics.Path;
import android.graphics.PointF;
import android.util.Log;
import com.tom_roush.harmony.awt.geom.AffineTransform;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Type1CharString.java */
/* JADX INFO: loaded from: classes5.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y10.b f70439a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f70440b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f70441c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Path f70442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f70443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private PointF f70444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PointF f70445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f70446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List<PointF> f70447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected List<Object> f70448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected int f70449k;

    /* JADX INFO: compiled from: Type1CharString.java */
    class a extends q {
        a() {
        }

        @Override // t10.q
        public List<Number> a(List<Number> list, p pVar) {
            return t.this.f(list, pVar);
        }
    }

    public t(y10.b bVar, String str, String str2, List<Object> list) {
        this(bVar, str, str2);
        this.f70448j = list;
    }

    private void b(int i11) {
        if (i11 != 0) {
            if (i11 == 1) {
                this.f70446h = true;
                return;
            }
            Log.w("PdfBox-Android", "Invalid callothersubr parameter: " + i11);
            return;
        }
        this.f70446h = false;
        if (this.f70447i.size() < 7) {
            Log.w("PdfBox-Android", "flex without moveTo in font " + this.f70440b + ", glyph " + this.f70441c + ", command " + this.f70449k);
            return;
        }
        PointF pointF = this.f70447i.get(0);
        PointF pointF2 = this.f70445g;
        pointF.set(pointF2.x + pointF.x, pointF2.y + pointF.y);
        PointF pointF3 = this.f70447i.get(1);
        pointF3.set(pointF.x + pointF3.x, pointF.y + pointF3.y);
        float f11 = pointF3.x;
        PointF pointF4 = this.f70445g;
        pointF3.set(f11 - pointF4.x, pointF3.y - pointF4.y);
        PointF pointF5 = this.f70447i.get(1);
        PointF pointF6 = this.f70447i.get(2);
        PointF pointF7 = this.f70447i.get(3);
        j(Float.valueOf(pointF5.x), Float.valueOf(pointF5.y), Float.valueOf(pointF6.x), Float.valueOf(pointF6.y), Float.valueOf(pointF7.x), Float.valueOf(pointF7.y));
        PointF pointF8 = this.f70447i.get(4);
        PointF pointF9 = this.f70447i.get(5);
        PointF pointF10 = this.f70447i.get(6);
        j(Float.valueOf(pointF8.x), Float.valueOf(pointF8.y), Float.valueOf(pointF9.x), Float.valueOf(pointF9.y), Float.valueOf(pointF10.x), Float.valueOf(pointF10.y));
        this.f70447i.clear();
    }

    private void c() {
        if (this.f70442d.isEmpty()) {
            Log.w("PdfBox-Android", "closepath without initial moveTo in font " + this.f70440b + ", glyph " + this.f70441c);
        } else {
            this.f70442d.close();
        }
        Path path = this.f70442d;
        PointF pointF = this.f70445g;
        path.moveTo(pointF.x, pointF.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<Number> f(List<Number> list, p pVar) {
        this.f70449k++;
        String str = p.f70432b.get(pVar.a());
        if ("rmoveto".equals(str)) {
            if (list.size() < 2) {
                return null;
            }
            if (this.f70446h) {
                this.f70447i.add(new PointF(list.get(0).floatValue(), list.get(1).floatValue()));
                return null;
            }
            i(list.get(0), list.get(1));
            return null;
        }
        if ("vmoveto".equals(str)) {
            if (list.isEmpty()) {
                return null;
            }
            if (this.f70446h) {
                this.f70447i.add(new PointF(0.0f, list.get(0).floatValue()));
                return null;
            }
            i(0, list.get(0));
            return null;
        }
        if ("hmoveto".equals(str)) {
            if (list.isEmpty()) {
                return null;
            }
            if (this.f70446h) {
                this.f70447i.add(new PointF(list.get(0).floatValue(), 0.0f));
                return null;
            }
            i(list.get(0), 0);
            return null;
        }
        if ("rlineto".equals(str)) {
            if (list.size() < 2) {
                return null;
            }
            h(list.get(0), list.get(1));
            return null;
        }
        if ("hlineto".equals(str)) {
            if (list.isEmpty()) {
                return null;
            }
            h(list.get(0), 0);
            return null;
        }
        if ("vlineto".equals(str)) {
            if (list.isEmpty()) {
                return null;
            }
            h(0, list.get(0));
            return null;
        }
        if ("rrcurveto".equals(str)) {
            if (list.size() < 6) {
                return null;
            }
            j(list.get(0), list.get(1), list.get(2), list.get(3), list.get(4), list.get(5));
            return null;
        }
        if ("closepath".equals(str)) {
            c();
            return null;
        }
        if ("sbw".equals(str)) {
            if (list.size() < 3) {
                return null;
            }
            this.f70444f = new PointF(list.get(0).floatValue(), list.get(1).floatValue());
            this.f70443e = list.get(2).intValue();
            this.f70445g.set(this.f70444f);
            return null;
        }
        if ("hsbw".equals(str)) {
            if (list.size() < 2) {
                return null;
            }
            this.f70444f = new PointF(list.get(0).floatValue(), 0.0f);
            this.f70443e = list.get(1).intValue();
            this.f70445g.set(this.f70444f);
            return null;
        }
        if ("vhcurveto".equals(str)) {
            if (list.size() < 4) {
                return null;
            }
            j(0, list.get(0), list.get(1), list.get(2), list.get(3), 0);
            return null;
        }
        if ("hvcurveto".equals(str)) {
            if (list.size() < 4) {
                return null;
            }
            j(list.get(0), 0, list.get(1), list.get(2), 0, list.get(3));
            return null;
        }
        if ("seac".equals(str)) {
            if (list.size() < 5) {
                return null;
            }
            k(list.get(0), list.get(1), list.get(2), list.get(3), list.get(4));
            return null;
        }
        if ("setcurrentpoint".equals(str)) {
            if (list.size() < 2) {
                return null;
            }
            l(list.get(0), list.get(1));
            return null;
        }
        if ("callothersubr".equals(str)) {
            if (list.isEmpty()) {
                return null;
            }
            b(list.get(0).intValue());
            return null;
        }
        if ("div".equals(str)) {
            if (list.size() < 2) {
                return null;
            }
            float fFloatValue = list.get(list.size() - 2).floatValue() / list.get(list.size() - 1).floatValue();
            ArrayList arrayList = new ArrayList(list);
            arrayList.remove(arrayList.size() - 1);
            arrayList.remove(arrayList.size() - 1);
            arrayList.add(Float.valueOf(fFloatValue));
            return arrayList;
        }
        if ("hstem".equals(str) || "vstem".equals(str) || "hstem3".equals(str) || "vstem3".equals(str) || "dotsection".equals(str) || "endchar".equals(str)) {
            return null;
        }
        if ("return".equals(str) || "callsubr".equals(str)) {
            Log.w("PdfBox-Android", "Unexpected charstring command: " + str + " in glyph " + this.f70441c + " of font " + this.f70440b);
            return null;
        }
        if (str != null) {
            throw new IllegalArgumentException("Unhandled command: " + str);
        }
        Log.w("PdfBox-Android", "Unknown charstring command: " + pVar.a() + " in glyph " + this.f70441c + " of font " + this.f70440b);
        return null;
    }

    private void g() {
        this.f70442d = new Path();
        this.f70444f = new PointF(0.0f, 0.0f);
        this.f70443e = 0;
        new a().b(this.f70448j);
    }

    private void h(Number number, Number number2) {
        float fFloatValue = this.f70445g.x + number.floatValue();
        float fFloatValue2 = this.f70445g.y + number2.floatValue();
        if (this.f70442d.isEmpty()) {
            Log.w("PdfBox-Android", "rlineTo without initial moveTo in font " + this.f70440b + ", glyph " + this.f70441c);
            this.f70442d.moveTo(fFloatValue, fFloatValue2);
        } else {
            this.f70442d.lineTo(fFloatValue, fFloatValue2);
        }
        this.f70445g.set(fFloatValue, fFloatValue2);
    }

    private void i(Number number, Number number2) {
        float fFloatValue = this.f70445g.x + number.floatValue();
        float fFloatValue2 = this.f70445g.y + number2.floatValue();
        this.f70442d.moveTo(fFloatValue, fFloatValue2);
        this.f70445g.set(fFloatValue, fFloatValue2);
    }

    private void j(Number number, Number number2, Number number3, Number number4, Number number5, Number number6) {
        float fFloatValue = this.f70445g.x + number.floatValue();
        float fFloatValue2 = this.f70445g.y + number2.floatValue();
        float fFloatValue3 = fFloatValue + number3.floatValue();
        float fFloatValue4 = fFloatValue2 + number4.floatValue();
        float fFloatValue5 = fFloatValue3 + number5.floatValue();
        float fFloatValue6 = fFloatValue4 + number6.floatValue();
        if (this.f70442d.isEmpty()) {
            Log.w("PdfBox-Android", "rrcurveTo without initial moveTo in font " + this.f70440b + ", glyph " + this.f70441c);
            this.f70442d.moveTo(fFloatValue5, fFloatValue6);
        } else {
            this.f70442d.cubicTo(fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, fFloatValue5, fFloatValue6);
        }
        this.f70445g.set(fFloatValue5, fFloatValue6);
    }

    private void k(Number number, Number number2, Number number3, Number number4, Number number5) {
        String strC = v10.c.f77144d.c(number4.intValue());
        try {
            this.f70442d.op(this.f70439a.a(strC).d(), Path.Op.UNION);
        } catch (IOException unused) {
            Log.w("PdfBox-Android", "invalid seac character in glyph " + this.f70441c + " of font " + this.f70440b);
        }
        String strC2 = v10.c.f77144d.c(number5.intValue());
        try {
            t tVarA = this.f70439a.a(strC2);
            if (this.f70442d == tVarA.d()) {
                Log.w("PdfBox-Android", "Path for " + strC + " and for accent " + strC2 + " are same, ignored");
            } else {
                AffineTransform.c((this.f70444f.x + number2.floatValue()) - number.floatValue(), this.f70444f.y + number3.floatValue());
                this.f70442d.op(tVarA.d(), Path.Op.UNION);
            }
        } catch (IOException unused2) {
            Log.w("PdfBox-Android", "invalid seac character in glyph " + this.f70441c + " of font " + this.f70440b);
        }
    }

    private void l(Number number, Number number2) {
        this.f70445g.set(number.floatValue(), number2.floatValue());
    }

    public Path d() {
        if (this.f70442d == null) {
            g();
        }
        return this.f70442d;
    }

    public int e() {
        if (this.f70442d == null) {
            g();
        }
        return this.f70443e;
    }

    public String toString() {
        return this.f70448j.toString().replace("|", "\n").replace(",", " ");
    }

    protected t(y10.b bVar, String str, String str2) {
        this.f70442d = null;
        this.f70443e = 0;
        this.f70444f = null;
        this.f70445g = null;
        this.f70446h = false;
        this.f70447i = new ArrayList();
        this.f70439a = bVar;
        this.f70440b = str;
        this.f70441c = str2;
        this.f70445g = new PointF(0.0f, 0.0f);
    }
}
