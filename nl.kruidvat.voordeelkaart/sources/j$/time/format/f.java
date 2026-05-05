package j$.time.format;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f40625g;

    @Override // j$.time.format.i, j$.time.format.e
    public final int D(u uVar, CharSequence charSequence, int i11) {
        boolean z11 = uVar.f40680c;
        DateTimeFormatter dateTimeFormatter = uVar.f40678a;
        int i12 = (z11 || b(uVar)) ? this.f40637b : 0;
        int i13 = (uVar.f40680c || b(uVar)) ? this.f40638c : 9;
        int length = charSequence.length();
        if (i11 != length) {
            if (this.f40625g) {
                char cCharAt = charSequence.charAt(i11);
                dateTimeFormatter.f40591c.getClass();
                if (cCharAt == '.') {
                    i11++;
                } else if (i12 > 0) {
                    return ~i11;
                }
            }
            int i14 = i11;
            int i15 = i12 + i14;
            if (i15 > length) {
                return ~i14;
            }
            int iMin = Math.min(i13 + i14, length);
            int i16 = 0;
            int i17 = i14;
            while (true) {
                if (i17 >= iMin) {
                    break;
                }
                int i18 = i17 + 1;
                char cCharAt2 = charSequence.charAt(i17);
                dateTimeFormatter.f40591c.getClass();
                int i19 = cCharAt2 - '0';
                if (i19 < 0 || i19 > 9) {
                    i19 = -1;
                }
                if (i19 >= 0) {
                    i16 = (i16 * 10) + i19;
                    i17 = i18;
                } else if (i18 < i15) {
                    return ~i14;
                }
            }
            BigDecimal bigDecimalMovePointLeft = new BigDecimal(i16).movePointLeft(i17 - i14);
            j$.time.temporal.r rVarK = this.f40636a.K();
            BigDecimal bigDecimalValueOf = BigDecimal.valueOf(rVarK.f40751a);
            return uVar.f(this.f40636a, bigDecimalMovePointLeft.multiply(BigDecimal.valueOf(rVarK.f40754d).subtract(bigDecimalValueOf).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimalValueOf).longValueExact(), i14, i17);
        }
        if (i12 > 0) {
            return ~i11;
        }
        return i11;
    }

    @Override // j$.time.format.i
    public final boolean b(u uVar) {
        return uVar.f40680c && this.f40637b == this.f40638c && !this.f40625g;
    }

    public f(j$.time.temporal.o oVar, int i11, int i12, boolean z11) {
        this(oVar, i11, i12, z11, 0);
        Objects.requireNonNull(oVar, "field");
        j$.time.temporal.r rVarK = oVar.K();
        if (rVarK.f40751a != rVarK.f40752b || rVarK.f40753c != rVarK.f40754d) {
            throw new IllegalArgumentException(j$.time.c.a("Field must have a fixed set of values: ", oVar));
        }
        if (i11 < 0 || i11 > 9) {
            throw new IllegalArgumentException("Minimum width must be from 0 to 9 inclusive but was " + i11);
        }
        if (i12 < 1 || i12 > 9) {
            throw new IllegalArgumentException("Maximum width must be from 1 to 9 inclusive but was " + i12);
        }
        if (i12 >= i11) {
            return;
        }
        throw new IllegalArgumentException("Maximum width must exceed or equal the minimum width but " + i12 + " < " + i11);
    }

    public f(j$.time.temporal.o oVar, int i11, int i12, boolean z11, int i13) {
        super(oVar, i11, i12, d0.NOT_NEGATIVE, i13);
        this.f40625g = z11;
    }

    @Override // j$.time.format.i
    public final i d() {
        if (this.f40640e == -1) {
            return this;
        }
        return new f(this.f40636a, this.f40637b, this.f40638c, this.f40625g, -1);
    }

    @Override // j$.time.format.i
    public final i e(int i11) {
        return new f(this.f40636a, this.f40637b, this.f40638c, this.f40625g, this.f40640e + i11);
    }

    @Override // j$.time.format.i, j$.time.format.e
    public final boolean y(x xVar, StringBuilder sb2) {
        j$.time.temporal.o oVar = this.f40636a;
        Long lA = xVar.a(oVar);
        if (lA == null) {
            return false;
        }
        b0 b0Var = xVar.f40688b.f40591c;
        long jLongValue = lA.longValue();
        j$.time.temporal.r rVarK = oVar.K();
        rVarK.b(jLongValue, oVar);
        BigDecimal bigDecimalValueOf = BigDecimal.valueOf(rVarK.f40751a);
        BigDecimal bigDecimalAdd = BigDecimal.valueOf(rVarK.f40754d).subtract(bigDecimalValueOf).add(BigDecimal.ONE);
        BigDecimal bigDecimalSubtract = BigDecimal.valueOf(jLongValue).subtract(bigDecimalValueOf);
        RoundingMode roundingMode = RoundingMode.FLOOR;
        BigDecimal bigDecimalDivide = bigDecimalSubtract.divide(bigDecimalAdd, 9, roundingMode);
        BigDecimal bigDecimal = BigDecimal.ZERO;
        if (bigDecimalDivide.compareTo(bigDecimal) != 0) {
            bigDecimal = bigDecimalDivide.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimalDivide.stripTrailingZeros();
        }
        int iScale = bigDecimal.scale();
        boolean z11 = this.f40625g;
        int i11 = this.f40637b;
        if (iScale != 0) {
            String strSubstring = bigDecimal.setScale(Math.min(Math.max(bigDecimal.scale(), i11), this.f40638c), roundingMode).toPlainString().substring(2);
            b0Var.getClass();
            if (z11) {
                sb2.append(com.modiface.mfecommon.utils.h.f20778d);
            }
            sb2.append(strSubstring);
            return true;
        }
        if (i11 > 0) {
            if (z11) {
                b0Var.getClass();
                sb2.append(com.modiface.mfecommon.utils.h.f20778d);
            }
            for (int i12 = 0; i12 < i11; i12++) {
                b0Var.getClass();
                sb2.append('0');
            }
        }
        return true;
    }

    @Override // j$.time.format.i
    public final String toString() {
        return "Fraction(" + this.f40636a + "," + this.f40637b + "," + this.f40638c + (this.f40625g ? ",DecimalPoint" : "") + ")";
    }
}
