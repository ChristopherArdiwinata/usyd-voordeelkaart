package jr;

import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.CameraPosition;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface a extends IInterface {
    @NonNull
    sq.b W0(@NonNull CameraPosition cameraPosition) throws RemoteException;

    @NonNull
    sq.b k1(float f11, float f12) throws RemoteException;
}
