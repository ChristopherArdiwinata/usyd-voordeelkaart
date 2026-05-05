package k9;

import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: NavTypeConverter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lk9/f;", "", "<init>", "(Ljava/lang/String;I)V", "INT", "INT_NULLABLE", "BOOL", "BOOL_NULLABLE", "DOUBLE", "DOUBLE_NULLABLE", "FLOAT", "FLOAT_NULLABLE", "LONG", "LONG_NULLABLE", "STRING", "STRING_NULLABLE", "INT_ARRAY", "BOOL_ARRAY", "DOUBLE_ARRAY", "FLOAT_ARRAY", "LONG_ARRAY", "ARRAY", "LIST", "ENUM", "ENUM_NULLABLE", "UNKNOWN", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
final class f {
    private static final /* synthetic */ r30.a $ENTRIES;
    private static final /* synthetic */ f[] $VALUES;
    public static final f INT = new f("INT", 0);
    public static final f INT_NULLABLE = new f("INT_NULLABLE", 1);
    public static final f BOOL = new f("BOOL", 2);
    public static final f BOOL_NULLABLE = new f("BOOL_NULLABLE", 3);
    public static final f DOUBLE = new f("DOUBLE", 4);
    public static final f DOUBLE_NULLABLE = new f("DOUBLE_NULLABLE", 5);
    public static final f FLOAT = new f("FLOAT", 6);
    public static final f FLOAT_NULLABLE = new f("FLOAT_NULLABLE", 7);
    public static final f LONG = new f("LONG", 8);
    public static final f LONG_NULLABLE = new f("LONG_NULLABLE", 9);
    public static final f STRING = new f("STRING", 10);
    public static final f STRING_NULLABLE = new f("STRING_NULLABLE", 11);
    public static final f INT_ARRAY = new f("INT_ARRAY", 12);
    public static final f BOOL_ARRAY = new f("BOOL_ARRAY", 13);
    public static final f DOUBLE_ARRAY = new f("DOUBLE_ARRAY", 14);
    public static final f FLOAT_ARRAY = new f("FLOAT_ARRAY", 15);
    public static final f LONG_ARRAY = new f("LONG_ARRAY", 16);
    public static final f ARRAY = new f("ARRAY", 17);
    public static final f LIST = new f("LIST", 18);
    public static final f ENUM = new f("ENUM", 19);
    public static final f ENUM_NULLABLE = new f("ENUM_NULLABLE", 20);
    public static final f UNKNOWN = new f("UNKNOWN", 21);

    static {
        f[] fVarArrA = a();
        $VALUES = fVarArrA;
        $ENTRIES = r30.b.a(fVarArrA);
    }

    private f(String str, int i11) {
    }

    private static final /* synthetic */ f[] a() {
        return new f[]{INT, INT_NULLABLE, BOOL, BOOL_NULLABLE, DOUBLE, DOUBLE_NULLABLE, FLOAT, FLOAT_NULLABLE, LONG, LONG_NULLABLE, STRING, STRING_NULLABLE, INT_ARRAY, BOOL_ARRAY, DOUBLE_ARRAY, FLOAT_ARRAY, LONG_ARRAY, ARRAY, LIST, ENUM, ENUM_NULLABLE, UNKNOWN};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
