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
import t.m0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001*BO\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b \u0010!R\u0016\u0010#\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010%R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)¨\u0006+"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "isGeneralToggleEnabled", "Lkotlin/Function2;", "", "Ll30/j0;", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;ZLz30/p;Lz30/l;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "p", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "e", "()I", "holder", "position", "onBindViewHolder", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Z", "Lz30/l;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "VendorViewHolder", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class m0 extends androidx.recyclerview.widget.n<VendorItem, a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final VendorListData f70187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OTConfiguration f70188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f70189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z30.p<String, Boolean, l30.j0> f70190i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z30.l<String, l30.j0> f70191j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LayoutInflater f70192k;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010!R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$¨\u0006%"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorGeneralAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "isGeneralToggleEnabled", "Lkotlin/Function2;", "", "Ll30/j0;", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;ZLz30/p;Lz30/l;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "item", "isLastItem", "bind", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;Z)V", "configureColors", "()V", "configurePoweredByLogo", "configureSwitchToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;)V", "isOn", "setToggleColor", "(Z)V", "Lcom/onetrust/otpublishers/headless/databinding/OtGoogleVendorListItemBinding;", "Z", "Lz30/l;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final y.d f70193u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final VendorListData f70194v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final OTConfiguration f70195w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final boolean f70196x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final z30.p<String, Boolean, l30.j0> f70197y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final z30.l<String, l30.j0> f70198z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(y.d binding, VendorListData vendorListData, OTConfiguration oTConfiguration, boolean z11, z30.p<? super String, ? super Boolean, l30.j0> onItemToggleCheckedChange, z30.l<? super String, l30.j0> onItemClicked) {
            super(binding.a());
            kotlin.jvm.internal.s.i(binding, "binding");
            kotlin.jvm.internal.s.i(vendorListData, "vendorListData");
            kotlin.jvm.internal.s.i(onItemToggleCheckedChange, "onItemToggleCheckedChange");
            kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
            this.f70193u = binding;
            this.f70194v = vendorListData;
            this.f70195w = oTConfiguration;
            this.f70196x = z11;
            this.f70197y = onItemToggleCheckedChange;
            this.f70198z = onItemClicked;
        }

        public static final void Q(a this$0, VendorItem vendorItem, View view) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            this$0.f70198z.invoke(vendorItem.id);
        }

        public static final void R(a this$0, VendorItem item, CompoundButton compoundButton, boolean z11) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            kotlin.jvm.internal.s.i(item, "$item");
            this$0.f70197y.invoke(item.id, Boolean.valueOf(z11));
            this$0.S(z11);
        }

        public final void O(final VendorItem vendorItem) {
            SwitchCompat switchCompat = this.f70193u.f88466c;
            switchCompat.setOnCheckedChangeListener(null);
            int iOrdinal = vendorItem.consentState.ordinal();
            if (iOrdinal == 0) {
                switchCompat.setChecked(true);
                S(true);
            } else if (iOrdinal == 1) {
                switchCompat.setChecked(false);
                S(false);
            } else if (iOrdinal == 2) {
                kotlin.jvm.internal.s.h(switchCompat, "");
                switchCompat.setVisibility(8);
            }
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.l0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    m0.a.R(this.f70177a, vendorItem, compoundButton, z11);
                }
            });
            switchCompat.setContentDescription(this.f70194v.consentLabel);
        }

        public final void P(final VendorItem vendorItem, boolean z11) {
            y.d dVar = this.f70193u;
            RelativeLayout vlItems = dVar.f88470g;
            kotlin.jvm.internal.s.h(vlItems, "vlItems");
            vlItems.setVisibility(!z11 ? 0 : 8);
            View view3 = dVar.f88468e;
            kotlin.jvm.internal.s.h(view3, "view3");
            view3.setVisibility(!z11 ? 0 : 8);
            SwitchCompat switchButton = dVar.f88466c;
            kotlin.jvm.internal.s.h(switchButton, "switchButton");
            switchButton.setVisibility((z11 || !this.f70196x) ? 8 : 0);
            TextView viewPoweredByLogo = dVar.f88469f;
            kotlin.jvm.internal.s.h(viewPoweredByLogo, "viewPoweredByLogo");
            viewPoweredByLogo.setVisibility(z11 ? 0 : 8);
            if (z11 || vendorItem == null) {
                TextView textView = this.f70193u.f88469f;
                s.x xVar = this.f70194v.otPCUIProperty;
                if (xVar == null || !xVar.f66864i) {
                    kotlin.jvm.internal.s.h(textView, "");
                    textView.setVisibility(8);
                    return;
                }
                s.c cVar = xVar.f66867l;
                kotlin.jvm.internal.s.h(cVar, "vendorListData.otPCUIPro…leDescriptionTextProperty");
                textView.setTextColor(Color.parseColor(cVar.f66730c));
                kotlin.jvm.internal.s.h(textView, "");
                u.d.h(textView, cVar.f66728a.f66789b);
                s.m mVar = cVar.f66728a;
                kotlin.jvm.internal.s.h(mVar, "descriptionTextProperty.fontProperty");
                u.d.d(textView, mVar, this.f70195w);
                return;
            }
            ImageView gvShowMore = dVar.f88465b;
            kotlin.jvm.internal.s.h(gvShowMore, "gvShowMore");
            gvShowMore.setVisibility(0);
            dVar.f88467d.setText(vendorItem.name);
            dVar.f88467d.setLabelFor(ry.d.F4);
            dVar.f88470g.setOnClickListener(null);
            dVar.f88470g.setOnClickListener(new View.OnClickListener() { // from class: t.k0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m0.a.Q(this.f70171a, vendorItem, view);
                }
            });
            y.d dVar2 = this.f70193u;
            s.c cVar2 = this.f70194v.vlTitleTextProperty;
            TextView vendorName = dVar2.f88467d;
            kotlin.jvm.internal.s.h(vendorName, "vendorName");
            u.d.b(vendorName, cVar2, null, null, false, 6);
            ImageView gvShowMore2 = dVar2.f88465b;
            kotlin.jvm.internal.s.h(gvShowMore2, "gvShowMore");
            f.x.C(gvShowMore2, this.f70194v.rightChevronColor);
            View view32 = dVar2.f88468e;
            kotlin.jvm.internal.s.h(view32, "view3");
            f.x.l(view32, this.f70194v.dividerColor);
            O(vendorItem);
        }

        public final void S(boolean z11) {
            SwitchCompat switchCompat = this.f70193u.f88466c;
            String str = z11 ? this.f70194v.toggleThumbOnColor : this.f70194v.toggleThumbOffColor;
            kotlin.jvm.internal.s.h(switchCompat, "");
            f.x.q(switchCompat, this.f70194v.toggleTrackColor, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m0(VendorListData vendorListData, OTConfiguration oTConfiguration, boolean z11, z30.p<? super String, ? super Boolean, l30.j0> onItemToggleCheckedChange, z30.l<? super String, l30.j0> onItemClicked) {
        super(new h0());
        kotlin.jvm.internal.s.i(vendorListData, "vendorListData");
        kotlin.jvm.internal.s.i(onItemToggleCheckedChange, "onItemToggleCheckedChange");
        kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
        this.f70187f = vendorListData;
        this.f70188g = oTConfiguration;
        this.f70189h = z11;
        this.f70190i = onItemToggleCheckedChange;
        this.f70191j = onItemClicked;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(a holder, int i11) {
        kotlin.jvm.internal.s.i(holder, "holder");
        List<VendorItem> currentList = B();
        kotlin.jvm.internal.s.h(currentList, "currentList");
        holder.P((VendorItem) kotlin.collections.u.v0(currentList, i11), i11 == e() - 1);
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
        this.f70192k = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int i11) {
        kotlin.jvm.internal.s.i(parent, "parent");
        LayoutInflater layoutInflater = this.f70192k;
        if (layoutInflater == null) {
            kotlin.jvm.internal.s.y("inflater");
            layoutInflater = null;
        }
        y.d dVarB = y.d.b(layoutInflater, parent, false);
        kotlin.jvm.internal.s.h(dVarB, "inflate(inflater, parent, false)");
        return new a(dVarB, this.f70187f, this.f70188g, this.f70189h, this.f70190i, this.f70191j);
    }
}
