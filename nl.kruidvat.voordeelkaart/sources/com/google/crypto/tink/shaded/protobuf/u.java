package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DOUBLE' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: FieldType.java */
/* JADX INFO: loaded from: classes4.dex */
public final class u {
    private static final /* synthetic */ u[] $VALUES;
    public static final u BOOL;
    public static final u BOOL_LIST;
    public static final u BOOL_LIST_PACKED;
    public static final u BYTES;
    public static final u BYTES_LIST;
    public static final u DOUBLE;
    public static final u DOUBLE_LIST;
    public static final u DOUBLE_LIST_PACKED;
    private static final Type[] EMPTY_TYPES;
    public static final u ENUM;
    public static final u ENUM_LIST;
    public static final u ENUM_LIST_PACKED;
    public static final u FIXED32;
    public static final u FIXED32_LIST;
    public static final u FIXED32_LIST_PACKED;
    public static final u FIXED64;
    public static final u FIXED64_LIST;
    public static final u FIXED64_LIST_PACKED;
    public static final u FLOAT;
    public static final u FLOAT_LIST;
    public static final u FLOAT_LIST_PACKED;
    public static final u GROUP;
    public static final u GROUP_LIST;
    public static final u INT32;
    public static final u INT32_LIST;
    public static final u INT32_LIST_PACKED;
    public static final u INT64;
    public static final u INT64_LIST;
    public static final u INT64_LIST_PACKED;
    public static final u MAP;
    public static final u MESSAGE;
    public static final u MESSAGE_LIST;
    public static final u SFIXED32;
    public static final u SFIXED32_LIST;
    public static final u SFIXED32_LIST_PACKED;
    public static final u SFIXED64;
    public static final u SFIXED64_LIST;
    public static final u SFIXED64_LIST_PACKED;
    public static final u SINT32;
    public static final u SINT32_LIST;
    public static final u SINT32_LIST_PACKED;
    public static final u SINT64;
    public static final u SINT64_LIST;
    public static final u SINT64_LIST_PACKED;
    public static final u STRING;
    public static final u STRING_LIST;
    public static final u UINT32;
    public static final u UINT32_LIST;
    public static final u UINT32_LIST_PACKED;
    public static final u UINT64;
    public static final u UINT64_LIST;
    public static final u UINT64_LIST_PACKED;
    private static final u[] VALUES;
    private final b collection;
    private final Class<?> elementType;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f18915id;
    private final a0 javaType;
    private final boolean primitiveScalar;

    /* JADX INFO: compiled from: FieldType.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f18917b;

        static {
            int[] iArr = new int[a0.values().length];
            f18917b = iArr;
            try {
                iArr[a0.BYTE_STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18917b[a0.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18917b[a0.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f18916a = iArr2;
            try {
                iArr2[b.MAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f18916a[b.VECTOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f18916a[b.SCALAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: FieldType.java */
    enum b {
        SCALAR(false),
        VECTOR(true),
        PACKED_VECTOR(true),
        MAP(false);

        private final boolean isList;

        b(boolean z11) {
            this.isList = z11;
        }
    }

    static {
        b bVar = b.SCALAR;
        a0 a0Var = a0.DOUBLE;
        u uVar = new u("DOUBLE", 0, 0, bVar, a0Var);
        DOUBLE = uVar;
        a0 a0Var2 = a0.FLOAT;
        u uVar2 = new u("FLOAT", 1, 1, bVar, a0Var2);
        FLOAT = uVar2;
        a0 a0Var3 = a0.LONG;
        u uVar3 = new u("INT64", 2, 2, bVar, a0Var3);
        INT64 = uVar3;
        u uVar4 = new u("UINT64", 3, 3, bVar, a0Var3);
        UINT64 = uVar4;
        a0 a0Var4 = a0.INT;
        u uVar5 = new u("INT32", 4, 4, bVar, a0Var4);
        INT32 = uVar5;
        u uVar6 = new u("FIXED64", 5, 5, bVar, a0Var3);
        FIXED64 = uVar6;
        u uVar7 = new u("FIXED32", 6, 6, bVar, a0Var4);
        FIXED32 = uVar7;
        a0 a0Var5 = a0.BOOLEAN;
        u uVar8 = new u("BOOL", 7, 7, bVar, a0Var5);
        BOOL = uVar8;
        a0 a0Var6 = a0.STRING;
        u uVar9 = new u("STRING", 8, 8, bVar, a0Var6);
        STRING = uVar9;
        a0 a0Var7 = a0.MESSAGE;
        u uVar10 = new u("MESSAGE", 9, 9, bVar, a0Var7);
        MESSAGE = uVar10;
        a0 a0Var8 = a0.BYTE_STRING;
        u uVar11 = new u("BYTES", 10, 10, bVar, a0Var8);
        BYTES = uVar11;
        u uVar12 = new u("UINT32", 11, 11, bVar, a0Var4);
        UINT32 = uVar12;
        a0 a0Var9 = a0.ENUM;
        u uVar13 = new u("ENUM", 12, 12, bVar, a0Var9);
        ENUM = uVar13;
        u uVar14 = new u("SFIXED32", 13, 13, bVar, a0Var4);
        SFIXED32 = uVar14;
        u uVar15 = new u("SFIXED64", 14, 14, bVar, a0Var3);
        SFIXED64 = uVar15;
        u uVar16 = new u("SINT32", 15, 15, bVar, a0Var4);
        SINT32 = uVar16;
        u uVar17 = new u("SINT64", 16, 16, bVar, a0Var3);
        SINT64 = uVar17;
        u uVar18 = new u("GROUP", 17, 17, bVar, a0Var7);
        GROUP = uVar18;
        b bVar2 = b.VECTOR;
        u uVar19 = new u("DOUBLE_LIST", 18, 18, bVar2, a0Var);
        DOUBLE_LIST = uVar19;
        u uVar20 = new u("FLOAT_LIST", 19, 19, bVar2, a0Var2);
        FLOAT_LIST = uVar20;
        u uVar21 = new u("INT64_LIST", 20, 20, bVar2, a0Var3);
        INT64_LIST = uVar21;
        u uVar22 = new u("UINT64_LIST", 21, 21, bVar2, a0Var3);
        UINT64_LIST = uVar22;
        u uVar23 = new u("INT32_LIST", 22, 22, bVar2, a0Var4);
        INT32_LIST = uVar23;
        u uVar24 = new u("FIXED64_LIST", 23, 23, bVar2, a0Var3);
        FIXED64_LIST = uVar24;
        u uVar25 = new u("FIXED32_LIST", 24, 24, bVar2, a0Var4);
        FIXED32_LIST = uVar25;
        u uVar26 = new u("BOOL_LIST", 25, 25, bVar2, a0Var5);
        BOOL_LIST = uVar26;
        u uVar27 = new u("STRING_LIST", 26, 26, bVar2, a0Var6);
        STRING_LIST = uVar27;
        u uVar28 = new u("MESSAGE_LIST", 27, 27, bVar2, a0Var7);
        MESSAGE_LIST = uVar28;
        u uVar29 = new u("BYTES_LIST", 28, 28, bVar2, a0Var8);
        BYTES_LIST = uVar29;
        u uVar30 = new u("UINT32_LIST", 29, 29, bVar2, a0Var4);
        UINT32_LIST = uVar30;
        u uVar31 = new u("ENUM_LIST", 30, 30, bVar2, a0Var9);
        ENUM_LIST = uVar31;
        u uVar32 = new u("SFIXED32_LIST", 31, 31, bVar2, a0Var4);
        SFIXED32_LIST = uVar32;
        u uVar33 = new u("SFIXED64_LIST", 32, 32, bVar2, a0Var3);
        SFIXED64_LIST = uVar33;
        u uVar34 = new u("SINT32_LIST", 33, 33, bVar2, a0Var4);
        SINT32_LIST = uVar34;
        u uVar35 = new u("SINT64_LIST", 34, 34, bVar2, a0Var3);
        SINT64_LIST = uVar35;
        b bVar3 = b.PACKED_VECTOR;
        u uVar36 = new u("DOUBLE_LIST_PACKED", 35, 35, bVar3, a0Var);
        DOUBLE_LIST_PACKED = uVar36;
        u uVar37 = new u("FLOAT_LIST_PACKED", 36, 36, bVar3, a0Var2);
        FLOAT_LIST_PACKED = uVar37;
        u uVar38 = new u("INT64_LIST_PACKED", 37, 37, bVar3, a0Var3);
        INT64_LIST_PACKED = uVar38;
        u uVar39 = new u("UINT64_LIST_PACKED", 38, 38, bVar3, a0Var3);
        UINT64_LIST_PACKED = uVar39;
        u uVar40 = new u("INT32_LIST_PACKED", 39, 39, bVar3, a0Var4);
        INT32_LIST_PACKED = uVar40;
        u uVar41 = new u("FIXED64_LIST_PACKED", 40, 40, bVar3, a0Var3);
        FIXED64_LIST_PACKED = uVar41;
        u uVar42 = new u("FIXED32_LIST_PACKED", 41, 41, bVar3, a0Var4);
        FIXED32_LIST_PACKED = uVar42;
        u uVar43 = new u("BOOL_LIST_PACKED", 42, 42, bVar3, a0Var5);
        BOOL_LIST_PACKED = uVar43;
        u uVar44 = new u("UINT32_LIST_PACKED", 43, 43, bVar3, a0Var4);
        UINT32_LIST_PACKED = uVar44;
        u uVar45 = new u("ENUM_LIST_PACKED", 44, 44, bVar3, a0Var9);
        ENUM_LIST_PACKED = uVar45;
        u uVar46 = new u("SFIXED32_LIST_PACKED", 45, 45, bVar3, a0Var4);
        SFIXED32_LIST_PACKED = uVar46;
        u uVar47 = new u("SFIXED64_LIST_PACKED", 46, 46, bVar3, a0Var3);
        SFIXED64_LIST_PACKED = uVar47;
        u uVar48 = new u("SINT32_LIST_PACKED", 47, 47, bVar3, a0Var4);
        SINT32_LIST_PACKED = uVar48;
        u uVar49 = new u("SINT64_LIST_PACKED", 48, 48, bVar3, a0Var3);
        SINT64_LIST_PACKED = uVar49;
        u uVar50 = new u("GROUP_LIST", 49, 49, bVar2, a0Var7);
        GROUP_LIST = uVar50;
        u uVar51 = new u("MAP", 50, 50, b.MAP, a0.VOID);
        MAP = uVar51;
        $VALUES = new u[]{uVar, uVar2, uVar3, uVar4, uVar5, uVar6, uVar7, uVar8, uVar9, uVar10, uVar11, uVar12, uVar13, uVar14, uVar15, uVar16, uVar17, uVar18, uVar19, uVar20, uVar21, uVar22, uVar23, uVar24, uVar25, uVar26, uVar27, uVar28, uVar29, uVar30, uVar31, uVar32, uVar33, uVar34, uVar35, uVar36, uVar37, uVar38, uVar39, uVar40, uVar41, uVar42, uVar43, uVar44, uVar45, uVar46, uVar47, uVar48, uVar49, uVar50, uVar51};
        EMPTY_TYPES = new Type[0];
        u[] uVarArrValues = values();
        VALUES = new u[uVarArrValues.length];
        for (u uVar52 : uVarArrValues) {
            VALUES[uVar52.f18915id] = uVar52;
        }
    }

    private u(String str, int i11, int i12, b bVar, a0 a0Var) {
        int i13;
        this.f18915id = i12;
        this.collection = bVar;
        this.javaType = a0Var;
        int i14 = a.f18916a[bVar.ordinal()];
        if (i14 == 1 || i14 == 2) {
            this.elementType = a0Var.a();
        } else {
            this.elementType = null;
        }
        this.primitiveScalar = (bVar != b.SCALAR || (i13 = a.f18917b[a0Var.ordinal()]) == 1 || i13 == 2 || i13 == 3) ? false : true;
    }

    public static u valueOf(String str) {
        return (u) Enum.valueOf(u.class, str);
    }

    public static u[] values() {
        return (u[]) $VALUES.clone();
    }

    public int a() {
        return this.f18915id;
    }
}
