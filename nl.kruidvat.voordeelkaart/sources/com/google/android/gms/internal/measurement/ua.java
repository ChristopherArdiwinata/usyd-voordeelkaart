package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zza' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@23.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class ua {
    public static final ua zzA;
    public static final ua zzB;
    public static final ua zzC;
    public static final ua zzD;
    public static final ua zzE;
    public static final ua zzF;
    public static final ua zzG;
    public static final ua zzH;
    public static final ua zzI;
    public static final ua zzJ;
    public static final ua zzK;
    public static final ua zzL;
    public static final ua zzM;
    public static final ua zzN;
    public static final ua zzO;
    public static final ua zzP;
    public static final ua zzQ;
    public static final ua zzR;
    public static final ua zzS;
    public static final ua zzT;
    public static final ua zzU;
    public static final ua zzV;
    public static final ua zzW;
    public static final ua zzX;
    public static final ua zzY;
    public static final ua zza;
    private static final ua[] zzaa;
    private static final /* synthetic */ ua[] zzab;
    public static final ua zzb;
    public static final ua zzc;
    public static final ua zzd;
    public static final ua zze;
    public static final ua zzf;
    public static final ua zzg;
    public static final ua zzh;
    public static final ua zzi;
    public static final ua zzj;
    public static final ua zzk;
    public static final ua zzl;
    public static final ua zzm;
    public static final ua zzn;
    public static final ua zzo;
    public static final ua zzp;
    public static final ua zzq;
    public static final ua zzr;
    public static final ua zzs;
    public static final ua zzt;
    public static final ua zzu;
    public static final ua zzv;
    public static final ua zzw;
    public static final ua zzx;
    public static final ua zzy;
    public static final ua zzz;
    private final int zzZ;

    static {
        ob obVar = ob.zze;
        ua uaVar = new ua("DOUBLE", 0, 0, 1, obVar);
        zza = uaVar;
        ob obVar2 = ob.zzd;
        ua uaVar2 = new ua("FLOAT", 1, 1, 1, obVar2);
        zzb = uaVar2;
        ob obVar3 = ob.zzc;
        ua uaVar3 = new ua("INT64", 2, 2, 1, obVar3);
        zzc = uaVar3;
        ua uaVar4 = new ua("UINT64", 3, 3, 1, obVar3);
        zzd = uaVar4;
        ob obVar4 = ob.zzb;
        ua uaVar5 = new ua("INT32", 4, 4, 1, obVar4);
        zze = uaVar5;
        ua uaVar6 = new ua("FIXED64", 5, 5, 1, obVar3);
        zzf = uaVar6;
        ua uaVar7 = new ua("FIXED32", 6, 6, 1, obVar4);
        zzg = uaVar7;
        ob obVar5 = ob.zzf;
        ua uaVar8 = new ua("BOOL", 7, 7, 1, obVar5);
        zzh = uaVar8;
        ob obVar6 = ob.zzg;
        ua uaVar9 = new ua("STRING", 8, 8, 1, obVar6);
        zzi = uaVar9;
        ob obVar7 = ob.zzj;
        ua uaVar10 = new ua("MESSAGE", 9, 9, 1, obVar7);
        zzj = uaVar10;
        ob obVar8 = ob.zzh;
        ua uaVar11 = new ua("BYTES", 10, 10, 1, obVar8);
        zzk = uaVar11;
        ua uaVar12 = new ua("UINT32", 11, 11, 1, obVar4);
        zzl = uaVar12;
        ob obVar9 = ob.zzi;
        ua uaVar13 = new ua("ENUM", 12, 12, 1, obVar9);
        zzm = uaVar13;
        ua uaVar14 = new ua("SFIXED32", 13, 13, 1, obVar4);
        zzn = uaVar14;
        ua uaVar15 = new ua("SFIXED64", 14, 14, 1, obVar3);
        zzo = uaVar15;
        ua uaVar16 = new ua("SINT32", 15, 15, 1, obVar4);
        zzp = uaVar16;
        ua uaVar17 = new ua("SINT64", 16, 16, 1, obVar3);
        zzq = uaVar17;
        ua uaVar18 = new ua("GROUP", 17, 17, 1, obVar7);
        zzr = uaVar18;
        ua uaVar19 = new ua("DOUBLE_LIST", 18, 18, 2, obVar);
        zzs = uaVar19;
        ua uaVar20 = new ua("FLOAT_LIST", 19, 19, 2, obVar2);
        zzt = uaVar20;
        ua uaVar21 = new ua("INT64_LIST", 20, 20, 2, obVar3);
        zzu = uaVar21;
        ua uaVar22 = new ua("UINT64_LIST", 21, 21, 2, obVar3);
        zzv = uaVar22;
        ua uaVar23 = new ua("INT32_LIST", 22, 22, 2, obVar4);
        zzw = uaVar23;
        ua uaVar24 = new ua("FIXED64_LIST", 23, 23, 2, obVar3);
        zzx = uaVar24;
        ua uaVar25 = new ua("FIXED32_LIST", 24, 24, 2, obVar4);
        zzy = uaVar25;
        ua uaVar26 = new ua("BOOL_LIST", 25, 25, 2, obVar5);
        zzz = uaVar26;
        ua uaVar27 = new ua("STRING_LIST", 26, 26, 2, obVar6);
        zzA = uaVar27;
        ua uaVar28 = new ua("MESSAGE_LIST", 27, 27, 2, obVar7);
        zzB = uaVar28;
        ua uaVar29 = new ua("BYTES_LIST", 28, 28, 2, obVar8);
        zzC = uaVar29;
        ua uaVar30 = new ua("UINT32_LIST", 29, 29, 2, obVar4);
        zzD = uaVar30;
        ua uaVar31 = new ua("ENUM_LIST", 30, 30, 2, obVar9);
        zzE = uaVar31;
        ua uaVar32 = new ua("SFIXED32_LIST", 31, 31, 2, obVar4);
        zzF = uaVar32;
        ua uaVar33 = new ua("SFIXED64_LIST", 32, 32, 2, obVar3);
        zzG = uaVar33;
        ua uaVar34 = new ua("SINT32_LIST", 33, 33, 2, obVar4);
        zzH = uaVar34;
        ua uaVar35 = new ua("SINT64_LIST", 34, 34, 2, obVar3);
        zzI = uaVar35;
        ua uaVar36 = new ua("DOUBLE_LIST_PACKED", 35, 35, 3, obVar);
        zzJ = uaVar36;
        ua uaVar37 = new ua("FLOAT_LIST_PACKED", 36, 36, 3, obVar2);
        zzK = uaVar37;
        ua uaVar38 = new ua("INT64_LIST_PACKED", 37, 37, 3, obVar3);
        zzL = uaVar38;
        ua uaVar39 = new ua("UINT64_LIST_PACKED", 38, 38, 3, obVar3);
        zzM = uaVar39;
        ua uaVar40 = new ua("INT32_LIST_PACKED", 39, 39, 3, obVar4);
        zzN = uaVar40;
        ua uaVar41 = new ua("FIXED64_LIST_PACKED", 40, 40, 3, obVar3);
        zzO = uaVar41;
        ua uaVar42 = new ua("FIXED32_LIST_PACKED", 41, 41, 3, obVar4);
        zzP = uaVar42;
        ua uaVar43 = new ua("BOOL_LIST_PACKED", 42, 42, 3, obVar5);
        zzQ = uaVar43;
        ua uaVar44 = new ua("UINT32_LIST_PACKED", 43, 43, 3, obVar4);
        zzR = uaVar44;
        ua uaVar45 = new ua("ENUM_LIST_PACKED", 44, 44, 3, obVar9);
        zzS = uaVar45;
        ua uaVar46 = new ua("SFIXED32_LIST_PACKED", 45, 45, 3, obVar4);
        zzT = uaVar46;
        ua uaVar47 = new ua("SFIXED64_LIST_PACKED", 46, 46, 3, obVar3);
        zzU = uaVar47;
        ua uaVar48 = new ua("SINT32_LIST_PACKED", 47, 47, 3, obVar4);
        zzV = uaVar48;
        ua uaVar49 = new ua("SINT64_LIST_PACKED", 48, 48, 3, obVar3);
        zzW = uaVar49;
        ua uaVar50 = new ua("GROUP_LIST", 49, 49, 2, obVar7);
        zzX = uaVar50;
        ua uaVar51 = new ua("MAP", 50, 50, 4, ob.zza);
        zzY = uaVar51;
        zzab = new ua[]{uaVar, uaVar2, uaVar3, uaVar4, uaVar5, uaVar6, uaVar7, uaVar8, uaVar9, uaVar10, uaVar11, uaVar12, uaVar13, uaVar14, uaVar15, uaVar16, uaVar17, uaVar18, uaVar19, uaVar20, uaVar21, uaVar22, uaVar23, uaVar24, uaVar25, uaVar26, uaVar27, uaVar28, uaVar29, uaVar30, uaVar31, uaVar32, uaVar33, uaVar34, uaVar35, uaVar36, uaVar37, uaVar38, uaVar39, uaVar40, uaVar41, uaVar42, uaVar43, uaVar44, uaVar45, uaVar46, uaVar47, uaVar48, uaVar49, uaVar50, uaVar51};
        ua[] uaVarArrValues = values();
        zzaa = new ua[uaVarArrValues.length];
        for (ua uaVar52 : uaVarArrValues) {
            zzaa[uaVar52.zzZ] = uaVar52;
        }
    }

    private ua(String str, int i11, int i12, int i13, ob obVar) {
        this.zzZ = i12;
        int i14 = i13 - 1;
        if (i14 == 1 || i14 == 3) {
            obVar.a();
        }
        if (i13 == 1) {
            ob obVar2 = ob.zza;
            obVar.ordinal();
        }
    }

    public static ua[] values() {
        return (ua[]) zzab.clone();
    }

    public final int zza() {
        return this.zzZ;
    }
}
