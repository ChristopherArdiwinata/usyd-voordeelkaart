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

/* JADX INFO: compiled from: TaggstarSocialProof.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ.\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0014J \u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010!\u001a\u0004\b\"\u0010\nR\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010\f¨\u0006%"}, d2 = {"Lcom/ovolab/taggstar/network/model/TaggstarSocialProof;", "Landroid/os/Parcelable;", "Lcom/ovolab/taggstar/network/model/SocialProofProduct;", "product", "", "Lcom/ovolab/taggstar/network/model/SocialProofMessage;", "messages", "<init>", "(Lcom/ovolab/taggstar/network/model/SocialProofProduct;Ljava/util/List;)V", "component1", "()Lcom/ovolab/taggstar/network/model/SocialProofProduct;", "component2", "()Ljava/util/List;", "copy", "(Lcom/ovolab/taggstar/network/model/SocialProofProduct;Ljava/util/List;)Lcom/ovolab/taggstar/network/model/TaggstarSocialProof;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/ovolab/taggstar/network/model/SocialProofProduct;", "getProduct", "Ljava/util/List;", "getMessages", "taggstar_release"}, k = 1, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class TaggstarSocialProof implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TaggstarSocialProof> CREATOR = new a();

    @SerializedName("messages")
    private final List<SocialProofMessage> messages;

    @SerializedName("product")
    private final SocialProofProduct product;

    /* JADX INFO: compiled from: TaggstarSocialProof.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<TaggstarSocialProof> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TaggstarSocialProof createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            ArrayList arrayList = null;
            SocialProofProduct socialProofProductCreateFromParcel = parcel.readInt() == 0 ? null : SocialProofProduct.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                int i11 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList2.add(SocialProofMessage.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new TaggstarSocialProof(socialProofProductCreateFromParcel, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TaggstarSocialProof[] newArray(int i11) {
            return new TaggstarSocialProof[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TaggstarSocialProof() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TaggstarSocialProof copy$default(TaggstarSocialProof taggstarSocialProof, SocialProofProduct socialProofProduct, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            socialProofProduct = taggstarSocialProof.product;
        }
        if ((i11 & 2) != 0) {
            list = taggstarSocialProof.messages;
        }
        return taggstarSocialProof.copy(socialProofProduct, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SocialProofProduct getProduct() {
        return this.product;
    }

    public final List<SocialProofMessage> component2() {
        return this.messages;
    }

    public final TaggstarSocialProof copy(SocialProofProduct product, List<SocialProofMessage> messages) {
        return new TaggstarSocialProof(product, messages);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TaggstarSocialProof)) {
            return false;
        }
        TaggstarSocialProof taggstarSocialProof = (TaggstarSocialProof) other;
        return s.e(this.product, taggstarSocialProof.product) && s.e(this.messages, taggstarSocialProof.messages);
    }

    public final List<SocialProofMessage> getMessages() {
        return this.messages;
    }

    public final SocialProofProduct getProduct() {
        return this.product;
    }

    public int hashCode() {
        SocialProofProduct socialProofProduct = this.product;
        int iHashCode = (socialProofProduct == null ? 0 : socialProofProduct.hashCode()) * 31;
        List<SocialProofMessage> list = this.messages;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "TaggstarSocialProof(product=" + this.product + ", messages=" + this.messages + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        s.i(parcel, "out");
        SocialProofProduct socialProofProduct = this.product;
        if (socialProofProduct == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            socialProofProduct.writeToParcel(parcel, flags);
        }
        List<SocialProofMessage> list = this.messages;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        Iterator<SocialProofMessage> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(parcel, flags);
        }
    }

    public TaggstarSocialProof(SocialProofProduct socialProofProduct, List<SocialProofMessage> list) {
        this.product = socialProofProduct;
        this.messages = list;
    }

    public /* synthetic */ TaggstarSocialProof(SocialProofProduct socialProofProduct, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : socialProofProduct, (i11 & 2) != 0 ? null : list);
    }
}
