package org.bouncycastle.asn1;

/* JADX INFO: loaded from: classes6.dex */
public abstract class l0 {
    static f0 a(f0 f0Var) {
        return b(f0Var, 128);
    }

    static f0 b(f0 f0Var, int i11) {
        if (f0Var.F(i11)) {
            return f0Var;
        }
        throw new IllegalStateException("Expected " + c(i11) + " tag but found " + d(f0Var));
    }

    public static String c(int i11) {
        return i11 != 64 ? i11 != 128 ? i11 != 192 ? "UNIVERSAL" : "PRIVATE" : "CONTEXT" : "APPLICATION";
    }

    public static String d(f0 f0Var) {
        return c(f0Var.C());
    }

    public static String e(int i11, int i12) {
        StringBuilder sb2;
        String str;
        if (i11 == 64) {
            sb2 = new StringBuilder();
            str = "[APPLICATION ";
        } else if (i11 == 128) {
            sb2 = new StringBuilder();
            str = "[CONTEXT ";
        } else if (i11 != 192) {
            sb2 = new StringBuilder();
            str = "[UNIVERSAL ";
        } else {
            sb2 = new StringBuilder();
            str = "[PRIVATE ";
        }
        sb2.append(str);
        sb2.append(i12);
        sb2.append("]");
        return sb2.toString();
    }

    public static String f(f0 f0Var) {
        return e(f0Var.C(), f0Var.D());
    }
}
