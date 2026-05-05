package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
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
public final class ob {
    public static final ob zza;
    public static final ob zzb;
    public static final ob zzc;
    public static final ob zzd;
    public static final ob zze;
    public static final ob zzf;
    public static final ob zzg;
    public static final ob zzh;
    public static final ob zzi;
    public static final ob zzj;
    private static final /* synthetic */ ob[] zzl;
    private final Class zzk;

    static {
        ob obVar = new ob("VOID", 0, Void.class, Void.class, null);
        zza = obVar;
        Class cls = Integer.TYPE;
        ob obVar2 = new ob("INT", 1, cls, Integer.class, 0);
        zzb = obVar2;
        ob obVar3 = new ob("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = obVar3;
        ob obVar4 = new ob("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = obVar4;
        ob obVar5 = new ob("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = obVar5;
        ob obVar6 = new ob("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = obVar6;
        ob obVar7 = new ob("STRING", 6, String.class, String.class, "");
        zzg = obVar7;
        ob obVar8 = new ob("BYTE_STRING", 7, fa.class, fa.class, fa.f15368b);
        zzh = obVar8;
        ob obVar9 = new ob("ENUM", 8, cls, Integer.class, null);
        zzi = obVar9;
        ob obVar10 = new ob("MESSAGE", 9, Object.class, Object.class, null);
        zzj = obVar10;
        zzl = new ob[]{obVar, obVar2, obVar3, obVar4, obVar5, obVar6, obVar7, obVar8, obVar9, obVar10};
    }

    private ob(String str, int i11, Class cls, Class cls2, Object obj) {
        this.zzk = cls2;
    }

    public static ob[] values() {
        return (ob[]) zzl.clone();
    }

    public final Class a() {
        return this.zzk;
    }
}
