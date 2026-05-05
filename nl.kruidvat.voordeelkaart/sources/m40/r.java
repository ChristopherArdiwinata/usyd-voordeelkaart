package m40;

import t50.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class r {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ r[] $VALUES;
    public static final r UBYTEARRAY;
    public static final r UINTARRAY;
    public static final r ULONGARRAY;
    public static final r USHORTARRAY;
    private final t50.b classId;
    private final t50.f typeName;

    static {
        b.a aVar = t50.b.f71088d;
        UBYTEARRAY = new r("UBYTEARRAY", 0, b.a.b(aVar, "kotlin/UByteArray", false, 2, null));
        USHORTARRAY = new r("USHORTARRAY", 1, b.a.b(aVar, "kotlin/UShortArray", false, 2, null));
        UINTARRAY = new r("UINTARRAY", 2, b.a.b(aVar, "kotlin/UIntArray", false, 2, null));
        ULONGARRAY = new r("ULONGARRAY", 3, b.a.b(aVar, "kotlin/ULongArray", false, 2, null));
        r[] rVarArrA = a();
        $VALUES = rVarArrA;
        $ENTRIES = r30.b.a(rVarArrA);
    }

    private r(String str, int i11, t50.b bVar) {
        this.classId = bVar;
        this.typeName = bVar.h();
    }

    private static final /* synthetic */ r[] a() {
        return new r[]{UBYTEARRAY, USHORTARRAY, UINTARRAY, ULONGARRAY};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }

    public final t50.f b() {
        return this.typeName;
    }
}
