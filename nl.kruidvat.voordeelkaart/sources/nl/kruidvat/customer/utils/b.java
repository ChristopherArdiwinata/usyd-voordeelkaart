package nl.kruidvat.customer.utils;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.b;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;

/* JADX INFO: compiled from: AlertUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\f\u001a\u00020\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnl/kruidvat/customer/utils/b;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", OTUXParamsKeys.OT_UX_TITLE, "message", "", "style", "Ll30/j0;", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)V", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f54835a = new b();

    private b() {
    }

    public static final void b(Context context, String title, String message, int style) {
        kotlin.jvm.internal.s.i(title, "title");
        kotlin.jvm.internal.s.i(message, "message");
        if (context != null) {
            new b.a(context, style).q(title).d(false).i(message).m(android.R.string.ok, new DialogInterface.OnClickListener() { // from class: nl.kruidvat.customer.utils.a
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i11) {
                    b.c(dialogInterface, i11);
                }
            }).f(nl.kruidvat.voordeelkaart.R.mipmap.ic_launcher).s();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(DialogInterface dialogInterface, int i11) {
        dialogInterface.dismiss();
    }
}
