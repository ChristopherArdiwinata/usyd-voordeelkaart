package nl.kruidvat.customer.app.ui.gandalf.composable;

import android.content.Context;
import android.net.Uri;
import android.text.Html;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import com.adyen.threeds2.R;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.textview.MaterialTextView;
import com.ovolab.asw.consumer2.network.extension.ImageResourceExtKt;
import com.ovolab.asw.consumer2.network.extension.product.ProductBadgeExtKt;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.ProductBadge;
import com.ovolab.asw.consumer2.network.model.product.Stock;
import com.ovolab.asw.consumer2.network.model.product.StockLevelStatus;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.aswgandalf.model.GandalfBannerBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfBlocksGridComponent;
import com.ovolab.aswgandalf.model.GandalfImage;
import com.ovolab.aswgandalf.model.GandalfProductBlockSlotComponent;
import com.ovolab.aswgandalf.model.GandalfPromoBannerComponent;
import java.util.ArrayList;
import java.util.List;
import kotlin.C3905q3;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVUtils;
import nl.kruidvat.customer.ui.view.NormalTextView;
import nl.kruidvat.customer.utils.m0;

/* JADX INFO: compiled from: BlocksGridComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ay\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052 \b\u0002\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0083\u0001\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00032\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052 \b\u0002\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aK\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u001a2 \b\u0002\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001aw\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052 \b\u0002\u0010\f\u001a\u001a\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u0007\u0018\u00010\t2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfBlocksGridComponent;", "component", "", "Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent;", "banners", "Lkotlin/Function1;", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "Ll30/j0;", "onProductSelected", "Lkotlin/Function2;", "Landroid/net/Uri;", "", "onObjectWithUrlSelected", "onProductAddedToCart", "g", "(Lcom/ovolab/aswgandalf/model/GandalfBlocksGridComponent;Ljava/util/List;Lz30/l;Lz30/p;Lz30/l;Lz3/q;II)V", "Landroid/view/View;", "view", "Landroid/content/Context;", "context", "block", "", "isBlog", "l", "(Landroid/view/View;Landroid/content/Context;Lcom/ovolab/aswgandalf/model/GandalfBlockSlotComponent;Lz30/l;Lz30/l;Lz30/p;Z)V", "Landroid/widget/ImageView;", "Lcom/ovolab/aswgandalf/model/GandalfBannerBlockSlotComponent;", "j", "(Landroid/widget/ImageView;Landroid/content/Context;Lcom/ovolab/aswgandalf/model/GandalfBannerBlockSlotComponent;Lz30/p;)V", "product", "n", "(Landroid/view/View;Landroid/content/Context;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/l;Lz30/p;Lz30/l;)V", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class g {

    /* JADX INFO: compiled from: BlocksGridComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f53430a;

        static {
            int[] iArr = new int[GandalfBlockSlotComponent.Size.values().length];
            try {
                iArr[GandalfBlockSlotComponent.Size.LONG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f53430a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(final com.ovolab.aswgandalf.model.GandalfBlocksGridComponent r19, final java.util.List<? extends com.ovolab.aswgandalf.model.GandalfBlockSlotComponent> r20, z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r21, z30.p<? super android.net.Uri, ? super java.lang.String, l30.j0> r22, z30.l<? super com.ovolab.asw.consumer2.network.model.product.Product, l30.j0> r23, kotlin.InterfaceC3901q r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nl.kruidvat.customer.app.ui.gandalf.composable.g.g(com.ovolab.aswgandalf.model.GandalfBlocksGridComponent, java.util.List, z30.l, z30.p, z30.l, z3.q, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout h(GandalfBlocksGridComponent gandalfBlocksGridComponent, List list, z30.l lVar, z30.l lVar2, z30.p pVar, Context context) {
        int i11;
        Context context2 = context;
        kotlin.jvm.internal.s.i(context2, "context");
        LinearLayout root = me0.d.c(LayoutInflater.from(context2)).getRoot();
        LinearLayout linearLayout = (LinearLayout) root.findViewById(nl.kruidvat.voordeelkaart.R.id.gridContainer);
        TextView textView = (TextView) root.findViewById(nl.kruidvat.voordeelkaart.R.id.title);
        FlexboxLayout flexboxLayout = (FlexboxLayout) root.findViewById(nl.kruidvat.voordeelkaart.R.id.flowLayout);
        textView.setText(KVUtils.j(gandalfBlocksGridComponent.getTitle()));
        linearLayout.setBackgroundColor(b7.a.d(context2, nl.kruidvat.voordeelkaart.R.color.backgroundWhite));
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((GandalfBlockSlotComponent) obj) instanceof GandalfBannerBlockSlotComponent) {
                    arrayList.add(obj);
                }
            }
            while (true) {
                i11 = 0;
                if (arrayList.size() == flexboxLayout.getChildCount()) {
                    break;
                }
                if (arrayList.size() > flexboxLayout.getChildCount()) {
                    flexboxLayout.addView(View.inflate(context2, nl.kruidvat.voordeelkaart.R.layout.item_block, null));
                } else {
                    flexboxLayout.removeViewAt(0);
                }
            }
            for (Object obj2 : arrayList) {
                int i12 = i11 + 1;
                if (i11 < 0) {
                    kotlin.collections.u.x();
                }
                View childAt = flexboxLayout.getChildAt(i11);
                kotlin.jvm.internal.s.h(childAt, "getChildAt(...)");
                m(childAt, context2, (GandalfBlockSlotComponent) obj2, lVar, lVar2, pVar, false, 64, null);
                context2 = context;
                i11 = i12;
            }
            flexboxLayout.invalidate();
        }
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 i(GandalfBlocksGridComponent gandalfBlocksGridComponent, List list, z30.l lVar, z30.p pVar, z30.l lVar2, int i11, int i12, InterfaceC3901q interfaceC3901q, int i13) {
        g(gandalfBlocksGridComponent, list, lVar, pVar, lVar2, interfaceC3901q, C3905q3.a(i11 | 1), i12);
        return l30.j0.f45804a;
    }

    private static final void j(ImageView imageView, Context context, final GandalfBannerBlockSlotComponent gandalfBannerBlockSlotComponent, final z30.p<? super Uri, ? super String, l30.j0> pVar) {
        GandalfImage media;
        String url = null;
        final GandalfPromoBannerComponent banner = gandalfBannerBlockSlotComponent != null ? gandalfBannerBlockSlotComponent.getBanner() : null;
        imageView.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                g.k(banner, gandalfBannerBlockSlotComponent, pVar, view);
            }
        });
        com.bumptech.glide.k kVarT = com.bumptech.glide.b.t(context);
        if (banner != null && (media = banner.getMedia()) != null) {
            url = media.getUrl();
        }
        kVarT.s(KVUtils.b(context, url)).Z(nl.kruidvat.voordeelkaart.R.mipmap.ic_launcher).k(nl.kruidvat.voordeelkaart.R.mipmap.ic_launcher).a(new ao.i().s0(new com.bumptech.glide.load.resource.bitmap.e0(aa0.o.a(3)))).I0(imageView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(GandalfPromoBannerComponent gandalfPromoBannerComponent, GandalfBannerBlockSlotComponent gandalfBannerBlockSlotComponent, z30.p pVar, View view) {
        String urlLink;
        if (gandalfPromoBannerComponent == null || (urlLink = gandalfPromoBannerComponent.getUrlLink()) == null) {
            urlLink = gandalfBannerBlockSlotComponent != null ? gandalfBannerBlockSlotComponent.getUrlLink() : null;
        }
        if (urlLink == null || pVar == null) {
            return;
        }
        pVar.invoke(Uri.parse(urlLink), null);
    }

    private static final void l(View view, Context context, GandalfBlockSlotComponent gandalfBlockSlotComponent, z30.l<? super Product, l30.j0> lVar, z30.l<? super Product, l30.j0> lVar2, z30.p<? super Uri, ? super String, l30.j0> pVar, boolean z11) {
        CardView cardView = (CardView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.container);
        ImageView imageView = (ImageView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.imgLarge);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(nl.kruidvat.voordeelkaart.R.id.productTile);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(nl.kruidvat.voordeelkaart.R.id.extendedContainer);
        TextView textView = (TextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.description);
        int iA = (nl.kruidvat.customer.utils.i0.f54851a.a(context) - (context.getResources().getDimensionPixelSize(nl.kruidvat.voordeelkaart.R.dimen.padding_half) * 2)) / 2;
        GandalfBlockSlotComponent.Size horizontalLength = gandalfBlockSlotComponent.getHorizontalLength();
        int i11 = (horizontalLength == null ? -1 : a.f53430a[horizontalLength.ordinal()]) == 1 ? iA * 2 : iA;
        GandalfBlockSlotComponent.Size verticalLength = gandalfBlockSlotComponent.getVerticalLength();
        if ((verticalLength == null ? -1 : a.f53430a[verticalLength.ordinal()]) == 1) {
            iA *= 2;
        }
        if (z11) {
            cardView.setLayoutParams(new LinearLayout.LayoutParams(-1, iA));
            view.setLayoutParams(new FlexboxLayout.a(i11, -2));
        } else {
            cardView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
            view.setLayoutParams(new FlexboxLayout.a(i11, iA));
        }
        if (gandalfBlockSlotComponent instanceof GandalfProductBlockSlotComponent) {
            boolean z12 = gandalfBlockSlotComponent.getVerticalLength() == GandalfBlockSlotComponent.Size.LONG;
            Product gandalfProduct = ((GandalfProductBlockSlotComponent) gandalfBlockSlotComponent).getGandalfProduct();
            if (gandalfProduct != null) {
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
                if (linearLayout != null) {
                    linearLayout.setVisibility(z12 ? 0 : 8);
                }
                n(view, context, gandalfProduct, lVar, pVar, lVar2);
                return;
            }
            return;
        }
        if (gandalfBlockSlotComponent instanceof GandalfBannerBlockSlotComponent) {
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
            kotlin.jvm.internal.s.f(imageView);
            j(imageView, context, (GandalfBannerBlockSlotComponent) gandalfBlockSlotComponent, pVar);
            if (!z11) {
                if (textView != null) {
                    textView.setVisibility(8);
                }
            } else {
                if (textView != null) {
                    textView.setVisibility(0);
                }
                if (textView != null) {
                    textView.setText(gandalfBlockSlotComponent.getName());
                }
            }
        }
    }

    static /* synthetic */ void m(View view, Context context, GandalfBlockSlotComponent gandalfBlockSlotComponent, z30.l lVar, z30.l lVar2, z30.p pVar, boolean z11, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            lVar = null;
        }
        if ((i11 & 16) != 0) {
            lVar2 = null;
        }
        if ((i11 & 32) != 0) {
            pVar = null;
        }
        if ((i11 & 64) != 0) {
            z11 = false;
        }
        l(view, context, gandalfBlockSlotComponent, lVar, lVar2, pVar, z11);
    }

    public static final void n(View view, Context context, final Product product, final z30.l<? super Product, l30.j0> lVar, final z30.p<? super Uri, ? super String, l30.j0> pVar, final z30.l<? super Product, l30.j0> lVar2) {
        TextView textView;
        NormalTextView normalTextView;
        int i11;
        ProductBadge badge;
        ImageResource image;
        ProductBadge badge2;
        ImageResource image2;
        String primaryImageOrNull;
        String oldValueLabel;
        String formattedOldValue;
        String strP;
        String formattedValue;
        String strP2;
        String strP3;
        kotlin.jvm.internal.s.i(view, "view");
        kotlin.jvm.internal.s.i(context, "context");
        kotlin.jvm.internal.s.i(product, "product");
        TextView textView2 = (TextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.title);
        NormalTextView normalTextView2 = (NormalTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.brand);
        MaterialTextView materialTextView = (MaterialTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.textProductFastlane);
        NormalTextView normalTextView3 = (NormalTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.priceInt);
        NormalTextView normalTextView4 = (NormalTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.priceDec);
        NormalTextView normalTextView5 = (NormalTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.markdownPrice);
        NormalTextView normalTextView6 = (NormalTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.markdownMessage);
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) view.findViewById(nl.kruidvat.voordeelkaart.R.id.markdownContainer);
        NormalTextView normalTextView7 = (NormalTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.sizesAvailable);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(nl.kruidvat.voordeelkaart.R.id.goToPurchase);
        NormalTextView normalTextView8 = (NormalTextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.desc);
        ImageView imageView = (ImageView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.offerBadge);
        TextView textView3 = (TextView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.roundel);
        textView2.setVisibility(8);
        normalTextView2.setVisibility(8);
        Price price = product.getPrice();
        if (price == null || (formattedValue = price.getFormattedValue()) == null || (strP2 = x60.r.P(formattedValue, "€", "", false, 4, null)) == null || (strP3 = x60.r.P(strP2, " ", "", false, 4, null)) == null) {
            textView = textView2;
            normalTextView = normalTextView2;
        } else {
            normalTextView = normalTextView2;
            List listP0 = x60.r.P0(strP3, new String[]{","}, false, 0, 6, null);
            textView = textView2;
            if (listP0 != null) {
                normalTextView3.setText(listP0.get(0) + ".");
                normalTextView4.setText((CharSequence) listP0.get(1));
            }
        }
        if (kotlin.jvm.internal.s.e(product.getFastlane(), Boolean.TRUE)) {
            materialTextView.setVisibility(0);
        } else {
            materialTextView.setVisibility(4);
        }
        Price price2 = product.getPrice();
        String formattedOldValue2 = price2 != null ? price2.getFormattedOldValue() : null;
        if (formattedOldValue2 == null || x60.r.q0(formattedOldValue2)) {
            if (normalTextView5 != null) {
                normalTextView5.setText((CharSequence) null);
            }
            if (normalTextView6 != null) {
                normalTextView6.setText((CharSequence) null);
            }
            if (linearLayoutCompat != null) {
                linearLayoutCompat.setVisibility(8);
            }
        } else {
            if (normalTextView5 != null) {
                Price price3 = product.getPrice();
                normalTextView5.setText((price3 == null || (formattedOldValue = price3.getFormattedOldValue()) == null || (strP = x60.r.P(formattedOldValue, "€", "", false, 4, null)) == null) ? null : x60.r.P(strP, ",", ".", false, 4, null));
            }
            m0.Companion companion = nl.kruidvat.customer.utils.m0.INSTANCE;
            Price price4 = product.getPrice();
            String strD = companion.d(context, (price4 == null || (oldValueLabel = price4.getOldValueLabel()) == null) ? null : x60.r.P(oldValueLabel, ".", "_", false, 4, null));
            if (normalTextView6 != null) {
                normalTextView6.setText(strD);
            }
            if (linearLayoutCompat != null) {
                linearLayoutCompat.setVisibility(0);
            }
            if (normalTextView5 != null) {
                normalTextView5.setPaintFlags(normalTextView5.getPaintFlags() | 16);
            }
        }
        ImageView imageView2 = (ImageView) view.findViewById(nl.kruidvat.voordeelkaart.R.id.icon);
        List<ImageResource> images = product.getImages();
        if (images != null && (primaryImageOrNull = ImageResourceExtKt.getPrimaryImageOrNull(images)) != null) {
            com.bumptech.glide.b.t(view.getContext()).s(KVUtils.b(view.getContext(), primaryImageOrNull)).a(new ao.i().j(nl.kruidvat.voordeelkaart.R.mipmap.ic_launcher)).I0(imageView2);
        }
        if (normalTextView7 != null) {
            normalTextView7.setText(product.getShortDescription());
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                g.o(lVar, product, pVar, view2);
            }
        });
        Stock stock = product.getStock();
        if ((stock != null ? stock.getStockLevelStatus() : null) != StockLevelStatus.IN_STOCK) {
            relativeLayout.setAlpha(0.5f);
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    g.p(view2);
                }
            });
        } else {
            relativeLayout.setAlpha(1.0f);
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    g.q(lVar2, product, view2);
                }
            });
        }
        if (TextUtils.isEmpty(product.getName())) {
            normalTextView8.setVisibility(4);
        } else {
            normalTextView8.setVisibility(0);
            normalTextView8.setText(KVUtils.j(product.getName()));
        }
        TopPromotion topPromotion = product.getTopPromotion();
        if (TextUtils.isEmpty((topPromotion == null || (badge2 = topPromotion.getBadge()) == null || (image2 = badge2.getImage()) == null) ? null : image2.getUrl())) {
            i11 = 8;
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            Context context2 = view.getContext();
            TopPromotion topPromotion2 = product.getTopPromotion();
            kotlin.jvm.internal.s.f(com.bumptech.glide.b.t(view.getContext()).s(KVUtils.b(context2, (topPromotion2 == null || (badge = topPromotion2.getBadge()) == null || (image = badge.getImage()) == null) ? null : image.getUrl())).I0(imageView));
            i11 = 8;
        }
        if (product.getRoundelCategoryBadge() != null) {
            textView3.setVisibility(i11);
            ProductBadge roundelCategoryBadge = product.getRoundelCategoryBadge();
            textView3.setText(roundelCategoryBadge != null ? roundelCategoryBadge.getLabel() : null);
            ProductBadge roundelCategoryBadge2 = product.getRoundelCategoryBadge();
            if (roundelCategoryBadge2 != null) {
                textView3.setBackgroundColor(ProductBadgeExtKt.getBackgroundColor(roundelCategoryBadge2, context));
            }
        } else {
            textView3.setVisibility(i11);
        }
        if (KVUtils.a(context, aa0.a.HomepageProductsType2)) {
            MasterBrand masterBrand = product.getMasterBrand();
            textView.setText(Html.fromHtml(KVUtils.j(masterBrand != null ? masterBrand.getName() : null)).toString());
            NormalTextView normalTextView9 = normalTextView;
            normalTextView9.setText(KVUtils.j(product.getName()));
            normalTextView9.setTypeface(normalTextView9.getTypeface(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(z30.l lVar, Product product, z30.p pVar, View v11) {
        kotlin.jvm.internal.s.i(v11, "v");
        if (KVUtils.a(v11.getContext(), aa0.a.ShowPDP)) {
            if (lVar != null) {
                lVar.invoke(product);
            }
        } else if (pVar != null) {
            pVar.invoke(Uri.parse(nl.kruidvat.customer.app.core.c.INSTANCE.u(product.getUrl())), product.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(z30.l lVar, Product product, View view) {
        if (lVar != null) {
            lVar.invoke(product);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void p(View view) {
    }
}
