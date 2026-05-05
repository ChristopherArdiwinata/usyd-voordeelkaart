package com.ovolab.taggstar.network.model;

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

/* JADX INFO: compiled from: TaggstarResult.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012JL\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0019J \u0010$\u001a\u00020#2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b$\u0010%R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010(\u001a\u0004\b)\u0010\u0010R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010*\u001a\u0004\b+\u0010\u0012R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b,\u0010\u0012¨\u0006-"}, d2 = {"Lcom/ovolab/taggstar/network/model/TaggstarResult;", "Landroid/os/Parcelable;", "Lcom/ovolab/taggstar/network/model/Result;", "result", "", "errorMessage", "", "Lcom/ovolab/taggstar/network/model/TaggstarSocialProof;", "socialProof", "Lcom/ovolab/taggstar/network/model/SocialProofProduct;", "products", "<init>", "(Lcom/ovolab/taggstar/network/model/Result;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "component1", "()Lcom/ovolab/taggstar/network/model/Result;", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "component4", "copy", "(Lcom/ovolab/taggstar/network/model/Result;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lcom/ovolab/taggstar/network/model/TaggstarResult;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/ovolab/taggstar/network/model/Result;", "getResult", "Ljava/lang/String;", "getErrorMessage", "Ljava/util/List;", "getSocialProof", "getProducts", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TaggstarResult implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TaggstarResult> CREATOR = new a();

    @SerializedName("errorMessage")
    private final String errorMessage;

    @SerializedName("products")
    private final List<SocialProofProduct> products;

    @SerializedName("result")
    private final Result result;

    @SerializedName("socialProof")
    private final List<TaggstarSocialProof> socialProof;

    /* JADX INFO: compiled from: TaggstarResult.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<TaggstarResult> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TaggstarResult createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            s.i(parcel, "parcel");
            ArrayList arrayList2 = null;
            Result resultCreateFromParcel = parcel.readInt() == 0 ? null : Result.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(TaggstarSocialProof.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i13 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList3.add(SocialProofProduct.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList3;
            }
            return new TaggstarResult(resultCreateFromParcel, string, arrayList, arrayList2);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TaggstarResult[] newArray(int i11) {
            return new TaggstarResult[i11];
        }
    }

    public TaggstarResult() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaggstarResult copy$default(TaggstarResult taggstarResult, Result result, String str, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            result = taggstarResult.result;
        }
        if ((i11 & 2) != 0) {
            str = taggstarResult.errorMessage;
        }
        if ((i11 & 4) != 0) {
            list = taggstarResult.socialProof;
        }
        if ((i11 & 8) != 0) {
            list2 = taggstarResult.products;
        }
        return taggstarResult.copy(result, str, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Result getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final List<TaggstarSocialProof> component3() {
        return this.socialProof;
    }

    public final List<SocialProofProduct> component4() {
        return this.products;
    }

    public final TaggstarResult copy(Result result, String errorMessage, List<TaggstarSocialProof> socialProof, List<SocialProofProduct> products) {
        return new TaggstarResult(result, errorMessage, socialProof, products);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaggstarResult)) {
            return false;
        }
        TaggstarResult taggstarResult = (TaggstarResult) other;
        return s.e(this.result, taggstarResult.result) && s.e(this.errorMessage, taggstarResult.errorMessage) && s.e(this.socialProof, taggstarResult.socialProof) && s.e(this.products, taggstarResult.products);
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final List<SocialProofProduct> getProducts() {
        return this.products;
    }

    public final Result getResult() {
        return this.result;
    }

    public final List<TaggstarSocialProof> getSocialProof() {
        return this.socialProof;
    }

    public int hashCode() {
        Result result = this.result;
        int iHashCode = (result == null ? 0 : result.hashCode()) * 31;
        String str = this.errorMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<TaggstarSocialProof> list = this.socialProof;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<SocialProofProduct> list2 = this.products;
        return iHashCode3 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "TaggstarResult(result=" + this.result + ", errorMessage=" + this.errorMessage + ", socialProof=" + this.socialProof + ", products=" + this.products + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        Result result = this.result;
        if (result == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            result.writeToParcel(parcel, flags);
        }
        parcel.writeString(this.errorMessage);
        List<TaggstarSocialProof> list = this.socialProof;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            Iterator<TaggstarSocialProof> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(parcel, flags);
            }
        }
        List<SocialProofProduct> list2 = this.products;
        if (list2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list2.size());
        Iterator<SocialProofProduct> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(parcel, flags);
        }
    }

    public TaggstarResult(Result result, String str, List<TaggstarSocialProof> list, List<SocialProofProduct> list2) {
        this.result = result;
        this.errorMessage = str;
        this.socialProof = list;
        this.products = list2;
    }

    public /* synthetic */ TaggstarResult(Result result, String str, List list, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : result, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : list, (i11 & 8) != 0 ? null : list2);
    }
}
