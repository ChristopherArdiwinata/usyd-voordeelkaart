package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Product.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0015J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0015J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJL\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0013J\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0015R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u001a¨\u0006+"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Breadcrumb;", "Landroid/os/Parcelable;", "", "facetCode", "facetName", "facetValueCode", "facetValueName", "Lcom/ovolab/asw/consumer2/network/model/product/Query;", "removeQuery", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Query;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lcom/ovolab/asw/consumer2/network/model/product/Query;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/Query;)Lcom/ovolab/asw/consumer2/network/model/product/Breadcrumb;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFacetCode", "getFacetName", "getFacetValueCode", "getFacetValueName", "Lcom/ovolab/asw/consumer2/network/model/product/Query;", "getRemoveQuery", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Breadcrumb implements Parcelable {
    public static final Parcelable.Creator<Breadcrumb> CREATOR = new Creator();

    @SerializedName("facetCode")
    private final String facetCode;

    @SerializedName("facetName")
    private final String facetName;

    @SerializedName("facetValueCode")
    private final String facetValueCode;

    @SerializedName("facetValueName")
    private final String facetValueName;

    @SerializedName("removeQuery")
    private final Query removeQuery;

    /* JADX INFO: compiled from: Product.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Breadcrumb> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Breadcrumb createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new Breadcrumb(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Query.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Breadcrumb[] newArray(int i11) {
            return new Breadcrumb[i11];
        }
    }

    public Breadcrumb(String str, String str2, String str3, String str4, Query query) {
        this.facetCode = str;
        this.facetName = str2;
        this.facetValueCode = str3;
        this.facetValueName = str4;
        this.removeQuery = query;
    }

    public static /* synthetic */ Breadcrumb copy$default(Breadcrumb breadcrumb, String str, String str2, String str3, String str4, Query query, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = breadcrumb.facetCode;
        }
        if ((i11 & 2) != 0) {
            str2 = breadcrumb.facetName;
        }
        if ((i11 & 4) != 0) {
            str3 = breadcrumb.facetValueCode;
        }
        if ((i11 & 8) != 0) {
            str4 = breadcrumb.facetValueName;
        }
        if ((i11 & 16) != 0) {
            query = breadcrumb.removeQuery;
        }
        Query query2 = query;
        String str5 = str3;
        return breadcrumb.copy(str, str2, str5, str4, query2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacetCode() {
        return this.facetCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFacetName() {
        return this.facetName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getFacetValueCode() {
        return this.facetValueCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFacetValueName() {
        return this.facetValueName;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Query getRemoveQuery() {
        return this.removeQuery;
    }

    public final Breadcrumb copy(String facetCode, String facetName, String facetValueCode, String facetValueName, Query removeQuery) {
        return new Breadcrumb(facetCode, facetName, facetValueCode, facetValueName, removeQuery);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Breadcrumb)) {
            return false;
        }
        Breadcrumb breadcrumb = (Breadcrumb) other;
        return s.e(this.facetCode, breadcrumb.facetCode) && s.e(this.facetName, breadcrumb.facetName) && s.e(this.facetValueCode, breadcrumb.facetValueCode) && s.e(this.facetValueName, breadcrumb.facetValueName) && s.e(this.removeQuery, breadcrumb.removeQuery);
    }

    public final String getFacetCode() {
        return this.facetCode;
    }

    public final String getFacetName() {
        return this.facetName;
    }

    public final String getFacetValueCode() {
        return this.facetValueCode;
    }

    public final String getFacetValueName() {
        return this.facetValueName;
    }

    public final Query getRemoveQuery() {
        return this.removeQuery;
    }

    public int hashCode() {
        String str = this.facetCode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.facetName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.facetValueCode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.facetValueName;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Query query = this.removeQuery;
        return iHashCode4 + (query != null ? query.hashCode() : 0);
    }

    public String toString() {
        return "Breadcrumb(facetCode=" + this.facetCode + ", facetName=" + this.facetName + ", facetValueCode=" + this.facetValueCode + ", facetValueName=" + this.facetValueName + ", removeQuery=" + this.removeQuery + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.facetCode);
        dest.writeString(this.facetName);
        dest.writeString(this.facetValueCode);
        dest.writeString(this.facetValueName);
        Query query = this.removeQuery;
        if (query == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            query.writeToParcel(dest, flags);
        }
    }
}
