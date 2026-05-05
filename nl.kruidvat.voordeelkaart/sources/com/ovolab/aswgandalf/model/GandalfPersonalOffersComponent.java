package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfPersonalOffersComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J(\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0016\u0010\tJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfPersonalOffersComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "categoryId", "text", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfPersonalOffersComponent;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategoryId", "getText", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfPersonalOffersComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfPersonalOffersComponent> CREATOR = new Creator();

    @SerializedName("categoryId")
    private final String categoryId;

    @SerializedName("text")
    private final String text;

    /* JADX INFO: compiled from: GandalfPersonalOffersComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfPersonalOffersComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfPersonalOffersComponent createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GandalfPersonalOffersComponent(parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfPersonalOffersComponent[] newArray(int i11) {
            return new GandalfPersonalOffersComponent[i11];
        }
    }

    public GandalfPersonalOffersComponent(String str, String str2) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.categoryId = str;
        this.text = str2;
    }

    public static /* synthetic */ GandalfPersonalOffersComponent copy$default(GandalfPersonalOffersComponent gandalfPersonalOffersComponent, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = gandalfPersonalOffersComponent.categoryId;
        }
        if ((i11 & 2) != 0) {
            str2 = gandalfPersonalOffersComponent.text;
        }
        return gandalfPersonalOffersComponent.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public final GandalfPersonalOffersComponent copy(String categoryId, String text) {
        return new GandalfPersonalOffersComponent(categoryId, text);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfPersonalOffersComponent)) {
            return false;
        }
        GandalfPersonalOffersComponent gandalfPersonalOffersComponent = (GandalfPersonalOffersComponent) other;
        return s.e(this.categoryId, gandalfPersonalOffersComponent.categoryId) && s.e(this.text, gandalfPersonalOffersComponent.text);
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.categoryId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "GandalfPersonalOffersComponent(categoryId=" + this.categoryId + ", text=" + this.text + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.categoryId);
        dest.writeString(this.text);
    }
}
