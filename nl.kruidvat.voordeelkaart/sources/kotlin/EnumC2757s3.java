package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p3.s3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Scaffold.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lp3/s3;", "", "<init>", "(Ljava/lang/String;I)V", "TopBar", "MainContent", "Snackbar", "Fab", "BottomBar", "material"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class EnumC2757s3 {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2757s3[] $VALUES;
    public static final EnumC2757s3 TopBar = new EnumC2757s3("TopBar", 0);
    public static final EnumC2757s3 MainContent = new EnumC2757s3("MainContent", 1);
    public static final EnumC2757s3 Snackbar = new EnumC2757s3("Snackbar", 2);
    public static final EnumC2757s3 Fab = new EnumC2757s3("Fab", 3);
    public static final EnumC2757s3 BottomBar = new EnumC2757s3("BottomBar", 4);

    static {
        EnumC2757s3[] enumC2757s3ArrA = a();
        $VALUES = enumC2757s3ArrA;
        $ENTRIES = b.a(enumC2757s3ArrA);
    }

    private EnumC2757s3(String str, int i11) {
    }

    private static final /* synthetic */ EnumC2757s3[] a() {
        return new EnumC2757s3[]{TopBar, MainContent, Snackbar, Fab, BottomBar};
    }

    public static EnumC2757s3 valueOf(String str) {
        return (EnumC2757s3) Enum.valueOf(EnumC2757s3.class, str);
    }

    public static EnumC2757s3[] values() {
        return (EnumC2757s3[]) $VALUES.clone();
    }
}
