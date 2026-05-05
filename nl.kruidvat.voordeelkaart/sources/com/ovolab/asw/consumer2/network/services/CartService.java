package com.ovolab.asw.consumer2.network.services;

import com.adyen.threeds2.R;
import com.google.gson.JsonObject;
import com.ovolab.asw.consumer2.network.model.CheckPostalCodeResponse;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.cart.AdditionalDeliveryInfo;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.cart.CartModification;
import com.ovolab.asw.consumer2.network.model.cart.MarketplaceAdjustmentResponse;
import com.ovolab.asw.consumer2.network.model.offer.MarketplaceBuyBoxOffer;
import com.ovolab.asw.consumer2.network.model.order.AddEGiftCardResponse;
import com.ovolab.asw.consumer2.network.model.order.CartModifications;
import com.ovolab.asw.consumer2.network.model.order.ConfigurationInfos;
import com.ovolab.asw.consumer2.network.model.order.GiftCardTransaction;
import com.ovolab.asw.consumer2.network.model.order.MultipleUpdateCartRequest;
import com.ovolab.asw.consumer2.network.model.order.Order;
import com.ovolab.asw.consumer2.network.model.order.OrderEntries;
import com.ovolab.asw.consumer2.network.model.order.OrderEntry;
import com.ovolab.asw.consumer2.network.model.order.PayWithGiftCardRequest;
import com.ovolab.asw.consumer2.network.model.order.PaymentsDetailsResponse;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryDateEstimation;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryModeList;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryModeSlotRequest;
import com.ovolab.asw.consumer2.network.model.order.payment.PayWithPointsPaymentMode;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentDetails;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentModeList;
import com.ovolab.asw.consumer2.network.model.order.payment.PaymentTokenRequest;
import com.ovolab.asw.consumer2.network.model.payment.KlarnaPaymentSession;
import com.ovolab.asw.consumer2.network.model.product.OverlimitedBrand;
import com.ovolab.asw.consumer2.network.model.store.PickupStoreResponse;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.ovolab.asw.consumer2.network.model.store.StoreStockFinderCart;
import com.ovolab.asw.consumer2.network.model.user.GuestUser;
import com.ovolab.asw.consumer2.network.model.voucher.VoucherList;
import gk0.y;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import jk0.a;
import jk0.b;
import jk0.f;
import jk0.h;
import jk0.l;
import jk0.n;
import jk0.o;
import jk0.p;
import jk0.r;
import jk0.s;
import jk0.t;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import l30.j0;
import ve0.c0;
import ve0.e0;

/* JADX INFO: compiled from: CartService.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ú\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\bf\u0018\u00002\u00020\u0001J>\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u0004H§@¢\u0006\u0004\b\n\u0010\u000bJH\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u000e\u0010\u000fJ>\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0015JJ\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b\u0014\u0010\u0018JL\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u00122\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b\u001c\u0010\u001dJ*\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0004\b\u001f\u0010 J4\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010!\u001a\u00020\u0004H§@¢\u0006\u0004\b\"\u0010#J@\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0016H§@¢\u0006\u0004\b$\u0010%J>\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b&\u0010\u0015JJ\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b&\u0010\u0018J*\u0010'\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0004\b'\u0010 JL\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010!\u001a\u00020\u00042\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010)\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b*\u0010+J6\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0010H§@¢\u0006\u0004\b,\u0010-JJ\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b,\u0010\u0018JJ\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00100\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u00162\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b.\u0010\u0018J6\u0010/\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u0010H§@¢\u0006\u0004\b/\u0010-J*\u00100\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0004\b0\u0010 J4\u00102\u001a\b\u0012\u0004\u0012\u0002010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b2\u00103J@\u00105\u001a\b\u0012\u0004\u0012\u0002040\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u00122\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b5\u00106J@\u00105\u001a\b\u0012\u0004\u0012\u0002040\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u00042\n\b\u0003\u0010(\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b5\u00107Jp\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u00108\u001a\u00020\u00042\n\b\u0001\u00109\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010;\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010)\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010<\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0004\b=\u0010>J@\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u00108\u001a\u00020\u00042\n\b\u0001\u0010@\u001a\u0004\u0018\u00010?H§@¢\u0006\u0004\b=\u0010AJX\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u00108\u001a\u00020\u00042\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\u00042\u0016\b\u0001\u0010B\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0016H§@¢\u0006\u0004\b=\u0010CJ>\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u00108\u001a\u00020\u00042\b\b\u0001\u0010E\u001a\u00020DH§@¢\u0006\u0004\b=\u0010FJ*\u0010J\u001a\b\u0012\u0004\u0012\u00020I0\b2\b\b\u0001\u0010G\u001a\u00020\u00042\b\b\u0001\u0010H\u001a\u00020\u0004H§@¢\u0006\u0004\bJ\u0010 J*\u0010L\u001a\b\u0012\u0004\u0012\u00020K0\b2\b\b\u0001\u00108\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\bL\u0010MJ>\u0010O\u001a\b\u0012\u0004\u0012\u00020K0\b2\b\b\u0001\u00108\u001a\u00020\u00042\b\b\u0001\u0010H\u001a\u00020\u00042\b\b\u0001\u0010N\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\bO\u0010PJN\u0010V\u001a\b\u0012\u0004\u0012\u00020K0\b2\b\b\u0001\u00108\u001a\u00020\u00042\n\b\u0001\u0010R\u001a\u0004\u0018\u00010Q2\n\b\u0001\u0010S\u001a\u0004\u0018\u00010Q2\n\b\u0001\u0010U\u001a\u0004\u0018\u00010T2\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\bV\u0010WJ6\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010Y\u001a\u0004\u0018\u00010XH§@¢\u0006\u0004\bZ\u0010[J*\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0004\b\\\u0010 J4\u0010^\u001a\b\u0012\u0004\u0012\u00020]0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\b^\u00103J4\u0010`\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010_\u001a\u00020\u0004H§@¢\u0006\u0004\b`\u0010#J@\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010a\u001a\u0004\u0018\u00010T2\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\bc\u0010dJL\u0010c\u001a\b\u0012\u0004\u0012\u00020b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010a\u001a\u0004\u0018\u00010T2\n\b\u0001\u0010e\u001a\u0004\u0018\u00010T2\b\b\u0001\u0010\u0013\u001a\u00020\u0004H§@¢\u0006\u0004\bc\u0010fJ*\u0010g\u001a\b\u0012\u0004\u0012\u00020b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\bg\u0010MJB\u0010j\u001a\b\u0012\u0004\u0012\u00020b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010h\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010i\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0004\bj\u0010PJB\u0010j\u001a\b\u0012\u0004\u0012\u00020b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\n\b\u0003\u0010h\u001a\u0004\u0018\u00010\u00042\n\b\u0003\u0010i\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0004H§@¢\u0006\u0004\bj\u00107J,\u0010k\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0004\bk\u0010 J4\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010m\u001a\u00020lH§@¢\u0006\u0004\bn\u0010oJ4\u0010n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010m\u001a\u00020pH§@¢\u0006\u0004\bn\u0010qJ>\u0010u\u001a\b\u0012\u0004\u0012\u00020t0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0003\u0010r\u001a\u00020T2\b\b\u0001\u0010m\u001a\u00020sH§@¢\u0006\u0004\bu\u0010vJ@\u0010x\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010w\u001a\u0004\u0018\u00010\f2\b\b\u0001\u0010m\u001a\u00020lH§@¢\u0006\u0004\bx\u0010yJ4\u0010|\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010{\u001a\u00020zH§@¢\u0006\u0004\b|\u0010}J6\u0010~\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010w\u001a\u0004\u0018\u00010\fH§@¢\u0006\u0004\b~\u0010\u007fJ?\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0010\b\u0001\u0010\u0081\u0001\u001a\t\u0012\u0004\u0012\u00020\u00040\u0080\u0001H§@¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0090\u0001\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u0088\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0084\u0001\u001a\u0004\u0018\u00010\f2\u000b\b\u0001\u0010\u0085\u0001\u001a\u0004\u0018\u00010\f2\n\b\u0001\u0010R\u001a\u0004\u0018\u00010Q2\n\b\u0001\u0010S\u001a\u0004\u0018\u00010Q2\u000b\b\u0001\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u009d\u0001\u0010\u008d\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0084\u0001\u001a\u0004\u0018\u00010\f2\u000b\b\u0001\u0010\u0085\u0001\u001a\u0004\u0018\u00010\f2\n\b\u0001\u0010R\u001a\u0004\u0018\u00010Q2\n\b\u0001\u0010S\u001a\u0004\u0018\u00010Q2\u000b\b\u0001\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u008b\u0001\u001a\u0004\u0018\u00010T2\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001JÄ\u0001\u0010\u0092\u0001\u001a\t\u0012\u0005\u0012\u00030\u008c\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0084\u0001\u001a\u0004\u0018\u00010\f2\u000b\b\u0001\u0010\u0085\u0001\u001a\u0004\u0018\u00010\f2\n\b\u0001\u0010R\u001a\u0004\u0018\u00010Q2\n\b\u0001\u0010S\u001a\u0004\u0018\u00010Q2\u000b\b\u0001\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u008b\u0001\u001a\u0004\u0018\u00010T2\u000b\b\u0001\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00042\u000b\b\u0001\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0006\b\u0092\u0001\u0010\u0093\u0001J7\u0010\u0095\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010\u0094\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\b\u0095\u0001\u0010#J-\u0010\u0097\u0001\u001a\t\u0012\u0005\u0012\u00030\u0096\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0005\b\u0097\u0001\u0010 J7\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010\u0094\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\b\u0098\u0001\u0010#JN\u0010\u009b\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0015\b\u0001\u0010\u0099\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0005\b\u009b\u0001\u0010\u0018JD\u0010\u009b\u0001\u001a\t\u0012\u0005\u0012\u00030\u009a\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010\u009d\u0001\u001a\u00030\u009c\u00012\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0006\b\u009b\u0001\u0010\u009e\u0001JC\u0010 \u0001\u001a\t\u0012\u0005\u0012\u00030\u009f\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\u0014\b\u0001\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0016H§@¢\u0006\u0005\b \u0001\u0010%J7\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010¡\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\b¢\u0001\u0010#J,\u0010¢\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0005\b¢\u0001\u0010 J7\u0010£\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010¡\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\b£\u0001\u0010#JD\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010¡\u0001\u001a\u00020\u00042\n\b\u0001\u0010\u009d\u0001\u001a\u00030\u009a\u0001H§@¢\u0006\u0006\b¤\u0001\u0010¥\u0001J9\u0010¨\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010§\u0001\u001a\u00030¦\u0001H§@¢\u0006\u0006\b¨\u0001\u0010©\u0001J7\u0010«\u0001\u001a\t\u0012\u0005\u0012\u00030ª\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0005\b«\u0001\u00103J7\u0010\u00ad\u0001\u001a\t\u0012\u0005\u0012\u00030¬\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0005\b\u00ad\u0001\u00103J>\u0010¯\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030®\u00010\u0080\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0005\b¯\u0001\u00103J7\u0010±\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010°\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\b±\u0001\u0010#JB\u0010²\u0001\u001a\b\u0012\u0004\u0012\u00020\u001b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u00122\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0005\b²\u0001\u00106J-\u0010´\u0001\u001a\t\u0012\u0005\u0012\u00030³\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0005\b´\u0001\u0010 JE\u0010·\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010µ\u0001\u001a\u00020\f2\u000b\b\u0003\u0010¶\u0001\u001a\u0004\u0018\u00010QH§@¢\u0006\u0006\b·\u0001\u0010¸\u0001J,\u0010¹\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0005\b¹\u0001\u0010 J9\u0010¼\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\n\b\u0001\u0010»\u0001\u001a\u00030º\u0001H§@¢\u0006\u0006\b¼\u0001\u0010½\u0001J7\u0010¿\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010¾\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\b¿\u0001\u0010#J6\u0010À\u0001\u001a\b\u0012\u0004\u0012\u00020b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u0012H§@¢\u0006\u0005\bÀ\u0001\u00103JX\u0010Ä\u0001\u001a\b\u0012\u0004\u0012\u00020b0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0013\u001a\u00020\u00122\t\b\u0001\u0010Á\u0001\u001a\u00020\u00042\t\b\u0001\u0010Â\u0001\u001a\u00020\f2\t\b\u0001\u0010Ã\u0001\u001a\u00020\u0004H§@¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J,\u0010Æ\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0005\bÆ\u0001\u0010 JZ\u0010Ê\u0001\u001a6\u00122\u00120\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0005\u0012\u00030È\u00010\u0080\u00010Ç\u0001j\u0017\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0005\u0012\u00030È\u00010\u0080\u0001`É\u00010\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u0004H§@¢\u0006\u0005\bÊ\u0001\u0010 JP\u0010Î\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010Ë\u0001\u001a\u00020\u00042\u0016\b\u0001\u0010Í\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0005\u0012\u00030Ì\u00010\u0016H§@¢\u0006\u0006\bÎ\u0001\u0010Ï\u0001J8\u0010Ò\u0001\u001a\t\u0012\u0005\u0012\u00030Ñ\u00010\b2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010Ð\u0001\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0004H§@¢\u0006\u0005\bÒ\u0001\u0010#JW\u0010Ö\u0001\u001a\u0010\u0012\f\u0012\n\u0012\u0005\u0012\u00030Õ\u00010\u0080\u00010\b2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\t\b\u0001\u0010Ó\u0001\u001a\u00020\u00042\t\b\u0001\u0010Ô\u0001\u001a\u00020\u00042\u000b\b\u0003\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0004H§@¢\u0006\u0005\bÖ\u0001\u0010+JO\u0010Ù\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010G\u001a\u00020\u00042\n\b\u0001\u0010:\u001a\u0004\u0018\u00010\u00042\n\b\u0001\u0010Ø\u0001\u001a\u00030×\u0001H§@¢\u0006\u0006\bÙ\u0001\u0010Ú\u0001J7\u0010Ü\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00042\t\b\u0001\u0010Û\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\bÜ\u0001\u0010#J7\u0010Þ\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\t\b\u0001\u0010Ý\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\bÞ\u0001\u0010#J7\u0010à\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\t\b\u0001\u0010ß\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\bà\u0001\u0010#JC\u0010â\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\t\b\u0001\u0010ß\u0001\u001a\u00020\u00042\t\b\u0001\u0010á\u0001\u001a\u00020\fH§@¢\u0006\u0006\bâ\u0001\u0010ã\u0001J7\u0010ä\u0001\u001a\b\u0012\u0004\u0012\u00020\u001e0\b2\b\b\u0001\u0010\u0006\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00042\t\b\u0001\u0010ß\u0001\u001a\u00020\u0004H§@¢\u0006\u0005\bä\u0001\u0010#¨\u0006å\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/services/CartService;", "", "Lcom/ovolab/asw/consumer2/network/model/order/ConfigurationInfos;", "giftOptions", "", "userId", "cartId", "formStepId", "Lgk0/y;", "Lcom/ovolab/asw/consumer2/network/model/cart/CartModification;", "attachGiftOptionOrder", "(Lcom/ovolab/asw/consumer2/network/model/order/ConfigurationInfos;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "entryNumber", "attachGiftOptionEntry", "(Lcom/ovolab/asw/consumer2/network/model/order/ConfigurationInfos;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "address", "Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;", "fields", "createBillingAddress", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "data", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adjustmentType", "adjustmentGroup", "Lve0/e0;", "adjustByIdentifier", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ll30/j0;", "deleteBillingAddress", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addressId", "setBillingAddress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBillingAddress", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDeliveryAddress", "deleteDeliveryAddress", "countryIso", "currency", "setDeliveryAddress", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setMarketplaceAddressDelivery", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDeliveryContactDetails", "setDeliveryPostOfficeAddress", "deleteDeliveryMode", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "getDeliveryMode", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeList;", "getDeliveryModes", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliveryModeCode", "deliverySlot", "storeId", "country", "lang", "setDeliveryMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeSlotRequest;", "deliveryModeSlotRequest", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryModeSlotRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extraDictionary", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/cart/AdditionalDeliveryInfo;", "additionalDeliveryInfo", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/cart/AdditionalDeliveryInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliveryMode", "postalCode", "Lcom/ovolab/asw/consumer2/network/model/CheckPostalCodeResponse;", "checkPostalCode", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryDateEstimation;", "getEstimatedDelivery", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "streetNumber", "getEstimatedDeliveryPostOffice", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "latitude", "longitude", "", "showTime", "getEstimatedDeliveryStore", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentTokenRequest;", "paymentTokenRequest", "getPaymentForm", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentTokenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePaymentMode", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentModeList;", "getPaymentModes", "paymentModeCode", "setPaymentMode", "stocks", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "getCart", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMiraklOffers", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMostRecentCart", "oldCartId", "toMergeCartGuid", "createCart", "deleteCart", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "entry", "addToCart", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceBuyBoxOffer;", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/offer/MarketplaceBuyBoxOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "strictStockCheck", "Lcom/ovolab/asw/consumer2/network/model/order/OrderEntries;", "Lcom/ovolab/asw/consumer2/network/model/order/CartModifications;", "addToCartMulti", "(Ljava/lang/String;Ljava/lang/String;ZLcom/ovolab/asw/consumer2/network/model/order/OrderEntries;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "entryId", "updateEntry", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/MultipleUpdateCartRequest;", "multipleUpdateCartRequest", "updateMultipleEntries", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/MultipleUpdateCartRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteEntry", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "productCodes", "deleteEntriesByProductCode", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentPage", "pageSize", "query", "sort", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getPickupStores", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pickupAvailable", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFinderCart;", "getRtsPickupStores", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filter", "deliveryModeId", "deliveryModeType", "getClickAndCollectPickupStores", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "voucherId", "addVoucher", "Lcom/ovolab/asw/consumer2/network/model/voucher/VoucherList;", "getVouchers", "deleteVoucher", "body", "Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;", "addGiftCard", "Lcom/ovolab/asw/consumer2/network/model/order/PayWithGiftCardRequest;", "giftCard", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/PayWithGiftCardRequest;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/AddEGiftCardResponse;", "addEGiftCard", "cardNumber", "removeGiftCard", "removeGiftCardBody", "updateGiftCard", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/GiftCardTransaction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/user/GuestUser;", "userData", "setGuestCustomer", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/GuestUser;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/ovolab/asw/consumer2/network/model/order/Order;", "placeOrder", "Lcom/ovolab/asw/consumer2/network/model/order/PaymentsDetailsResponse;", "getPaymentSubscriptions", "Lcom/ovolab/asw/consumer2/network/model/product/OverlimitedBrand;", "getOverlimitedBrands", "orderId", "orderConfirmation", "adjustCart", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PayWithPointsPaymentMode;", "getPayWithPoints", "points", "amount", "payWithPoints", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePayWithPoints", "Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;", "paymentDetails", "createPaymentDetails", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/payment/PaymentDetails;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentDetailsId", "setPaymentDetails", "getMarketplaceDeliveryModels", "selectedShippingOptionCode", "leadTimeToShip", "shopId", "setMarketplaceSelectedDeliveryModes", "(Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/services/FieldsRequested;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanupMarketplaceDeliveryInfo", "Ljava/util/HashMap;", "Lcom/ovolab/asw/consumer2/network/model/cart/MarketplaceAdjustmentResponse;", "Lkotlin/collections/HashMap;", "getOffersValidationMessageMarketplace", "stepId", "Lve0/c0;", "partMap", "updatePmedQuestionnaire", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "paymentMode", "Lcom/ovolab/asw/consumer2/network/model/payment/KlarnaPaymentSession;", "setPaymentSession", "searchOption", "language", "Lcom/ovolab/asw/consumer2/network/model/store/PickupStoreResponse;", "searchStoresForPickup", "Lcom/google/gson/JsonObject;", "rawData", "setDeliveryPromiseForDeliveryMode", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/google/gson/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deliveryCode", "validateDeliveryPromises", "storeName", "setStoreForPickup", "promotionNumber", "approvePromotion", "quantity", "approvePromotionQuantity", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "declinePromotion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public interface CartService {

    /* JADX INFO: compiled from: CartService.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class DefaultImpls {
        public static /* synthetic */ Object addToCartMulti$default(CartService cartService, String str, String str2, boolean z11, OrderEntries orderEntries, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addToCartMulti");
            }
            if ((i11 & 4) != 0) {
                z11 = true;
            }
            return cartService.addToCartMulti(str, str2, z11, orderEntries, continuation);
        }

        public static /* synthetic */ Object adjustByIdentifier$default(CartService cartService, String str, String str2, FieldsRequested fieldsRequested, String str3, String str4, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustByIdentifier");
            }
            if ((i11 & 8) != 0) {
                str3 = null;
            }
            if ((i11 & 16) != 0) {
                str4 = null;
            }
            return cartService.adjustByIdentifier(str, str2, fieldsRequested, str3, str4, continuation);
        }

        public static /* synthetic */ Object adjustCart$default(CartService cartService, String str, String str2, FieldsRequested fieldsRequested, String str3, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: adjustCart");
            }
            if ((i11 & 8) != 0) {
                str3 = null;
            }
            return cartService.adjustCart(str, str2, fieldsRequested, str3, continuation);
        }

        public static /* synthetic */ Object createCart$default(CartService cartService, String str, String str2, String str3, FieldsRequested fieldsRequested, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCart");
            }
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            if ((i11 & 4) != 0) {
                str3 = null;
            }
            return cartService.createCart(str, str2, str3, fieldsRequested, (Continuation<? super y<Cart>>) continuation);
        }

        public static /* synthetic */ Object deleteCart$default(CartService cartService, String str, String str2, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: deleteCart");
            }
            if ((i11 & 1) != 0) {
                str = null;
            }
            return cartService.deleteCart(str, str2, continuation);
        }

        public static /* synthetic */ Object getDeliveryModes$default(CartService cartService, String str, String str2, FieldsRequested fieldsRequested, String str3, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeliveryModes");
            }
            if ((i11 & 8) != 0) {
                str3 = null;
            }
            return cartService.getDeliveryModes(str, str2, fieldsRequested, str3, (Continuation<? super y<DeliveryModeList>>) continuation);
        }

        public static /* synthetic */ Object payWithPoints$default(CartService cartService, String str, String str2, int i11, Double d11, Continuation continuation, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: payWithPoints");
            }
            if ((i12 & 8) != 0) {
                d11 = null;
            }
            return cartService.payWithPoints(str, str2, i11, d11, continuation);
        }

        public static /* synthetic */ Object searchStoresForPickup$default(CartService cartService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchStoresForPickup");
            }
            if ((i11 & 16) != 0) {
                str5 = null;
            }
            return cartService.searchStoresForPickup(str, str2, str3, str4, str5, continuation);
        }

        public static /* synthetic */ Object setDeliveryAddress$default(CartService cartService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDeliveryAddress");
            }
            if ((i11 & 8) != 0) {
                str4 = null;
            }
            if ((i11 & 16) != 0) {
                str5 = null;
            }
            return cartService.setDeliveryAddress(str, str2, str3, str4, str5, continuation);
        }

        public static /* synthetic */ Object setDeliveryMode$default(CartService cartService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation continuation, int i11, Object obj) {
            if (obj == null) {
                return cartService.setDeliveryMode(str, str2, str3, str4, str5, str6, str7, (i11 & 128) != 0 ? null : str8, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDeliveryMode");
        }

        public static /* synthetic */ Object createCart$default(CartService cartService, String str, String str2, String str3, String str4, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCart");
            }
            if ((i11 & 2) != 0) {
                str2 = null;
            }
            if ((i11 & 4) != 0) {
                str3 = null;
            }
            return cartService.createCart(str, str2, str3, str4, (Continuation<? super y<Cart>>) continuation);
        }

        public static /* synthetic */ Object getDeliveryModes$default(CartService cartService, String str, String str2, String str3, String str4, Continuation continuation, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDeliveryModes");
            }
            if ((i11 & 8) != 0) {
                str4 = null;
            }
            return cartService.getDeliveryModes(str, str2, str3, str4, (Continuation<? super y<DeliveryModeList>>) continuation);
        }
    }

    @o("users/{userId}/carts/{cartId}/egiftcards")
    Object addEGiftCard(@s("userId") String str, @s("cartId") String str2, @a Map<String, Object> map, Continuation<? super y<AddEGiftCardResponse>> continuation);

    @o("users/{userId}/carts/{cartId}/giftcards")
    Object addGiftCard(@s("userId") String str, @s("cartId") String str2, @a PayWithGiftCardRequest payWithGiftCardRequest, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<GiftCardTransaction>> continuation);

    @o("users/{userId}/carts/{cartId}/giftcards")
    Object addGiftCard(@s("userId") String str, @s("cartId") String str2, @a Map<String, String> map, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<GiftCardTransaction>> continuation);

    @o("users/{userId}/carts/{cartId}/entries")
    Object addToCart(@s("userId") String str, @s("cartId") String str2, @a MarketplaceBuyBoxOffer marketplaceBuyBoxOffer, Continuation<? super y<CartModification>> continuation);

    @o("users/{userId}/carts/{cartId}/entries")
    Object addToCart(@s("userId") String str, @s("cartId") String str2, @a OrderEntry orderEntry, Continuation<? super y<CartModification>> continuation);

    @o("users/{userId}/carts/{cartId}/entries/multiple")
    Object addToCartMulti(@s("userId") String str, @s("cartId") String str2, @t("strictStockCheck") boolean z11, @a OrderEntries orderEntries, Continuation<? super y<CartModifications>> continuation);

    @o("users/{userId}/carts/{cartId}/vouchers")
    Object addVoucher(@s("userId") String str, @s("cartId") String str2, @t("voucherId") String str3, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/adjust")
    Object adjustByIdentifier(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, @t("adjustmentType") String str3, @t("adjustmentGroup") String str4, Continuation<? super y<e0>> continuation);

    @o("users/{userId}/carts/{cartId}/adjust")
    Object adjustCart(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, @t("adjustmentType") String str3, Continuation<? super y<e0>> continuation);

    @n("users/{userId}/carts/{cartId}/promotions/{promoNumber}/approve")
    Object approvePromotion(@s("cartId") String str, @s("userId") String str2, @s("promoNumber") String str3, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/carts/{cartId}/promotions/{promoNumber}/approve")
    Object approvePromotionQuantity(@s("cartId") String str, @s("userId") String str2, @s("promoNumber") String str3, @t("quantity") int i11, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/giftoptions/step/{formStepId}/entry/{entryNumber}")
    Object attachGiftOptionEntry(@a ConfigurationInfos configurationInfos, @s("userId") String str, @s("cartId") String str2, @s("formStepId") String str3, @s("entryNumber") int i11, Continuation<? super y<CartModification>> continuation);

    @o("users/{userId}/carts/{cartId}/giftoptions/step/{formStepId}")
    Object attachGiftOptionOrder(@a ConfigurationInfos configurationInfos, @s("userId") String str, @s("cartId") String str2, @s("formStepId") String str3, Continuation<? super y<CartModification>> continuation);

    @f("deliverymodes/{delivery_mode}/checkpostalcode/{postal_code}")
    Object checkPostalCode(@s("delivery_mode") String str, @s("postal_code") String str2, Continuation<? super y<CheckPostalCodeResponse>> continuation);

    @b("users/{userId}/carts/{cartId}/cleanupMarketplaceDeliveryInfo")
    Object cleanupMarketplaceDeliveryInfo(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/addresses/billing")
    Object createBillingAddress(@s("userId") String str, @s("cartId") String str2, @a Address address, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Address>> continuation);

    @o("users/{userId}/carts/{cartId}/addresses/billing")
    Object createBillingAddress(@s("userId") String str, @s("cartId") String str2, @a Map<String, Object> map, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Address>> continuation);

    @o("users/{userId}/carts")
    Object createCart(@s("userId") String str, @t("oldCartId") String str2, @t("toMergeCartGuid") String str3, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Cart>> continuation);

    @o("users/{userId}/carts")
    Object createCart(@s("userId") String str, @t("oldCartId") String str2, @t("toMergeCartGuid") String str3, @t("fields") String str4, Continuation<? super y<Cart>> continuation);

    @o("users/{userId}/carts/{cartId}/addresses/delivery")
    Object createDeliveryAddress(@s("userId") String str, @s("cartId") String str2, @a Address address, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Address>> continuation);

    @o("users/{userId}/carts/{cartId}/addresses/delivery")
    Object createDeliveryAddress(@s("userId") String str, @s("cartId") String str2, @a Map<String, Object> map, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Address>> continuation);

    @o("users/{userId}/carts/{cartId}/paymentdetails")
    Object createPaymentDetails(@s("userId") String str, @s("cartId") String str2, @a PaymentDetails paymentDetails, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/carts/{cartId}/promotions/{promoNumber}/decline")
    Object declinePromotion(@s("cartId") String str, @s("userId") String str2, @s("promoNumber") String str3, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/addresses/billing")
    Object deleteBillingAddress(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}")
    Object deleteCart(@s("cartId") String str, @s("userId") String str2, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/addresses/delivery")
    Object deleteDeliveryAddress(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/deliverymode")
    Object deleteDeliveryMode(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/entries")
    Object deleteEntriesByProductCode(@s("userId") String str, @s("cartId") String str2, @t("productCodes") List<String> list, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/entries/{entryId}")
    Object deleteEntry(@s("userId") String str, @s("cartId") String str2, @s("entryId") Integer num, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/paywithpoints")
    Object deletePayWithPoints(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/paymentmode")
    Object deletePaymentMode(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/vouchers/{voucherId}")
    Object deleteVoucher(@s("userId") String str, @s("cartId") String str2, @s("voucherId") String str3, Continuation<? super y<j0>> continuation);

    @f("users/{userId}/carts/{cartId}")
    Object getCart(@s("userId") String str, @s("cartId") String str2, @t("stocks") Boolean bool, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Cart>> continuation);

    @f("users/{userId}/carts/{cartId}")
    Object getCart(@s("userId") String str, @s("cartId") String str2, @t("stocks") Boolean bool, @t("updateMiraklOffers") Boolean bool2, @t("fields") String str3, Continuation<? super y<Cart>> continuation);

    @f("users/{userId}/carts/{cartId}/pickup/locations")
    Object getClickAndCollectPickupStores(@s("userId") String str, @s("cartId") String str2, @t("countryIso") String str3, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("latitude") Double d11, @t("longitude") Double d12, @t("query") String str4, @t("sort") String str5, @t("filter") String str6, @t("pickupAvailable") Boolean bool, @t("deliveryModeId") String str7, @t("deliveryModeType") String str8, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<StoreStockFinderCart>> continuation);

    @f("users/{userId}/carts/{cartId}/deliverymode")
    Object getDeliveryMode(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<DeliveryMode>> continuation);

    @f("users/{userId}/carts/{cartId}/deliverymodes")
    Object getDeliveryModes(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, @t("country") String str3, Continuation<? super y<DeliveryModeList>> continuation);

    @f("users/{userId}/carts/{cartId}/deliverymodes")
    Object getDeliveryModes(@s("userId") String str, @s("cartId") String str2, @t("fields") String str3, @t("country") String str4, Continuation<? super y<DeliveryModeList>> continuation);

    @f("deliverymodes/{deliveryMode}/estimation/checkout")
    Object getEstimatedDelivery(@s("deliveryMode") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<DeliveryDateEstimation>> continuation);

    @f("deliverymodes/{deliveryMode}/estimation/checkout/postoffice")
    Object getEstimatedDeliveryPostOffice(@s("deliveryMode") String str, @t("postalCode") String str2, @t("streetNumber") String str3, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<DeliveryDateEstimation>> continuation);

    @f("deliverymodes/{deliveryMode}/estimation/checkout/store")
    Object getEstimatedDeliveryStore(@s("deliveryMode") String str, @t("latitude") Double d11, @t("longitude") Double d12, @t("showTime") Boolean bool, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<DeliveryDateEstimation>> continuation);

    @f("users/{userId}/carts/{cartId}/getMarketplaceDeliveryModes")
    Object getMarketplaceDeliveryModels(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Cart>> continuation);

    @f("users/{userId}/carts/mostRecentCart")
    Object getMostRecentCart(@s("userId") String str, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Cart>> continuation);

    @f("users/{userId}/carts/{cartId}/getOffersValidationMessages")
    Object getOffersValidationMessageMarketplace(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<HashMap<String, List<MarketplaceAdjustmentResponse>>>> continuation);

    @f("users/{userId}/carts/{cartId}/overlimitedBrands")
    Object getOverlimitedBrands(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<List<OverlimitedBrand>>> continuation);

    @f("users/{userId}/carts/{cartId}/paymentmodes/paywithpoints")
    Object getPayWithPoints(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<PayWithPointsPaymentMode>> continuation);

    @o("users/{userId}/carts/{cartId}/sop/form")
    Object getPaymentForm(@s("userId") String str, @s("cartId") String str2, @a PaymentTokenRequest paymentTokenRequest, Continuation<? super y<e0>> continuation);

    @f("users/{userId}/carts/{cartId}/paymentmodes")
    Object getPaymentModes(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<PaymentModeList>> continuation);

    @f("users/{userId}/carts/{cartId}/paymentSubscriptions")
    Object getPaymentSubscriptions(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<PaymentsDetailsResponse>> continuation);

    @f("users/{userId}/carts/{cartId}/suggestedstores")
    Object getPickupStores(@s("userId") String str, @s("cartId") String str2, @t("countryIso") String str3, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("latitude") Double d11, @t("longitude") Double d12, @t("query") String str4, @t("sort") String str5, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<StoreStock>> continuation);

    @f("users/{userId}/carts/{cartId}/stores")
    Object getRtsPickupStores(@s("userId") String str, @s("cartId") String str2, @t("countryIso") String str3, @t("currentPage") Integer num, @t("pageSize") Integer num2, @t("latitude") Double d11, @t("longitude") Double d12, @t("query") String str4, @t("sort") String str5, @t("pickupAvailable") Boolean bool, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<StoreStockFinderCart>> continuation);

    @f("users/{userId}/carts/{cartId}/vouchers")
    Object getVouchers(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<VoucherList>> continuation);

    @o("users/{userId}/carts/{cartId}/orderConfirmation/{orderId}")
    Object orderConfirmation(@s("userId") String str, @s("cartId") String str2, @s("orderId") String str3, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/paywithpoints")
    Object payWithPoints(@s("userId") String str, @s("cartId") String str2, @t("points") int i11, @t("amount") Double d11, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/orders")
    Object placeOrder(@s("userId") String str, @t("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Order>> continuation);

    @b("users/{userId}/carts/{cartId}/giftcards/{cardNumber}")
    Object removeGiftCard(@s("userId") String str, @s("cartId") String str2, @s("cardNumber") String str3, Continuation<? super y<j0>> continuation);

    @b("users/{userId}/carts/{cartId}/giftcards")
    Object removeGiftCard(@s("userId") String str, @s("cartId") String str2, Continuation<? super y<j0>> continuation);

    @h(hasBody = true, method = "DELETE", path = "users/{userId}/carts/{cartId}/giftcards")
    Object removeGiftCardBody(@s("userId") String str, @s("cartId") String str2, @a String str3, Continuation<? super y<j0>> continuation);

    @f("users/{userId}/carts/{cartId}/deliveryModes/pickup/deliverypromises/{searchOption}")
    Object searchStoresForPickup(@s("cartId") String str, @s("userId") String str2, @s("searchOption") String str3, @t("lang") String str4, @t("query") String str5, Continuation<? super y<List<PickupStoreResponse>>> continuation);

    @p("users/{userId}/carts/{cartId}/addresses/billing/{addressId}")
    Object setBillingAddress(@s("userId") String str, @s("cartId") String str2, @s("addressId") String str3, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/addresses/delivery")
    Object setDeliveryAddress(@s("userId") String str, @s("cartId") String str2, @t(encoded = true, value = "addressId") String str3, @t("country") String str4, @t("curr") String str5, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/deliverymode")
    Object setDeliveryMode(@s("userId") String str, @s("cartId") String str2, @t("deliveryModeId") String str3, @a AdditionalDeliveryInfo additionalDeliveryInfo, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/deliverymode")
    Object setDeliveryMode(@s("userId") String str, @s("cartId") String str2, @t("deliveryModeId") String str3, @a DeliveryModeSlotRequest deliveryModeSlotRequest, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/deliverymode")
    Object setDeliveryMode(@s("userId") String str, @s("cartId") String str2, @t("deliveryModeId") String str3, @t("deliverySlot") String str4, @t(encoded = true, value = "storeId") String str5, @t("country") String str6, @t("curr") String str7, @t("lang") String str8, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/deliverymode")
    Object setDeliveryMode(@s("userId") String str, @s("cartId") String str2, @t("deliveryModeId") String str3, @t(encoded = true, value = "storeId") String str4, @a Map<String, Object> map, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/addresses/delivery")
    Object setDeliveryPostOfficeAddress(@s("userId") String str, @s("cartId") String str2, @a Address address, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/deliveryModes/{deliveryMode}/deliverypromise")
    Object setDeliveryPromiseForDeliveryMode(@s("cartId") String str, @s("userId") String str2, @s("deliveryMode") String str3, @t("storeId") String str4, @a JsonObject jsonObject, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/guest")
    Object setGuestCustomer(@s("userId") String str, @s("cartId") String str2, @a GuestUser guestUser, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/addresses/marketplaceDelivery")
    Object setMarketplaceAddressDelivery(@s("userId") String str, @s("cartId") String str2, @a Address address, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/addresses/marketplaceDelivery")
    Object setMarketplaceAddressDelivery(@s("userId") String str, @s("cartId") String str2, @a Map<String, Object> map, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/marketplacedeliverymodes")
    Object setMarketplaceSelectedDeliveryModes(@s("userId") String str, @s("cartId") String str2, @t("fields") FieldsRequested fieldsRequested, @t("selectedShippingOptionCode") String str3, @t("leadTimeToShip") int i11, @t("shopId") String str4, Continuation<? super y<Cart>> continuation);

    @p("users/{userId}/carts/{cartId}/paymentdetails")
    Object setPaymentDetails(@s("userId") String str, @s("cartId") String str2, @t("paymentDetailsId") String str3, Continuation<? super y<j0>> continuation);

    @p("users/{userId}/carts/{cartId}/paymentmode")
    Object setPaymentMode(@s("userId") String str, @s("cartId") String str2, @t("paymentModeId") String str3, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/payment/{paymentMode}/session")
    Object setPaymentSession(@s("cartId") String str, @s("paymentMode") String str2, @s("userId") String str3, Continuation<? super y<KlarnaPaymentSession>> continuation);

    @p("users/{userId}/carts/{cartId}/deliverystore/{storeName}")
    Object setStoreForPickup(@s("cartId") String str, @s("userId") String str2, @s("storeName") String str3, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/carts/{cartId}/addresses/billing")
    Object updateBillingAddress(@s("userId") String str, @s("cartId") String str2, @a Map<String, Object> map, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/carts/{cartId}/addresses/delivery")
    Object updateDeliveryContactDetails(@s("userId") String str, @s("cartId") String str2, @a Map<String, Object> map, @t("fields") FieldsRequested fieldsRequested, Continuation<? super y<Address>> continuation);

    @n("users/{userId}/carts/{cartId}/entries/{entryId}")
    Object updateEntry(@s("userId") String str, @s("cartId") String str2, @s("entryId") Integer num, @a OrderEntry orderEntry, Continuation<? super y<CartModification>> continuation);

    @n("users/{userId}/carts/{cartId}/giftcards/{cardNumber}")
    Object updateGiftCard(@s("userId") String str, @s("cartId") String str2, @s("cardNumber") String str3, @a GiftCardTransaction giftCardTransaction, Continuation<? super y<j0>> continuation);

    @n("users/{userId}/carts/{cartId}/entries")
    Object updateMultipleEntries(@s("userId") String str, @s("cartId") String str2, @a MultipleUpdateCartRequest multipleUpdateCartRequest, Continuation<? super y<CartModification>> continuation);

    @o("users/{userId}/carts/{cartId}/questionnaire")
    @l
    Object updatePmedQuestionnaire(@s("userId") String str, @s("cartId") String str2, @t("stepId") String str3, @r Map<String, c0> map, Continuation<? super y<j0>> continuation);

    @o("users/{userId}/carts/{cartId}/deliveryModes/{deliveryCode}/deliverypromises/validate")
    Object validateDeliveryPromises(@s("userId") String str, @s("cartId") String str2, @s("deliveryCode") String str3, Continuation<? super y<j0>> continuation);
}
