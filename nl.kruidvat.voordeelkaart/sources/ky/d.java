package ky;

import com.google.zxing.WriterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: Code128Writer.java */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends o {

    /* JADX INFO: compiled from: Code128Writer.java */
    private enum a {
        UNCODABLE,
        ONE_DIGIT,
        TWO_DIGITS,
        FNC_1
    }

    private static int f(CharSequence charSequence, int i11, int i12) {
        a aVar;
        a aVarG;
        a aVarG2;
        a aVarG3 = g(charSequence, i11);
        a aVar2 = a.UNCODABLE;
        if (aVarG3 != aVar2 && aVarG3 != (aVar = a.ONE_DIGIT)) {
            if (i12 != 99) {
                if (i12 == 100) {
                    a aVar3 = a.FNC_1;
                    if (aVarG3 != aVar3 && (aVarG = g(charSequence, i11 + 2)) != aVar2 && aVarG != aVar) {
                        if (aVarG == aVar3) {
                            return g(charSequence, i11 + 3) == a.TWO_DIGITS ? 99 : 100;
                        }
                        int i13 = i11 + 4;
                        while (true) {
                            aVarG2 = g(charSequence, i13);
                            if (aVarG2 != a.TWO_DIGITS) {
                                break;
                            }
                            i13 += 2;
                        }
                        return aVarG2 == a.ONE_DIGIT ? 100 : 99;
                    }
                } else {
                    if (aVarG3 == a.FNC_1) {
                        aVarG3 = g(charSequence, i11 + 1);
                    }
                    if (aVarG3 == a.TWO_DIGITS) {
                        return 99;
                    }
                }
            }
            return i12;
        }
        return 100;
    }

    private static a g(CharSequence charSequence, int i11) {
        int length = charSequence.length();
        if (i11 >= length) {
            return a.UNCODABLE;
        }
        char cCharAt = charSequence.charAt(i11);
        if (cCharAt == 241) {
            return a.FNC_1;
        }
        if (cCharAt < '0' || cCharAt > '9') {
            return a.UNCODABLE;
        }
        int i12 = i11 + 1;
        if (i12 >= length) {
            return a.ONE_DIGIT;
        }
        char cCharAt2 = charSequence.charAt(i12);
        return (cCharAt2 < '0' || cCharAt2 > '9') ? a.ONE_DIGIT : a.TWO_DIGITS;
    }

    @Override // ky.o, com.google.zxing.e
    public gy.b a(String str, com.google.zxing.a aVar, int i11, int i12, Map<com.google.zxing.c, ?> map) throws WriterException {
        if (aVar == com.google.zxing.a.CODE_128) {
            return super.a(str, aVar, i11, i12, map);
        }
        throw new IllegalArgumentException("Can only encode CODE_128, but got " + aVar);
    }

    @Override // ky.o
    public boolean[] c(String str) {
        int length = str.length();
        if (length <= 0 || length > 80) {
            throw new IllegalArgumentException("Contents length should be between 1 and 80 characters, but got " + length);
        }
        int iB = 0;
        for (int i11 = 0; i11 < length; i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < ' ' || cCharAt > '~') {
                switch (cCharAt) {
                    case 241:
                    case 242:
                    case 243:
                    case 244:
                        break;
                    default:
                        throw new IllegalArgumentException("Bad character in input: " + cCharAt);
                }
            }
        }
        ArrayList<int[]> arrayList = new ArrayList();
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1;
        while (i12 < length) {
            int iF = f(str, i12, i14);
            int iCharAt = 100;
            if (iF == i14) {
                switch (str.charAt(i12)) {
                    case 241:
                        iCharAt = 102;
                        break;
                    case 242:
                        iCharAt = 97;
                        break;
                    case 243:
                        iCharAt = 96;
                        break;
                    case 244:
                        break;
                    default:
                        if (i14 == 100) {
                            iCharAt = str.charAt(i12) - ' ';
                        } else {
                            iCharAt = Integer.parseInt(str.substring(i12, i12 + 2));
                            i12++;
                        }
                        break;
                }
                i12++;
            } else {
                iCharAt = i14 == 0 ? iF == 100 ? 104 : 105 : iF;
                i14 = iF;
            }
            arrayList.add(c.f45647a[iCharAt]);
            i13 += iCharAt * i15;
            if (i12 != 0) {
                i15++;
            }
        }
        int[][] iArr = c.f45647a;
        arrayList.add(iArr[i13 % 103]);
        arrayList.add(iArr[106]);
        int i16 = 0;
        for (int[] iArr2 : arrayList) {
            for (int i17 : iArr2) {
                i16 += i17;
            }
        }
        boolean[] zArr = new boolean[i16];
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            iB += o.b(zArr, iB, (int[]) it.next(), true);
        }
        return zArr;
    }
}
