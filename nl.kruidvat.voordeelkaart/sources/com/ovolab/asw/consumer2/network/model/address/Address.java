package com.ovolab.asw.consumer2.network.model.address;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.user.Gender;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Address.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0010\u0000\n\u0002\b<\b\u0087\b\u0018\u00002\u00020\u0001Bß\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00109\u001a\u0004\u0018\u000108\u0012\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b;\u0010<J\u001d\u0010B\u001a\u00020A2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020?¢\u0006\u0004\bD\u0010EJ\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u0010GJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bH\u0010IJ\u0012\u0010J\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bJ\u0010IJ\u0012\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bK\u0010IJ\u0012\u0010L\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bL\u0010IJ\u0012\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bM\u0010IJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bN\u0010IJ\u0012\u0010O\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bO\u0010IJ\u0012\u0010P\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bP\u0010IJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bQ\u0010IJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bR\u0010GJ\u0012\u0010S\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\bS\u0010TJ\u0012\u0010U\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bU\u0010IJ\u0012\u0010V\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bV\u0010IJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bW\u0010GJ\u0012\u0010X\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bX\u0010IJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bY\u0010IJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bZ\u0010IJ\u0012\u0010[\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\b[\u0010\\J\u0012\u0010]\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b]\u0010IJ\u0012\u0010^\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b^\u0010IJ\u0012\u0010_\u001a\u0004\u0018\u00010\u001bHÆ\u0003¢\u0006\u0004\b_\u0010`J\u0012\u0010a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\ba\u0010IJ\u0012\u0010b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bb\u0010GJ\u0012\u0010c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bc\u0010IJ\u0012\u0010d\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bd\u0010IJ\u0012\u0010e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\be\u0010IJ\u0012\u0010f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bf\u0010IJ\u0012\u0010g\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bg\u0010IJ\u0012\u0010h\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bh\u0010IJ\u0012\u0010i\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bi\u0010IJ\u0012\u0010j\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bj\u0010IJ\u0012\u0010k\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bk\u0010IJ\u0012\u0010l\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bl\u0010IJ\u0012\u0010m\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bm\u0010IJ\u0012\u0010n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bn\u0010IJ\u0012\u0010o\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bo\u0010IJ\u0012\u0010p\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bp\u0010IJ\u0012\u0010q\u001a\u0004\u0018\u00010-HÆ\u0003¢\u0006\u0004\bq\u0010rJ\u0012\u0010s\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bs\u0010IJ\u0012\u0010t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bt\u0010GJ\u0012\u0010u\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bu\u0010IJ\u0012\u0010v\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bv\u0010IJ\u0012\u0010w\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bw\u0010IJ\u0012\u0010x\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bx\u0010IJ\u0012\u0010y\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\by\u0010IJ\u0012\u0010z\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bz\u0010GJ\u0012\u0010{\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b{\u0010IJ\u0012\u0010|\u001a\u0004\u0018\u000108HÆ\u0003¢\u0006\u0004\b|\u0010}J\u0012\u0010~\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b~\u0010GJé\u0004\u0010\u007f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010.\u001a\u0004\u0018\u00010-2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00103\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00104\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00106\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00109\u001a\u0004\u0018\u0001082\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0012\u0010\u0081\u0001\u001a\u00020\u0004HÖ\u0001¢\u0006\u0005\b\u0081\u0001\u0010IJ\u0012\u0010\u0082\u0001\u001a\u00020?HÖ\u0001¢\u0006\u0005\b\u0082\u0001\u0010EJ\u001f\u0010\u0085\u0001\u001a\u00020\u00022\n\u0010\u0084\u0001\u001a\u0005\u0018\u00010\u0083\u0001HÖ\u0003¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0003\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010GR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0005\u0010\u0089\u0001\u001a\u0005\b\u008a\u0001\u0010IR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0006\u0010\u0089\u0001\u001a\u0005\b\u008b\u0001\u0010IR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0007\u0010\u0089\u0001\u001a\u0005\b\u008c\u0001\u0010IR\u001e\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\b\u0010\u0089\u0001\u001a\u0005\b\u008d\u0001\u0010IR\u001e\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\t\u0010\u0089\u0001\u001a\u0005\b\u008e\u0001\u0010IR\u001e\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\n\u0010\u0089\u0001\u001a\u0005\b\u008f\u0001\u0010IR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000b\u0010\u0089\u0001\u001a\u0005\b\u0090\u0001\u0010IR\u001e\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\f\u0010\u0089\u0001\u001a\u0005\b\u0091\u0001\u0010IR\u001e\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\r\u0010\u0089\u0001\u001a\u0005\b\u0092\u0001\u0010IR\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u000e\u0010\u0087\u0001\u001a\u0005\b\u0093\u0001\u0010GR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0010\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010TR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0011\u0010\u0089\u0001\u001a\u0005\b\u0096\u0001\u0010IR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0012\u0010\u0089\u0001\u001a\u0005\b\u0097\u0001\u0010IR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0013\u0010\u0087\u0001\u001a\u0005\b\u0098\u0001\u0010GR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0014\u0010\u0089\u0001\u001a\u0005\b\u0099\u0001\u0010IR\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0015\u0010\u0089\u0001\u001a\u0005\b\u009a\u0001\u0010IR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0016\u0010\u0089\u0001\u001a\u0005\b\u009b\u0001\u0010IR\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0018\u0010\u009c\u0001\u001a\u0005\b\u009d\u0001\u0010\\R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0019\u0010\u0089\u0001\u001a\u0005\b\u009e\u0001\u0010IR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001a\u0010\u0089\u0001\u001a\u0005\b\u009f\u0001\u0010IR\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001c\u0010 \u0001\u001a\u0005\b¡\u0001\u0010`R\u001e\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001d\u0010\u0089\u0001\u001a\u0005\b¢\u0001\u0010IR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\r\n\u0005\b\u001e\u0010\u0087\u0001\u001a\u0004\b\u001e\u0010GR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001f\u0010\u0089\u0001\u001a\u0005\b£\u0001\u0010IR\u001e\u0010 \u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b \u0010\u0089\u0001\u001a\u0005\b¤\u0001\u0010IR\u001e\u0010!\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b!\u0010\u0089\u0001\u001a\u0005\b¥\u0001\u0010IR\u001e\u0010\"\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\"\u0010\u0089\u0001\u001a\u0005\b¦\u0001\u0010IR\u001e\u0010#\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010\u0089\u0001\u001a\u0005\b§\u0001\u0010IR\u001e\u0010$\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b$\u0010\u0089\u0001\u001a\u0005\b¨\u0001\u0010IR\u001e\u0010%\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b%\u0010\u0089\u0001\u001a\u0005\b©\u0001\u0010IR\u001e\u0010&\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b&\u0010\u0089\u0001\u001a\u0005\bª\u0001\u0010IR\u001e\u0010'\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b'\u0010\u0089\u0001\u001a\u0005\b«\u0001\u0010IR\u001e\u0010(\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b(\u0010\u0089\u0001\u001a\u0005\b¬\u0001\u0010IR\u001e\u0010)\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b)\u0010\u0089\u0001\u001a\u0005\b\u00ad\u0001\u0010IR\u001e\u0010*\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b*\u0010\u0089\u0001\u001a\u0005\b®\u0001\u0010IR\u001e\u0010+\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b+\u0010\u0089\u0001\u001a\u0005\b¯\u0001\u0010IR\u001e\u0010,\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b,\u0010\u0089\u0001\u001a\u0005\b°\u0001\u0010IR\u001e\u0010.\u001a\u0004\u0018\u00010-8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b.\u0010±\u0001\u001a\u0005\b²\u0001\u0010rR\u001e\u0010/\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b/\u0010\u0089\u0001\u001a\u0005\b³\u0001\u0010IR\u001e\u00100\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b0\u0010\u0087\u0001\u001a\u0005\b´\u0001\u0010GR\u001e\u00101\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b1\u0010\u0089\u0001\u001a\u0005\bµ\u0001\u0010IR\u001e\u00102\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b2\u0010\u0089\u0001\u001a\u0005\b¶\u0001\u0010IR\u001e\u00103\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b3\u0010\u0089\u0001\u001a\u0005\b·\u0001\u0010IR\u001e\u00104\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b4\u0010\u0089\u0001\u001a\u0005\b¸\u0001\u0010IR\u001e\u00105\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b5\u0010\u0089\u0001\u001a\u0005\b¹\u0001\u0010IR\u001e\u00106\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b6\u0010\u0087\u0001\u001a\u0005\bº\u0001\u0010GR\u001e\u00107\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b7\u0010\u0089\u0001\u001a\u0005\b»\u0001\u0010IR\u001e\u00109\u001a\u0004\u0018\u0001088\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b9\u0010¼\u0001\u001a\u0005\b½\u0001\u0010}R\u001e\u0010:\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b:\u0010\u0087\u0001\u001a\u0005\b¾\u0001\u0010G¨\u0006¿\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/address/Address;", "Landroid/os/Parcelable;", "", "billingAddress", "", "building", "cellphone", "companyName", "companyCode", "taxNumber", "vatNumber", "taxAdministration", "bankName", "iban", "contactAddress", "Lcom/ovolab/asw/consumer2/network/model/address/Country;", "country", "county", "dateOfBirth", "defaultAddress", "district", "neighborhood", "email", "Lcom/ovolab/asw/consumer2/network/model/address/AddressFeatures;", "features", EContextPaymentMethod.FIRST_NAME, "formattedAddress", "Lcom/ovolab/asw/consumer2/network/model/user/Gender;", "gender", "id", "isPhoneValidated", "jobTitle", EContextPaymentMethod.LAST_NAME, "lastPersonalCodeUpdate", "line1", "line2", "line3", "middleName", "mobileNumber", "personalCode", "phone", "phoneVerificationSessionId", "pobox", "postalCode", "province", "Lcom/ovolab/asw/consumer2/network/model/address/Region;", "region", "remarks", "shippingAddress", "streetName", "streetNumber", OTUXParamsKeys.OT_UX_TITLE, "titleCode", "town", "visibleInAddressBook", "addressType", "Lcom/ovolab/asw/consumer2/network/model/address/AddressQuality;", "quality", "valid", "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/address/Country;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/AddressFeatures;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/Gender;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Region;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/AddressQuality;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "()Lcom/ovolab/asw/consumer2/network/model/address/Country;", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "()Lcom/ovolab/asw/consumer2/network/model/address/AddressFeatures;", "component20", "component21", "component22", "()Lcom/ovolab/asw/consumer2/network/model/user/Gender;", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "()Lcom/ovolab/asw/consumer2/network/model/address/Region;", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "()Lcom/ovolab/asw/consumer2/network/model/address/AddressQuality;", "component50", "copy", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/address/Country;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/AddressFeatures;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/user/Gender;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Region;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/AddressQuality;Ljava/lang/Boolean;)Lcom/ovolab/asw/consumer2/network/model/address/Address;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getBillingAddress", "Ljava/lang/String;", "getBuilding", "getCellphone", "getCompanyName", "getCompanyCode", "getTaxNumber", "getVatNumber", "getTaxAdministration", "getBankName", "getIban", "getContactAddress", "Lcom/ovolab/asw/consumer2/network/model/address/Country;", "getCountry", "getCounty", "getDateOfBirth", "getDefaultAddress", "getDistrict", "getNeighborhood", "getEmail", "Lcom/ovolab/asw/consumer2/network/model/address/AddressFeatures;", "getFeatures", "getFirstName", "getFormattedAddress", "Lcom/ovolab/asw/consumer2/network/model/user/Gender;", "getGender", "getId", "getJobTitle", "getLastName", "getLastPersonalCodeUpdate", "getLine1", "getLine2", "getLine3", "getMiddleName", "getMobileNumber", "getPersonalCode", "getPhone", "getPhoneVerificationSessionId", "getPobox", "getPostalCode", "getProvince", "Lcom/ovolab/asw/consumer2/network/model/address/Region;", "getRegion", "getRemarks", "getShippingAddress", "getStreetName", "getStreetNumber", "getTitle", "getTitleCode", "getTown", "getVisibleInAddressBook", "getAddressType", "Lcom/ovolab/asw/consumer2/network/model/address/AddressQuality;", "getQuality", "getValid", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Address implements Parcelable {
    public static final Parcelable.Creator<Address> CREATOR = new Creator();

    @SerializedName("addressType")
    private final String addressType;

    @SerializedName("bankName")
    private final String bankName;

    @SerializedName("billingAddress")
    private final Boolean billingAddress;

    @SerializedName("building")
    private final String building;

    @SerializedName("cellphone")
    private final String cellphone;

    @SerializedName("companyCode")
    private final String companyCode;

    @SerializedName("companyName")
    private final String companyName;

    @SerializedName("contactAddress")
    private final Boolean contactAddress;

    @SerializedName("country")
    private final Country country;

    @SerializedName("county")
    private final String county;

    @SerializedName("dateOfBirth")
    private final String dateOfBirth;

    @SerializedName("defaultAddress")
    private final Boolean defaultAddress;

    @SerializedName("district")
    private final String district;

    @SerializedName("email")
    private final String email;

    @SerializedName("features")
    private final AddressFeatures features;

    @SerializedName(EContextPaymentMethod.FIRST_NAME)
    private final String firstName;

    @SerializedName("formattedAddress")
    private final String formattedAddress;

    @SerializedName("gender")
    private final Gender gender;

    @SerializedName("iban")
    private final String iban;

    @SerializedName("id")
    private final String id;

    @SerializedName("isPhoneValidated")
    private final Boolean isPhoneValidated;

    @SerializedName("jobTitle")
    private final String jobTitle;

    @SerializedName(EContextPaymentMethod.LAST_NAME)
    private final String lastName;

    @SerializedName("lastPersonalCodeUpdate")
    private final String lastPersonalCodeUpdate;

    @SerializedName("line1")
    private final String line1;

    @SerializedName("line2")
    private final String line2;

    @SerializedName("line3")
    private final String line3;

    @SerializedName("middleName")
    private final String middleName;

    @SerializedName("mobileNumber")
    private final String mobileNumber;

    @SerializedName("neighborhood")
    private final String neighborhood;

    @SerializedName("personalCode")
    private final String personalCode;

    @SerializedName("phone")
    private final String phone;

    @SerializedName("phoneVerificationSessionId")
    private final String phoneVerificationSessionId;

    @SerializedName("pobox")
    private final String pobox;

    @SerializedName("postalCode")
    private final String postalCode;

    @SerializedName("province")
    private final String province;

    @SerializedName("quality")
    private final AddressQuality quality;

    @SerializedName("region")
    private final Region region;

    @SerializedName("remarks")
    private final String remarks;

    @SerializedName("shippingAddress")
    private final Boolean shippingAddress;

    @SerializedName("streetName")
    private final String streetName;

    @SerializedName("streetNumber")
    private final String streetNumber;

    @SerializedName("taxAdministration")
    private final String taxAdministration;

    @SerializedName("taxNumber")
    private final String taxNumber;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("titleCode")
    private final String titleCode;

    @SerializedName("town")
    private final String town;

    @SerializedName("valid")
    private final Boolean valid;

    @SerializedName("vatNumber")
    private final String vatNumber;

    @SerializedName("visibleInAddressBook")
    private final Boolean visibleInAddressBook;

    /* JADX INFO: compiled from: Address.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Address> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Address createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean bool;
            Gender genderCreateFromParcel;
            Boolean boolValueOf4;
            Gender gender;
            Region regionCreateFromParcel;
            Boolean boolValueOf5;
            Boolean bool2;
            Boolean boolValueOf6;
            Boolean boolValueOf7;
            Region region;
            Object objCreateFromParcel;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Country countryCreateFromParcel = parcel.readInt() == 0 ? null : Country.CREATOR.createFromParcel(parcel);
            Boolean bool3 = boolValueOf2;
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string12 = parcel.readString();
            Boolean bool4 = boolValueOf3;
            String string13 = parcel.readString();
            String string14 = parcel.readString();
            AddressFeatures addressFeaturesCreateFromParcel = parcel.readInt() == 0 ? null : AddressFeatures.CREATOR.createFromParcel(parcel);
            String string15 = parcel.readString();
            String string16 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = boolValueOf;
                genderCreateFromParcel = null;
            } else {
                bool = boolValueOf;
                genderCreateFromParcel = Gender.CREATOR.createFromParcel(parcel);
            }
            Gender gender2 = genderCreateFromParcel;
            String string17 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            String string18 = parcel.readString();
            Boolean bool5 = bool;
            Boolean bool6 = boolValueOf4;
            String string19 = parcel.readString();
            String string20 = parcel.readString();
            String string21 = parcel.readString();
            String string22 = parcel.readString();
            String string23 = parcel.readString();
            String string24 = parcel.readString();
            String string25 = parcel.readString();
            String string26 = parcel.readString();
            String string27 = parcel.readString();
            String string28 = parcel.readString();
            String string29 = parcel.readString();
            String string30 = parcel.readString();
            String string31 = parcel.readString();
            if (parcel.readInt() == 0) {
                gender = gender2;
                regionCreateFromParcel = null;
            } else {
                gender = gender2;
                regionCreateFromParcel = Region.CREATOR.createFromParcel(parcel);
            }
            Region region2 = regionCreateFromParcel;
            String string32 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf5 = null;
                bool2 = null;
            } else {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
                bool2 = null;
            }
            String string33 = parcel.readString();
            Gender gender3 = gender;
            Boolean bool7 = boolValueOf5;
            String string34 = parcel.readString();
            Boolean bool8 = bool2;
            String string35 = parcel.readString();
            boolean z11 = false;
            String string36 = parcel.readString();
            String string37 = parcel.readString();
            if (parcel.readInt() == 0) {
                boolValueOf6 = bool8;
                boolValueOf7 = boolValueOf6;
            } else {
                boolValueOf6 = Boolean.valueOf(parcel.readInt() != 0);
                boolValueOf7 = bool8;
            }
            String string38 = parcel.readString();
            if (parcel.readInt() == 0) {
                region = region2;
                objCreateFromParcel = boolValueOf7;
            } else {
                region = region2;
                objCreateFromParcel = AddressQuality.CREATOR.createFromParcel(parcel);
            }
            AddressQuality addressQuality = (AddressQuality) objCreateFromParcel;
            if (parcel.readInt() != 0) {
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                boolValueOf7 = Boolean.valueOf(z11);
            }
            return new Address(bool5, string, string2, string3, string4, string5, string6, string7, string8, string9, bool3, countryCreateFromParcel, string10, string11, bool4, string12, string13, string14, addressFeaturesCreateFromParcel, string15, string16, gender3, string17, bool6, string18, string19, string20, string21, string22, string23, string24, string25, string26, string27, string28, string29, string30, string31, region, string32, bool7, string33, string34, string35, string36, string37, boolValueOf6, string38, addressQuality, boolValueOf7);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Address[] newArray(int i11) {
            return new Address[i11];
        }
    }

    public Address() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 262143, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getBillingAddress() {
        return this.billingAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getIban() {
        return this.iban;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final Boolean getContactAddress() {
        return this.contactAddress;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Country getCountry() {
        return this.country;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCounty() {
        return this.county;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Boolean getDefaultAddress() {
        return this.defaultAddress;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getDistrict() {
        return this.district;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getNeighborhood() {
        return this.neighborhood;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final AddressFeatures getFeatures() {
        return this.features;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBuilding() {
        return this.building;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final Gender getGender() {
        return this.gender;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final Boolean getIsPhoneValidated() {
        return this.isPhoneValidated;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getJobTitle() {
        return this.jobTitle;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getLastPersonalCodeUpdate() {
        return this.lastPersonalCodeUpdate;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getLine1() {
        return this.line1;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getLine2() {
        return this.line2;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCellphone() {
        return this.cellphone;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getLine3() {
        return this.line3;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final String getPersonalCode() {
        return this.personalCode;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getPhoneVerificationSessionId() {
        return this.phoneVerificationSessionId;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final String getPobox() {
        return this.pobox;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final String getPostalCode() {
        return this.postalCode;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final String getProvince() {
        return this.province;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final Region getRegion() {
        return this.region;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCompanyName() {
        return this.companyName;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final String getRemarks() {
        return this.remarks;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final Boolean getShippingAddress() {
        return this.shippingAddress;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final String getStreetName() {
        return this.streetName;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final String getStreetNumber() {
        return this.streetNumber;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final String getTitleCode() {
        return this.titleCode;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final String getTown() {
        return this.town;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final Boolean getVisibleInAddressBook() {
        return this.visibleInAddressBook;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final String getAddressType() {
        return this.addressType;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final AddressQuality getQuality() {
        return this.quality;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCompanyCode() {
        return this.companyCode;
    }

    /* JADX INFO: renamed from: component50, reason: from getter */
    public final Boolean getValid() {
        return this.valid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTaxNumber() {
        return this.taxNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getVatNumber() {
        return this.vatNumber;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getTaxAdministration() {
        return this.taxAdministration;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getBankName() {
        return this.bankName;
    }

    public final Address copy(Boolean billingAddress, String building, String cellphone, String companyName, String companyCode, String taxNumber, String vatNumber, String taxAdministration, String bankName, String iban, Boolean contactAddress, Country country, String county, String dateOfBirth, Boolean defaultAddress, String district, String neighborhood, String email, AddressFeatures features, String firstName, String formattedAddress, Gender gender, String id2, Boolean isPhoneValidated, String jobTitle, String lastName, String lastPersonalCodeUpdate, String line1, String line2, String line3, String middleName, String mobileNumber, String personalCode, String phone, String phoneVerificationSessionId, String pobox, String postalCode, String province, Region region, String remarks, Boolean shippingAddress, String streetName, String streetNumber, String title, String titleCode, String town, Boolean visibleInAddressBook, String addressType, AddressQuality quality, Boolean valid) {
        return new Address(billingAddress, building, cellphone, companyName, companyCode, taxNumber, vatNumber, taxAdministration, bankName, iban, contactAddress, country, county, dateOfBirth, defaultAddress, district, neighborhood, email, features, firstName, formattedAddress, gender, id2, isPhoneValidated, jobTitle, lastName, lastPersonalCodeUpdate, line1, line2, line3, middleName, mobileNumber, personalCode, phone, phoneVerificationSessionId, pobox, postalCode, province, region, remarks, shippingAddress, streetName, streetNumber, title, titleCode, town, visibleInAddressBook, addressType, quality, valid);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Address)) {
            return false;
        }
        Address address = (Address) other;
        return s.e(this.billingAddress, address.billingAddress) && s.e(this.building, address.building) && s.e(this.cellphone, address.cellphone) && s.e(this.companyName, address.companyName) && s.e(this.companyCode, address.companyCode) && s.e(this.taxNumber, address.taxNumber) && s.e(this.vatNumber, address.vatNumber) && s.e(this.taxAdministration, address.taxAdministration) && s.e(this.bankName, address.bankName) && s.e(this.iban, address.iban) && s.e(this.contactAddress, address.contactAddress) && s.e(this.country, address.country) && s.e(this.county, address.county) && s.e(this.dateOfBirth, address.dateOfBirth) && s.e(this.defaultAddress, address.defaultAddress) && s.e(this.district, address.district) && s.e(this.neighborhood, address.neighborhood) && s.e(this.email, address.email) && s.e(this.features, address.features) && s.e(this.firstName, address.firstName) && s.e(this.formattedAddress, address.formattedAddress) && this.gender == address.gender && s.e(this.id, address.id) && s.e(this.isPhoneValidated, address.isPhoneValidated) && s.e(this.jobTitle, address.jobTitle) && s.e(this.lastName, address.lastName) && s.e(this.lastPersonalCodeUpdate, address.lastPersonalCodeUpdate) && s.e(this.line1, address.line1) && s.e(this.line2, address.line2) && s.e(this.line3, address.line3) && s.e(this.middleName, address.middleName) && s.e(this.mobileNumber, address.mobileNumber) && s.e(this.personalCode, address.personalCode) && s.e(this.phone, address.phone) && s.e(this.phoneVerificationSessionId, address.phoneVerificationSessionId) && s.e(this.pobox, address.pobox) && s.e(this.postalCode, address.postalCode) && s.e(this.province, address.province) && s.e(this.region, address.region) && s.e(this.remarks, address.remarks) && s.e(this.shippingAddress, address.shippingAddress) && s.e(this.streetName, address.streetName) && s.e(this.streetNumber, address.streetNumber) && s.e(this.title, address.title) && s.e(this.titleCode, address.titleCode) && s.e(this.town, address.town) && s.e(this.visibleInAddressBook, address.visibleInAddressBook) && s.e(this.addressType, address.addressType) && s.e(this.quality, address.quality) && s.e(this.valid, address.valid);
    }

    public final String getAddressType() {
        return this.addressType;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final Boolean getBillingAddress() {
        return this.billingAddress;
    }

    public final String getBuilding() {
        return this.building;
    }

    public final String getCellphone() {
        return this.cellphone;
    }

    public final String getCompanyCode() {
        return this.companyCode;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final Boolean getContactAddress() {
        return this.contactAddress;
    }

    public final Country getCountry() {
        return this.country;
    }

    public final String getCounty() {
        return this.county;
    }

    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final Boolean getDefaultAddress() {
        return this.defaultAddress;
    }

    public final String getDistrict() {
        return this.district;
    }

    public final String getEmail() {
        return this.email;
    }

    public final AddressFeatures getFeatures() {
        return this.features;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final String getFormattedAddress() {
        return this.formattedAddress;
    }

    public final Gender getGender() {
        return this.gender;
    }

    public final String getIban() {
        return this.iban;
    }

    public final String getId() {
        return this.id;
    }

    public final String getJobTitle() {
        return this.jobTitle;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final String getLastPersonalCodeUpdate() {
        return this.lastPersonalCodeUpdate;
    }

    public final String getLine1() {
        return this.line1;
    }

    public final String getLine2() {
        return this.line2;
    }

    public final String getLine3() {
        return this.line3;
    }

    public final String getMiddleName() {
        return this.middleName;
    }

    public final String getMobileNumber() {
        return this.mobileNumber;
    }

    public final String getNeighborhood() {
        return this.neighborhood;
    }

    public final String getPersonalCode() {
        return this.personalCode;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getPhoneVerificationSessionId() {
        return this.phoneVerificationSessionId;
    }

    public final String getPobox() {
        return this.pobox;
    }

    public final String getPostalCode() {
        return this.postalCode;
    }

    public final String getProvince() {
        return this.province;
    }

    public final AddressQuality getQuality() {
        return this.quality;
    }

    public final Region getRegion() {
        return this.region;
    }

    public final String getRemarks() {
        return this.remarks;
    }

    public final Boolean getShippingAddress() {
        return this.shippingAddress;
    }

    public final String getStreetName() {
        return this.streetName;
    }

    public final String getStreetNumber() {
        return this.streetNumber;
    }

    public final String getTaxAdministration() {
        return this.taxAdministration;
    }

    public final String getTaxNumber() {
        return this.taxNumber;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleCode() {
        return this.titleCode;
    }

    public final String getTown() {
        return this.town;
    }

    public final Boolean getValid() {
        return this.valid;
    }

    public final String getVatNumber() {
        return this.vatNumber;
    }

    public final Boolean getVisibleInAddressBook() {
        return this.visibleInAddressBook;
    }

    public int hashCode() {
        Boolean bool = this.billingAddress;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.building;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cellphone;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.companyName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.companyCode;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.taxNumber;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.vatNumber;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.taxAdministration;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.bankName;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.iban;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Boolean bool2 = this.contactAddress;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Country country = this.country;
        int iHashCode12 = (iHashCode11 + (country == null ? 0 : country.hashCode())) * 31;
        String str10 = this.county;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.dateOfBirth;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool3 = this.defaultAddress;
        int iHashCode15 = (iHashCode14 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str12 = this.district;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.neighborhood;
        int iHashCode17 = (iHashCode16 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.email;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        AddressFeatures addressFeatures = this.features;
        int iHashCode19 = (iHashCode18 + (addressFeatures == null ? 0 : addressFeatures.hashCode())) * 31;
        String str15 = this.firstName;
        int iHashCode20 = (iHashCode19 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.formattedAddress;
        int iHashCode21 = (iHashCode20 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Gender gender = this.gender;
        int iHashCode22 = (iHashCode21 + (gender == null ? 0 : gender.hashCode())) * 31;
        String str17 = this.id;
        int iHashCode23 = (iHashCode22 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool4 = this.isPhoneValidated;
        int iHashCode24 = (iHashCode23 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str18 = this.jobTitle;
        int iHashCode25 = (iHashCode24 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.lastName;
        int iHashCode26 = (iHashCode25 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.lastPersonalCodeUpdate;
        int iHashCode27 = (iHashCode26 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.line1;
        int iHashCode28 = (iHashCode27 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.line2;
        int iHashCode29 = (iHashCode28 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.line3;
        int iHashCode30 = (iHashCode29 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.middleName;
        int iHashCode31 = (iHashCode30 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.mobileNumber;
        int iHashCode32 = (iHashCode31 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.personalCode;
        int iHashCode33 = (iHashCode32 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.phone;
        int iHashCode34 = (iHashCode33 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.phoneVerificationSessionId;
        int iHashCode35 = (iHashCode34 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.pobox;
        int iHashCode36 = (iHashCode35 + (str29 == null ? 0 : str29.hashCode())) * 31;
        String str30 = this.postalCode;
        int iHashCode37 = (iHashCode36 + (str30 == null ? 0 : str30.hashCode())) * 31;
        String str31 = this.province;
        int iHashCode38 = (iHashCode37 + (str31 == null ? 0 : str31.hashCode())) * 31;
        Region region = this.region;
        int iHashCode39 = (iHashCode38 + (region == null ? 0 : region.hashCode())) * 31;
        String str32 = this.remarks;
        int iHashCode40 = (iHashCode39 + (str32 == null ? 0 : str32.hashCode())) * 31;
        Boolean bool5 = this.shippingAddress;
        int iHashCode41 = (iHashCode40 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        String str33 = this.streetName;
        int iHashCode42 = (iHashCode41 + (str33 == null ? 0 : str33.hashCode())) * 31;
        String str34 = this.streetNumber;
        int iHashCode43 = (iHashCode42 + (str34 == null ? 0 : str34.hashCode())) * 31;
        String str35 = this.title;
        int iHashCode44 = (iHashCode43 + (str35 == null ? 0 : str35.hashCode())) * 31;
        String str36 = this.titleCode;
        int iHashCode45 = (iHashCode44 + (str36 == null ? 0 : str36.hashCode())) * 31;
        String str37 = this.town;
        int iHashCode46 = (iHashCode45 + (str37 == null ? 0 : str37.hashCode())) * 31;
        Boolean bool6 = this.visibleInAddressBook;
        int iHashCode47 = (iHashCode46 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str38 = this.addressType;
        int iHashCode48 = (iHashCode47 + (str38 == null ? 0 : str38.hashCode())) * 31;
        AddressQuality addressQuality = this.quality;
        int iHashCode49 = (iHashCode48 + (addressQuality == null ? 0 : addressQuality.hashCode())) * 31;
        Boolean bool7 = this.valid;
        return iHashCode49 + (bool7 != null ? bool7.hashCode() : 0);
    }

    public final Boolean isPhoneValidated() {
        return this.isPhoneValidated;
    }

    public String toString() {
        return "Address(billingAddress=" + this.billingAddress + ", building=" + this.building + ", cellphone=" + this.cellphone + ", companyName=" + this.companyName + ", companyCode=" + this.companyCode + ", taxNumber=" + this.taxNumber + ", vatNumber=" + this.vatNumber + ", taxAdministration=" + this.taxAdministration + ", bankName=" + this.bankName + ", iban=" + this.iban + ", contactAddress=" + this.contactAddress + ", country=" + this.country + ", county=" + this.county + ", dateOfBirth=" + this.dateOfBirth + ", defaultAddress=" + this.defaultAddress + ", district=" + this.district + ", neighborhood=" + this.neighborhood + ", email=" + this.email + ", features=" + this.features + ", firstName=" + this.firstName + ", formattedAddress=" + this.formattedAddress + ", gender=" + this.gender + ", id=" + this.id + ", isPhoneValidated=" + this.isPhoneValidated + ", jobTitle=" + this.jobTitle + ", lastName=" + this.lastName + ", lastPersonalCodeUpdate=" + this.lastPersonalCodeUpdate + ", line1=" + this.line1 + ", line2=" + this.line2 + ", line3=" + this.line3 + ", middleName=" + this.middleName + ", mobileNumber=" + this.mobileNumber + ", personalCode=" + this.personalCode + ", phone=" + this.phone + ", phoneVerificationSessionId=" + this.phoneVerificationSessionId + ", pobox=" + this.pobox + ", postalCode=" + this.postalCode + ", province=" + this.province + ", region=" + this.region + ", remarks=" + this.remarks + ", shippingAddress=" + this.shippingAddress + ", streetName=" + this.streetName + ", streetNumber=" + this.streetNumber + ", title=" + this.title + ", titleCode=" + this.titleCode + ", town=" + this.town + ", visibleInAddressBook=" + this.visibleInAddressBook + ", addressType=" + this.addressType + ", quality=" + this.quality + ", valid=" + this.valid + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Boolean bool = this.billingAddress;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.building);
        dest.writeString(this.cellphone);
        dest.writeString(this.companyName);
        dest.writeString(this.companyCode);
        dest.writeString(this.taxNumber);
        dest.writeString(this.vatNumber);
        dest.writeString(this.taxAdministration);
        dest.writeString(this.bankName);
        dest.writeString(this.iban);
        Boolean bool2 = this.contactAddress;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Country country = this.country;
        if (country == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            country.writeToParcel(dest, flags);
        }
        dest.writeString(this.county);
        dest.writeString(this.dateOfBirth);
        Boolean bool3 = this.defaultAddress;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.district);
        dest.writeString(this.neighborhood);
        dest.writeString(this.email);
        AddressFeatures addressFeatures = this.features;
        if (addressFeatures == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            addressFeatures.writeToParcel(dest, flags);
        }
        dest.writeString(this.firstName);
        dest.writeString(this.formattedAddress);
        Gender gender = this.gender;
        if (gender == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            gender.writeToParcel(dest, flags);
        }
        dest.writeString(this.id);
        Boolean bool4 = this.isPhoneValidated;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.jobTitle);
        dest.writeString(this.lastName);
        dest.writeString(this.lastPersonalCodeUpdate);
        dest.writeString(this.line1);
        dest.writeString(this.line2);
        dest.writeString(this.line3);
        dest.writeString(this.middleName);
        dest.writeString(this.mobileNumber);
        dest.writeString(this.personalCode);
        dest.writeString(this.phone);
        dest.writeString(this.phoneVerificationSessionId);
        dest.writeString(this.pobox);
        dest.writeString(this.postalCode);
        dest.writeString(this.province);
        Region region = this.region;
        if (region == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            region.writeToParcel(dest, flags);
        }
        dest.writeString(this.remarks);
        Boolean bool5 = this.shippingAddress;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.streetName);
        dest.writeString(this.streetNumber);
        dest.writeString(this.title);
        dest.writeString(this.titleCode);
        dest.writeString(this.town);
        Boolean bool6 = this.visibleInAddressBook;
        if (bool6 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool6.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.addressType);
        AddressQuality addressQuality = this.quality;
        if (addressQuality == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            addressQuality.writeToParcel(dest, flags);
        }
        Boolean bool7 = this.valid;
        if (bool7 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool7.booleanValue() ? 1 : 0);
        }
    }

    public Address(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool2, Country country, String str10, String str11, Boolean bool3, String str12, String str13, String str14, AddressFeatures addressFeatures, String str15, String str16, Gender gender, String str17, Boolean bool4, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, Region region, String str32, Boolean bool5, String str33, String str34, String str35, String str36, String str37, Boolean bool6, String str38, AddressQuality addressQuality, Boolean bool7) {
        this.billingAddress = bool;
        this.building = str;
        this.cellphone = str2;
        this.companyName = str3;
        this.companyCode = str4;
        this.taxNumber = str5;
        this.vatNumber = str6;
        this.taxAdministration = str7;
        this.bankName = str8;
        this.iban = str9;
        this.contactAddress = bool2;
        this.country = country;
        this.county = str10;
        this.dateOfBirth = str11;
        this.defaultAddress = bool3;
        this.district = str12;
        this.neighborhood = str13;
        this.email = str14;
        this.features = addressFeatures;
        this.firstName = str15;
        this.formattedAddress = str16;
        this.gender = gender;
        this.id = str17;
        this.isPhoneValidated = bool4;
        this.jobTitle = str18;
        this.lastName = str19;
        this.lastPersonalCodeUpdate = str20;
        this.line1 = str21;
        this.line2 = str22;
        this.line3 = str23;
        this.middleName = str24;
        this.mobileNumber = str25;
        this.personalCode = str26;
        this.phone = str27;
        this.phoneVerificationSessionId = str28;
        this.pobox = str29;
        this.postalCode = str30;
        this.province = str31;
        this.region = region;
        this.remarks = str32;
        this.shippingAddress = bool5;
        this.streetName = str33;
        this.streetNumber = str34;
        this.title = str35;
        this.titleCode = str36;
        this.town = str37;
        this.visibleInAddressBook = bool6;
        this.addressType = str38;
        this.quality = addressQuality;
        this.valid = bool7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Address(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Boolean bool2, Country country, String str10, String str11, Boolean bool3, String str12, String str13, String str14, AddressFeatures addressFeatures, String str15, String str16, Gender gender, String str17, Boolean bool4, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, String str30, String str31, Region region, String str32, Boolean bool5, String str33, String str34, String str35, String str36, String str37, Boolean bool6, String str38, AddressQuality addressQuality, Boolean bool7, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        Boolean bool8 = (i11 & 1) != 0 ? null : bool;
        this(bool8, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3, (i11 & 16) != 0 ? null : str4, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) != 0 ? null : str7, (i11 & 256) != 0 ? null : str8, (i11 & 512) != 0 ? null : str9, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : bool2, (i11 & 2048) != 0 ? null : country, (i11 & 4096) != 0 ? null : str10, (i11 & 8192) != 0 ? null : str11, (i11 & 16384) != 0 ? null : bool3, (i11 & 32768) != 0 ? null : str12, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str13, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : str14, (i11 & 262144) != 0 ? null : addressFeatures, (i11 & 524288) != 0 ? null : str15, (i11 & 1048576) != 0 ? null : str16, (i11 & 2097152) != 0 ? null : gender, (i11 & 4194304) != 0 ? null : str17, (i11 & 8388608) != 0 ? null : bool4, (i11 & 16777216) != 0 ? null : str18, (i11 & 33554432) != 0 ? null : str19, (i11 & 67108864) != 0 ? null : str20, (i11 & 134217728) != 0 ? null : str21, (i11 & 268435456) != 0 ? null : str22, (i11 & 536870912) != 0 ? null : str23, (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? null : str24, (i11 & Integer.MIN_VALUE) != 0 ? null : str25, (i12 & 1) != 0 ? null : str26, (i12 & 2) != 0 ? null : str27, (i12 & 4) != 0 ? null : str28, (i12 & 8) != 0 ? null : str29, (i12 & 16) != 0 ? null : str30, (i12 & 32) != 0 ? null : str31, (i12 & 64) != 0 ? null : region, (i12 & 128) != 0 ? null : str32, (i12 & 256) != 0 ? null : bool5, (i12 & 512) != 0 ? null : str33, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str34, (i12 & 2048) != 0 ? null : str35, (i12 & 4096) != 0 ? null : str36, (i12 & 8192) != 0 ? null : str37, (i12 & 16384) != 0 ? null : bool6, (i12 & 32768) != 0 ? null : str38, (i12 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : addressQuality, (i12 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : bool7);
    }
}
