package com.ovolab.asw.consumer2.network.model.page;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: KeyMapAdaptedEntry.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J:\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b!\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/KeyMapAdaptedEntry;", "Landroid/os/Parcelable;", "", "", "arrayValue", "key", "strValue", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/page/KeyMapAdaptedEntry;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getArrayValue", "Ljava/lang/String;", "getKey", "getStrValue", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class KeyMapAdaptedEntry implements Parcelable {
    public static final Parcelable.Creator<KeyMapAdaptedEntry> CREATOR = new Creator();

    @SerializedName("arrayValue")
    private final List<String> arrayValue;

    @SerializedName("key")
    private final String key;

    @SerializedName("strValue")
    private final String strValue;

    /* JADX INFO: compiled from: KeyMapAdaptedEntry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<KeyMapAdaptedEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KeyMapAdaptedEntry createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new KeyMapAdaptedEntry(parcel.createStringArrayList(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final KeyMapAdaptedEntry[] newArray(int i11) {
            return new KeyMapAdaptedEntry[i11];
        }
    }

    public KeyMapAdaptedEntry(List<String> list, String str, String str2) {
        this.arrayValue = list;
        this.key = str;
        this.strValue = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ KeyMapAdaptedEntry copy$default(KeyMapAdaptedEntry keyMapAdaptedEntry, List list, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = keyMapAdaptedEntry.arrayValue;
        }
        if ((i11 & 2) != 0) {
            str = keyMapAdaptedEntry.key;
        }
        if ((i11 & 4) != 0) {
            str2 = keyMapAdaptedEntry.strValue;
        }
        return keyMapAdaptedEntry.copy(list, str, str2);
    }

    public final List<String> component1() {
        return this.arrayValue;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getKey() {
        return this.key;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getStrValue() {
        return this.strValue;
    }

    public final KeyMapAdaptedEntry copy(List<String> arrayValue, String key, String strValue) {
        return new KeyMapAdaptedEntry(arrayValue, key, strValue);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KeyMapAdaptedEntry)) {
            return false;
        }
        KeyMapAdaptedEntry keyMapAdaptedEntry = (KeyMapAdaptedEntry) other;
        return s.e(this.arrayValue, keyMapAdaptedEntry.arrayValue) && s.e(this.key, keyMapAdaptedEntry.key) && s.e(this.strValue, keyMapAdaptedEntry.strValue);
    }

    public final List<String> getArrayValue() {
        return this.arrayValue;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getStrValue() {
        return this.strValue;
    }

    public int hashCode() {
        List<String> list = this.arrayValue;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.key;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.strValue;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "KeyMapAdaptedEntry(arrayValue=" + this.arrayValue + ", key=" + this.key + ", strValue=" + this.strValue + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeStringList(this.arrayValue);
        dest.writeString(this.key);
        dest.writeString(this.strValue);
    }
}
