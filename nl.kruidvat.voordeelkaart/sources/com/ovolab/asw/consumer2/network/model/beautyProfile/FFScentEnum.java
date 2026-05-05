package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BeautyProfileFF.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFScentEnum;", "", "<init>", "(Ljava/lang/String;I)V", "ambery", "aromatic", "floral", "fresh", "woody", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FFScentEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FFScentEnum[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final FFScentEnum ambery = new FFScentEnum("ambery", 0);
    public static final FFScentEnum aromatic = new FFScentEnum("aromatic", 1);
    public static final FFScentEnum floral = new FFScentEnum("floral", 2);
    public static final FFScentEnum fresh = new FFScentEnum("fresh", 3);
    public static final FFScentEnum woody = new FFScentEnum("woody", 4);

    /* JADX INFO: compiled from: BeautyProfileFF.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFScentEnum$Companion;", "", "<init>", "()V", "valueOfOrNull", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFScentEnum;", "name", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FFScentEnum valueOfOrNull(String name) {
            FFScentEnum next;
            s.i(name, "name");
            Iterator<FFScentEnum> it = FFScentEnum.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (s.e(next.name(), name)) {
                    break;
                }
            }
            return next;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ FFScentEnum[] $values() {
        return new FFScentEnum[]{ambery, aromatic, floral, fresh, woody};
    }

    static {
        FFScentEnum[] fFScentEnumArr$values = $values();
        $VALUES = fFScentEnumArr$values;
        $ENTRIES = b.a(fFScentEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private FFScentEnum(String str, int i11) {
    }

    public static a<FFScentEnum> getEntries() {
        return $ENTRIES;
    }

    public static FFScentEnum valueOf(String str) {
        return (FFScentEnum) Enum.valueOf(FFScentEnum.class, str);
    }

    public static FFScentEnum[] values() {
        return (FFScentEnum[]) $VALUES.clone();
    }
}
