package com.ovolab.asw.consumer2.forms.models.constraint;

import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FieldType.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;", "", "<init>", "(Ljava/lang/String;I)V", "CHECKBOX", "DATE", "FILE", "FORM", "HIDDEN", "LOYALTY_CARD", "MULTIVALUE_TOGGLER", "NUMBER", "PASSWORD", "PIN_CODE", "RADIO", "SELECT", "TEXT", "TEXT_AREA", "TIME", "TOGGLER", "RATING", "PHONE_NUMBER", "CALENDAR", "STATIC_COMPONENT", "DISCLAIMER", "SELECT_SEARCH", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FieldType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ FieldType[] $VALUES;

    @SerializedName("CHECKBOX")
    public static final FieldType CHECKBOX = new FieldType("CHECKBOX", 0);

    @SerializedName("DATE")
    public static final FieldType DATE = new FieldType("DATE", 1);

    @SerializedName("FILE")
    public static final FieldType FILE = new FieldType("FILE", 2);

    @SerializedName("FORM")
    public static final FieldType FORM = new FieldType("FORM", 3);

    @SerializedName("HIDDEN")
    public static final FieldType HIDDEN = new FieldType("HIDDEN", 4);

    @SerializedName("LOYALTY_CARD")
    public static final FieldType LOYALTY_CARD = new FieldType("LOYALTY_CARD", 5);

    @SerializedName("MULTIVALUE_TOGGLER")
    public static final FieldType MULTIVALUE_TOGGLER = new FieldType("MULTIVALUE_TOGGLER", 6);

    @SerializedName("NUMBER")
    public static final FieldType NUMBER = new FieldType("NUMBER", 7);

    @SerializedName("PASSWORD")
    public static final FieldType PASSWORD = new FieldType("PASSWORD", 8);

    @SerializedName("PIN_CODE")
    public static final FieldType PIN_CODE = new FieldType("PIN_CODE", 9);

    @SerializedName("RADIO")
    public static final FieldType RADIO = new FieldType("RADIO", 10);

    @SerializedName("SELECT")
    public static final FieldType SELECT = new FieldType("SELECT", 11);

    @SerializedName("TEXT")
    public static final FieldType TEXT = new FieldType("TEXT", 12);

    @SerializedName("TEXT_AREA")
    public static final FieldType TEXT_AREA = new FieldType("TEXT_AREA", 13);

    @SerializedName("TIME")
    public static final FieldType TIME = new FieldType("TIME", 14);

    @SerializedName("TOGGLER")
    public static final FieldType TOGGLER = new FieldType("TOGGLER", 15);

    @SerializedName("RATING")
    public static final FieldType RATING = new FieldType("RATING", 16);

    @SerializedName("PHONE_NUMBER")
    public static final FieldType PHONE_NUMBER = new FieldType("PHONE_NUMBER", 17);

    @SerializedName("CALENDAR")
    public static final FieldType CALENDAR = new FieldType("CALENDAR", 18);

    @SerializedName("STATIC_COMPONENT")
    public static final FieldType STATIC_COMPONENT = new FieldType("STATIC_COMPONENT", 19);

    @SerializedName("DISCLAIMER")
    public static final FieldType DISCLAIMER = new FieldType("DISCLAIMER", 20);

    @SerializedName("SELECT_SEARCH")
    public static final FieldType SELECT_SEARCH = new FieldType("SELECT_SEARCH", 21);

    private static final /* synthetic */ FieldType[] $values() {
        return new FieldType[]{CHECKBOX, DATE, FILE, FORM, HIDDEN, LOYALTY_CARD, MULTIVALUE_TOGGLER, NUMBER, PASSWORD, PIN_CODE, RADIO, SELECT, TEXT, TEXT_AREA, TIME, TOGGLER, RATING, PHONE_NUMBER, CALENDAR, STATIC_COMPONENT, DISCLAIMER, SELECT_SEARCH};
    }

    static {
        FieldType[] fieldTypeArr$values = $values();
        $VALUES = fieldTypeArr$values;
        $ENTRIES = b.a(fieldTypeArr$values);
    }

    private FieldType(String str, int i11) {
    }

    public static a<FieldType> getEntries() {
        return $ENTRIES;
    }

    public static FieldType valueOf(String str) {
        return (FieldType) Enum.valueOf(FieldType.class, str);
    }

    public static FieldType[] values() {
        return (FieldType[]) $VALUES.clone();
    }
}
