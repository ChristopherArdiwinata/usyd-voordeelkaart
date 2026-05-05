package com.ovolab.asw.consumer2.network.model.user;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.adyen.checkout.components.core.paymentmethod.EContextPaymentMethod;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.network.model.Currency;
import com.ovolab.asw.consumer2.network.model.Language;
import com.ovolab.asw.consumer2.network.model.VipProgramInformation;
import com.ovolab.asw.consumer2.network.model.address.Address;
import com.ovolab.asw.consumer2.network.model.loyalty.LoyaltyInformation;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: User.kt */
/* JADX INFO: loaded from: classes5.dex */
@Keep
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\u0000\n\u0002\b-\b\u0087\b\u0018\u0000 \u008c\u00012\u00020\u0001:\u0002\u008c\u0001BÅ\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001a\u0012\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#\u0012\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%\u0012\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b*\u0010+J\u001d\u00100\u001a\u00020/2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0002¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b8\u00109J\u0018\u0010:\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b>\u0010?J\u0012\u0010@\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b@\u0010AJ\u0012\u0010B\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bB\u0010AJ\u0012\u0010C\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bC\u0010DJ\u0012\u0010E\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bE\u0010AJ\u0012\u0010F\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bF\u0010AJ\u0012\u0010G\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bG\u0010AJ\u0012\u0010H\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\bH\u0010DJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0017HÆ\u0003¢\u0006\u0004\bI\u0010JJ\u0012\u0010K\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bK\u0010AJ\u0012\u0010L\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bN\u0010MJ\u0012\u0010O\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\bO\u0010PJ\u0012\u0010Q\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bQ\u0010RJ\u0012\u0010S\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bS\u0010AJ\u0012\u0010T\u001a\u0004\u0018\u00010\u001aHÆ\u0003¢\u0006\u0004\bT\u0010MJ\u0012\u0010U\u001a\u0004\u0018\u00010#HÆ\u0003¢\u0006\u0004\bU\u0010VJ\u0012\u0010W\u001a\u0004\u0018\u00010%HÆ\u0003¢\u0006\u0004\bW\u0010XJ\u0012\u0010Y\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bY\u0010AJ\u0012\u0010Z\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\bZ\u0010AJ\u0012\u0010[\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b[\u0010AJÎ\u0002\u0010\\\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b\\\u0010]J\u0010\u0010^\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b^\u0010AJ\u0010\u0010_\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b_\u00103J\u001a\u0010b\u001a\u00020\u001a2\b\u0010a\u001a\u0004\u0018\u00010`HÖ\u0003¢\u0006\u0004\bb\u0010cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010d\u001a\u0004\be\u00105R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010f\u001a\u0004\bg\u00107R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010h\u001a\u0004\bi\u00109R\"\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010j\u001a\u0004\bk\u0010;R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010l\u001a\u0004\bm\u0010=R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010n\u001a\u0004\bo\u0010?R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010p\u001a\u0004\bq\u0010AR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010p\u001a\u0004\br\u0010AR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010s\u001a\u0004\bt\u0010DR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010p\u001a\u0004\bu\u0010AR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010p\u001a\u0004\bv\u0010AR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010p\u001a\u0004\bw\u0010AR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010s\u001a\u0004\bx\u0010DR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010y\u001a\u0004\bz\u0010JR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010p\u001a\u0004\b{\u0010AR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010|\u001a\u0004\b}\u0010MR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010|\u001a\u0004\b~\u0010MR\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\u001e\u0010\u007f\u001a\u0005\b\u0080\u0001\u0010PR\u001e\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b \u0010\u0081\u0001\u001a\u0005\b\u0082\u0001\u0010RR\u001d\u0010!\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b!\u0010p\u001a\u0005\b\u0083\u0001\u0010AR\u001d\u0010\"\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b\"\u0010|\u001a\u0005\b\u0084\u0001\u0010MR\u001e\u0010$\u001a\u0004\u0018\u00010#8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b$\u0010\u0085\u0001\u001a\u0005\b\u0086\u0001\u0010VR\u001e\u0010&\u001a\u0004\u0018\u00010%8\u0006X\u0087\u0004¢\u0006\u000e\n\u0005\b&\u0010\u0087\u0001\u001a\u0005\b\u0088\u0001\u0010XR\u001d\u0010'\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b'\u0010p\u001a\u0005\b\u0089\u0001\u0010AR\u001d\u0010(\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b(\u0010p\u001a\u0005\b\u008a\u0001\u0010AR\u001d\u0010)\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\r\n\u0004\b)\u0010p\u001a\u0005\b\u008b\u0001\u0010A¨\u0006\u008d\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/network/model/user/User;", "Landroid/os/Parcelable;", "", "age", "Lcom/ovolab/asw/consumer2/network/model/user/MemorableDate;", "anniversary", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationDetail;", "ageVerificationDetails", "", "birthdays", "Lcom/ovolab/asw/consumer2/network/model/user/CrmInformation;", "crmInformation", "Lcom/ovolab/asw/consumer2/network/model/Currency;", "currency", "", "customerId", "deactivationDate", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "defaultAddress", "displayUid", EContextPaymentMethod.FIRST_NAME, "name", "guestAddress", "Lcom/ovolab/asw/consumer2/network/model/Language;", "language", EContextPaymentMethod.LAST_NAME, "", "loyalty", "employeeFlag", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "loyaltyInformation", "Lcom/ovolab/asw/consumer2/network/model/VipProgramInformation;", "vipProgramInformation", "middleName", "newsletterSubscriber", "Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "personalInformation", "Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "preferencesInformation", OTUXParamsKeys.OT_UX_TITLE, "titleCode", "uid", "<init>", "(Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/user/MemorableDate;Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationDetail;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/CrmInformation;Lcom/ovolab/asw/consumer2/network/model/Currency;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/Language;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;Lcom/ovolab/asw/consumer2/network/model/VipProgramInformation;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Integer;", "component2", "()Lcom/ovolab/asw/consumer2/network/model/user/MemorableDate;", "component3", "()Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationDetail;", "component4", "()Ljava/util/List;", "component5", "()Lcom/ovolab/asw/consumer2/network/model/user/CrmInformation;", "component6", "()Lcom/ovolab/asw/consumer2/network/model/Currency;", "component7", "()Ljava/lang/String;", "component8", "component9", "()Lcom/ovolab/asw/consumer2/network/model/address/Address;", "component10", "component11", "component12", "component13", "component14", "()Lcom/ovolab/asw/consumer2/network/model/Language;", "component15", "component16", "()Ljava/lang/Boolean;", "component17", "component18", "()Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "component19", "()Lcom/ovolab/asw/consumer2/network/model/VipProgramInformation;", "component20", "component21", "component22", "()Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "component23", "()Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "component24", "component25", "component26", "copy", "(Ljava/lang/Integer;Lcom/ovolab/asw/consumer2/network/model/user/MemorableDate;Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationDetail;Ljava/util/List;Lcom/ovolab/asw/consumer2/network/model/user/CrmInformation;Lcom/ovolab/asw/consumer2/network/model/Currency;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/network/model/address/Address;Lcom/ovolab/asw/consumer2/network/model/Language;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;Lcom/ovolab/asw/consumer2/network/model/VipProgramInformation;Ljava/lang/String;Ljava/lang/Boolean;Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/asw/consumer2/network/model/user/User;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getAge", "Lcom/ovolab/asw/consumer2/network/model/user/MemorableDate;", "getAnniversary", "Lcom/ovolab/asw/consumer2/network/model/user/AgeVerificationDetail;", "getAgeVerificationDetails", "Ljava/util/List;", "getBirthdays", "Lcom/ovolab/asw/consumer2/network/model/user/CrmInformation;", "getCrmInformation", "Lcom/ovolab/asw/consumer2/network/model/Currency;", "getCurrency", "Ljava/lang/String;", "getCustomerId", "getDeactivationDate", "Lcom/ovolab/asw/consumer2/network/model/address/Address;", "getDefaultAddress", "getDisplayUid", "getFirstName", "getName", "getGuestAddress", "Lcom/ovolab/asw/consumer2/network/model/Language;", "getLanguage", "getLastName", "Ljava/lang/Boolean;", "getLoyalty", "getEmployeeFlag", "Lcom/ovolab/asw/consumer2/network/model/loyalty/LoyaltyInformation;", "getLoyaltyInformation", "Lcom/ovolab/asw/consumer2/network/model/VipProgramInformation;", "getVipProgramInformation", "getMiddleName", "getNewsletterSubscriber", "Lcom/ovolab/asw/consumer2/network/model/user/PersonalInformation;", "getPersonalInformation", "Lcom/ovolab/asw/consumer2/network/model/user/PreferencesInformation;", "getPreferencesInformation", "getTitle", "getTitleCode", "getUid", "Companion", "network_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class User implements Parcelable {
    public static final String ANONYMOUS_USER = "anonymous";
    public static final String CURRENT_USER = "current";

    @SerializedName("age")
    private final Integer age;

    @SerializedName("ageVerificationDetails")
    private final AgeVerificationDetail ageVerificationDetails;

    @SerializedName("anniversary")
    private final MemorableDate anniversary;

    @SerializedName("birthdays")
    private final List<MemorableDate> birthdays;

    @SerializedName("crmInformation")
    private final CrmInformation crmInformation;

    @SerializedName("currency")
    private final Currency currency;

    @SerializedName("customerId")
    private final String customerId;

    @SerializedName("deactivationDate")
    private final String deactivationDate;

    @SerializedName("defaultAddress")
    private final Address defaultAddress;

    @SerializedName("displayUid")
    private final String displayUid;

    @SerializedName("employeeFlag")
    private final Boolean employeeFlag;

    @SerializedName(EContextPaymentMethod.FIRST_NAME)
    private final String firstName;

    @SerializedName("guestAddress")
    private final Address guestAddress;

    @SerializedName("language")
    private final Language language;

    @SerializedName(EContextPaymentMethod.LAST_NAME)
    private final String lastName;

    @SerializedName("loyalty")
    private final Boolean loyalty;

    @SerializedName("loyaltyInformation")
    private final LoyaltyInformation loyaltyInformation;

    @SerializedName("middleName")
    private final String middleName;

    @SerializedName("name")
    private final String name;

    @SerializedName("newsletterSubscriber")
    private final Boolean newsletterSubscriber;

    @SerializedName("personalInformation")
    private final PersonalInformation personalInformation;

    @SerializedName("preferencesInformation")
    private final PreferencesInformation preferencesInformation;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private final String title;

    @SerializedName("titleCode")
    private final String titleCode;

    @SerializedName("uid")
    private final String uid;

    @SerializedName("vipProgramInformation")
    private final VipProgramInformation vipProgramInformation;
    public static final Parcelable.Creator<User> CREATOR = new Creator();

    /* JADX INFO: compiled from: User.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<User> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final User createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Boolean bool;
            PersonalInformation personalInformationCreateFromParcel;
            s.i(parcel, "parcel");
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            MemorableDate memorableDateCreateFromParcel = parcel.readInt() == 0 ? null : MemorableDate.CREATOR.createFromParcel(parcel);
            AgeVerificationDetail ageVerificationDetailCreateFromParcel = parcel.readInt() == 0 ? null : AgeVerificationDetail.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                arrayList = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList.add(MemorableDate.CREATOR.createFromParcel(parcel));
                }
            }
            CrmInformation crmInformationCreateFromParcel = parcel.readInt() == 0 ? null : CrmInformation.CREATOR.createFromParcel(parcel);
            Currency currencyCreateFromParcel = parcel.readInt() == 0 ? null : Currency.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            Address addressCreateFromParcel = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            Address addressCreateFromParcel2 = parcel.readInt() == 0 ? null : Address.CREATOR.createFromParcel(parcel);
            Language languageCreateFromParcel = parcel.readInt() == 0 ? null : Language.CREATOR.createFromParcel(parcel);
            String string6 = parcel.readString();
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            Boolean boolValueOf2 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            LoyaltyInformation loyaltyInformationCreateFromParcel = parcel.readInt() == 0 ? null : LoyaltyInformation.CREATOR.createFromParcel(parcel);
            VipProgramInformation vipProgramInformationCreateFromParcel = parcel.readInt() == 0 ? null : VipProgramInformation.CREATOR.createFromParcel(parcel);
            String string7 = parcel.readString();
            Boolean boolValueOf3 = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                bool = boolValueOf;
                personalInformationCreateFromParcel = null;
            } else {
                bool = boolValueOf;
                personalInformationCreateFromParcel = PersonalInformation.CREATOR.createFromParcel(parcel);
            }
            return new User(numValueOf, memorableDateCreateFromParcel, ageVerificationDetailCreateFromParcel, arrayList, crmInformationCreateFromParcel, currencyCreateFromParcel, string, string2, addressCreateFromParcel, string3, string4, string5, addressCreateFromParcel2, languageCreateFromParcel, string6, bool, boolValueOf2, loyaltyInformationCreateFromParcel, vipProgramInformationCreateFromParcel, string7, boolValueOf3, personalInformationCreateFromParcel, parcel.readInt() == 0 ? null : PreferencesInformation.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final User[] newArray(int i11) {
            return new User[i11];
        }
    }

    public User() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 67108863, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ User copy$default(User user, Integer num, MemorableDate memorableDate, AgeVerificationDetail ageVerificationDetail, List list, CrmInformation crmInformation, Currency currency, String str, String str2, Address address, String str3, String str4, String str5, Address address2, Language language, String str6, Boolean bool, Boolean bool2, LoyaltyInformation loyaltyInformation, VipProgramInformation vipProgramInformation, String str7, Boolean bool3, PersonalInformation personalInformation, PreferencesInformation preferencesInformation, String str8, String str9, String str10, int i11, Object obj) {
        String str11;
        String str12;
        Integer num2 = (i11 & 1) != 0 ? user.age : num;
        MemorableDate memorableDate2 = (i11 & 2) != 0 ? user.anniversary : memorableDate;
        AgeVerificationDetail ageVerificationDetail2 = (i11 & 4) != 0 ? user.ageVerificationDetails : ageVerificationDetail;
        List list2 = (i11 & 8) != 0 ? user.birthdays : list;
        CrmInformation crmInformation2 = (i11 & 16) != 0 ? user.crmInformation : crmInformation;
        Currency currency2 = (i11 & 32) != 0 ? user.currency : currency;
        String str13 = (i11 & 64) != 0 ? user.customerId : str;
        String str14 = (i11 & 128) != 0 ? user.deactivationDate : str2;
        Address address3 = (i11 & 256) != 0 ? user.defaultAddress : address;
        String str15 = (i11 & 512) != 0 ? user.displayUid : str3;
        String str16 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? user.firstName : str4;
        String str17 = (i11 & 2048) != 0 ? user.name : str5;
        Address address4 = (i11 & 4096) != 0 ? user.guestAddress : address2;
        Language language2 = (i11 & 8192) != 0 ? user.language : language;
        Integer num3 = num2;
        String str18 = (i11 & 16384) != 0 ? user.lastName : str6;
        Boolean bool4 = (i11 & 32768) != 0 ? user.loyalty : bool;
        Boolean bool5 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? user.employeeFlag : bool2;
        LoyaltyInformation loyaltyInformation2 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? user.loyaltyInformation : loyaltyInformation;
        VipProgramInformation vipProgramInformation2 = (i11 & 262144) != 0 ? user.vipProgramInformation : vipProgramInformation;
        String str19 = (i11 & 524288) != 0 ? user.middleName : str7;
        Boolean bool6 = (i11 & 1048576) != 0 ? user.newsletterSubscriber : bool3;
        PersonalInformation personalInformation2 = (i11 & 2097152) != 0 ? user.personalInformation : personalInformation;
        PreferencesInformation preferencesInformation2 = (i11 & 4194304) != 0 ? user.preferencesInformation : preferencesInformation;
        String str20 = (i11 & 8388608) != 0 ? user.title : str8;
        String str21 = (i11 & 16777216) != 0 ? user.titleCode : str9;
        if ((i11 & 33554432) != 0) {
            str12 = str21;
            str11 = user.uid;
        } else {
            str11 = str10;
            str12 = str21;
        }
        return user.copy(num3, memorableDate2, ageVerificationDetail2, list2, crmInformation2, currency2, str13, str14, address3, str15, str16, str17, address4, language2, str18, bool4, bool5, loyaltyInformation2, vipProgramInformation2, str19, bool6, personalInformation2, preferencesInformation2, str20, str12, str11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getAge() {
        return this.age;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDisplayUid() {
        return this.displayUid;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Address getGuestAddress() {
        return this.guestAddress;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Language getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Boolean getLoyalty() {
        return this.loyalty;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Boolean getEmployeeFlag() {
        return this.employeeFlag;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final LoyaltyInformation getLoyaltyInformation() {
        return this.loyaltyInformation;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final VipProgramInformation getVipProgramInformation() {
        return this.vipProgramInformation;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MemorableDate getAnniversary() {
        return this.anniversary;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getMiddleName() {
        return this.middleName;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final Boolean getNewsletterSubscriber() {
        return this.newsletterSubscriber;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final PersonalInformation getPersonalInformation() {
        return this.personalInformation;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final PreferencesInformation getPreferencesInformation() {
        return this.preferencesInformation;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getTitleCode() {
        return this.titleCode;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getUid() {
        return this.uid;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final AgeVerificationDetail getAgeVerificationDetails() {
        return this.ageVerificationDetails;
    }

    public final List<MemorableDate> component4() {
        return this.birthdays;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final CrmInformation getCrmInformation() {
        return this.crmInformation;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Currency getCurrency() {
        return this.currency;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCustomerId() {
        return this.customerId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDeactivationDate() {
        return this.deactivationDate;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Address getDefaultAddress() {
        return this.defaultAddress;
    }

    public final User copy(Integer age, MemorableDate anniversary, AgeVerificationDetail ageVerificationDetails, List<MemorableDate> birthdays, CrmInformation crmInformation, Currency currency, String customerId, String deactivationDate, Address defaultAddress, String displayUid, String firstName, String name, Address guestAddress, Language language, String lastName, Boolean loyalty, Boolean employeeFlag, LoyaltyInformation loyaltyInformation, VipProgramInformation vipProgramInformation, String middleName, Boolean newsletterSubscriber, PersonalInformation personalInformation, PreferencesInformation preferencesInformation, String title, String titleCode, String uid) {
        return new User(age, anniversary, ageVerificationDetails, birthdays, crmInformation, currency, customerId, deactivationDate, defaultAddress, displayUid, firstName, name, guestAddress, language, lastName, loyalty, employeeFlag, loyaltyInformation, vipProgramInformation, middleName, newsletterSubscriber, personalInformation, preferencesInformation, title, titleCode, uid);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof User)) {
            return false;
        }
        User user = (User) other;
        return s.e(this.age, user.age) && s.e(this.anniversary, user.anniversary) && s.e(this.ageVerificationDetails, user.ageVerificationDetails) && s.e(this.birthdays, user.birthdays) && s.e(this.crmInformation, user.crmInformation) && s.e(this.currency, user.currency) && s.e(this.customerId, user.customerId) && s.e(this.deactivationDate, user.deactivationDate) && s.e(this.defaultAddress, user.defaultAddress) && s.e(this.displayUid, user.displayUid) && s.e(this.firstName, user.firstName) && s.e(this.name, user.name) && s.e(this.guestAddress, user.guestAddress) && s.e(this.language, user.language) && s.e(this.lastName, user.lastName) && s.e(this.loyalty, user.loyalty) && s.e(this.employeeFlag, user.employeeFlag) && s.e(this.loyaltyInformation, user.loyaltyInformation) && s.e(this.vipProgramInformation, user.vipProgramInformation) && s.e(this.middleName, user.middleName) && s.e(this.newsletterSubscriber, user.newsletterSubscriber) && s.e(this.personalInformation, user.personalInformation) && s.e(this.preferencesInformation, user.preferencesInformation) && s.e(this.title, user.title) && s.e(this.titleCode, user.titleCode) && s.e(this.uid, user.uid);
    }

    public final Integer getAge() {
        return this.age;
    }

    public final AgeVerificationDetail getAgeVerificationDetails() {
        return this.ageVerificationDetails;
    }

    public final MemorableDate getAnniversary() {
        return this.anniversary;
    }

    public final List<MemorableDate> getBirthdays() {
        return this.birthdays;
    }

    public final CrmInformation getCrmInformation() {
        return this.crmInformation;
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final String getCustomerId() {
        return this.customerId;
    }

    public final String getDeactivationDate() {
        return this.deactivationDate;
    }

    public final Address getDefaultAddress() {
        return this.defaultAddress;
    }

    public final String getDisplayUid() {
        return this.displayUid;
    }

    public final Boolean getEmployeeFlag() {
        return this.employeeFlag;
    }

    public final String getFirstName() {
        return this.firstName;
    }

    public final Address getGuestAddress() {
        return this.guestAddress;
    }

    public final Language getLanguage() {
        return this.language;
    }

    public final String getLastName() {
        return this.lastName;
    }

    public final Boolean getLoyalty() {
        return this.loyalty;
    }

    public final LoyaltyInformation getLoyaltyInformation() {
        return this.loyaltyInformation;
    }

    public final String getMiddleName() {
        return this.middleName;
    }

    public final String getName() {
        return this.name;
    }

    public final Boolean getNewsletterSubscriber() {
        return this.newsletterSubscriber;
    }

    public final PersonalInformation getPersonalInformation() {
        return this.personalInformation;
    }

    public final PreferencesInformation getPreferencesInformation() {
        return this.preferencesInformation;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTitleCode() {
        return this.titleCode;
    }

    public final String getUid() {
        return this.uid;
    }

    public final VipProgramInformation getVipProgramInformation() {
        return this.vipProgramInformation;
    }

    public int hashCode() {
        Integer num = this.age;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        MemorableDate memorableDate = this.anniversary;
        int iHashCode2 = (iHashCode + (memorableDate == null ? 0 : memorableDate.hashCode())) * 31;
        AgeVerificationDetail ageVerificationDetail = this.ageVerificationDetails;
        int iHashCode3 = (iHashCode2 + (ageVerificationDetail == null ? 0 : ageVerificationDetail.hashCode())) * 31;
        List<MemorableDate> list = this.birthdays;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        CrmInformation crmInformation = this.crmInformation;
        int iHashCode5 = (iHashCode4 + (crmInformation == null ? 0 : crmInformation.hashCode())) * 31;
        Currency currency = this.currency;
        int iHashCode6 = (iHashCode5 + (currency == null ? 0 : currency.hashCode())) * 31;
        String str = this.customerId;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.deactivationDate;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Address address = this.defaultAddress;
        int iHashCode9 = (iHashCode8 + (address == null ? 0 : address.hashCode())) * 31;
        String str3 = this.displayUid;
        int iHashCode10 = (iHashCode9 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.firstName;
        int iHashCode11 = (iHashCode10 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode12 = (iHashCode11 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Address address2 = this.guestAddress;
        int iHashCode13 = (iHashCode12 + (address2 == null ? 0 : address2.hashCode())) * 31;
        Language language = this.language;
        int iHashCode14 = (iHashCode13 + (language == null ? 0 : language.hashCode())) * 31;
        String str6 = this.lastName;
        int iHashCode15 = (iHashCode14 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.loyalty;
        int iHashCode16 = (iHashCode15 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.employeeFlag;
        int iHashCode17 = (iHashCode16 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        LoyaltyInformation loyaltyInformation = this.loyaltyInformation;
        int iHashCode18 = (iHashCode17 + (loyaltyInformation == null ? 0 : loyaltyInformation.hashCode())) * 31;
        VipProgramInformation vipProgramInformation = this.vipProgramInformation;
        int iHashCode19 = (iHashCode18 + (vipProgramInformation == null ? 0 : vipProgramInformation.hashCode())) * 31;
        String str7 = this.middleName;
        int iHashCode20 = (iHashCode19 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool3 = this.newsletterSubscriber;
        int iHashCode21 = (iHashCode20 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        PersonalInformation personalInformation = this.personalInformation;
        int iHashCode22 = (iHashCode21 + (personalInformation == null ? 0 : personalInformation.hashCode())) * 31;
        PreferencesInformation preferencesInformation = this.preferencesInformation;
        int iHashCode23 = (iHashCode22 + (preferencesInformation == null ? 0 : preferencesInformation.hashCode())) * 31;
        String str8 = this.title;
        int iHashCode24 = (iHashCode23 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.titleCode;
        int iHashCode25 = (iHashCode24 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.uid;
        return iHashCode25 + (str10 != null ? str10.hashCode() : 0);
    }

    public String toString() {
        return "User(age=" + this.age + ", anniversary=" + this.anniversary + ", ageVerificationDetails=" + this.ageVerificationDetails + ", birthdays=" + this.birthdays + ", crmInformation=" + this.crmInformation + ", currency=" + this.currency + ", customerId=" + this.customerId + ", deactivationDate=" + this.deactivationDate + ", defaultAddress=" + this.defaultAddress + ", displayUid=" + this.displayUid + ", firstName=" + this.firstName + ", name=" + this.name + ", guestAddress=" + this.guestAddress + ", language=" + this.language + ", lastName=" + this.lastName + ", loyalty=" + this.loyalty + ", employeeFlag=" + this.employeeFlag + ", loyaltyInformation=" + this.loyaltyInformation + ", vipProgramInformation=" + this.vipProgramInformation + ", middleName=" + this.middleName + ", newsletterSubscriber=" + this.newsletterSubscriber + ", personalInformation=" + this.personalInformation + ", preferencesInformation=" + this.preferencesInformation + ", title=" + this.title + ", titleCode=" + this.titleCode + ", uid=" + this.uid + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        Integer num = this.age;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        MemorableDate memorableDate = this.anniversary;
        if (memorableDate == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            memorableDate.writeToParcel(dest, flags);
        }
        AgeVerificationDetail ageVerificationDetail = this.ageVerificationDetails;
        if (ageVerificationDetail == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            ageVerificationDetail.writeToParcel(dest, flags);
        }
        List<MemorableDate> list = this.birthdays;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<MemorableDate> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        CrmInformation crmInformation = this.crmInformation;
        if (crmInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            crmInformation.writeToParcel(dest, flags);
        }
        Currency currency = this.currency;
        if (currency == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            currency.writeToParcel(dest, flags);
        }
        dest.writeString(this.customerId);
        dest.writeString(this.deactivationDate);
        Address address = this.defaultAddress;
        if (address == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address.writeToParcel(dest, flags);
        }
        dest.writeString(this.displayUid);
        dest.writeString(this.firstName);
        dest.writeString(this.name);
        Address address2 = this.guestAddress;
        if (address2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            address2.writeToParcel(dest, flags);
        }
        Language language = this.language;
        if (language == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            language.writeToParcel(dest, flags);
        }
        dest.writeString(this.lastName);
        Boolean bool = this.loyalty;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.employeeFlag;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        LoyaltyInformation loyaltyInformation = this.loyaltyInformation;
        if (loyaltyInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            loyaltyInformation.writeToParcel(dest, flags);
        }
        VipProgramInformation vipProgramInformation = this.vipProgramInformation;
        if (vipProgramInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            vipProgramInformation.writeToParcel(dest, flags);
        }
        dest.writeString(this.middleName);
        Boolean bool3 = this.newsletterSubscriber;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        PersonalInformation personalInformation = this.personalInformation;
        if (personalInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            personalInformation.writeToParcel(dest, flags);
        }
        PreferencesInformation preferencesInformation = this.preferencesInformation;
        if (preferencesInformation == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            preferencesInformation.writeToParcel(dest, flags);
        }
        dest.writeString(this.title);
        dest.writeString(this.titleCode);
        dest.writeString(this.uid);
    }

    public User(Integer num, MemorableDate memorableDate, AgeVerificationDetail ageVerificationDetail, List<MemorableDate> list, CrmInformation crmInformation, Currency currency, String str, String str2, Address address, String str3, String str4, String str5, Address address2, Language language, String str6, Boolean bool, Boolean bool2, LoyaltyInformation loyaltyInformation, VipProgramInformation vipProgramInformation, String str7, Boolean bool3, PersonalInformation personalInformation, PreferencesInformation preferencesInformation, String str8, String str9, String str10) {
        this.age = num;
        this.anniversary = memorableDate;
        this.ageVerificationDetails = ageVerificationDetail;
        this.birthdays = list;
        this.crmInformation = crmInformation;
        this.currency = currency;
        this.customerId = str;
        this.deactivationDate = str2;
        this.defaultAddress = address;
        this.displayUid = str3;
        this.firstName = str4;
        this.name = str5;
        this.guestAddress = address2;
        this.language = language;
        this.lastName = str6;
        this.loyalty = bool;
        this.employeeFlag = bool2;
        this.loyaltyInformation = loyaltyInformation;
        this.vipProgramInformation = vipProgramInformation;
        this.middleName = str7;
        this.newsletterSubscriber = bool3;
        this.personalInformation = personalInformation;
        this.preferencesInformation = preferencesInformation;
        this.title = str8;
        this.titleCode = str9;
        this.uid = str10;
    }

    public /* synthetic */ User(Integer num, MemorableDate memorableDate, AgeVerificationDetail ageVerificationDetail, List list, CrmInformation crmInformation, Currency currency, String str, String str2, Address address, String str3, String str4, String str5, Address address2, Language language, String str6, Boolean bool, Boolean bool2, LoyaltyInformation loyaltyInformation, VipProgramInformation vipProgramInformation, String str7, Boolean bool3, PersonalInformation personalInformation, PreferencesInformation preferencesInformation, String str8, String str9, String str10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : memorableDate, (i11 & 4) != 0 ? null : ageVerificationDetail, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : crmInformation, (i11 & 32) != 0 ? null : currency, (i11 & 64) != 0 ? null : str, (i11 & 128) != 0 ? null : str2, (i11 & 256) != 0 ? null : address, (i11 & 512) != 0 ? null : str3, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str4, (i11 & 2048) != 0 ? null : str5, (i11 & 4096) != 0 ? null : address2, (i11 & 8192) != 0 ? null : language, (i11 & 16384) != 0 ? null : str6, (i11 & 32768) != 0 ? Boolean.FALSE : bool, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? Boolean.FALSE : bool2, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : loyaltyInformation, (i11 & 262144) != 0 ? null : vipProgramInformation, (i11 & 524288) != 0 ? null : str7, (i11 & 1048576) != 0 ? null : bool3, (i11 & 2097152) != 0 ? null : personalInformation, (i11 & 4194304) != 0 ? null : preferencesInformation, (i11 & 8388608) != 0 ? null : str8, (i11 & 16777216) != 0 ? null : str9, (i11 & 33554432) != 0 ? null : str10);
    }
}
