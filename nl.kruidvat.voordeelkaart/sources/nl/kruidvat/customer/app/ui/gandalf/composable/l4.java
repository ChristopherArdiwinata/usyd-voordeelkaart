package nl.kruidvat.customer.app.ui.gandalf.composable;

import android.content.Context;
import android.net.Uri;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.extension.cart.CartExtKt;
import com.ovolab.asw.consumer2.network.extension.product.ProductExtKt;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.product.MasterBrand;
import com.ovolab.asw.consumer2.network.model.product.PowerReviewsSummary;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.aswgandalf.model.GandalfProductOfDayComponent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import da0.OrderWarning;
import java.util.List;
import ke0.d;
import kotlin.C3804c0;
import kotlin.C3905q3;
import kotlin.InterfaceC3878m4;
import kotlin.InterfaceC3901q;
import kotlin.Metadata;
import nl.kruidvat.customer.app.core.KVUtils;

/* JADX INFO: compiled from: ProductOfTheDayComponent.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0087\u0001\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0097\u0001\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00050\u00042\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001au\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a?\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010$\u001a\u00020\u00192\b\u0010\"\u001a\u0004\u0018\u00010!2\b\b\u0002\u0010#\u001a\u00020\u0019¢\u0006\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfProductOfDayComponent;", "component", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "product", "Lkotlin/Function1;", "Ll30/j0;", "onProductSelected", "Landroid/net/Uri;", "onObjectWithUrlSelected", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "onCartUpdated", "", "onProgress", "Lda0/k;", "onOrderWarning", "q", "(Lcom/ovolab/aswgandalf/model/GandalfProductOfDayComponent;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz3/q;I)V", "Landroid/content/Context;", "context", "Lme0/k;", "view", "Lke0/d;", "cartUpdater", "t", "(Landroid/content/Context;Lme0/k;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lke0/d;Lz30/l;Lz30/l;Lz30/l;Lz30/l;Lz30/l;)V", "", "previousNumber", "changedNumber", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "(Lcom/ovolab/asw/consumer2/network/model/product/Product;Lke0/d;IILme0/k;Lz30/l;Lz30/l;Lz30/l;)V", "onCartUpdate", "B", "(Lme0/k;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lke0/d;Lz30/l;)V", "Landroid/text/Editable;", "text", "defaultValue", "F", "(Landroid/text/Editable;I)I", "app_kvnProdRelease"}, k = 2, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class l4 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(z30.l lVar, Product product, View v11) {
        kotlin.jvm.internal.s.i(v11, "v");
        lVar.invoke(product);
    }

    private static final void B(final me0.k kVar, final Product product, ke0.d dVar, final z30.l<? super Cart, l30.j0> lVar) {
        dVar.d(new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.b4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l4.E(lVar, product, kVar, (Cart) obj);
            }
        });
    }

    static /* synthetic */ void C(me0.k kVar, Product product, ke0.d dVar, z30.l lVar, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            lVar = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.w3
                @Override // z30.l
                public final Object invoke(Object obj2) {
                    return l4.D((Cart) obj2);
                }
            };
        }
        B(kVar, product, dVar, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 D(Cart cart) {
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 E(z30.l lVar, Product product, me0.k kVar, Cart cart) {
        Integer quantity;
        lVar.invoke(cart);
        if (cart == null || !CartExtKt.containsProduct(cart, product)) {
            me0.m mVar = kVar.f49761b;
            mVar.f49776b.setVisibility(0);
            mVar.f49778d.setVisibility(4);
            mVar.f49777c.setVisibility(4);
            mVar.f49779e.setVisibility(4);
        } else {
            OrderEntry productEntry = CartExtKt.getProductEntry(cart, product);
            me0.m mVar2 = kVar.f49761b;
            mVar2.f49776b.setVisibility(4);
            mVar2.f49778d.setVisibility(0);
            mVar2.f49777c.setVisibility(0);
            mVar2.f49779e.setVisibility(0);
            int iIntValue = (productEntry == null || (quantity = productEntry.getQuantity()) == null) ? 0 : quantity.intValue();
            mVar2.f49779e.setText(String.valueOf(iIntValue));
            ImageView imageView = mVar2.f49778d;
            Integer maxOrderQuantity = product.getMaxOrderQuantity();
            imageView.setEnabled(iIntValue < (maxOrderQuantity != null ? maxOrderQuantity.intValue() : 15));
        }
        return l30.j0.f45804a;
    }

    public static final int F(Editable editable, int i11) {
        Integer numV;
        if (editable != null) {
            try {
                String string = editable.toString();
                if (string != null && (numV = x60.r.v(string)) != null) {
                    return numV.intValue();
                }
            } catch (Exception unused) {
            }
        }
        return i11;
    }

    public static /* synthetic */ int G(Editable editable, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return F(editable, i11);
    }

    private static final void H(final Product product, final ke0.d dVar, int i11, int i12, final me0.k kVar, final z30.l<? super Cart, l30.j0> lVar, final z30.l<? super Boolean, l30.j0> lVar2, final z30.l<? super OrderWarning, l30.j0> lVar3) {
        final int iE = d.Companion.e(ke0.d.INSTANCE, product, i12, i11, null, null, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.h4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l4.I(product, lVar3, (Product) obj);
            }
        }, 24, null);
        dVar.f(product, iE, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.i4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l4.J(lVar2, ((Boolean) obj).booleanValue());
            }
        }, new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.j4
            @Override // z30.a
            public final Object invoke() {
                return l4.K(kVar, iE);
            }
        }, new z30.a() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.k4
            @Override // z30.a
            public final Object invoke() {
                return l4.L(kVar, product, dVar, lVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 I(Product product, z30.l lVar, Product it) {
        kotlin.jvm.internal.s.i(it, "it");
        Integer maxOrderQuantity = product.getMaxOrderQuantity();
        if (maxOrderQuantity != null) {
            lVar.invoke(new OrderWarning(maxOrderQuantity.intValue(), OrderWarning.a.MAXIMALE));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 J(z30.l lVar, boolean z11) {
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z11));
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 K(me0.k kVar, int i11) {
        kVar.f49761b.f49779e.setText(String.valueOf(i11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 L(me0.k kVar, Product product, ke0.d dVar, final z30.l lVar) {
        B(kVar, product, dVar, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.a4
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l4.M(lVar, (Cart) obj);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 M(z30.l lVar, Cart cart) {
        lVar.invoke(cart);
        return l30.j0.f45804a;
    }

    public static final void q(final GandalfProductOfDayComponent component, final Product product, final z30.l<? super Product, l30.j0> onProductSelected, final z30.l<? super Uri, l30.j0> onObjectWithUrlSelected, final z30.l<? super Cart, l30.j0> onCartUpdated, final z30.l<? super Boolean, l30.j0> onProgress, final z30.l<? super OrderWarning, l30.j0> onOrderWarning, InterfaceC3901q interfaceC3901q, final int i11) {
        int i12;
        InterfaceC3901q interfaceC3901q2;
        kotlin.jvm.internal.s.i(component, "component");
        kotlin.jvm.internal.s.i(product, "product");
        kotlin.jvm.internal.s.i(onProductSelected, "onProductSelected");
        kotlin.jvm.internal.s.i(onObjectWithUrlSelected, "onObjectWithUrlSelected");
        kotlin.jvm.internal.s.i(onCartUpdated, "onCartUpdated");
        kotlin.jvm.internal.s.i(onProgress, "onProgress");
        kotlin.jvm.internal.s.i(onOrderWarning, "onOrderWarning");
        InterfaceC3901q interfaceC3901qJ = interfaceC3901q.j(1942951085);
        if ((i11 & 48) == 0) {
            i12 = (interfaceC3901qJ.G(product) ? 32 : 16) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 384) == 0) {
            i12 |= interfaceC3901qJ.G(onProductSelected) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= interfaceC3901qJ.G(onObjectWithUrlSelected) ? 2048 : WXMediaMessage.DESCRIPTION_LENGTH_LIMIT;
        }
        if ((i11 & 24576) == 0) {
            i12 |= interfaceC3901qJ.G(onCartUpdated) ? 16384 : 8192;
        }
        if ((196608 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onProgress) ? WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT : WXMediaMessage.THUMB_LENGTH_LIMIT;
        }
        if ((1572864 & i11) == 0) {
            i12 |= interfaceC3901qJ.G(onOrderWarning) ? 1048576 : 524288;
        }
        if (interfaceC3901qJ.q((599185 & i12) != 599184, i12 & 1)) {
            if (C3804c0.m()) {
                C3804c0.q(1942951085, i12, -1, "nl.kruidvat.customer.app.ui.gandalf.composable.ProductOfTheDayComponent (ProductOfTheDayComponent.kt:39)");
            }
            Object objE = interfaceC3901qJ.E();
            InterfaceC3901q.Companion companion = InterfaceC3901q.INSTANCE;
            if (objE == companion.a()) {
                objE = new ke0.d();
                interfaceC3901qJ.w(objE);
            }
            final ke0.d dVar = (ke0.d) objE;
            boolean zG = interfaceC3901qJ.G(product) | interfaceC3901qJ.G(dVar) | ((i12 & 896) == 256) | ((i12 & 7168) == 2048) | ((57344 & i12) == 16384) | ((458752 & i12) == 131072) | ((i12 & 3670016) == 1048576);
            Object objE2 = interfaceC3901qJ.E();
            if (zG || objE2 == companion.a()) {
                z30.l lVar = new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.v3
                    @Override // z30.l
                    public final Object invoke(Object obj) {
                        return l4.r(product, dVar, onProductSelected, onObjectWithUrlSelected, onCartUpdated, onProgress, onOrderWarning, (Context) obj);
                    }
                };
                interfaceC3901qJ.w(lVar);
                objE2 = lVar;
            }
            interfaceC3901q2 = interfaceC3901qJ;
            androidx.compose.ui.viewinterop.e.a((z30.l) objE2, t2.e3.n(t2.x3.h(o4.m.INSTANCE, 0.0f, 1, null), l6.i.j(16)), null, interfaceC3901q2, 48, 4);
            if (C3804c0.m()) {
                C3804c0.p();
            }
        } else {
            interfaceC3901q2 = interfaceC3901qJ;
            interfaceC3901q2.N();
        }
        InterfaceC3878m4 interfaceC3878m4M = interfaceC3901q2.m();
        if (interfaceC3878m4M != null) {
            interfaceC3878m4M.a(new z30.p() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.c4
                @Override // z30.p
                public final Object invoke(Object obj, Object obj2) {
                    return l4.s(component, product, onProductSelected, onObjectWithUrlSelected, onCartUpdated, onProgress, onOrderWarning, i11, (InterfaceC3901q) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout r(Product product, ke0.d dVar, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, Context context) {
        kotlin.jvm.internal.s.i(context, "context");
        me0.k kVarC = me0.k.c(LayoutInflater.from(context));
        kotlin.jvm.internal.s.h(kVarC, "inflate(...)");
        t(context, kVarC, product, dVar, lVar, lVar2, lVar3, lVar4, lVar5);
        return kVarC.getRoot();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 s(GandalfProductOfDayComponent gandalfProductOfDayComponent, Product product, z30.l lVar, z30.l lVar2, z30.l lVar3, z30.l lVar4, z30.l lVar5, int i11, InterfaceC3901q interfaceC3901q, int i12) {
        q(gandalfProductOfDayComponent, product, lVar, lVar2, lVar3, lVar4, lVar5, interfaceC3901q, C3905q3.a(i11 | 1));
        return l30.j0.f45804a;
    }

    private static final void t(Context context, final me0.k kVar, final Product product, final ke0.d dVar, final z30.l<? super Product, l30.j0> lVar, z30.l<? super Uri, l30.j0> lVar2, final z30.l<? super Cart, l30.j0> lVar3, final z30.l<? super Boolean, l30.j0> lVar4, final z30.l<? super OrderWarning, l30.j0> lVar5) {
        ImageResource imageResource;
        Integer numberOfReviews;
        Double averageRating;
        String url;
        kVar.f49769j.setText(KVUtils.j(product.getName()));
        TextView textView = kVar.f49768i;
        String shortDescription = product.getShortDescription();
        String url2 = null;
        if (shortDescription == null) {
            MasterBrand masterBrand = product.getMasterBrand();
            shortDescription = masterBrand != null ? masterBrand.getName() : null;
        }
        textView.setText(KVUtils.j(shortDescription));
        ImageResource thumbnailImage = product.getThumbnailImage();
        if (thumbnailImage == null || (url = thumbnailImage.getUrl()) == null) {
            List<ImageResource> images = product.getImages();
            if (images != null && (imageResource = (ImageResource) kotlin.collections.u.u0(images)) != null) {
                url2 = imageResource.getUrl();
            }
        } else {
            url2 = url;
        }
        com.bumptech.glide.b.t(context).s(KVUtils.b(context, url2)).a(new ao.i().j(nl.kruidvat.voordeelkaart.R.mipmap.ic_launcher)).I0(kVar.f49767h);
        me0.o includePrice = kVar.f49763d;
        kotlin.jvm.internal.s.h(includePrice, "includePrice");
        te0.j.b(includePrice, product);
        PowerReviewsSummary powerReviewsSummary = product.getPowerReviewsSummary();
        float fDoubleValue = (powerReviewsSummary == null || (averageRating = powerReviewsSummary.getAverageRating()) == null) ? 0.0f : (float) averageRating.doubleValue();
        me0.p pVar = kVar.f49764e;
        int iIntValue = 0;
        int i11 = 0;
        for (Object obj : kotlin.collections.u.q(pVar.f49792b, pVar.f49793c, pVar.f49794d, pVar.f49795e, pVar.f49796f)) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                kotlin.collections.u.x();
            }
            ImageView imageView = (ImageView) obj;
            float f11 = i12;
            if (fDoubleValue >= f11) {
                imageView.setImageResource(nl.kruidvat.voordeelkaart.R.drawable.icon_star_reviews);
            } else if (f11 - fDoubleValue >= 1.0f) {
                imageView.setImageResource(nl.kruidvat.voordeelkaart.R.drawable.icon_star_reviews_off);
            } else {
                imageView.setImageResource(nl.kruidvat.voordeelkaart.R.drawable.icon_star_reviews_half);
            }
            i11 = i12;
        }
        TextView textView2 = kVar.f49770k;
        PowerReviewsSummary powerReviewsSummary2 = product.getPowerReviewsSummary();
        if (powerReviewsSummary2 != null && (numberOfReviews = powerReviewsSummary2.getNumberOfReviews()) != null) {
            iIntValue = numberOfReviews.intValue();
        }
        textView2.setText("(" + iIntValue + ")");
        if (ProductExtKt.isOutOfStock(product)) {
            kVar.f49761b.f49776b.setVisibility(8);
        } else {
            C(kVar, product, dVar, null, 8, null);
        }
        kVar.f49761b.f49776b.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.d4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l4.u(dVar, product, lVar4, kVar, lVar3, view);
            }
        });
        kVar.f49761b.f49778d.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.e4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l4.y(kVar, product, dVar, lVar3, lVar4, lVar5, view);
            }
        });
        kVar.f49761b.f49777c.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.f4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l4.z(kVar, product, dVar, lVar3, lVar4, lVar5, view);
            }
        });
        kVar.f49765f.setOnClickListener(new View.OnClickListener() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.g4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                l4.A(lVar, product, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u(final ke0.d dVar, final Product product, final z30.l lVar, final me0.k kVar, final z30.l lVar2, View view) {
        dVar.e(product, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.x3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l4.v(lVar, ((Boolean) obj).booleanValue());
            }
        }, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.y3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l4.w(kVar, product, dVar, lVar2, ((Boolean) obj).booleanValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 v(z30.l lVar, boolean z11) {
        lVar.invoke(Boolean.valueOf(z11));
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 w(me0.k kVar, Product product, ke0.d dVar, final z30.l lVar, boolean z11) {
        B(kVar, product, dVar, new z30.l() { // from class: nl.kruidvat.customer.app.ui.gandalf.composable.z3
            @Override // z30.l
            public final Object invoke(Object obj) {
                return l4.x(lVar, (Cart) obj);
            }
        });
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 x(z30.l lVar, Cart cart) {
        lVar.invoke(cart);
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(me0.k kVar, Product product, ke0.d dVar, z30.l lVar, z30.l lVar2, z30.l lVar3, View view) {
        int iG = G(kVar.f49761b.f49779e.getText(), 0, 2, null);
        H(product, dVar, iG, iG + 1, kVar, lVar, lVar2, lVar3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(me0.k kVar, Product product, ke0.d dVar, z30.l lVar, z30.l lVar2, z30.l lVar3, View view) {
        int iG = G(kVar.f49761b.f49779e.getText(), 0, 2, null);
        H(product, dVar, iG, iG - 1, kVar, lVar, lVar2, lVar3);
    }
}
