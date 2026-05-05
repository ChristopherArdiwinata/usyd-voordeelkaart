package ur;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.wallet.button.ButtonOptions;

/* JADX INFO: compiled from: com.google.android.gms:play-services-wallet@@19.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public static final View a(Context context, ButtonOptions buttonOptions) {
        d dVar;
        DynamiteModule dynamiteModuleB = b(context);
        try {
            IBinder iBinderD = dynamiteModuleB.d("com.google.android.gms.wallet.dynamite.PayButtonCreatorChimeraImpl");
            if (iBinderD == null) {
                dVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinderD.queryLocalInterface("com.google.android.gms.wallet.button.IPayButtonCreator");
                dVar = iInterfaceQueryLocalInterface instanceof d ? (d) iInterfaceQueryLocalInterface : new d(iBinderD);
            }
        } catch (RemoteException e11) {
            e = e11;
            Log.e("PayButtonProxy", "Failed to create PayButton using dynamite package", e);
        } catch (DynamiteModule.LoadingException e12) {
            e = e12;
            Log.e("PayButtonProxy", "Failed to create PayButton using dynamite package", e);
        }
        if (dVar != null) {
            return (View) sq.d.C(dVar.t3(sq.d.t3(new Context[]{dynamiteModuleB.b(), context}), buttonOptions));
        }
        Log.e("PayButtonProxy", "Failed to get the actual PayButtonCreatorChimeraImpl.");
        return null;
    }

    private static final DynamiteModule b(Context context) {
        try {
            return DynamiteModule.e(context, DynamiteModule.f15173b, "com.google.android.gms.wallet_dynamite");
        } catch (DynamiteModule.LoadingException e11) {
            throw new IllegalStateException(e11);
        }
    }
}
