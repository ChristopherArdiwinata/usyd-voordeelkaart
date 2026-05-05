package lo;

/* JADX INFO: compiled from: JavaFloatParser.java */
/* JADX INFO: loaded from: classes.dex */
public class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x f48711a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y f48712b = new y();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final z f48713c = new z();

    public static float a(CharSequence charSequence) throws NumberFormatException {
        return b(charSequence, 0, charSequence.length());
    }

    public static float b(CharSequence charSequence, int i11, int i12) throws NumberFormatException {
        return Float.intBitsToFloat((int) f48713c.f(charSequence, i11, i12));
    }
}
