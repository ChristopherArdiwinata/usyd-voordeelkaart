package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ix.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Marker.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lix/j;", "", "<init>", "(Ljava/lang/String;I)V", "START", "DRAG", "END", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2293j {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2293j[] $VALUES;
    public static final EnumC2293j START = new EnumC2293j("START", 0);
    public static final EnumC2293j DRAG = new EnumC2293j("DRAG", 1);
    public static final EnumC2293j END = new EnumC2293j("END", 2);

    static {
        EnumC2293j[] enumC2293jArrA = a();
        $VALUES = enumC2293jArrA;
        $ENTRIES = b.a(enumC2293jArrA);
    }

    private EnumC2293j(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2293j[] a() {
        return new EnumC2293j[]{START, DRAG, END};
    }

    public static EnumC2293j valueOf(String str) {
        return (EnumC2293j) Enum.valueOf(EnumC2293j.class, str);
    }

    public static EnumC2293j[] values() {
        return (EnumC2293j[]) $VALUES.clone();
    }
}
