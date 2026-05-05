package sb0;

import com.adyen.threeds2.R;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.cart.Cart;
import com.ovolab.asw.consumer2.network.model.store.StoreMasterData;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import fa0.UIError;
import ib0.KVOnlineOrderEntryUiModel;
import ib0.MarketplaceSellerInfoUiModel;
import java.util.Iterator;
import java.util.List;
import kc0.FieldError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import yd0.PickupStoreResponseUiModel;
import yd0.StoreStockUiModel;

/* JADX INFO: renamed from: sb0.s5, reason: from toString */
/* JADX INFO: compiled from: CheckoutViewModel.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\bT\b\u0087\b\u0018\u00002\u00020\u0001BÏ\u0003\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0010\u0012\b\b\u0002\u0010$\u001a\u00020\u0002\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010.\u001a\u00020-\u0012\b\b\u0002\u0010/\u001a\u00020\u0002\u0012\b\b\u0002\u00100\u001a\u00020\u0002\u0012\b\b\u0002\u00101\u001a\u00020\u0002\u0012\b\b\u0002\u00102\u001a\u00020\u0002\u0012\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0010\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u000105\u0012\n\b\u0002\u00108\u001a\u0004\u0018\u000107\u0012\b\b\u0002\u00109\u001a\u00020\u0002\u0012\b\b\u0002\u0010:\u001a\u00020\u0002\u0012\b\b\u0002\u0010;\u001a\u00020\u0002\u0012\b\b\u0002\u0010<\u001a\u00020\u0002\u0012\b\b\u0002\u0010=\u001a\u00020\u0002\u0012\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJØ\u0003\u0010B\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00102\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 2\u000e\b\u0002\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\b\b\u0002\u0010$\u001a\u00020\u00022\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010(2\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u00022\b\b\u0002\u00100\u001a\u00020\u00022\b\b\u0002\u00101\u001a\u00020\u00022\b\b\u0002\u00102\u001a\u00020\u00022\u0010\b\u0002\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00102\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\n\b\u0002\u00108\u001a\u0004\u0018\u0001072\b\b\u0002\u00109\u001a\u00020\u00022\b\b\u0002\u0010:\u001a\u00020\u00022\b\b\u0002\u0010;\u001a\u00020\u00022\b\b\u0002\u0010<\u001a\u00020\u00022\b\b\u0002\u0010=\u001a\u00020\u00022\n\b\u0002\u0010?\u001a\u0004\u0018\u00010>HÆ\u0001¢\u0006\u0004\bB\u0010CJ\u0010\u0010D\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010G\u001a\u00020FHÖ\u0001¢\u0006\u0004\bG\u0010HJ\u001a\u0010J\u001a\u00020\u00022\b\u0010I\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bJ\u0010KR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010L\u001a\u0004\bM\u0010NR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010VR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bU\u0010L\u001a\u0004\b[\u0010NR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010L\u001a\u0004\bS\u0010NR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b]\u0010L\u001a\u0004\b^\u0010NR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b_\u0010L\u001a\u0004\b`\u0010NR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bg\u0010i\u001a\u0004\bj\u0010kR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\bl\u0010f\u001a\u0004\b\\\u0010hR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bY\u0010m\u001a\u0004\bn\u0010oR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bQ\u0010t\u001a\u0004\bu\u0010vR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\b]\u0010ER\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\by\u0010x\u001a\u0004\bz\u0010ER\u0019\u0010!\u001a\u0004\u0018\u00010 8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\be\u0010}R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00108\u0006¢\u0006\f\n\u0004\b~\u0010f\u001a\u0004\b\u007f\u0010hR\u0019\u0010$\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010L\u001a\u0005\b\u0081\u0001\u0010NR\u001b\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u000e\n\u0005\b^\u0010\u0082\u0001\u001a\u0005\b_\u0010\u0083\u0001R\u001d\u0010'\u001a\u0004\u0018\u00010%8\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0082\u0001\u001a\u0006\b\u0085\u0001\u0010\u0083\u0001R\u001d\u0010)\u001a\u0004\u0018\u00010(8\u0006¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\u000f\n\u0005\bn\u0010\u0089\u0001\u001a\u0006\b\u0084\u0001\u0010\u008a\u0001R\u001a\u0010,\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\r\n\u0004\bc\u0010x\u001a\u0005\b\u008b\u0001\u0010ER\u0019\u0010.\u001a\u00020-8\u0006¢\u0006\u000e\n\u0004\br\u0010\u007f\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0017\u0010/\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b[\u0010L\u001a\u0004\bW\u0010NR\u0018\u00100\u001a\u00020\u00028\u0006¢\u0006\r\n\u0005\b\u0087\u0001\u0010L\u001a\u0004\b~\u0010NR\u0018\u00101\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\bj\u0010L\u001a\u0005\b\u0080\u0001\u0010NR\u0019\u00102\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008e\u0001\u0010L\u001a\u0005\b\u008f\u0001\u0010NR \u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u00108\u0006¢\u0006\r\n\u0005\b\u0081\u0001\u0010f\u001a\u0004\bp\u0010hR\u001c\u00106\u001a\u0004\u0018\u0001058\u0006¢\u0006\u000f\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0005\bw\u0010\u0092\u0001R\u001c\u00108\u001a\u0004\u0018\u0001078\u0006¢\u0006\u000f\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0005\bl\u0010\u0095\u0001R\u0019\u00109\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010L\u001a\u0005\b\u0090\u0001\u0010NR\u0017\u0010:\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bu\u0010L\u001a\u0004\b{\u0010NR\u0017\u0010;\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u007f\u0010L\u001a\u0004\by\u0010NR\u0019\u0010<\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010L\u001a\u0005\b\u0093\u0001\u0010NR\u0018\u0010=\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\bz\u0010L\u001a\u0005\b\u0096\u0001\u0010NR\u001c\u0010?\u001a\u0004\u0018\u00010>8\u0006¢\u0006\u000f\n\u0005\b`\u0010\u0097\u0001\u001a\u0006\b\u008e\u0001\u0010\u0098\u0001R\u0014\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u001d8F¢\u0006\u0006\u001a\u0004\ba\u0010E¨\u0006\u009a\u0001"}, d2 = {"Lsb0/s5;", "", "", "isLoading", "Lfa0/d;", "error", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "cart", "Lsb0/z;", "destination", "profileCompleted", "addressUpdated", "hasOnlyMarketplaceOrDigitalProducts", "isHomeDeliveryOnly", "Lib0/j;", "pickupOrder", "", "Lsb0/o6;", "deliveryOrderGroups", "Lsb0/h5;", "selectedType", "Lyd0/v;", "closestStores", "Lsb0/w7;", "pickupDeliveryPromiseState", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "pickupStoreData", "Lyd0/p2;", "storeDetail", "", "currentAddress", "userPositionAddress", "Lsb0/x;", "deliveryModes", "Lsb0/x7;", "storeServices", "showEmptyPage", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "deliveryAddress", "marketplaceDeliveryAddress", "Lsb0/z6;", "selectedSlot", "Lsb0/b7;", "homeDeliverySlotsState", "userEmail", "", "timestamp", "anyMissingPromotion", "goToMissingPromotionPage", "goToPayment", "isProceedButtonEnabled", "Lkc0/b;", "editFormError", "Lyd0/x;", "filterType", "Lsb0/q6;", "deliveryPromiseProducts", "showMissingProducts", "goToMissingProductsPage", "goBackToCheckout", "showStoreSelectPopup", "showWrongAddressPopup", "Lib0/l;", "shopDetail", "<init>", "(ZLfa0/d;Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Lsb0/z;ZZZZLib0/j;Ljava/util/List;Lsb0/h5;Ljava/util/List;Lsb0/w7;Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;Lyd0/p2;Ljava/lang/String;Ljava/lang/String;Lsb0/x;Ljava/util/List;ZLcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lsb0/z6;Lsb0/b7;Ljava/lang/String;JZZZZLjava/util/List;Lyd0/x;Lsb0/q6;ZZZZZLib0/l;)V", "a", "(ZLfa0/d;Lcom/ovolab/asw/consumer2/network/model/cart/Cart;Lsb0/z;ZZZZLib0/j;Ljava/util/List;Lsb0/h5;Ljava/util/List;Lsb0/w7;Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;Lyd0/p2;Ljava/lang/String;Ljava/lang/String;Lsb0/x;Ljava/util/List;ZLcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lsb0/z6;Lsb0/b7;Ljava/lang/String;JZZZZLjava/util/List;Lyd0/x;Lsb0/q6;ZZZZZLib0/l;)Lsb0/s5;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "N", "()Z", "b", "Lfa0/d;", "o", "()Lfa0/d;", "c", "Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "e", "()Lcom/ovolab/asw/consumer2/network/model/cart/Cart;", "d", "Lsb0/z;", "m", "()Lsb0/z;", "A", "f", "g", "u", "h", "M", "i", "Lib0/j;", "y", "()Lib0/j;", "j", "Ljava/util/List;", "k", "()Ljava/util/List;", "Lsb0/h5;", "C", "()Lsb0/h5;", "l", "Lsb0/w7;", "x", "()Lsb0/w7;", "n", "Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "z", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreMasterData;", "Lyd0/p2;", "I", "()Lyd0/p2;", "p", "Ljava/lang/String;", "q", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "r", "Lsb0/x;", "()Lsb0/x;", "s", "J", "t", "E", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "v", "w", "Lsb0/z6;", "B", "()Lsb0/z6;", "Lsb0/b7;", "()Lsb0/b7;", "K", "getTimestamp", "()J", m20.a.f49006c, "O", "F", "Lyd0/x;", "()Lyd0/x;", "G", "Lsb0/q6;", "()Lsb0/q6;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lib0/l;", "()Lib0/l;", "deliveryModeCode", "app_kvnProdRelease"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class CheckoutUiState {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata and from toString */
    private final boolean anyMissingPromotion;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata and from toString */
    private final boolean goToMissingPromotionPage;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata and from toString */
    private final boolean goToPayment;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata and from toString */
    private final boolean isProceedButtonEnabled;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata and from toString */
    private final List<FieldError> editFormError;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata and from toString */
    private final yd0.x filterType;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata and from toString */
    private final DeliveryPromiseProducts deliveryPromiseProducts;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata and from toString */
    private final boolean showMissingProducts;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata and from toString */
    private final boolean goToMissingProductsPage;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata and from toString */
    private final boolean goBackToCheckout;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata and from toString */
    private final boolean showStoreSelectPopup;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata and from toString */
    private final boolean showWrongAddressPopup;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata and from toString */
    private final MarketplaceSellerInfoUiModel shopDetail;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isLoading;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final UIError error;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Cart cart;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final z destination;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean profileCompleted;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean addressUpdated;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasOnlyMarketplaceOrDigitalProducts;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean isHomeDeliveryOnly;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    private final KVOnlineOrderEntryUiModel pickupOrder;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<DeliveryOrderEntryGroupUiModel> deliveryOrderGroups;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    private final h5 selectedType;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<PickupStoreResponseUiModel> closestStores;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata and from toString */
    private final w7 pickupDeliveryPromiseState;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata and from toString */
    private final StoreMasterData pickupStoreData;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata and from toString */
    private final StoreStockUiModel storeDetail;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata and from toString */
    private final String currentAddress;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata and from toString */
    private final String userPositionAddress;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata and from toString */
    private final CheckoutDeliveryModesUiModel deliveryModes;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<x7> storeServices;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean showEmptyPage;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata and from toString */
    private final Address deliveryAddress;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata and from toString */
    private final Address marketplaceDeliveryAddress;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata and from toString */
    private final DeliverySlotUiModel selectedSlot;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata and from toString */
    private final b7 homeDeliverySlotsState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata and from toString */
    private final String userEmail;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata and from toString */
    private final long timestamp;

    public CheckoutUiState() {
        this(false, null, null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, 0L, false, false, false, false, null, null, null, false, false, false, false, false, null, -1, 127, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CheckoutUiState b(CheckoutUiState checkoutUiState, boolean z11, UIError uIError, Cart cart, z zVar, boolean z12, boolean z13, boolean z14, boolean z15, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, List list, h5 h5Var, List list2, w7 w7Var, StoreMasterData storeMasterData, StoreStockUiModel storeStockUiModel, String str, String str2, CheckoutDeliveryModesUiModel checkoutDeliveryModesUiModel, List list3, boolean z16, Address address, Address address2, DeliverySlotUiModel deliverySlotUiModel, b7 b7Var, String str3, long j11, boolean z17, boolean z18, boolean z19, boolean z21, List list4, yd0.x xVar, DeliveryPromiseProducts deliveryPromiseProducts, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, int i11, int i12, Object obj) {
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel2;
        boolean z27;
        b7 b7Var2;
        String str4;
        long j12;
        boolean z28;
        boolean z29;
        boolean z31;
        List list5;
        yd0.x xVar2;
        DeliveryPromiseProducts deliveryPromiseProducts2;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        boolean z36;
        KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel2;
        h5 h5Var2;
        List list6;
        w7 w7Var2;
        StoreMasterData storeMasterData2;
        String str5;
        String str6;
        CheckoutDeliveryModesUiModel checkoutDeliveryModesUiModel2;
        List list7;
        boolean z37;
        Address address3;
        Address address4;
        DeliverySlotUiModel deliverySlotUiModel2;
        StoreStockUiModel storeStockUiModel2;
        UIError uIError2;
        Cart cart2;
        z zVar2;
        boolean z38;
        boolean z39;
        boolean z41;
        boolean z42;
        boolean z43 = (i11 & 1) != 0 ? checkoutUiState.isLoading : z11;
        UIError uIError3 = (i11 & 2) != 0 ? checkoutUiState.error : uIError;
        Cart cart3 = (i11 & 4) != 0 ? checkoutUiState.cart : cart;
        z zVar3 = (i11 & 8) != 0 ? checkoutUiState.destination : zVar;
        boolean z44 = (i11 & 16) != 0 ? checkoutUiState.profileCompleted : z12;
        boolean z45 = (i11 & 32) != 0 ? checkoutUiState.addressUpdated : z13;
        boolean z46 = (i11 & 64) != 0 ? checkoutUiState.hasOnlyMarketplaceOrDigitalProducts : z14;
        boolean z47 = (i11 & 128) != 0 ? checkoutUiState.isHomeDeliveryOnly : z15;
        KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel3 = (i11 & 256) != 0 ? checkoutUiState.pickupOrder : kVOnlineOrderEntryUiModel;
        List list8 = (i11 & 512) != 0 ? checkoutUiState.deliveryOrderGroups : list;
        h5 h5Var3 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? checkoutUiState.selectedType : h5Var;
        List list9 = (i11 & 2048) != 0 ? checkoutUiState.closestStores : list2;
        w7 w7Var3 = (i11 & 4096) != 0 ? checkoutUiState.pickupDeliveryPromiseState : w7Var;
        StoreMasterData storeMasterData3 = (i11 & 8192) != 0 ? checkoutUiState.pickupStoreData : storeMasterData;
        boolean z48 = z43;
        StoreStockUiModel storeStockUiModel3 = (i11 & 16384) != 0 ? checkoutUiState.storeDetail : storeStockUiModel;
        String str7 = (i11 & 32768) != 0 ? checkoutUiState.currentAddress : str;
        String str8 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? checkoutUiState.userPositionAddress : str2;
        CheckoutDeliveryModesUiModel checkoutDeliveryModesUiModel3 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? checkoutUiState.deliveryModes : checkoutDeliveryModesUiModel;
        List list10 = (i11 & 262144) != 0 ? checkoutUiState.storeServices : list3;
        boolean z49 = (i11 & 524288) != 0 ? checkoutUiState.showEmptyPage : z16;
        Address address5 = (i11 & 1048576) != 0 ? checkoutUiState.deliveryAddress : address;
        Address address6 = (i11 & 2097152) != 0 ? checkoutUiState.marketplaceDeliveryAddress : address2;
        DeliverySlotUiModel deliverySlotUiModel3 = (i11 & 4194304) != 0 ? checkoutUiState.selectedSlot : deliverySlotUiModel;
        b7 b7Var3 = (i11 & 8388608) != 0 ? checkoutUiState.homeDeliverySlotsState : b7Var;
        String str9 = (i11 & 16777216) != 0 ? checkoutUiState.userEmail : str3;
        StoreStockUiModel storeStockUiModel4 = storeStockUiModel3;
        long j13 = (i11 & 33554432) != 0 ? checkoutUiState.timestamp : j11;
        boolean z51 = (i11 & 67108864) != 0 ? checkoutUiState.anyMissingPromotion : z17;
        boolean z52 = (i11 & 134217728) != 0 ? checkoutUiState.goToMissingPromotionPage : z18;
        boolean z53 = z51;
        boolean z54 = (i11 & 268435456) != 0 ? checkoutUiState.goToPayment : z19;
        boolean z55 = (i11 & 536870912) != 0 ? checkoutUiState.isProceedButtonEnabled : z21;
        List list11 = (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? checkoutUiState.editFormError : list4;
        yd0.x xVar3 = (i11 & Integer.MIN_VALUE) != 0 ? checkoutUiState.filterType : xVar;
        DeliveryPromiseProducts deliveryPromiseProducts3 = (i12 & 1) != 0 ? checkoutUiState.deliveryPromiseProducts : deliveryPromiseProducts;
        boolean z56 = (i12 & 2) != 0 ? checkoutUiState.showMissingProducts : z22;
        boolean z57 = (i12 & 4) != 0 ? checkoutUiState.goToMissingProductsPage : z23;
        boolean z58 = (i12 & 8) != 0 ? checkoutUiState.goBackToCheckout : z24;
        boolean z59 = (i12 & 16) != 0 ? checkoutUiState.showStoreSelectPopup : z25;
        boolean z61 = (i12 & 32) != 0 ? checkoutUiState.showWrongAddressPopup : z26;
        if ((i12 & 64) != 0) {
            z27 = z61;
            marketplaceSellerInfoUiModel2 = checkoutUiState.shopDetail;
            str4 = str9;
            j12 = j13;
            z28 = z53;
            z29 = z54;
            z31 = z55;
            list5 = list11;
            xVar2 = xVar3;
            deliveryPromiseProducts2 = deliveryPromiseProducts3;
            z32 = z56;
            z33 = z57;
            z34 = z58;
            z35 = z59;
            z36 = z52;
            h5Var2 = h5Var3;
            list6 = list9;
            w7Var2 = w7Var3;
            storeMasterData2 = storeMasterData3;
            str5 = str7;
            str6 = str8;
            checkoutDeliveryModesUiModel2 = checkoutDeliveryModesUiModel3;
            list7 = list10;
            z37 = z49;
            address3 = address5;
            address4 = address6;
            deliverySlotUiModel2 = deliverySlotUiModel3;
            b7Var2 = b7Var3;
            storeStockUiModel2 = storeStockUiModel4;
            uIError2 = uIError3;
            cart2 = cart3;
            zVar2 = zVar3;
            z38 = z44;
            z39 = z45;
            z41 = z46;
            z42 = z47;
            kVOnlineOrderEntryUiModel2 = kVOnlineOrderEntryUiModel3;
        } else {
            marketplaceSellerInfoUiModel2 = marketplaceSellerInfoUiModel;
            z27 = z61;
            b7Var2 = b7Var3;
            str4 = str9;
            j12 = j13;
            z28 = z53;
            z29 = z54;
            z31 = z55;
            list5 = list11;
            xVar2 = xVar3;
            deliveryPromiseProducts2 = deliveryPromiseProducts3;
            z32 = z56;
            z33 = z57;
            z34 = z58;
            z35 = z59;
            z36 = z52;
            kVOnlineOrderEntryUiModel2 = kVOnlineOrderEntryUiModel3;
            h5Var2 = h5Var3;
            list6 = list9;
            w7Var2 = w7Var3;
            storeMasterData2 = storeMasterData3;
            str5 = str7;
            str6 = str8;
            checkoutDeliveryModesUiModel2 = checkoutDeliveryModesUiModel3;
            list7 = list10;
            z37 = z49;
            address3 = address5;
            address4 = address6;
            deliverySlotUiModel2 = deliverySlotUiModel3;
            storeStockUiModel2 = storeStockUiModel4;
            uIError2 = uIError3;
            cart2 = cart3;
            zVar2 = zVar3;
            z38 = z44;
            z39 = z45;
            z41 = z46;
            z42 = z47;
        }
        return checkoutUiState.a(z48, uIError2, cart2, zVar2, z38, z39, z41, z42, kVOnlineOrderEntryUiModel2, list8, h5Var2, list6, w7Var2, storeMasterData2, storeStockUiModel2, str5, str6, checkoutDeliveryModesUiModel2, list7, z37, address3, address4, deliverySlotUiModel2, b7Var2, str4, j12, z28, z36, z29, z31, list5, xVar2, deliveryPromiseProducts2, z32, z33, z34, z35, z27, marketplaceSellerInfoUiModel2);
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final boolean getProfileCompleted() {
        return this.profileCompleted;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final DeliverySlotUiModel getSelectedSlot() {
        return this.selectedSlot;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final h5 getSelectedType() {
        return this.selectedType;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final MarketplaceSellerInfoUiModel getShopDetail() {
        return this.shopDetail;
    }

    /* JADX INFO: renamed from: E, reason: from getter */
    public final boolean getShowEmptyPage() {
        return this.showEmptyPage;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public final boolean getShowMissingProducts() {
        return this.showMissingProducts;
    }

    /* JADX INFO: renamed from: G, reason: from getter */
    public final boolean getShowStoreSelectPopup() {
        return this.showStoreSelectPopup;
    }

    /* JADX INFO: renamed from: H, reason: from getter */
    public final boolean getShowWrongAddressPopup() {
        return this.showWrongAddressPopup;
    }

    /* JADX INFO: renamed from: I, reason: from getter */
    public final StoreStockUiModel getStoreDetail() {
        return this.storeDetail;
    }

    public final List<x7> J() {
        return this.storeServices;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getUserPositionAddress() {
        return this.userPositionAddress;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final boolean getIsHomeDeliveryOnly() {
        return this.isHomeDeliveryOnly;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final boolean getIsProceedButtonEnabled() {
        return this.isProceedButtonEnabled;
    }

    public final CheckoutUiState a(boolean isLoading, UIError error, Cart cart, z destination, boolean profileCompleted, boolean addressUpdated, boolean hasOnlyMarketplaceOrDigitalProducts, boolean isHomeDeliveryOnly, KVOnlineOrderEntryUiModel pickupOrder, List<DeliveryOrderEntryGroupUiModel> deliveryOrderGroups, h5 selectedType, List<PickupStoreResponseUiModel> closestStores, w7 pickupDeliveryPromiseState, StoreMasterData pickupStoreData, StoreStockUiModel storeDetail, String currentAddress, String userPositionAddress, CheckoutDeliveryModesUiModel deliveryModes, List<? extends x7> storeServices, boolean showEmptyPage, Address deliveryAddress, Address marketplaceDeliveryAddress, DeliverySlotUiModel selectedSlot, b7 homeDeliverySlotsState, String userEmail, long timestamp, boolean anyMissingPromotion, boolean goToMissingPromotionPage, boolean goToPayment, boolean isProceedButtonEnabled, List<FieldError> editFormError, yd0.x filterType, DeliveryPromiseProducts deliveryPromiseProducts, boolean showMissingProducts, boolean goToMissingProductsPage, boolean goBackToCheckout, boolean showStoreSelectPopup, boolean showWrongAddressPopup, MarketplaceSellerInfoUiModel shopDetail) {
        kotlin.jvm.internal.s.i(selectedType, "selectedType");
        kotlin.jvm.internal.s.i(storeServices, "storeServices");
        return new CheckoutUiState(isLoading, error, cart, destination, profileCompleted, addressUpdated, hasOnlyMarketplaceOrDigitalProducts, isHomeDeliveryOnly, pickupOrder, deliveryOrderGroups, selectedType, closestStores, pickupDeliveryPromiseState, pickupStoreData, storeDetail, currentAddress, userPositionAddress, deliveryModes, storeServices, showEmptyPage, deliveryAddress, marketplaceDeliveryAddress, selectedSlot, homeDeliverySlotsState, userEmail, timestamp, anyMissingPromotion, goToMissingPromotionPage, goToPayment, isProceedButtonEnabled, editFormError, filterType, deliveryPromiseProducts, showMissingProducts, goToMissingProductsPage, goBackToCheckout, showStoreSelectPopup, showWrongAddressPopup, shopDetail);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getAddressUpdated() {
        return this.addressUpdated;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getAnyMissingPromotion() {
        return this.anyMissingPromotion;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Cart getCart() {
        return this.cart;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutUiState)) {
            return false;
        }
        CheckoutUiState checkoutUiState = (CheckoutUiState) other;
        return this.isLoading == checkoutUiState.isLoading && kotlin.jvm.internal.s.e(this.error, checkoutUiState.error) && kotlin.jvm.internal.s.e(this.cart, checkoutUiState.cart) && this.destination == checkoutUiState.destination && this.profileCompleted == checkoutUiState.profileCompleted && this.addressUpdated == checkoutUiState.addressUpdated && this.hasOnlyMarketplaceOrDigitalProducts == checkoutUiState.hasOnlyMarketplaceOrDigitalProducts && this.isHomeDeliveryOnly == checkoutUiState.isHomeDeliveryOnly && kotlin.jvm.internal.s.e(this.pickupOrder, checkoutUiState.pickupOrder) && kotlin.jvm.internal.s.e(this.deliveryOrderGroups, checkoutUiState.deliveryOrderGroups) && this.selectedType == checkoutUiState.selectedType && kotlin.jvm.internal.s.e(this.closestStores, checkoutUiState.closestStores) && kotlin.jvm.internal.s.e(this.pickupDeliveryPromiseState, checkoutUiState.pickupDeliveryPromiseState) && kotlin.jvm.internal.s.e(this.pickupStoreData, checkoutUiState.pickupStoreData) && kotlin.jvm.internal.s.e(this.storeDetail, checkoutUiState.storeDetail) && kotlin.jvm.internal.s.e(this.currentAddress, checkoutUiState.currentAddress) && kotlin.jvm.internal.s.e(this.userPositionAddress, checkoutUiState.userPositionAddress) && kotlin.jvm.internal.s.e(this.deliveryModes, checkoutUiState.deliveryModes) && kotlin.jvm.internal.s.e(this.storeServices, checkoutUiState.storeServices) && this.showEmptyPage == checkoutUiState.showEmptyPage && kotlin.jvm.internal.s.e(this.deliveryAddress, checkoutUiState.deliveryAddress) && kotlin.jvm.internal.s.e(this.marketplaceDeliveryAddress, checkoutUiState.marketplaceDeliveryAddress) && kotlin.jvm.internal.s.e(this.selectedSlot, checkoutUiState.selectedSlot) && kotlin.jvm.internal.s.e(this.homeDeliverySlotsState, checkoutUiState.homeDeliverySlotsState) && kotlin.jvm.internal.s.e(this.userEmail, checkoutUiState.userEmail) && this.timestamp == checkoutUiState.timestamp && this.anyMissingPromotion == checkoutUiState.anyMissingPromotion && this.goToMissingPromotionPage == checkoutUiState.goToMissingPromotionPage && this.goToPayment == checkoutUiState.goToPayment && this.isProceedButtonEnabled == checkoutUiState.isProceedButtonEnabled && kotlin.jvm.internal.s.e(this.editFormError, checkoutUiState.editFormError) && this.filterType == checkoutUiState.filterType && kotlin.jvm.internal.s.e(this.deliveryPromiseProducts, checkoutUiState.deliveryPromiseProducts) && this.showMissingProducts == checkoutUiState.showMissingProducts && this.goToMissingProductsPage == checkoutUiState.goToMissingProductsPage && this.goBackToCheckout == checkoutUiState.goBackToCheckout && this.showStoreSelectPopup == checkoutUiState.showStoreSelectPopup && this.showWrongAddressPopup == checkoutUiState.showWrongAddressPopup && kotlin.jvm.internal.s.e(this.shopDetail, checkoutUiState.shopDetail);
    }

    public final List<PickupStoreResponseUiModel> f() {
        return this.closestStores;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getCurrentAddress() {
        return this.currentAddress;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Address getDeliveryAddress() {
        return this.deliveryAddress;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isLoading) * 31;
        UIError uIError = this.error;
        int iHashCode2 = (iHashCode + (uIError == null ? 0 : uIError.hashCode())) * 31;
        Cart cart = this.cart;
        int iHashCode3 = (iHashCode2 + (cart == null ? 0 : cart.hashCode())) * 31;
        z zVar = this.destination;
        int iHashCode4 = (((((((((iHashCode3 + (zVar == null ? 0 : zVar.hashCode())) * 31) + Boolean.hashCode(this.profileCompleted)) * 31) + Boolean.hashCode(this.addressUpdated)) * 31) + Boolean.hashCode(this.hasOnlyMarketplaceOrDigitalProducts)) * 31) + Boolean.hashCode(this.isHomeDeliveryOnly)) * 31;
        KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel = this.pickupOrder;
        int iHashCode5 = (iHashCode4 + (kVOnlineOrderEntryUiModel == null ? 0 : kVOnlineOrderEntryUiModel.hashCode())) * 31;
        List<DeliveryOrderEntryGroupUiModel> list = this.deliveryOrderGroups;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.selectedType.hashCode()) * 31;
        List<PickupStoreResponseUiModel> list2 = this.closestStores;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        w7 w7Var = this.pickupDeliveryPromiseState;
        int iHashCode8 = (iHashCode7 + (w7Var == null ? 0 : w7Var.hashCode())) * 31;
        StoreMasterData storeMasterData = this.pickupStoreData;
        int iHashCode9 = (iHashCode8 + (storeMasterData == null ? 0 : storeMasterData.hashCode())) * 31;
        StoreStockUiModel storeStockUiModel = this.storeDetail;
        int iHashCode10 = (iHashCode9 + (storeStockUiModel == null ? 0 : storeStockUiModel.hashCode())) * 31;
        String str = this.currentAddress;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.userPositionAddress;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CheckoutDeliveryModesUiModel checkoutDeliveryModesUiModel = this.deliveryModes;
        int iHashCode13 = (((((iHashCode12 + (checkoutDeliveryModesUiModel == null ? 0 : checkoutDeliveryModesUiModel.hashCode())) * 31) + this.storeServices.hashCode()) * 31) + Boolean.hashCode(this.showEmptyPage)) * 31;
        Address address = this.deliveryAddress;
        int iHashCode14 = (iHashCode13 + (address == null ? 0 : address.hashCode())) * 31;
        Address address2 = this.marketplaceDeliveryAddress;
        int iHashCode15 = (iHashCode14 + (address2 == null ? 0 : address2.hashCode())) * 31;
        DeliverySlotUiModel deliverySlotUiModel = this.selectedSlot;
        int iHashCode16 = (iHashCode15 + (deliverySlotUiModel == null ? 0 : deliverySlotUiModel.hashCode())) * 31;
        b7 b7Var = this.homeDeliverySlotsState;
        int iHashCode17 = (iHashCode16 + (b7Var == null ? 0 : b7Var.hashCode())) * 31;
        String str3 = this.userEmail;
        int iHashCode18 = (((((((((((iHashCode17 + (str3 == null ? 0 : str3.hashCode())) * 31) + Long.hashCode(this.timestamp)) * 31) + Boolean.hashCode(this.anyMissingPromotion)) * 31) + Boolean.hashCode(this.goToMissingPromotionPage)) * 31) + Boolean.hashCode(this.goToPayment)) * 31) + Boolean.hashCode(this.isProceedButtonEnabled)) * 31;
        List<FieldError> list3 = this.editFormError;
        int iHashCode19 = (iHashCode18 + (list3 == null ? 0 : list3.hashCode())) * 31;
        yd0.x xVar = this.filterType;
        int iHashCode20 = (iHashCode19 + (xVar == null ? 0 : xVar.hashCode())) * 31;
        DeliveryPromiseProducts deliveryPromiseProducts = this.deliveryPromiseProducts;
        int iHashCode21 = (((((((((((iHashCode20 + (deliveryPromiseProducts == null ? 0 : deliveryPromiseProducts.hashCode())) * 31) + Boolean.hashCode(this.showMissingProducts)) * 31) + Boolean.hashCode(this.goToMissingProductsPage)) * 31) + Boolean.hashCode(this.goBackToCheckout)) * 31) + Boolean.hashCode(this.showStoreSelectPopup)) * 31) + Boolean.hashCode(this.showWrongAddressPopup)) * 31;
        MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel = this.shopDetail;
        return iHashCode21 + (marketplaceSellerInfoUiModel != null ? marketplaceSellerInfoUiModel.hashCode() : 0);
    }

    public final String i() {
        List<DeliveryModeUiModel> listA;
        Object next;
        CheckoutDeliveryModesUiModel checkoutDeliveryModesUiModel = this.deliveryModes;
        if (checkoutDeliveryModesUiModel != null && (listA = checkoutDeliveryModesUiModel.a()) != null) {
            Iterator<T> it = listA.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((DeliveryModeUiModel) next).getType() == this.selectedType) {
                    break;
                }
            }
            DeliveryModeUiModel deliveryModeUiModel = (DeliveryModeUiModel) next;
            if (deliveryModeUiModel != null) {
                return deliveryModeUiModel.getDeliveryModeCode();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final CheckoutDeliveryModesUiModel getDeliveryModes() {
        return this.deliveryModes;
    }

    public final List<DeliveryOrderEntryGroupUiModel> k() {
        return this.deliveryOrderGroups;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final DeliveryPromiseProducts getDeliveryPromiseProducts() {
        return this.deliveryPromiseProducts;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final z getDestination() {
        return this.destination;
    }

    public final List<FieldError> n() {
        return this.editFormError;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final UIError getError() {
        return this.error;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final yd0.x getFilterType() {
        return this.filterType;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getGoBackToCheckout() {
        return this.goBackToCheckout;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getGoToMissingProductsPage() {
        return this.goToMissingProductsPage;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getGoToMissingPromotionPage() {
        return this.goToMissingPromotionPage;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getGoToPayment() {
        return this.goToPayment;
    }

    public String toString() {
        return "CheckoutUiState(isLoading=" + this.isLoading + ", error=" + this.error + ", cart=" + this.cart + ", destination=" + this.destination + ", profileCompleted=" + this.profileCompleted + ", addressUpdated=" + this.addressUpdated + ", hasOnlyMarketplaceOrDigitalProducts=" + this.hasOnlyMarketplaceOrDigitalProducts + ", isHomeDeliveryOnly=" + this.isHomeDeliveryOnly + ", pickupOrder=" + this.pickupOrder + ", deliveryOrderGroups=" + this.deliveryOrderGroups + ", selectedType=" + this.selectedType + ", closestStores=" + this.closestStores + ", pickupDeliveryPromiseState=" + this.pickupDeliveryPromiseState + ", pickupStoreData=" + this.pickupStoreData + ", storeDetail=" + this.storeDetail + ", currentAddress=" + this.currentAddress + ", userPositionAddress=" + this.userPositionAddress + ", deliveryModes=" + this.deliveryModes + ", storeServices=" + this.storeServices + ", showEmptyPage=" + this.showEmptyPage + ", deliveryAddress=" + this.deliveryAddress + ", marketplaceDeliveryAddress=" + this.marketplaceDeliveryAddress + ", selectedSlot=" + this.selectedSlot + ", homeDeliverySlotsState=" + this.homeDeliverySlotsState + ", userEmail=" + this.userEmail + ", timestamp=" + this.timestamp + ", anyMissingPromotion=" + this.anyMissingPromotion + ", goToMissingPromotionPage=" + this.goToMissingPromotionPage + ", goToPayment=" + this.goToPayment + ", isProceedButtonEnabled=" + this.isProceedButtonEnabled + ", editFormError=" + this.editFormError + ", filterType=" + this.filterType + ", deliveryPromiseProducts=" + this.deliveryPromiseProducts + ", showMissingProducts=" + this.showMissingProducts + ", goToMissingProductsPage=" + this.goToMissingProductsPage + ", goBackToCheckout=" + this.goBackToCheckout + ", showStoreSelectPopup=" + this.showStoreSelectPopup + ", showWrongAddressPopup=" + this.showWrongAddressPopup + ", shopDetail=" + this.shopDetail + ")";
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getHasOnlyMarketplaceOrDigitalProducts() {
        return this.hasOnlyMarketplaceOrDigitalProducts;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final b7 getHomeDeliverySlotsState() {
        return this.homeDeliverySlotsState;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final Address getMarketplaceDeliveryAddress() {
        return this.marketplaceDeliveryAddress;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final w7 getPickupDeliveryPromiseState() {
        return this.pickupDeliveryPromiseState;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final KVOnlineOrderEntryUiModel getPickupOrder() {
        return this.pickupOrder;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final StoreMasterData getPickupStoreData() {
        return this.pickupStoreData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CheckoutUiState(boolean z11, UIError uIError, Cart cart, z zVar, boolean z12, boolean z13, boolean z14, boolean z15, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, List<DeliveryOrderEntryGroupUiModel> list, h5 selectedType, List<PickupStoreResponseUiModel> list2, w7 w7Var, StoreMasterData storeMasterData, StoreStockUiModel storeStockUiModel, String str, String str2, CheckoutDeliveryModesUiModel checkoutDeliveryModesUiModel, List<? extends x7> storeServices, boolean z16, Address address, Address address2, DeliverySlotUiModel deliverySlotUiModel, b7 b7Var, String str3, long j11, boolean z17, boolean z18, boolean z19, boolean z21, List<FieldError> list3, yd0.x xVar, DeliveryPromiseProducts deliveryPromiseProducts, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel) {
        kotlin.jvm.internal.s.i(selectedType, "selectedType");
        kotlin.jvm.internal.s.i(storeServices, "storeServices");
        this.isLoading = z11;
        this.error = uIError;
        this.cart = cart;
        this.destination = zVar;
        this.profileCompleted = z12;
        this.addressUpdated = z13;
        this.hasOnlyMarketplaceOrDigitalProducts = z14;
        this.isHomeDeliveryOnly = z15;
        this.pickupOrder = kVOnlineOrderEntryUiModel;
        this.deliveryOrderGroups = list;
        this.selectedType = selectedType;
        this.closestStores = list2;
        this.pickupDeliveryPromiseState = w7Var;
        this.pickupStoreData = storeMasterData;
        this.storeDetail = storeStockUiModel;
        this.currentAddress = str;
        this.userPositionAddress = str2;
        this.deliveryModes = checkoutDeliveryModesUiModel;
        this.storeServices = storeServices;
        this.showEmptyPage = z16;
        this.deliveryAddress = address;
        this.marketplaceDeliveryAddress = address2;
        this.selectedSlot = deliverySlotUiModel;
        this.homeDeliverySlotsState = b7Var;
        this.userEmail = str3;
        this.timestamp = j11;
        this.anyMissingPromotion = z17;
        this.goToMissingPromotionPage = z18;
        this.goToPayment = z19;
        this.isProceedButtonEnabled = z21;
        this.editFormError = list3;
        this.filterType = xVar;
        this.deliveryPromiseProducts = deliveryPromiseProducts;
        this.showMissingProducts = z22;
        this.goToMissingProductsPage = z23;
        this.goBackToCheckout = z24;
        this.showStoreSelectPopup = z25;
        this.showWrongAddressPopup = z26;
        this.shopDetail = marketplaceSellerInfoUiModel;
    }

    public /* synthetic */ CheckoutUiState(boolean z11, UIError uIError, Cart cart, z zVar, boolean z12, boolean z13, boolean z14, boolean z15, KVOnlineOrderEntryUiModel kVOnlineOrderEntryUiModel, List list, h5 h5Var, List list2, w7 w7Var, StoreMasterData storeMasterData, StoreStockUiModel storeStockUiModel, String str, String str2, CheckoutDeliveryModesUiModel checkoutDeliveryModesUiModel, List list3, boolean z16, Address address, Address address2, DeliverySlotUiModel deliverySlotUiModel, b7 b7Var, String str3, long j11, boolean z17, boolean z18, boolean z19, boolean z21, List list4, yd0.x xVar, DeliveryPromiseProducts deliveryPromiseProducts, boolean z22, boolean z23, boolean z24, boolean z25, boolean z26, MarketplaceSellerInfoUiModel marketplaceSellerInfoUiModel, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z11, (i11 & 2) != 0 ? null : uIError, (i11 & 4) != 0 ? null : cart, (i11 & 8) != 0 ? null : zVar, (i11 & 16) != 0 ? false : z12, (i11 & 32) != 0 ? false : z13, (i11 & 64) != 0 ? false : z14, (i11 & 128) != 0 ? false : z15, (i11 & 256) != 0 ? null : kVOnlineOrderEntryUiModel, (i11 & 512) != 0 ? null : list, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? h5.NONE : h5Var, (i11 & 2048) != 0 ? null : list2, (i11 & 4096) != 0 ? null : w7Var, (i11 & 8192) != 0 ? null : storeMasterData, (i11 & 16384) != 0 ? null : storeStockUiModel, (i11 & 32768) != 0 ? null : str, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str2, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : checkoutDeliveryModesUiModel, (i11 & 262144) != 0 ? kotlin.collections.u.n() : list3, (i11 & 524288) != 0 ? false : z16, (i11 & 1048576) != 0 ? null : address, (i11 & 2097152) != 0 ? null : address2, (i11 & 4194304) != 0 ? null : deliverySlotUiModel, (i11 & 8388608) != 0 ? null : b7Var, (i11 & 16777216) != 0 ? null : str3, (i11 & 33554432) != 0 ? System.currentTimeMillis() : j11, (i11 & 67108864) != 0 ? false : z17, (i11 & 134217728) != 0 ? false : z18, (i11 & 268435456) != 0 ? false : z19, (i11 & 536870912) != 0 ? false : z21, (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? null : list4, (i11 & Integer.MIN_VALUE) != 0 ? null : xVar, (i12 & 1) != 0 ? null : deliveryPromiseProducts, (i12 & 2) != 0 ? false : z22, (i12 & 4) != 0 ? false : z23, (i12 & 8) != 0 ? false : z24, (i12 & 16) != 0 ? false : z25, (i12 & 32) != 0 ? false : z26, (i12 & 64) != 0 ? null : marketplaceSellerInfoUiModel);
    }
}
