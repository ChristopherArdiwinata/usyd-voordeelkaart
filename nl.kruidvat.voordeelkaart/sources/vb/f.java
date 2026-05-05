package vb;

import android.content.Context;
import android.content.Intent;
import androidx.view.result.contract.ActivityResultContract;
import kotlin.jvm.internal.s;

/* JADX INFO: loaded from: classes3.dex */
public final class f extends ActivityResultContract {
    @Override // androidx.view.result.contract.ActivityResultContract
    public final Intent a(Context context, Object obj) {
        e input = (e) obj;
        s.i(context, "context");
        s.i(input, "input");
        Intent intentPutExtra = new Intent(input.f80424b).putExtra("code", input.f80423a);
        s.h(intentPutExtra, "putExtra(...)");
        return intentPutExtra;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    public final ActivityResultContract.a b(Context context, Object obj) {
        e input = (e) obj;
        s.i(context, "context");
        s.i(input, "input");
        return null;
    }

    @Override // androidx.view.result.contract.ActivityResultContract
    public final Object c(int i11, Intent intent) {
        return i11 == -1 ? d.TW_B_SUCCESS : d.TW_B_ERROR;
    }
}
