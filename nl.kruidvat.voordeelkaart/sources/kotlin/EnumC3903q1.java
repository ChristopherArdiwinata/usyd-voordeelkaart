package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: z3.q1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lz3/q1;", "", "<init>", "(Ljava/lang/String;I)V", "IGNORED", "SCHEDULED", "DEFERRED", "IMMINENT", "runtime"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC3903q1 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3903q1[] $VALUES;
    public static final EnumC3903q1 IGNORED = new EnumC3903q1("IGNORED", 0);
    public static final EnumC3903q1 SCHEDULED = new EnumC3903q1("SCHEDULED", 1);
    public static final EnumC3903q1 DEFERRED = new EnumC3903q1("DEFERRED", 2);
    public static final EnumC3903q1 IMMINENT = new EnumC3903q1("IMMINENT", 3);

    static {
        EnumC3903q1[] enumC3903q1ArrA = a();
        $VALUES = enumC3903q1ArrA;
        $ENTRIES = b.a(enumC3903q1ArrA);
    }

    private EnumC3903q1(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3903q1[] a() {
        return new EnumC3903q1[]{IGNORED, SCHEDULED, DEFERRED, IMMINENT};
    }

    public static EnumC3903q1 valueOf(String str) {
        return (EnumC3903q1) Enum.valueOf(EnumC3903q1.class, str);
    }

    public static EnumC3903q1[] values() {
        return (EnumC3903q1[]) $VALUES.clone();
    }
}
