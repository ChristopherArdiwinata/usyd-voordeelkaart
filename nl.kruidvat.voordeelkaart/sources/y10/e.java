package y10;

import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import y10.a;

/* JADX INFO: compiled from: Type1Parser.java */
/* JADX INFO: loaded from: classes5.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f88599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c f88600b;

    e() {
    }

    private List<Number> a(List<a> list) throws IOException {
        ArrayList arrayList = new ArrayList();
        int size = list.size() - 1;
        for (int i11 = 1; i11 < size; i11++) {
            a aVar = list.get(i11);
            if (aVar.d() == a.f88562g) {
                arrayList.add(Float.valueOf(aVar.b()));
            } else {
                if (aVar.d() != a.f88563h) {
                    throw new IOException("Expected INTEGER or REAL but got " + aVar + " at array position " + i11);
                }
                arrayList.add(Integer.valueOf(aVar.f()));
            }
        }
        return arrayList;
    }

    private byte[] b(byte[] bArr, int i11, int i12) {
        if (i12 == -1) {
            return bArr;
        }
        if (bArr.length == 0 || i12 > bArr.length) {
            return new byte[0];
        }
        byte[] bArr2 = new byte[bArr.length - i12];
        for (int i13 = 0; i13 < bArr.length; i13++) {
            int i14 = bArr[i13] & 255;
            int i15 = (i11 >> 8) ^ i14;
            if (i13 >= i12) {
                bArr2[i13 - i12] = (byte) i15;
            }
            i11 = 65535 & (((i14 + i11) * 52845) + 22719);
        }
        return bArr2;
    }

    private byte[] c(byte[] bArr) {
        int i11 = 0;
        for (byte b11 : bArr) {
            if (Character.digit((char) b11, 16) != -1) {
                i11++;
            }
        }
        byte[] bArr2 = new byte[i11 / 2];
        int i12 = 0;
        int i13 = -1;
        for (byte b12 : bArr) {
            int iDigit = Character.digit((char) b12, 16);
            if (iDigit != -1) {
                if (i13 == -1) {
                    i13 = iDigit;
                } else {
                    bArr2[i12] = (byte) ((i13 * 16) + iDigit);
                    i13 = -1;
                    i12++;
                }
            }
        }
        return bArr2;
    }

    private boolean d(byte[] bArr) {
        if (bArr.length < 4) {
            return true;
        }
        for (int i11 = 0; i11 < 4; i11++) {
            byte b11 = bArr[i11];
            if (b11 != 10 && b11 != 13 && b11 != 32 && b11 != 9 && Character.digit((char) b11, 16) == -1) {
                return true;
            }
        }
        return false;
    }

    private void f(byte[] bArr) throws IOException {
        a aVarD;
        if (bArr.length == 0) {
            throw new IOException("ASCII segment of type 1 font is empty");
        }
        if (bArr.length >= 2) {
            if (bArr[0] == 37 || bArr[1] == 33) {
                d dVar = new d(bArr);
                this.f88599a = dVar;
                if ("FontDirectory".equals(dVar.d().e())) {
                    a.EnumC1307a enumC1307a = a.f88560e;
                    i(enumC1307a, "FontDirectory");
                    h(a.f88561f);
                    i(enumC1307a, "known");
                    a.EnumC1307a enumC1307a2 = a.f88566k;
                    h(enumC1307a2);
                    t();
                    h(enumC1307a2);
                    t();
                    i(enumC1307a, "ifelse");
                }
                int iF = h(a.f88563h).f();
                a.EnumC1307a enumC1307a3 = a.f88560e;
                i(enumC1307a3, "dict");
                o(enumC1307a3, "dup");
                i(enumC1307a3, "begin");
                for (int i11 = 0; i11 < iF && (aVarD = this.f88599a.d()) != null && (aVarD.d() != a.f88560e || (!aVarD.e().equals("currentdict") && !aVarD.e().equals("end"))); i11++) {
                    String strE = h(a.f88561f).e();
                    if (strE.equals("FontInfo") || strE.equals("Fontinfo")) {
                        n(v());
                    } else if (strE.equals("Metrics")) {
                        v();
                    } else if (strE.equals("Encoding")) {
                        m();
                    } else {
                        w(strE);
                    }
                }
                a.EnumC1307a enumC1307a4 = a.f88560e;
                o(enumC1307a4, "currentdict");
                i(enumC1307a4, "end");
                i(enumC1307a4, "currentfile");
                i(enumC1307a4, "eexec");
                return;
            }
        }
        throw new IOException("Invalid start of ASCII segment of type 1 font");
    }

    private void g(byte[] bArr) throws IOException {
        int iF = 4;
        d dVar = new d(d(bArr) ? b(bArr, 55665, 4) : b(c(bArr), 55665, 4));
        this.f88599a = dVar;
        a aVarD = dVar.d();
        while (aVarD != null && !i.f21751l.equals(aVarD.e())) {
            this.f88599a.b();
            aVarD = this.f88599a.d();
        }
        if (aVarD == null) {
            throw new IOException("/Private token not found");
        }
        i(a.f88561f, i.f21751l);
        int iF2 = h(a.f88563h).f();
        a.EnumC1307a enumC1307a = a.f88560e;
        i(enumC1307a, "dict");
        o(enumC1307a, "dup");
        i(enumC1307a, "begin");
        for (int i11 = 0; i11 < iF2; i11++) {
            d dVar2 = this.f88599a;
            a.EnumC1307a enumC1307a2 = a.f88561f;
            if (!dVar2.c(enumC1307a2)) {
                break;
            }
            String strE = h(enumC1307a2).e();
            if ("Subrs".equals(strE)) {
                x(iF);
            } else if ("OtherSubrs".equals(strE)) {
                p();
            } else if ("lenIV".equals(strE)) {
                iF = l().get(0).f();
            } else if ("ND".equals(strE)) {
                h(a.f88566k);
                a.EnumC1307a enumC1307a3 = a.f88560e;
                o(enumC1307a3, "noaccess");
                i(enumC1307a3, "def");
                h(a.f88567l);
                o(enumC1307a3, "executeonly");
                o(enumC1307a3, "readonly");
                i(enumC1307a3, "def");
            } else if ("NP".equals(strE)) {
                h(a.f88566k);
                a.EnumC1307a enumC1307a4 = a.f88560e;
                o(enumC1307a4, "noaccess");
                h(enumC1307a4);
                h(a.f88567l);
                o(enumC1307a4, "executeonly");
                o(enumC1307a4, "readonly");
                i(enumC1307a4, "def");
            } else if ("RD".equals(strE)) {
                h(a.f88566k);
                t();
                a.EnumC1307a enumC1307a5 = a.f88560e;
                o(enumC1307a5, "bind");
                o(enumC1307a5, "executeonly");
                o(enumC1307a5, "readonly");
                i(enumC1307a5, "def");
            } else {
                r(strE, l());
            }
        }
        while (true) {
            d dVar3 = this.f88599a;
            a.EnumC1307a enumC1307a6 = a.f88561f;
            if (dVar3.c(enumC1307a6) && this.f88599a.d().e().equals("CharStrings")) {
                i(enumC1307a6, "CharStrings");
                j(iF);
                return;
            }
            this.f88599a.b();
        }
    }

    private a h(a.EnumC1307a enumC1307a) throws IOException {
        a aVarB = this.f88599a.b();
        if (aVarB != null && aVarB.d() == enumC1307a) {
            return aVarB;
        }
        throw new IOException("Found " + aVarB + " but expected " + enumC1307a);
    }

    private void i(a.EnumC1307a enumC1307a, String str) throws IOException {
        a aVarH = h(enumC1307a);
        if (aVarH.e() == null || !aVarH.e().equals(str)) {
            throw new IOException("Found " + aVarH + " but expected " + str);
        }
    }

    private void j(int i11) throws IOException {
        int iF = h(a.f88563h).f();
        a.EnumC1307a enumC1307a = a.f88560e;
        i(enumC1307a, "dict");
        i(enumC1307a, "dup");
        i(enumC1307a, "begin");
        for (int i12 = 0; i12 < iF && this.f88599a.d() != null && (!this.f88599a.c(a.f88560e) || !this.f88599a.d().e().equals("end")); i12++) {
            String strE = h(a.f88561f).e();
            h(a.f88563h);
            this.f88600b.Y.put(strE, b(h(a.f88568m).c(), 4330, i11));
            k();
        }
        i(a.f88560e, "end");
    }

    private void k() throws IOException {
        a.EnumC1307a enumC1307a = a.f88560e;
        o(enumC1307a, "readonly");
        o(enumC1307a, "noaccess");
        a aVarH = h(enumC1307a);
        if (aVarH.e().equals("ND") || aVarH.e().equals("|-")) {
            return;
        }
        if (aVarH.e().equals("noaccess")) {
            aVarH = h(enumC1307a);
        }
        if (aVarH.e().equals("def")) {
            return;
        }
        throw new IOException("Found " + aVarH + " but expected ND");
    }

    private List<a> l() throws IOException {
        List<a> listY = y();
        k();
        return listY;
    }

    private void m() throws IOException {
        a.EnumC1307a enumC1307a;
        d dVar = this.f88599a;
        a.EnumC1307a enumC1307a2 = a.f88560e;
        if (dVar.c(enumC1307a2)) {
            String strE = this.f88599a.b().e();
            if (!strE.equals("StandardEncoding")) {
                throw new IOException("Unknown encoding: " + strE);
            }
            this.f88600b.f88575b = v10.c.f77144d;
            o(enumC1307a2, "readonly");
            i(enumC1307a2, "def");
            return;
        }
        h(a.f88563h).f();
        o(enumC1307a2, "array");
        while (true) {
            if (this.f88599a.c(a.f88560e) && (this.f88599a.d().e().equals("dup") || this.f88599a.d().e().equals("readonly") || this.f88599a.d().e().equals("def"))) {
                break;
            } else {
                this.f88599a.b();
            }
        }
        HashMap map = new HashMap();
        while (true) {
            d dVar2 = this.f88599a;
            enumC1307a = a.f88560e;
            if (!dVar2.c(enumC1307a) || !this.f88599a.d().e().equals("dup")) {
                break;
            }
            i(enumC1307a, "dup");
            int iF = h(a.f88563h).f();
            String strE2 = h(a.f88561f).e();
            i(enumC1307a, "put");
            map.put(Integer.valueOf(iF), strE2);
        }
        this.f88600b.f88575b = new v10.a(map);
        o(enumC1307a, "readonly");
        i(enumC1307a, "def");
    }

    private void n(Map<String, List<a>> map) {
        for (Map.Entry<String, List<a>> entry : map.entrySet()) {
            String key = entry.getKey();
            List<a> value = entry.getValue();
            if (key.equals("version")) {
                this.f88600b.f88584j = value.get(0).e();
            } else if (key.equals("Notice")) {
                this.f88600b.f88585k = value.get(0).e();
            } else if (key.equals("FullName")) {
                this.f88600b.f88586l = value.get(0).e();
            } else if (key.equals("FamilyName")) {
                this.f88600b.f88587m = value.get(0).e();
            } else if (key.equals("Weight")) {
                this.f88600b.f88588n = value.get(0).e();
            } else if (key.equals("ItalicAngle")) {
                this.f88600b.f88589o = value.get(0).b();
            } else if (key.equals("isFixedPitch")) {
                this.f88600b.f88590p = value.get(0).a();
            } else if (key.equals("UnderlinePosition")) {
                this.f88600b.f88591q = value.get(0).b();
            } else if (key.equals("UnderlineThickness")) {
                this.f88600b.f88592r = value.get(0).b();
            }
        }
    }

    private a o(a.EnumC1307a enumC1307a, String str) throws IOException {
        if (this.f88599a.c(enumC1307a) && this.f88599a.d().e().equals(str)) {
            return this.f88599a.b();
        }
        return null;
    }

    private void p() throws IOException {
        if (this.f88599a.d() == null) {
            throw new IOException("Missing start token of OtherSubrs procedure");
        }
        if (this.f88599a.c(a.f88564i)) {
            y();
            k();
            return;
        }
        int iF = h(a.f88563h).f();
        i(a.f88560e, "array");
        for (int i11 = 0; i11 < iF; i11++) {
            i(a.f88560e, "dup");
            h(a.f88563h);
            y();
            u();
        }
        k();
    }

    private void q(List<a> list) throws IOException {
        if (this.f88599a.d() == null) {
            throw new IOException("Missing start token for the system dictionary");
        }
        if ("systemdict".equals(this.f88599a.d().e())) {
            a.EnumC1307a enumC1307a = a.f88560e;
            i(enumC1307a, "systemdict");
            i(a.f88561f, "internaldict");
            i(enumC1307a, "known");
            a.EnumC1307a enumC1307a2 = a.f88566k;
            h(enumC1307a2);
            t();
            h(enumC1307a2);
            t();
            i(enumC1307a, "ifelse");
            h(enumC1307a2);
            i(enumC1307a, "pop");
            list.clear();
            list.addAll(y());
            h(a.f88567l);
            i(enumC1307a, "if");
        }
    }

    private void r(String str, List<a> list) throws IOException {
        if (str.equals("BlueValues")) {
            this.f88600b.f88594x = a(list);
            return;
        }
        if (str.equals("OtherBlues")) {
            this.f88600b.f88595y = a(list);
            return;
        }
        if (str.equals("FamilyBlues")) {
            this.f88600b.A = a(list);
            return;
        }
        if (str.equals("FamilyOtherBlues")) {
            this.f88600b.B = a(list);
            return;
        }
        if (str.equals("BlueScale")) {
            this.f88600b.C = list.get(0).b();
            return;
        }
        if (str.equals("BlueShift")) {
            this.f88600b.D = list.get(0).f();
            return;
        }
        if (str.equals("BlueFuzz")) {
            this.f88600b.E = list.get(0).f();
            return;
        }
        if (str.equals("StdHW")) {
            this.f88600b.F = a(list);
            return;
        }
        if (str.equals("StdVW")) {
            this.f88600b.H = a(list);
            return;
        }
        if (str.equals("StemSnapH")) {
            this.f88600b.L = a(list);
            return;
        }
        if (str.equals("StemSnapV")) {
            this.f88600b.M = a(list);
        } else if (str.equals("ForceBold")) {
            this.f88600b.N = list.get(0).a();
        } else if (str.equals("LanguageGroup")) {
            this.f88600b.Q = list.get(0).f();
        }
    }

    private List<a> s() throws IOException {
        ArrayList arrayList = new ArrayList();
        int i11 = 1;
        while (this.f88599a.d() != null) {
            if (this.f88599a.c(a.f88566k)) {
                i11++;
            }
            a aVarB = this.f88599a.b();
            arrayList.add(aVarB);
            if (aVarB.d() == a.f88567l && i11 - 1 == 0) {
                a aVarO = o(a.f88560e, "executeonly");
                if (aVarO != null) {
                    arrayList.add(aVarO);
                }
                return arrayList;
            }
        }
        throw new IOException("Malformed procedure: missing token");
    }

    private void t() throws IOException {
        int i11 = 1;
        while (this.f88599a.d() != null) {
            if (this.f88599a.c(a.f88566k)) {
                i11++;
            }
            if (this.f88599a.b().d() == a.f88567l && i11 - 1 == 0) {
                o(a.f88560e, "executeonly");
                return;
            }
        }
        throw new IOException("Malformed procedure: missing token");
    }

    private void u() throws IOException {
        a.EnumC1307a enumC1307a = a.f88560e;
        o(enumC1307a, "readonly");
        a aVarH = h(enumC1307a);
        if (aVarH.e().equals("NP") || aVarH.e().equals("|")) {
            return;
        }
        if (aVarH.e().equals("noaccess")) {
            aVarH = h(enumC1307a);
        }
        if (aVarH.e().equals("put")) {
            return;
        }
        throw new IOException("Found " + aVarH + " but expected NP");
    }

    private Map<String, List<a>> v() throws IOException {
        HashMap map = new HashMap();
        int iF = h(a.f88563h).f();
        a.EnumC1307a enumC1307a = a.f88560e;
        i(enumC1307a, "dict");
        o(enumC1307a, "dup");
        i(enumC1307a, "begin");
        for (int i11 = 0; i11 < iF && this.f88599a.d() != null; i11++) {
            d dVar = this.f88599a;
            a.EnumC1307a enumC1307a2 = a.f88560e;
            if (dVar.c(enumC1307a2) && !this.f88599a.d().e().equals("end")) {
                h(enumC1307a2);
            }
            if (this.f88599a.d() == null || (this.f88599a.c(enumC1307a2) && this.f88599a.d().e().equals("end"))) {
                break;
            }
            map.put(h(a.f88561f).e(), l());
        }
        a.EnumC1307a enumC1307a3 = a.f88560e;
        i(enumC1307a3, "end");
        o(enumC1307a3, "readonly");
        i(enumC1307a3, "def");
        return map;
    }

    private void w(String str) throws IOException {
        List<a> listL = l();
        if (str.equals("FontName")) {
            this.f88600b.f88574a = listL.get(0).e();
            return;
        }
        if (str.equals("PaintType")) {
            this.f88600b.f88576c = listL.get(0).f();
            return;
        }
        if (str.equals("FontType")) {
            this.f88600b.f88577d = listL.get(0).f();
            return;
        }
        if (str.equals("FontMatrix")) {
            this.f88600b.f88579e = a(listL);
            return;
        }
        if (str.equals("FontBBox")) {
            this.f88600b.f88580f = a(listL);
            return;
        }
        if (str.equals("UniqueID")) {
            this.f88600b.f88581g = listL.get(0).f();
        } else if (str.equals("StrokeWidth")) {
            this.f88600b.f88582h = listL.get(0).b();
        } else if (str.equals("FID")) {
            this.f88600b.f88583i = listL.get(0).e();
        }
    }

    private void x(int i11) throws IOException {
        int iF = h(a.f88563h).f();
        for (int i12 = 0; i12 < iF; i12++) {
            this.f88600b.X.add(null);
        }
        i(a.f88560e, "array");
        for (int i13 = 0; i13 < iF && this.f88599a.d() != null; i13++) {
            d dVar = this.f88599a;
            a.EnumC1307a enumC1307a = a.f88560e;
            if (!dVar.c(enumC1307a) || !this.f88599a.d().e().equals("dup")) {
                break;
            }
            i(enumC1307a, "dup");
            a.EnumC1307a enumC1307a2 = a.f88563h;
            a aVarH = h(enumC1307a2);
            h(enumC1307a2);
            a aVarH2 = h(a.f88568m);
            int iF2 = aVarH.f();
            if (iF2 < this.f88600b.X.size()) {
                this.f88600b.X.set(iF2, b(aVarH2.c(), 4330, i11));
            }
            u();
        }
        k();
    }

    private List<a> y() throws IOException {
        ArrayList arrayList = new ArrayList();
        a aVarB = this.f88599a.b();
        if (this.f88599a.d() != null) {
            arrayList.add(aVarB);
            if (aVarB.d() == a.f88564i) {
                int i11 = 1;
                while (this.f88599a.d() != null) {
                    if (this.f88599a.c(a.f88564i)) {
                        i11++;
                    }
                    a aVarB2 = this.f88599a.b();
                    arrayList.add(aVarB2);
                    if (aVarB2.d() != a.f88565j || i11 - 1 != 0) {
                    }
                }
            } else if (aVarB.d() == a.f88566k) {
                arrayList.addAll(s());
            } else if (aVarB.d() == a.f88569n) {
                h(a.f88570o);
                return arrayList;
            }
            q(arrayList);
            return arrayList;
        }
        return arrayList;
    }

    public c e(byte[] bArr, byte[] bArr2) throws IOException {
        this.f88600b = new c(bArr, bArr2);
        try {
            f(bArr);
            if (bArr2.length > 0) {
                g(bArr2);
            }
            return this.f88600b;
        } catch (NumberFormatException e11) {
            throw new IOException(e11);
        }
    }
}
