package lo;

/* JADX INFO: compiled from: JavaDoubleParser.java */
/* JADX INFO: loaded from: classes.dex */
public class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final t f48743a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final u f48744b = new u();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final v f48745c = new v();

    public static double a(CharSequence charSequence) throws NumberFormatException {
        return b(charSequence, 0, charSequence.length());
    }

    public static double b(CharSequence charSequence, int i11, int i12) throws NumberFormatException {
        return Double.longBitsToDouble(f48745c.f(charSequence, i11, i12));
    }
}
