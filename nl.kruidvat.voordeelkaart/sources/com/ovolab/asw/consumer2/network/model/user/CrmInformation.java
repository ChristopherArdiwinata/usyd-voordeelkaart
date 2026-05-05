package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: CrmInformation.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J.\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0011J\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\u0013R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/CrmInformation;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/user/CrmStatus;", "status", "", "Lcom/ovolab/asw/consumer2/network/model/user/CrmSegment;", "crmSegments", "<init>", "(Lcom/ovolab/asw/consumer2/network/model/user/CrmStatus;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/user/CrmStatus;", "component2", "()Ljava/util/List;", "copy", "(Lcom/ovolab/asw/consumer2/network/model/user/CrmStatus;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/user/CrmInformation;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/user/CrmStatus;", "getStatus", "Ljava/util/List;", "getCrmSegments", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CrmInformation implements Parcelable {
    public static final Parcelable.Creator<CrmInformation> CREATOR = new Creator();

    @SerializedName("crmSegments")
    private final List<CrmSegment> crmSegments;

    @SerializedName("status")
    private final CrmStatus status;

    /* JADX INFO: compiled from: CrmInformation.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<CrmInformation> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CrmInformation createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            ArrayList arrayList = null;
            CrmStatus crmStatusCreateFromParcel = parcel.readInt() == 0 ? null : CrmStatus.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(CrmSegment.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new CrmInformation(crmStatusCreateFromParcel, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CrmInformation[] newArray(int i11) {
            return new CrmInformation[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CrmInformation() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CrmInformation copy$default(CrmInformation crmInformation, CrmStatus crmStatus, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            crmStatus = crmInformation.status;
        }
        if ((i11 & 2) != 0) {
            list = crmInformation.crmSegments;
        }
        return crmInformation.copy(crmStatus, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CrmStatus getStatus() {
        return this.status;
    }

    public final List<CrmSegment> component2() {
        return this.crmSegments;
    }

    public final CrmInformation copy(CrmStatus status, List<CrmSegment> crmSegments) {
        return new CrmInformation(status, crmSegments);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrmInformation)) {
            return false;
        }
        CrmInformation crmInformation = (CrmInformation) other;
        return this.status == crmInformation.status && s.e(this.crmSegments, crmInformation.crmSegments);
    }

    public final List<CrmSegment> getCrmSegments() {
        return this.crmSegments;
    }

    public final CrmStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        CrmStatus crmStatus = this.status;
        int iHashCode = (crmStatus == null ? 0 : crmStatus.hashCode()) * 31;
        List<CrmSegment> list = this.crmSegments;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "CrmInformation(status=" + this.status + ", crmSegments=" + this.crmSegments + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        CrmStatus crmStatus = this.status;
        if (crmStatus == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            crmStatus.writeToParcel(dest, flags);
        }
        List<CrmSegment> list = this.crmSegments;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<CrmSegment> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public CrmInformation(CrmStatus crmStatus, List<CrmSegment> list) {
        this.status = crmStatus;
        this.crmSegments = list;
    }

    public /* synthetic */ CrmInformation(CrmStatus crmStatus, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : crmStatus, (i11 & 2) != 0 ? null : list);
    }
}
