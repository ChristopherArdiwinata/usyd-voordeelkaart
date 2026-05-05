package com.ovolab.asw.consumer2.network.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Paging.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0014J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0014JL\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0014R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b%\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b(\u0010\u0014R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b)\u0010\u0014R\u0011\u0010,\u001a\u00020 8F¢\u0006\u0006\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "Landroid/os/Parcelable;", "", "currentPage", "pageSize", "", "sort", "totalPages", "totalResults", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "component3", "()Ljava/lang/String;", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/ovolab/asw/consumer2/network/model/DeprecatedPagination;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getCurrentPage", "getPageSize", "Ljava/lang/String;", "getSort", "getTotalPages", "getTotalResults", "getHasMoreData", "()Z", "hasMoreData", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class DeprecatedPagination implements Parcelable {
    public static final Parcelable.Creator<DeprecatedPagination> CREATOR = new Creator();

    @SerializedName("currentPage")
    private final Integer currentPage;

    @SerializedName("pageSize")
    private final Integer pageSize;

    @SerializedName("sort")
    private final String sort;

    @SerializedName("totalPages")
    private final Integer totalPages;

    @SerializedName("totalResults")
    private final Integer totalResults;

    /* JADX INFO: compiled from: Paging.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<DeprecatedPagination> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeprecatedPagination createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new DeprecatedPagination(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeprecatedPagination[] newArray(int i11) {
            return new DeprecatedPagination[i11];
        }
    }

    public DeprecatedPagination(Integer num, Integer num2, String str, Integer num3, Integer num4) {
        this.currentPage = num;
        this.pageSize = num2;
        this.sort = str;
        this.totalPages = num3;
        this.totalResults = num4;
    }

    public static /* synthetic */ DeprecatedPagination copy$default(DeprecatedPagination deprecatedPagination, Integer num, Integer num2, String str, Integer num3, Integer num4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = deprecatedPagination.currentPage;
        }
        if ((i11 & 2) != 0) {
            num2 = deprecatedPagination.pageSize;
        }
        if ((i11 & 4) != 0) {
            str = deprecatedPagination.sort;
        }
        if ((i11 & 8) != 0) {
            num3 = deprecatedPagination.totalPages;
        }
        if ((i11 & 16) != 0) {
            num4 = deprecatedPagination.totalResults;
        }
        Integer num5 = num4;
        String str2 = str;
        return deprecatedPagination.copy(num, num2, str2, num3, num5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCurrentPage() {
        return this.currentPage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getPageSize() {
        return this.pageSize;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSort() {
        return this.sort;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getTotalPages() {
        return this.totalPages;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getTotalResults() {
        return this.totalResults;
    }

    public final DeprecatedPagination copy(Integer currentPage, Integer pageSize, String sort, Integer totalPages, Integer totalResults) {
        return new DeprecatedPagination(currentPage, pageSize, sort, totalPages, totalResults);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeprecatedPagination)) {
            return false;
        }
        DeprecatedPagination deprecatedPagination = (DeprecatedPagination) other;
        return s.e(this.currentPage, deprecatedPagination.currentPage) && s.e(this.pageSize, deprecatedPagination.pageSize) && s.e(this.sort, deprecatedPagination.sort) && s.e(this.totalPages, deprecatedPagination.totalPages) && s.e(this.totalResults, deprecatedPagination.totalResults);
    }

    public final Integer getCurrentPage() {
        return this.currentPage;
    }

    public final boolean getHasMoreData() {
        Integer num = this.currentPage;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = this.totalPages;
        return iIntValue < (num2 != null ? num2.intValue() : 0);
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final String getSort() {
        return this.sort;
    }

    public final Integer getTotalPages() {
        return this.totalPages;
    }

    public final Integer getTotalResults() {
        return this.totalResults;
    }

    public int hashCode() {
        Integer num = this.currentPage;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.pageSize;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.sort;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num3 = this.totalPages;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.totalResults;
        return iHashCode4 + (num4 != null ? num4.hashCode() : 0);
    }

    public String toString() {
        return "DeprecatedPagination(currentPage=" + this.currentPage + ", pageSize=" + this.pageSize + ", sort=" + this.sort + ", totalPages=" + this.totalPages + ", totalResults=" + this.totalResults + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.currentPage;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.pageSize;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.sort);
        Integer num3 = this.totalPages;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.totalResults;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
    }
}
