package nl.kruidvat.customer.app.model.modiface;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: ModiFaceMediaComponent.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J(\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0018\u0010\tJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Lnl/kruidvat/customer/app/model/modiface/ModiFaceMedia;", "Landroid/os/Parcelable;", "Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaImage;", "grid", "beforeAfter", "<init>", "(Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaImage;Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaImage;)V", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaImage;", "component2", "copy", "(Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaImage;Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaImage;)Lnl/kruidvat/customer/app/model/modiface/ModiFaceMedia;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lnl/kruidvat/customer/app/model/modiface/ModiFaceMediaImage;", "getGrid", "getBeforeAfter", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class ModiFaceMedia implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<ModiFaceMedia> CREATOR = new a();

    @SerializedName("beforeafter")
    private final ModiFaceMediaImage beforeAfter;

    @SerializedName("grid")
    private final ModiFaceMediaImage grid;

    /* JADX INFO: compiled from: ModiFaceMediaComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a implements Parcelable.Creator<ModiFaceMedia> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ModiFaceMedia createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new ModiFaceMedia(parcel.readInt() == 0 ? null : ModiFaceMediaImage.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? ModiFaceMediaImage.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ModiFaceMedia[] newArray(int i11) {
            return new ModiFaceMedia[i11];
        }
    }

    public ModiFaceMedia(ModiFaceMediaImage modiFaceMediaImage, ModiFaceMediaImage modiFaceMediaImage2) {
        this.grid = modiFaceMediaImage;
        this.beforeAfter = modiFaceMediaImage2;
    }

    public static /* synthetic */ ModiFaceMedia copy$default(ModiFaceMedia modiFaceMedia, ModiFaceMediaImage modiFaceMediaImage, ModiFaceMediaImage modiFaceMediaImage2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            modiFaceMediaImage = modiFaceMedia.grid;
        }
        if ((i11 & 2) != 0) {
            modiFaceMediaImage2 = modiFaceMedia.beforeAfter;
        }
        return modiFaceMedia.copy(modiFaceMediaImage, modiFaceMediaImage2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ModiFaceMediaImage getGrid() {
        return this.grid;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModiFaceMediaImage getBeforeAfter() {
        return this.beforeAfter;
    }

    public final ModiFaceMedia copy(ModiFaceMediaImage grid, ModiFaceMediaImage beforeAfter) {
        return new ModiFaceMedia(grid, beforeAfter);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModiFaceMedia)) {
            return false;
        }
        ModiFaceMedia modiFaceMedia = (ModiFaceMedia) other;
        return s.e(this.grid, modiFaceMedia.grid) && s.e(this.beforeAfter, modiFaceMedia.beforeAfter);
    }

    public final ModiFaceMediaImage getBeforeAfter() {
        return this.beforeAfter;
    }

    public final ModiFaceMediaImage getGrid() {
        return this.grid;
    }

    public int hashCode() {
        ModiFaceMediaImage modiFaceMediaImage = this.grid;
        int iHashCode = (modiFaceMediaImage == null ? 0 : modiFaceMediaImage.hashCode()) * 31;
        ModiFaceMediaImage modiFaceMediaImage2 = this.beforeAfter;
        return iHashCode + (modiFaceMediaImage2 != null ? modiFaceMediaImage2.hashCode() : 0);
    }

    public String toString() {
        return "ModiFaceMedia(grid=" + this.grid + ", beforeAfter=" + this.beforeAfter + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        ModiFaceMediaImage modiFaceMediaImage = this.grid;
        if (modiFaceMediaImage == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            modiFaceMediaImage.writeToParcel(dest, flags);
        }
        ModiFaceMediaImage modiFaceMediaImage2 = this.beforeAfter;
        if (modiFaceMediaImage2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            modiFaceMediaImage2.writeToParcel(dest, flags);
        }
    }
}
