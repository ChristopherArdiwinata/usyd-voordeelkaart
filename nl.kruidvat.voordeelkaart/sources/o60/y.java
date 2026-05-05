package o60;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class y {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ y[] $VALUES;
    private final String presentation;
    public static final y IN = new y("IN", 0, "in");
    public static final y OUT = new y("OUT", 1, "out");
    public static final y INV = new y("INV", 2, "");

    static {
        y[] yVarArrA = a();
        $VALUES = yVarArrA;
        $ENTRIES = r30.b.a(yVarArrA);
    }

    private y(String str, int i11, String str2) {
        this.presentation = str2;
    }

    private static final /* synthetic */ y[] a() {
        return new y[]{IN, OUT, INV};
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.presentation;
    }
}
