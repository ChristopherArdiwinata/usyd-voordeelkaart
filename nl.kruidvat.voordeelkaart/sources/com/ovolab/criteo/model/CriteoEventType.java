package com.ovolab.criteo.model;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/ovolab/criteo/model/CriteoEventType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "TRACK_TRANSACTION", "VIEW_BASKET", "VIEW_CATEGORY", "VIEW_HOME", "VIEW_ITEM", "VIEW_SEARCH_RESULT", "criteo_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class CriteoEventType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ CriteoEventType[] $VALUES;
    public static final CriteoEventType TRACK_TRANSACTION = new CriteoEventType("TRACK_TRANSACTION", 0, "trackTransaction");
    public static final CriteoEventType VIEW_BASKET = new CriteoEventType("VIEW_BASKET", 1, "viewBasket");
    public static final CriteoEventType VIEW_CATEGORY = new CriteoEventType("VIEW_CATEGORY", 2, "viewCategory");
    public static final CriteoEventType VIEW_HOME = new CriteoEventType("VIEW_HOME", 3, "viewHome");
    public static final CriteoEventType VIEW_ITEM = new CriteoEventType("VIEW_ITEM", 4, "viewItem");
    public static final CriteoEventType VIEW_SEARCH_RESULT = new CriteoEventType("VIEW_SEARCH_RESULT", 5, "viewSearchResult");
    private final String type;

    private static final /* synthetic */ CriteoEventType[] $values() {
        return new CriteoEventType[]{TRACK_TRANSACTION, VIEW_BASKET, VIEW_CATEGORY, VIEW_HOME, VIEW_ITEM, VIEW_SEARCH_RESULT};
    }

    static {
        CriteoEventType[] criteoEventTypeArr$values = $values();
        $VALUES = criteoEventTypeArr$values;
        $ENTRIES = b.a(criteoEventTypeArr$values);
    }

    private CriteoEventType(String str, int i11, String str2) {
        this.type = str2;
    }

    public static a<CriteoEventType> getEntries() {
        return $ENTRIES;
    }

    public static CriteoEventType valueOf(String str) {
        return (CriteoEventType) Enum.valueOf(CriteoEventType.class, str);
    }

    public static CriteoEventType[] values() {
        return (CriteoEventType[]) $VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}
