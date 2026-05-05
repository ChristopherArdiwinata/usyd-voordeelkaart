package hr;

import android.location.Location;
import androidx.annotation.NonNull;
import com.google.android.gms.location.LocationRequest;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface b {
    @NonNull
    sr.j<Void> d(@NonNull LocationRequest locationRequest, @NonNull Executor executor, @NonNull e eVar);

    @NonNull
    sr.j<Location> g();

    @NonNull
    sr.j<Void> i(@NonNull e eVar);
}
