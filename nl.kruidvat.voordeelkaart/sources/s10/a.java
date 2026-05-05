package s10;

import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.StringTokenizer;

/* JADX INFO: compiled from: AFMParser.java */
/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f66958a;

    public a(InputStream inputStream) {
        this.f66958a = inputStream;
    }

    private String a(String str) throws IOException {
        if (str.length() < 2) {
            throw new IOException("Error: Expected hex string of length >= 2 not='" + str);
        }
        if (str.charAt(0) != '<' || str.charAt(str.length() - 1) != '>') {
            throw new IOException("String should be enclosed by angle brackets '" + str + "'");
        }
        String strSubstring = str.substring(1, str.length() - 1);
        byte[] bArr = new byte[strSubstring.length() / 2];
        for (int i11 = 0; i11 < strSubstring.length(); i11 += 2) {
            try {
                bArr[i11 / 2] = (byte) Integer.parseInt(Character.toString(strSubstring.charAt(i11)) + strSubstring.charAt(i11 + 1), 16);
            } catch (NumberFormatException e11) {
                throw new IOException("Error parsing AFM file:" + e11);
            }
        }
        return new String(bArr, z10.b.f91334a);
    }

    private boolean b(int i11) {
        return i11 == 13 || i11 == 10;
    }

    private boolean c(int i11) {
        return i11 == 32 || i11 == 9 || i11 == 13 || i11 == 10;
    }

    private b e() throws IOException {
        b bVar = new b();
        StringTokenizer stringTokenizer = new StringTokenizer(m());
        while (stringTokenizer.hasMoreTokens()) {
            try {
                String strNextToken = stringTokenizer.nextToken();
                if (strNextToken.equals("C")) {
                    bVar.f(Integer.parseInt(stringTokenizer.nextToken()));
                    o(stringTokenizer);
                } else if (strNextToken.equals("CH")) {
                    bVar.f(Integer.parseInt(stringTokenizer.nextToken(), 16));
                    o(stringTokenizer);
                } else if (strNextToken.equals("WX")) {
                    bVar.p(Float.parseFloat(stringTokenizer.nextToken()));
                    o(stringTokenizer);
                } else if (strNextToken.equals("W0X")) {
                    bVar.k(Float.parseFloat(stringTokenizer.nextToken()));
                    o(stringTokenizer);
                } else if (strNextToken.equals("W1X")) {
                    bVar.n(Float.parseFloat(stringTokenizer.nextToken()));
                    o(stringTokenizer);
                } else if (strNextToken.equals("WY")) {
                    bVar.q(Float.parseFloat(stringTokenizer.nextToken()));
                    o(stringTokenizer);
                } else if (strNextToken.equals("W0Y")) {
                    bVar.l(Float.parseFloat(stringTokenizer.nextToken()));
                    o(stringTokenizer);
                } else if (strNextToken.equals("W1Y")) {
                    bVar.o(Float.parseFloat(stringTokenizer.nextToken()));
                    o(stringTokenizer);
                } else if (strNextToken.equals("W")) {
                    bVar.i(new float[]{Float.parseFloat(stringTokenizer.nextToken()), Float.parseFloat(stringTokenizer.nextToken())});
                    o(stringTokenizer);
                } else if (strNextToken.equals("W0")) {
                    bVar.j(new float[]{Float.parseFloat(stringTokenizer.nextToken()), Float.parseFloat(stringTokenizer.nextToken())});
                    o(stringTokenizer);
                } else if (strNextToken.equals("W1")) {
                    bVar.m(new float[]{Float.parseFloat(stringTokenizer.nextToken()), Float.parseFloat(stringTokenizer.nextToken())});
                    o(stringTokenizer);
                } else if (strNextToken.equals("VV")) {
                    bVar.h(new float[]{Float.parseFloat(stringTokenizer.nextToken()), Float.parseFloat(stringTokenizer.nextToken())});
                    o(stringTokenizer);
                } else if (strNextToken.equals("N")) {
                    bVar.g(stringTokenizer.nextToken());
                    o(stringTokenizer);
                } else if (strNextToken.equals("B")) {
                    z10.a aVar = new z10.a();
                    aVar.f(Float.parseFloat(stringTokenizer.nextToken()));
                    aVar.g(Float.parseFloat(stringTokenizer.nextToken()));
                    aVar.h(Float.parseFloat(stringTokenizer.nextToken()));
                    aVar.i(Float.parseFloat(stringTokenizer.nextToken()));
                    bVar.e(aVar);
                    o(stringTokenizer);
                } else {
                    if (!strNextToken.equals(i.f21760u)) {
                        throw new IOException("Unknown CharMetrics command '" + strNextToken + "'");
                    }
                    g gVar = new g();
                    gVar.b(stringTokenizer.nextToken());
                    gVar.a(stringTokenizer.nextToken());
                    bVar.a(gVar);
                    o(stringTokenizer);
                }
            } catch (NumberFormatException e11) {
                throw new IOException("Error: Corrupt AFM document:" + e11);
            }
        }
        return bVar;
    }

    private c f() throws IOException {
        c cVar = new c();
        StringTokenizer stringTokenizer = new StringTokenizer(m(), " ;");
        String strNextToken = stringTokenizer.nextToken();
        if (!strNextToken.equals("CC")) {
            throw new IOException("Expected 'CC' actual='" + strNextToken + "'");
        }
        cVar.b(stringTokenizer.nextToken());
        try {
            int i11 = Integer.parseInt(stringTokenizer.nextToken());
            for (int i12 = 0; i12 < i11; i12++) {
                d dVar = new d();
                String strNextToken2 = stringTokenizer.nextToken();
                if (!strNextToken2.equals("PCC")) {
                    throw new IOException("Expected 'PCC' actual='" + strNextToken2 + "'");
                }
                String strNextToken3 = stringTokenizer.nextToken();
                try {
                    int i13 = Integer.parseInt(stringTokenizer.nextToken());
                    int i14 = Integer.parseInt(stringTokenizer.nextToken());
                    dVar.a(strNextToken3);
                    dVar.b(i13);
                    dVar.c(i14);
                    cVar.a(dVar);
                } catch (NumberFormatException e11) {
                    throw new IOException("Error parsing AFM document:" + e11);
                }
            }
            return cVar;
        } catch (NumberFormatException e12) {
            throw new IOException("Error parsing AFM document:" + e12);
        }
    }

    private e g(boolean z11) throws IOException {
        String strN;
        e eVar = new e();
        String strN2 = n();
        if (!"StartFontMetrics".equals(strN2)) {
            throw new IOException("Error: The AFM file should start with StartFontMetrics and not '" + strN2 + "'");
        }
        eVar.t(k());
        boolean z12 = false;
        while (true) {
            strN = n();
            if ("EndFontMetrics".equals(strN)) {
                break;
            }
            if ("FontName".equals(strN)) {
                eVar.G(m());
            } else if ("FullName".equals(strN)) {
                eVar.I(m());
            } else if ("FamilyName".equals(strN)) {
                eVar.D(m());
            } else if ("Weight".equals(strN)) {
                eVar.T(m());
            } else if ("FontBBox".equals(strN)) {
                z10.a aVar = new z10.a();
                aVar.f(k());
                aVar.g(k());
                aVar.h(k());
                aVar.i(k());
                eVar.F(aVar);
            } else if ("Version".equals(strN)) {
                eVar.H(m());
            } else if ("Notice".equals(strN)) {
                eVar.N(m());
            } else if ("EncodingScheme".equals(strN)) {
                eVar.B(m());
            } else if ("MappingScheme".equals(strN)) {
                eVar.M(l());
            } else if ("EscChar".equals(strN)) {
                eVar.C(l());
            } else if ("CharacterSet".equals(strN)) {
                eVar.y(m());
            } else if ("Characters".equals(strN)) {
                eVar.z(l());
            } else if ("IsBaseFont".equals(strN)) {
                eVar.J(j());
            } else if ("VVector".equals(strN)) {
                eVar.S(new float[]{k(), k()});
            } else if ("IsFixedV".equals(strN)) {
                eVar.K(j());
            } else if ("CapHeight".equals(strN)) {
                eVar.v(k());
            } else if ("XHeight".equals(strN)) {
                eVar.U(k());
            } else if ("Ascender".equals(strN)) {
                eVar.u(k());
            } else if ("Descender".equals(strN)) {
                eVar.A(k());
            } else if ("StdHW".equals(strN)) {
                eVar.O(k());
            } else if ("StdVW".equals(strN)) {
                eVar.P(k());
            } else if ("Comment".equals(strN)) {
                eVar.a(m());
            } else if ("UnderlinePosition".equals(strN)) {
                eVar.Q(k());
            } else if ("UnderlineThickness".equals(strN)) {
                eVar.R(k());
            } else if ("ItalicAngle".equals(strN)) {
                eVar.L(k());
            } else if ("CharWidth".equals(strN)) {
                eVar.x(new float[]{k(), k()});
            } else if ("IsFixedPitch".equals(strN)) {
                eVar.E(j());
            } else if ("StartCharMetrics".equals(strN)) {
                int iL = l();
                ArrayList arrayList = new ArrayList(iL);
                for (int i11 = 0; i11 < iL; i11++) {
                    arrayList.add(e());
                }
                String strN3 = n();
                if (!strN3.equals("EndCharMetrics")) {
                    throw new IOException("Error: Expected 'EndCharMetrics' actual '" + strN3 + "'");
                }
                eVar.w(arrayList);
                z12 = true;
            } else if (!z11 && "StartComposites".equals(strN)) {
                int iL2 = l();
                for (int i12 = 0; i12 < iL2; i12++) {
                    eVar.b(f());
                }
                String strN4 = n();
                if (!strN4.equals("EndComposites")) {
                    throw new IOException("Error: Expected 'EndComposites' actual '" + strN4 + "'");
                }
            } else {
                if (z11 || !"StartKernData".equals(strN)) {
                    break;
                }
                h(eVar);
            }
        }
        if (!z11 || !z12) {
            throw new IOException("Unknown AFM key '" + strN + "'");
        }
        return eVar;
    }

    private void h(e eVar) throws IOException {
        while (true) {
            String strN = n();
            if (strN.equals("EndKernData")) {
                return;
            }
            int i11 = 0;
            if ("StartTrackKern".equals(strN)) {
                int iL = l();
                while (i11 < iL) {
                    h hVar = new h();
                    hVar.a(l());
                    hVar.e(k());
                    hVar.d(k());
                    hVar.c(k());
                    hVar.b(k());
                    eVar.f(hVar);
                    i11++;
                }
                String strN2 = n();
                if (!strN2.equals("EndTrackKern")) {
                    throw new IOException("Error: Expected 'EndTrackKern' actual '" + strN2 + "'");
                }
            } else if ("StartKernPairs".equals(strN)) {
                int iL2 = l();
                while (i11 < iL2) {
                    eVar.c(i());
                    i11++;
                }
                String strN3 = n();
                if (!strN3.equals("EndKernPairs")) {
                    throw new IOException("Error: Expected 'EndKernPairs' actual '" + strN3 + "'");
                }
            } else if ("StartKernPairs0".equals(strN)) {
                int iL3 = l();
                while (i11 < iL3) {
                    eVar.d(i());
                    i11++;
                }
                String strN4 = n();
                if (!strN4.equals("EndKernPairs")) {
                    throw new IOException("Error: Expected 'EndKernPairs' actual '" + strN4 + "'");
                }
            } else {
                if (!"StartKernPairs1".equals(strN)) {
                    throw new IOException("Unknown kerning data type '" + strN + "'");
                }
                int iL4 = l();
                while (i11 < iL4) {
                    eVar.e(i());
                    i11++;
                }
                String strN5 = n();
                if (!strN5.equals("EndKernPairs")) {
                    throw new IOException("Error: Expected 'EndKernPairs' actual '" + strN5 + "'");
                }
            }
        }
    }

    private f i() throws IOException {
        f fVar = new f();
        String strN = n();
        if ("KP".equals(strN)) {
            fVar.a(n());
            fVar.b(n());
            fVar.c(k());
            fVar.d(k());
            return fVar;
        }
        if ("KPH".equals(strN)) {
            fVar.a(a(n()));
            fVar.b(a(n()));
            fVar.c(k());
            fVar.d(k());
            return fVar;
        }
        if ("KPX".equals(strN)) {
            fVar.a(n());
            fVar.b(n());
            fVar.c(k());
            fVar.d(0.0f);
            return fVar;
        }
        if ("KPY".equals(strN)) {
            fVar.a(n());
            fVar.b(n());
            fVar.c(0.0f);
            fVar.d(k());
            return fVar;
        }
        throw new IOException("Error expected kern pair command actual='" + strN + "'");
    }

    private boolean j() throws IOException {
        return Boolean.parseBoolean(n());
    }

    private float k() throws IOException {
        return Float.parseFloat(n());
    }

    private int l() throws IOException {
        try {
            return Integer.parseInt(n());
        } catch (NumberFormatException e11) {
            throw new IOException("Error parsing AFM document:" + e11);
        }
    }

    private String m() throws IOException {
        StringBuilder sb2 = new StringBuilder(60);
        int i11 = this.f66958a.read();
        while (c(i11)) {
            i11 = this.f66958a.read();
        }
        sb2.append((char) i11);
        int i12 = this.f66958a.read();
        while (i12 != -1 && !b(i12)) {
            sb2.append((char) i12);
            i12 = this.f66958a.read();
        }
        return sb2.toString();
    }

    private String n() throws IOException {
        StringBuilder sb2 = new StringBuilder(24);
        int i11 = this.f66958a.read();
        while (c(i11)) {
            i11 = this.f66958a.read();
        }
        sb2.append((char) i11);
        int i12 = this.f66958a.read();
        while (i12 != -1 && !c(i12)) {
            sb2.append((char) i12);
            i12 = this.f66958a.read();
        }
        return sb2.toString();
    }

    private void o(StringTokenizer stringTokenizer) throws IOException {
        if (!stringTokenizer.hasMoreTokens()) {
            throw new IOException("CharMetrics is missing a semicolon after a command");
        }
        String strNextToken = stringTokenizer.nextToken();
        if (";".equals(strNextToken)) {
            return;
        }
        throw new IOException("Error: Expected semicolon in stream actual='" + strNextToken + "'");
    }

    public e d(boolean z11) throws IOException {
        return g(z11);
    }
}
