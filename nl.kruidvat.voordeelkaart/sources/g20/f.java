package g20;

import java.io.IOException;
import java.math.BigDecimal;

/* JADX INFO: compiled from: COSFloat.java */
/* JADX INFO: loaded from: classes5.dex */
public class f extends k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BigDecimal f30870d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f30871e;

    public f(float f11) {
        BigDecimal bigDecimal = new BigDecimal(String.valueOf(f11));
        this.f30870d = bigDecimal;
        this.f30871e = b1(bigDecimal.toPlainString());
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void X0() {
        /*
            r8 = this;
            java.math.BigDecimal r0 = r8.f30870d
            float r0 = r0.floatValue()
            java.math.BigDecimal r1 = r8.f30870d
            double r1 = r1.doubleValue()
            r3 = -8388608(0xffffffffff800000, float:-Infinity)
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r4 = 2139095040(0x7f800000, float:Infinity)
            r5 = 1
            if (r3 == 0) goto L30
            int r3 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r3 != 0) goto L1a
            goto L30
        L1a:
            r3 = 0
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 != 0) goto L4a
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L4a
            double r1 = java.lang.Math.abs(r1)
            r3 = 4039728865751334912(0x3810000000000000, double:1.1754943508222875E-38)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L4a
            goto L4b
        L30:
            double r1 = java.lang.Math.abs(r1)
            r6 = 5183643170566569984(0x47efffffe0000000, double:3.4028234663852886E38)
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 <= 0) goto L4a
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 != 0) goto L43
            r0 = r5
            goto L44
        L43:
            r0 = -1
        L44:
            float r0 = (float) r0
            r1 = 2139095039(0x7f7fffff, float:3.4028235E38)
            float r0 = r0 * r1
            goto L4b
        L4a:
            r5 = 0
        L4b:
            if (r5 == 0) goto L5e
            double r0 = (double) r0
            java.math.BigDecimal r0 = java.math.BigDecimal.valueOf(r0)
            r8.f30870d = r0
            java.lang.String r0 = r0.toPlainString()
            java.lang.String r0 = r8.b1(r0)
            r8.f30871e = r0
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g20.f.X0():void");
    }

    private String b1(String str) {
        if (str.indexOf(46) > -1 && !str.endsWith(".0")) {
            while (str.endsWith(com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.d.R2) && !str.endsWith(".0")) {
                str = str.substring(0, str.length() - 1);
            }
        }
        return str;
    }

    @Override // g20.k
    public int D0() {
        return this.f30870d.intValue();
    }

    @Override // g20.k
    public long W0() {
        return this.f30870d.longValue();
    }

    public boolean equals(Object obj) {
        return (obj instanceof f) && Float.floatToIntBits(((f) obj).f30870d.floatValue()) == Float.floatToIntBits(this.f30870d.floatValue());
    }

    public int hashCode() {
        return this.f30870d.hashCode();
    }

    @Override // g20.k
    public float r0() {
        return this.f30870d.floatValue();
    }

    public String toString() {
        return "COSFloat{" + this.f30871e + "}";
    }

    public f(String str) throws IOException {
        try {
            this.f30871e = str;
            this.f30870d = new BigDecimal(this.f30871e);
            X0();
        } catch (NumberFormatException e11) {
            if (str.startsWith("--")) {
                this.f30871e = str.substring(1);
            } else if (str.matches("^0\\.0*\\-\\d+")) {
                this.f30871e = "-" + this.f30871e.replaceFirst("\\-", "");
            } else {
                throw new IOException("Error expected floating point number actual='" + str + "'", e11);
            }
            try {
                this.f30870d = new BigDecimal(this.f30871e);
                X0();
            } catch (NumberFormatException e12) {
                throw new IOException("Error expected floating point number actual='" + str + "'", e12);
            }
        }
    }
}
