package lc0;

import android.app.PendingIntent;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: lc0.l3, reason: from toString */
/* JADX INFO: compiled from: GandalfStates.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Llc0/l3;", "", "", "isLocationAvailable", "Landroid/app/PendingIntent;", "resolution", "<init>", "(ZLandroid/app/PendingIntent;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Landroid/app/PendingIntent;", "getResolution", "()Landroid/app/PendingIntent;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class LocationAvailability {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLocationAvailable;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final PendingIntent resolution;

    public LocationAvailability(boolean z11, PendingIntent pendingIntent) {
        this.isLocationAvailable = z11;
        this.resolution = pendingIntent;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIsLocationAvailable() {
        return this.isLocationAvailable;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationAvailability)) {
            return false;
        }
        LocationAvailability locationAvailability = (LocationAvailability) other;
        return this.isLocationAvailable == locationAvailability.isLocationAvailable && kotlin.jvm.internal.s.e(this.resolution, locationAvailability.resolution);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLocationAvailable) * 31;
        PendingIntent pendingIntent = this.resolution;
        return iHashCode + (pendingIntent == null ? 0 : pendingIntent.hashCode());
    }

    public String toString() {
        return "LocationAvailability(isLocationAvailable=" + this.isLocationAvailable + ", resolution=" + this.resolution + ")";
    }

    public /* synthetic */ LocationAvailability(boolean z11, PendingIntent pendingIntent, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : pendingIntent);
    }
}
