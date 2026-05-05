package t;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.adyen.checkout.components.core.Address;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import n.SDKItem;
import n.SDKListData;
import org.json.JSONException;
import org.json.JSONObject;
import t.o;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001,Be\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\"\u0010#R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010(R&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010)R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+¨\u0006-"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter;", "Landroidx/recyclerview/widget/n;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "sdkLevelOptOut", "alwaysActiveText", "alwaysActiveTextColor", "Lkotlin/Function2;", "", "Ll30/j0;", "onItemCheckedChange", "Lkotlin/Function1;", "isAlwaysActiveGroup", "<init>", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/p;Lz30/l;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "p", "(Landroidx/recyclerview/widget/RecyclerView;)V", "", "e", "()I", "holder", "position", "onBindViewHolder", "(Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;I)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/LayoutInflater;", "Lz30/l;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "SDKViewHolder", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class o extends androidx.recyclerview.widget.n<SDKItem, a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SDKListData f70203f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final OTConfiguration f70204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f70205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f70206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f70207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z30.p<String, Boolean, l30.j0> f70208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final z30.l<String, Boolean> f70209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LayoutInflater f70210m;

    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001aJ\u0019\u0010!\u001a\u00020\u000e2\b\b\u0002\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"R\u0016\u0010\n\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010#R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010%R&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006)"}, d2 = {"Lcom/onetrust/otpublishers/headless/UI/adapter/OTSDKAdapter$SDKViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$g0;", "Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;", "binding", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "sdkListData", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "otConfiguration", "", "sdkLevelOptOut", "alwaysActiveText", "alwaysActiveTextColor", "Lkotlin/Function2;", "", "Ll30/j0;", "onItemCheckedChange", "Lkotlin/Function1;", "isAlwaysActiveGroup", "<init>", "(Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lz30/p;Lz30/l;)V", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "item", "isLastItem", "bind", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;Z)V", "configureDescription", "(Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;)V", "configureName", "configureOTLogoProperty", "()V", "configureSdkToggleVisibility", "configureToggles", "isOn", "setToggleColor", "(Z)V", "Ljava/lang/String;", "Lcom/onetrust/otpublishers/headless/databinding/OtSdkListItemBinding;", "Lz30/l;", "Lz30/p;", "Lcom/onetrust/otpublishers/headless/Public/DataModel/OTConfiguration;", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKListData;", "OTPublishersHeadlessSDK_release"}, k = 1, mv = {1, 6, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class a extends RecyclerView.g0 {
        public final z30.p<String, Boolean, l30.j0> A;
        public final z30.l<String, Boolean> B;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final y.e f70211u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public final SDKListData f70212v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public final OTConfiguration f70213w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final String f70214x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public final String f70215y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public final String f70216z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(y.e binding, SDKListData sdkListData, OTConfiguration oTConfiguration, String str, String str2, String str3, z30.p<? super String, ? super Boolean, l30.j0> onItemCheckedChange, z30.l<? super String, Boolean> isAlwaysActiveGroup) {
            super(binding.a());
            kotlin.jvm.internal.s.i(binding, "binding");
            kotlin.jvm.internal.s.i(sdkListData, "sdkListData");
            kotlin.jvm.internal.s.i(onItemCheckedChange, "onItemCheckedChange");
            kotlin.jvm.internal.s.i(isAlwaysActiveGroup, "isAlwaysActiveGroup");
            this.f70211u = binding;
            this.f70212v = sdkListData;
            this.f70213w = oTConfiguration;
            this.f70214x = str;
            this.f70215y = str2;
            this.f70216z = str3;
            this.A = onItemCheckedChange;
            this.B = isAlwaysActiveGroup;
        }

        public static final void P(a this$0, SDKItem item, CompoundButton compoundButton, boolean z11) {
            kotlin.jvm.internal.s.i(this$0, "this$0");
            kotlin.jvm.internal.s.i(item, "$item");
            this$0.A.invoke(item.id, Boolean.valueOf(z11));
            SwitchCompat switchCompat = this$0.f70211u.f88477g;
            String str = z11 ? this$0.f70212v.toggleThumbColorOn : this$0.f70212v.toggleThumbColorOff;
            kotlin.jvm.internal.s.h(switchCompat, "");
            f.x.q(switchCompat, this$0.f70212v.toggleTrackColor, str);
        }

        public final void O(final SDKItem sDKItem) {
            y.e eVar = this.f70211u;
            eVar.f88477g.setOnCheckedChangeListener(null);
            SwitchCompat legitIntSwitchButton = eVar.f88474d;
            kotlin.jvm.internal.s.h(legitIntSwitchButton, "legitIntSwitchButton");
            legitIntSwitchButton.setVisibility(8);
            eVar.f88477g.setContentDescription(this.f70212v.consentLabel);
            eVar.f88477g.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: t.n
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    o.a.P(this.f70199a, sDKItem, compoundButton, z11);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o(SDKListData sdkListData, OTConfiguration oTConfiguration, String str, String str2, String str3, z30.p<? super String, ? super Boolean, l30.j0> onItemCheckedChange, z30.l<? super String, Boolean> isAlwaysActiveGroup) {
        super(new p());
        kotlin.jvm.internal.s.i(sdkListData, "sdkListData");
        kotlin.jvm.internal.s.i(onItemCheckedChange, "onItemCheckedChange");
        kotlin.jvm.internal.s.i(isAlwaysActiveGroup, "isAlwaysActiveGroup");
        this.f70203f = sdkListData;
        this.f70204g = oTConfiguration;
        this.f70205h = str;
        this.f70206i = str2;
        this.f70207j = str3;
        this.f70208k = onItemCheckedChange;
        this.f70209l = isAlwaysActiveGroup;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void q(a holder, int i11) {
        int i12;
        i.f fVar;
        boolean z11;
        SwitchCompat switchButton;
        String str;
        String str2;
        kotlin.jvm.internal.s.i(holder, "holder");
        List<SDKItem> currentList = B();
        kotlin.jvm.internal.s.h(currentList, "currentList");
        SDKItem sDKItem = (SDKItem) kotlin.collections.u.v0(currentList, i11);
        boolean z12 = i11 == e() - 1;
        y.e eVar = holder.f70211u;
        RelativeLayout itemLayout = eVar.f88473c;
        kotlin.jvm.internal.s.h(itemLayout, "itemLayout");
        itemLayout.setVisibility(!z12 ? 0 : 8);
        TextView viewPoweredByLogo = eVar.f88479i;
        kotlin.jvm.internal.s.h(viewPoweredByLogo, "viewPoweredByLogo");
        viewPoweredByLogo.setVisibility(z12 ? 0 : 8);
        String str3 = "";
        if (z12 || sDKItem == null) {
            TextView textView = holder.f70211u.f88479i;
            s.x xVar = holder.f70212v.otPCUIProperty;
            if (xVar == null || !xVar.f66864i) {
                kotlin.jvm.internal.s.h(textView, "");
                textView.setVisibility(8);
                return;
            }
            s.c cVar = xVar.f66867l;
            kotlin.jvm.internal.s.h(cVar, "sdkListData.otPCUIProper…leDescriptionTextProperty");
            textView.setTextColor(Color.parseColor(cVar.f66730c));
            kotlin.jvm.internal.s.h(textView, "");
            u.d.h(textView, cVar.f66728a.f66789b);
            s.m mVar = cVar.f66728a;
            kotlin.jvm.internal.s.h(mVar, "descriptionTextProperty.fontProperty");
            u.d.d(textView, mVar, holder.f70213w);
            return;
        }
        TextView textView2 = holder.f70211u.f88476f;
        textView2.setText(sDKItem.name);
        s.c cVar2 = holder.f70212v.summaryTitle;
        kotlin.jvm.internal.s.h(textView2, "");
        u.d.b(textView2, cVar2, null, null, false, 6);
        TextView textView3 = holder.f70211u.f88475e;
        kotlin.jvm.internal.s.h(textView3, "");
        String str4 = sDKItem.description;
        if (str4 == null || str4.length() == 0 || !holder.f70212v.showSdkDescription || kotlin.jvm.internal.s.e(Address.ADDRESS_NULL_PLACEHOLDER, sDKItem.description)) {
            i12 = 8;
        } else {
            u.d.a(textView3, sDKItem.description);
            i12 = 0;
        }
        textView3.setVisibility(i12);
        u.d.b(textView3, holder.f70212v.summaryDescription, null, null, false, 6);
        holder.O(sDKItem);
        eVar.f88476f.setLabelFor(ry.d.F4);
        View view3 = eVar.f88478h;
        kotlin.jvm.internal.s.h(view3, "view3");
        f.x.l(view3, holder.f70212v.dividerColor);
        SwitchCompat switchButton2 = eVar.f88477g;
        kotlin.jvm.internal.s.h(switchButton2, "switchButton");
        switchButton2.setVisibility(0);
        if (!Boolean.parseBoolean(holder.f70214x)) {
            SwitchCompat switchButton3 = eVar.f88477g;
            kotlin.jvm.internal.s.h(switchButton3, "switchButton");
            switchButton3.setVisibility(8);
            TextView alwaysActiveTextSdk = eVar.f88472b;
            kotlin.jvm.internal.s.h(alwaysActiveTextSdk, "alwaysActiveTextSdk");
            alwaysActiveTextSdk.setVisibility(8);
            return;
        }
        y.e eVar2 = holder.f70211u;
        Context context = eVar2.f88471a.getContext();
        new JSONObject();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        Boolean bool = Boolean.FALSE;
        if (f.x.v(sharedPreferences2.getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            fVar = new i.f(context, sharedPreferences, sharedPreferences.getString("OT_ACTIVE_PROFILE_ID", ""));
            z11 = true;
        } else {
            fVar = null;
            z11 = false;
        }
        if (z11) {
            sharedPreferences = fVar;
        }
        SharedPreferences sharedPreferences3 = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOTT_DEFAULT_USER", 0);
        if (f.x.v(new i.d(context, "OTT_DEFAULT_USER", false).a().getString("OT_ENABLE_MULTI_PROFILE", bool.toString()), false)) {
            new i.f(context, sharedPreferences3, sharedPreferences3.getString("OT_ACTIVE_PROFILE_ID", ""));
        }
        String str5 = sDKItem.id;
        try {
            JSONObject jSONObject = new JSONObject(sharedPreferences.getString("OTT_INTERNAL_SDK_GROUP_MAP", ""));
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (jSONObject.get(next).toString().contains(str5)) {
                    str3 = next;
                }
            }
        } catch (JSONException e11) {
            OTLogger.a(6, "SdkListHelper", "Error while fetching groupId by sdkId : " + e11.getMessage());
        }
        if (str3 == null) {
            return;
        }
        kotlin.jvm.internal.s.h(str3, "SdkListHelper(root.conte…d(item.id) ?: return@with");
        if (holder.B.invoke(str3).booleanValue()) {
            SwitchCompat switchButton4 = eVar2.f88477g;
            kotlin.jvm.internal.s.h(switchButton4, "switchButton");
            switchButton4.setVisibility(8);
            TextView alwaysActiveTextSdk2 = eVar2.f88472b;
            kotlin.jvm.internal.s.h(alwaysActiveTextSdk2, "alwaysActiveTextSdk");
            alwaysActiveTextSdk2.setVisibility(0);
            eVar2.f88472b.setText(holder.f70215y);
            String str6 = holder.f70216z;
            if (str6 == null || str6.length() == 0) {
                return;
            }
            eVar2.f88472b.setTextColor(Color.parseColor(holder.f70216z));
            return;
        }
        TextView alwaysActiveTextSdk3 = eVar2.f88472b;
        kotlin.jvm.internal.s.h(alwaysActiveTextSdk3, "alwaysActiveTextSdk");
        alwaysActiveTextSdk3.setVisibility(8);
        int iOrdinal = sDKItem.consentState.ordinal();
        if (iOrdinal == 0) {
            eVar2.f88477g.setChecked(true);
            switchButton = eVar2.f88477g;
            kotlin.jvm.internal.s.h(switchButton, "switchButton");
            SDKListData sDKListData = holder.f70212v;
            str = sDKListData.toggleTrackColor;
            str2 = sDKListData.toggleThumbColorOn;
        } else {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                SwitchCompat switchButton5 = eVar2.f88477g;
                kotlin.jvm.internal.s.h(switchButton5, "switchButton");
                switchButton5.setVisibility(8);
                return;
            }
            eVar2.f88477g.setChecked(false);
            switchButton = eVar2.f88477g;
            kotlin.jvm.internal.s.h(switchButton, "switchButton");
            SDKListData sDKListData2 = holder.f70212v;
            str = sDKListData2.toggleTrackColor;
            str2 = sDKListData2.toggleThumbColorOff;
        }
        f.x.q(switchButton, str, str2);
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
        this.f70210m = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public RecyclerView.g0 s(ViewGroup parent, int i11) {
        View viewFindViewById;
        kotlin.jvm.internal.s.i(parent, "parent");
        LayoutInflater layoutInflater = this.f70210m;
        if (layoutInflater == null) {
            kotlin.jvm.internal.s.y("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(ry.e.f66679y, parent, false);
        int i12 = ry.d.E;
        TextView textView = (TextView) viewInflate.findViewById(i12);
        if (textView != null) {
            i12 = ry.d.Z1;
            RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(i12);
            if (relativeLayout != null) {
                i12 = ry.d.f66482e2;
                SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(i12);
                if (switchCompat != null) {
                    i12 = ry.d.f66460b4;
                    TextView textView2 = (TextView) viewInflate.findViewById(i12);
                    if (textView2 != null) {
                        FrameLayout frameLayout = (FrameLayout) viewInflate;
                        i12 = ry.d.f66524j4;
                        TextView textView3 = (TextView) viewInflate.findViewById(i12);
                        if (textView3 != null) {
                            i12 = ry.d.f66620v4;
                            ImageView imageView = (ImageView) viewInflate.findViewById(i12);
                            if (imageView != null) {
                                i12 = ry.d.F4;
                                SwitchCompat switchCompat2 = (SwitchCompat) viewInflate.findViewById(i12);
                                if (switchCompat2 != null && (viewFindViewById = viewInflate.findViewById((i12 = ry.d.G6))) != null) {
                                    i12 = ry.d.O6;
                                    TextView textView4 = (TextView) viewInflate.findViewById(i12);
                                    if (textView4 != null) {
                                        y.e eVar = new y.e(frameLayout, textView, relativeLayout, switchCompat, textView2, frameLayout, textView3, imageView, switchCompat2, viewFindViewById, textView4);
                                        kotlin.jvm.internal.s.h(eVar, "inflate(inflater, parent, false)");
                                        return new a(eVar, this.f70203f, this.f70204g, this.f70205h, this.f70206i, this.f70207j, this.f70208k, this.f70209l);
                                    }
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
