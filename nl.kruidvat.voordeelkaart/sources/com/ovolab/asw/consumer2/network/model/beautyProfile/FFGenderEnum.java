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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFGenderEnum;", "", "<init>", "(Ljava/lang/String;I)V", "feminine", "masculine", "unisex", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FFGenderEnum {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FFGenderEnum[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final FFGenderEnum feminine = new FFGenderEnum("feminine", 0);
    public static final FFGenderEnum masculine = new FFGenderEnum("masculine", 1);
    public static final FFGenderEnum unisex = new FFGenderEnum("unisex", 2);

    /* JADX INFO: compiled from: BeautyProfileFF.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFGenderEnum$Companion;", "", "<init>", "()V", "valueOfOrNull", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/FFGenderEnum;", "name", "", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final FFGenderEnum valueOfOrNull(String name) {
            FFGenderEnum next;
            s.i(name, "name");
            Iterator<FFGenderEnum> it = FFGenderEnum.getEntries().iterator();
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

    private static final /* synthetic */ FFGenderEnum[] $values() {
        return new FFGenderEnum[]{feminine, masculine, unisex};
    }

    static {
        FFGenderEnum[] fFGenderEnumArr$values = $values();
        $VALUES = fFGenderEnumArr$values;
        $ENTRIES = b.a(fFGenderEnumArr$values);
        INSTANCE = new Companion(null);
    }

    private FFGenderEnum(String str, int i11) {
    }

    public static a<FFGenderEnum> getEntries() {
        return $ENTRIES;
    }

    public static FFGenderEnum valueOf(String str) {
        return (FFGenderEnum) Enum.valueOf(FFGenderEnum.class, str);
    }

    public static FFGenderEnum[] values() {
        return (FFGenderEnum[]) $VALUES.clone();
    }
}
