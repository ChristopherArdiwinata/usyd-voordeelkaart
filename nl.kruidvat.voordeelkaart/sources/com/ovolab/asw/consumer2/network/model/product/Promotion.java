package com.ovolab.asw.consumer2.network.model.product;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.ImageResource;
import com.ovolab.asw.consumer2.network.model.Price;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Promotion.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0010\u0000\n\u0002\b4\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0003\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0007\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+\u0012\n\b\u0002\u00100\u001a\u0004\u0018\u00010/\u0012\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b3\u00104J\u001d\u00109\u001a\u0002082\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u00020\u0018¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0018¢\u0006\u0004\b;\u0010<J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010>J\u0012\u0010?\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0012\u0010A\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bA\u0010@J\u0018\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bB\u0010CJ\u0012\u0010D\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bD\u0010@J\u0012\u0010E\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bE\u0010FJ\u0012\u0010G\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bG\u0010@J\u0018\u0010H\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bH\u0010CJ\u0018\u0010I\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bI\u0010CJ\u0012\u0010J\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bJ\u0010@J\u0012\u0010K\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bK\u0010@J\u0012\u0010L\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\bN\u0010MJ\u0012\u0010O\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bO\u0010@J\u0012\u0010P\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\bP\u0010QJ\u0012\u0010R\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bR\u0010SJ\u0012\u0010T\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bT\u0010@J\u0012\u0010U\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bW\u0010@J\u0018\u0010X\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\bX\u0010CJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bY\u0010@J\u0012\u0010Z\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bZ\u0010@J\u0012\u0010[\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b[\u0010@J\u0012\u0010\\\u001a\u0004\u0018\u00010\"HÆ\u0003¢\u0006\u0004\b\\\u0010]J\u0012\u0010^\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b^\u0010@J\u0018\u0010_\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b_\u0010CJ\u0012\u0010`\u001a\u0004\u0018\u00010'HÆ\u0003¢\u0006\u0004\b`\u0010aJ\u0012\u0010b\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\bb\u0010cJ\u0012\u0010d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\bd\u0010FJ\u0012\u0010e\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0004\be\u0010fJ\u0012\u0010g\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bg\u0010@J\u0012\u0010h\u001a\u0004\u0018\u00010+HÆ\u0003¢\u0006\u0004\bh\u0010fJ\u0012\u0010i\u001a\u0004\u0018\u00010/HÆ\u0003¢\u0006\u0004\bi\u0010jJ\u0012\u0010k\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bk\u0010@J\u0012\u0010l\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\bl\u0010@JÒ\u0003\u0010m\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00072\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00072\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010.\u001a\u0004\u0018\u00010+2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\bm\u0010nJ\u0010\u0010o\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\bo\u0010@J\u0010\u0010p\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\bp\u0010<J\u001a\u0010s\u001a\u00020\n2\b\u0010r\u001a\u0004\u0018\u00010qHÖ\u0003¢\u0006\u0004\bs\u0010tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010u\u001a\u0004\bv\u0010>R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010w\u001a\u0004\bx\u0010@R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010w\u001a\u0004\by\u0010@R\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010z\u001a\u0004\b{\u0010CR\u001c\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010w\u001a\u0004\b|\u0010@R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010}\u001a\u0004\b~\u0010FR\u001c\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010w\u001a\u0004\b\u007f\u0010@R#\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\r\u0010z\u001a\u0005\b\u0080\u0001\u0010CR#\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u000f\u0010z\u001a\u0005\b\u0081\u0001\u0010CR\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0010\u0010w\u001a\u0005\b\u0082\u0001\u0010@R\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0011\u0010w\u001a\u0005\b\u0083\u0001\u0010@R\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0013\u0010\u0084\u0001\u001a\u0005\b\u0085\u0001\u0010MR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0014\u0010\u0084\u0001\u001a\u0005\b\u0086\u0001\u0010MR\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u0015\u0010w\u001a\u0005\b\u0087\u0001\u0010@R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0017\u0010\u0088\u0001\u001a\u0005\b\u0089\u0001\u0010QR\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u0019\u0010\u008a\u0001\u001a\u0005\b\u008b\u0001\u0010SR\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001a\u0010w\u001a\u0005\b\u008c\u0001\u0010@R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b\u001b\u0010\u008d\u0001\u001a\u0005\b\u008e\u0001\u0010VR\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001c\u0010w\u001a\u0005\b\u008f\u0001\u0010@R#\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001e\u0010z\u001a\u0005\b\u0090\u0001\u0010CR\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001f\u0010w\u001a\u0005\b\u0091\u0001\u0010@R\u001d\u0010 \u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b \u0010w\u001a\u0005\b\u0092\u0001\u0010@R\u001d\u0010!\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b!\u0010w\u001a\u0005\b\u0093\u0001\u0010@R\u001e\u0010#\u001a\u0004\u0018\u00010\"8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b#\u0010\u0094\u0001\u001a\u0005\b\u0095\u0001\u0010]R\u001d\u0010$\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b$\u0010w\u001a\u0005\b\u0096\u0001\u0010@R#\u0010&\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\r\n\u0004\b&\u0010z\u001a\u0005\b\u0097\u0001\u0010CR\u001e\u0010(\u001a\u0004\u0018\u00010'8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b(\u0010\u0098\u0001\u001a\u0005\b\u0099\u0001\u0010aR\u001e\u0010)\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b)\u0010\u009a\u0001\u001a\u0005\b\u009b\u0001\u0010cR\u001d\u0010*\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b*\u0010}\u001a\u0005\b\u009c\u0001\u0010FR\u001e\u0010,\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b,\u0010\u009d\u0001\u001a\u0005\b\u009e\u0001\u0010fR\u001d\u0010-\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b-\u0010w\u001a\u0005\b\u009f\u0001\u0010@R\u001e\u0010.\u001a\u0004\u0018\u00010+8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b.\u0010\u009d\u0001\u001a\u0005\b \u0001\u0010fR\u001e\u00100\u001a\u0004\u0018\u00010/8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b0\u0010¡\u0001\u001a\u0005\b¢\u0001\u0010jR\u001d\u00101\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b1\u0010w\u001a\u0005\b£\u0001\u0010@R\u001d\u00102\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\r\n\u0004\b2\u0010w\u001a\u0005\b¤\u0001\u0010@¨\u0006¥\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "Landroid/os/Parcelable;", "Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "badge", "", "bannerContent", "code", "", "couldFireMessages", OTUXParamsKeys.OT_UX_DESCRIPTION, "", "enabled", "endDate", "firedMessage", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "images", "legalCaveatText", "longDescription", "Lcom/ovolab/asw/consumer2/network/model/Price;", "minimumPurchaseAmount", "multiRewardValue", "name", "", "pointsForRedemption", "", "priority", "proGroupId", "productBanner", "promoCode", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "promotedProducts", "promotionCategoryId", "promotionDetailsDescription", "promotionGroup", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;", "promotionType", "promotionUrl", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionRestriction;", "restrictions", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "reward", "rewardProduct", "shop4Nop", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;", "simplifiedTag", "startDate", "tag", "Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;", "targetPopulationType", "targetUrl", OTUXParamsKeys.OT_UX_TITLE, "<init>", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;Ljava/lang/String;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "()Ljava/lang/Boolean;", "component7", "component8", "component9", "component10", "component11", "component12", "()Lcom/ovolab/asw/consumer2/network/model/Price;", "component13", "component14", "component15", "()Ljava/lang/Double;", "component16", "()Ljava/lang/Integer;", "component17", "component18", "()Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "component19", "component20", "component21", "component22", "component23", "component24", "()Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;", "component25", "component26", "component27", "()Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "component28", "()Lcom/ovolab/asw/consumer2/network/model/product/Product;", "component29", "component30", "()Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;", "component31", "component32", "component33", "()Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;", "component34", "component35", "copy", "(Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/Price;Lcom/ovolab/asw/consumer2/network/model/Price;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Integer;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/ImageResource;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;Ljava/lang/String;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;Lcom/ovolab/asw/consumer2/network/model/product/Product;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/product/Promotion;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/ovolab/asw/consumer2/network/model/product/ProductBadge;", "getBadge", "Ljava/lang/String;", "getBannerContent", "getCode", "Ljava/util/List;", "getCouldFireMessages", "getDescription", "Ljava/lang/Boolean;", "getEnabled", "getEndDate", "getFiredMessage", "getImages", "getLegalCaveatText", "getLongDescription", "Lcom/ovolab/asw/consumer2/network/model/Price;", "getMinimumPurchaseAmount", "getMultiRewardValue", "getName", "Ljava/lang/Double;", "getPointsForRedemption", "Ljava/lang/Integer;", "getPriority", "getProGroupId", "Lcom/ovolab/asw/consumer2/network/model/ImageResource;", "getProductBanner", "getPromoCode", "getPromotedProducts", "getPromotionCategoryId", "getPromotionDetailsDescription", "getPromotionGroup", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionType;", "getPromotionType", "getPromotionUrl", "getRestrictions", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionReward;", "getReward", "Lcom/ovolab/asw/consumer2/network/model/product/Product;", "getRewardProduct", "getShop4Nop", "Lcom/ovolab/asw/consumer2/network/model/product/PromotionTag;", "getSimplifiedTag", "getStartDate", "getTag", "Lcom/ovolab/asw/consumer2/network/model/product/TargetPopulationType;", "getTargetPopulationType", "getTargetUrl", "getTitle", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Promotion implements Parcelable {
    public static final Parcelable.Creator<Promotion> CREATOR = new Creator();

    @SerializedName("badge")
    private final ProductBadge badge;

    @SerializedName("bannerContent")
    private final String bannerContent;

    @SerializedName("code")
    private final String code;

    @SerializedName("couldFireMessages")
    private final List<String> couldFireMessages;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("enabled")
    private final Boolean enabled;

    @SerializedName("endDate")
    private final String endDate;

    @SerializedName("firedMessage")
    private final List<String> firedMessage;

    @SerializedName("images")
    private final List<ImageResource> images;

    @SerializedName("legalCaveatText")
    private final String legalCaveatText;

    @SerializedName("longDescription")
    private final String longDescription;

    @SerializedName("minimumPurchaseAmount")
    private final Price minimumPurchaseAmount;

    @SerializedName("multiRewardValue")
    private final Price multiRewardValue;

    @SerializedName("name")
    private final String name;

    @SerializedName("pointsForRedemption")
    private final Double pointsForRedemption;

    @SerializedName("priority")
    private final Integer priority;

    @SerializedName("proGroupId")
    private final String proGroupId;

    @SerializedName("productBanner")
    private final ImageResource productBanner;

    @SerializedName("promoCode")
    private final String promoCode;

    @SerializedName("promotedProducts")
    private final List<Product> promotedProducts;

    @SerializedName("promotionCategoryId")
    private final String promotionCategoryId;

    @SerializedName("promotionDetailsDescription")
    private final String promotionDetailsDescription;

    @SerializedName("promotionGroup")
    private final String promotionGroup;

    @SerializedName("promotionType")
    private final PromotionType promotionType;

    @SerializedName("promotionUrl")
    private final String promotionUrl;

    @SerializedName("restrictions")
    private final List<PromotionRestriction> restrictions;

    @SerializedName("reward")
    private final PromotionReward reward;

    @SerializedName("rewardProduct")
    private final Product rewardProduct;

    @SerializedName("shop4Nop")
    private final Boolean shop4Nop;

    @SerializedName("simplifiedTag")
    private final PromotionTag simplifiedTag;

    @SerializedName("startDate")
    private final String startDate;

    @SerializedName("tag")
    private final PromotionTag tag;

    @SerializedName("targetPopulationType")
    private final TargetPopulationType targetPopulationType;

    @SerializedName("targetUrl")
    private final String targetUrl;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    /* JADX INFO: compiled from: Promotion.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Promotion> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Promotion createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Price price;
            Boolean bool;
            ArrayList arrayList3;
            PromotionType promotionTypeCreateFromParcel;
            PromotionType promotionType;
            Price price2;
            ArrayList arrayList4;
            ImageResource imageResource;
            PromotionReward promotionReward;
            PromotionTag promotionTagCreateFromParcel;
            s.i(parcel, "parcel");
            ProductBadge productBadgeCreateFromParcel = parcel.readInt() == 0 ? null : ProductBadge.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string3 = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            String string4 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList5.add(ImageResource.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList5;
            }
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            Price priceCreateFromParcel = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            Price priceCreateFromParcel2 = parcel.readInt() == 0 ? null : Price.CREATOR.createFromParcel(parcel);
            String string7 = parcel.readString();
            Double dValueOf = parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble());
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            String string8 = parcel.readString();
            ImageResource imageResourceCreateFromParcel = parcel.readInt() == 0 ? null : ImageResource.CREATOR.createFromParcel(parcel);
            String string9 = parcel.readString();
            if (parcel.readInt() == 0) {
                bool = boolValueOf;
                price = priceCreateFromParcel2;
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                Boolean bool2 = boolValueOf;
                arrayList2 = new ArrayList(i13);
                price = priceCreateFromParcel2;
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList2.add(Product.CREATOR.createFromParcel(parcel));
                }
                bool = bool2;
            }
            String string10 = parcel.readString();
            Price price3 = price;
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList3 = arrayList2;
                promotionTypeCreateFromParcel = null;
            } else {
                arrayList3 = arrayList2;
                promotionTypeCreateFromParcel = PromotionType.CREATOR.createFromParcel(parcel);
            }
            PromotionType promotionType2 = promotionTypeCreateFromParcel;
            String string13 = parcel.readString();
            if (parcel.readInt() == 0) {
                promotionType = promotionType2;
                price2 = price3;
                imageResource = imageResourceCreateFromParcel;
                arrayList4 = null;
            } else {
                promotionType = promotionType2;
                int i15 = parcel.readInt();
                price2 = price3;
                arrayList4 = new ArrayList(i15);
                imageResource = imageResourceCreateFromParcel;
                int i16 = 0;
                while (i16 != i15) {
                    arrayList4.add(PromotionRestriction.CREATOR.createFromParcel(parcel));
                    i16++;
                    i15 = i15;
                }
            }
            PromotionReward promotionRewardCreateFromParcel = parcel.readInt() == 0 ? null : PromotionReward.CREATOR.createFromParcel(parcel);
            Product productCreateFromParcel = parcel.readInt() == 0 ? null : Product.CREATOR.createFromParcel(parcel);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                promotionReward = promotionRewardCreateFromParcel;
                promotionTagCreateFromParcel = null;
            } else {
                promotionReward = promotionRewardCreateFromParcel;
                promotionTagCreateFromParcel = PromotionTag.CREATOR.createFromParcel(parcel);
            }
            return new Promotion(productBadgeCreateFromParcel, string, string2, arrayListCreateStringArrayList, string3, bool, string4, arrayListCreateStringArrayList2, arrayList, string5, string6, priceCreateFromParcel, price2, string7, dValueOf, numValueOf, string8, imageResource, string9, arrayList3, string10, string11, string12, promotionType, string13, arrayList4, promotionReward, productCreateFromParcel, boolValueOf2, promotionTagCreateFromParcel, parcel.readString(), parcel.readInt() == 0 ? null : PromotionTag.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : TargetPopulationType.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Promotion[] newArray(int i11) {
            return new Promotion[i11];
        }
    }

    public Promotion() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Promotion copy$default(Promotion promotion, ProductBadge productBadge, String str, String str2, List list, String str3, Boolean bool, String str4, List list2, List list3, String str5, String str6, Price price, Price price2, String str7, Double d11, Integer num, String str8, ImageResource imageResource, String str9, List list4, String str10, String str11, String str12, PromotionType promotionType, String str13, List list5, PromotionReward promotionReward, Product product, Boolean bool2, PromotionTag promotionTag, String str14, PromotionTag promotionTag2, TargetPopulationType targetPopulationType, String str15, String str16, int i11, int i12, Object obj) {
        String str17;
        String str18;
        String str19;
        List list6;
        String str20;
        String str21;
        String str22;
        PromotionType promotionType2;
        String str23;
        List list7;
        PromotionReward promotionReward2;
        Product product2;
        Boolean bool3;
        PromotionTag promotionTag3;
        String str24;
        PromotionTag promotionTag4;
        TargetPopulationType targetPopulationType2;
        Double d12;
        List list8;
        String str25;
        Boolean bool4;
        String str26;
        List list9;
        List list10;
        String str27;
        String str28;
        Price price3;
        Price price4;
        String str29;
        Integer num2;
        String str30;
        ImageResource imageResource2;
        String str31;
        String str32;
        ProductBadge productBadge2 = (i11 & 1) != 0 ? promotion.badge : productBadge;
        String str33 = (i11 & 2) != 0 ? promotion.bannerContent : str;
        String str34 = (i11 & 4) != 0 ? promotion.code : str2;
        List list11 = (i11 & 8) != 0 ? promotion.couldFireMessages : list;
        String str35 = (i11 & 16) != 0 ? promotion.description : str3;
        Boolean bool5 = (i11 & 32) != 0 ? promotion.enabled : bool;
        String str36 = (i11 & 64) != 0 ? promotion.endDate : str4;
        List list12 = (i11 & 128) != 0 ? promotion.firedMessage : list2;
        List list13 = (i11 & 256) != 0 ? promotion.images : list3;
        String str37 = (i11 & 512) != 0 ? promotion.legalCaveatText : str5;
        String str38 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? promotion.longDescription : str6;
        Price price5 = (i11 & 2048) != 0 ? promotion.minimumPurchaseAmount : price;
        Price price6 = (i11 & 4096) != 0 ? promotion.multiRewardValue : price2;
        String str39 = (i11 & 8192) != 0 ? promotion.name : str7;
        ProductBadge productBadge3 = productBadge2;
        Double d13 = (i11 & 16384) != 0 ? promotion.pointsForRedemption : d11;
        Integer num3 = (i11 & 32768) != 0 ? promotion.priority : num;
        String str40 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? promotion.proGroupId : str8;
        ImageResource imageResource3 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? promotion.productBanner : imageResource;
        String str41 = (i11 & 262144) != 0 ? promotion.promoCode : str9;
        List list14 = (i11 & 524288) != 0 ? promotion.promotedProducts : list4;
        String str42 = (i11 & 1048576) != 0 ? promotion.promotionCategoryId : str10;
        String str43 = (i11 & 2097152) != 0 ? promotion.promotionDetailsDescription : str11;
        String str44 = (i11 & 4194304) != 0 ? promotion.promotionGroup : str12;
        PromotionType promotionType3 = (i11 & 8388608) != 0 ? promotion.promotionType : promotionType;
        String str45 = (i11 & 16777216) != 0 ? promotion.promotionUrl : str13;
        List list15 = (i11 & 33554432) != 0 ? promotion.restrictions : list5;
        PromotionReward promotionReward3 = (i11 & 67108864) != 0 ? promotion.reward : promotionReward;
        Product product3 = (i11 & 134217728) != 0 ? promotion.rewardProduct : product;
        Boolean bool6 = (i11 & 268435456) != 0 ? promotion.shop4Nop : bool2;
        PromotionTag promotionTag5 = (i11 & 536870912) != 0 ? promotion.simplifiedTag : promotionTag;
        String str46 = (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? promotion.startDate : str14;
        PromotionTag promotionTag6 = (i11 & Integer.MIN_VALUE) != 0 ? promotion.tag : promotionTag2;
        TargetPopulationType targetPopulationType3 = (i12 & 1) != 0 ? promotion.targetPopulationType : targetPopulationType;
        String str47 = (i12 & 2) != 0 ? promotion.targetUrl : str15;
        if ((i12 & 4) != 0) {
            str18 = str47;
            str17 = promotion.title;
            list6 = list14;
            str20 = str42;
            str21 = str43;
            str22 = str44;
            promotionType2 = promotionType3;
            str23 = str45;
            list7 = list15;
            promotionReward2 = promotionReward3;
            product2 = product3;
            bool3 = bool6;
            promotionTag3 = promotionTag5;
            str24 = str46;
            promotionTag4 = promotionTag6;
            targetPopulationType2 = targetPopulationType3;
            d12 = d13;
            str25 = str35;
            bool4 = bool5;
            str26 = str36;
            list9 = list12;
            list10 = list13;
            str27 = str37;
            str28 = str38;
            price3 = price5;
            price4 = price6;
            str29 = str39;
            num2 = num3;
            str30 = str40;
            imageResource2 = imageResource3;
            str19 = str41;
            str31 = str33;
            str32 = str34;
            list8 = list11;
        } else {
            str17 = str16;
            str18 = str47;
            str19 = str41;
            list6 = list14;
            str20 = str42;
            str21 = str43;
            str22 = str44;
            promotionType2 = promotionType3;
            str23 = str45;
            list7 = list15;
            promotionReward2 = promotionReward3;
            product2 = product3;
            bool3 = bool6;
            promotionTag3 = promotionTag5;
            str24 = str46;
            promotionTag4 = promotionTag6;
            targetPopulationType2 = targetPopulationType3;
            d12 = d13;
            list8 = list11;
            str25 = str35;
            bool4 = bool5;
            str26 = str36;
            list9 = list12;
            list10 = list13;
            str27 = str37;
            str28 = str38;
            price3 = price5;
            price4 = price6;
            str29 = str39;
            num2 = num3;
            str30 = str40;
            imageResource2 = imageResource3;
            str31 = str33;
            str32 = str34;
        }
        return promotion.copy(productBadge3, str31, str32, list8, str25, bool4, str26, list9, list10, str27, str28, price3, price4, str29, d12, num2, str30, imageResource2, str19, list6, str20, str21, str22, promotionType2, str23, list7, promotionReward2, product2, bool3, promotionTag3, str24, promotionTag4, targetPopulationType2, str18, str17);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ProductBadge getBadge() {
        return this.badge;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLegalCaveatText() {
        return this.legalCaveatText;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getLongDescription() {
        return this.longDescription;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final Price getMinimumPurchaseAmount() {
        return this.minimumPurchaseAmount;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Price getMultiRewardValue() {
        return this.multiRewardValue;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Double getPointsForRedemption() {
        return this.pointsForRedemption;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getPriority() {
        return this.priority;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getProGroupId() {
        return this.proGroupId;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final ImageResource getProductBanner() {
        return this.productBanner;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPromoCode() {
        return this.promoCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBannerContent() {
        return this.bannerContent;
    }

    public final List<Product> component20() {
        return this.promotedProducts;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getPromotionCategoryId() {
        return this.promotionCategoryId;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getPromotionDetailsDescription() {
        return this.promotionDetailsDescription;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getPromotionGroup() {
        return this.promotionGroup;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final PromotionType getPromotionType() {
        return this.promotionType;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getPromotionUrl() {
        return this.promotionUrl;
    }

    public final List<PromotionRestriction> component26() {
        return this.restrictions;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final PromotionReward getReward() {
        return this.reward;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final Product getRewardProduct() {
        return this.rewardProduct;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final Boolean getShop4Nop() {
        return this.shop4Nop;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final PromotionTag getSimplifiedTag() {
        return this.simplifiedTag;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final PromotionTag getTag() {
        return this.tag;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final TargetPopulationType getTargetPopulationType() {
        return this.targetPopulationType;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final List<String> component4() {
        return this.couldFireMessages;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    public final List<String> component8() {
        return this.firedMessage;
    }

    public final List<ImageResource> component9() {
        return this.images;
    }

    public final Promotion copy(ProductBadge badge, String bannerContent, String code, List<String> couldFireMessages, String description, Boolean enabled, String endDate, List<String> firedMessage, List<ImageResource> images, String legalCaveatText, String longDescription, Price minimumPurchaseAmount, Price multiRewardValue, String name, Double pointsForRedemption, Integer priority, String proGroupId, ImageResource productBanner, String promoCode, List<Product> promotedProducts, String promotionCategoryId, String promotionDetailsDescription, String promotionGroup, PromotionType promotionType, String promotionUrl, List<PromotionRestriction> restrictions, PromotionReward reward, Product rewardProduct, Boolean shop4Nop, PromotionTag simplifiedTag, String startDate, PromotionTag tag, TargetPopulationType targetPopulationType, String targetUrl, String title) {
        return new Promotion(badge, bannerContent, code, couldFireMessages, description, enabled, endDate, firedMessage, images, legalCaveatText, longDescription, minimumPurchaseAmount, multiRewardValue, name, pointsForRedemption, priority, proGroupId, productBanner, promoCode, promotedProducts, promotionCategoryId, promotionDetailsDescription, promotionGroup, promotionType, promotionUrl, restrictions, reward, rewardProduct, shop4Nop, simplifiedTag, startDate, tag, targetPopulationType, targetUrl, title);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Promotion)) {
            return false;
        }
        Promotion promotion = (Promotion) other;
        return s.e(this.badge, promotion.badge) && s.e(this.bannerContent, promotion.bannerContent) && s.e(this.code, promotion.code) && s.e(this.couldFireMessages, promotion.couldFireMessages) && s.e(this.description, promotion.description) && s.e(this.enabled, promotion.enabled) && s.e(this.endDate, promotion.endDate) && s.e(this.firedMessage, promotion.firedMessage) && s.e(this.images, promotion.images) && s.e(this.legalCaveatText, promotion.legalCaveatText) && s.e(this.longDescription, promotion.longDescription) && s.e(this.minimumPurchaseAmount, promotion.minimumPurchaseAmount) && s.e(this.multiRewardValue, promotion.multiRewardValue) && s.e(this.name, promotion.name) && s.e(this.pointsForRedemption, promotion.pointsForRedemption) && s.e(this.priority, promotion.priority) && s.e(this.proGroupId, promotion.proGroupId) && s.e(this.productBanner, promotion.productBanner) && s.e(this.promoCode, promotion.promoCode) && s.e(this.promotedProducts, promotion.promotedProducts) && s.e(this.promotionCategoryId, promotion.promotionCategoryId) && s.e(this.promotionDetailsDescription, promotion.promotionDetailsDescription) && s.e(this.promotionGroup, promotion.promotionGroup) && this.promotionType == promotion.promotionType && s.e(this.promotionUrl, promotion.promotionUrl) && s.e(this.restrictions, promotion.restrictions) && s.e(this.reward, promotion.reward) && s.e(this.rewardProduct, promotion.rewardProduct) && s.e(this.shop4Nop, promotion.shop4Nop) && s.e(this.simplifiedTag, promotion.simplifiedTag) && s.e(this.startDate, promotion.startDate) && s.e(this.tag, promotion.tag) && this.targetPopulationType == promotion.targetPopulationType && s.e(this.targetUrl, promotion.targetUrl) && s.e(this.title, promotion.title);
    }

    public final ProductBadge getBadge() {
        return this.badge;
    }

    public final String getBannerContent() {
        return this.bannerContent;
    }

    public final String getCode() {
        return this.code;
    }

    public final List<String> getCouldFireMessages() {
        return this.couldFireMessages;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final List<String> getFiredMessage() {
        return this.firedMessage;
    }

    public final List<ImageResource> getImages() {
        return this.images;
    }

    public final String getLegalCaveatText() {
        return this.legalCaveatText;
    }

    public final String getLongDescription() {
        return this.longDescription;
    }

    public final Price getMinimumPurchaseAmount() {
        return this.minimumPurchaseAmount;
    }

    public final Price getMultiRewardValue() {
        return this.multiRewardValue;
    }

    public final String getName() {
        return this.name;
    }

    public final Double getPointsForRedemption() {
        return this.pointsForRedemption;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getProGroupId() {
        return this.proGroupId;
    }

    public final ImageResource getProductBanner() {
        return this.productBanner;
    }

    public final String getPromoCode() {
        return this.promoCode;
    }

    public final List<Product> getPromotedProducts() {
        return this.promotedProducts;
    }

    public final String getPromotionCategoryId() {
        return this.promotionCategoryId;
    }

    public final String getPromotionDetailsDescription() {
        return this.promotionDetailsDescription;
    }

    public final String getPromotionGroup() {
        return this.promotionGroup;
    }

    public final PromotionType getPromotionType() {
        return this.promotionType;
    }

    public final String getPromotionUrl() {
        return this.promotionUrl;
    }

    public final List<PromotionRestriction> getRestrictions() {
        return this.restrictions;
    }

    public final PromotionReward getReward() {
        return this.reward;
    }

    public final Product getRewardProduct() {
        return this.rewardProduct;
    }

    public final Boolean getShop4Nop() {
        return this.shop4Nop;
    }

    public final PromotionTag getSimplifiedTag() {
        return this.simplifiedTag;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public final PromotionTag getTag() {
        return this.tag;
    }

    public final TargetPopulationType getTargetPopulationType() {
        return this.targetPopulationType;
    }

    public final String getTargetUrl() {
        return this.targetUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        ProductBadge productBadge = this.badge;
        int iHashCode = (productBadge == null ? 0 : productBadge.hashCode()) * 31;
        String str = this.bannerContent;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.code;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.couldFireMessages;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.enabled;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.endDate;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list2 = this.firedMessage;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ImageResource> list3 = this.images;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str5 = this.legalCaveatText;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.longDescription;
        int iHashCode11 = (iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Price price = this.minimumPurchaseAmount;
        int iHashCode12 = (iHashCode11 + (price == null ? 0 : price.hashCode())) * 31;
        Price price2 = this.multiRewardValue;
        int iHashCode13 = (iHashCode12 + (price2 == null ? 0 : price2.hashCode())) * 31;
        String str7 = this.name;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d11 = this.pointsForRedemption;
        int iHashCode15 = (iHashCode14 + (d11 == null ? 0 : d11.hashCode())) * 31;
        Integer num = this.priority;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.proGroupId;
        int iHashCode17 = (iHashCode16 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ImageResource imageResource = this.productBanner;
        int iHashCode18 = (iHashCode17 + (imageResource == null ? 0 : imageResource.hashCode())) * 31;
        String str9 = this.promoCode;
        int iHashCode19 = (iHashCode18 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<Product> list4 = this.promotedProducts;
        int iHashCode20 = (iHashCode19 + (list4 == null ? 0 : list4.hashCode())) * 31;
        String str10 = this.promotionCategoryId;
        int iHashCode21 = (iHashCode20 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.promotionDetailsDescription;
        int iHashCode22 = (iHashCode21 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.promotionGroup;
        int iHashCode23 = (iHashCode22 + (str12 == null ? 0 : str12.hashCode())) * 31;
        PromotionType promotionType = this.promotionType;
        int iHashCode24 = (iHashCode23 + (promotionType == null ? 0 : promotionType.hashCode())) * 31;
        String str13 = this.promotionUrl;
        int iHashCode25 = (iHashCode24 + (str13 == null ? 0 : str13.hashCode())) * 31;
        List<PromotionRestriction> list5 = this.restrictions;
        int iHashCode26 = (iHashCode25 + (list5 == null ? 0 : list5.hashCode())) * 31;
        PromotionReward promotionReward = this.reward;
        int iHashCode27 = (iHashCode26 + (promotionReward == null ? 0 : promotionReward.hashCode())) * 31;
        Product product = this.rewardProduct;
        int iHashCode28 = (iHashCode27 + (product == null ? 0 : product.hashCode())) * 31;
        Boolean bool2 = this.shop4Nop;
        int iHashCode29 = (iHashCode28 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        PromotionTag promotionTag = this.simplifiedTag;
        int iHashCode30 = (iHashCode29 + (promotionTag == null ? 0 : promotionTag.hashCode())) * 31;
        String str14 = this.startDate;
        int iHashCode31 = (iHashCode30 + (str14 == null ? 0 : str14.hashCode())) * 31;
        PromotionTag promotionTag2 = this.tag;
        int iHashCode32 = (iHashCode31 + (promotionTag2 == null ? 0 : promotionTag2.hashCode())) * 31;
        TargetPopulationType targetPopulationType = this.targetPopulationType;
        int iHashCode33 = (iHashCode32 + (targetPopulationType == null ? 0 : targetPopulationType.hashCode())) * 31;
        String str15 = this.targetUrl;
        int iHashCode34 = (iHashCode33 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.title;
        return iHashCode34 + (str16 != null ? str16.hashCode() : 0);
    }

    public String toString() {
        return "Promotion(badge=" + this.badge + ", bannerContent=" + this.bannerContent + ", code=" + this.code + ", couldFireMessages=" + this.couldFireMessages + ", description=" + this.description + ", enabled=" + this.enabled + ", endDate=" + this.endDate + ", firedMessage=" + this.firedMessage + ", images=" + this.images + ", legalCaveatText=" + this.legalCaveatText + ", longDescription=" + this.longDescription + ", minimumPurchaseAmount=" + this.minimumPurchaseAmount + ", multiRewardValue=" + this.multiRewardValue + ", name=" + this.name + ", pointsForRedemption=" + this.pointsForRedemption + ", priority=" + this.priority + ", proGroupId=" + this.proGroupId + ", productBanner=" + this.productBanner + ", promoCode=" + this.promoCode + ", promotedProducts=" + this.promotedProducts + ", promotionCategoryId=" + this.promotionCategoryId + ", promotionDetailsDescription=" + this.promotionDetailsDescription + ", promotionGroup=" + this.promotionGroup + ", promotionType=" + this.promotionType + ", promotionUrl=" + this.promotionUrl + ", restrictions=" + this.restrictions + ", reward=" + this.reward + ", rewardProduct=" + this.rewardProduct + ", shop4Nop=" + this.shop4Nop + ", simplifiedTag=" + this.simplifiedTag + ", startDate=" + this.startDate + ", tag=" + this.tag + ", targetPopulationType=" + this.targetPopulationType + ", targetUrl=" + this.targetUrl + ", title=" + this.title + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        ProductBadge productBadge = this.badge;
        if (productBadge == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            productBadge.writeToParcel(dest, flags);
        }
        dest.writeString(this.bannerContent);
        dest.writeString(this.code);
        dest.writeStringList(this.couldFireMessages);
        dest.writeString(this.description);
        Boolean bool = this.enabled;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        dest.writeString(this.endDate);
        dest.writeStringList(this.firedMessage);
        List<ImageResource> list = this.images;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ImageResource> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.legalCaveatText);
        dest.writeString(this.longDescription);
        Price price = this.minimumPurchaseAmount;
        if (price == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price.writeToParcel(dest, flags);
        }
        Price price2 = this.multiRewardValue;
        if (price2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            price2.writeToParcel(dest, flags);
        }
        dest.writeString(this.name);
        Double d11 = this.pointsForRedemption;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        Integer num = this.priority;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        dest.writeString(this.proGroupId);
        ImageResource imageResource = this.productBanner;
        if (imageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            imageResource.writeToParcel(dest, flags);
        }
        dest.writeString(this.promoCode);
        List<Product> list2 = this.promotedProducts;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Product> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.promotionCategoryId);
        dest.writeString(this.promotionDetailsDescription);
        dest.writeString(this.promotionGroup);
        PromotionType promotionType = this.promotionType;
        if (promotionType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionType.writeToParcel(dest, flags);
        }
        dest.writeString(this.promotionUrl);
        List<PromotionRestriction> list3 = this.restrictions;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<PromotionRestriction> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        PromotionReward promotionReward = this.reward;
        if (promotionReward == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionReward.writeToParcel(dest, flags);
        }
        Product product = this.rewardProduct;
        if (product == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            product.writeToParcel(dest, flags);
        }
        Boolean bool2 = this.shop4Nop;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        PromotionTag promotionTag = this.simplifiedTag;
        if (promotionTag == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionTag.writeToParcel(dest, flags);
        }
        dest.writeString(this.startDate);
        PromotionTag promotionTag2 = this.tag;
        if (promotionTag2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            promotionTag2.writeToParcel(dest, flags);
        }
        TargetPopulationType targetPopulationType = this.targetPopulationType;
        if (targetPopulationType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            targetPopulationType.writeToParcel(dest, flags);
        }
        dest.writeString(this.targetUrl);
        dest.writeString(this.title);
    }

    public Promotion(ProductBadge productBadge, String str, String str2, List<String> list, String str3, Boolean bool, String str4, List<String> list2, List<ImageResource> list3, String str5, String str6, Price price, Price price2, String str7, Double d11, Integer num, String str8, ImageResource imageResource, String str9, List<Product> list4, String str10, String str11, String str12, PromotionType promotionType, String str13, List<PromotionRestriction> list5, PromotionReward promotionReward, Product product, Boolean bool2, PromotionTag promotionTag, String str14, PromotionTag promotionTag2, TargetPopulationType targetPopulationType, String str15, String str16) {
        this.badge = productBadge;
        this.bannerContent = str;
        this.code = str2;
        this.couldFireMessages = list;
        this.description = str3;
        this.enabled = bool;
        this.endDate = str4;
        this.firedMessage = list2;
        this.images = list3;
        this.legalCaveatText = str5;
        this.longDescription = str6;
        this.minimumPurchaseAmount = price;
        this.multiRewardValue = price2;
        this.name = str7;
        this.pointsForRedemption = d11;
        this.priority = num;
        this.proGroupId = str8;
        this.productBanner = imageResource;
        this.promoCode = str9;
        this.promotedProducts = list4;
        this.promotionCategoryId = str10;
        this.promotionDetailsDescription = str11;
        this.promotionGroup = str12;
        this.promotionType = promotionType;
        this.promotionUrl = str13;
        this.restrictions = list5;
        this.reward = promotionReward;
        this.rewardProduct = product;
        this.shop4Nop = bool2;
        this.simplifiedTag = promotionTag;
        this.startDate = str14;
        this.tag = promotionTag2;
        this.targetPopulationType = targetPopulationType;
        this.targetUrl = str15;
        this.title = str16;
    }

    public /* synthetic */ Promotion(ProductBadge productBadge, String str, String str2, List list, String str3, Boolean bool, String str4, List list2, List list3, String str5, String str6, Price price, Price price2, String str7, Double d11, Integer num, String str8, ImageResource imageResource, String str9, List list4, String str10, String str11, String str12, PromotionType promotionType, String str13, List list5, PromotionReward promotionReward, Product product, Boolean bool2, PromotionTag promotionTag, String str14, PromotionTag promotionTag2, TargetPopulationType targetPopulationType, String str15, String str16, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : productBadge, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : str3, (i11 & 32) != 0 ? null : bool, (i11 & 64) != 0 ? null : str4, (i11 & 128) != 0 ? null : list2, (i11 & 256) != 0 ? null : list3, (i11 & 512) != 0 ? null : str5, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str6, (i11 & 2048) != 0 ? null : price, (i11 & 4096) != 0 ? null : price2, (i11 & 8192) != 0 ? null : str7, (i11 & 16384) != 0 ? null : d11, (i11 & 32768) != 0 ? null : num, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str8, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : imageResource, (i11 & 262144) != 0 ? null : str9, (i11 & 524288) != 0 ? null : list4, (i11 & 1048576) != 0 ? null : str10, (i11 & 2097152) != 0 ? null : str11, (i11 & 4194304) != 0 ? null : str12, (i11 & 8388608) != 0 ? null : promotionType, (i11 & 16777216) != 0 ? null : str13, (i11 & 33554432) != 0 ? null : list5, (i11 & 67108864) != 0 ? null : promotionReward, (i11 & 134217728) != 0 ? null : product, (i11 & 268435456) != 0 ? null : bool2, (i11 & 536870912) != 0 ? null : promotionTag, (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? null : str14, (i11 & Integer.MIN_VALUE) != 0 ? null : promotionTag2, (i12 & 1) != 0 ? null : targetPopulationType, (i12 & 2) != 0 ? null : str15, (i12 & 4) != 0 ? null : str16);
    }
}
