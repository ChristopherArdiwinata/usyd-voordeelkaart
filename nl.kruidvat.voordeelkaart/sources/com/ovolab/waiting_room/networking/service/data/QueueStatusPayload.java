package com.ovolab.waiting_room.networking.service.data;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: QueueStatusPayload.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/ovolab/waiting_room/networking/service/data/QueueStatusPayload;", "", "status", "", "wrEnabled", "", "params", "Lcom/ovolab/waiting_room/networking/service/data/ParamsPayload;", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/waiting_room/networking/service/data/ParamsPayload;)V", "getStatus", "()Ljava/lang/String;", "getWrEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getParams", "()Lcom/ovolab/waiting_room/networking/service/data/ParamsPayload;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/waiting_room/networking/service/data/ParamsPayload;)Lcom/ovolab/waiting_room/networking/service/data/QueueStatusPayload;", "equals", "other", "hashCode", "", "toString", "waiting-room_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class QueueStatusPayload {
    public static final int $stable = 0;

    @SerializedName("params")
    private final ParamsPayload params;

    @SerializedName("status")
    private final String status;

    @SerializedName("wrEnabled")
    private final Boolean wrEnabled;

    public QueueStatusPayload(String str, Boolean bool, ParamsPayload paramsPayload) {
        this.status = str;
        this.wrEnabled = bool;
        this.params = paramsPayload;
    }

    public static /* synthetic */ QueueStatusPayload copy$default(QueueStatusPayload queueStatusPayload, String str, Boolean bool, ParamsPayload paramsPayload, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = queueStatusPayload.status;
        }
        if ((i11 & 2) != 0) {
            bool = queueStatusPayload.wrEnabled;
        }
        if ((i11 & 4) != 0) {
            paramsPayload = queueStatusPayload.params;
        }
        return queueStatusPayload.copy(str, bool, paramsPayload);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getWrEnabled() {
        return this.wrEnabled;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ParamsPayload getParams() {
        return this.params;
    }

    public final QueueStatusPayload copy(String status, Boolean wrEnabled, ParamsPayload params) {
        return new QueueStatusPayload(status, wrEnabled, params);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueueStatusPayload)) {
            return false;
        }
        QueueStatusPayload queueStatusPayload = (QueueStatusPayload) other;
        return s.e(this.status, queueStatusPayload.status) && s.e(this.wrEnabled, queueStatusPayload.wrEnabled) && s.e(this.params, queueStatusPayload.params);
    }

    public final ParamsPayload getParams() {
        return this.params;
    }

    public final String getStatus() {
        return this.status;
    }

    public final Boolean getWrEnabled() {
        return this.wrEnabled;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.wrEnabled;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ParamsPayload paramsPayload = this.params;
        return iHashCode2 + (paramsPayload != null ? paramsPayload.hashCode() : 0);
    }

    public String toString() {
        return "QueueStatusPayload(status=" + this.status + ", wrEnabled=" + this.wrEnabled + ", params=" + this.params + ")";
    }
}
