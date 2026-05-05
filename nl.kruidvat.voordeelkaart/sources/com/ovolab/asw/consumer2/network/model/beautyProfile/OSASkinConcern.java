package com.ovolab.asw.consumer2.network.model.beautyProfile;

import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: BeautyProfileOSA.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\t¨\u0006\u001a"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/beautyProfile/OSASkinConcern;", "", "active", "", "value", "", "<init>", "(ZLjava/lang/String;)V", "getActive", "()Z", "getValue", "()Ljava/lang/String;", "id", "getId", "multi", "getMulti", "toBeautyProfile", "Lcom/ovolab/asw/consumer2/network/model/beautyProfile/BeautyProfile;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OSASkinConcern {
    private final boolean active;
    private final String id;
    private final boolean multi;
    private final String value;

    public OSASkinConcern(boolean z11, String value) {
        s.i(value, "value");
        this.active = z11;
        this.value = value;
        this.id = BeautyProfileOSA.OSA_SKIN_CONCERNS_API_KEY;
        this.multi = true;
    }

    public static /* synthetic */ OSASkinConcern copy$default(OSASkinConcern oSASkinConcern, boolean z11, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = oSASkinConcern.active;
        }
        if ((i11 & 2) != 0) {
            str = oSASkinConcern.value;
        }
        return oSASkinConcern.copy(z11, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getActive() {
        return this.active;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public final OSASkinConcern copy(boolean active, String value) {
        s.i(value, "value");
        return new OSASkinConcern(active, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OSASkinConcern)) {
            return false;
        }
        OSASkinConcern oSASkinConcern = (OSASkinConcern) other;
        return this.active == oSASkinConcern.active && s.e(this.value, oSASkinConcern.value);
    }

    public final boolean getActive() {
        return this.active;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getMulti() {
        return this.multi;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.active) * 31) + this.value.hashCode();
    }

    public final BeautyProfile toBeautyProfile() {
        return new BeautyProfile(this.id, this.value, Boolean.valueOf(this.multi), Boolean.valueOf(this.active));
    }

    public String toString() {
        return "OSASkinConcern(active=" + this.active + ", value=" + this.value + ')';
    }
}
