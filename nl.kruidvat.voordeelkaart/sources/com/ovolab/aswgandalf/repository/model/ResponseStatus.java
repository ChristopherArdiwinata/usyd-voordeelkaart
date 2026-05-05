package com.ovolab.aswgandalf.repository.model;

import com.adyen.threeds2.R;
import kotlin.Metadata;
import r30.a;
import r30.b;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ResponseStatus.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/ovolab/aswgandalf/repository/model/ResponseStatus;", "", "<init>", "(Ljava/lang/String;I)V", "CACHED", "FAILED_REMOTE_NO_CACHE", "FAILED_REMOTE_WITH_CACHE", "REMOTE_RESPONSE", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class ResponseStatus {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ResponseStatus[] $VALUES;
    public static final ResponseStatus CACHED = new ResponseStatus("CACHED", 0);
    public static final ResponseStatus FAILED_REMOTE_NO_CACHE = new ResponseStatus("FAILED_REMOTE_NO_CACHE", 1);
    public static final ResponseStatus FAILED_REMOTE_WITH_CACHE = new ResponseStatus("FAILED_REMOTE_WITH_CACHE", 2);
    public static final ResponseStatus REMOTE_RESPONSE = new ResponseStatus("REMOTE_RESPONSE", 3);

    private static final /* synthetic */ ResponseStatus[] $values() {
        return new ResponseStatus[]{CACHED, FAILED_REMOTE_NO_CACHE, FAILED_REMOTE_WITH_CACHE, REMOTE_RESPONSE};
    }

    static {
        ResponseStatus[] responseStatusArr$values = $values();
        $VALUES = responseStatusArr$values;
        $ENTRIES = b.a(responseStatusArr$values);
    }

    private ResponseStatus(String str, int i11) {
    }

    public static a<ResponseStatus> getEntries() {
        return $ENTRIES;
    }

    public static ResponseStatus valueOf(String str) {
        return (ResponseStatus) Enum.valueOf(ResponseStatus.class, str);
    }

    public static ResponseStatus[] values() {
        return (ResponseStatus[]) $VALUES.clone();
    }
}
