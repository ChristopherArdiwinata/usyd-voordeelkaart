package vf0;

import com.adyen.threeds2.R;
import java.io.IOException;
import java.util.Hashtable;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f;
import org.bouncycastle.asn1.j0;
import ti0.j;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    public static void a(StringBuffer stringBuffer, uf0.b bVar, Hashtable hashtable) {
        if (!bVar.l()) {
            if (bVar.h() != null) {
                b(stringBuffer, bVar.h(), hashtable);
                return;
            }
            return;
        }
        uf0.a[] aVarArrJ = bVar.j();
        boolean z11 = true;
        for (int i11 = 0; i11 != aVarArrJ.length; i11++) {
            if (z11) {
                z11 = false;
            } else {
                stringBuffer.append('+');
            }
            b(stringBuffer, aVarArrJ[i11], hashtable);
        }
    }

    public static void b(StringBuffer stringBuffer, uf0.a aVar, Hashtable hashtable) {
        String strY = (String) hashtable.get(aVar.i());
        if (strY == null) {
            strY = aVar.i().y();
        }
        stringBuffer.append(strY);
        stringBuffer.append('=');
        stringBuffer.append(i(aVar.j()));
    }

    private static boolean c(uf0.a aVar, uf0.a aVar2) {
        if (aVar == aVar2) {
            return true;
        }
        return aVar != null && aVar2 != null && aVar.i().o(aVar2.i()) && d(aVar.j()).equals(d(aVar2.j()));
    }

    public static String d(f fVar) {
        return e(i(fVar));
    }

    public static String e(String str) {
        int i11 = 0;
        if (str.length() > 0 && str.charAt(0) == '#') {
            ti0.c cVarF = f(str);
            if (cVarF instanceof c0) {
                str = ((c0) cVarF).getString();
            }
        }
        String strF = j.f(str);
        int length = strF.length();
        if (length < 2) {
            return strF;
        }
        int i12 = length - 1;
        while (i11 < i12 && strF.charAt(i11) == '\\' && strF.charAt(i11 + 1) == ' ') {
            i11 += 2;
        }
        int i13 = i11 + 1;
        int i14 = i12;
        while (i14 > i13 && strF.charAt(i14 - 1) == '\\' && strF.charAt(i14) == ' ') {
            i14 -= 2;
        }
        if (i11 > 0 || i14 < i12) {
            strF = strF.substring(i11, i14 + 1);
        }
        return h(strF);
    }

    private static ASN1Primitive f(String str) {
        try {
            return ASN1Primitive.p(org.bouncycastle.util.encoders.a.b(str, 1, str.length() - 1));
        } catch (IOException e11) {
            throw new IllegalStateException("unknown encoding in name: " + e11);
        }
    }

    public static boolean g(uf0.b bVar, uf0.b bVar2) {
        if (bVar.size() != bVar2.size()) {
            return false;
        }
        uf0.a[] aVarArrJ = bVar.j();
        uf0.a[] aVarArrJ2 = bVar2.j();
        if (aVarArrJ.length != aVarArrJ2.length) {
            return false;
        }
        for (int i11 = 0; i11 != aVarArrJ.length; i11++) {
            if (!c(aVarArrJ[i11], aVarArrJ2[i11])) {
                return false;
            }
        }
        return true;
    }

    public static String h(String str) {
        if (str.indexOf("  ") < 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char cCharAt = str.charAt(0);
        stringBuffer.append(cCharAt);
        for (int i11 = 1; i11 < str.length(); i11++) {
            char cCharAt2 = str.charAt(i11);
            if (cCharAt != ' ' || cCharAt2 != ' ') {
                stringBuffer.append(cCharAt2);
                cCharAt = cCharAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static String i(f fVar) {
        StringBuffer stringBuffer = new StringBuffer();
        int i11 = 0;
        if (!(fVar instanceof c0) || (fVar instanceof j0)) {
            try {
                stringBuffer.append('#');
                stringBuffer.append(org.bouncycastle.util.encoders.a.e(fVar.d().g("DER")));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        } else {
            String string = ((c0) fVar).getString();
            if (string.length() > 0 && string.charAt(0) == '#') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(string);
        }
        int length = stringBuffer.length();
        int i12 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 2 : 0;
        while (i12 != length) {
            char cCharAt = stringBuffer.charAt(i12);
            if (cCharAt != '\"' && cCharAt != '\\' && cCharAt != '+' && cCharAt != ',') {
                switch (cCharAt) {
                    case R.styleable.AppCompatTheme_colorSwitchThumbNormal /* 59 */:
                    case R.styleable.AppCompatTheme_controlBackground /* 60 */:
                    case R.styleable.AppCompatTheme_dialogCornerRadius /* 61 */:
                    case R.styleable.AppCompatTheme_dialogPreferredPadding /* 62 */:
                        break;
                    default:
                        i12++;
                        break;
                }
            }
            stringBuffer.insert(i12, "\\");
            i12 += 2;
            length++;
        }
        if (stringBuffer.length() > 0) {
            while (stringBuffer.length() > i11 && stringBuffer.charAt(i11) == ' ') {
                stringBuffer.insert(i11, "\\");
                i11 += 2;
            }
        }
        for (int length2 = stringBuffer.length() - 1; length2 >= i11 && stringBuffer.charAt(length2) == ' '; length2--) {
            stringBuffer.insert(length2, '\\');
        }
        return stringBuffer.toString();
    }
}
