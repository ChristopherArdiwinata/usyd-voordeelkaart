package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: EGiftCard.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019JL\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0017R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010\u0019R\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b*\u0010\u0019¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/EGiftCardConfigurationDetails;", "Landroid/os/Parcelable;", "", "name", "", "length", "", "regexes", "Lcom/ovolab/asw/consumer2/network/model/order/EGiftCardExtraInputFieldDefinitionDto;", "extraInputFields", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Ljava/lang/Integer;", "component3", "()Ljava/util/List;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/order/EGiftCardConfigurationDetails;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "Ljava/lang/Integer;", "getLength", "Ljava/util/List;", "getRegexes", "getExtraInputFields", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class EGiftCardConfigurationDetails implements Parcelable {
    public static final Parcelable.Creator<EGiftCardConfigurationDetails> CREATOR = new Creator();
    private final List<EGiftCardExtraInputFieldDefinitionDto> extraInputFields;
    private final Integer length;
    private final String name;
    private final List<String> regexes;

    /* JADX INFO: compiled from: EGiftCard.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<EGiftCardConfigurationDetails> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EGiftCardConfigurationDetails createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            String string = parcel.readString();
            ArrayList arrayList = null;
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(EGiftCardExtraInputFieldDefinitionDto.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new EGiftCardConfigurationDetails(string, numValueOf, arrayListCreateStringArrayList, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EGiftCardConfigurationDetails[] newArray(int i11) {
            return new EGiftCardConfigurationDetails[i11];
        }
    }

    public EGiftCardConfigurationDetails(String str, Integer num, List<String> list, List<EGiftCardExtraInputFieldDefinitionDto> list2) {
        this.name = str;
        this.length = num;
        this.regexes = list;
        this.extraInputFields = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EGiftCardConfigurationDetails copy$default(EGiftCardConfigurationDetails eGiftCardConfigurationDetails, String str, Integer num, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = eGiftCardConfigurationDetails.name;
        }
        if ((i11 & 2) != 0) {
            num = eGiftCardConfigurationDetails.length;
        }
        if ((i11 & 4) != 0) {
            list = eGiftCardConfigurationDetails.regexes;
        }
        if ((i11 & 8) != 0) {
            list2 = eGiftCardConfigurationDetails.extraInputFields;
        }
        return eGiftCardConfigurationDetails.copy(str, num, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getLength() {
        return this.length;
    }

    public final List<String> component3() {
        return this.regexes;
    }

    public final List<EGiftCardExtraInputFieldDefinitionDto> component4() {
        return this.extraInputFields;
    }

    public final EGiftCardConfigurationDetails copy(String name, Integer length, List<String> regexes, List<EGiftCardExtraInputFieldDefinitionDto> extraInputFields) {
        return new EGiftCardConfigurationDetails(name, length, regexes, extraInputFields);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGiftCardConfigurationDetails)) {
            return false;
        }
        EGiftCardConfigurationDetails eGiftCardConfigurationDetails = (EGiftCardConfigurationDetails) other;
        return s.e(this.name, eGiftCardConfigurationDetails.name) && s.e(this.length, eGiftCardConfigurationDetails.length) && s.e(this.regexes, eGiftCardConfigurationDetails.regexes) && s.e(this.extraInputFields, eGiftCardConfigurationDetails.extraInputFields);
    }

    public final List<EGiftCardExtraInputFieldDefinitionDto> getExtraInputFields() {
        return this.extraInputFields;
    }

    public final Integer getLength() {
        return this.length;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getRegexes() {
        return this.regexes;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.length;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.regexes;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<EGiftCardExtraInputFieldDefinitionDto> list2 = this.extraInputFields;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "EGiftCardConfigurationDetails(name=" + this.name + ", length=" + this.length + ", regexes=" + this.regexes + ", extraInputFields=" + this.extraInputFields + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.name);
        Integer num = this.length;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeStringList(this.regexes);
        List<EGiftCardExtraInputFieldDefinitionDto> list = this.extraInputFields;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<EGiftCardExtraInputFieldDefinitionDto> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
