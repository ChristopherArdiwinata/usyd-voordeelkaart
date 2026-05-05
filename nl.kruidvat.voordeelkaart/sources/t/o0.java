package t;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import java.util.List;
import kotlin.Metadata;
import n.VendorItem;
import n.VendorListData;
import t.o0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B3\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010!R&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006&"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter$VendorViewHolder;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lkotlin/Function2;", "", "", "Ll30/j0;", "onItemToggleCheckedChange", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lz30/p;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "p", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "e", "()I", "holder", "position", "onBindViewHolder", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter$VendorViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter$VendorViewHolder;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "VendorViewHolder", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o0 extends androidx.recyclerview.widget.n<VendorItem, a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final VendorListData f70217f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OTConfiguration f70218g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z30.p<String, Boolean, l30.j0> f70219h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LayoutInflater f70220i;

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\u0019\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001dR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001f¨\u0006 "}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGoogleAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lkotlin/Function2;", "", "", "Ll30/j0;", "onItemToggleCheckedChange", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lz30/p;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "item", "isLastItem", "bind", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;Z)V", "configureColors", "()V", "configurePoweredByLogo", "configureSwitchToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;)V", "isOn", "setToggleColor", "(Z)V", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final y.d f70221u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final VendorListData f70222v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final OTConfiguration f70223w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final z30.p<String, Boolean, l30.j0> f70224x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(y.d binding, VendorListData vendorListData, OTConfiguration oTConfiguration, z30.p<? super String, ? super Boolean, l30.j0> onItemToggleCheckedChange) {
            super(binding.a());
            kotlin.jvm.internal.s.i(binding, "binding");
            kotlin.jvm.internal.s.i(vendorListData, "vendorListData");
            kotlin.jvm.internal.s.i(onItemToggleCheckedChange, "onItemToggleCheckedChange");
            this.f70221u = binding;
            this.f70222v = vendorListData;
            this.f70223w = oTConfiguration;
            this.f70224x = onItemToggleCheckedChange;
        }

        public static final void P(a this$0, VendorItem item, CompoundButton compoundButton, boolean z11) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            kotlin.jvm.internal.s.i(item, "$item");
            this$0.f70224x.invoke(item.id, Boolean.valueOf(z11));
            this$0.Q(z11);
        }

        public final void O(final VendorItem vendorItem) {
            SwitchCompat switchCompat = this.f70221u.f88466c;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = vendorItem.consentState.ordinal();
            if (iOrdinal == 0) {
                switchCompat.setChecked(true);
                Q(true);
            } else if (iOrdinal == 1) {
                switchCompat.setChecked(false);
                Q(false);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.n0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    o0.a.P(this.f70201a, vendorItem, compoundButton, z11);
                }
            });
            switchCompat.setContentDescription(this.f70222v.consentLabel);
        }

        public final void Q(boolean z11) {
            SwitchCompat switchCompat = this.f70221u.f88466c;
            String str = z11 ? this.f70222v.toggleThumbOnColor : this.f70222v.toggleThumbOffColor;
            kotlin.jvm.internal.s.h(switchCompat, "");
            f.x.q(switchCompat, this.f70222v.toggleTrackColor, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o0(VendorListData vendorListData, OTConfiguration oTConfiguration, z30.p<? super String, ? super Boolean, l30.j0> onItemToggleCheckedChange) {
        super(new h0());
        kotlin.jvm.internal.s.i(vendorListData, "vendorListData");
        kotlin.jvm.internal.s.i(onItemToggleCheckedChange, "onItemToggleCheckedChange");
        this.f70217f = vendorListData;
        this.f70218g = oTConfiguration;
        this.f70219h = onItemToggleCheckedChange;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(a holder, int i11) {
        kotlin.jvm.internal.s.i(holder, "holder");
        List<VendorItem> currentList = B();
        kotlin.jvm.internal.s.h(currentList, "currentList");
        VendorItem vendorItem = (VendorItem) kotlin.collections.u.v0(currentList, i11);
        boolean z11 = i11 == e() - 1;
        y.d dVar = holder.f70221u;
        RelativeLayout vlItems = dVar.f88470g;
        kotlin.jvm.internal.s.h(vlItems, "vlItems");
        vlItems.setVisibility(!z11 ? 0 : 8);
        View view3 = dVar.f88468e;
        kotlin.jvm.internal.s.h(view3, "view3");
        view3.setVisibility(!z11 ? 0 : 8);
        SwitchCompat switchButton = dVar.f88466c;
        kotlin.jvm.internal.s.h(switchButton, "switchButton");
        switchButton.setVisibility(!z11 ? 0 : 8);
        TextView viewPoweredByLogo = dVar.f88469f;
        kotlin.jvm.internal.s.h(viewPoweredByLogo, "viewPoweredByLogo");
        viewPoweredByLogo.setVisibility(z11 ? 0 : 8);
        if (!z11 && vendorItem != null) {
            dVar.f88467d.setText(vendorItem.name);
            dVar.f88467d.setLabelFor(ry.d.F4);
            y.d dVar2 = holder.f70221u;
            s.c cVar = holder.f70222v.vlTitleTextProperty;
            TextView vendorName = dVar2.f88467d;
            kotlin.jvm.internal.s.h(vendorName, "vendorName");
            u.d.b(vendorName, cVar, null, null, false, 6);
            ImageView gvShowMore = dVar2.f88465b;
            kotlin.jvm.internal.s.h(gvShowMore, "gvShowMore");
            f.x.C(gvShowMore, holder.f70222v.rightChevronColor);
            View view32 = dVar2.f88468e;
            kotlin.jvm.internal.s.h(view32, "view3");
            f.x.l(view32, holder.f70222v.dividerColor);
            holder.O(vendorItem);
            return;
        }
        TextView textView = holder.f70221u.f88469f;
        s.x xVar = holder.f70222v.otPCUIProperty;
        if (xVar == null || !xVar.f66864i) {
            kotlin.jvm.internal.s.h(textView, "");
            textView.setVisibility(8);
            return;
        }
        s.c cVar2 = xVar.f66867l;
        kotlin.jvm.internal.s.h(cVar2, "vendorListData.otPCUIPro…leDescriptionTextProperty");
        textView.setTextColor(Color.parseColor(cVar2.f66730c));
        kotlin.jvm.internal.s.h(textView, "");
        u.d.h(textView, cVar2.f66728a.f66789b);
        s.m mVar = cVar2.f66728a;
        kotlin.jvm.internal.s.h(mVar, "descriptionTextProperty.fontProperty");
        u.d.d(textView, mVar, holder.f70223w);
    }

    @Override // androidx.recyclerview.widget.n, androidx.recyclerview.widget.RecyclerView.h
    public int e() {
        return super.e() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void p(RecyclerView recyclerView) {
        kotlin.jvm.internal.s.i(recyclerView, "recyclerView");
        super.p(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        kotlin.jvm.internal.s.h(layoutInflaterFrom, "from(recyclerView.context)");
        this.f70220i = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int i11) {
        kotlin.jvm.internal.s.i(parent, "parent");
        LayoutInflater layoutInflater = this.f70220i;
        if (layoutInflater == null) {
            kotlin.jvm.internal.s.y("inflater");
            layoutInflater = null;
        }
        y.d dVarB = y.d.b(layoutInflater, parent, false);
        kotlin.jvm.internal.s.h(dVarB, "inflate(inflater, parent, false)");
        return new a(dVarB, this.f70217f, this.f70218g, this.f70219h);
    }
}
