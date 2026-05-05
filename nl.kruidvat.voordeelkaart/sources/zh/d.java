package zh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import com.adyen.threeds2.R;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.s;
import ll.i;
import yh.IssuerModel;

/* JADX INFO: compiled from: IssuerListSpinnerAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lzh/d;", "Landroid/widget/BaseAdapter;", "Landroid/content/Context;", "context", "", "Lyh/e;", "issuerList", "", "paymentMethod", "", "hideIssuerLogo", "<init>", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Z)V", "", "getCount", "()I", "position", "a", "(I)Lyh/e;", "", "getItemId", "(I)J", "Landroid/view/View;", "convertView", "Landroid/view/ViewGroup;", "parent", "getView", "(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;", "Landroid/content/Context;", "b", "Ljava/util/List;", "c", "Ljava/lang/String;", "d", "Z", "issuer-list_release"}, k = 1, mv = {1, 9, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class d extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<IssuerModel> issuerList;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final String paymentMethod;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final boolean hideIssuerLogo;

    public d(Context context, List<IssuerModel> issuerList, String paymentMethod, boolean z11) {
        s.i(context, "context");
        s.i(issuerList, "issuerList");
        s.i(paymentMethod, "paymentMethod");
        this.context = context;
        this.issuerList = issuerList;
        this.paymentMethod = paymentMethod;
        this.hideIssuerLogo = z11;
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public IssuerModel getItem(int position) {
        return this.issuerList.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.issuerList.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        f fVar;
        if (convertView == null) {
            i iVarC = i.c(LayoutInflater.from(this.context), parent, false);
            s.h(iVarC, "inflate(...)");
            LinearLayout root = iVarC.getRoot();
            s.h(root, "getRoot(...)");
            fVar = new f(iVarC, this.paymentMethod, this.hideIssuerLogo);
            root.setTag(fVar);
            convertView = root;
        } else {
            Object tag = convertView.getTag();
            s.g(tag, "null cannot be cast to non-null type com.adyen.checkout.issuerlist.internal.ui.view.IssuerListSpinnerViewHolder");
            fVar = (f) tag;
        }
        fVar.O(getItem(position));
        return convertView;
    }
}
