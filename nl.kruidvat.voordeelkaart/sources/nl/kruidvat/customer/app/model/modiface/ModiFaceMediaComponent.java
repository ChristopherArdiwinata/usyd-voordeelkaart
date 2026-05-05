package nl.kruidvat.customer.app.model.modiface;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.page.Component;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ModiFaceMediaComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u001c\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\bJ\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0010¨\u0006\u001e"}, d2 = {"Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaComponent;", "Lcom/ovolab/asw/consumer2/network/model/page/Component;", "Lnl/kruidvat/customer/app/model/modiface/ModiFaceMedia;", "modelMedia", "<init>", "(Lnl/kruidvat/customer/app/model/modiface/ModiFaceMedia;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lnl/kruidvat/customer/app/model/modiface/ModiFaceMedia;", "copy", "(Lnl/kruidvat/customer/app/model/modiface/ModiFaceMedia;)Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaComponent;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lnl/kruidvat/customer/app/model/modiface/ModiFaceMedia;", "getModelMedia", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ModiFaceMediaComponent extends Component {

    @SerializedName("modelMedia")
    private final ModiFaceMedia modelMedia;
    public static final Parcelable.Creator<ModiFaceMediaComponent> CREATOR = new a();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: ModiFaceMediaComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<ModiFaceMediaComponent> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ModiFaceMediaComponent createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ModiFaceMediaComponent(parcel.readInt() == 0 ? null : ModiFaceMedia.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ModiFaceMediaComponent[] newArray(int i11) {
            return new ModiFaceMediaComponent[i11];
        }
    }

    public ModiFaceMediaComponent(ModiFaceMedia modiFaceMedia) {
        this.modelMedia = modiFaceMedia;
    }

    public static /* synthetic */ ModiFaceMediaComponent copy$default(ModiFaceMediaComponent modiFaceMediaComponent, ModiFaceMedia modiFaceMedia, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            modiFaceMedia = modiFaceMediaComponent.modelMedia;
        }
        return modiFaceMediaComponent.copy(modiFaceMedia);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModiFaceMedia getModelMedia() {
        return this.modelMedia;
    }

    public final ModiFaceMediaComponent copy(ModiFaceMedia modelMedia) {
        return new ModiFaceMediaComponent(modelMedia);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ModiFaceMediaComponent) && s.e(this.modelMedia, ((ModiFaceMediaComponent) other).modelMedia);
    }

    public final ModiFaceMedia getModelMedia() {
        return this.modelMedia;
    }

    public int hashCode() {
        ModiFaceMedia modiFaceMedia = this.modelMedia;
        if (modiFaceMedia == null) {
            return 0;
        }
        return modiFaceMedia.hashCode();
    }

    public String toString() {
        return "ModiFaceMediaComponent(modelMedia=" + this.modelMedia + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        ModiFaceMedia modiFaceMedia = this.modelMedia;
        if (modiFaceMedia == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            modiFaceMedia.writeToParcel(dest, flags);
        }
    }
}
