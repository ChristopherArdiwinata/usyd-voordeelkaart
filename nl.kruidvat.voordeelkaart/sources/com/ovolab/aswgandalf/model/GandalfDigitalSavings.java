package com.ovolab.aswgandalf.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: GandalfDigitalSavings.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bï\u0002\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u001d\u0010*\u001a\u00020)2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0007¢\u0006\u0004\b*\u0010+J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010-J\u0012\u0010.\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b.\u0010-J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010-J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010-J\u0012\u00101\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b1\u00102J\u0012\u00103\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b3\u0010-J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010-J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010-J\u0012\u00106\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b6\u0010-J\u0012\u00107\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b7\u0010-J\u0012\u00108\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b8\u0010-J\u0012\u00109\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010-J\u0012\u0010:\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b:\u0010-J\u0012\u0010;\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b;\u0010-J\u0012\u0010<\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b<\u0010-J\u0012\u0010=\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010-J\u0012\u0010>\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b>\u0010-J\u0012\u0010?\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b?\u0010-J\u0012\u0010@\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b@\u0010-J\u0012\u0010A\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bA\u0010-J\u0012\u0010B\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bB\u0010-J\u0012\u0010C\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bC\u0010-J\u0012\u0010D\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bD\u0010-J\u0012\u0010E\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bE\u0010-J\u0012\u0010F\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bF\u0010-J\u0012\u0010G\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bG\u0010-J\u0012\u0010H\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bH\u0010-J\u0012\u0010I\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bI\u0010-J\u0012\u0010J\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010-J\u0012\u0010K\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u0010-Jø\u0002\u0010L\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\bL\u0010MJ\u0010\u0010N\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bN\u0010-J\u0010\u0010O\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\bO\u0010%J\u001a\u0010S\u001a\u00020R2\b\u0010Q\u001a\u0004\u0018\u00010PHÖ\u0003¢\u0006\u0004\bS\u0010TR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010U\u001a\u0004\bV\u0010-R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010U\u001a\u0004\bW\u0010-R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010U\u001a\u0004\bX\u0010-R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010U\u001a\u0004\bY\u0010-R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010Z\u001a\u0004\b[\u00102R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010U\u001a\u0004\b\\\u0010-R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010U\u001a\u0004\b]\u0010-R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010U\u001a\u0004\b^\u0010-R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010U\u001a\u0004\b_\u0010-R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010U\u001a\u0004\b`\u0010-R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010U\u001a\u0004\ba\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010U\u001a\u0004\bb\u0010-R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010U\u001a\u0004\bc\u0010-R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010U\u001a\u0004\bd\u0010-R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010U\u001a\u0004\be\u0010-R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010U\u001a\u0004\bf\u0010-R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010U\u001a\u0004\bg\u0010-R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010U\u001a\u0004\bh\u0010-R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010U\u001a\u0004\bi\u0010-R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010U\u001a\u0004\bj\u0010-R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010U\u001a\u0004\bk\u0010-R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010U\u001a\u0004\bl\u0010-R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010U\u001a\u0004\bm\u0010-R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010U\u001a\u0004\bn\u0010-R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010U\u001a\u0004\bo\u0010-R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010U\u001a\u0004\bp\u0010-R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010U\u001a\u0004\bq\u0010-R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010U\u001a\u0004\br\u0010-R\u001c\u0010 \u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010U\u001a\u0004\bs\u0010-R\u001c\u0010!\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010U\u001a\u0004\bt\u0010-¨\u0006u"}, d2 = {"Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "Lcom/ovolab/aswgandalf/model/GandalfComponent;", "", "accountId", "pageId", "imageTall", "imageWide", "", "fullCard", "earningEndDate", "campaignEndDate", "countdownEarningDateOneDay", "countdownEarningDateMultipleDay", "countdownCampaignDateOneDay", "countdownCampaignDateMultipleDay", "activeStateSubtitle", "hybridStateSubtitle", "inactiveStateSubtitle", "button", "alternativeTitle", "overviewAlternativeTitle", "overviewAlternativeDescription", "overviewAlternativeImage", "topText", "bottomText", "image", "termsConditionsText", "termsConditionsTitle", "termsConditionsContent", "productsTabTitle", "stampsTabTitle", "infoTabTitle", "stampSelectedImage", "stampUnselectedImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/ovolab/aswgandalf/model/GandalfDigitalSavings;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccountId", "getPageId", "getImageTall", "getImageWide", "Ljava/lang/Integer;", "getFullCard", "getEarningEndDate", "getCampaignEndDate", "getCountdownEarningDateOneDay", "getCountdownEarningDateMultipleDay", "getCountdownCampaignDateOneDay", "getCountdownCampaignDateMultipleDay", "getActiveStateSubtitle", "getHybridStateSubtitle", "getInactiveStateSubtitle", "getButton", "getAlternativeTitle", "getOverviewAlternativeTitle", "getOverviewAlternativeDescription", "getOverviewAlternativeImage", "getTopText", "getBottomText", "getImage", "getTermsConditionsText", "getTermsConditionsTitle", "getTermsConditionsContent", "getProductsTabTitle", "getStampsTabTitle", "getInfoTabTitle", "getStampSelectedImage", "getStampUnselectedImage", "aswgandalf_release"}, k = 1, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class GandalfDigitalSavings extends GandalfComponent {
    public static final Parcelable.Creator<GandalfDigitalSavings> CREATOR = new Creator();

    @SerializedName("accountId")
    private final String accountId;

    @SerializedName("activeStateSubtitle")
    private final String activeStateSubtitle;

    @SerializedName("alternativeTitle")
    private final String alternativeTitle;

    @SerializedName("bottomText")
    private final String bottomText;

    @SerializedName("button")
    private final String button;

    @SerializedName("campaignEndDate")
    private final String campaignEndDate;

    @SerializedName("countdownCampaignDateMultipleDay")
    private final String countdownCampaignDateMultipleDay;

    @SerializedName("countdownCampaignDateOneDay")
    private final String countdownCampaignDateOneDay;

    @SerializedName("countdownEarningDateMultipleDay")
    private final String countdownEarningDateMultipleDay;

    @SerializedName("countdownEarningDateOneDay")
    private final String countdownEarningDateOneDay;

    @SerializedName("earningEndDate")
    private final String earningEndDate;

    @SerializedName("fullCard")
    private final Integer fullCard;

    @SerializedName("hybridStateSubtitle")
    private final String hybridStateSubtitle;

    @SerializedName("image")
    private final String image;

    @SerializedName("imageTall")
    private final String imageTall;

    @SerializedName("imageWide")
    private final String imageWide;

    @SerializedName("inactiveStateSubtitle")
    private final String inactiveStateSubtitle;

    @SerializedName("infoTabTitle")
    private final String infoTabTitle;

    @SerializedName("overviewAlternativeDescription")
    private final String overviewAlternativeDescription;

    @SerializedName("overviewAlternativeImage")
    private final String overviewAlternativeImage;

    @SerializedName("overviewAlternativeTitle")
    private final String overviewAlternativeTitle;

    @SerializedName("pageId")
    private final String pageId;

    @SerializedName("productsTabTitle")
    private final String productsTabTitle;

    @SerializedName("stampSelectedImage")
    private final String stampSelectedImage;

    @SerializedName("stampUnselectedImage")
    private final String stampUnselectedImage;

    @SerializedName("stampsTabTitle")
    private final String stampsTabTitle;

    @SerializedName("termsConditionsContent")
    private final String termsConditionsContent;

    @SerializedName("termsConditionsText")
    private final String termsConditionsText;

    @SerializedName("termsConditionsTitle")
    private final String termsConditionsTitle;

    @SerializedName("topText")
    private final String topText;

    /* JADX INFO: compiled from: GandalfDigitalSavings.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<GandalfDigitalSavings> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavings createFromParcel(Parcel parcel) {
            s.i(parcel, "parcel");
            return new GandalfDigitalSavings(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final GandalfDigitalSavings[] newArray(int i11) {
            return new GandalfDigitalSavings[i11];
        }
    }

    public GandalfDigitalSavings() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1073741823, null);
    }

    public static /* synthetic */ GandalfDigitalSavings copy$default(GandalfDigitalSavings gandalfDigitalSavings, String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, int i11, Object obj) {
        String str30;
        String str31;
        String str32 = (i11 & 1) != 0 ? gandalfDigitalSavings.accountId : str;
        String str33 = (i11 & 2) != 0 ? gandalfDigitalSavings.pageId : str2;
        String str34 = (i11 & 4) != 0 ? gandalfDigitalSavings.imageTall : str3;
        String str35 = (i11 & 8) != 0 ? gandalfDigitalSavings.imageWide : str4;
        Integer num2 = (i11 & 16) != 0 ? gandalfDigitalSavings.fullCard : num;
        String str36 = (i11 & 32) != 0 ? gandalfDigitalSavings.earningEndDate : str5;
        String str37 = (i11 & 64) != 0 ? gandalfDigitalSavings.campaignEndDate : str6;
        String str38 = (i11 & 128) != 0 ? gandalfDigitalSavings.countdownEarningDateOneDay : str7;
        String str39 = (i11 & 256) != 0 ? gandalfDigitalSavings.countdownEarningDateMultipleDay : str8;
        String str40 = (i11 & 512) != 0 ? gandalfDigitalSavings.countdownCampaignDateOneDay : str9;
        String str41 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? gandalfDigitalSavings.countdownCampaignDateMultipleDay : str10;
        String str42 = (i11 & 2048) != 0 ? gandalfDigitalSavings.activeStateSubtitle : str11;
        String str43 = (i11 & 4096) != 0 ? gandalfDigitalSavings.hybridStateSubtitle : str12;
        String str44 = (i11 & 8192) != 0 ? gandalfDigitalSavings.inactiveStateSubtitle : str13;
        String str45 = str32;
        String str46 = (i11 & 16384) != 0 ? gandalfDigitalSavings.button : str14;
        String str47 = (i11 & 32768) != 0 ? gandalfDigitalSavings.alternativeTitle : str15;
        String str48 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? gandalfDigitalSavings.overviewAlternativeTitle : str16;
        String str49 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? gandalfDigitalSavings.overviewAlternativeDescription : str17;
        String str50 = (i11 & 262144) != 0 ? gandalfDigitalSavings.overviewAlternativeImage : str18;
        String str51 = (i11 & 524288) != 0 ? gandalfDigitalSavings.topText : str19;
        String str52 = (i11 & 1048576) != 0 ? gandalfDigitalSavings.bottomText : str20;
        String str53 = (i11 & 2097152) != 0 ? gandalfDigitalSavings.image : str21;
        String str54 = (i11 & 4194304) != 0 ? gandalfDigitalSavings.termsConditionsText : str22;
        String str55 = (i11 & 8388608) != 0 ? gandalfDigitalSavings.termsConditionsTitle : str23;
        String str56 = (i11 & 16777216) != 0 ? gandalfDigitalSavings.termsConditionsContent : str24;
        String str57 = (i11 & 33554432) != 0 ? gandalfDigitalSavings.productsTabTitle : str25;
        String str58 = (i11 & 67108864) != 0 ? gandalfDigitalSavings.stampsTabTitle : str26;
        String str59 = (i11 & 134217728) != 0 ? gandalfDigitalSavings.infoTabTitle : str27;
        String str60 = (i11 & 268435456) != 0 ? gandalfDigitalSavings.stampSelectedImage : str28;
        if ((i11 & 536870912) != 0) {
            str31 = str60;
            str30 = gandalfDigitalSavings.stampUnselectedImage;
        } else {
            str30 = str29;
            str31 = str60;
        }
        return gandalfDigitalSavings.copy(str45, str33, str34, str35, num2, str36, str37, str38, str39, str40, str41, str42, str43, str44, str46, str47, str48, str49, str50, str51, str52, str53, str54, str55, str56, str57, str58, str59, str31, str30);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAccountId() {
        return this.accountId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCountdownCampaignDateOneDay() {
        return this.countdownCampaignDateOneDay;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCountdownCampaignDateMultipleDay() {
        return this.countdownCampaignDateMultipleDay;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getActiveStateSubtitle() {
        return this.activeStateSubtitle;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getHybridStateSubtitle() {
        return this.hybridStateSubtitle;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getInactiveStateSubtitle() {
        return this.inactiveStateSubtitle;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getButton() {
        return this.button;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getAlternativeTitle() {
        return this.alternativeTitle;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getOverviewAlternativeTitle() {
        return this.overviewAlternativeTitle;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getOverviewAlternativeDescription() {
        return this.overviewAlternativeDescription;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getOverviewAlternativeImage() {
        return this.overviewAlternativeImage;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageId() {
        return this.pageId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getTopText() {
        return this.topText;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getBottomText() {
        return this.bottomText;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getImage() {
        return this.image;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final String getTermsConditionsText() {
        return this.termsConditionsText;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final String getTermsConditionsTitle() {
        return this.termsConditionsTitle;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final String getTermsConditionsContent() {
        return this.termsConditionsContent;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final String getProductsTabTitle() {
        return this.productsTabTitle;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final String getStampsTabTitle() {
        return this.stampsTabTitle;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final String getInfoTabTitle() {
        return this.infoTabTitle;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getStampSelectedImage() {
        return this.stampSelectedImage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getImageTall() {
        return this.imageTall;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getStampUnselectedImage() {
        return this.stampUnselectedImage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageWide() {
        return this.imageWide;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getFullCard() {
        return this.fullCard;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getEarningEndDate() {
        return this.earningEndDate;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getCampaignEndDate() {
        return this.campaignEndDate;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCountdownEarningDateOneDay() {
        return this.countdownEarningDateOneDay;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getCountdownEarningDateMultipleDay() {
        return this.countdownEarningDateMultipleDay;
    }

    public final GandalfDigitalSavings copy(String accountId, String pageId, String imageTall, String imageWide, Integer fullCard, String earningEndDate, String campaignEndDate, String countdownEarningDateOneDay, String countdownEarningDateMultipleDay, String countdownCampaignDateOneDay, String countdownCampaignDateMultipleDay, String activeStateSubtitle, String hybridStateSubtitle, String inactiveStateSubtitle, String button, String alternativeTitle, String overviewAlternativeTitle, String overviewAlternativeDescription, String overviewAlternativeImage, String topText, String bottomText, String image, String termsConditionsText, String termsConditionsTitle, String termsConditionsContent, String productsTabTitle, String stampsTabTitle, String infoTabTitle, String stampSelectedImage, String stampUnselectedImage) {
        return new GandalfDigitalSavings(accountId, pageId, imageTall, imageWide, fullCard, earningEndDate, campaignEndDate, countdownEarningDateOneDay, countdownEarningDateMultipleDay, countdownCampaignDateOneDay, countdownCampaignDateMultipleDay, activeStateSubtitle, hybridStateSubtitle, inactiveStateSubtitle, button, alternativeTitle, overviewAlternativeTitle, overviewAlternativeDescription, overviewAlternativeImage, topText, bottomText, image, termsConditionsText, termsConditionsTitle, termsConditionsContent, productsTabTitle, stampsTabTitle, infoTabTitle, stampSelectedImage, stampUnselectedImage);
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GandalfDigitalSavings)) {
            return false;
        }
        GandalfDigitalSavings gandalfDigitalSavings = (GandalfDigitalSavings) other;
        return s.e(this.accountId, gandalfDigitalSavings.accountId) && s.e(this.pageId, gandalfDigitalSavings.pageId) && s.e(this.imageTall, gandalfDigitalSavings.imageTall) && s.e(this.imageWide, gandalfDigitalSavings.imageWide) && s.e(this.fullCard, gandalfDigitalSavings.fullCard) && s.e(this.earningEndDate, gandalfDigitalSavings.earningEndDate) && s.e(this.campaignEndDate, gandalfDigitalSavings.campaignEndDate) && s.e(this.countdownEarningDateOneDay, gandalfDigitalSavings.countdownEarningDateOneDay) && s.e(this.countdownEarningDateMultipleDay, gandalfDigitalSavings.countdownEarningDateMultipleDay) && s.e(this.countdownCampaignDateOneDay, gandalfDigitalSavings.countdownCampaignDateOneDay) && s.e(this.countdownCampaignDateMultipleDay, gandalfDigitalSavings.countdownCampaignDateMultipleDay) && s.e(this.activeStateSubtitle, gandalfDigitalSavings.activeStateSubtitle) && s.e(this.hybridStateSubtitle, gandalfDigitalSavings.hybridStateSubtitle) && s.e(this.inactiveStateSubtitle, gandalfDigitalSavings.inactiveStateSubtitle) && s.e(this.button, gandalfDigitalSavings.button) && s.e(this.alternativeTitle, gandalfDigitalSavings.alternativeTitle) && s.e(this.overviewAlternativeTitle, gandalfDigitalSavings.overviewAlternativeTitle) && s.e(this.overviewAlternativeDescription, gandalfDigitalSavings.overviewAlternativeDescription) && s.e(this.overviewAlternativeImage, gandalfDigitalSavings.overviewAlternativeImage) && s.e(this.topText, gandalfDigitalSavings.topText) && s.e(this.bottomText, gandalfDigitalSavings.bottomText) && s.e(this.image, gandalfDigitalSavings.image) && s.e(this.termsConditionsText, gandalfDigitalSavings.termsConditionsText) && s.e(this.termsConditionsTitle, gandalfDigitalSavings.termsConditionsTitle) && s.e(this.termsConditionsContent, gandalfDigitalSavings.termsConditionsContent) && s.e(this.productsTabTitle, gandalfDigitalSavings.productsTabTitle) && s.e(this.stampsTabTitle, gandalfDigitalSavings.stampsTabTitle) && s.e(this.infoTabTitle, gandalfDigitalSavings.infoTabTitle) && s.e(this.stampSelectedImage, gandalfDigitalSavings.stampSelectedImage) && s.e(this.stampUnselectedImage, gandalfDigitalSavings.stampUnselectedImage);
    }

    public final String getAccountId() {
        return this.accountId;
    }

    public final String getActiveStateSubtitle() {
        return this.activeStateSubtitle;
    }

    public final String getAlternativeTitle() {
        return this.alternativeTitle;
    }

    public final String getBottomText() {
        return this.bottomText;
    }

    public final String getButton() {
        return this.button;
    }

    public final String getCampaignEndDate() {
        return this.campaignEndDate;
    }

    public final String getCountdownCampaignDateMultipleDay() {
        return this.countdownCampaignDateMultipleDay;
    }

    public final String getCountdownCampaignDateOneDay() {
        return this.countdownCampaignDateOneDay;
    }

    public final String getCountdownEarningDateMultipleDay() {
        return this.countdownEarningDateMultipleDay;
    }

    public final String getCountdownEarningDateOneDay() {
        return this.countdownEarningDateOneDay;
    }

    public final String getEarningEndDate() {
        return this.earningEndDate;
    }

    public final Integer getFullCard() {
        return this.fullCard;
    }

    public final String getHybridStateSubtitle() {
        return this.hybridStateSubtitle;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getImageTall() {
        return this.imageTall;
    }

    public final String getImageWide() {
        return this.imageWide;
    }

    public final String getInactiveStateSubtitle() {
        return this.inactiveStateSubtitle;
    }

    public final String getInfoTabTitle() {
        return this.infoTabTitle;
    }

    public final String getOverviewAlternativeDescription() {
        return this.overviewAlternativeDescription;
    }

    public final String getOverviewAlternativeImage() {
        return this.overviewAlternativeImage;
    }

    public final String getOverviewAlternativeTitle() {
        return this.overviewAlternativeTitle;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getProductsTabTitle() {
        return this.productsTabTitle;
    }

    public final String getStampSelectedImage() {
        return this.stampSelectedImage;
    }

    public final String getStampUnselectedImage() {
        return this.stampUnselectedImage;
    }

    public final String getStampsTabTitle() {
        return this.stampsTabTitle;
    }

    public final String getTermsConditionsContent() {
        return this.termsConditionsContent;
    }

    public final String getTermsConditionsText() {
        return this.termsConditionsText;
    }

    public final String getTermsConditionsTitle() {
        return this.termsConditionsTitle;
    }

    public final String getTopText() {
        return this.topText;
    }

    public int hashCode() {
        String str = this.accountId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imageTall;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageWide;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.fullCard;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.earningEndDate;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.campaignEndDate;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.countdownEarningDateOneDay;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.countdownEarningDateMultipleDay;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.countdownCampaignDateOneDay;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.countdownCampaignDateMultipleDay;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.activeStateSubtitle;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.hybridStateSubtitle;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.inactiveStateSubtitle;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.button;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.alternativeTitle;
        int iHashCode16 = (iHashCode15 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.overviewAlternativeTitle;
        int iHashCode17 = (iHashCode16 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.overviewAlternativeDescription;
        int iHashCode18 = (iHashCode17 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.overviewAlternativeImage;
        int iHashCode19 = (iHashCode18 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.topText;
        int iHashCode20 = (iHashCode19 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.bottomText;
        int iHashCode21 = (iHashCode20 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.image;
        int iHashCode22 = (iHashCode21 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.termsConditionsText;
        int iHashCode23 = (iHashCode22 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.termsConditionsTitle;
        int iHashCode24 = (iHashCode23 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.termsConditionsContent;
        int iHashCode25 = (iHashCode24 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.productsTabTitle;
        int iHashCode26 = (iHashCode25 + (str25 == null ? 0 : str25.hashCode())) * 31;
        String str26 = this.stampsTabTitle;
        int iHashCode27 = (iHashCode26 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.infoTabTitle;
        int iHashCode28 = (iHashCode27 + (str27 == null ? 0 : str27.hashCode())) * 31;
        String str28 = this.stampSelectedImage;
        int iHashCode29 = (iHashCode28 + (str28 == null ? 0 : str28.hashCode())) * 31;
        String str29 = this.stampUnselectedImage;
        return iHashCode29 + (str29 != null ? str29.hashCode() : 0);
    }

    public String toString() {
        return "GandalfDigitalSavings(accountId=" + this.accountId + ", pageId=" + this.pageId + ", imageTall=" + this.imageTall + ", imageWide=" + this.imageWide + ", fullCard=" + this.fullCard + ", earningEndDate=" + this.earningEndDate + ", campaignEndDate=" + this.campaignEndDate + ", countdownEarningDateOneDay=" + this.countdownEarningDateOneDay + ", countdownEarningDateMultipleDay=" + this.countdownEarningDateMultipleDay + ", countdownCampaignDateOneDay=" + this.countdownCampaignDateOneDay + ", countdownCampaignDateMultipleDay=" + this.countdownCampaignDateMultipleDay + ", activeStateSubtitle=" + this.activeStateSubtitle + ", hybridStateSubtitle=" + this.hybridStateSubtitle + ", inactiveStateSubtitle=" + this.inactiveStateSubtitle + ", button=" + this.button + ", alternativeTitle=" + this.alternativeTitle + ", overviewAlternativeTitle=" + this.overviewAlternativeTitle + ", overviewAlternativeDescription=" + this.overviewAlternativeDescription + ", overviewAlternativeImage=" + this.overviewAlternativeImage + ", topText=" + this.topText + ", bottomText=" + this.bottomText + ", image=" + this.image + ", termsConditionsText=" + this.termsConditionsText + ", termsConditionsTitle=" + this.termsConditionsTitle + ", termsConditionsContent=" + this.termsConditionsContent + ", productsTabTitle=" + this.productsTabTitle + ", stampsTabTitle=" + this.stampsTabTitle + ", infoTabTitle=" + this.infoTabTitle + ", stampSelectedImage=" + this.stampSelectedImage + ", stampUnselectedImage=" + this.stampUnselectedImage + ')';
    }

    @Override // com.ovolab.aswgandalf.model.GandalfComponent, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        s.i(dest, "dest");
        dest.writeString(this.accountId);
        dest.writeString(this.pageId);
        dest.writeString(this.imageTall);
        dest.writeString(this.imageWide);
        Integer num = this.fullCard;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        dest.writeString(this.earningEndDate);
        dest.writeString(this.campaignEndDate);
        dest.writeString(this.countdownEarningDateOneDay);
        dest.writeString(this.countdownEarningDateMultipleDay);
        dest.writeString(this.countdownCampaignDateOneDay);
        dest.writeString(this.countdownCampaignDateMultipleDay);
        dest.writeString(this.activeStateSubtitle);
        dest.writeString(this.hybridStateSubtitle);
        dest.writeString(this.inactiveStateSubtitle);
        dest.writeString(this.button);
        dest.writeString(this.alternativeTitle);
        dest.writeString(this.overviewAlternativeTitle);
        dest.writeString(this.overviewAlternativeDescription);
        dest.writeString(this.overviewAlternativeImage);
        dest.writeString(this.topText);
        dest.writeString(this.bottomText);
        dest.writeString(this.image);
        dest.writeString(this.termsConditionsText);
        dest.writeString(this.termsConditionsTitle);
        dest.writeString(this.termsConditionsContent);
        dest.writeString(this.productsTabTitle);
        dest.writeString(this.stampsTabTitle);
        dest.writeString(this.infoTabTitle);
        dest.writeString(this.stampSelectedImage);
        dest.writeString(this.stampUnselectedImage);
    }

    public GandalfDigitalSavings(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29) {
        super(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
        this.accountId = str;
        this.pageId = str2;
        this.imageTall = str3;
        this.imageWide = str4;
        this.fullCard = num;
        this.earningEndDate = str5;
        this.campaignEndDate = str6;
        this.countdownEarningDateOneDay = str7;
        this.countdownEarningDateMultipleDay = str8;
        this.countdownCampaignDateOneDay = str9;
        this.countdownCampaignDateMultipleDay = str10;
        this.activeStateSubtitle = str11;
        this.hybridStateSubtitle = str12;
        this.inactiveStateSubtitle = str13;
        this.button = str14;
        this.alternativeTitle = str15;
        this.overviewAlternativeTitle = str16;
        this.overviewAlternativeDescription = str17;
        this.overviewAlternativeImage = str18;
        this.topText = str19;
        this.bottomText = str20;
        this.image = str21;
        this.termsConditionsText = str22;
        this.termsConditionsTitle = str23;
        this.termsConditionsContent = str24;
        this.productsTabTitle = str25;
        this.stampsTabTitle = str26;
        this.infoTabTitle = str27;
        this.stampSelectedImage = str28;
        this.stampUnselectedImage = str29;
    }

    public /* synthetic */ GandalfDigitalSavings(String str, String str2, String str3, String str4, Integer num, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, String str27, String str28, String str29, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : str4, (i11 & 16) != 0 ? null : num, (i11 & 32) != 0 ? null : str5, (i11 & 64) != 0 ? null : str6, (i11 & 128) != 0 ? null : str7, (i11 & 256) != 0 ? null : str8, (i11 & 512) != 0 ? null : str9, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str10, (i11 & 2048) != 0 ? null : str11, (i11 & 4096) != 0 ? null : str12, (i11 & 8192) != 0 ? null : str13, (i11 & 16384) != 0 ? null : str14, (i11 & 32768) != 0 ? null : str15, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? null : str16, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? null : str17, (i11 & 262144) != 0 ? null : str18, (i11 & 524288) != 0 ? null : str19, (i11 & 1048576) != 0 ? null : str20, (i11 & 2097152) != 0 ? null : str21, (i11 & 4194304) != 0 ? null : str22, (i11 & 8388608) != 0 ? null : str23, (i11 & 16777216) != 0 ? null : str24, (i11 & 33554432) != 0 ? null : str25, (i11 & 67108864) != 0 ? null : str26, (i11 & 134217728) != 0 ? null : str27, (i11 & 268435456) != 0 ? null : str28, (i11 & 536870912) != 0 ? null : str29);
    }
}
