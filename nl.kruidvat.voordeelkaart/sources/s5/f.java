package s5;

import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.adyen.threeds2.R;
import java.util.Arrays;
import kotlin.C3804c0;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;

/* JADX INFO: compiled from: StringResources.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\b\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u0005\"\u00020\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "id", "", "b", "(ILz3/q;I)Ljava/lang/String;", "", "", "formatArgs", "c", "(I[Ljava/lang/Object;Lz3/q;I)Ljava/lang/String;", "count", "a", "(II[Ljava/lang/Object;Lz3/q;I)Ljava/lang/String;", "ui"}, k = 2, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f {
    public static final String a(int i11, int i12, Object[] objArr, InterfaceC3901q interfaceC3901q, int i13) {
        if (C3804c0.m()) {
            C3804c0.q(523207213, i13, -1, "androidx.compose.ui.res.pluralStringResource (StringResources.android.kt:85)");
        }
        String quantityString = ((Resources) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.g())).getQuantityString(i11, i12, Arrays.copyOf(objArr, objArr.length));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return quantityString;
    }

    public static final String b(int i11, InterfaceC3901q interfaceC3901q, int i12) {
        if (C3804c0.m()) {
            C3804c0.q(1223887937, i12, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:33)");
        }
        String string = ((Resources) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.g())).getString(i11);
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return string;
    }

    public static final String c(int i11, Object[] objArr, InterfaceC3901q interfaceC3901q, int i12) {
        if (C3804c0.m()) {
            C3804c0.q(2071230100, i12, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:46)");
        }
        String string = ((Resources) interfaceC3901q.Q(AndroidCompositionLocals_androidKt.g())).getString(i11, Arrays.copyOf(objArr, objArr.length));
        if (C3804c0.m()) {
            C3804c0.p();
        }
        return string;
    }
}
