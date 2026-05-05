package f;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Public.DataModel.OTUXParams;

/* JADX INFO: loaded from: classes.dex */
public class y {
    public boolean a(@NonNull Context context, @NonNull OTUXParams oTUXParams) {
        boolean z11;
        if (oTUXParams.getUxParam() != null) {
            c.b.h(context, oTUXParams.getUxParam());
            z11 = true;
        } else {
            z11 = false;
        }
        if (oTUXParams.getOTSDKTheme() != null) {
            c.b.q(context, oTUXParams.getOTSDKTheme());
        }
        return z11;
    }
}
