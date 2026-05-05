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
import t.f0;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001(BG\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0016\u0010\"\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010$R&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010%R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'¨\u0006)"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lkotlin/Function2;", "", "", "Ll30/j0;", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lz30/p;Lz30/l;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "p", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "e", "()I", "holder", "position", "onBindViewHolder", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Lz30/l;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "VendorViewHolder", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class f0 extends androidx.recyclerview.widget.n<VendorItem, a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final VendorListData f70088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OTConfiguration f70089g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z30.p<String, Boolean, l30.j0> f70090h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z30.l<String, l30.j0> f70091i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LayoutInflater f70092j;

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u000b2\b\b\u0002\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000b0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001fR&\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010 R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"¨\u0006#"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTVendorAdapter$VendorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "vendorListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "Lkotlin/Function2;", "", "", "Ll30/j0;", "onItemToggleCheckedChange", "Lkotlin/Function1;", "onItemClicked", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Lz30/p;Lz30/l;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;", "item", "isLastItem", "bind", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;Z)V", "configureColors", "()V", "configurePoweredByLogo", "configureSwitchToggle", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorItem;)V", "isOn", "setToggleColor", "(Z)V", "Lcom/onetrust/otpublishers/headless/databinding/OtVendorsListItemBinding;", "Lz30/l;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/VendorListData;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends RecyclerView.g0 {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final y.g f70093u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final VendorListData f70094v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final OTConfiguration f70095w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final z30.p<String, Boolean, l30.j0> f70096x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final z30.l<String, l30.j0> f70097y;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(y.g binding, VendorListData vendorListData, OTConfiguration oTConfiguration, z30.p<? super String, ? super Boolean, l30.j0> onItemToggleCheckedChange, z30.l<? super String, l30.j0> onItemClicked) {
            super(binding.a());
            kotlin.jvm.internal.s.i(binding, "binding");
            kotlin.jvm.internal.s.i(vendorListData, "vendorListData");
            kotlin.jvm.internal.s.i(onItemToggleCheckedChange, "onItemToggleCheckedChange");
            kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
            this.f70093u = binding;
            this.f70094v = vendorListData;
            this.f70095w = oTConfiguration;
            this.f70096x = onItemToggleCheckedChange;
            this.f70097y = onItemClicked;
        }

        public static final void Q(a this$0, VendorItem vendorItem, View view) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            this$0.f70097y.invoke(vendorItem.id);
        }

        public static final void R(a this$0, VendorItem item, CompoundButton compoundButton, boolean z11) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            kotlin.jvm.internal.s.i(item, "$item");
            this$0.f70096x.invoke(item.id, Boolean.valueOf(z11));
            this$0.S(z11);
        }

        public final void O(final VendorItem vendorItem) {
            SwitchCompat switchCompat = this.f70093u.f88493d;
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
            switchCompat.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.e0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    f0.a.R(this.f70083a, vendorItem, compoundButton, z11);
                }
            });
            switchCompat.setContentDescription(this.f70094v.consentLabel);
        }

        public final void P(final VendorItem vendorItem, boolean z11) {
            y.g gVar = this.f70093u;
            RelativeLayout vlItems = gVar.f88497h;
            kotlin.jvm.internal.s.h(vlItems, "vlItems");
            vlItems.setVisibility(!z11 ? 0 : 8);
            View view3 = gVar.f88495f;
            kotlin.jvm.internal.s.h(view3, "view3");
            view3.setVisibility(!z11 ? 0 : 8);
            SwitchCompat switchButton = gVar.f88493d;
            kotlin.jvm.internal.s.h(switchButton, "switchButton");
            switchButton.setVisibility(!z11 ? 0 : 8);
            SwitchCompat legitIntSwitchButton = gVar.f88491b;
            kotlin.jvm.internal.s.h(legitIntSwitchButton, "legitIntSwitchButton");
            legitIntSwitchButton.setVisibility(!z11 ? 0 : 8);
            TextView viewPoweredByLogo = gVar.f88496g;
            kotlin.jvm.internal.s.h(viewPoweredByLogo, "viewPoweredByLogo");
            viewPoweredByLogo.setVisibility(z11 ? 0 : 8);
            if (z11 || vendorItem == null) {
                TextView textView = this.f70093u.f88496g;
                s.x xVar = this.f70094v.otPCUIProperty;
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
                u.d.d(textView, mVar, this.f70095w);
                return;
            }
            gVar.f88494e.setText(vendorItem.name);
            gVar.f88494e.setLabelFor(ry.d.F4);
            SwitchCompat legitIntSwitchButton2 = gVar.f88491b;
            kotlin.jvm.internal.s.h(legitIntSwitchButton2, "legitIntSwitchButton");
            legitIntSwitchButton2.setVisibility(8);
            gVar.f88497h.setOnClickListener(null);
            gVar.f88497h.setOnClickListener(new View.OnClickListener() { // from class: t.d0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f0.a.Q(this.f70078a, vendorItem, view);
                }
            });
            y.g gVar2 = this.f70093u;
            s.c cVar2 = this.f70094v.vlTitleTextProperty;
            TextView vendorName = gVar2.f88494e;
            kotlin.jvm.internal.s.h(vendorName, "vendorName");
            u.d.b(vendorName, cVar2, null, null, false, 6);
            ImageView showMore = gVar2.f88492c;
            kotlin.jvm.internal.s.h(showMore, "showMore");
            f.x.C(showMore, this.f70094v.rightChevronColor);
            View view32 = gVar2.f88495f;
            kotlin.jvm.internal.s.h(view32, "view3");
            f.x.l(view32, this.f70094v.dividerColor);
            O(vendorItem);
        }

        public final void S(boolean z11) {
            SwitchCompat switchCompat = this.f70093u.f88493d;
            String str = z11 ? this.f70094v.toggleThumbOnColor : this.f70094v.toggleThumbOffColor;
            kotlin.jvm.internal.s.h(switchCompat, "");
            f.x.q(switchCompat, this.f70094v.toggleTrackColor, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f0(VendorListData vendorListData, OTConfiguration oTConfiguration, z30.p<? super String, ? super Boolean, l30.j0> onItemToggleCheckedChange, z30.l<? super String, l30.j0> onItemClicked) {
        super(new h0());
        kotlin.jvm.internal.s.i(vendorListData, "vendorListData");
        kotlin.jvm.internal.s.i(onItemToggleCheckedChange, "onItemToggleCheckedChange");
        kotlin.jvm.internal.s.i(onItemClicked, "onItemClicked");
        this.f70088f = vendorListData;
        this.f70089g = oTConfiguration;
        this.f70090h = onItemToggleCheckedChange;
        this.f70091i = onItemClicked;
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
        return B().size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public void p(RecyclerView recyclerView) {
        kotlin.jvm.internal.s.i(recyclerView, "recyclerView");
        super.p(recyclerView);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(recyclerView.getContext());
        kotlin.jvm.internal.s.h(layoutInflaterFrom, "from(recyclerView.context)");
        this.f70092j = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int i11) {
        View viewFindViewById;
        kotlin.jvm.internal.s.i(parent, "parent");
        LayoutInflater layoutInflater = this.f70092j;
        if (layoutInflater == null) {
            kotlin.jvm.internal.s.y("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(ry.e.S, parent, false);
        int i12 = ry.d.f66482e2;
        SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(i12);
        if (switchCompat != null) {
            i12 = ry.d.f66620v4;
            ImageView imageView = (ImageView) viewInflate.findViewById(i12);
            if (imageView != null) {
                i12 = ry.d.F4;
                SwitchCompat switchCompat2 = (SwitchCompat) viewInflate.findViewById(i12);
                if (switchCompat2 != null) {
                    i12 = ry.d.f66614u6;
                    TextView textView = (TextView) viewInflate.findViewById(i12);
                    if (textView != null) {
                        i12 = ry.d.C6;
                        TextView textView2 = (TextView) viewInflate.findViewById(i12);
                        if (textView2 != null && (viewFindViewById = viewInflate.findViewById((i12 = ry.d.G6))) != null) {
                            i12 = ry.d.O6;
                            TextView textView3 = (TextView) viewInflate.findViewById(i12);
                            if (textView3 != null) {
                                i12 = ry.d.P6;
                                RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(i12);
                                if (relativeLayout != null) {
                                    y.g gVar = new y.g((RelativeLayout) viewInflate, switchCompat, imageView, switchCompat2, textView, textView2, viewFindViewById, textView3, relativeLayout);
                                    kotlin.jvm.internal.s.h(gVar, "inflate(inflater, parent, false)");
                                    return new a(gVar, this.f70088f, this.f70089g, this.f70090h, this.f70091i);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i12)));
    }
}
