package lo;

import java.math.BigDecimal;

/* JADX INFO: compiled from: JavaBigDecimalParser.java */
/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l f48737a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m f48738b = new m();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n f48739c = new n();

    public static BigDecimal a(CharSequence charSequence) throws NumberFormatException {
        return b(charSequence, 0, charSequence.length());
    }

    public static BigDecimal b(CharSequence charSequence, int i11, int i12) throws NumberFormatException {
        return f48739c.c(charSequence, i11, i12);
    }
}
