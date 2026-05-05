package pa0;

import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.u;
import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import nl.kruidvat.customer.app.core.KVApp;

/* JADX INFO: compiled from: BaseFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lpa0/d;", "Landroidx/fragment/app/Fragment;", "", "iconBack", "<init>", "(I)V", "Landroid/os/Bundle;", "bundle", "", "t", "(Landroid/os/Bundle;)J", "savedInstanceState", "Ll30/j0;", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "a", "I", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public class d extends Fragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int iconBack;

    public d() {
        this(0, 1, null);
    }

    private final long t(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        s.h(parcelObtain, "obtain(...)");
        try {
            parcelObtain.writeBundle(bundle);
            return parcelObtain.dataSize();
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Window window;
        super.onCreate(savedInstanceState);
        Log.d("BaseFragment", "class=" + getClass().getName());
        u activity = getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setStatusBarColor(b7.a.d(requireContext(), android.R.color.transparent));
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Double d11;
        s.i(outState, "outState");
        KVApp.Companion companion = KVApp.INSTANCE;
        Boolean bool = (Boolean) companion.a(getContext(), aa0.a.CheckBundleSize);
        if ((bool != null ? bool.booleanValue() : false) && (d11 = (Double) companion.a(getContext(), aa0.a.MaxBundleSizeKB)) != null) {
            if (t(outState) > ((int) d11.doubleValue()) * WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) {
                outState.clear();
            }
        }
        super.onSaveInstanceState(outState);
    }

    public d(int i11) {
        this.iconBack = i11;
    }

    public /* synthetic */ d(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? nl.kruidvat.voordeelkaart.R.drawable.ic_back : i11);
    }
}
