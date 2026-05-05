package t;

import androidx.recyclerview.widget.h;
import com.adyen.threeds2.R;
import kotlin.Metadata;
import n.SDKItem;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKDiffCallBack;", "Landroidx/recyclerview/widget/h$f;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "<init>", "()V", "oldItem", "newItem", "", "areContentsTheSame", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;)Z", "areItemsTheSame", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class p extends h.f<SDKItem> {
    @Override // androidx.recyclerview.widget.h.f
    public boolean a(SDKItem sDKItem, SDKItem sDKItem2) {
        SDKItem oldItem = sDKItem;
        SDKItem newItem = sDKItem2;
        kotlin.jvm.internal.s.i(oldItem, "oldItem");
        kotlin.jvm.internal.s.i(newItem, "newItem");
        return kotlin.jvm.internal.s.e(oldItem.name, newItem.name) && oldItem.consentState == newItem.consentState;
    }

    @Override // androidx.recyclerview.widget.h.f
    public boolean b(SDKItem sDKItem, SDKItem sDKItem2) {
        SDKItem oldItem = sDKItem;
        SDKItem newItem = sDKItem2;
        kotlin.jvm.internal.s.i(oldItem, "oldItem");
        kotlin.jvm.internal.s.i(newItem, "newItem");
        return kotlin.jvm.internal.s.e(oldItem.id, newItem.id);
    }
}
