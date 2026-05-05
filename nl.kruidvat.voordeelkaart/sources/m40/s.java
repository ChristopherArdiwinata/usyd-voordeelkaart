package m40;

import t50.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: UnsignedType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class s {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ s[] $VALUES;
    public static final s UBYTE;
    public static final s UINT;
    public static final s ULONG;
    public static final s USHORT;
    private final t50.b arrayClassId;
    private final t50.b classId;
    private final t50.f typeName;

    static {
        b.a aVar = t50.b.f71088d;
        UBYTE = new s("UBYTE", 0, b.a.b(aVar, "kotlin/UByte", false, 2, null));
        USHORT = new s("USHORT", 1, b.a.b(aVar, "kotlin/UShort", false, 2, null));
        UINT = new s("UINT", 2, b.a.b(aVar, "kotlin/UInt", false, 2, null));
        ULONG = new s("ULONG", 3, b.a.b(aVar, "kotlin/ULong", false, 2, null));
        s[] sVarArrA = a();
        $VALUES = sVarArrA;
        $ENTRIES = r30.b.a(sVarArrA);
    }

    private s(String str, int i11, t50.b bVar) {
        this.classId = bVar;
        t50.f fVarH = bVar.h();
        this.typeName = fVarH;
        t50.c cVarF = bVar.f();
        t50.f fVarI = t50.f.i(fVarH.b() + "Array");
        kotlin.jvm.internal.s.h(fVarI, "identifier(...)");
        this.arrayClassId = new t50.b(cVarF, fVarI);
    }

    private static final /* synthetic */ s[] a() {
        return new s[]{UBYTE, USHORT, UINT, ULONG};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) $VALUES.clone();
    }

    public final t50.b b() {
        return this.arrayClassId;
    }

    public final t50.b c() {
        return this.classId;
    }

    public final t50.f d() {
        return this.typeName;
    }
}
