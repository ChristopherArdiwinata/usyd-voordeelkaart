package com.ovolab.asw.consumer2.forms.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.adyen.threeds2.R;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.ovolab.asw.consumer2.forms.ext.EditTextExtKt;
import com.ovolab.asw.consumer2.forms.ext.ListExtKt;
import com.ovolab.asw.consumer2.forms.models.Field;
import com.ovolab.asw.consumer2.forms.models.Form;
import com.ovolab.asw.consumer2.forms.models.FormError;
import com.ovolab.asw.consumer2.forms.models.Step;
import com.ovolab.asw.consumer2.forms.models.constraint.Constraint;
import com.ovolab.asw.consumer2.forms.models.constraint.variant.ConstraintType;
import com.ovolab.asw.consumer2.forms.ui.FormEditText;
import com.ovolab.asw.consumer2.forms.ui.FormView;
import f70.e1;
import f70.o0;
import f70.p0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FormEditText.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b1\u0018\u00002\u00020\u00012\u00020\u0002:\u0002ë\u0001B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJE\u0010\"\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u000b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\r2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b(\u0010'J³\u0001\u0010=\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0018\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-0 2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020302\u0012\u0004\u0012\u00020\r012\u0006\u00105\u001a\u00020\u000b2\u0006\u00107\u001a\u0002062\u0006\u0010\u001d\u001a\u00020\u000b2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010 2\b\u00108\u001a\u0004\u0018\u00010\u00072\u0006\u00109\u001a\u00020\u000b2\b\u0010:\u001a\u0004\u0018\u00010.2\f\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>Ji\u0010@\u001a\u00020\r2\u0006\u0010*\u001a\u00020)2\u0006\u0010,\u001a\u00020+2\u0006\u0010?\u001a\u00020\u000b2\u0018\u00100\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020/0-0 2\u001e\u00104\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020302\u0012\u0004\u0012\u00020\r012\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\r¢\u0006\u0004\bB\u0010\u0011J'\u0010E\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u00072\u0010\b\u0002\u0010D\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010 ¢\u0006\u0004\bE\u0010FJA\u0010I\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u00072\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u00072\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001e¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010.¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\r2\b\b\u0001\u0010N\u001a\u00020\u0007¢\u0006\u0004\bO\u0010PJ1\u0010T\u001a\u00020\r\"\b\b\u0000\u0010Q*\u00020/2\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000;2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010.¢\u0006\u0004\bT\u0010UJA\u0010V\u001a\u00020\r2\u0006\u0010C\u001a\u00020\u00072\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010H\u001a\u0004\u0018\u00010\u00072\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0\u001e¢\u0006\u0004\bV\u0010JJ\u0017\u0010W\u001a\u00020\r2\b\u0010K\u001a\u0004\u0018\u00010.¢\u0006\u0004\bW\u0010MJ\u0017\u0010X\u001a\u00020\r2\b\b\u0001\u0010N\u001a\u00020\u0007¢\u0006\u0004\bX\u0010PJ1\u0010Y\u001a\u00020\r\"\b\b\u0000\u0010Q*\u00020/2\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000;2\n\b\u0002\u0010S\u001a\u0004\u0018\u00010.¢\u0006\u0004\bY\u0010UJ\u0015\u0010[\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u000b¢\u0006\u0004\b[\u0010\u000fJ)\u0010^\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\\\u001a\u0004\u0018\u00010\u00122\u0006\u0010]\u001a\u00020\u000bH\u0016¢\u0006\u0004\b^\u0010_J-\u0010b\u001a\u00020\r2\f\u0010`\u001a\b\u0012\u0004\u0012\u000203022\u0006\u0010a\u001a\u00020.2\u0006\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010d\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bd\u0010\u000fJ\u0015\u0010f\u001a\u00020\r2\u0006\u0010%\u001a\u00020e¢\u0006\u0004\bf\u0010gJ\u0015\u0010i\u001a\u00020\r2\u0006\u0010h\u001a\u00020\u0007¢\u0006\u0004\bi\u0010PJ\u0015\u0010j\u001a\u00020\r2\u0006\u0010Z\u001a\u00020\u000b¢\u0006\u0004\bj\u0010\u000fJ\u0015\u0010l\u001a\u00020\r2\u0006\u0010k\u001a\u00020\u0007¢\u0006\u0004\bl\u0010PJ!\u0010o\u001a\u00020\r2\u0006\u0010m\u001a\u00020\u00072\n\b\u0002\u0010n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bo\u0010pJ\u0015\u0010r\u001a\u00020\r2\u0006\u0010q\u001a\u00020\u0007¢\u0006\u0004\br\u0010PJ\u000f\u0010t\u001a\u00020sH\u0016¢\u0006\u0004\bt\u0010uJ\u000f\u0010v\u001a\u00020\rH\u0014¢\u0006\u0004\bv\u0010\u0011J\u0017\u0010x\u001a\u00020\r2\u0006\u0010w\u001a\u00020sH\u0016¢\u0006\u0004\bx\u0010yR\u0016\u0010{\u001a\u0004\u0018\u00010z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u001b\u0010~\u001a\u0004\u0018\u00010}8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0006¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u001a\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u008b\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001a\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008c\u0001R\u001a\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001a\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0090\u0001R\u001c\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0019\u0010\u0095\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0019\u0010\u0097\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R+\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001\"\u0006\b\u009f\u0001\u0010 \u0001R+\u0010¡\u0001\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b¡\u0001\u0010\u009c\u0001\u001a\u0006\b¢\u0001\u0010\u009e\u0001\"\u0006\b£\u0001\u0010 \u0001R)\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u001c\u0010¤\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001\"\u0006\b§\u0001\u0010¨\u0001R(\u0010©\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b©\u0001\u0010\u0096\u0001\u001a\u0006\bª\u0001\u0010«\u0001\"\u0005\b¬\u0001\u0010\u000fR(\u0010\u00ad\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\b\u00ad\u0001\u0010\u0096\u0001\u001a\u0006\b®\u0001\u0010«\u0001\"\u0005\b¯\u0001\u0010\u000fR-\u0010<\u001a\b\u0012\u0002\b\u0003\u0018\u00010;8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b<\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001\"\u0006\b³\u0001\u0010´\u0001R(\u0010µ\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bµ\u0001\u0010\u0096\u0001\u001a\u0006\b¶\u0001\u0010«\u0001\"\u0005\b·\u0001\u0010\u000fR(\u0010¸\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b¸\u0001\u0010\u0096\u0001\u001a\u0006\b¹\u0001\u0010«\u0001\"\u0005\bº\u0001\u0010\u000fR,\u0010¼\u0001\u001a\u0005\u0018\u00010»\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010½\u0001\u001a\u0006\b¾\u0001\u0010¿\u0001\"\u0006\bÀ\u0001\u0010Á\u0001R5\u0010Ã\u0001\u001a\u0004\u0018\u00010.2\t\u0010Â\u0001\u001a\u0004\u0018\u00010.8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\bÅ\u0001\u0010Æ\u0001\"\u0005\bÇ\u0001\u0010MR*\u0010È\u0001\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÈ\u0001\u0010Ä\u0001\u001a\u0006\bÉ\u0001\u0010Æ\u0001\"\u0005\bÊ\u0001\u0010MR(\u0010Ë\u0001\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bË\u0001\u0010\u0096\u0001\u001a\u0006\bÌ\u0001\u0010«\u0001\"\u0005\bÍ\u0001\u0010\u000fR \u0010Ò\u0001\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÎ\u0001\u0010Ï\u0001\u001a\u0006\bÐ\u0001\u0010Ñ\u0001R \u0010Õ\u0001\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Ï\u0001\u001a\u0006\bÔ\u0001\u0010Ñ\u0001R\u0018\u0010Ö\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010\u0094\u0001R\u0017\u0010×\u0001\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010\u0098\u0001R(\u0010Ø\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bØ\u0001\u0010\u0096\u0001\u001a\u0006\bØ\u0001\u0010«\u0001\"\u0005\bÙ\u0001\u0010\u000fR(\u0010Ú\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÚ\u0001\u0010\u0096\u0001\u001a\u0006\bÛ\u0001\u0010«\u0001\"\u0005\bÜ\u0001\u0010\u000fR(\u0010Ý\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bÝ\u0001\u0010\u0096\u0001\u001a\u0006\bÞ\u0001\u0010«\u0001\"\u0005\bß\u0001\u0010\u000fR*\u0010à\u0001\u001a\u0004\u0018\u00010.8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0006\bà\u0001\u0010Ä\u0001\u001a\u0006\bá\u0001\u0010Æ\u0001\"\u0005\bâ\u0001\u0010MR)\u0010å\u0001\u001a\u00020.2\u0007\u0010Â\u0001\u001a\u00020.8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\bã\u0001\u0010Æ\u0001\"\u0005\bä\u0001\u0010MR-\u0010è\u0001\u001a\u0004\u0018\u00010.2\t\u0010Â\u0001\u001a\u0004\u0018\u00010.8F@FX\u0086\u000e¢\u0006\u000f\u001a\u0006\bæ\u0001\u0010Æ\u0001\"\u0005\bç\u0001\u0010MR\u0019\u0010ê\u0001\u001a\u0004\u0018\u00010.8VX\u0096\u0004¢\u0006\b\u001a\u0006\bé\u0001\u0010Æ\u0001¨\u0006ì\u0001"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/FormEditText;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/ovolab/asw/consumer2/forms/ui/FormView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "toggle", "Ll30/j0;", "toggleCheckMark", "(Z)V", "updateAccessibilityDescription", "()V", "Landroid/text/SpannableStringBuilder;", "allConstraintsSpannable", "errorConstraintsSpannable", "Landroid/text/Spanned;", "message", "appendViolatedConstraint", "(Landroid/text/SpannableStringBuilder;Landroid/text/SpannableStringBuilder;Landroid/text/Spanned;)V", "appendValidConstraint", "(Landroid/text/SpannableStringBuilder;Landroid/text/Spanned;)V", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "field", "enableAlternateErrorsVisibility", "Lkotlin/Function1;", "onCheckValidation", "Lkotlin/Function0;", "onConfigure", "setFieldValidation", "(Lcom/ovolab/asw/consumer2/forms/models/Field;ZLz30/l;Lz30/a;)V", "Landroid/view/View$OnClickListener;", "l", "setGeneralClickListener", "(Landroid/view/View$OnClickListener;)V", "setOnClickListener", "Lcom/ovolab/asw/consumer2/forms/models/Form;", "form", "Lcom/ovolab/asw/consumer2/forms/models/Step;", "currentStep", "", "", "", "providedForm", "Lkotlin/Function2;", "", "Lcom/ovolab/asw/consumer2/forms/models/FormError;", "validForm", "blockValidation", "Lf70/o0;", "scope", "dpToAdd", "showAccessibilitySnackbar", "accessibilitySnackbarText", "Ljava/lang/Class;", "accessibilityRoleClass", "configure", "(Lcom/ovolab/asw/consumer2/forms/models/Field;Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;Lz30/a;Lz30/p;ZLf70/o0;ZLz30/a;Ljava/lang/Integer;ZLjava/lang/String;Ljava/lang/Class;)V", "checkDeferred", "validateItemInForm", "(Lcom/ovolab/asw/consumer2/forms/models/Form;Lcom/ovolab/asw/consumer2/forms/models/Step;ZLz30/a;Lz30/p;Z)V", "setPasswordInputAction", "image", "onClicked", "setExtraInputAction", "(ILz30/a;)V", "tintColor", "extraIconContentDescription", "setExtraAction", "(ILjava/lang/Integer;Ljava/lang/Integer;Lz30/l;)V", OTUXParamsKeys.OT_UX_DESCRIPTION, "setExtraActionContentDescription", "(Ljava/lang/String;)V", "color", "setExtraActionTint", "(I)V", "T", "accessibilityClass", "stateDescription", "setExtraActionAccessibilityInfo", "(Ljava/lang/Class;Ljava/lang/String;)V", "setExtraAction2", "setExtraAction2ContentDescription", "setExtraAction2Tint", "setExtraAction2AccessibilityInfo", "isChecked", "toggleExtraAction", "constraintsString", "hideConstraintMark", "toggleError", "(ZLandroid/text/SpannableStringBuilder;Z)V", "formErrors", "fieldName", "handleError", "(Ljava/util/List;Ljava/lang/String;Z)V", "toggleEnabled", "Landroid/widget/TextView$OnEditorActionListener;", "setOnEditorActionListener", "(Landroid/widget/TextView$OnEditorActionListener;)V", "imeOptions", "setImeOptions", "toggleFieldVisibility", "maxLength", "setCounterMaxLength", "imageRes", "imageResChecked", "setManualPasswordToggle", "(ILjava/lang/Integer;)V", "inputType", "setInputType", "Landroid/os/Parcelable;", "onSaveInstanceState", "()Landroid/os/Parcelable;", "onDetachedFromWindow", "state", "onRestoreInstanceState", "(Landroid/os/Parcelable;)V", "Landroid/view/View;", "vBackground", "Landroid/view/View;", "Lcom/google/android/material/textfield/TextInputLayout;", "tilField", "Lcom/google/android/material/textfield/TextInputLayout;", "getTilField", "()Lcom/google/android/material/textfield/TextInputLayout;", "Lcom/google/android/material/textfield/TextInputEditText;", "etField", "Lcom/google/android/material/textfield/TextInputEditText;", "getEtField", "()Lcom/google/android/material/textfield/TextInputEditText;", "Landroid/widget/ImageView;", "ivFieldCheck", "Landroid/widget/ImageView;", "Landroidx/appcompat/widget/AppCompatCheckBox;", "ibExtraAction", "Landroidx/appcompat/widget/AppCompatCheckBox;", "ibExtraAction2", "Landroid/widget/TextView;", "tvFieldConstraint", "Landroid/widget/TextView;", "tvCustomCounter", "Ld10/c;", "textWatcher", "Ld10/c;", "customTextCounter", "Z", "validIconResId", "I", "invalidIconResId", "Ljava/lang/Integer;", "errorsSpannable", "Landroid/text/SpannableStringBuilder;", "getErrorsSpannable", "()Landroid/text/SpannableStringBuilder;", "setErrorsSpannable", "(Landroid/text/SpannableStringBuilder;)V", "constraintsSpannable", "getConstraintsSpannable", "setConstraintsSpannable", "Lcom/ovolab/asw/consumer2/forms/models/Field;", "getField", "()Lcom/ovolab/asw/consumer2/forms/models/Field;", "setField", "(Lcom/ovolab/asw/consumer2/forms/models/Field;)V", "checkEnabled", "getCheckEnabled", "()Z", "setCheckEnabled", "showOnlyFailedConstraints", "getShowOnlyFailedConstraints", "setShowOnlyFailedConstraints", "Ljava/lang/Class;", "getAccessibilityRoleClass", "()Ljava/lang/Class;", "setAccessibilityRoleClass", "(Ljava/lang/Class;)V", "showFloatingLabel", "getShowFloatingLabel", "setShowFloatingLabel", "hintAllCaps", "getHintAllCaps", "setHintAllCaps", "Landroid/text/TextWatcher;", "textMaskListener", "Landroid/text/TextWatcher;", "getTextMaskListener", "()Landroid/text/TextWatcher;", "setTextMaskListener", "(Landroid/text/TextWatcher;)V", "value", "textMask", "Ljava/lang/String;", "getTextMask", "()Ljava/lang/String;", "setTextMask", "placeholder", "getPlaceholder", "setPlaceholder", "showCheckMark", "getShowCheckMark", "setShowCheckMark", "colorError$delegate", "Ll30/m;", "getColorError", "()I", "colorError", "colorOk$delegate", "getColorOk", "colorOk", "customTextCounterWatcher", "customTextCounterColor", "isValid", "setValid", "showValidConstraints", "getShowValidConstraints", "setShowValidConstraints", "showConstraintMarks", "getShowConstraintMarks", "setShowConstraintMarks", "accessibilityLabel", "getAccessibilityLabel", "setAccessibilityLabel", "getText", "setText", "text", "getLabel", "setLabel", "label", "getViewTag", "viewTag", "FormEditTextSavedState", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class FormEditText extends ConstraintLayout implements FormView {
    private String accessibilityLabel;
    private Class<?> accessibilityRoleClass;
    private boolean checkEnabled;

    /* JADX INFO: renamed from: colorError$delegate, reason: from kotlin metadata */
    private final l30.m colorError;

    /* JADX INFO: renamed from: colorOk$delegate, reason: from kotlin metadata */
    private final l30.m colorOk;
    private SpannableStringBuilder constraintsSpannable;
    private boolean customTextCounter;
    private final int customTextCounterColor;
    private final d10.c customTextCounterWatcher;
    private SpannableStringBuilder errorsSpannable;
    private final TextInputEditText etField;
    private Field field;
    private boolean hintAllCaps;
    private final AppCompatCheckBox ibExtraAction;
    private final AppCompatCheckBox ibExtraAction2;
    private Integer invalidIconResId;
    private boolean isValid;
    private final ImageView ivFieldCheck;
    private String placeholder;
    private boolean showCheckMark;
    private boolean showConstraintMarks;
    private boolean showFloatingLabel;
    private boolean showOnlyFailedConstraints;
    private boolean showValidConstraints;
    private String textMask;
    private TextWatcher textMaskListener;
    private d10.c textWatcher;
    private final TextInputLayout tilField;
    private final TextView tvCustomCounter;
    private final TextView tvFieldConstraint;
    private final View vBackground;
    private int validIconResId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormEditText(Context context) {
        this(context, null, 0, 6, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 _init_$lambda$3(FormEditText formEditText, String str) {
        TextView textView = formEditText.tvCustomCounter;
        if (textView != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str != null ? str.length() : 0);
            sb2.append('/');
            TextInputLayout textInputLayout = formEditText.tilField;
            sb2.append(textInputLayout != null ? textInputLayout.getCounterMaxLength() : 0);
            textView.setText(sb2.toString());
        }
        int length = str != null ? str.length() : 0;
        TextInputLayout textInputLayout2 = formEditText.tilField;
        if (length > (textInputLayout2 != null ? textInputLayout2.getCounterMaxLength() : 0)) {
            TextView textView2 = formEditText.tvCustomCounter;
            if (textView2 != null) {
                textView2.setTextColor(formEditText.getColorError());
            }
        } else {
            TextView textView3 = formEditText.tvCustomCounter;
            if (textView3 != null) {
                textView3.setTextColor(formEditText.customTextCounterColor);
            }
        }
        return l30.j0.f45804a;
    }

    private final void appendValidConstraint(SpannableStringBuilder allConstraintsSpannable, Spanned message) throws IOException {
        SpannableString spannableString;
        if (getShowOnlyFailedConstraints()) {
            return;
        }
        if (getShowConstraintMarks()) {
            spannableString = new SpannableString("✓ " + ((Object) message));
        } else {
            spannableString = new SpannableString(message);
        }
        spannableString.setSpan(new ForegroundColorSpan(getColorOk()), 0, spannableString.length(), 18);
        allConstraintsSpannable.append((CharSequence) spannableString).append('\n');
    }

    private final void appendViolatedConstraint(SpannableStringBuilder allConstraintsSpannable, SpannableStringBuilder errorConstraintsSpannable, Spanned message) throws IOException {
        SpannableString spannableString;
        SpannableString spannableString2;
        if (getShowConstraintMarks()) {
            spannableString = new SpannableString("✗ " + ((Object) message));
        } else {
            spannableString = new SpannableString(message);
        }
        spannableString.setSpan(new ForegroundColorSpan(getColorError()), 0, spannableString.length(), 18);
        allConstraintsSpannable.append((CharSequence) spannableString).append('\n');
        if (getShowConstraintMarks()) {
            spannableString2 = new SpannableString("✗ " + ((Object) message));
        } else {
            spannableString2 = new SpannableString(message);
        }
        spannableString2.setSpan(new ForegroundColorSpan(getColorError()), 0, spannableString2.length(), 18);
        errorConstraintsSpannable.append((CharSequence) spannableString2).append('\n');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int colorError_delegate$lambda$0(FormEditText formEditText) {
        return b7.a.d(formEditText.getContext(), com.ovolab.asw.consumer2.forms.R.color.forms_text_error_color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int colorOk_delegate$lambda$1(FormEditText formEditText) {
        return b7.a.d(formEditText.getContext(), com.ovolab.asw.consumer2.forms.R.color.forms_text_ok_color);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configure$lambda$9$lambda$6(FormEditText formEditText, View view) {
        Context context = formEditText.getContext();
        View rootView = formEditText.getRootView();
        String accessibilityLabel = formEditText.getAccessibilityLabel();
        kotlin.jvm.internal.s.f(accessibilityLabel);
        Snackbar.j0(context, rootView, accessibilityLabel, -2).m0(formEditText.getContext().getString(com.ovolab.asw.consumer2.forms.R.string.asw_consumer2_forms_hint_snackbar_action), new View.OnClickListener() { // from class: com.ovolab.asw.consumer2.forms.ui.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                FormEditText.configure$lambda$9$lambda$6$lambda$5(view2);
            }
        }).V();
        return true;
    }

    private final int getColorError() {
        return ((Number) this.colorError.getValue()).intValue();
    }

    private final int getColorOk() {
        return ((Number) this.colorOk.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 handleError$lambda$29(FormEditText formEditText, boolean z11, List errors) throws IOException {
        kotlin.jvm.internal.s.i(errors, "errors");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
        boolean z12 = false;
        if (errors == null || !errors.isEmpty()) {
            Iterator it = errors.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (((FormError) it.next()).getViolated()) {
                    z12 = true;
                    break;
                }
            }
        }
        formEditText.setValid(!z12);
        if (z11) {
            Iterator it2 = errors.iterator();
            while (it2.hasNext()) {
                FormError formError = (FormError) it2.next();
                String message = formError.getMessage();
                Spanned spannedA = message != null ? c10.a.a(message) : null;
                if (formError.getViolated()) {
                    Constraint constraint = formError.getConstraint();
                    String type = constraint != null ? constraint.getType() : null;
                    if (kotlin.jvm.internal.s.e(type, ConstraintType.REQUIRED.getType())) {
                        TextInputEditText textInputEditText = formEditText.etField;
                        if (textInputEditText != null && !textInputEditText.isFocused() && x60.r.q0(formEditText.getText())) {
                            formEditText.appendViolatedConstraint(spannableStringBuilder, spannableStringBuilder2, spannedA);
                        }
                    } else if (kotlin.jvm.internal.s.e(type, ConstraintType.PATTERN.getType())) {
                        TextInputEditText textInputEditText2 = formEditText.etField;
                        if ((textInputEditText2 != null && textInputEditText2.isFocused()) || !x60.r.q0(formEditText.getText())) {
                            formEditText.appendViolatedConstraint(spannableStringBuilder, spannableStringBuilder2, spannedA);
                        }
                    } else {
                        formEditText.appendViolatedConstraint(spannableStringBuilder, spannableStringBuilder2, spannedA);
                    }
                } else {
                    Constraint constraint2 = formError.getConstraint();
                    String type2 = constraint2 != null ? constraint2.getType() : null;
                    if (!kotlin.jvm.internal.s.e(type2, ConstraintType.REQUIRED.getType())) {
                        if (kotlin.jvm.internal.s.e(type2, ConstraintType.PATTERN.getType())) {
                            TextInputEditText textInputEditText3 = formEditText.etField;
                            if ((textInputEditText3 != null && textInputEditText3.isFocused()) || !x60.r.q0(formEditText.getText())) {
                                formEditText.appendValidConstraint(spannableStringBuilder, spannedA);
                            }
                        } else {
                            formEditText.appendValidConstraint(spannableStringBuilder, spannedA);
                        }
                    }
                }
            }
        } else {
            Iterator it3 = errors.iterator();
            while (it3.hasNext()) {
                FormError formError2 = (FormError) it3.next();
                String message2 = formError2.getMessage();
                Spanned spannedA2 = message2 != null ? c10.a.a(message2) : null;
                if (formError2.getViolated()) {
                    formEditText.appendViolatedConstraint(spannableStringBuilder, spannableStringBuilder2, spannedA2);
                } else {
                    formEditText.appendValidConstraint(spannableStringBuilder, spannedA2);
                }
            }
        }
        formEditText.setConstraintsSpannable(spannableStringBuilder);
        formEditText.setErrorsSpannable(spannableStringBuilder2);
        if (!x60.r.q0(spannableStringBuilder2) || formEditText.getShowValidConstraints()) {
            FormView.DefaultImpls.toggleError$default(formEditText, true, spannableStringBuilder, false, 4, null);
        } else {
            FormView.DefaultImpls.toggleError$default(formEditText, false, null, false, 6, null);
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 handleError$lambda$30(FormEditText formEditText) {
        formEditText.setValid(true);
        formEditText.setErrorsSpannable(null);
        formEditText.setConstraintsSpannable(null);
        FormView.DefaultImpls.toggleError$default(formEditText, false, null, false, 6, null);
        return l30.j0.f45804a;
    }

    public static /* synthetic */ void setExtraAction$default(FormEditText formEditText, int i11, Integer num, Integer num2, z30.l lVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            num = null;
        }
        if ((i12 & 4) != 0) {
            num2 = null;
        }
        formEditText.setExtraAction(i11, num, num2, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setExtraAction$lambda$17(z30.l lVar, CompoundButton buttonView, boolean z11) {
        kotlin.jvm.internal.s.i(buttonView, "buttonView");
        lVar.invoke(Boolean.valueOf(z11));
    }

    public static /* synthetic */ void setExtraAction2$default(FormEditText formEditText, int i11, Integer num, Integer num2, z30.l lVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            num = null;
        }
        if ((i12 & 4) != 0) {
            num2 = null;
        }
        formEditText.setExtraAction2(i11, num, num2, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setExtraAction2$lambda$21(z30.l lVar, CompoundButton buttonView, boolean z11) {
        kotlin.jvm.internal.s.i(buttonView, "buttonView");
        lVar.invoke(Boolean.valueOf(z11));
    }

    public static /* synthetic */ void setExtraAction2AccessibilityInfo$default(FormEditText formEditText, Class cls, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        formEditText.setExtraAction2AccessibilityInfo(cls, str);
    }

    public static /* synthetic */ void setExtraActionAccessibilityInfo$default(FormEditText formEditText, Class cls, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        formEditText.setExtraActionAccessibilityInfo(cls, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setExtraInputAction$default(FormEditText formEditText, int i11, z30.a aVar, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            aVar = null;
        }
        formEditText.setExtraInputAction(i11, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setFieldValidation(Field field, boolean enableAlternateErrorsVisibility, final z30.l<? super Boolean, l30.j0> onCheckValidation, z30.a<l30.j0> onConfigure) {
        d10.c cVar = new d10.c(new z30.l() { // from class: com.ovolab.asw.consumer2.forms.ui.b0
            @Override // z30.l
            public final Object invoke(Object obj) {
                return FormEditText.setFieldValidation$lambda$34(onCheckValidation, this, (String) obj);
            }
        });
        this.textWatcher = cVar;
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            EditTextExtKt.setFieldValidation(textInputEditText, field, cVar, enableAlternateErrorsVisibility, onCheckValidation, new z30.l() { // from class: com.ovolab.asw.consumer2.forms.ui.c0
                @Override // z30.l
                public final Object invoke(Object obj) {
                    return FormEditText.setFieldValidation$lambda$36$lambda$35(this.f21351a, ((Boolean) obj).booleanValue());
                }
            }, onConfigure);
        }
    }

    static /* synthetic */ void setFieldValidation$default(FormEditText formEditText, Field field, boolean z11, z30.l lVar, z30.a aVar, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        formEditText.setFieldValidation(field, z11, lVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 setFieldValidation$lambda$34(z30.l lVar, FormEditText formEditText, String str) {
        if (str != null) {
            lVar.invoke(Boolean.FALSE);
            formEditText.updateAccessibilityDescription();
        }
        return l30.j0.f45804a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l30.j0 setFieldValidation$lambda$36$lambda$35(FormEditText formEditText, boolean z11) {
        if (formEditText.getCheckEnabled()) {
            if (formEditText.showFloatingLabel) {
                if (z11) {
                    String str = formEditText.placeholder;
                    if (str != null && str.length() != 0) {
                        f70.k.d(p0.a(e1.c()), null, null, new FormEditText$setFieldValidation$2$1$1(formEditText, null), 3, null);
                    }
                    TextView textView = formEditText.tvCustomCounter;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                } else {
                    formEditText.etField.setHint((CharSequence) null);
                    TextView textView2 = formEditText.tvCustomCounter;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                }
            }
            formEditText.updateAccessibilityDescription();
        }
        return l30.j0.f45804a;
    }

    public static /* synthetic */ void setManualPasswordToggle$default(FormEditText formEditText, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            num = null;
        }
        formEditText.setManualPasswordToggle(i11, num);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setManualPasswordToggle$lambda$37(FormEditText formEditText, Integer num, int i11, CompoundButton compoundButton, boolean z11) {
        AppCompatCheckBox appCompatCheckBox;
        kotlin.jvm.internal.s.i(compoundButton, "<unused var>");
        TextInputEditText textInputEditText = formEditText.etField;
        int selectionEnd = textInputEditText != null ? textInputEditText.getSelectionEnd() : 0;
        if (z11) {
            TextInputEditText textInputEditText2 = formEditText.etField;
            if (textInputEditText2 != null) {
                textInputEditText2.setInputType(145);
            }
            if (num != null && (appCompatCheckBox = formEditText.ibExtraAction) != null) {
                appCompatCheckBox.setButtonDrawable(num.intValue());
            }
        } else {
            TextInputEditText textInputEditText3 = formEditText.etField;
            if (textInputEditText3 != null) {
                textInputEditText3.setInputType(129);
            }
            AppCompatCheckBox appCompatCheckBox2 = formEditText.ibExtraAction;
            if (appCompatCheckBox2 != null) {
                appCompatCheckBox2.setButtonDrawable(i11);
            }
        }
        TextInputEditText textInputEditText4 = formEditText.etField;
        if (textInputEditText4 != null) {
            textInputEditText4.setSelection(selectionEnd);
        }
        formEditText.updateAccessibilityDescription();
    }

    private final void toggleCheckMark(boolean toggle) {
        SpannableStringBuilder errorsSpannable;
        Integer num;
        ImageView imageView = this.ivFieldCheck;
        if (imageView == null) {
            return;
        }
        if (toggle && this.showCheckMark) {
            imageView.setImageResource(this.validIconResId);
            this.ivFieldCheck.setVisibility(0);
            this.ivFieldCheck.setContentDescription(getContext().getString(com.ovolab.asw.consumer2.forms.R.string.asw_consumer2_forms_checkmark_valid_description, getAccessibilityLabel()));
        } else {
            if (!this.showCheckMark || (errorsSpannable = getErrorsSpannable()) == null || x60.r.q0(errorsSpannable) || (num = this.invalidIconResId) == null) {
                this.ivFieldCheck.setVisibility(8);
                return;
            }
            ImageView imageView2 = this.ivFieldCheck;
            kotlin.jvm.internal.s.f(num);
            imageView2.setImageResource(num.intValue());
            this.ivFieldCheck.setVisibility(0);
            this.ivFieldCheck.setContentDescription(getContext().getString(com.ovolab.asw.consumer2.forms.R.string.asw_consumer2_forms_checkmark_invalid_description, getAccessibilityLabel()));
        }
    }

    private final void updateAccessibilityDescription() {
        String string;
        SpannableStringBuilder errorsSpannable = getErrorsSpannable();
        String string2 = (errorsSpannable == null || (string = errorsSpannable.toString()) == null) ? null : x60.r.m1(string).toString();
        final String string3 = (string2 == null || x60.r.q0(string2)) ? getIsValid() ? getContext().getString(com.ovolab.asw.consumer2.forms.R.string.asw_consumer2_forms_checkmark_valid_description, getAccessibilityLabel()) : getAccessibilityLabel() : getContext().getString(com.ovolab.asw.consumer2.forms.R.string.asw_consumer2_forms_field_invalid_description, getAccessibilityLabel(), x60.r.m1(x60.r.P(string2, "✗", "", false, 4, null)).toString());
        final TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            ViewCompat.j0(textInputEditText, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormEditText$updateAccessibilityDescription$1$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Editable text;
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    if ((textInputEditText.getInputType() & 128) != 128 || (text = textInputEditText.getText()) == null || text.length() <= 0) {
                        Editable text2 = textInputEditText.getText();
                        if (text2 == null || text2.length() <= 0) {
                            info.c1(string3);
                        } else {
                            info.c1(string3 + ". " + ((Object) textInputEditText.getText()));
                        }
                    } else {
                        info.x0(String.valueOf(string3));
                    }
                    Class<?> accessibilityRoleClass = this.getAccessibilityRoleClass();
                    if (accessibilityRoleClass != null) {
                        info.t0(accessibilityRoleClass.getName());
                    }
                }
            });
            textInputEditText.setImportantForAccessibility(1);
        }
        TextInputLayout textInputLayout = this.tilField;
        if (textInputLayout != null) {
            textInputLayout.setImportantForAccessibility(2);
        }
        setImportantForAccessibility(2);
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void configure(Field field, Form form, Step currentStep, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean blockValidation, o0 scope, boolean enableAlternateErrorsVisibility, z30.a<l30.j0> onConfigure, Integer dpToAdd, boolean showAccessibilitySnackbar, String accessibilitySnackbarText, Class<?> accessibilityRoleClass) {
        String label;
        String accessibilityLabel;
        kotlin.jvm.internal.s.i(field, "field");
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        kotlin.jvm.internal.s.i(scope, "scope");
        setField(field);
        setAccessibilityRoleClass(accessibilityRoleClass);
        field.setBlockValidation(blockValidation);
        String placeholder = null;
        if (this.hintAllCaps) {
            String label2 = field.getLabel();
            if (label2 != null) {
                label = label2.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(label, "toUpperCase(...)");
            } else {
                label = null;
            }
        } else {
            label = field.getLabel();
        }
        if (this.hintAllCaps) {
            String placeholder2 = field.getPlaceholder();
            if (placeholder2 != null) {
                placeholder = placeholder2.toUpperCase(Locale.ROOT);
                kotlin.jvm.internal.s.h(placeholder, "toUpperCase(...)");
            }
        } else {
            placeholder = field.getPlaceholder();
        }
        if (accessibilitySnackbarText != null && accessibilitySnackbarText.length() != 0) {
            label = accessibilitySnackbarText;
        } else if (this.showFloatingLabel) {
            if (field.isRequired()) {
                StringBuilder sb2 = new StringBuilder();
                if (label == null) {
                    label = "";
                }
                sb2.append(label);
                sb2.append(" *");
                label = sb2.toString();
            }
            setLabel(label);
            this.placeholder = placeholder;
            label = getLabel();
        } else {
            if (field.isRequired()) {
                StringBuilder sb3 = new StringBuilder();
                if (label == null) {
                    label = "";
                }
                sb3.append(label);
                sb3.append(" *");
                label = sb3.toString();
            } else if (label == null) {
                label = "";
            }
            TextInputEditText textInputEditText = this.etField;
            if (textInputEditText != null) {
                textInputEditText.setHint(label);
            }
        }
        setAccessibilityLabel(label);
        updateAccessibilityDescription();
        if (showAccessibilitySnackbar && (accessibilityLabel = getAccessibilityLabel()) != null && !x60.r.q0(accessibilityLabel)) {
            setOnLongClickListener(new View.OnLongClickListener() { // from class: com.ovolab.asw.consumer2.forms.ui.s
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return FormEditText.configure$lambda$9$lambda$6(this.f21404a, view);
                }
            });
        }
        f70.k.d(scope, e1.c(), null, new FormEditText$configure$1$2(this, field, enableAlternateErrorsVisibility, onConfigure, form, currentStep, providedForm, validForm, null), 2, null);
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            ViewCompat.j0(appCompatCheckBox, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormEditText$configure$1$3$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.t0(Button.class.getName());
                }
            });
        }
        AppCompatCheckBox appCompatCheckBox2 = this.ibExtraAction2;
        if (appCompatCheckBox2 != null) {
            ViewCompat.j0(appCompatCheckBox2, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormEditText$configure$1$4$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.t0(Button.class.getName());
                }
            });
        }
        if (this.customTextCounter) {
            TextInputEditText textInputEditText2 = this.etField;
            if (textInputEditText2 != null) {
                textInputEditText2.removeTextChangedListener(this.customTextCounterWatcher);
            }
            TextInputEditText textInputEditText3 = this.etField;
            if (textInputEditText3 != null) {
                textInputEditText3.addTextChangedListener(this.customTextCounterWatcher);
            }
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public Class<?> getAccessibilityRoleClass() {
        return this.accessibilityRoleClass;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getCheckEnabled() {
        return this.checkEnabled;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public SpannableStringBuilder getConstraintsSpannable() {
        return this.constraintsSpannable;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public SpannableStringBuilder getErrorsSpannable() {
        return this.errorsSpannable;
    }

    public final TextInputEditText getEtField() {
        return this.etField;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public Field getField() {
        return this.field;
    }

    public final boolean getHintAllCaps() {
        return this.hintAllCaps;
    }

    public final String getLabel() {
        TextInputLayout textInputLayout = this.tilField;
        return String.valueOf(textInputLayout != null ? textInputLayout.getHint() : null);
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getShowCheckMark() {
        return this.showCheckMark;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getShowConstraintMarks() {
        return this.showConstraintMarks;
    }

    public final boolean getShowFloatingLabel() {
        return this.showFloatingLabel;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getShowOnlyFailedConstraints() {
        return this.showOnlyFailedConstraints;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public boolean getShowValidConstraints() {
        return this.showValidConstraints;
    }

    public final String getText() {
        TextInputEditText textInputEditText = this.etField;
        return String.valueOf(textInputEditText != null ? textInputEditText.getText() : null);
    }

    public final String getTextMask() {
        return this.textMask;
    }

    public final TextWatcher getTextMaskListener() {
        return this.textMaskListener;
    }

    public final TextInputLayout getTilField() {
        return this.tilField;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public String getViewTag() {
        return (String) getTag();
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void handleError(List<FormError> formErrors, String fieldName, final boolean enableAlternateErrorsVisibility) {
        kotlin.jvm.internal.s.i(formErrors, "formErrors");
        kotlin.jvm.internal.s.i(fieldName, "fieldName");
        ArrayList arrayList = new ArrayList();
        for (Object obj : formErrors) {
            FormError formError = (FormError) obj;
            if (kotlin.jvm.internal.s.e(formError.getFieldName(), fieldName) && formError.getMessage() != null) {
                arrayList.add(obj);
            }
        }
        List listY0 = kotlin.collections.u.Y0(arrayList, new Comparator() { // from class: com.ovolab.asw.consumer2.forms.ui.FormEditText$handleError$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t11, T t12) {
                return o30.a.e(Boolean.valueOf(!((FormError) t11).getViolated()), Boolean.valueOf(!((FormError) t12).getViolated()));
            }
        });
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listY0) {
            if (hashSet.add(((FormError) obj2).getMessage())) {
                arrayList2.add(obj2);
            }
        }
        ListExtKt.sizeRun(arrayList2, new z30.l() { // from class: com.ovolab.asw.consumer2.forms.ui.v
            @Override // z30.l
            public final Object invoke(Object obj3) {
                return FormEditText.handleError$lambda$29(this.f21409a, enableAlternateErrorsVisibility, (List) obj3);
            }
        }, new z30.a() { // from class: com.ovolab.asw.consumer2.forms.ui.w
            @Override // z30.a
            public final Object invoke() {
                return FormEditText.handleError$lambda$30(this.f21411a);
            }
        });
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    /* JADX INFO: renamed from: isValid, reason: from getter */
    public boolean getIsValid() {
        return this.isValid;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        TextInputEditText textInputEditText;
        d10.c cVar = this.textWatcher;
        if (cVar != null && (textInputEditText = this.etField) != null) {
            textInputEditText.removeTextChangedListener(cVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        kotlin.jvm.internal.s.i(state, "state");
        if (!(state instanceof FormEditTextSavedState)) {
            super.onRestoreInstanceState(state);
            return;
        }
        setCheckEnabled(false);
        FormEditTextSavedState formEditTextSavedState = (FormEditTextSavedState) state;
        super.onRestoreInstanceState(formEditTextSavedState.getSuperState());
        String text = formEditTextSavedState.getText();
        if (text != null && !x60.r.q0(text)) {
            setText(text);
        }
        String tag = formEditTextSavedState.getTag();
        if (tag != null) {
            setTag(tag);
        }
        setCheckEnabled(true);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        FormEditTextSavedState formEditTextSavedState = new FormEditTextSavedState(super.onSaveInstanceState());
        TextInputEditText textInputEditText = this.etField;
        formEditTextSavedState.setText(String.valueOf(textInputEditText != null ? textInputEditText.getText() : null));
        Object tag = getTag();
        formEditTextSavedState.setTag(tag != null ? tag.toString() : null);
        return formEditTextSavedState;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setAccessibilityLabel(String str) {
        this.accessibilityLabel = str;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setAccessibilityRoleClass(Class<?> cls) {
        this.accessibilityRoleClass = cls;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setCheckEnabled(boolean z11) {
        this.checkEnabled = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setConstraintsSpannable(SpannableStringBuilder spannableStringBuilder) {
        this.constraintsSpannable = spannableStringBuilder;
    }

    public final void setCounterMaxLength(int maxLength) {
        TextInputLayout textInputLayout = this.tilField;
        if (textInputLayout != null) {
            textInputLayout.setCounterMaxLength(maxLength);
        }
        TextView textView = this.tvCustomCounter;
        if (textView != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getText().length());
            sb2.append('/');
            TextInputLayout textInputLayout2 = this.tilField;
            sb2.append(textInputLayout2 != null ? textInputLayout2.getCounterMaxLength() : 0);
            textView.setText(sb2.toString());
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setErrorsSpannable(SpannableStringBuilder spannableStringBuilder) {
        this.errorsSpannable = spannableStringBuilder;
    }

    public final void setExtraAction(int image, Integer tintColor, Integer extraIconContentDescription, final z30.l<? super Boolean, l30.j0> onClicked) {
        kotlin.jvm.internal.s.i(onClicked, "onClicked");
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setButtonDrawable(image);
        }
        if (tintColor != null) {
            int iIntValue = tintColor.intValue();
            AppCompatCheckBox appCompatCheckBox2 = this.ibExtraAction;
            if (appCompatCheckBox2 != null) {
                appCompatCheckBox2.setButtonTintList(b7.a.e(getContext(), iIntValue));
            }
        }
        if (extraIconContentDescription != null) {
            int iIntValue2 = extraIconContentDescription.intValue();
            AppCompatCheckBox appCompatCheckBox3 = this.ibExtraAction;
            if (appCompatCheckBox3 != null) {
                appCompatCheckBox3.setContentDescription(getContext().getString(iIntValue2));
            }
        }
        AppCompatCheckBox appCompatCheckBox4 = this.ibExtraAction;
        if (appCompatCheckBox4 != null) {
            appCompatCheckBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ui.a0
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    FormEditText.setExtraAction$lambda$17(onClicked, compoundButton, z11);
                }
            });
        }
        AppCompatCheckBox appCompatCheckBox5 = this.ibExtraAction;
        if (appCompatCheckBox5 != null) {
            appCompatCheckBox5.setVisibility(0);
        }
    }

    public final void setExtraAction2(int image, Integer tintColor, Integer extraIconContentDescription, final z30.l<? super Boolean, l30.j0> onClicked) {
        kotlin.jvm.internal.s.i(onClicked, "onClicked");
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction2;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setButtonDrawable(image);
        }
        if (tintColor != null) {
            int iIntValue = tintColor.intValue();
            AppCompatCheckBox appCompatCheckBox2 = this.ibExtraAction2;
            if (appCompatCheckBox2 != null) {
                appCompatCheckBox2.setButtonTintList(b7.a.e(getContext(), iIntValue));
            }
        }
        if (extraIconContentDescription != null) {
            int iIntValue2 = extraIconContentDescription.intValue();
            AppCompatCheckBox appCompatCheckBox3 = this.ibExtraAction2;
            if (appCompatCheckBox3 != null) {
                appCompatCheckBox3.setContentDescription(getContext().getString(iIntValue2));
            }
        }
        AppCompatCheckBox appCompatCheckBox4 = this.ibExtraAction2;
        if (appCompatCheckBox4 != null) {
            appCompatCheckBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ui.t
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    FormEditText.setExtraAction2$lambda$21(onClicked, compoundButton, z11);
                }
            });
        }
        AppCompatCheckBox appCompatCheckBox5 = this.ibExtraAction2;
        if (appCompatCheckBox5 != null) {
            appCompatCheckBox5.setVisibility(0);
        }
    }

    public final <T> void setExtraAction2AccessibilityInfo(final Class<T> accessibilityClass, final String stateDescription) {
        kotlin.jvm.internal.s.i(accessibilityClass, "accessibilityClass");
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction2;
        if (appCompatCheckBox != null) {
            ViewCompat.j0(appCompatCheckBox, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormEditText$setExtraAction2AccessibilityInfo$1$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.t0(accessibilityClass.getName());
                    String str = stateDescription;
                    if (str == null || x60.r.q0(str)) {
                        return;
                    }
                    info.b1(stateDescription);
                }
            });
        }
    }

    public final void setExtraAction2ContentDescription(String description) {
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction2;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setContentDescription(description);
        }
    }

    public final void setExtraAction2Tint(int color) {
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction2;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setButtonTintList(ColorStateList.valueOf(color));
        }
    }

    public final <T> void setExtraActionAccessibilityInfo(final Class<T> accessibilityClass, final String stateDescription) {
        kotlin.jvm.internal.s.i(accessibilityClass, "accessibilityClass");
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            ViewCompat.j0(appCompatCheckBox, new androidx.core.view.a() { // from class: com.ovolab.asw.consumer2.forms.ui.FormEditText$setExtraActionAccessibilityInfo$1$1
                @Override // androidx.core.view.a
                public void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    kotlin.jvm.internal.s.i(host, "host");
                    kotlin.jvm.internal.s.i(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.t0(accessibilityClass.getName());
                    String str = stateDescription;
                    if (str == null || x60.r.q0(str)) {
                        return;
                    }
                    info.b1(stateDescription);
                }
            });
        }
    }

    public final void setExtraActionContentDescription(String description) {
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setContentDescription(description);
        }
    }

    public final void setExtraActionTint(int color) {
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setButtonTintList(ColorStateList.valueOf(color));
        }
    }

    public final void setExtraInputAction(int image, final z30.a<l30.j0> onClicked) {
        TextInputLayout textInputLayout;
        TextInputLayout textInputLayout2 = this.tilField;
        if (textInputLayout2 != null) {
            textInputLayout2.setEndIconMode(-1);
        }
        TextInputLayout textInputLayout3 = this.tilField;
        if (textInputLayout3 != null) {
            textInputLayout3.setEndIconTintList(null);
        }
        TextInputLayout textInputLayout4 = this.tilField;
        if (textInputLayout4 != null) {
            textInputLayout4.setEndIconDrawable(image);
        }
        if (onClicked == null || (textInputLayout = this.tilField) == null) {
            return;
        }
        textInputLayout.setEndIconOnClickListener(new View.OnClickListener() { // from class: com.ovolab.asw.consumer2.forms.ui.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                onClicked.invoke();
            }
        });
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setField(Field field) {
        this.field = field;
    }

    public final void setGeneralClickListener(View.OnClickListener l11) {
        super.setOnClickListener(l11);
    }

    public final void setHintAllCaps(boolean z11) {
        this.hintAllCaps = z11;
    }

    public final void setImeOptions(int imeOptions) {
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.setImeOptions(imeOptions);
        }
    }

    public final void setInputType(int inputType) {
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.setInputType(inputType);
        }
    }

    public final void setLabel(String str) {
        TextInputLayout textInputLayout = this.tilField;
        if (textInputLayout != null) {
            textInputLayout.setHint(str);
        }
    }

    public final void setManualPasswordToggle(final int imageRes, final Integer imageResChecked) {
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.setInputType(129);
        }
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setVisibility(0);
        }
        AppCompatCheckBox appCompatCheckBox2 = this.ibExtraAction;
        if (appCompatCheckBox2 != null) {
            appCompatCheckBox2.setChecked(false);
        }
        AppCompatCheckBox appCompatCheckBox3 = this.ibExtraAction;
        if (appCompatCheckBox3 != null) {
            appCompatCheckBox3.setButtonDrawable(imageRes);
        }
        AppCompatCheckBox appCompatCheckBox4 = this.ibExtraAction;
        if (appCompatCheckBox4 != null) {
            appCompatCheckBox4.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.ovolab.asw.consumer2.forms.ui.u
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    FormEditText.setManualPasswordToggle$lambda$37(this.f21406a, imageResChecked, imageRes, compoundButton, z11);
                }
            });
        }
        updateAccessibilityDescription();
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l11) {
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.setOnClickListener(l11);
        }
        TextInputLayout textInputLayout = this.tilField;
        if (textInputLayout != null) {
            textInputLayout.setOnClickListener(l11);
        }
    }

    public final void setOnEditorActionListener(TextView.OnEditorActionListener l11) {
        kotlin.jvm.internal.s.i(l11, "l");
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.setOnEditorActionListener(l11);
        }
    }

    public final void setPasswordInputAction() {
        TextInputLayout textInputLayout = this.tilField;
        if (textInputLayout != null) {
            textInputLayout.setEndIconMode(1);
        }
    }

    public final void setPlaceholder(String str) {
        this.placeholder = str;
    }

    public final void setShowCheckMark(boolean z11) {
        this.showCheckMark = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setShowConstraintMarks(boolean z11) {
        this.showConstraintMarks = z11;
    }

    public final void setShowFloatingLabel(boolean z11) {
        this.showFloatingLabel = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setShowOnlyFailedConstraints(boolean z11) {
        this.showOnlyFailedConstraints = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setShowValidConstraints(boolean z11) {
        this.showValidConstraints = z11;
    }

    public final void setText(String value) {
        kotlin.jvm.internal.s.i(value, "value");
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.setText(value);
        }
    }

    public final void setTextMask(String str) {
        this.textMask = str;
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.removeTextChangedListener(this.textMaskListener);
        }
        if (str == null || x60.r.q0(str)) {
            return;
        }
        if (this.textMaskListener == null) {
            this.textMaskListener = new d10.b(str);
        }
        TextInputEditText textInputEditText2 = this.etField;
        if (textInputEditText2 != null) {
            textInputEditText2.addTextChangedListener(this.textMaskListener);
        }
    }

    public final void setTextMaskListener(TextWatcher textWatcher) {
        this.textMaskListener = textWatcher;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void setValid(boolean z11) {
        this.isValid = z11;
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void toggleEnabled(boolean toggle) {
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            textInputEditText.setEnabled(toggle);
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void toggleError(boolean toggle, SpannableStringBuilder constraintsString, boolean hideConstraintMark) {
        SpannableStringBuilder errorsSpannable;
        TextView textView = this.tvFieldConstraint;
        boolean z11 = textView != null && textView.getVisibility() == 0;
        if (toggle) {
            TextView textView2 = this.tvFieldConstraint;
            if (textView2 != null) {
                textView2.setText(constraintsString);
            }
            TextView textView3 = this.tvFieldConstraint;
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            TextView textView4 = this.tvFieldConstraint;
            if (textView4 != null) {
                textView4.setImportantForAccessibility(2);
            }
        } else {
            TextView textView5 = this.tvFieldConstraint;
            if (textView5 != null) {
                textView5.setVisibility(8);
            }
        }
        if (hideConstraintMark) {
            toggleCheckMark(false);
        } else if (getText().length() != 0 || toggle) {
            SpannableStringBuilder errorsSpannable2 = getErrorsSpannable();
            if (errorsSpannable2 == null || x60.r.q0(errorsSpannable2)) {
                toggleCheckMark(true);
            } else {
                toggleCheckMark(!toggle);
            }
        } else {
            toggleCheckMark(false);
        }
        updateAccessibilityDescription();
        if (!toggle || z11 || (errorsSpannable = getErrorsSpannable()) == null || x60.r.q0(errorsSpannable)) {
            return;
        }
        announceForAccessibility(x60.r.m1(String.valueOf(getErrorsSpannable())).toString());
    }

    public final void toggleExtraAction(boolean isChecked) {
        AppCompatCheckBox appCompatCheckBox = this.ibExtraAction;
        if (appCompatCheckBox != null) {
            appCompatCheckBox.setChecked(isChecked);
        }
    }

    public final void toggleFieldVisibility(boolean isChecked) {
        TextInputEditText textInputEditText = this.etField;
        if (textInputEditText != null) {
            EditTextExtKt.visibilityToggle(textInputEditText, isChecked);
        }
    }

    @Override // com.ovolab.asw.consumer2.forms.ui.FormView
    public void validateItemInForm(Form form, Step currentStep, boolean checkDeferred, z30.a<? extends Map<String, ? extends Object>> providedForm, z30.p<? super Boolean, ? super List<FormError>, l30.j0> validForm, boolean enableAlternateErrorsVisibility) {
        kotlin.jvm.internal.s.i(form, "form");
        kotlin.jvm.internal.s.i(currentStep, "currentStep");
        kotlin.jvm.internal.s.i(providedForm, "providedForm");
        kotlin.jvm.internal.s.i(validForm, "validForm");
        Field field = getField();
        if (field == null) {
            return;
        }
        List<FormError> listValidateStep$default = Form.validateStep$default(form, currentStep, providedForm.invoke(), false, checkDeferred, 4, null);
        if (listValidateStep$default.isEmpty()) {
            validForm.invoke(Boolean.TRUE, kotlin.collections.u.n());
            handleError(kotlin.collections.u.n(), field.getName(), enableAlternateErrorsVisibility);
            return;
        }
        if (listValidateStep$default == null || !listValidateStep$default.isEmpty()) {
            Iterator<T> it = listValidateStep$default.iterator();
            while (it.hasNext()) {
                if (((FormError) it.next()).getViolated()) {
                    List<Field> fields = currentStep.getFields();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : fields) {
                        if (!((Field) obj).getBlockValidation()) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listValidateStep$default) {
                        if (((FormError) obj2).getViolated()) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (arrayList2.isEmpty()) {
                        validForm.invoke(Boolean.TRUE, listValidateStep$default);
                    } else {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            if (!kotlin.collections.u.h0(arrayList, Step.getFieldByName$default(currentStep, ((FormError) it2.next()).getFieldName(), null, 2, null))) {
                                validForm.invoke(Boolean.FALSE, listValidateStep$default);
                                break;
                            }
                        }
                        validForm.invoke(Boolean.TRUE, listValidateStep$default);
                    }
                }
            }
            toggleCheckMark(true);
            validForm.invoke(Boolean.TRUE, kotlin.collections.u.n());
        } else {
            toggleCheckMark(true);
            validForm.invoke(Boolean.TRUE, kotlin.collections.u.n());
        }
        handleError(listValidateStep$default, field.getName(), enableAlternateErrorsVisibility);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FormEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        kotlin.jvm.internal.s.i(context, "context");
    }

    /* JADX INFO: compiled from: FormEditText.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0000\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0013\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0018\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/ovolab/asw/consumer2/forms/ui/FormEditText$FormEditTextSavedState;", "Landroid/view/View$BaseSavedState;", "Landroid/os/Parcel;", "source", "<init>", "(Landroid/os/Parcel;)V", "Landroid/os/Parcelable;", "superState", "(Landroid/os/Parcelable;)V", "", "describeContents", "()I", "out", "flags", "Ll30/j0;", "writeToParcel", "(Landroid/os/Parcel;I)V", "", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "tag", "getTag", "setTag", "Companion", "forms_appRelease"}, k = 1, mv = {2, 1, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class FormEditTextSavedState extends View.BaseSavedState {
        private String tag;
        private String text;
        public static final Parcelable.Creator<FormEditTextSavedState> CREATOR = new Parcelable.Creator<FormEditTextSavedState>() { // from class: com.ovolab.asw.consumer2.forms.ui.FormEditText$FormEditTextSavedState$Companion$CREATOR$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FormEditText.FormEditTextSavedState createFromParcel(Parcel parcel) {
                kotlin.jvm.internal.s.i(parcel, "parcel");
                return new FormEditText.FormEditTextSavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public FormEditText.FormEditTextSavedState[] newArray(int size) {
                return new FormEditText.FormEditTextSavedState[size];
            }
        };

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FormEditTextSavedState(Parcel source) {
            super(source);
            kotlin.jvm.internal.s.i(source, "source");
            this.text = source.readString();
            this.tag = source.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public final String getTag() {
            return this.tag;
        }

        public final String getText() {
            return this.text;
        }

        public final void setTag(String str) {
            this.tag = str;
        }

        public final void setText(String str) {
            this.text = str;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel out, int flags) {
            kotlin.jvm.internal.s.i(out, "out");
            super.writeToParcel(out, flags);
            out.writeString(this.text);
            out.writeString(this.tag);
        }

        public FormEditTextSavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public /* synthetic */ FormEditText(Context context, AttributeSet attributeSet, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormEditText(Context context, AttributeSet attributeSet, int i11) {
        int color;
        int color2;
        super(context, attributeSet, i11);
        kotlin.jvm.internal.s.i(context, "context");
        int i12 = com.ovolab.asw.consumer2.forms.R.drawable.ic_baseline_check_24;
        this.validIconResId = i12;
        this.checkEnabled = true;
        this.showFloatingLabel = true;
        this.showCheckMark = true;
        this.colorError = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.forms.ui.x
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(FormEditText.colorError_delegate$lambda$0(this.f21412a));
            }
        });
        this.colorOk = l30.n.b(new z30.a() { // from class: com.ovolab.asw.consumer2.forms.ui.y
            @Override // z30.a
            public final Object invoke() {
                return Integer.valueOf(FormEditText.colorOk_delegate$lambda$1(this.f21413a));
            }
        });
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.ovolab.asw.consumer2.forms.R.styleable.FormEditText);
        kotlin.jvm.internal.s.h(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i13 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_customLayout;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            View.inflate(context, typedArrayObtainStyledAttributes.getResourceId(i13, com.ovolab.asw.consumer2.forms.R.layout.custom_form_edit_text_view), this);
        } else {
            View.inflate(context, com.ovolab.asw.consumer2.forms.R.layout.custom_form_edit_text_view, this);
        }
        View viewFindViewById = findViewById(com.ovolab.asw.consumer2.forms.R.id.vBackground);
        this.vBackground = viewFindViewById;
        TextInputLayout textInputLayout = (TextInputLayout) findViewById(com.ovolab.asw.consumer2.forms.R.id.tilField);
        this.tilField = textInputLayout;
        TextInputEditText textInputEditText = (TextInputEditText) findViewById(com.ovolab.asw.consumer2.forms.R.id.etField);
        this.etField = textInputEditText;
        ImageView imageView = (ImageView) findViewById(com.ovolab.asw.consumer2.forms.R.id.ivFieldCheck);
        this.ivFieldCheck = imageView;
        if (imageView != null) {
            imageView.setImportantForAccessibility(2);
        }
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) findViewById(com.ovolab.asw.consumer2.forms.R.id.ibExtraAction);
        this.ibExtraAction = appCompatCheckBox;
        AppCompatCheckBox appCompatCheckBox2 = (AppCompatCheckBox) findViewById(com.ovolab.asw.consumer2.forms.R.id.ibExtraAction2);
        this.ibExtraAction2 = appCompatCheckBox2;
        TextView textView = (TextView) findViewById(com.ovolab.asw.consumer2.forms.R.id.tvFieldConstraint);
        this.tvFieldConstraint = textView;
        this.tvCustomCounter = (TextView) findViewById(com.ovolab.asw.consumer2.forms.R.id.tvCustomCounter);
        if (textInputEditText != null) {
            textInputEditText.setId(View.generateViewId());
        }
        if (textInputEditText != null) {
            textInputEditText.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_textAllCaps, false));
        }
        if (textInputEditText != null) {
            textInputEditText.setImeOptions(typedArrayObtainStyledAttributes.getInt(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_imeOptions, 0));
        }
        if (textInputEditText != null) {
            textInputEditText.setFocusable(typedArrayObtainStyledAttributes.getBoolean(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_focusable, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_textSize) && textInputEditText != null) {
            textInputEditText.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(r8, 0));
        }
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_fontFamily, -1);
        if (textInputEditText != null) {
            textInputEditText.setTypeface((isInEditMode() || resourceId == -1) ? null : d7.h.h(context, resourceId));
        }
        int i14 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_containerBackground;
        if (typedArrayObtainStyledAttributes.hasValue(i14) && viewFindViewById != null) {
            viewFindViewById.setBackground(typedArrayObtainStyledAttributes.getDrawable(i14));
        }
        int i15 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_customEditTextBackground;
        if (typedArrayObtainStyledAttributes.hasValue(i15) && textInputEditText != null) {
            textInputEditText.setBackground(typedArrayObtainStyledAttributes.getDrawable(i15));
        }
        int i16 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_editTextContentDescription;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            textInputEditText.setContentDescription(typedArrayObtainStyledAttributes.getString(i16));
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_constraintErrorTextSize) && textView != null) {
            textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimensionPixelSize(r1, 0));
        }
        int i17 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_textMask;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            setTextMask(typedArrayObtainStyledAttributes.getString(i17));
        }
        int i18 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_showCheckMark;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            this.showCheckMark = typedArrayObtainStyledAttributes.getBoolean(i18, true);
        }
        int i19 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_showFloatingLabel;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            this.showFloatingLabel = typedArrayObtainStyledAttributes.getBoolean(i19, false);
        }
        int i21 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_hintAllCaps;
        if (typedArrayObtainStyledAttributes.hasValue(i21)) {
            this.hintAllCaps = typedArrayObtainStyledAttributes.getBoolean(i21, false);
        }
        int i22 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_lines;
        if (typedArrayObtainStyledAttributes.hasValue(i22) && textInputEditText != null) {
            textInputEditText.setLines(typedArrayObtainStyledAttributes.getInt(i22, 1));
        }
        int i23 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_maxLines;
        if (typedArrayObtainStyledAttributes.hasValue(i23) && textInputEditText != null) {
            textInputEditText.setMaxLines(typedArrayObtainStyledAttributes.getInt(i23, 1));
        }
        if (textInputEditText != null) {
            textInputEditText.setEnabled(typedArrayObtainStyledAttributes.getBoolean(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_readOnly, true));
        }
        if (textInputEditText != null) {
            textInputEditText.setInputType(typedArrayObtainStyledAttributes.getInt(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_android_inputType, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_customCounter)) {
            this.customTextCounter = true;
        }
        this.customTextCounterColor = typedArrayObtainStyledAttributes.getColor(com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_customCounterTextColor, b7.a.d(context, com.ovolab.asw.consumer2.forms.R.color.forms_custom_counter_default_color));
        int i24 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_counterEnabled;
        if (typedArrayObtainStyledAttributes.hasValue(i24) && textInputLayout != null) {
            textInputLayout.setCounterEnabled(typedArrayObtainStyledAttributes.getBoolean(i24, false));
        }
        int i25 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_counterMaxLength;
        if (typedArrayObtainStyledAttributes.hasValue(i25) && textInputLayout != null) {
            textInputLayout.setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(i25, 60));
        }
        int i26 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_customValidIcon;
        if (typedArrayObtainStyledAttributes.hasValue(i26)) {
            this.validIconResId = typedArrayObtainStyledAttributes.getResourceId(i26, i12);
        }
        int i27 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_customInvalidIcon;
        if (typedArrayObtainStyledAttributes.hasValue(i27)) {
            Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(i27, 0));
            this.invalidIconResId = numValueOf.intValue() != 0 ? numValueOf : null;
        }
        int i28 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_extraActionTint;
        if (typedArrayObtainStyledAttributes.hasValue(i28) && (color2 = typedArrayObtainStyledAttributes.getColor(i28, -1)) != -1 && appCompatCheckBox != null) {
            appCompatCheckBox.setButtonTintList(ColorStateList.valueOf(color2));
        }
        int i29 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_extraActionContentDescription;
        if (typedArrayObtainStyledAttributes.hasValue(i29)) {
            appCompatCheckBox.setContentDescription(typedArrayObtainStyledAttributes.getString(i29));
        }
        int i31 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_extraAction2Tint;
        if (typedArrayObtainStyledAttributes.hasValue(i31) && (color = typedArrayObtainStyledAttributes.getColor(i31, -1)) != -1 && appCompatCheckBox2 != null) {
            appCompatCheckBox2.setButtonTintList(ColorStateList.valueOf(color));
        }
        int i32 = com.ovolab.asw.consumer2.forms.R.styleable.FormEditText_extraAction2ContentDescription;
        if (typedArrayObtainStyledAttributes.hasValue(i32)) {
            appCompatCheckBox2.setContentDescription(typedArrayObtainStyledAttributes.getString(i32));
        }
        this.customTextCounterWatcher = new d10.c(new z30.l() { // from class: com.ovolab.asw.consumer2.forms.ui.z
            @Override // z30.l
            public final Object invoke(Object obj) {
                return FormEditText._init_$lambda$3(this.f21414a, (String) obj);
            }
        });
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configure$lambda$9$lambda$6$lambda$5(View view) {
    }
}
