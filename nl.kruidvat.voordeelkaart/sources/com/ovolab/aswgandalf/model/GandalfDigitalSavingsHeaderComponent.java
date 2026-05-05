package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfDigitalSavingsHeaderComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\bJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsHeaderComponent;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "gandalfDigitalSavings", "<init>", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "copy", "(Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;)Lcom/ovolab/aswgandalf/model/GandalfDigitalSavingsHeaderComponent;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "getGandalfDigitalSavings", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfDigitalSavingsHeaderComponent extends GandalfComponent {
    public static final Parcelable.Creator<GandalfDigitalSavingsHeaderComponent> CREATOR = new Creator();

    @SerializedName("gandalfDigitalSavings")
    private final GandalfDigitalSavings gandalfDigitalSavings;

    /* JADX INFO: compiled from: GandalfDigitalSavingsHeaderComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfDigitalSavingsHeaderComponent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsHeaderComponent createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GandalfDigitalSavingsHeaderComponent(parcel.readInt() == 0 ? null : GandalfDigitalSavings.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavingsHeaderComponent[] newArray(int i11) {
            return new GandalfDigitalSavingsHeaderComponent[i11];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GandalfDigitalSavingsHeaderComponent() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ GandalfDigitalSavingsHeaderComponent copy$default(GandalfDigitalSavingsHeaderComponent gandalfDigitalSavingsHeaderComponent, GandalfDigitalSavings gandalfDigitalSavings, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            gandalfDigitalSavings = gandalfDigitalSavingsHeaderComponent.gandalfDigitalSavings;
        }
        return gandalfDigitalSavingsHeaderComponent.copy(gandalfDigitalSavings);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GandalfDigitalSavings getGandalfDigitalSavings() {
        return this.gandalfDigitalSavings;
    }

    public final GandalfDigitalSavingsHeaderComponent copy(GandalfDigitalSavings gandalfDigitalSavings) {
        return new GandalfDigitalSavingsHeaderComponent(gandalfDigitalSavings);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof GandalfDigitalSavingsHeaderComponent) && s.e(this.gandalfDigitalSavings, ((GandalfDigitalSavingsHeaderComponent) other).gandalfDigitalSavings);
    }

    public final GandalfDigitalSavings getGandalfDigitalSavings() {
        return this.gandalfDigitalSavings;
    }

    public int hashCode() {
        GandalfDigitalSavings gandalfDigitalSavings = this.gandalfDigitalSavings;
        if (gandalfDigitalSavings == null) {
            return 0;
        }
        return gandalfDigitalSavings.hashCode();
    }

    public String toString() {
        return "GandalfDigitalSavingsHeaderComponent(gandalfDigitalSavings=" + this.gandalfDigitalSavings + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        GandalfDigitalSavings gandalfDigitalSavings = this.gandalfDigitalSavings;
        if (gandalfDigitalSavings == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gandalfDigitalSavings.writeToParcel(dest, flags);
        }
    }

    public GandalfDigitalSavingsHeaderComponent(GandalfDigitalSavings gandalfDigitalSavings) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.gandalfDigitalSavings = gandalfDigitalSavings;
    }

    public /* synthetic */ GandalfDigitalSavingsHeaderComponent(GandalfDigitalSavings gandalfDigitalSavings, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : gandalfDigitalSavings);
    }
}
