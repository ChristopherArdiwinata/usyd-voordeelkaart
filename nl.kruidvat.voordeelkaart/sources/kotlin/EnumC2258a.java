package kotlin;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ix.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CameraMoveStartedReason.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lix/a;", "", "", "value", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "Companion", "a", "UNKNOWN", "NO_MOVEMENT_YET", "GESTURE", "API_ANIMATION", "DEVELOPER_ANIMATION", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class EnumC2258a {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ EnumC2258a[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int value;
    public static final EnumC2258a UNKNOWN = new EnumC2258a("UNKNOWN", 0, -2);
    public static final EnumC2258a NO_MOVEMENT_YET = new EnumC2258a("NO_MOVEMENT_YET", 1, -1);
    public static final EnumC2258a GESTURE = new EnumC2258a("GESTURE", 2, 1);
    public static final EnumC2258a API_ANIMATION = new EnumC2258a("API_ANIMATION", 3, 2);
    public static final EnumC2258a DEVELOPER_ANIMATION = new EnumC2258a("DEVELOPER_ANIMATION", 4, 3);

    /* JADX INFO: renamed from: ix.a$a, reason: collision with other inner class name and from kotlin metadata */
    /* JADX INFO: compiled from: CameraMoveStartedReason.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lix/a$a;", "", "<init>", "()V", "", "value", "Lix/a;", "a", "(I)Lix/a;", "maps-compose_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final EnumC2258a a(int value) {
            EnumC2258a enumC2258a;
            EnumC2258a[] enumC2258aArrValues = EnumC2258a.values();
            int length = enumC2258aArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    enumC2258a = null;
                    break;
                }
                enumC2258a = enumC2258aArrValues[i11];
                if (enumC2258a.getValue() == value) {
                    break;
                }
                i11++;
            }
            return enumC2258a == null ? EnumC2258a.UNKNOWN : enumC2258a;
        }

        private Companion() {
        }
    }

    static {
        EnumC2258a[] enumC2258aArrA = a();
        $VALUES = enumC2258aArrA;
        $ENTRIES = b.a(enumC2258aArrA);
        INSTANCE = new Companion(null);
    }

    private EnumC2258a(String str, int i11, int i12) {
        this.value = i12;
    }

    private static final /* synthetic */ EnumC2258a[] a() {
        return new EnumC2258a[]{UNKNOWN, NO_MOVEMENT_YET, GESTURE, API_ANIMATION, DEVELOPER_ANIMATION};
    }

    public static EnumC2258a valueOf(String str) {
        return (EnumC2258a) Enum.valueOf(EnumC2258a.class, str);
    }

    public static EnumC2258a[] values() {
        return (EnumC2258a[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getValue() {
        return this.value;
    }
}
