package com.ovolab.asw.consumer2.network.model.store;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.GeoPoint;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.order.delivery.DeliveryInfo;
import com.ovolab.asw.consumer2.network.model.product.Stock;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import kotlin.jvm.internal.t0;
import x60.r;

/* JADX INFO: compiled from: StoreStock.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u0000\n\u0002\b6\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&\u0012\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\n\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\n\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u000104¢\u0006\u0004\b6\u00107J\u001d\u0010=\u001a\u00020<2\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b=\u0010>J\r\u0010?\u001a\u00020:¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010BJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0012\u0010G\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bG\u0010BJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u0010BJ\u0018\u0010I\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u0010BJ\u0012\u0010L\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\bN\u0010OJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bR\u0010BJ\u0012\u0010S\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bS\u0010BJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bT\u0010UJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bV\u0010BJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bW\u0010XJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0019HÆ\u0003¢\u0006\u0004\bY\u0010XJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bZ\u0010BJ\u0012\u0010[\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0012\u0010]\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b]\u0010BJ\u0012\u0010^\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b^\u0010BJ\u0012\u0010_\u001a\u0004\u0018\u00010!HÆ\u0003¢\u0006\u0004\b_\u0010`J\u0012\u0010a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\ba\u0010BJ\u0012\u0010b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bb\u0010BJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bc\u0010BJ\u0012\u0010d\u001a\u0004\u0018\u00010&HÆ\u0003¢\u0006\u0004\bd\u0010eJ\u0018\u0010f\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bf\u0010JJ\u0012\u0010g\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bg\u0010FJ\u0012\u0010h\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\bh\u0010FJ\u0012\u0010i\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0004\bi\u0010jJ\u0012\u0010k\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bk\u0010BJ\u0018\u0010l\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bl\u0010JJ\u0012\u0010m\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0004\bm\u0010nJ\u0012\u0010o\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bo\u0010BJ\u0012\u0010p\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bp\u0010BJ\u0012\u0010q\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bq\u0010BJ\u0012\u0010r\u001a\u0004\u0018\u000104HÆ\u0003¢\u0006\u0004\br\u0010sJÒ\u0003\u0010t\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010!2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\n2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010.\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\n2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00105\u001a\u0004\u0018\u000104HÆ\u0001¢\u0006\u0004\bt\u0010uJ\u0010\u0010v\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bv\u0010BJ\u0010\u0010w\u001a\u00020:HÖ\u0001¢\u0006\u0004\bw\u0010@J\u001a\u0010z\u001a\u00020\u00062\b\u0010y\u001a\u0004\u0018\u00010xHÖ\u0003¢\u0006\u0004\bz\u0010{R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010|\u001a\u0004\b}\u0010BR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010~\u001a\u0004\b\u007f\u0010DR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0007\u0010\u0080\u0001\u001a\u0005\b\u0081\u0001\u0010FR\u001d\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\b\u0010|\u001a\u0005\b\u0082\u0001\u0010BR\u001d\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\t\u0010|\u001a\u0005\b\u0083\u0001\u0010BR$\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\f\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010JR\u001d\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\r\u0010|\u001a\u0005\b\u0086\u0001\u0010BR\u001e\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000f\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010MR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0011\u0010\u0089\u0001\u001a\u0005\b\u008a\u0001\u0010OR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0013\u0010\u008b\u0001\u001a\u0005\b\u008c\u0001\u0010QR\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0014\u0010|\u001a\u0005\b\u008d\u0001\u0010BR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0015\u0010|\u001a\u0005\b\u008e\u0001\u0010BR\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0017\u0010\u008f\u0001\u001a\u0005\b\u0090\u0001\u0010UR\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0018\u0010|\u001a\u0005\b\u0091\u0001\u0010BR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001a\u0010\u0092\u0001\u001a\u0005\b\u0093\u0001\u0010XR\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001b\u0010\u0092\u0001\u001a\u0005\b\u0094\u0001\u0010XR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001c\u0010|\u001a\u0005\b\u0095\u0001\u0010BR\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001e\u0010\u0096\u0001\u001a\u0005\b\u0097\u0001\u0010\\R\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001f\u0010|\u001a\u0005\b\u0098\u0001\u0010BR\u001d\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b \u0010|\u001a\u0005\b\u0099\u0001\u0010BR\u001e\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\"\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010`R\u001d\u0010#\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b#\u0010|\u001a\u0005\b\u009c\u0001\u0010BR\u001d\u0010$\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010|\u001a\u0005\b\u009d\u0001\u0010BR\u001d\u0010%\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b%\u0010|\u001a\u0005\b\u009e\u0001\u0010BR\u001e\u0010'\u001a\u0004\u0018\u00010&8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u009f\u0001\u001a\u0005\b \u0001\u0010eR$\u0010(\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b(\u0010\u0084\u0001\u001a\u0005\b¡\u0001\u0010JR\u001e\u0010)\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b)\u0010\u0080\u0001\u001a\u0005\b¢\u0001\u0010FR\u001e\u0010*\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b*\u0010\u0080\u0001\u001a\u0005\b£\u0001\u0010FR\u001e\u0010,\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b,\u0010¤\u0001\u001a\u0005\b¥\u0001\u0010jR\u001d\u0010-\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b-\u0010|\u001a\u0005\b¦\u0001\u0010BR$\u0010.\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b.\u0010\u0084\u0001\u001a\u0005\b§\u0001\u0010JR\u001e\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b0\u0010¨\u0001\u001a\u0005\b©\u0001\u0010nR\u001d\u00101\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b1\u0010|\u001a\u0005\bª\u0001\u0010BR\u001d\u00102\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b2\u0010|\u001a\u0005\b«\u0001\u0010BR\u001d\u00103\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0004\b3\u0010|\u001a\u0005\b¬\u0001\u0010BR\u001e\u00105\u001a\u0004\u0018\u0001048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b5\u0010\u00ad\u0001\u001a\u0005\b®\u0001\u0010sR,\u0010°\u0001\u001a\u0005\u0018\u00010¯\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0001\u0010±\u0001\u001a\u0006\b²\u0001\u0010³\u0001\"\u0006\b´\u0001\u0010µ\u0001R\u0015\u0010·\u0001\u001a\u0004\u0018\u00010\u00028F¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010BR\u0013\u0010¹\u0001\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b¸\u0001\u0010B¨\u0006º\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "Landroid/os/Parcelable;", "", "additionalInfo", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "address", "", "bookingOnline", "clinicUrl", "code", "", "Lcom/ovolab/asw/consumer2/network/model/store/DeliveryModeDataForLocationType;", "deliveryModeDataForLocationType", "deliveryTimeLine", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "deliveryInfo", "Lcom/ovolab/asw/consumer2/network/model/store/Facets;", "facets", "Lcom/ovolab/asw/consumer2/network/model/store/GooglePlace;", "googlePlace", OTUXParamsKeys.OT_UX_DESCRIPTION, "displayName", "", "distanceKm", "externalId", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFeatures;", "features", "storeAttributes", "formattedDistance", "Lcom/ovolab/asw/consumer2/network/model/GeoPoint;", "geoPoint", "id", "instituteLink", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "mapIcon", "name", "nextPickupDate", "normalizedName", "Lcom/ovolab/asw/consumer2/network/model/store/OpeningSchedule;", "openingHours", "featureOpeningHours", "pickupExpressEligible", "pickupInStoreAvailable", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "stockInfo", "storeContent", "storeImages", "Lcom/ovolab/asw/consumer2/network/model/store/StoreType;", "storeType", "deliveryModeId", "url", "businessName", "Lcom/ovolab/asw/consumer2/network/model/store/BusinessType;", "businessType", "<init>", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;Lcom/ovolab/asw/consumer2/network/model/store/Facets;Lcom/ovolab/asw/consumer2/network/model/store/GooglePlace;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFeatures;Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFeatures;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/GeoPoint;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/OpeningSchedule;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/Stock;Ljava/lang/String;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/StoreType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/BusinessType;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component3", "()Ljava/lang/Boolean;", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "()Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "component9", "()Lcom/ovolab/asw/consumer2/network/model/store/Facets;", "component10", "()Lcom/ovolab/asw/consumer2/network/model/store/GooglePlace;", "component11", "component12", "component13", "()Ljava/lang/Double;", "component14", "component15", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFeatures;", "component16", "component17", "component18", "()Lcom/ovolab/asw/consumer2/network/model/GeoPoint;", "component19", "component20", "component21", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component22", "component23", "component24", "component25", "()Lcom/ovolab/asw/consumer2/network/model/store/OpeningSchedule;", "component26", "component27", "component28", "component29", "()Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "component30", "component31", "component32", "()Lcom/ovolab/asw/consumer2/network/model/store/StoreType;", "component33", "component34", "component35", "component36", "()Lcom/ovolab/asw/consumer2/network/model/store/BusinessType;", "copy", "(Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;Lcom/ovolab/asw/consumer2/network/model/store/Facets;Lcom/ovolab/asw/consumer2/network/model/store/GooglePlace;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFeatures;Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFeatures;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/GeoPoint;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/OpeningSchedule;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/Stock;Ljava/lang/String;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/store/StoreType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/store/BusinessType;)Lcom/ovolab/asw/consumer2/network/model/store/StoreStock;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAdditionalInfo", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getAddress", "Ljava/lang/Boolean;", "getBookingOnline", "getClinicUrl", "getCode", "Ljava/util/List;", "getDeliveryModeDataForLocationType", "getDeliveryTimeLine", "Lcom/ovolab/asw/consumer2/network/model/order/delivery/DeliveryInfo;", "getDeliveryInfo", "Lcom/ovolab/asw/consumer2/network/model/store/Facets;", "getFacets", "Lcom/ovolab/asw/consumer2/network/model/store/GooglePlace;", "getGooglePlace", "getDescription", "getDisplayName", "Ljava/lang/Double;", "getDistanceKm", "getExternalId", "Lcom/ovolab/asw/consumer2/network/model/store/StoreStockFeatures;", "getFeatures", "getStoreAttributes", "getFormattedDistance", "Lcom/ovolab/asw/consumer2/network/model/GeoPoint;", "getGeoPoint", "getId", "getInstituteLink", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getMapIcon", "getName", "getNextPickupDate", "getNormalizedName", "Lcom/ovolab/asw/consumer2/network/model/store/OpeningSchedule;", "getOpeningHours", "getFeatureOpeningHours", "getPickupExpressEligible", "getPickupInStoreAvailable", "Lcom/ovolab/asw/consumer2/network/model/product/Stock;", "getStockInfo", "getStoreContent", "getStoreImages", "Lcom/ovolab/asw/consumer2/network/model/store/StoreType;", "getStoreType", "getDeliveryModeId", "getUrl", "getBusinessName", "Lcom/ovolab/asw/consumer2/network/model/store/BusinessType;", "getBusinessType", "", "calculatedDistance", "Ljava/lang/Float;", "getCalculatedDistance", "()Ljava/lang/Float;", "setCalculatedDistance", "(Ljava/lang/Float;)V", "getLocalFormattedDistance", "localFormattedDistance", "getSimpleDescription", "simpleDescription", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class StoreStock implements Parcelable {
    public static final Parcelable.Creator<StoreStock> CREATOR = new Creator();

    @SerializedName("additionalInfo")
    private final String additionalInfo;

    @SerializedName("address")
    private final Address address;

    @SerializedName("bookingOnline")
    private final Boolean bookingOnline;

    @SerializedName("businessName")
    private final String businessName;

    @SerializedName("businessType")
    private final BusinessType businessType;
    private transient Float calculatedDistance;

    @SerializedName("clinicUrl")
    private final String clinicUrl;

    @SerializedName("code")
    private final String code;

    @SerializedName("deliveryInfo")
    private final DeliveryInfo deliveryInfo;

    @SerializedName("deliveryModeDataForLocationType")
    private final List<DeliveryModeDataForLocationType> deliveryModeDataForLocationType;

    @SerializedName("deliveryModeId")
    private final String deliveryModeId;

    @SerializedName("deliveryTimeLine")
    private final String deliveryTimeLine;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("displayName")
    private final String displayName;

    @SerializedName("distanceKm")
    private final Double distanceKm;

    @SerializedName("externalId")
    private final String externalId;

    @SerializedName("facets")
    private final Facets facets;

    @SerializedName("featureOpeningHours")
    private final List<OpeningSchedule> featureOpeningHours;

    @SerializedName("features")
    private final StoreStockFeatures features;

    @SerializedName("formattedDistance")
    private final String formattedDistance;

    @SerializedName("geoPoint")
    private final GeoPoint geoPoint;

    @SerializedName("googlePlace")
    private final GooglePlace googlePlace;

    @SerializedName("id")
    private final String id;

    @SerializedName("instituteLink")
    private final String instituteLink;

    @SerializedName("mapIcon")
    private final ImageResource mapIcon;

    @SerializedName("name")
    private final String name;

    @SerializedName("nextPickupDate")
    private final String nextPickupDate;

    @SerializedName("normalizedName")
    private final String normalizedName;

    @SerializedName("openingHours")
    private final OpeningSchedule openingHours;

    @SerializedName("pickupExpressEligible")
    private final Boolean pickupExpressEligible;

    @SerializedName("pickupInStoreAvailable")
    private final Boolean pickupInStoreAvailable;

    @SerializedName("stockInfo")
    private final Stock stockInfo;

    @SerializedName("storeAttributes")
    private final StoreStockFeatures storeAttributes;

    @SerializedName("storeContent")
    private final String storeContent;

    @SerializedName("storeImages")
    private final List<ImageResource> storeImages;

    @SerializedName("storeType")
    private final StoreType storeType;

    @SerializedName("url")
    private final String url;

    /* JADX INFO: compiled from: StoreStock.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<StoreStock> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStock createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Boolean bool;
            ImageResource imageResourceCreateFromParcel;
            ImageResource imageResource;
            OpeningSchedule openingScheduleCreateFromParcel;
            OpeningSchedule openingSchedule;
            StoreStockFeatures storeStockFeatures;
            ArrayList arrayList2;
            String str;
            Boolean boolValueOf;
            Boolean bool2;
            Stock stockCreateFromParcel;
            Stock stock;
            ArrayList arrayList3;
            ArrayList arrayList4;
            Boolean bool3;
            s.i(parcel, "parcel");
            String string = parcel.readString();
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(DeliveryModeDataForLocationType.CREATOR.createFromParcel(parcel));
                }
            }
            String string4 = parcel.readString();
            DeliveryInfo deliveryInfoCreateFromParcel = parcel.readInt() == 0 ? null : DeliveryInfo.CREATOR.createFromParcel(parcel);
            Facets facetsCreateFromParcel = parcel.readInt() == 0 ? null : Facets.CREATOR.createFromParcel(parcel);
            GooglePlace googlePlaceCreateFromParcel = parcel.readInt() == 0 ? null : GooglePlace.CREATOR.createFromParcel(parcel);
            ArrayList arrayList5 = arrayList;
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            String string7 = parcel.readString();
            StoreStockFeatures storeStockFeaturesCreateFromParcel = parcel.readInt() == 0 ? null : StoreStockFeatures.CREATOR.createFromParcel(parcel);
            StoreStockFeatures storeStockFeaturesCreateFromParcel2 = parcel.readInt() == 0 ? null : StoreStockFeatures.CREATOR.createFromParcel(parcel);
            String string8 = parcel.readString();
            GeoPoint geoPointCreateFromParcel = parcel.readInt() == 0 ? null : GeoPoint.CREATOR.createFromParcel(parcel);
            String string9 = parcel.readString();
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = boolValueOf2;
                imageResourceCreateFromParcel = null;
            } else {
                bool = boolValueOf2;
                imageResourceCreateFromParcel = ImageResource.CREATOR.createFromParcel(parcel);
            }
            ImageResource imageResource2 = imageResourceCreateFromParcel;
            Boolean bool4 = bool;
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                imageResource = imageResource2;
                openingScheduleCreateFromParcel = null;
            } else {
                imageResource = imageResource2;
                openingScheduleCreateFromParcel = OpeningSchedule.CREATOR.createFromParcel(parcel);
            }
            OpeningSchedule openingSchedule2 = openingScheduleCreateFromParcel;
            if (parcel.readInt() == 0) {
                openingSchedule = openingSchedule2;
                storeStockFeatures = storeStockFeaturesCreateFromParcel;
                str = string;
                arrayList2 = null;
            } else {
                openingSchedule = openingSchedule2;
                int i13 = parcel.readInt();
                storeStockFeatures = storeStockFeaturesCreateFromParcel;
                arrayList2 = new ArrayList(i13);
                str = string;
                int i14 = 0;
                while (i14 != i13) {
                    arrayList2.add(OpeningSchedule.CREATOR.createFromParcel(parcel));
                    i14++;
                    i13 = i13;
                }
            }
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                bool2 = boolValueOf3;
                stockCreateFromParcel = null;
            } else {
                bool2 = boolValueOf3;
                stockCreateFromParcel = Stock.CREATOR.createFromParcel(parcel);
            }
            Stock stock2 = stockCreateFromParcel;
            String string14 = parcel.readString();
            if (parcel.readInt() == 0) {
                stock = stock2;
                arrayList3 = arrayList2;
                bool3 = boolValueOf;
                arrayList4 = null;
            } else {
                stock = stock2;
                int i15 = parcel.readInt();
                arrayList3 = arrayList2;
                arrayList4 = new ArrayList(i15);
                bool3 = boolValueOf;
                int i16 = 0;
                while (i16 != i15) {
                    arrayList4.add(ImageResource.CREATOR.createFromParcel(parcel));
                    i16++;
                    i15 = i15;
                }
            }
            return new StoreStock(str, addressCreateFromParcel, bool4, string2, string3, arrayList5, string4, deliveryInfoCreateFromParcel, facetsCreateFromParcel, googlePlaceCreateFromParcel, string5, string6, dValueOf, string7, storeStockFeatures, storeStockFeaturesCreateFromParcel2, string8, geoPointCreateFromParcel, string9, string10, imageResource, string11, string12, string13, openingSchedule, arrayList3, bool2, bool3, stock, string14, arrayList4, parcel.readInt() == 0 ? null : StoreType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : BusinessType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StoreStock[] newArray(int i11) {
            return new StoreStock[i11];
        }
    }

    public StoreStock() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreStock copy$default(StoreStock storeStock, String str, Address address, Boolean bool, String str2, String str3, List list, String str4, DeliveryInfo deliveryInfo, Facets facets, GooglePlace googlePlace, String str5, String str6, Double d11, String str7, StoreStockFeatures storeStockFeatures, StoreStockFeatures storeStockFeatures2, String str8, GeoPoint geoPoint, String str9, String str10, ImageResource imageResource, String str11, String str12, String str13, OpeningSchedule openingSchedule, List list2, Boolean bool2, Boolean bool3, Stock stock, String str14, List list3, StoreType storeType, String str15, String str16, String str17, BusinessType businessType, int i11, int i12, Object obj) {
        BusinessType businessType2;
        String str18;
        String str19;
        ImageResource imageResource2;
        String str20;
        String str21;
        String str22;
        OpeningSchedule openingSchedule2;
        List list4;
        Boolean bool4;
        Boolean bool5;
        Stock stock2;
        String str23;
        List list5;
        StoreType storeType2;
        String str24;
        String str25;
        StoreStockFeatures storeStockFeatures3;
        String str26;
        List list6;
        String str27;
        DeliveryInfo deliveryInfo2;
        Facets facets2;
        GooglePlace googlePlace2;
        String str28;
        String str29;
        Double d12;
        String str30;
        StoreStockFeatures storeStockFeatures4;
        String str31;
        GeoPoint geoPoint2;
        String str32;
        Address address2;
        Boolean bool6;
        String str33;
        String str34 = (i11 & 1) != 0 ? storeStock.additionalInfo : str;
        Address address3 = (i11 & 2) != 0 ? storeStock.address : address;
        Boolean bool7 = (i11 & 4) != 0 ? storeStock.bookingOnline : bool;
        String str35 = (i11 & 8) != 0 ? storeStock.clinicUrl : str2;
        String str36 = (i11 & 16) != 0 ? storeStock.code : str3;
        List list7 = (i11 & 32) != 0 ? storeStock.deliveryModeDataForLocationType : list;
        String str37 = (i11 & 64) != 0 ? storeStock.deliveryTimeLine : str4;
        DeliveryInfo deliveryInfo3 = (i11 & 128) != 0 ? storeStock.deliveryInfo : deliveryInfo;
        Facets facets3 = (i11 & 256) != 0 ? storeStock.facets : facets;
        GooglePlace googlePlace3 = (i11 & 512) != 0 ? storeStock.googlePlace : googlePlace;
        String str38 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? storeStock.description : str5;
        String str39 = (i11 & 2048) != 0 ? storeStock.displayName : str6;
        Double d13 = (i11 & 4096) != 0 ? storeStock.distanceKm : d11;
        String str40 = (i11 & 8192) != 0 ? storeStock.externalId : str7;
        String str41 = str34;
        StoreStockFeatures storeStockFeatures5 = (i11 & 16384) != 0 ? storeStock.features : storeStockFeatures;
        StoreStockFeatures storeStockFeatures6 = (i11 & 32768) != 0 ? storeStock.storeAttributes : storeStockFeatures2;
        String str42 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? storeStock.formattedDistance : str8;
        GeoPoint geoPoint3 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? storeStock.geoPoint : geoPoint;
        String str43 = (i11 & 262144) != 0 ? storeStock.id : str9;
        String str44 = (i11 & 524288) != 0 ? storeStock.instituteLink : str10;
        ImageResource imageResource3 = (i11 & 1048576) != 0 ? storeStock.mapIcon : imageResource;
        String str45 = (i11 & 2097152) != 0 ? storeStock.name : str11;
        String str46 = (i11 & 4194304) != 0 ? storeStock.nextPickupDate : str12;
        String str47 = (i11 & 8388608) != 0 ? storeStock.normalizedName : str13;
        OpeningSchedule openingSchedule3 = (i11 & 16777216) != 0 ? storeStock.openingHours : openingSchedule;
        List list8 = (i11 & 33554432) != 0 ? storeStock.featureOpeningHours : list2;
        Boolean bool8 = (i11 & 67108864) != 0 ? storeStock.pickupExpressEligible : bool2;
        Boolean bool9 = (i11 & 134217728) != 0 ? storeStock.pickupInStoreAvailable : bool3;
        Stock stock3 = (i11 & 268435456) != 0 ? storeStock.stockInfo : stock;
        String str48 = (i11 & 536870912) != 0 ? storeStock.storeContent : str14;
        List list9 = (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? storeStock.storeImages : list3;
        StoreType storeType3 = (i11 & Integer.MIN_VALUE) != 0 ? storeStock.storeType : storeType;
        String str49 = (i12 & 1) != 0 ? storeStock.deliveryModeId : str15;
        String str50 = (i12 & 2) != 0 ? storeStock.url : str16;
        String str51 = (i12 & 4) != 0 ? storeStock.businessName : str17;
        if ((i12 & 8) != 0) {
            str18 = str51;
            businessType2 = storeStock.businessType;
            imageResource2 = imageResource3;
            str20 = str45;
            str21 = str46;
            str22 = str47;
            openingSchedule2 = openingSchedule3;
            list4 = list8;
            bool4 = bool8;
            bool5 = bool9;
            stock2 = stock3;
            str23 = str48;
            list5 = list9;
            storeType2 = storeType3;
            str24 = str49;
            str25 = str50;
            storeStockFeatures3 = storeStockFeatures5;
            list6 = list7;
            str27 = str37;
            deliveryInfo2 = deliveryInfo3;
            facets2 = facets3;
            googlePlace2 = googlePlace3;
            str28 = str38;
            str29 = str39;
            d12 = d13;
            str30 = str40;
            storeStockFeatures4 = storeStockFeatures6;
            str31 = str42;
            geoPoint2 = geoPoint3;
            str32 = str43;
            str19 = str44;
            address2 = address3;
            bool6 = bool7;
            str33 = str35;
            str26 = str36;
        } else {
            businessType2 = businessType;
            str18 = str51;
            str19 = str44;
            imageResource2 = imageResource3;
            str20 = str45;
            str21 = str46;
            str22 = str47;
            openingSchedule2 = openingSchedule3;
            list4 = list8;
            bool4 = bool8;
            bool5 = bool9;
            stock2 = stock3;
            str23 = str48;
            list5 = list9;
            storeType2 = storeType3;
            str24 = str49;
            str25 = str50;
            storeStockFeatures3 = storeStockFeatures5;
            str26 = str36;
            list6 = list7;
            str27 = str37;
            deliveryInfo2 = deliveryInfo3;
            facets2 = facets3;
            googlePlace2 = googlePlace3;
            str28 = str38;
            str29 = str39;
            d12 = d13;
            str30 = str40;
            storeStockFeatures4 = storeStockFeatures6;
            str31 = str42;
            geoPoint2 = geoPoint3;
            str32 = str43;
            address2 = address3;
            bool6 = bool7;
            str33 = str35;
        }
        return storeStock.copy(str41, address2, bool6, str33, str26, list6, str27, deliveryInfo2, facets2, googlePlace2, str28, str29, d12, str30, storeStockFeatures3, storeStockFeatures4, str31, geoPoint2, str32, str19, imageResource2, str20, str21, str22, openingSchedule2, list4, bool4, bool5, stock2, str23, list5, storeType2, str24, str25, str18, businessType2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final GooglePlace getGooglePlace() {
        return this.googlePlace;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDisplayName() {
        return this.displayName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Double getDistanceKm() {
        return this.distanceKm;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getExternalId() {
        return this.externalId;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final StoreStockFeatures getFeatures() {
        return this.features;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final StoreStockFeatures getStoreAttributes() {
        return this.storeAttributes;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getFormattedDistance() {
        return this.formattedDistance;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final GeoPoint getGeoPoint() {
        return this.geoPoint;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Address getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getInstituteLink() {
        return this.instituteLink;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final ImageResource getMapIcon() {
        return this.mapIcon;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getNextPickupDate() {
        return this.nextPickupDate;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getNormalizedName() {
        return this.normalizedName;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final OpeningSchedule getOpeningHours() {
        return this.openingHours;
    }

    public final List<OpeningSchedule> component26() {
        return this.featureOpeningHours;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final Boolean getPickupExpressEligible() {
        return this.pickupExpressEligible;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Boolean getPickupInStoreAvailable() {
        return this.pickupInStoreAvailable;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Stock getStockInfo() {
        return this.stockInfo;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getBookingOnline() {
        return this.bookingOnline;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getStoreContent() {
        return this.storeContent;
    }

    public final List<ImageResource> component31() {
        return this.storeImages;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final StoreType getStoreType() {
        return this.storeType;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getDeliveryModeId() {
        return this.deliveryModeId;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getBusinessName() {
        return this.businessName;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final BusinessType getBusinessType() {
        return this.businessType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClinicUrl() {
        return this.clinicUrl;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    public final List<DeliveryModeDataForLocationType> component6() {
        return this.deliveryModeDataForLocationType;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDeliveryTimeLine() {
        return this.deliveryTimeLine;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DeliveryInfo getDeliveryInfo() {
        return this.deliveryInfo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Facets getFacets() {
        return this.facets;
    }

    public final StoreStock copy(String additionalInfo, Address address, Boolean bookingOnline, String clinicUrl, String code, List<DeliveryModeDataForLocationType> deliveryModeDataForLocationType, String deliveryTimeLine, DeliveryInfo deliveryInfo, Facets facets, GooglePlace googlePlace, String description, String displayName, Double distanceKm, String externalId, StoreStockFeatures features, StoreStockFeatures storeAttributes, String formattedDistance, GeoPoint geoPoint, String id2, String instituteLink, ImageResource mapIcon, String name, String nextPickupDate, String normalizedName, OpeningSchedule openingHours, List<OpeningSchedule> featureOpeningHours, Boolean pickupExpressEligible, Boolean pickupInStoreAvailable, Stock stockInfo, String storeContent, List<ImageResource> storeImages, StoreType storeType, String deliveryModeId, String url, String businessName, BusinessType businessType) {
        return new StoreStock(additionalInfo, address, bookingOnline, clinicUrl, code, deliveryModeDataForLocationType, deliveryTimeLine, deliveryInfo, facets, googlePlace, description, displayName, distanceKm, externalId, features, storeAttributes, formattedDistance, geoPoint, id2, instituteLink, mapIcon, name, nextPickupDate, normalizedName, openingHours, featureOpeningHours, pickupExpressEligible, pickupInStoreAvailable, stockInfo, storeContent, storeImages, storeType, deliveryModeId, url, businessName, businessType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StoreStock)) {
            return false;
        }
        StoreStock storeStock = (StoreStock) other;
        return s.e(this.additionalInfo, storeStock.additionalInfo) && s.e(this.address, storeStock.address) && s.e(this.bookingOnline, storeStock.bookingOnline) && s.e(this.clinicUrl, storeStock.clinicUrl) && s.e(this.code, storeStock.code) && s.e(this.deliveryModeDataForLocationType, storeStock.deliveryModeDataForLocationType) && s.e(this.deliveryTimeLine, storeStock.deliveryTimeLine) && s.e(this.deliveryInfo, storeStock.deliveryInfo) && s.e(this.facets, storeStock.facets) && s.e(this.googlePlace, storeStock.googlePlace) && s.e(this.description, storeStock.description) && s.e(this.displayName, storeStock.displayName) && s.e(this.distanceKm, storeStock.distanceKm) && s.e(this.externalId, storeStock.externalId) && s.e(this.features, storeStock.features) && s.e(this.storeAttributes, storeStock.storeAttributes) && s.e(this.formattedDistance, storeStock.formattedDistance) && s.e(this.geoPoint, storeStock.geoPoint) && s.e(this.id, storeStock.id) && s.e(this.instituteLink, storeStock.instituteLink) && s.e(this.mapIcon, storeStock.mapIcon) && s.e(this.name, storeStock.name) && s.e(this.nextPickupDate, storeStock.nextPickupDate) && s.e(this.normalizedName, storeStock.normalizedName) && s.e(this.openingHours, storeStock.openingHours) && s.e(this.featureOpeningHours, storeStock.featureOpeningHours) && s.e(this.pickupExpressEligible, storeStock.pickupExpressEligible) && s.e(this.pickupInStoreAvailable, storeStock.pickupInStoreAvailable) && s.e(this.stockInfo, storeStock.stockInfo) && s.e(this.storeContent, storeStock.storeContent) && s.e(this.storeImages, storeStock.storeImages) && this.storeType == storeStock.storeType && s.e(this.deliveryModeId, storeStock.deliveryModeId) && s.e(this.url, storeStock.url) && s.e(this.businessName, storeStock.businessName) && this.businessType == storeStock.businessType;
    }

    public final String getAdditionalInfo() {
        return this.additionalInfo;
    }

    public final Address getAddress() {
        return this.address;
    }

    public final Boolean getBookingOnline() {
        return this.bookingOnline;
    }

    public final String getBusinessName() {
        return this.businessName;
    }

    public final BusinessType getBusinessType() {
        return this.businessType;
    }

    public final Float getCalculatedDistance() {
        return this.calculatedDistance;
    }

    public final String getClinicUrl() {
        return this.clinicUrl;
    }

    public final String getCode() {
        return this.code;
    }

    public final DeliveryInfo getDeliveryInfo() {
        return this.deliveryInfo;
    }

    public final List<DeliveryModeDataForLocationType> getDeliveryModeDataForLocationType() {
        return this.deliveryModeDataForLocationType;
    }

    public final String getDeliveryModeId() {
        return this.deliveryModeId;
    }

    public final String getDeliveryTimeLine() {
        return this.deliveryTimeLine;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Double getDistanceKm() {
        return this.distanceKm;
    }

    public final String getExternalId() {
        return this.externalId;
    }

    public final Facets getFacets() {
        return this.facets;
    }

    public final List<OpeningSchedule> getFeatureOpeningHours() {
        return this.featureOpeningHours;
    }

    public final StoreStockFeatures getFeatures() {
        return this.features;
    }

    public final String getFormattedDistance() {
        return this.formattedDistance;
    }

    public final GeoPoint getGeoPoint() {
        return this.geoPoint;
    }

    public final GooglePlace getGooglePlace() {
        return this.googlePlace;
    }

    public final String getId() {
        return this.id;
    }

    public final String getInstituteLink() {
        return this.instituteLink;
    }

    public final String getLocalFormattedDistance() {
        Float f11 = this.calculatedDistance;
        if (f11 == null) {
            return null;
        }
        float fFloatValue = f11.floatValue();
        if (fFloatValue > 1000.0f) {
            t0 t0Var = t0.f45130a;
            String str = String.format("%.2f km", Arrays.copyOf(new Object[]{Double.valueOf(((double) fFloatValue) / 1000.0d)}, 1));
            s.h(str, "format(...)");
            return str;
        }
        t0 t0Var2 = t0.f45130a;
        String str2 = String.format("%.2f m", Arrays.copyOf(new Object[]{Float.valueOf(fFloatValue)}, 1));
        s.h(str2, "format(...)");
        return str2;
    }

    public final ImageResource getMapIcon() {
        return this.mapIcon;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNextPickupDate() {
        return this.nextPickupDate;
    }

    public final String getNormalizedName() {
        return this.normalizedName;
    }

    public final OpeningSchedule getOpeningHours() {
        return this.openingHours;
    }

    public final Boolean getPickupExpressEligible() {
        return this.pickupExpressEligible;
    }

    public final Boolean getPickupInStoreAvailable() {
        return this.pickupInStoreAvailable;
    }

    public final String getSimpleDescription() {
        String line1;
        String line2;
        StringBuilder sb2 = new StringBuilder();
        Address address = this.address;
        String string = "";
        if (address == null || (line1 = address.getLine1()) == null) {
            line1 = "";
        }
        sb2.append(line1);
        sb2.append(' ');
        Address address2 = this.address;
        if (address2 == null || (line2 = address2.getLine2()) == null) {
            line2 = "";
        }
        sb2.append(line2);
        Address address3 = this.address;
        String pobox = address3 != null ? address3.getPobox() : null;
        if (pobox != null && !r.q0(pobox)) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(' ');
            Address address4 = this.address;
            sb3.append(address4 != null ? address4.getPobox() : null);
            string = sb3.toString();
        }
        sb2.append(string);
        sb2.append(", ");
        Address address5 = this.address;
        sb2.append(address5 != null ? address5.getPostalCode() : null);
        return sb2.toString();
    }

    public final Stock getStockInfo() {
        return this.stockInfo;
    }

    public final StoreStockFeatures getStoreAttributes() {
        return this.storeAttributes;
    }

    public final String getStoreContent() {
        return this.storeContent;
    }

    public final List<ImageResource> getStoreImages() {
        return this.storeImages;
    }

    public final StoreType getStoreType() {
        return this.storeType;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.additionalInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Address address = this.address;
        int iHashCode2 = (iHashCode + (address == null ? 0 : address.hashCode())) * 31;
        Boolean bool = this.bookingOnline;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.clinicUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.code;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<DeliveryModeDataForLocationType> list = this.deliveryModeDataForLocationType;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.deliveryTimeLine;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        DeliveryInfo deliveryInfo = this.deliveryInfo;
        int iHashCode8 = (iHashCode7 + (deliveryInfo == null ? 0 : deliveryInfo.hashCode())) * 31;
        Facets facets = this.facets;
        int iHashCode9 = (iHashCode8 + (facets == null ? 0 : facets.hashCode())) * 31;
        GooglePlace googlePlace = this.googlePlace;
        int iHashCode10 = (iHashCode9 + (googlePlace == null ? 0 : googlePlace.hashCode())) * 31;
        String str5 = this.description;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.displayName;
        int iHashCode12 = (iHashCode11 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Double d11 = this.distanceKm;
        int iHashCode13 = (iHashCode12 + (d11 == null ? 0 : d11.hashCode())) * 31;
        String str7 = this.externalId;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        StoreStockFeatures storeStockFeatures = this.features;
        int iHashCode15 = (iHashCode14 + (storeStockFeatures == null ? 0 : storeStockFeatures.hashCode())) * 31;
        StoreStockFeatures storeStockFeatures2 = this.storeAttributes;
        int iHashCode16 = (iHashCode15 + (storeStockFeatures2 == null ? 0 : storeStockFeatures2.hashCode())) * 31;
        String str8 = this.formattedDistance;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        GeoPoint geoPoint = this.geoPoint;
        int iHashCode18 = (iHashCode17 + (geoPoint == null ? 0 : geoPoint.hashCode())) * 31;
        String str9 = this.id;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.instituteLink;
        int iHashCode20 = (iHashCode19 + (str10 == null ? 0 : str10.hashCode())) * 31;
        ImageResource imageResource = this.mapIcon;
        int iHashCode21 = (iHashCode20 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str11 = this.name;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.nextPickupDate;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.normalizedName;
        int iHashCode24 = (iHashCode23 + (str13 == null ? 0 : str13.hashCode())) * 31;
        OpeningSchedule openingSchedule = this.openingHours;
        int iHashCode25 = (iHashCode24 + (openingSchedule == null ? 0 : openingSchedule.hashCode())) * 31;
        List<OpeningSchedule> list2 = this.featureOpeningHours;
        int iHashCode26 = (iHashCode25 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool2 = this.pickupExpressEligible;
        int iHashCode27 = (iHashCode26 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.pickupInStoreAvailable;
        int iHashCode28 = (iHashCode27 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Stock stock = this.stockInfo;
        int iHashCode29 = (iHashCode28 + (stock == null ? 0 : stock.hashCode())) * 31;
        String str14 = this.storeContent;
        int iHashCode30 = (iHashCode29 + (str14 == null ? 0 : str14.hashCode())) * 31;
        List<ImageResource> list3 = this.storeImages;
        int iHashCode31 = (iHashCode30 + (list3 == null ? 0 : list3.hashCode())) * 31;
        StoreType storeType = this.storeType;
        int iHashCode32 = (iHashCode31 + (storeType == null ? 0 : storeType.hashCode())) * 31;
        String str15 = this.deliveryModeId;
        int iHashCode33 = (iHashCode32 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.url;
        int iHashCode34 = (iHashCode33 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.businessName;
        int iHashCode35 = (iHashCode34 + (str17 == null ? 0 : str17.hashCode())) * 31;
        BusinessType businessType = this.businessType;
        return iHashCode35 + (businessType != null ? businessType.hashCode() : 0);
    }

    public final void setCalculatedDistance(Float f11) {
        this.calculatedDistance = f11;
    }

    public String toString() {
        return "StoreStock(additionalInfo=" + this.additionalInfo + ", address=" + this.address + ", bookingOnline=" + this.bookingOnline + ", clinicUrl=" + this.clinicUrl + ", code=" + this.code + ", deliveryModeDataForLocationType=" + this.deliveryModeDataForLocationType + ", deliveryTimeLine=" + this.deliveryTimeLine + ", deliveryInfo=" + this.deliveryInfo + ", facets=" + this.facets + ", googlePlace=" + this.googlePlace + ", description=" + this.description + ", displayName=" + this.displayName + ", distanceKm=" + this.distanceKm + ", externalId=" + this.externalId + ", features=" + this.features + ", storeAttributes=" + this.storeAttributes + ", formattedDistance=" + this.formattedDistance + ", geoPoint=" + this.geoPoint + ", id=" + this.id + ", instituteLink=" + this.instituteLink + ", mapIcon=" + this.mapIcon + ", name=" + this.name + ", nextPickupDate=" + this.nextPickupDate + ", normalizedName=" + this.normalizedName + ", openingHours=" + this.openingHours + ", featureOpeningHours=" + this.featureOpeningHours + ", pickupExpressEligible=" + this.pickupExpressEligible + ", pickupInStoreAvailable=" + this.pickupInStoreAvailable + ", stockInfo=" + this.stockInfo + ", storeContent=" + this.storeContent + ", storeImages=" + this.storeImages + ", storeType=" + this.storeType + ", deliveryModeId=" + this.deliveryModeId + ", url=" + this.url + ", businessName=" + this.businessName + ", businessType=" + this.businessType + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        dest.writeString(this.additionalInfo);
        Address address = this.address;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        Boolean bool = this.bookingOnline;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.clinicUrl);
        dest.writeString(this.code);
        List<DeliveryModeDataForLocationType> list = this.deliveryModeDataForLocationType;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<DeliveryModeDataForLocationType> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.deliveryTimeLine);
        DeliveryInfo deliveryInfo = this.deliveryInfo;
        if (deliveryInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            deliveryInfo.writeToParcel(dest, flags);
        }
        Facets facets = this.facets;
        if (facets == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            facets.writeToParcel(dest, flags);
        }
        GooglePlace googlePlace = this.googlePlace;
        if (googlePlace == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            googlePlace.writeToParcel(dest, flags);
        }
        dest.writeString(this.description);
        dest.writeString(this.displayName);
        Double d11 = this.distanceKm;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.externalId);
        StoreStockFeatures storeStockFeatures = this.features;
        if (storeStockFeatures == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeStockFeatures.writeToParcel(dest, flags);
        }
        StoreStockFeatures storeStockFeatures2 = this.storeAttributes;
        if (storeStockFeatures2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            storeStockFeatures2.writeToParcel(dest, flags);
        }
        dest.writeString(this.formattedDistance);
        GeoPoint geoPoint = this.geoPoint;
        if (geoPoint == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            geoPoint.writeToParcel(dest, flags);
        }
        dest.writeString(this.id);
        dest.writeString(this.instituteLink);
        ImageResource imageResource = this.mapIcon;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        dest.writeString(this.nextPickupDate);
        dest.writeString(this.normalizedName);
        OpeningSchedule openingSchedule = this.openingHours;
        if (openingSchedule == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            openingSchedule.writeToParcel(dest, flags);
        }
        List<OpeningSchedule> list2 = this.featureOpeningHours;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<OpeningSchedule> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        Boolean bool2 = this.pickupExpressEligible;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.pickupInStoreAvailable;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Stock stock = this.stockInfo;
        if (stock == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            stock.writeToParcel(dest, flags);
        }
        dest.writeString(this.storeContent);
        List<ImageResource> list3 = this.storeImages;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<ImageResource> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        StoreType storeType = this.storeType;
        if (storeType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(storeType.name());
        }
        dest.writeString(this.deliveryModeId);
        dest.writeString(this.url);
        dest.writeString(this.businessName);
        BusinessType businessType = this.businessType;
        if (businessType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(businessType.name());
        }
    }

    public StoreStock(String str, Address address, Boolean bool, String str2, String str3, List<DeliveryModeDataForLocationType> list, String str4, DeliveryInfo deliveryInfo, Facets facets, GooglePlace googlePlace, String str5, String str6, Double d11, String str7, StoreStockFeatures storeStockFeatures, StoreStockFeatures storeStockFeatures2, String str8, GeoPoint geoPoint, String str9, String str10, ImageResource imageResource, String str11, String str12, String str13, OpeningSchedule openingSchedule, List<OpeningSchedule> list2, Boolean bool2, Boolean bool3, Stock stock, String str14, List<ImageResource> list3, StoreType storeType, String str15, String str16, String str17, BusinessType businessType) {
        this.additionalInfo = str;
        this.address = address;
        this.bookingOnline = bool;
        this.clinicUrl = str2;
        this.code = str3;
        this.deliveryModeDataForLocationType = list;
        this.deliveryTimeLine = str4;
        this.deliveryInfo = deliveryInfo;
        this.facets = facets;
        this.googlePlace = googlePlace;
        this.description = str5;
        this.displayName = str6;
        this.distanceKm = d11;
        this.externalId = str7;
        this.features = storeStockFeatures;
        this.storeAttributes = storeStockFeatures2;
        this.formattedDistance = str8;
        this.geoPoint = geoPoint;
        this.id = str9;
        this.instituteLink = str10;
        this.mapIcon = imageResource;
        this.name = str11;
        this.nextPickupDate = str12;
        this.normalizedName = str13;
        this.openingHours = openingSchedule;
        this.featureOpeningHours = list2;
        this.pickupExpressEligible = bool2;
        this.pickupInStoreAvailable = bool3;
        this.stockInfo = stock;
        this.storeContent = str14;
        this.storeImages = list3;
        this.storeType = storeType;
        this.deliveryModeId = str15;
        this.url = str16;
        this.businessName = str17;
        this.businessType = businessType;
    }

    public /* synthetic */ StoreStock(String str, Address address, Boolean bool, String str2, String str3, List list, String str4, DeliveryInfo deliveryInfo, Facets facets, GooglePlace googlePlace, String str5, String str6, Double d11, String str7, StoreStockFeatures storeStockFeatures, StoreStockFeatures storeStockFeatures2, String str8, GeoPoint geoPoint, String str9, String str10, ImageResource imageResource, String str11, String str12, String str13, OpeningSchedule openingSchedule, List list2, Boolean bool2, Boolean bool3, Stock stock, String str14, List list3, StoreType storeType, String str15, String str16, String str17, BusinessType businessType, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : address, (i11 & 4) != 0 ? null : bool, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : list, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : deliveryInfo, (i11 & 256) != 0 ? null : facets, (i11 & 512) != 0 ? null : googlePlace, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str5, (i11 & 2048) != 0 ? null : str6, (i11 & 4096) != 0 ? null : d11, (i11 & 8192) != 0 ? null : str7, (i11 & 16384) != 0 ? null : storeStockFeatures, (i11 & 32768) != 0 ? null : storeStockFeatures2, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str8, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : geoPoint, (i11 & 262144) != 0 ? null : str9, (i11 & 524288) != 0 ? null : str10, (i11 & 1048576) != 0 ? null : imageResource, (i11 & 2097152) != 0 ? null : str11, (i11 & 4194304) != 0 ? null : str12, (i11 & 8388608) != 0 ? null : str13, (i11 & 16777216) != 0 ? null : openingSchedule, (i11 & 33554432) != 0 ? null : list2, (i11 & 67108864) != 0 ? null : bool2, (i11 & 134217728) != 0 ? null : bool3, (i11 & 268435456) != 0 ? null : stock, (i11 & 536870912) != 0 ? null : str14, (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? null : list3, (i11 & Integer.MIN_VALUE) != 0 ? null : storeType, (i12 & 1) != 0 ? null : str15, (i12 & 2) != 0 ? null : str16, (i12 & 4) != 0 ? null : str17, (i12 & 8) != 0 ? null : businessType);
    }
}
