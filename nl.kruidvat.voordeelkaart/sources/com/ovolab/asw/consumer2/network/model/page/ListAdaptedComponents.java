package com.ovolab.asw.consumer2.network.model.page;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Pagination;
import com.ovolab.asw.consumer2.network.model.Sort;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ListAdaptedComponents.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J@\u0010\u0019\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0017R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b(\u0010\u0015¨\u0006)"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/page/ListAdaptedComponents;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/page/ComponentAdaptedData;", "components", "Lcom/ovolab/asw/consumer2/network/model/Pagination;", "pagination", "Lcom/ovolab/asw/consumer2/network/model/Sort;", "sorts", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Pagination;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Pagination;", "component3", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Pagination;Ljava/util/List;)Lcom/ovolab/asw/consumer2/network/model/page/ListAdaptedComponents;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getComponents", "Lcom/ovolab/asw/consumer2/network/model/Pagination;", "getPagination", "getSorts", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ListAdaptedComponents implements Parcelable {
    public static final Parcelable.Creator<ListAdaptedComponents> CREATOR = new Creator();

    @SerializedName("component")
    private final List<ComponentAdaptedData> components;

    @SerializedName("pagination")
    private final Pagination pagination;

    @SerializedName("sorts")
    private final List<Sort> sorts;

    /* JADX INFO: compiled from: ListAdaptedComponents.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<ListAdaptedComponents> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListAdaptedComponents createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(ComponentAdaptedData.CREATOR.createFromParcel(parcel));
                }
            }
            Pagination paginationCreateFromParcel = parcel.readInt() == 0 ? null : Pagination.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i13 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList3.add(Sort.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList3;
            }
            return new ListAdaptedComponents(arrayList, paginationCreateFromParcel, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ListAdaptedComponents[] newArray(int i11) {
            return new ListAdaptedComponents[i11];
        }
    }

    public ListAdaptedComponents(List<ComponentAdaptedData> list, Pagination pagination, List<Sort> list2) {
        this.components = list;
        this.pagination = pagination;
        this.sorts = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ListAdaptedComponents copy$default(ListAdaptedComponents listAdaptedComponents, List list, Pagination pagination, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = listAdaptedComponents.components;
        }
        if ((i11 & 2) != 0) {
            pagination = listAdaptedComponents.pagination;
        }
        if ((i11 & 4) != 0) {
            list2 = listAdaptedComponents.sorts;
        }
        return listAdaptedComponents.copy(list, pagination, list2);
    }

    public final List<ComponentAdaptedData> component1() {
        return this.components;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Pagination getPagination() {
        return this.pagination;
    }

    public final List<Sort> component3() {
        return this.sorts;
    }

    public final ListAdaptedComponents copy(List<ComponentAdaptedData> components, Pagination pagination, List<Sort> sorts) {
        return new ListAdaptedComponents(components, pagination, sorts);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListAdaptedComponents)) {
            return false;
        }
        ListAdaptedComponents listAdaptedComponents = (ListAdaptedComponents) other;
        return s.e(this.components, listAdaptedComponents.components) && s.e(this.pagination, listAdaptedComponents.pagination) && s.e(this.sorts, listAdaptedComponents.sorts);
    }

    public final List<ComponentAdaptedData> getComponents() {
        return this.components;
    }

    public final Pagination getPagination() {
        return this.pagination;
    }

    public final List<Sort> getSorts() {
        return this.sorts;
    }

    public int hashCode() {
        List<ComponentAdaptedData> list = this.components;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Pagination pagination = this.pagination;
        int iHashCode2 = (iHashCode + (pagination == null ? 0 : pagination.hashCode())) * 31;
        List<Sort> list2 = this.sorts;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "ListAdaptedComponents(components=" + this.components + ", pagination=" + this.pagination + ", sorts=" + this.sorts + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<ComponentAdaptedData> list = this.components;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ComponentAdaptedData> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Pagination pagination = this.pagination;
        if (pagination == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            pagination.writeToParcel(dest, flags);
        }
        List<Sort> list2 = this.sorts;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<Sort> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
    }
}
