package nl.kruidvat.customer.location;

import android.app.PendingIntent;
import com.adyen.threeds2.R;
import kotlin.Metadata;

/* JADX INFO: compiled from: LocationSettingsException.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lnl/kruidvat/customer/location/LocationSettingsException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "Landroid/app/PendingIntent;", "resolution", "<init>", "(Landroid/app/PendingIntent;)V", "a", "Landroid/app/PendingIntent;", "()Landroid/app/PendingIntent;", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class LocationSettingsException extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final PendingIntent resolution;

    public LocationSettingsException(PendingIntent pendingIntent) {
        this.resolution = pendingIntent;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PendingIntent getResolution() {
        return this.resolution;
    }
}
