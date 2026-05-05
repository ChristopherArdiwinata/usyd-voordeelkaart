package com.ovolab.asw.consumer2.forms.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.adyen.threeds2.R;
import com.google.gson.annotations.SerializedName;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import com.ovolab.asw.consumer2.forms.models.constraint.FieldType;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;

/* JADX INFO: compiled from: Field.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bR\b\u0087\b\u0018\u00002\u00020\u0001B\u00ad\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0018\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010\u00052\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000b¢\u0006\u0004\b'\u0010(JA\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00022\u0006\u0010$\u001a\u00020#2\u0006\u0010*\u001a\u00020)2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020#0+2\b\b\u0002\u0010-\u001a\u00020\u000b¢\u0006\u0004\b/\u00100J\u001d\u00105\u001a\u0002042\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020\u0018¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u0018¢\u0006\u0004\b7\u00108J\u0018\u00109\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b=\u0010:J\u0012\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b>\u0010<J\u0012\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b?\u0010<J\u0010\u0010@\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b@\u0010<J\u0010\u0010A\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\bA\u0010(J\u0012\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bB\u0010<J\u0012\u0010C\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bC\u0010<J\u0012\u0010D\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bD\u0010<J\u0012\u0010E\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bE\u0010<J\u0012\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bF\u0010<J\u0012\u0010G\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\bG\u0010HJ\u0012\u0010I\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bI\u0010<J\u0018\u0010J\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bJ\u0010:J\u0018\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bK\u0010:J\u0012\u0010L\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bL\u0010MJ\u0012\u0010N\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\bN\u0010MJ\u0012\u0010O\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bO\u0010<J\u0018\u0010P\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\bP\u0010:J\u0012\u0010Q\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bQ\u0010<J\u0012\u0010R\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\bR\u0010<J\u0012\u0010S\u001a\u0004\u0018\u00010\u001fHÆ\u0003¢\u0006\u0004\bS\u0010TJ¾\u0002\u0010U\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00022\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00022\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u001fHÆ\u0001¢\u0006\u0004\bU\u0010VJ\u0010\u0010W\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\bW\u0010<J\u0010\u0010X\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\bX\u00108J\u001a\u0010Z\u001a\u00020\u000b2\b\u0010Y\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\bZ\u0010[R*\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\\\u001a\u0004\b]\u0010:\"\u0004\b^\u0010_R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010`\u001a\u0004\ba\u0010<R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\\\u001a\u0004\bb\u0010:R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010`\u001a\u0004\bc\u0010<R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010`\u001a\u0004\bd\u0010<R\u001a\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010`\u001a\u0004\be\u0010<R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010f\u001a\u0004\bg\u0010(R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010`\u001a\u0004\bh\u0010<R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010`\u001a\u0004\bi\u0010<\"\u0004\bj\u0010kR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010`\u001a\u0004\bl\u0010<R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010`\u001a\u0004\bm\u0010<R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010`\u001a\u0004\bn\u0010<R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010o\u001a\u0004\bp\u0010HR\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010`\u001a\u0004\bq\u0010<R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\\\u001a\u0004\br\u0010:R\"\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\\\u001a\u0004\bs\u0010:R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010t\u001a\u0004\bu\u0010MR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010t\u001a\u0004\bv\u0010MR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010`\u001a\u0004\bw\u0010<R\"\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\\\u001a\u0004\bx\u0010:R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010`\u001a\u0004\by\u0010<R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010`\u001a\u0004\bz\u0010<R\u001c\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010{\u001a\u0004\b|\u0010TR+\u0010}\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u001b\n\u0004\b}\u0010f\u0012\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0004\b~\u0010(\"\u0005\b\u007f\u0010\u0080\u0001R'\u0010\u0083\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0083\u0001\u0010f\u001a\u0005\b\u0084\u0001\u0010(\"\u0006\b\u0085\u0001\u0010\u0080\u0001¨\u0006\u0086\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/models/Field;", "Landroid/os/Parcelable;", "", "Lcom/ovolab/asw/consumer2/forms/models/constraint/Constraint;", "constraints", "", OTUXParamsKeys.OT_UX_DESCRIPTION, "dtoFields", "label", "placeholder", "name", "", "readOnly", "subtitle", OTUXParamsKeys.OT_UX_TITLE, "tooltip", "tr35DateFormat", "dateFormat", "Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;", "type", "defaultValue", "Lcom/ovolab/asw/consumer2/forms/models/Label;", "values", "fields", "", "minNestedBlocks", "maxNestedBlocks", "mask", "whenDefined", "imageUrl", "questionCode", "", "leftDateOffset", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "", "element", "elementIsAllowed", "(Ljava/lang/Object;)Ljava/lang/String;", "isRequired", "()Z", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "step", "", "providedForm", "checkDeferred", "Lcom/ovolab/asw/consumer2/forms/models/ConstraintValidation;", "validateElement", "(Ljava/lang/Object;Lcom/ovolab/asw/consumer2/forms/models/Step;Ljava/util/Map;Z)Ljava/util/List;", "Landroid/os/Parcel;", "dest", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "()Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;", "component14", "component15", "component16", "component17", "()Ljava/lang/Integer;", "component18", "component19", "component20", "component21", "component22", "component23", "()Ljava/lang/Long;", "copy", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/ovolab/asw/consumer2/forms/models/Field;", "toString", "hashCode", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getConstraints", "setConstraints", "(Ljava/util/List;)V", "Ljava/lang/String;", "getDescription", "getDtoFields", "getLabel", "getPlaceholder", "getName", "Z", "getReadOnly", "getSubtitle", "getTitle", "setTitle", "(Ljava/lang/String;)V", "getTooltip", "getTr35DateFormat", "getDateFormat", "Lcom/ovolab/asw/consumer2/forms/models/constraint/FieldType;", "getType", "getDefaultValue", "getValues", "getFields", "Ljava/lang/Integer;", "getMinNestedBlocks", "getMaxNestedBlocks", "getMask", "getWhenDefined", "getImageUrl", "getQuestionCode", "Ljava/lang/Long;", "getLeftDateOffset", "blockValidation", "getBlockValidation", "setBlockValidation", "(Z)V", "getBlockValidation$annotations", "()V", "forceRequired", "getForceRequired", "setForceRequired", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final /* data */ class Field implements Parcelable {
    public static final Parcelable.Creator<Field> CREATOR = new Creator();
    private transient boolean blockValidation;

    @SerializedName("constraints")
    private List<Constraint> constraints;

    @SerializedName("dateFormat")
    private final String dateFormat;

    @SerializedName("defaultValue")
    private final String defaultValue;

    @SerializedName(OTUXParamsKeys.OT_UX_DESCRIPTION)
    private final String description;

    @SerializedName("dtoFields")
    private final List<String> dtoFields;

    @SerializedName("fields")
    private final List<Field> fields;
    private boolean forceRequired;

    @SerializedName("imageUrl")
    private final String imageUrl;

    @SerializedName("label")
    private final String label;

    @SerializedName("leftDateOffset")
    private final Long leftDateOffset;

    @SerializedName("mask")
    private final String mask;

    @SerializedName("maxNestedBlocks")
    private final Integer maxNestedBlocks;

    @SerializedName("minNestedBlocks")
    private final Integer minNestedBlocks;

    @SerializedName("name")
    private final String name;

    @SerializedName("placeholder")
    private final String placeholder;

    @SerializedName("questionCode")
    private final String questionCode;

    @SerializedName("readOnly")
    private final boolean readOnly;

    @SerializedName("subtitle")
    private final String subtitle;

    @SerializedName(OTUXParamsKeys.OT_UX_TITLE)
    private String title;

    @SerializedName("tooltip")
    private final String tooltip;

    @SerializedName("tr35DateFormat")
    private final String tr35DateFormat;

    @SerializedName("type")
    private final FieldType type;

    @SerializedName("values")
    private final List<Label> values;

    @SerializedName("whenDefined")
    private final List<String> whenDefined;

    /* JADX INFO: compiled from: Field.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Creator implements Parcelable.Creator<Field> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Field createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            ArrayList arrayList3;
            s.i(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i11 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i11);
                for (int i12 = 0; i12 != i11; i12++) {
                    arrayList4.add(Constraint.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList4;
            }
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            boolean z11 = parcel.readInt() != 0;
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            FieldType fieldTypeValueOf = parcel.readInt() == 0 ? null : FieldType.valueOf(parcel.readString());
            String string10 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i13 = parcel.readInt();
                ArrayList arrayList5 = new ArrayList(i13);
                for (int i14 = 0; i14 != i13; i14++) {
                    arrayList5.add(Label.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList5;
            }
            if (parcel.readInt() == 0) {
                arrayList3 = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList6 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList6.add(Field.CREATOR.createFromParcel(parcel));
                }
                arrayList3 = arrayList6;
            }
            return new Field(arrayList, string, arrayListCreateStringArrayList, string2, string3, string4, z11, string5, string6, string7, string8, string9, fieldTypeValueOf, string10, arrayList2, arrayList3, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readString(), parcel.createStringArrayList(), parcel.readString(), parcel.readString(), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final Field[] newArray(int i11) {
            return new Field[i11];
        }
    }

    public Field(List<Constraint> list, String str, List<String> list2, String str2, String str3, String name, boolean z11, String str4, String str5, String str6, String str7, String str8, FieldType fieldType, String str9, List<Label> list3, List<Field> list4, Integer num, Integer num2, String str10, List<String> list5, String str11, String str12, Long l11) {
        s.i(name, "name");
        this.constraints = list;
        this.description = str;
        this.dtoFields = list2;
        this.label = str2;
        this.placeholder = str3;
        this.name = name;
        this.readOnly = z11;
        this.subtitle = str4;
        this.title = str5;
        this.tooltip = str6;
        this.tr35DateFormat = str7;
        this.dateFormat = str8;
        this.type = fieldType;
        this.defaultValue = str9;
        this.values = list3;
        this.fields = list4;
        this.minNestedBlocks = num;
        this.maxNestedBlocks = num2;
        this.mask = str10;
        this.whenDefined = list5;
        this.imageUrl = str11;
        this.questionCode = str12;
        this.leftDateOffset = l11;
        this.blockValidation = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Field copy$default(Field field, List list, String str, List list2, String str2, String str3, String str4, boolean z11, String str5, String str6, String str7, String str8, String str9, FieldType fieldType, String str10, List list3, List list4, Integer num, Integer num2, String str11, List list5, String str12, String str13, Long l11, int i11, Object obj) {
        Long l12;
        String str14;
        List list6 = (i11 & 1) != 0 ? field.constraints : list;
        String str15 = (i11 & 2) != 0 ? field.description : str;
        List list7 = (i11 & 4) != 0 ? field.dtoFields : list2;
        String str16 = (i11 & 8) != 0 ? field.label : str2;
        String str17 = (i11 & 16) != 0 ? field.placeholder : str3;
        String str18 = (i11 & 32) != 0 ? field.name : str4;
        boolean z12 = (i11 & 64) != 0 ? field.readOnly : z11;
        String str19 = (i11 & 128) != 0 ? field.subtitle : str5;
        String str20 = (i11 & 256) != 0 ? field.title : str6;
        String str21 = (i11 & 512) != 0 ? field.tooltip : str7;
        String str22 = (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? field.tr35DateFormat : str8;
        String str23 = (i11 & 2048) != 0 ? field.dateFormat : str9;
        FieldType fieldType2 = (i11 & 4096) != 0 ? field.type : fieldType;
        String str24 = (i11 & 8192) != 0 ? field.defaultValue : str10;
        List list8 = list6;
        List list9 = (i11 & 16384) != 0 ? field.values : list3;
        List list10 = (i11 & 32768) != 0 ? field.fields : list4;
        Integer num3 = (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? field.minNestedBlocks : num;
        Integer num4 = (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? field.maxNestedBlocks : num2;
        String str25 = (i11 & 262144) != 0 ? field.mask : str11;
        List list11 = (i11 & 524288) != 0 ? field.whenDefined : list5;
        String str26 = (i11 & 1048576) != 0 ? field.imageUrl : str12;
        String str27 = (i11 & 2097152) != 0 ? field.questionCode : str13;
        if ((i11 & 4194304) != 0) {
            str14 = str27;
            l12 = field.leftDateOffset;
        } else {
            l12 = l11;
            str14 = str27;
        }
        return field.copy(list8, str15, list7, str16, str17, str18, z12, str19, str20, str21, str22, str23, fieldType2, str24, list9, list10, num3, num4, str25, list11, str26, str14, l12);
    }

    private final String elementIsAllowed(Object element) {
        Object next;
        List<Label> list = this.values;
        if (list == null) {
            return "Empty allowed values list for field " + this.name + " of type " + this.type;
        }
        ArrayList arrayList = new ArrayList(u.y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Label) it.next()).getName());
        }
        String str = element instanceof String ? (String) element : null;
        if (str == null) {
            return "Expected string value for field " + this.name + " of type " + this.type;
        }
        int size = arrayList.size();
        if (size <= 0) {
            return null;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
            if (s.e((String) next, str)) {
                break;
            }
        }
        if (next != null) {
            return null;
        }
        if (size == 1) {
            return "Found " + str + " but expected " + ((String) u.s0(arrayList));
        }
        return "Found " + str + " but expected one of " + u.C0(arrayList, ",", "\"", "\"", 0, null, null, 56, null);
    }

    public static /* synthetic */ List validateElement$default(Field field, Object obj, Step step, Map map, boolean z11, int i11, Object obj2) {
        if ((i11 & 8) != 0) {
            z11 = true;
        }
        return field.validateElement(obj, step, map, z11);
    }

    public final List<Constraint> component1() {
        return this.constraints;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getTooltip() {
        return this.tooltip;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getTr35DateFormat() {
        return this.tr35DateFormat;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDateFormat() {
        return this.dateFormat;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final FieldType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getDefaultValue() {
        return this.defaultValue;
    }

    public final List<Label> component15() {
        return this.values;
    }

    public final List<Field> component16() {
        return this.fields;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getMinNestedBlocks() {
        return this.minNestedBlocks;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final Integer getMaxNestedBlocks() {
        return this.maxNestedBlocks;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getMask() {
        return this.mask;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final List<String> component20() {
        return this.whenDefined;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final String getQuestionCode() {
        return this.questionCode;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final Long getLeftDateOffset() {
        return this.leftDateOffset;
    }

    public final List<String> component3() {
        return this.dtoFields;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getReadOnly() {
        return this.readOnly;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public final Field copy(List<Constraint> constraints, String description, List<String> dtoFields, String label, String placeholder, String name, boolean readOnly, String subtitle, String title, String tooltip, String tr35DateFormat, String dateFormat, FieldType type, String defaultValue, List<Label> values, List<Field> fields, Integer minNestedBlocks, Integer maxNestedBlocks, String mask, List<String> whenDefined, String imageUrl, String questionCode, Long leftDateOffset) {
        s.i(name, "name");
        return new Field(constraints, description, dtoFields, label, placeholder, name, readOnly, subtitle, title, tooltip, tr35DateFormat, dateFormat, type, defaultValue, values, fields, minNestedBlocks, maxNestedBlocks, mask, whenDefined, imageUrl, questionCode, leftDateOffset);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Field)) {
            return false;
        }
        Field field = (Field) other;
        return s.e(this.constraints, field.constraints) && s.e(this.description, field.description) && s.e(this.dtoFields, field.dtoFields) && s.e(this.label, field.label) && s.e(this.placeholder, field.placeholder) && s.e(this.name, field.name) && this.readOnly == field.readOnly && s.e(this.subtitle, field.subtitle) && s.e(this.title, field.title) && s.e(this.tooltip, field.tooltip) && s.e(this.tr35DateFormat, field.tr35DateFormat) && s.e(this.dateFormat, field.dateFormat) && this.type == field.type && s.e(this.defaultValue, field.defaultValue) && s.e(this.values, field.values) && s.e(this.fields, field.fields) && s.e(this.minNestedBlocks, field.minNestedBlocks) && s.e(this.maxNestedBlocks, field.maxNestedBlocks) && s.e(this.mask, field.mask) && s.e(this.whenDefined, field.whenDefined) && s.e(this.imageUrl, field.imageUrl) && s.e(this.questionCode, field.questionCode) && s.e(this.leftDateOffset, field.leftDateOffset);
    }

    public final boolean getBlockValidation() {
        return this.blockValidation;
    }

    public final List<Constraint> getConstraints() {
        return this.constraints;
    }

    public final String getDateFormat() {
        return this.dateFormat;
    }

    public final String getDefaultValue() {
        return this.defaultValue;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<String> getDtoFields() {
        return this.dtoFields;
    }

    public final List<Field> getFields() {
        return this.fields;
    }

    public final boolean getForceRequired() {
        return this.forceRequired;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Long getLeftDateOffset() {
        return this.leftDateOffset;
    }

    public final String getMask() {
        return this.mask;
    }

    public final Integer getMaxNestedBlocks() {
        return this.maxNestedBlocks;
    }

    public final Integer getMinNestedBlocks() {
        return this.minNestedBlocks;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final String getQuestionCode() {
        return this.questionCode;
    }

    public final boolean getReadOnly() {
        return this.readOnly;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getTooltip() {
        return this.tooltip;
    }

    public final String getTr35DateFormat() {
        return this.tr35DateFormat;
    }

    public final FieldType getType() {
        return this.type;
    }

    public final List<Label> getValues() {
        return this.values;
    }

    public final List<String> getWhenDefined() {
        return this.whenDefined;
    }

    public int hashCode() {
        List<Constraint> list = this.constraints;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list2 = this.dtoFields;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str2 = this.label;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.placeholder;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.name.hashCode()) * 31) + Boolean.hashCode(this.readOnly)) * 31;
        String str4 = this.subtitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.title;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.tooltip;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.tr35DateFormat;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.dateFormat;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        FieldType fieldType = this.type;
        int iHashCode11 = (iHashCode10 + (fieldType == null ? 0 : fieldType.hashCode())) * 31;
        String str9 = this.defaultValue;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        List<Label> list3 = this.values;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Field> list4 = this.fields;
        int iHashCode14 = (iHashCode13 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Integer num = this.minNestedBlocks;
        int iHashCode15 = (iHashCode14 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxNestedBlocks;
        int iHashCode16 = (iHashCode15 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str10 = this.mask;
        int iHashCode17 = (iHashCode16 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<String> list5 = this.whenDefined;
        int iHashCode18 = (iHashCode17 + (list5 == null ? 0 : list5.hashCode())) * 31;
        String str11 = this.imageUrl;
        int iHashCode19 = (iHashCode18 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.questionCode;
        int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Long l11 = this.leftDateOffset;
        return iHashCode20 + (l11 != null ? l11.hashCode() : 0);
    }

    public final boolean isRequired() {
        if (this.forceRequired) {
            return true;
        }
        List<Constraint> list = this.constraints;
        if (list == null || list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((Constraint) it.next()).isRequired()) {
                return true;
            }
        }
        return false;
    }

    public final void setBlockValidation(boolean z11) {
        this.blockValidation = z11;
    }

    public final void setConstraints(List<Constraint> list) {
        this.constraints = list;
    }

    public final void setForceRequired(boolean z11) {
        this.forceRequired = z11;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        return "Field(constraints=" + this.constraints + ", description=" + this.description + ", dtoFields=" + this.dtoFields + ", label=" + this.label + ", placeholder=" + this.placeholder + ", name=" + this.name + ", readOnly=" + this.readOnly + ", subtitle=" + this.subtitle + ", title=" + this.title + ", tooltip=" + this.tooltip + ", tr35DateFormat=" + this.tr35DateFormat + ", dateFormat=" + this.dateFormat + ", type=" + this.type + ", defaultValue=" + this.defaultValue + ", values=" + this.values + ", fields=" + this.fields + ", minNestedBlocks=" + this.minNestedBlocks + ", maxNestedBlocks=" + this.maxNestedBlocks + ", mask=" + this.mask + ", whenDefined=" + this.whenDefined + ", imageUrl=" + this.imageUrl + ", questionCode=" + this.questionCode + ", leftDateOffset=" + this.leftDateOffset + ')';
    }

    public final List<ConstraintValidation> validateElement(Object element, Step step, Map<String, ? extends Object> providedForm, boolean checkDeferred) {
        Collection arrayList;
        s.i(element, "element");
        s.i(step, "step");
        s.i(providedForm, "providedForm");
        List<ConstraintValidation> listN1 = null;
        if (checkDeferred) {
            arrayList = this.constraints;
        } else {
            List<Constraint> list = this.constraints;
            if (list != null) {
                arrayList = new ArrayList();
                for (Object obj : list) {
                    Constraint constraint = (Constraint) obj;
                    if (!constraint.getDeferred() || constraint.isRequired()) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = null;
            }
        }
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(u.y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Constraint) it.next()).validateElement(element, step, providedForm));
            }
            listN1 = u.n1(arrayList2);
        }
        return listN1 == null ? u.n() : listN1;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        s.i(dest, "dest");
        List<Constraint> list = this.constraints;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Constraint> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.description);
        dest.writeStringList(this.dtoFields);
        dest.writeString(this.label);
        dest.writeString(this.placeholder);
        dest.writeString(this.name);
        dest.writeInt(this.readOnly ? 1 : 0);
        dest.writeString(this.subtitle);
        dest.writeString(this.title);
        dest.writeString(this.tooltip);
        dest.writeString(this.tr35DateFormat);
        dest.writeString(this.dateFormat);
        FieldType fieldType = this.type;
        if (fieldType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(fieldType.name());
        }
        dest.writeString(this.defaultValue);
        List<Label> list2 = this.values;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<Label> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, flags);
            }
        }
        List<Field> list3 = this.fields;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<Field> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        Integer num = this.minNestedBlocks;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.maxNestedBlocks;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.mask);
        dest.writeStringList(this.whenDefined);
        dest.writeString(this.imageUrl);
        dest.writeString(this.questionCode);
        Long l11 = this.leftDateOffset;
        if (l11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l11.longValue());
        }
    }

    public static /* synthetic */ void getBlockValidation$annotations() {
    }

    public /* synthetic */ Field(List list, String str, List list2, String str2, String str3, String str4, boolean z11, String str5, String str6, String str7, String str8, String str9, FieldType fieldType, String str10, List list3, List list4, Integer num, Integer num2, String str11, List list5, String str12, String str13, Long l11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i11 & 2) != 0 ? null : str, list2, (i11 & 8) != 0 ? null : str2, (i11 & 16) != 0 ? null : str3, str4, z11, (i11 & 128) != 0 ? null : str5, (i11 & 256) != 0 ? null : str6, (i11 & 512) != 0 ? null : str7, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? null : str8, (i11 & 2048) != 0 ? null : str9, (i11 & 4096) != 0 ? null : fieldType, (i11 & 8192) != 0 ? null : str10, (i11 & 16384) != 0 ? null : list3, (32768 & i11) != 0 ? null : list4, (65536 & i11) != 0 ? null : num, (131072 & i11) != 0 ? null : num2, (262144 & i11) != 0 ? null : str11, (524288 & i11) != 0 ? null : list5, (1048576 & i11) != 0 ? null : str12, (2097152 & i11) != 0 ? null : str13, (i11 & 4194304) != 0 ? null : l11);
    }
}
