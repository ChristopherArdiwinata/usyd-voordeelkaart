package kotlin;

import android.content.Intent;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroid/content/Intent;", "intent", "Le9/h1;", "a", "(Landroid/content/Intent;)Le9/h1;", "navigation-runtime_release"}, k = 5, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle, xs = "androidx/navigation/NavControllerKt")
final /* synthetic */ class C1867q0 {
    public static final C1832h1 a(Intent intent) {
        s.i(intent, "intent");
        return new C1832h1(intent.getData(), intent.getAction(), intent.getType());
    }
}
