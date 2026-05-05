package kotlin;

import android.content.Context;
import androidx.view.LifecycleOwner;
import androidx.view.ViewModelStore;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import kotlin.jvm.internal.s;

/* JADX INFO: renamed from: e9.s1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: NavHostController.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Le9/s1;", "Le9/m0;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", "Ll30/j0;", "g0", "(Landroidx/lifecycle/LifecycleOwner;)V", "Landroidx/lifecycle/ViewModelStore;", "viewModelStore", "h0", "(Landroidx/lifecycle/ViewModelStore;)V", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class C1876s1 extends C1851m0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1876s1(Context context) {
        super(context);
        s.i(context, "context");
    }

    @Override // kotlin.C1851m0
    public final void g0(LifecycleOwner owner) {
        s.i(owner, "owner");
        super.g0(owner);
    }

    @Override // kotlin.C1851m0
    public final void h0(ViewModelStore viewModelStore) {
        s.i(viewModelStore, "viewModelStore");
        super.h0(viewModelStore);
    }
}
