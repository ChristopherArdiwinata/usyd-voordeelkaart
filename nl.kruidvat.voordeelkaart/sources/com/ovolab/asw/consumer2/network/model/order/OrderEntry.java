package com.ovolab.asw.consumer2.network.model.order;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.ovolab.asw.consumer2.network.model.Price;
import com.ovolab.asw.consumer2.network.model.cart.CartPromotion;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryMode;
import com.ovolab.asw.consumer2.network.model.product.MissedPromotion;
import com.ovolab.asw.consumer2.network.model.product.OffersSummary;
import com.ovolab.asw.consumer2.network.model.product.Product;
import com.ovolab.asw.consumer2.network.model.product.Stock;
import com.ovolab.asw.consumer2.network.model.product.TopPromotion;
import com.ovolab.asw.consumer2.network.model.store.StoreStock;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: OrderEntry.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0010\u0000\n\u0002\b?\b\u0087\b\u0018\u00002\u00020\u0001BÁ\u0004\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0013\u0012\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0002\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:\u0012\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\u001d\u0010E\u001a\u00020D2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020\t¢\u0006\u0004\bE\u0010FJ\r\u0010G\u001a\u00020\t¢\u0006\u0004\bG\u0010HJ\u0018\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bK\u0010LJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bM\u0010LJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bN\u0010LJ\u0012\u0010O\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bO\u0010PJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bQ\u0010LJ\u0018\u0010R\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bR\u0010JJ\u0012\u0010S\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bW\u0010PJ\u0012\u0010X\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bX\u0010YJ\u0018\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bZ\u0010JJ\u0012\u0010[\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b[\u0010YJ\u0012\u0010\\\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b\\\u0010]J\u0012\u0010^\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\b^\u0010YJ\u0018\u0010_\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b_\u0010JJ\u0018\u0010`\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b`\u0010JJ\u0012\u0010a\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\ba\u0010bJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bc\u0010YJ\u0018\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bd\u0010JJ\u0012\u0010e\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\be\u0010fJ\u0012\u0010g\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bg\u0010hJ\u0012\u0010i\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bi\u0010PJ\u0012\u0010j\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bj\u0010PJ\u0012\u0010k\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bk\u0010PJ\u0012\u0010l\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bl\u0010PJ\u0012\u0010m\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bm\u0010LJ\u0012\u0010n\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\bn\u0010PJ\u0012\u0010o\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0004\bo\u0010pJ\u0012\u0010q\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bq\u0010LJ\u0012\u0010r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\br\u0010LJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bs\u0010LJ\u0012\u0010t\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bt\u0010LJ\u0012\u0010u\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bu\u0010LJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bv\u0010LJ\u0012\u0010w\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bw\u0010bJ\u0012\u0010x\u001a\u0004\u0018\u00010\u0013HÆ\u0003¢\u0006\u0004\bx\u0010YJ\u0018\u0010y\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\by\u0010JJ\u0012\u0010z\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\bz\u0010bJ\u0012\u0010{\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0004\b{\u0010bJ\u0012\u0010|\u001a\u0004\u0018\u000108HÆ\u0003¢\u0006\u0004\b|\u0010}J\u0012\u0010~\u001a\u0004\u0018\u00010:HÆ\u0003¢\u0006\u0004\b~\u0010\u007fJ\u0014\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u001eHÆ\u0003¢\u0006\u0005\b\u0080\u0001\u0010bJ\u0015\u0010\u0081\u0001\u001a\u0004\u0018\u00010=HÆ\u0003¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001JÍ\u0004\u0010\u0083\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00022\u0010\b\u0002\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00132\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00022\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\n\b\u0002\u0010;\u001a\u0004\u0018\u00010:2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010=HÆ\u0001¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001J\u0012\u0010\u0085\u0001\u001a\u00020\u001eHÖ\u0001¢\u0006\u0005\b\u0085\u0001\u0010bJ\u0012\u0010\u0086\u0001\u001a\u00020\tHÖ\u0001¢\u0006\u0005\b\u0086\u0001\u0010HJ\u001f\u0010\u0089\u0001\u001a\u00020\u00132\n\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u0001HÖ\u0003¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001R$\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0004\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u0010JR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0006\u0010\u008d\u0001\u001a\u0005\b\u008e\u0001\u0010LR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0007\u0010\u008d\u0001\u001a\u0005\b\u008f\u0001\u0010LR\u001e\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\b\u0010\u008d\u0001\u001a\u0005\b\u0090\u0001\u0010LR\u001e\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\n\u0010\u0091\u0001\u001a\u0005\b\u0092\u0001\u0010PR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000b\u0010\u008d\u0001\u001a\u0005\b\u0093\u0001\u0010LR$\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\r\u0010\u008b\u0001\u001a\u0005\b\u0094\u0001\u0010JR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000f\u0010\u0095\u0001\u001a\u0005\b\u0096\u0001\u0010TR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0011\u0010\u0097\u0001\u001a\u0005\b\u0098\u0001\u0010VR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0012\u0010\u0091\u0001\u001a\u0005\b\u0099\u0001\u0010PR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0014\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010YR$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0016\u0010\u008b\u0001\u001a\u0005\b\u009c\u0001\u0010JR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0017\u0010\u009a\u0001\u001a\u0005\b\u009d\u0001\u0010YR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0019\u0010\u009e\u0001\u001a\u0005\b\u009f\u0001\u0010]R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u001a\u0010\u009a\u0001\u001a\u0004\b\u001a\u0010YR$\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001c\u0010\u008b\u0001\u001a\u0005\b \u0001\u0010JR$\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001d\u0010\u008b\u0001\u001a\u0005\b¡\u0001\u0010JR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001f\u0010¢\u0001\u001a\u0005\b£\u0001\u0010bR\u001e\u0010 \u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b \u0010\u009a\u0001\u001a\u0005\b¤\u0001\u0010YR$\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b!\u0010\u008b\u0001\u001a\u0005\b¥\u0001\u0010JR\u001e\u0010\"\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\"\u0010¦\u0001\u001a\u0005\b§\u0001\u0010fR\u001e\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b$\u0010¨\u0001\u001a\u0005\b©\u0001\u0010hR(\u0010%\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0016\n\u0005\b%\u0010\u0091\u0001\u001a\u0005\bª\u0001\u0010P\"\u0006\b«\u0001\u0010¬\u0001R\u001e\u0010&\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b&\u0010\u0091\u0001\u001a\u0005\b\u00ad\u0001\u0010PR\u001e\u0010'\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u0091\u0001\u001a\u0005\b®\u0001\u0010PR\u001e\u0010(\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b(\u0010\u0091\u0001\u001a\u0005\b¯\u0001\u0010PR\u001e\u0010)\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b)\u0010\u008d\u0001\u001a\u0005\b°\u0001\u0010LR\u001e\u0010*\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b*\u0010\u0091\u0001\u001a\u0005\b±\u0001\u0010PR\u001e\u0010,\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b,\u0010²\u0001\u001a\u0005\b³\u0001\u0010pR\u001e\u0010-\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b-\u0010\u008d\u0001\u001a\u0005\b´\u0001\u0010LR\u001e\u0010.\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b.\u0010\u008d\u0001\u001a\u0005\bµ\u0001\u0010LR\u001e\u0010/\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b/\u0010\u008d\u0001\u001a\u0005\b¶\u0001\u0010LR\u001e\u00100\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b0\u0010\u008d\u0001\u001a\u0005\b·\u0001\u0010LR\u001e\u00101\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b1\u0010\u008d\u0001\u001a\u0005\b¸\u0001\u0010LR\u001e\u00102\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b2\u0010\u008d\u0001\u001a\u0005\b¹\u0001\u0010LR\u001e\u00103\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b3\u0010¢\u0001\u001a\u0005\bº\u0001\u0010bR\u001e\u00104\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b4\u0010\u009a\u0001\u001a\u0005\b»\u0001\u0010YR$\u00105\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b5\u0010\u008b\u0001\u001a\u0005\b¼\u0001\u0010JR\u001e\u00106\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b6\u0010¢\u0001\u001a\u0005\b½\u0001\u0010bR\u001e\u00107\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b7\u0010¢\u0001\u001a\u0005\b¾\u0001\u0010bR\u001e\u00109\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b9\u0010¿\u0001\u001a\u0005\bÀ\u0001\u0010}R\u001e\u0010;\u001a\u0004\u0018\u00010:8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b;\u0010Á\u0001\u001a\u0005\bÂ\u0001\u0010\u007fR\u001e\u0010<\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b<\u0010¢\u0001\u001a\u0005\bÃ\u0001\u0010bR\u001f\u0010>\u001a\u0004\u0018\u00010=8\u0006X\u0087\u0004¢\u0006\u000f\n\u0005\b>\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010\u0082\u0001¨\u0006Æ\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/network/model/cart/CartPromotion;", "appliedPromotions", "Lcom/ovolab/asw/consumer2/network/model/Price;", "basePrice", "displayPrice", "basePriceWithDiscount", "", "cancellableQuantity", "cancelledItemsPrice", "Lcom/ovolab/asw/consumer2/network/model/order/ConfigurationInfo;", "configurationInfos", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "deliveryMode", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "deliveryPointOfService", "entryNumber", "", "freeSample", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "giftOptions", "giveAway", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "gwpPromotion", "isGwp", "Lcom/ovolab/asw/consumer2/network/model/product/MissedPromotion;", "missedOfferMessages", "missedPromotions", "", "modifiedTime", "multiGwp", "otherTotalPrices", "product", "Lcom/ovolab/asw/consumer2/network/model/order/GiftOptionsTotal;", "giftOptionsTotal", "quantity", "redeemLoyaltyPoints", "redeemLoyaltyPointsForProduct", "returnableQuantity", "returnedItemsPrice", "rewardLoyaltyPoints", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "stockData", "totalDiscount", "totalPrice", "totalPriceWithoutGiftOptions", "totalPriceWithoutPromotions", "basePriceWithFullDiscount", "totalPriceWithoutPromotionsWithoutGiftOptions", "triggeredByProduct", "updateable", "requiredAdjustments", "shopName", "shopId", "Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "vipReward", "Lcom/ovolab/asw/consumer2/network/model/order/Questionnaire;", "questionnaire", "offerId", "Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary;", "offersSummary", "<init>", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lcom/ovolab/asw/consumer2/network/model/order/GiftOptionsTotal;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/Stock;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/VipReward;Lcom/ovolab/asw/consumer2/network/model/order/Questionnaire;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "component9", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "component10", "component11", "()Ljava/lang/Boolean;", "component12", "component13", "component14", "()Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "component15", "component16", "component17", "component18", "()Ljava/lang/String;", "component19", "component20", "component21", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component22", "()Lcom/ovolab/asw/consumer2/network/model/order/GiftOptionsTotal;", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "()Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "()Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "component42", "()Lcom/ovolab/asw/consumer2/network/model/order/Questionnaire;", "component43", "component44", "()Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary;", "copy", "(Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/Product;Lcom/ovolab/asw/consumer2/network/model/order/GiftOptionsTotal;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/product/Stock;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/VipReward;Lcom/ovolab/asw/consumer2/network/model/order/Questionnaire;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary;)Lcom/ovolab/asw/consumer2/network/model/order/OrderEntry;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getAppliedPromotions", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getBasePrice", "getDisplayPrice", "getBasePriceWithDiscount", "Ljava/lang/Integer;", "getCancellableQuantity", "getCancelledItemsPrice", "getConfigurationInfos", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryMode;", "getDeliveryMode", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "getDeliveryPointOfService", "getEntryNumber", "Ljava/lang/Boolean;", "getFreeSample", "getGiftOptions", "getGiveAway", "Lcom/ovolab/asw/consumer2/network/model/product/TopPromotion;", "getGwpPromotion", "getMissedOfferMessages", "getMissedPromotions", "Ljava/lang/String;", "getModifiedTime", "getMultiGwp", "getOtherTotalPrices", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getProduct", "Lcom/ovolab/asw/consumer2/network/model/order/GiftOptionsTotal;", "getGiftOptionsTotal", "getQuantity", "setQuantity", "(Ljava/lang/Integer;)V", "getRedeemLoyaltyPoints", "getRedeemLoyaltyPointsForProduct", "getReturnableQuantity", "getReturnedItemsPrice", "getRewardLoyaltyPoints", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "getStockData", "getTotalDiscount", "getTotalPrice", "getTotalPriceWithoutGiftOptions", "getTotalPriceWithoutPromotions", "getBasePriceWithFullDiscount", "getTotalPriceWithoutPromotionsWithoutGiftOptions", "getTriggeredByProduct", "getUpdateable", "getRequiredAdjustments", "getShopName", "getShopId", "Lcom/ovolab/asw/consumer2/network/model/user/VipReward;", "getVipReward", "Lcom/ovolab/asw/consumer2/network/model/order/Questionnaire;", "getQuestionnaire", "getOfferId", "Lcom/ovolab/asw/consumer2/network/model/product/OffersSummary;", "getOffersSummary", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class OrderEntry implements Parcelable {
    public static final Parcelable.Creator<OrderEntry> CREATOR = new Creator();

    @SerializedName("appliedPromotions")
    private final List<CartPromotion> appliedPromotions;

    @SerializedName("basePrice")
    private final Price basePrice;

    @SerializedName("basePriceWithDiscount")
    private final Price basePriceWithDiscount;

    @SerializedName("basePriceWithFullDiscount")
    private final Price basePriceWithFullDiscount;

    @SerializedName("cancellableQuantity")
    private final Integer cancellableQuantity;

    @SerializedName("cancelledItemsPrice")
    private final Price cancelledItemsPrice;

    @SerializedName("configurationInfos")
    private final List<ConfigurationInfo> configurationInfos;

    @SerializedName("deliveryMode")
    private final DeliveryMode deliveryMode;

    @SerializedName("deliveryPointOfService")
    private final StoreStock deliveryPointOfService;

    @SerializedName("displayPrice")
    private final Price displayPrice;

    @SerializedName("entryNumber")
    private final Integer entryNumber;

    @SerializedName("freeSample")
    private final Boolean freeSample;

    @SerializedName("giftOptions")
    private final List<Product> giftOptions;

    @SerializedName("giftOptionsTotal")
    private final GiftOptionsTotal giftOptionsTotal;

    @SerializedName("giveAway")
    private final Boolean giveAway;

    @SerializedName("gwpPromotion")
    private final TopPromotion gwpPromotion;

    @SerializedName("isGwp")
    private final Boolean isGwp;

    @SerializedName("missedOfferMessages")
    private final List<MissedPromotion> missedOfferMessages;

    @SerializedName("missedPromotions")
    private final List<CartPromotion> missedPromotions;

    @SerializedName("modifiedTime")
    private final String modifiedTime;

    @SerializedName("multiGwp")
    private final Boolean multiGwp;

    @SerializedName("offerId")
    private final String offerId;

    @SerializedName("offersSummary")
    private final OffersSummary offersSummary;

    @SerializedName("otherTotalPrices")
    private final List<Price> otherTotalPrices;

    @SerializedName("product")
    private final Product product;

    @SerializedName("quantity")
    private Integer quantity;

    @SerializedName("questionnaire")
    private final Questionnaire questionnaire;

    @SerializedName("redeemLoyaltyPoints")
    private final Integer redeemLoyaltyPoints;

    @SerializedName("redeemLoyaltyPointsForProduct")
    private final Integer redeemLoyaltyPointsForProduct;

    @SerializedName("requiredAdjustments")
    private final List<String> requiredAdjustments;

    @SerializedName("returnableQuantity")
    private final Integer returnableQuantity;

    @SerializedName("returnedItemsPrice")
    private final Price returnedItemsPrice;

    @SerializedName("rewardLoyaltyPoints")
    private final Integer rewardLoyaltyPoints;

    @SerializedName("shopId")
    private final String shopId;

    @SerializedName("shopName")
    private final String shopName;

    @SerializedName("stockData")
    private final Stock stockData;

    @SerializedName(alternate = {"totalDiscount"}, value = "totalEntryDiscounts")
    private final Price totalDiscount;

    @SerializedName("totalPrice")
    private final Price totalPrice;

    @SerializedName("totalPriceWithoutGiftOptions")
    private final Price totalPriceWithoutGiftOptions;

    @SerializedName("totalPriceWithoutPromotions")
    private final Price totalPriceWithoutPromotions;

    @SerializedName("totalPriceWithoutPromotionsWithoutGiftOptions")
    private final Price totalPriceWithoutPromotionsWithoutGiftOptions;

    @SerializedName("triggeredByProduct")
    private final String triggeredByProduct;

    @SerializedName("updateable")
    private final Boolean updateable;

    @SerializedName("vipReward")
    private final com.ovolab.asw.consumer2.network.model.user.VipReward vipReward;

    /* JADX INFO: compiled from: OrderEntry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<OrderEntry> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderEntry createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            ArrayList arrayList4;
            ArrayList arrayList5;
            ArrayList arrayList6;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList7 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList7.add(CartPromotion.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList7;
            }
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel2 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel3 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Price priceCreateFromParcel4 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList8 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList8.add(ConfigurationInfo.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList8;
            }
            DeliveryMode deliveryModeCreateFromParcel = parcel.readInt() == 0 ? null : DeliveryMode.CREATOR.createFromParcel(parcel);
            StoreStock storeStockCreateFromParcel = parcel.readInt() == 0 ? null : StoreStock.CREATOR.createFromParcel(parcel);
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i15 = parcel.readInt();
                arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(Product.CREATOR.createFromParcel(parcel));
                }
            }
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            TopPromotion topPromotionCreateFromParcel = parcel.readInt() == 0 ? null : TopPromotion.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList4 = null;
            } else {
                int i17 = parcel.readInt();
                arrayList4 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList4.add(MissedPromotion.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                arrayList5 = null;
            } else {
                int i19 = parcel.readInt();
                arrayList5 = new ArrayList(i19);
                for (int i21 = 0; i21 != i19; i21++) {
                    arrayList5.add(CartPromotion.CREATOR.createFromParcel(parcel));
                }
            }
            String string = parcel.readString();
            Boolean boolValueOf4 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList6 = null;
            } else {
                int i22 = parcel.readInt();
                ArrayList arrayList9 = new ArrayList(i22);
                int i23 = 0;
                while (i23 != i22) {
                    arrayList9.add(Price.CREATOR.createFromParcel(parcel));
                    i23++;
                    i22 = i22;
                }
                arrayList6 = arrayList9;
            }
            return new OrderEntry(arrayList, priceCreateFromParcel, priceCreateFromParcel2, priceCreateFromParcel3, numValueOf, priceCreateFromParcel4, arrayList2, deliveryModeCreateFromParcel, storeStockCreateFromParcel, numValueOf2, boolValueOf, arrayList3, boolValueOf2, topPromotionCreateFromParcel, boolValueOf3, arrayList4, arrayList5, string, boolValueOf4, arrayList6, parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : GiftOptionsTotal.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Stock.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : com.ovolab.asw.consumer2.network.model.user.VipReward.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : Questionnaire.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt() == 0 ? null : OffersSummary.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrderEntry[] newArray(int i11) {
            return new OrderEntry[i11];
        }
    }

    public OrderEntry() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 4095, null);
    }

    public final List<CartPromotion> component1() {
        return this.appliedPromotions;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getEntryNumber() {
        return this.entryNumber;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getFreeSample() {
        return this.freeSample;
    }

    public final List<Product> component12() {
        return this.giftOptions;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Boolean getGiveAway() {
        return this.giveAway;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TopPromotion getGwpPromotion() {
        return this.gwpPromotion;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getIsGwp() {
        return this.isGwp;
    }

    public final List<MissedPromotion> component16() {
        return this.missedOfferMessages;
    }

    public final List<CartPromotion> component17() {
        return this.missedPromotions;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getModifiedTime() {
        return this.modifiedTime;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final Boolean getMultiGwp() {
        return this.multiGwp;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Price getBasePrice() {
        return this.basePrice;
    }

    public final List<Price> component20() {
        return this.otherTotalPrices;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Product getProduct() {
        return this.product;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final GiftOptionsTotal getGiftOptionsTotal() {
        return this.giftOptionsTotal;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Integer getRedeemLoyaltyPoints() {
        return this.redeemLoyaltyPoints;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final Integer getRedeemLoyaltyPointsForProduct() {
        return this.redeemLoyaltyPointsForProduct;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final Integer getReturnableQuantity() {
        return this.returnableQuantity;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Price getReturnedItemsPrice() {
        return this.returnedItemsPrice;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Integer getRewardLoyaltyPoints() {
        return this.rewardLoyaltyPoints;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Stock getStockData() {
        return this.stockData;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Price getDisplayPrice() {
        return this.displayPrice;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final Price getTotalDiscount() {
        return this.totalDiscount;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final Price getTotalPrice() {
        return this.totalPrice;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final Price getTotalPriceWithoutGiftOptions() {
        return this.totalPriceWithoutGiftOptions;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final Price getTotalPriceWithoutPromotions() {
        return this.totalPriceWithoutPromotions;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final Price getBasePriceWithFullDiscount() {
        return this.basePriceWithFullDiscount;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final Price getTotalPriceWithoutPromotionsWithoutGiftOptions() {
        return this.totalPriceWithoutPromotionsWithoutGiftOptions;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getTriggeredByProduct() {
        return this.triggeredByProduct;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final Boolean getUpdateable() {
        return this.updateable;
    }

    public final List<String> component38() {
        return this.requiredAdjustments;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final String getShopName() {
        return this.shopName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Price getBasePriceWithDiscount() {
        return this.basePriceWithDiscount;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getShopId() {
        return this.shopId;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final com.ovolab.asw.consumer2.network.model.user.VipReward getVipReward() {
        return this.vipReward;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final Questionnaire getQuestionnaire() {
        return this.questionnaire;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final OffersSummary getOffersSummary() {
        return this.offersSummary;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCancellableQuantity() {
        return this.cancellableQuantity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Price getCancelledItemsPrice() {
        return this.cancelledItemsPrice;
    }

    public final List<ConfigurationInfo> component7() {
        return this.configurationInfos;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DeliveryMode getDeliveryMode() {
        return this.deliveryMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final StoreStock getDeliveryPointOfService() {
        return this.deliveryPointOfService;
    }

    public final OrderEntry copy(List<CartPromotion> appliedPromotions, Price basePrice, Price displayPrice, Price basePriceWithDiscount, Integer cancellableQuantity, Price cancelledItemsPrice, List<ConfigurationInfo> configurationInfos, DeliveryMode deliveryMode, StoreStock deliveryPointOfService, Integer entryNumber, Boolean freeSample, List<Product> giftOptions, Boolean giveAway, TopPromotion gwpPromotion, Boolean isGwp, List<MissedPromotion> missedOfferMessages, List<CartPromotion> missedPromotions, String modifiedTime, Boolean multiGwp, List<Price> otherTotalPrices, Product product, GiftOptionsTotal giftOptionsTotal, Integer quantity, Integer redeemLoyaltyPoints, Integer redeemLoyaltyPointsForProduct, Integer returnableQuantity, Price returnedItemsPrice, Integer rewardLoyaltyPoints, Stock stockData, Price totalDiscount, Price totalPrice, Price totalPriceWithoutGiftOptions, Price totalPriceWithoutPromotions, Price basePriceWithFullDiscount, Price totalPriceWithoutPromotionsWithoutGiftOptions, String triggeredByProduct, Boolean updateable, List<String> requiredAdjustments, String shopName, String shopId, com.ovolab.asw.consumer2.network.model.user.VipReward vipReward, Questionnaire questionnaire, String offerId, OffersSummary offersSummary) {
        return new OrderEntry(appliedPromotions, basePrice, displayPrice, basePriceWithDiscount, cancellableQuantity, cancelledItemsPrice, configurationInfos, deliveryMode, deliveryPointOfService, entryNumber, freeSample, giftOptions, giveAway, gwpPromotion, isGwp, missedOfferMessages, missedPromotions, modifiedTime, multiGwp, otherTotalPrices, product, giftOptionsTotal, quantity, redeemLoyaltyPoints, redeemLoyaltyPointsForProduct, returnableQuantity, returnedItemsPrice, rewardLoyaltyPoints, stockData, totalDiscount, totalPrice, totalPriceWithoutGiftOptions, totalPriceWithoutPromotions, basePriceWithFullDiscount, totalPriceWithoutPromotionsWithoutGiftOptions, triggeredByProduct, updateable, requiredAdjustments, shopName, shopId, vipReward, questionnaire, offerId, offersSummary);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrderEntry)) {
            return false;
        }
        OrderEntry orderEntry = (OrderEntry) other;
        return s.e(this.appliedPromotions, orderEntry.appliedPromotions) && s.e(this.basePrice, orderEntry.basePrice) && s.e(this.displayPrice, orderEntry.displayPrice) && s.e(this.basePriceWithDiscount, orderEntry.basePriceWithDiscount) && s.e(this.cancellableQuantity, orderEntry.cancellableQuantity) && s.e(this.cancelledItemsPrice, orderEntry.cancelledItemsPrice) && s.e(this.configurationInfos, orderEntry.configurationInfos) && s.e(this.deliveryMode, orderEntry.deliveryMode) && s.e(this.deliveryPointOfService, orderEntry.deliveryPointOfService) && s.e(this.entryNumber, orderEntry.entryNumber) && s.e(this.freeSample, orderEntry.freeSample) && s.e(this.giftOptions, orderEntry.giftOptions) && s.e(this.giveAway, orderEntry.giveAway) && s.e(this.gwpPromotion, orderEntry.gwpPromotion) && s.e(this.isGwp, orderEntry.isGwp) && s.e(this.missedOfferMessages, orderEntry.missedOfferMessages) && s.e(this.missedPromotions, orderEntry.missedPromotions) && s.e(this.modifiedTime, orderEntry.modifiedTime) && s.e(this.multiGwp, orderEntry.multiGwp) && s.e(this.otherTotalPrices, orderEntry.otherTotalPrices) && s.e(this.product, orderEntry.product) && s.e(this.giftOptionsTotal, orderEntry.giftOptionsTotal) && s.e(this.quantity, orderEntry.quantity) && s.e(this.redeemLoyaltyPoints, orderEntry.redeemLoyaltyPoints) && s.e(this.redeemLoyaltyPointsForProduct, orderEntry.redeemLoyaltyPointsForProduct) && s.e(this.returnableQuantity, orderEntry.returnableQuantity) && s.e(this.returnedItemsPrice, orderEntry.returnedItemsPrice) && s.e(this.rewardLoyaltyPoints, orderEntry.rewardLoyaltyPoints) && s.e(this.stockData, orderEntry.stockData) && s.e(this.totalDiscount, orderEntry.totalDiscount) && s.e(this.totalPrice, orderEntry.totalPrice) && s.e(this.totalPriceWithoutGiftOptions, orderEntry.totalPriceWithoutGiftOptions) && s.e(this.totalPriceWithoutPromotions, orderEntry.totalPriceWithoutPromotions) && s.e(this.basePriceWithFullDiscount, orderEntry.basePriceWithFullDiscount) && s.e(this.totalPriceWithoutPromotionsWithoutGiftOptions, orderEntry.totalPriceWithoutPromotionsWithoutGiftOptions) && s.e(this.triggeredByProduct, orderEntry.triggeredByProduct) && s.e(this.updateable, orderEntry.updateable) && s.e(this.requiredAdjustments, orderEntry.requiredAdjustments) && s.e(this.shopName, orderEntry.shopName) && s.e(this.shopId, orderEntry.shopId) && s.e(this.vipReward, orderEntry.vipReward) && s.e(this.questionnaire, orderEntry.questionnaire) && s.e(this.offerId, orderEntry.offerId) && s.e(this.offersSummary, orderEntry.offersSummary);
    }

    public final List<CartPromotion> getAppliedPromotions() {
        return this.appliedPromotions;
    }

    public final Price getBasePrice() {
        return this.basePrice;
    }

    public final Price getBasePriceWithDiscount() {
        return this.basePriceWithDiscount;
    }

    public final Price getBasePriceWithFullDiscount() {
        return this.basePriceWithFullDiscount;
    }

    public final Integer getCancellableQuantity() {
        return this.cancellableQuantity;
    }

    public final Price getCancelledItemsPrice() {
        return this.cancelledItemsPrice;
    }

    public final List<ConfigurationInfo> getConfigurationInfos() {
        return this.configurationInfos;
    }

    public final DeliveryMode getDeliveryMode() {
        return this.deliveryMode;
    }

    public final StoreStock getDeliveryPointOfService() {
        return this.deliveryPointOfService;
    }

    public final Price getDisplayPrice() {
        return this.displayPrice;
    }

    public final Integer getEntryNumber() {
        return this.entryNumber;
    }

    public final Boolean getFreeSample() {
        return this.freeSample;
    }

    public final List<Product> getGiftOptions() {
        return this.giftOptions;
    }

    public final GiftOptionsTotal getGiftOptionsTotal() {
        return this.giftOptionsTotal;
    }

    public final Boolean getGiveAway() {
        return this.giveAway;
    }

    public final TopPromotion getGwpPromotion() {
        return this.gwpPromotion;
    }

    public final List<MissedPromotion> getMissedOfferMessages() {
        return this.missedOfferMessages;
    }

    public final List<CartPromotion> getMissedPromotions() {
        return this.missedPromotions;
    }

    public final String getModifiedTime() {
        return this.modifiedTime;
    }

    public final Boolean getMultiGwp() {
        return this.multiGwp;
    }

    public final String getOfferId() {
        return this.offerId;
    }

    public final OffersSummary getOffersSummary() {
        return this.offersSummary;
    }

    public final List<Price> getOtherTotalPrices() {
        return this.otherTotalPrices;
    }

    public final Product getProduct() {
        return this.product;
    }

    public final Integer getQuantity() {
        return this.quantity;
    }

    public final Questionnaire getQuestionnaire() {
        return this.questionnaire;
    }

    public final Integer getRedeemLoyaltyPoints() {
        return this.redeemLoyaltyPoints;
    }

    public final Integer getRedeemLoyaltyPointsForProduct() {
        return this.redeemLoyaltyPointsForProduct;
    }

    public final List<String> getRequiredAdjustments() {
        return this.requiredAdjustments;
    }

    public final Integer getReturnableQuantity() {
        return this.returnableQuantity;
    }

    public final Price getReturnedItemsPrice() {
        return this.returnedItemsPrice;
    }

    public final Integer getRewardLoyaltyPoints() {
        return this.rewardLoyaltyPoints;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final Stock getStockData() {
        return this.stockData;
    }

    public final Price getTotalDiscount() {
        return this.totalDiscount;
    }

    public final Price getTotalPrice() {
        return this.totalPrice;
    }

    public final Price getTotalPriceWithoutGiftOptions() {
        return this.totalPriceWithoutGiftOptions;
    }

    public final Price getTotalPriceWithoutPromotions() {
        return this.totalPriceWithoutPromotions;
    }

    public final Price getTotalPriceWithoutPromotionsWithoutGiftOptions() {
        return this.totalPriceWithoutPromotionsWithoutGiftOptions;
    }

    public final String getTriggeredByProduct() {
        return this.triggeredByProduct;
    }

    public final Boolean getUpdateable() {
        return this.updateable;
    }

    public final com.ovolab.asw.consumer2.network.model.user.VipReward getVipReward() {
        return this.vipReward;
    }

    public int hashCode() {
        List<CartPromotion> list = this.appliedPromotions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Price price = this.basePrice;
        int iHashCode2 = (iHashCode + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.displayPrice;
        int iHashCode3 = (iHashCode2 + (price2 == null ? 0 : price2.hashCode())) * 31;
        Price price3 = this.basePriceWithDiscount;
        int iHashCode4 = (iHashCode3 + (price3 == null ? 0 : price3.hashCode())) * 31;
        Integer num = this.cancellableQuantity;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Price price4 = this.cancelledItemsPrice;
        int iHashCode6 = (iHashCode5 + (price4 == null ? 0 : price4.hashCode())) * 31;
        List<ConfigurationInfo> list2 = this.configurationInfos;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        DeliveryMode deliveryMode = this.deliveryMode;
        int iHashCode8 = (iHashCode7 + (deliveryMode == null ? 0 : deliveryMode.hashCode())) * 31;
        StoreStock storeStock = this.deliveryPointOfService;
        int iHashCode9 = (iHashCode8 + (storeStock == null ? 0 : storeStock.hashCode())) * 31;
        Integer num2 = this.entryNumber;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.freeSample;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Product> list3 = this.giftOptions;
        int iHashCode12 = (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Boolean bool2 = this.giveAway;
        int iHashCode13 = (iHashCode12 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        TopPromotion topPromotion = this.gwpPromotion;
        int iHashCode14 = (iHashCode13 + (topPromotion == null ? 0 : topPromotion.hashCode())) * 31;
        Boolean bool3 = this.isGwp;
        int iHashCode15 = (iHashCode14 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<MissedPromotion> list4 = this.missedOfferMessages;
        int iHashCode16 = (iHashCode15 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<CartPromotion> list5 = this.missedPromotions;
        int iHashCode17 = (iHashCode16 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str = this.modifiedTime;
        int iHashCode18 = (iHashCode17 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool4 = this.multiGwp;
        int iHashCode19 = (iHashCode18 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<Price> list6 = this.otherTotalPrices;
        int iHashCode20 = (iHashCode19 + (list6 == null ? 0 : list6.hashCode())) * 31;
        Product product = this.product;
        int iHashCode21 = (iHashCode20 + (product == null ? 0 : product.hashCode())) * 31;
        GiftOptionsTotal giftOptionsTotal = this.giftOptionsTotal;
        int iHashCode22 = (iHashCode21 + (giftOptionsTotal == null ? 0 : giftOptionsTotal.hashCode())) * 31;
        Integer num3 = this.quantity;
        int iHashCode23 = (iHashCode22 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.redeemLoyaltyPoints;
        int iHashCode24 = (iHashCode23 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.redeemLoyaltyPointsForProduct;
        int iHashCode25 = (iHashCode24 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.returnableQuantity;
        int iHashCode26 = (iHashCode25 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Price price5 = this.returnedItemsPrice;
        int iHashCode27 = (iHashCode26 + (price5 == null ? 0 : price5.hashCode())) * 31;
        Integer num7 = this.rewardLoyaltyPoints;
        int iHashCode28 = (iHashCode27 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Stock stock = this.stockData;
        int iHashCode29 = (iHashCode28 + (stock == null ? 0 : stock.hashCode())) * 31;
        Price price6 = this.totalDiscount;
        int iHashCode30 = (iHashCode29 + (price6 == null ? 0 : price6.hashCode())) * 31;
        Price price7 = this.totalPrice;
        int iHashCode31 = (iHashCode30 + (price7 == null ? 0 : price7.hashCode())) * 31;
        Price price8 = this.totalPriceWithoutGiftOptions;
        int iHashCode32 = (iHashCode31 + (price8 == null ? 0 : price8.hashCode())) * 31;
        Price price9 = this.totalPriceWithoutPromotions;
        int iHashCode33 = (iHashCode32 + (price9 == null ? 0 : price9.hashCode())) * 31;
        Price price10 = this.basePriceWithFullDiscount;
        int iHashCode34 = (iHashCode33 + (price10 == null ? 0 : price10.hashCode())) * 31;
        Price price11 = this.totalPriceWithoutPromotionsWithoutGiftOptions;
        int iHashCode35 = (iHashCode34 + (price11 == null ? 0 : price11.hashCode())) * 31;
        String str2 = this.triggeredByProduct;
        int iHashCode36 = (iHashCode35 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool5 = this.updateable;
        int iHashCode37 = (iHashCode36 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        List<String> list7 = this.requiredAdjustments;
        int iHashCode38 = (iHashCode37 + (list7 == null ? 0 : list7.hashCode())) * 31;
        String str3 = this.shopName;
        int iHashCode39 = (iHashCode38 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.shopId;
        int iHashCode40 = (iHashCode39 + (str4 == null ? 0 : str4.hashCode())) * 31;
        com.ovolab.asw.consumer2.network.model.user.VipReward vipReward = this.vipReward;
        int iHashCode41 = (iHashCode40 + (vipReward == null ? 0 : vipReward.hashCode())) * 31;
        Questionnaire questionnaire = this.questionnaire;
        int iHashCode42 = (iHashCode41 + (questionnaire == null ? 0 : questionnaire.hashCode())) * 31;
        String str5 = this.offerId;
        int iHashCode43 = (iHashCode42 + (str5 == null ? 0 : str5.hashCode())) * 31;
        OffersSummary offersSummary = this.offersSummary;
        return iHashCode43 + (offersSummary != null ? offersSummary.hashCode() : 0);
    }

    public final Boolean isGwp() {
        return this.isGwp;
    }

    public final void setQuantity(Integer num) {
        this.quantity = num;
    }

    public String toString() {
        return "OrderEntry(appliedPromotions=" + this.appliedPromotions + ", basePrice=" + this.basePrice + ", displayPrice=" + this.displayPrice + ", basePriceWithDiscount=" + this.basePriceWithDiscount + ", cancellableQuantity=" + this.cancellableQuantity + ", cancelledItemsPrice=" + this.cancelledItemsPrice + ", configurationInfos=" + this.configurationInfos + ", deliveryMode=" + this.deliveryMode + ", deliveryPointOfService=" + this.deliveryPointOfService + ", entryNumber=" + this.entryNumber + ", freeSample=" + this.freeSample + ", giftOptions=" + this.giftOptions + ", giveAway=" + this.giveAway + ", gwpPromotion=" + this.gwpPromotion + ", isGwp=" + this.isGwp + ", missedOfferMessages=" + this.missedOfferMessages + ", missedPromotions=" + this.missedPromotions + ", modifiedTime=" + this.modifiedTime + ", multiGwp=" + this.multiGwp + ", otherTotalPrices=" + this.otherTotalPrices + ", product=" + this.product + ", giftOptionsTotal=" + this.giftOptionsTotal + ", quantity=" + this.quantity + ", redeemLoyaltyPoints=" + this.redeemLoyaltyPoints + ", redeemLoyaltyPointsForProduct=" + this.redeemLoyaltyPointsForProduct + ", returnableQuantity=" + this.returnableQuantity + ", returnedItemsPrice=" + this.returnedItemsPrice + ", rewardLoyaltyPoints=" + this.rewardLoyaltyPoints + ", stockData=" + this.stockData + ", totalDiscount=" + this.totalDiscount + ", totalPrice=" + this.totalPrice + ", totalPriceWithoutGiftOptions=" + this.totalPriceWithoutGiftOptions + ", totalPriceWithoutPromotions=" + this.totalPriceWithoutPromotions + ", basePriceWithFullDiscount=" + this.basePriceWithFullDiscount + ", totalPriceWithoutPromotionsWithoutGiftOptions=" + this.totalPriceWithoutPromotionsWithoutGiftOptions + ", triggeredByProduct=" + this.triggeredByProduct + ", updateable=" + this.updateable + ", requiredAdjustments=" + this.requiredAdjustments + ", shopName=" + this.shopName + ", shopId=" + this.shopId + ", vipReward=" + this.vipReward + ", questionnaire=" + this.questionnaire + ", offerId=" + this.offerId + ", offersSummary=" + this.offersSummary + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<CartPromotion> list = this.appliedPromotions;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<CartPromotion> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        Price price = this.basePrice;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Price price2 = this.displayPrice;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        Price price3 = this.basePriceWithDiscount;
        if (price3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price3.writeToParcel(dest, flags);
        }
        Integer num = this.cancellableQuantity;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Price price4 = this.cancelledItemsPrice;
        if (price4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price4.writeToParcel(dest, flags);
        }
        List<ConfigurationInfo> list2 = this.configurationInfos;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<ConfigurationInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        DeliveryMode deliveryMode = this.deliveryMode;
        if (deliveryMode == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deliveryMode.writeToParcel(dest, flags);
        }
        StoreStock storeStock = this.deliveryPointOfService;
        if (storeStock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeStock.writeToParcel(dest, flags);
        }
        Integer num2 = this.entryNumber;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        Boolean bool = this.freeSample;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<Product> list3 = this.giftOptions;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<Product> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool2 = this.giveAway;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        TopPromotion topPromotion = this.gwpPromotion;
        if (topPromotion == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            topPromotion.writeToParcel(dest, flags);
        }
        Boolean bool3 = this.isGwp;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        List<MissedPromotion> list4 = this.missedOfferMessages;
        if (list4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list4.size());
            Iterator<MissedPromotion> it4 = list4.iterator();
            while (it4.hasNext()) {
                it4.next().writeToParcel(dest, flags);
            }
        }
        List<CartPromotion> list5 = this.missedPromotions;
        if (list5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list5.size());
            Iterator<CartPromotion> it5 = list5.iterator();
            while (it5.hasNext()) {
                it5.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.modifiedTime);
        Boolean bool4 = this.multiGwp;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        List<Price> list6 = this.otherTotalPrices;
        if (list6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list6.size());
            Iterator<Price> it6 = list6.iterator();
            while (it6.hasNext()) {
                it6.next().writeToParcel(dest, flags);
            }
        }
        Product product = this.product;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
        }
        GiftOptionsTotal giftOptionsTotal = this.giftOptionsTotal;
        if (giftOptionsTotal == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            giftOptionsTotal.writeToParcel(dest, flags);
        }
        Integer num3 = this.quantity;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
        Integer num4 = this.redeemLoyaltyPoints;
        if (num4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num4.intValue());
        }
        Integer num5 = this.redeemLoyaltyPointsForProduct;
        if (num5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num5.intValue());
        }
        Integer num6 = this.returnableQuantity;
        if (num6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num6.intValue());
        }
        Price price5 = this.returnedItemsPrice;
        if (price5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price5.writeToParcel(dest, flags);
        }
        Integer num7 = this.rewardLoyaltyPoints;
        if (num7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num7.intValue());
        }
        Stock stock = this.stockData;
        if (stock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stock.writeToParcel(dest, flags);
        }
        Price price6 = this.totalDiscount;
        if (price6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price6.writeToParcel(dest, flags);
        }
        Price price7 = this.totalPrice;
        if (price7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price7.writeToParcel(dest, flags);
        }
        Price price8 = this.totalPriceWithoutGiftOptions;
        if (price8 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price8.writeToParcel(dest, flags);
        }
        Price price9 = this.totalPriceWithoutPromotions;
        if (price9 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price9.writeToParcel(dest, flags);
        }
        Price price10 = this.basePriceWithFullDiscount;
        if (price10 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price10.writeToParcel(dest, flags);
        }
        Price price11 = this.totalPriceWithoutPromotionsWithoutGiftOptions;
        if (price11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price11.writeToParcel(dest, flags);
        }
        dest.writeString(this.triggeredByProduct);
        Boolean bool5 = this.updateable;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeStringList(this.requiredAdjustments);
        dest.writeString(this.shopName);
        dest.writeString(this.shopId);
        com.ovolab.asw.consumer2.network.model.user.VipReward vipReward = this.vipReward;
        if (vipReward == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            vipReward.writeToParcel(dest, flags);
        }
        Questionnaire questionnaire = this.questionnaire;
        if (questionnaire == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            questionnaire.writeToParcel(dest, flags);
        }
        dest.writeString(this.offerId);
        OffersSummary offersSummary = this.offersSummary;
        if (offersSummary == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            offersSummary.writeToParcel(dest, flags);
        }
    }

    public OrderEntry(List<CartPromotion> list, Price price, Price price2, Price price3, Integer num, Price price4, List<ConfigurationInfo> list2, DeliveryMode deliveryMode, StoreStock storeStock, Integer num2, Boolean bool, List<Product> list3, Boolean bool2, TopPromotion topPromotion, Boolean bool3, List<MissedPromotion> list4, List<CartPromotion> list5, String str, Boolean bool4, List<Price> list6, Product product, GiftOptionsTotal giftOptionsTotal, Integer num3, Integer num4, Integer num5, Integer num6, Price price5, Integer num7, Stock stock, Price price6, Price price7, Price price8, Price price9, Price price10, Price price11, String str2, Boolean bool5, List<String> list7, String str3, String str4, com.ovolab.asw.consumer2.network.model.user.VipReward vipReward, Questionnaire questionnaire, String str5, OffersSummary offersSummary) {
        this.appliedPromotions = list;
        this.basePrice = price;
        this.displayPrice = price2;
        this.basePriceWithDiscount = price3;
        this.cancellableQuantity = num;
        this.cancelledItemsPrice = price4;
        this.configurationInfos = list2;
        this.deliveryMode = deliveryMode;
        this.deliveryPointOfService = storeStock;
        this.entryNumber = num2;
        this.freeSample = bool;
        this.giftOptions = list3;
        this.giveAway = bool2;
        this.gwpPromotion = topPromotion;
        this.isGwp = bool3;
        this.missedOfferMessages = list4;
        this.missedPromotions = list5;
        this.modifiedTime = str;
        this.multiGwp = bool4;
        this.otherTotalPrices = list6;
        this.product = product;
        this.giftOptionsTotal = giftOptionsTotal;
        this.quantity = num3;
        this.redeemLoyaltyPoints = num4;
        this.redeemLoyaltyPointsForProduct = num5;
        this.returnableQuantity = num6;
        this.returnedItemsPrice = price5;
        this.rewardLoyaltyPoints = num7;
        this.stockData = stock;
        this.totalDiscount = price6;
        this.totalPrice = price7;
        this.totalPriceWithoutGiftOptions = price8;
        this.totalPriceWithoutPromotions = price9;
        this.basePriceWithFullDiscount = price10;
        this.totalPriceWithoutPromotionsWithoutGiftOptions = price11;
        this.triggeredByProduct = str2;
        this.updateable = bool5;
        this.requiredAdjustments = list7;
        this.shopName = str3;
        this.shopId = str4;
        this.vipReward = vipReward;
        this.questionnaire = questionnaire;
        this.offerId = str5;
        this.offersSummary = offersSummary;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OrderEntry(List list, Price price, Price price2, Price price3, Integer num, Price price4, List list2, DeliveryMode deliveryMode, StoreStock storeStock, Integer num2, Boolean bool, List list3, Boolean bool2, TopPromotion topPromotion, Boolean bool3, List list4, List list5, String str, Boolean bool4, List list6, Product product, GiftOptionsTotal giftOptionsTotal, Integer num3, Integer num4, Integer num5, Integer num6, Price price5, Integer num7, Stock stock, Price price6, Price price7, Price price8, Price price9, Price price10, Price price11, String str2, Boolean bool5, List list7, String str3, String str4, com.ovolab.asw.consumer2.network.model.user.VipReward vipReward, Questionnaire questionnaire, String str5, OffersSummary offersSummary, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        List list8 = (i11 & 1) != 0 ? null : list;
        this(list8, (i11 & 2) != 0 ? null : price, (i11 & 4) != 0 ? null : price2, (i11 & 8) != 0 ? null : price3, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : price4, (i11 & 64) != 0 ? null : list2, (i11 & 128) != 0 ? null : deliveryMode, (i11 & 256) != 0 ? null : storeStock, (i11 & 512) != 0 ? null : num2, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : bool, (i11 & 2048) != 0 ? null : list3, (i11 & 4096) != 0 ? null : bool2, (i11 & 8192) != 0 ? null : topPromotion, (i11 & 16384) != 0 ? null : bool3, (i11 & 32768) != 0 ? null : list4, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : list5, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : str, (i11 & 262144) != 0 ? null : bool4, (i11 & 524288) != 0 ? null : list6, (i11 & 1048576) != 0 ? null : product, (i11 & 2097152) != 0 ? null : giftOptionsTotal, (i11 & 4194304) != 0 ? null : num3, (i11 & 8388608) != 0 ? null : num4, (i11 & 16777216) != 0 ? null : num5, (i11 & 33554432) != 0 ? null : num6, (i11 & 67108864) != 0 ? null : price5, (i11 & 134217728) != 0 ? null : num7, (i11 & 268435456) != 0 ? null : stock, (i11 & 536870912) != 0 ? null : price6, (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? null : price7, (i11 & Integer.MIN_VALUE) != 0 ? null : price8, (i12 & 1) != 0 ? null : price9, (i12 & 2) != 0 ? null : price10, (i12 & 4) != 0 ? null : price11, (i12 & 8) != 0 ? null : str2, (i12 & 16) != 0 ? null : bool5, (i12 & 32) != 0 ? null : list7, (i12 & 64) != 0 ? null : str3, (i12 & 128) != 0 ? null : str4, (i12 & 256) != 0 ? null : vipReward, (i12 & 512) != 0 ? null : questionnaire, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str5, (i12 & 2048) != 0 ? null : offersSummary);
    }
}
