package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: h2.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SharedTransitionStateMachine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lh2/p1;", "", "<init>", "(Ljava/lang/String;I)V", "NoRequest", "MatchFound", "VisibleContentAbsentDuringTransition", "NoMatchFound", "animation"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2234p1 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2234p1[] $VALUES;
    public static final EnumC2234p1 NoRequest = new EnumC2234p1("NoRequest", 0);
    public static final EnumC2234p1 MatchFound = new EnumC2234p1("MatchFound", 1);
    public static final EnumC2234p1 VisibleContentAbsentDuringTransition = new EnumC2234p1("VisibleContentAbsentDuringTransition", 2);
    public static final EnumC2234p1 NoMatchFound = new EnumC2234p1("NoMatchFound", 3);

    static {
        EnumC2234p1[] enumC2234p1ArrA = a();
        $VALUES = enumC2234p1ArrA;
        $ENTRIES = b.a(enumC2234p1ArrA);
    }

    private EnumC2234p1(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2234p1[] a() {
        return new EnumC2234p1[]{NoRequest, MatchFound, VisibleContentAbsentDuringTransition, NoMatchFound};
    }

    public static EnumC2234p1 valueOf(String str) {
        return (EnumC2234p1) Enum.valueOf(EnumC2234p1.class, str);
    }

    public static EnumC2234p1[] values() {
        return (EnumC2234p1[]) $VALUES.clone();
    }
}
