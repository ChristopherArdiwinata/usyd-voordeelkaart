package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: v3.c7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lv3/c7;", "", "<init>", "(Ljava/lang/String;I)V", "TopBar", "MainContent", "Snackbar", "Fab", "BottomBar", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class EnumC3253c7 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC3253c7[] $VALUES;
    public static final EnumC3253c7 TopBar = new EnumC3253c7("TopBar", 0);
    public static final EnumC3253c7 MainContent = new EnumC3253c7("MainContent", 1);
    public static final EnumC3253c7 Snackbar = new EnumC3253c7("Snackbar", 2);
    public static final EnumC3253c7 Fab = new EnumC3253c7("Fab", 3);
    public static final EnumC3253c7 BottomBar = new EnumC3253c7("BottomBar", 4);

    static {
        EnumC3253c7[] enumC3253c7ArrA = a();
        $VALUES = enumC3253c7ArrA;
        $ENTRIES = b.a(enumC3253c7ArrA);
    }

    private EnumC3253c7(String str, int i11) {
    }

    private static final /* synthetic */ EnumC3253c7[] a() {
        return new EnumC3253c7[]{TopBar, MainContent, Snackbar, Fab, BottomBar};
    }

    public static EnumC3253c7 valueOf(String str) {
        return (EnumC3253c7) Enum.valueOf(EnumC3253c7.class, str);
    }

    public static EnumC3253c7[] values() {
        return (EnumC3253c7[]) $VALUES.clone();
    }
}
