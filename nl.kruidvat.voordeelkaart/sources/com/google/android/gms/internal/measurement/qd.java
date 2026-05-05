package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzc' uses external variables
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
public final class qd {
    public static final qd zza;
    public static final qd zzb;
    public static final qd zzc;
    public static final qd zzd;
    public static final qd zze;
    public static final qd zzf;
    public static final qd zzg;
    public static final qd zzh;
    public static final qd zzi;
    public static final qd zzj;
    public static final qd zzk;
    public static final qd zzl;
    public static final qd zzm;
    public static final qd zzn;
    public static final qd zzo;
    public static final qd zzp;
    public static final qd zzq;
    public static final qd zzr;
    private static final /* synthetic */ qd[] zzu;
    private final rd zzs;
    private final int zzt;

    static {
        qd qdVar = new qd("DOUBLE", 0, rd.DOUBLE, 1);
        zza = qdVar;
        qd qdVar2 = new qd("FLOAT", 1, rd.FLOAT, 5);
        zzb = qdVar2;
        rd rdVar = rd.LONG;
        qd qdVar3 = new qd("INT64", 2, rdVar, 0);
        zzc = qdVar3;
        qd qdVar4 = new qd("UINT64", 3, rdVar, 0);
        zzd = qdVar4;
        rd rdVar2 = rd.INT;
        qd qdVar5 = new qd("INT32", 4, rdVar2, 0);
        zze = qdVar5;
        qd qdVar6 = new qd("FIXED64", 5, rdVar, 1);
        zzf = qdVar6;
        qd qdVar7 = new qd("FIXED32", 6, rdVar2, 5);
        zzg = qdVar7;
        qd qdVar8 = new qd("BOOL", 7, rd.BOOLEAN, 0);
        zzh = qdVar8;
        qd qdVar9 = new qd("STRING", 8, rd.STRING, 2);
        zzi = qdVar9;
        rd rdVar3 = rd.MESSAGE;
        qd qdVar10 = new qd("GROUP", 9, rdVar3, 3);
        zzj = qdVar10;
        qd qdVar11 = new qd("MESSAGE", 10, rdVar3, 2);
        zzk = qdVar11;
        qd qdVar12 = new qd("BYTES", 11, rd.BYTE_STRING, 2);
        zzl = qdVar12;
        qd qdVar13 = new qd("UINT32", 12, rdVar2, 0);
        zzm = qdVar13;
        qd qdVar14 = new qd("ENUM", 13, rd.ENUM, 0);
        zzn = qdVar14;
        qd qdVar15 = new qd("SFIXED32", 14, rdVar2, 5);
        zzo = qdVar15;
        qd qdVar16 = new qd("SFIXED64", 15, rdVar, 1);
        zzp = qdVar16;
        qd qdVar17 = new qd("SINT32", 16, rdVar2, 0);
        zzq = qdVar17;
        qd qdVar18 = new qd("SINT64", 17, rdVar, 0);
        zzr = qdVar18;
        zzu = new qd[]{qdVar, qdVar2, qdVar3, qdVar4, qdVar5, qdVar6, qdVar7, qdVar8, qdVar9, qdVar10, qdVar11, qdVar12, qdVar13, qdVar14, qdVar15, qdVar16, qdVar17, qdVar18};
    }

    private qd(String str, int i11, rd rdVar, int i12) {
        this.zzs = rdVar;
        this.zzt = i12;
    }

    public static qd[] values() {
        return (qd[]) zzu.clone();
    }

    public final rd a() {
        return this.zzs;
    }

    public final int b() {
        return this.zzt;
    }
}
