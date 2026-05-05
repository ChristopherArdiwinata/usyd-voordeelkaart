package com.ovolab.asw.consumer2.forms.models.constraint.variant;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ParametersType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/variant/ParametersType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "FIELD_COMPARE", "FLAGS", "MAX", "MIN", "MIN_DATE", "VALUES_COMPARE", "REGEX", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ParametersType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ParametersType[] $VALUES;
    private final String type;
    public static final ParametersType FIELD_COMPARE = new ParametersType("FIELD_COMPARE", 0, "fieldCompare");
    public static final ParametersType FLAGS = new ParametersType("FLAGS", 1, "flags");
    public static final ParametersType MAX = new ParametersType("MAX", 2, "max");
    public static final ParametersType MIN = new ParametersType("MIN", 3, "min");
    public static final ParametersType MIN_DATE = new ParametersType("MIN_DATE", 4, "minDate");
    public static final ParametersType VALUES_COMPARE = new ParametersType("VALUES_COMPARE", 5, "valuesCompare");
    public static final ParametersType REGEX = new ParametersType("REGEX", 6, "regex");

    private static final /* synthetic */ ParametersType[] $values() {
        return new ParametersType[]{FIELD_COMPARE, FLAGS, MAX, MIN, MIN_DATE, VALUES_COMPARE, REGEX};
    }

    static {
        ParametersType[] parametersTypeArr$values = $values();
        $VALUES = parametersTypeArr$values;
        $ENTRIES = b.a(parametersTypeArr$values);
    }

    private ParametersType(String str, int i11, String str2) {
        this.type = str2;
    }

    public static a<ParametersType> getEntries() {
        return $ENTRIES;
    }

    public static ParametersType valueOf(String str) {
        return (ParametersType) Enum.valueOf(ParametersType.class, str);
    }

    public static ParametersType[] values() {
        return (ParametersType[]) $VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}
