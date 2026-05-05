package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ix.u0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MapType.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lix/u0;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "NONE", "NORMAL", "SATELLITE", "TERRAIN", "HYBRID", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2327u0 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2327u0[] $VALUES;
    private final int value;
    public static final EnumC2327u0 NONE = new EnumC2327u0("NONE", 0, 0);
    public static final EnumC2327u0 NORMAL = new EnumC2327u0("NORMAL", 1, 1);
    public static final EnumC2327u0 SATELLITE = new EnumC2327u0("SATELLITE", 2, 2);
    public static final EnumC2327u0 TERRAIN = new EnumC2327u0("TERRAIN", 3, 3);
    public static final EnumC2327u0 HYBRID = new EnumC2327u0("HYBRID", 4, 4);

    static {
        EnumC2327u0[] enumC2327u0ArrA = a();
        $VALUES = enumC2327u0ArrA;
        $ENTRIES = b.a(enumC2327u0ArrA);
    }

    private EnumC2327u0(String str, int i11, int i12) {
        this.value = i12;
    }

    private static final /* synthetic */ EnumC2327u0[] a() {
        return new EnumC2327u0[]{NONE, NORMAL, SATELLITE, TERRAIN, HYBRID};
    }

    public static EnumC2327u0 valueOf(String str) {
        return (EnumC2327u0) Enum.valueOf(EnumC2327u0.class, str);
    }

    public static EnumC2327u0[] values() {
        return (EnumC2327u0[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
