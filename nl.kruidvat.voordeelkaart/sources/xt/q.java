package xt;

/* JADX INFO: compiled from: SubtleUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public final class q {
    @Deprecated
    public static int a() {
        Integer numA = rt.s.a();
        if (numA != null) {
            return numA.intValue();
        }
        return -1;
    }

    public static boolean b() {
        return "The Android Project".equals(System.getProperty("java.vendor"));
    }
}
