package androidx.compose.ui.platform;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.SpannableString;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.ui.platform.r;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import u5.AccessibilityAction;
import u5.ScrollAxisRange;
import v4.e4;
import v4.m3;
import x5.TextLayoutResult;
import x5.z3;

/* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0098\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\r\b\u0001\u0018\u0000 ×\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\nÖ\u0001ã\u0001ß\u0001Ê\u0001Î\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0015\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\"J/\u0010(\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020#H\u0002¢\u0006\u0004\b(\u0010)J'\u0010-\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u0004\u0018\u000102*\u000201H\u0002¢\u0006\u0004\b3\u00104J\u001f\u00105\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010*\u001a\u00020\u001aH\u0002¢\u0006\u0004\b5\u00100J\u0017\u00106\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\b8\u00107J=\u0010>\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00112\n\b\u0002\u0010:\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010=\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010;H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010B\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020@2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0011H\u0003¢\u0006\u0004\bD\u0010EJ?\u0010K\u001a\u00020@2\u0006\u0010\u0019\u001a\u00020\u00112\b\u0010F\u001a\u0004\u0018\u00010\u00112\b\u0010G\u001a\u0004\u0018\u00010\u00112\b\u0010H\u001a\u0004\u0018\u00010\u00112\b\u0010J\u001a\u0004\u0018\u00010IH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\bM\u00107J)\u0010Q\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\u00112\b\u0010P\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bQ\u0010RJ1\u0010T\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00112\u0006\u0010*\u001a\u00020\u001a2\u0006\u0010S\u001a\u00020<2\b\u0010P\u001a\u0004\u0018\u00010OH\u0002¢\u0006\u0004\bT\u0010UJ'\u0010Z\u001a\u00020Y2\u0006\u0010\u001f\u001a\u00020+2\u0006\u0010V\u001a\u00020 2\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\bZ\u0010[J\u001b\u0010\\\u001a\u00020Y*\u00020 2\u0006\u0010V\u001a\u00020 H\u0002¢\u0006\u0004\b\\\u0010]J#\u0010a\u001a\u0004\u0018\u00010`2\b\u0010^\u001a\u0004\u0018\u00010+2\u0006\u0010_\u001a\u00020YH\u0002¢\u0006\u0004\ba\u0010bJ#\u0010h\u001a\u00020g*\u00020W2\u0006\u0010d\u001a\u00020c2\u0006\u0010f\u001a\u00020eH\u0002¢\u0006\u0004\bh\u0010iJ%\u0010l\u001a\u0004\u0018\u00010 *\u00020g2\u0006\u0010j\u001a\u00020#2\u0006\u0010k\u001a\u00020#H\u0002¢\u0006\u0004\bl\u0010mJ\u0015\u0010o\u001a\u0004\u0018\u00010n*\u00020gH\u0002¢\u0006\u0004\bo\u0010pJ%\u0010r\u001a\u0004\u0018\u00010q*\u00020g2\u0006\u0010j\u001a\u00020#2\u0006\u0010k\u001a\u00020#H\u0002¢\u0006\u0004\br\u0010sJ'\u0010t\u001a\u00020 *\u00020Y2\b\b\u0002\u0010j\u001a\u00020#2\b\b\u0002\u0010k\u001a\u00020#H\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010v\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0011H\u0002¢\u0006\u0004\bv\u0010wJ/\u0010y\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010x*\u00020I2\b\u0010J\u001a\u0004\u0018\u00018\u00002\b\b\u0001\u0010d\u001a\u00020\u0011H\u0002¢\u0006\u0004\by\u0010zJ\u0017\u0010}\u001a\u00020\t2\u0006\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b}\u0010~J\u0017\u0010\u007f\u001a\u00020\t2\u0006\u0010|\u001a\u00020{H\u0002¢\u0006\u0004\b\u007f\u0010~J$\u0010\u0082\u0001\u001a\u00020\t2\u0006\u0010|\u001a\u00020{2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0002¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u0011\u0010\u0084\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0084\u0001\u0010\u000bJ\u0011\u0010\u0085\u0001\u001a\u00020\tH\u0002¢\u0006\u0005\b\u0085\u0001\u0010\u000bJ!\u0010\u0087\u0001\u001a\u00020\t2\r\u0010\u0086\u0001\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J+\u0010\u008c\u0001\u001a\u00020\u000f2\u0007\u0010\u0089\u0001\u001a\u00020\u00112\u000e\u0010\u008b\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010;H\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001c\u0010\u008f\u0001\u001a\u00020\t2\b\u0010\u008e\u0001\u001a\u00030\u008a\u0001H\u0002¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001J.\u0010\u0093\u0001\u001a\u00020\t2\u0007\u0010\u0091\u0001\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00112\t\u0010\u0092\u0001\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001J%\u0010\u0098\u0001\u001a\u00020\t2\u0007\u0010\u0095\u0001\u001a\u00020+2\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0002¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001J\u001b\u0010\u009a\u0001\u001a\u00020\u00112\u0007\u0010\u0089\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0006\b\u009a\u0001\u0010\u009b\u0001J5\u0010\u009f\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+2\u0007\u0010\u009c\u0001\u001a\u00020\u00112\u0007\u0010\u009d\u0001\u001a\u00020\u000f2\u0007\u0010\u009e\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\u001a\u0010¡\u0001\u001a\u00020\t2\u0007\u0010\u0091\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0005\b¡\u0001\u0010wJ5\u0010¥\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+2\u0007\u0010¢\u0001\u001a\u00020\u00112\u0007\u0010£\u0001\u001a\u00020\u00112\u0007\u0010¤\u0001\u001a\u00020\u000fH\u0002¢\u0006\u0006\b¥\u0001\u0010¦\u0001J\u001a\u0010§\u0001\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020+H\u0002¢\u0006\u0006\b§\u0001\u0010¨\u0001J\u001a\u0010©\u0001\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020+H\u0002¢\u0006\u0006\b©\u0001\u0010¨\u0001J\u001a\u0010ª\u0001\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020+H\u0002¢\u0006\u0006\bª\u0001\u0010«\u0001J(\u0010\u00ad\u0001\u001a\u0005\u0018\u00010¬\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010+2\u0007\u0010\u009c\u0001\u001a\u00020\u0011H\u0002¢\u0006\u0006\b\u00ad\u0001\u0010®\u0001J\u001e\u0010¯\u0001\u001a\u0004\u0018\u00010<2\b\u0010\u001f\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0006\b¯\u0001\u0010°\u0001J\u0019\u0010²\u0001\u001a\u0004\u0018\u000101*\u00030±\u0001H\u0002¢\u0006\u0006\b²\u0001\u0010³\u0001J\u001b\u0010µ\u0001\u001a\u00020\t2\u0007\u0010\u0006\u001a\u00030´\u0001H\u0016¢\u0006\u0006\bµ\u0001\u0010¶\u0001J\u001b\u0010·\u0001\u001a\u00020\t2\u0007\u0010\u0006\u001a\u00030´\u0001H\u0016¢\u0006\u0006\b·\u0001\u0010¶\u0001J\u001b\u0010¹\u0001\u001a\u00020\t2\u0007\u0010¸\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b¹\u0001\u0010º\u0001J\u001b\u0010»\u0001\u001a\u00020\t2\u0007\u0010¸\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0006\b»\u0001\u0010º\u0001J*\u0010¼\u0001\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0006\b¼\u0001\u0010½\u0001J\u001b\u0010¿\u0001\u001a\u00020\u000f2\u0007\u0010A\u001a\u00030¾\u0001H\u0000¢\u0006\u0006\b¿\u0001\u0010À\u0001J!\u0010x\u001a\u00020\u00112\u0007\u0010\u0084\u0001\u001a\u00020#2\u0006\u0010M\u001a\u00020#H\u0001¢\u0006\u0005\bx\u0010Á\u0001J\u001d\u0010Ä\u0001\u001a\u00030Ã\u00012\b\u0010Â\u0001\u001a\u00030´\u0001H\u0016¢\u0006\u0006\bÄ\u0001\u0010Å\u0001J\u0011\u0010Æ\u0001\u001a\u00020\tH\u0000¢\u0006\u0005\bÆ\u0001\u0010\u000bJ\u0013\u0010Ç\u0001\u001a\u00020\tH\u0080@¢\u0006\u0006\bÇ\u0001\u0010È\u0001J\u0019\u0010É\u0001\u001a\u00020\t2\u0006\u0010|\u001a\u00020{H\u0000¢\u0006\u0005\bÉ\u0001\u0010~R\u001b\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R/\u0010Ô\u0001\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u001e\n\u0006\bÎ\u0001\u0010Ï\u0001\u0012\u0005\bÓ\u0001\u0010\u000b\u001a\u0006\bÐ\u0001\u0010Ñ\u0001\"\u0005\bÒ\u0001\u0010wR=\u0010Ý\u0001\u001a\u000f\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000f0Õ\u00018\u0000@\u0000X\u0081\u000e¢\u0006\u001f\n\u0006\bÖ\u0001\u0010×\u0001\u0012\u0005\bÜ\u0001\u0010\u000b\u001a\u0006\bØ\u0001\u0010Ù\u0001\"\u0006\bÚ\u0001\u0010Û\u0001R\u0018\u0010á\u0001\u001a\u00030Þ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R0\u0010æ\u0001\u001a\u00020\u000f2\u0007\u0010â\u0001\u001a\u00020\u000f8\u0000@@X\u0080\u000e¢\u0006\u0016\n\u0005\bã\u0001\u0010}\u001a\u0005\bä\u0001\u0010\u0018\"\u0006\bå\u0001\u0010º\u0001R*\u0010î\u0001\u001a\u00030ç\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bè\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001\"\u0006\bì\u0001\u0010í\u0001R\"\u0010ò\u0001\u001a\u000b\u0012\u0005\u0012\u00030ï\u0001\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010ñ\u0001R+\u0010ù\u0001\u001a\u0004\u0018\u00010\u000f8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bó\u0001\u0010ô\u0001\u001a\u0006\bõ\u0001\u0010ö\u0001\"\u0006\b÷\u0001\u0010ø\u0001R\u0018\u0010ý\u0001\u001a\u00030ú\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bû\u0001\u0010ü\u0001R\u001e\u0010\u0081\u0002\u001a\u00070þ\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÿ\u0001\u0010\u0080\u0002R\u0019\u0010\u0083\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010Ï\u0001R\u0019\u0010\u0085\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0002\u0010Ï\u0001R\u001b\u0010\u0088\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0002\u0010\u0087\u0002R\u001b\u0010\u008a\u0002\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u0087\u0002R\u0018\u0010\u008c\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008b\u0002\u0010}R\u001f\u0010\u0091\u0002\u001a\n\u0012\u0005\u0012\u00030\u008e\u00020\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0002\u0010\u0090\u0002R\u001f\u0010\u0093\u0002\u001a\n\u0012\u0005\u0012\u00030\u008e\u00020\u008d\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0090\u0002R'\u0010\u0097\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020I0\u0094\u00020\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R'\u0010\u0099\u0002\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020I0\u0098\u00020\u0094\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0096\u0002R\u0018\u0010\u009a\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010Ï\u0001R\u001a\u0010\u009c\u0002\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010\u009b\u0002R\u001d\u0010\u009f\u0002\u001a\t\u0012\u0004\u0012\u00020{0\u009d\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bh\u0010\u009e\u0002R\u001d\u0010¢\u0002\u001a\t\u0012\u0004\u0012\u00020\t0 \u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010¡\u0002R\u0018\u0010£\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¿\u0001\u0010}R\u001b\u0010¦\u0002\u001a\u0005\u0018\u00010¤\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010¥\u0002R&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8B@\u0002X\u0082\u000e¢\u0006\u0010\n\u0006\b©\u0001\u0010§\u0002\u001a\u0006\bÏ\u0001\u0010¨\u0002R\u001a\u0010«\u0002\u001a\u00030\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b©\u0002\u0010ª\u0002R*\u0010³\u0002\u001a\u00030¬\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¯\u0002\u0010°\u0002\"\u0006\b±\u0002\u0010²\u0002R*\u0010¶\u0002\u001a\u00030¬\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b´\u0002\u0010®\u0002\u001a\u0006\b´\u0002\u0010°\u0002\"\u0006\bµ\u0002\u0010²\u0002R\u001f\u0010¹\u0002\u001a\u00020<8\u0000X\u0080D¢\u0006\u0010\n\u0006\b¯\u0002\u0010·\u0002\u001a\u0006\b\u00ad\u0002\u0010¸\u0002R\u001e\u0010»\u0002\u001a\u00020<8\u0000X\u0080D¢\u0006\u000f\n\u0005\bZ\u0010·\u0002\u001a\u0006\bº\u0002\u0010¸\u0002R\u0017\u0010¾\u0002\u001a\u00030¼\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0017\u0010½\u0002R!\u0010À\u0002\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u008d\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0002\u0010\u0090\u0002R\u0019\u0010Â\u0002\u001a\u00030\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b}\u0010Á\u0002R\u0018\u0010Ä\u0002\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bÃ\u0002\u0010}R\u0018\u0010Æ\u0002\u001a\u00030¬\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0002\u0010®\u0002R\u0018\u0010Ê\u0002\u001a\u00030Ç\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÈ\u0002\u0010É\u0002R\u001f\u0010Í\u0002\u001a\n\u0012\u0005\u0012\u00030\u008a\u00010Ë\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÌ\u0002\u0010ñ\u0001R%\u0010Ï\u0002\u001a\u0010\u0012\u0005\u0012\u00030\u008a\u0001\u0012\u0004\u0012\u00020\t0Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0002\u0010×\u0001R\u001e\u0010Ñ\u0002\u001a\t\u0012\u0005\u0012\u00030ï\u00010;8BX\u0082\u0004¢\u0006\b\u001a\u0006\bé\u0001\u0010Ð\u0002R\u0016\u0010Ò\u0002\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¿\u0002\u0010\u0018R\u001b\u0010Ô\u0002\u001a\u00020 *\u00020\u001a8BX\u0082\u0004¢\u0006\b\u001a\u0006\b©\u0002\u0010Ó\u0002R\u0016\u0010Ö\u0002\u001a\u00020\u000f8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÕ\u0002\u0010\u0018¨\u0006Ø\u0002"}, d2 = {"Landroidx/compose/ui/platform/u;", "Landroidx/core/view/a;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "Landroidx/compose/ui/platform/r;", "view", "<init>", "(Landroidx/compose/ui/platform/r;)V", "Ll30/j0;", "k0", "()V", "Lf2/q;", "Lu5/z;", "currentSemanticsNodes", "", "vertical", "", "direction", "Lu4/e;", "position", "w", "(Lf2/q;ZIJ)Z", "X", "()Z", "virtualViewId", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "A", "(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "E", "()Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "node", "Landroid/graphics/Rect;", "t", "(Lu5/z;)Landroid/graphics/Rect;", "", "left", "top", "right", "bottom", "E0", "(FFFF)Landroid/graphics/Rect;", "info", "Lu5/x;", "semanticsNode", "f0", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Lu5/x;)V", "y0", "(Lu5/x;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "Lx5/e;", "Landroid/text/SpannableString;", "J0", "(Lx5/e;)Landroid/text/SpannableString;", "A0", "U", "(I)Z", "j0", "eventType", "contentChangeType", "", "", "contentDescription", "q0", "(IILjava/lang/Integer;Ljava/util/List;)Z", "Landroid/view/accessibility/AccessibilityEvent;", "event", "p0", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "z", "(II)Landroid/view/accessibility/AccessibilityEvent;", "fromIndex", "toIndex", "itemCount", "", "text", "C", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;", "y", "action", "Landroid/os/Bundle;", "arguments", "c0", "(IILandroid/os/Bundle;)Z", "extraDataKey", "s", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Ljava/lang/String;Landroid/os/Bundle;)V", "nodeBoundsInScreen", "Lv4/e4;", "shape", "Lu4/g;", "Q", "(Lu5/x;Landroid/graphics/Rect;Lv4/e4;)Lu4/g;", "F0", "(Landroid/graphics/Rect;Landroid/graphics/Rect;)Lu4/g;", "textNode", "bounds", "Landroid/graphics/RectF;", "I0", "(Lu5/x;Lu4/g;)Landroid/graphics/RectF;", "Lu4/k;", "size", "Ll6/u;", "layoutDirection", "Lv4/m3;", "B", "(Lv4/e4;JLl6/u;)Lv4/m3;", "leftOffset", "topOffset", "C0", "(Lv4/m3;FF)Landroid/graphics/Rect;", "", "G0", "(Lv4/m3;)[F", "Landroid/graphics/Region;", "H0", "(Lv4/m3;FF)Landroid/graphics/Region;", "B0", "(Lu4/g;FF)Landroid/graphics/Rect;", "M0", "(I)V", "T", "L0", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "Ln5/j0;", "layoutNode", "Z", "(Ln5/j0;)V", "w0", "Lf2/k0;", "subtreeChangedSemanticsNodesIds", "v0", "(Ln5/j0;Lf2/k0;)V", "x", "N0", "newSemanticsNodes", "u0", "(Lf2/q;)V", "id", "Landroidx/compose/ui/platform/t2;", "oldScrollObservationScopes", "i0", "(ILjava/util/List;)Z", "scrollObservationScope", "l0", "(Landroidx/compose/ui/platform/t2;)V", "semanticsNodeId", OTUXParamsKeys.OT_UX_TITLE, "s0", "(IILjava/lang/String;)V", "newNode", "Landroidx/compose/ui/platform/u2;", "oldNode", "o0", "(Lu5/x;Landroidx/compose/ui/platform/u2;)V", "n0", "(I)I", "granularity", "forward", "extendSelection", "K0", "(Lu5/x;IZZ)Z", "t0", "start", "end", "traversalMode", "x0", "(Lu5/x;IIZ)Z", "G", "(Lu5/x;)I", "F", "V", "(Lu5/x;)Z", "Landroidx/compose/ui/platform/g;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "(Lu5/x;I)Landroidx/compose/ui/platform/g;", "O", "(Lu5/x;)Ljava/lang/String;", "Lu5/q;", "R", "(Lu5/q;)Lx5/e;", "Landroid/view/View;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "enabled", "onAccessibilityStateChanged", "(Z)V", "onTouchExplorationStateChanged", "v", "(ZIJ)Z", "Landroid/view/MotionEvent;", m20.a.f49006c, "(Landroid/view/MotionEvent;)Z", "(FF)I", "host", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "getAccessibilityNodeProvider", "(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "b0", "u", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a0", "a", "Landroidx/compose/ui/platform/r;", m20.a.f49005b, "()Landroidx/compose/ui/platform/r;", "b", "I", "getHoveredVirtualViewId$ui", "()I", "setHoveredVirtualViewId$ui", "getHoveredVirtualViewId$ui$annotations", "hoveredVirtualViewId", "Lkotlin/Function1;", "c", "Lz30/l;", "getOnSendAccessibilityEvent$ui", "()Lz30/l;", "setOnSendAccessibilityEvent$ui", "(Lz30/l;)V", "getOnSendAccessibilityEvent$ui$annotations", "onSendAccessibilityEvent", "Landroid/view/accessibility/AccessibilityManager;", "d", "Landroid/view/accessibility/AccessibilityManager;", "accessibilityManager", "value", "e", "getAccessibilityForceEnabledForTesting$ui", "setAccessibilityForceEnabledForTesting$ui", "accessibilityForceEnabledForTesting", "", "f", "J", "getSendRecurringAccessibilityEventsIntervalMillis$ui", "()J", "z0", "(J)V", "SendRecurringAccessibilityEventsIntervalMillis", "Landroid/accessibilityservice/AccessibilityServiceInfo;", "g", "Ljava/util/List;", "_enabledServices", "h", "Ljava/lang/Boolean;", "getRequestFromAccessibilityToolForTesting$ui", "()Ljava/lang/Boolean;", "setRequestFromAccessibilityToolForTesting$ui", "(Ljava/lang/Boolean;)V", "requestFromAccessibilityToolForTesting", "Landroid/os/Handler;", "i", "Landroid/os/Handler;", "handler", "Landroidx/compose/ui/platform/u$d;", "j", "Landroidx/compose/ui/platform/u$d;", "nodeProvider", "k", "accessibilityFocusedVirtualViewId", "l", "focusedVirtualViewId", "m", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "currentlyAccessibilityFocusedANI", "n", "currentlyFocusedANI", "o", "sendingFocusAffectingEvent", "Lf2/j0;", "Lu5/n;", "p", "Lf2/j0;", "pendingHorizontalScrollEvents", "q", "pendingVerticalScrollEvents", "Lf2/m1;", "r", "Lf2/m1;", "actionIdToLabel", "Lf2/p0;", "labelToActionId", "accessibilityCursorPosition", "Ljava/lang/Integer;", "previousTraversedNode", "Lf2/b;", "Lf2/b;", "subtreeChangedLayoutNodes", "Lh70/g;", "Lh70/g;", "boundsUpdateChannel", "currentSemanticsNodesInvalidated", "Landroidx/compose/ui/platform/u$e;", "Landroidx/compose/ui/platform/u$e;", "pendingTextTraversedEvent", "Lf2/q;", "()Lf2/q;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "Lf2/k0;", "paneDisplayed", "Lf2/h0;", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "Lf2/h0;", "N", "()Lf2/h0;", "setIdToBeforeMap$ui", "(Lf2/h0;)V", "idToBeforeMap", "M", "setIdToAfterMap$ui", "idToAfterMap", "Ljava/lang/String;", "()Ljava/lang/String;", "ExtraDataTestTraversalBeforeVal", "K", "ExtraDataTestTraversalAfterVal", "Lf6/w;", "Lf6/w;", "urlSpanCache", "Y", "previousSemanticsNodes", "Landroidx/compose/ui/platform/u2;", "previousSemanticsRoot", "d1", "checkingForSemanticsChanges", "s1", "drawingOrder", "Ljava/lang/Runnable;", "x1", "Ljava/lang/Runnable;", "semanticsChangeChecker", "", "y1", "scrollObservationScopes", "W1", "scheduleScrollEventIfNeededLambda", "()Ljava/util/List;", "enabledServices", "isTouchExplorationEnabled", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)Landroid/graphics/Rect;", "boundsInScreen", "W", "isEnabled", "X1", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class u extends androidx.core.view.a implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final int Y1 = 8;
    private static final f2.o Z1 = f2.p.c(o4.o.f56088a, o4.o.f56089b, o4.o.f56100m, o4.o.f56111x, o4.o.A, o4.o.B, o4.o.C, o4.o.D, o4.o.E, o4.o.F, o4.o.f56090c, o4.o.f56091d, o4.o.f56092e, o4.o.f56093f, o4.o.f56094g, o4.o.f56095h, o4.o.f56096i, o4.o.f56097j, o4.o.f56098k, o4.o.f56099l, o4.o.f56101n, o4.o.f56102o, o4.o.f56103p, o4.o.f56104q, o4.o.f56105r, o4.o.f56106s, o4.o.f56107t, o4.o.f56108u, o4.o.f56109v, o4.o.f56110w, o4.o.f56112y, o4.o.f56113z);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Integer previousTraversedNode;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final f2.b<n5.j0> subtreeChangedLayoutNodes;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final h70.g<l30.j0> boundsUpdateChannel;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean currentSemanticsNodesInvalidated;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private e pendingTextTraversedEvent;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private f2.q<u5.z> currentSemanticsNodes;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private f2.k0 paneDisplayed;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private f2.h0 idToBeforeMap;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private f2.h0 idToAfterMap;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final String ExtraDataTestTraversalBeforeVal;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final String ExtraDataTestTraversalAfterVal;

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private final z30.l<t2, l30.j0> scheduleScrollEventIfNeededLambda;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private final f6.w urlSpanCache;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private f2.j0<u2> previousSemanticsNodes;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private u2 previousSemanticsRoot;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final r view;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int hoveredVirtualViewId = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super AccessibilityEvent, Boolean> onSendAccessibilityEvent = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final AccessibilityManager accessibilityManager;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private boolean checkingForSemanticsChanges;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean accessibilityForceEnabledForTesting;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long SendRecurringAccessibilityEventsIntervalMillis;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private List<? extends AccessibilityServiceInfo> _enabledServices;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private Boolean requestFromAccessibilityToolForTesting;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private d nodeProvider;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private int accessibilityFocusedVirtualViewId;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int focusedVirtualViewId;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private AccessibilityNodeInfoCompat currentlyAccessibilityFocusedANI;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private AccessibilityNodeInfoCompat currentlyFocusedANI;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean sendingFocusAffectingEvent;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final f2.j0<ScrollAxisRange> pendingHorizontalScrollEvents;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final f2.j0<ScrollAxisRange> pendingVerticalScrollEvents;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private f2.m1<f2.m1<CharSequence>> actionIdToLabel;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private final f2.h0 drawingOrder;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private f2.m1<f2.p0<CharSequence>> labelToActionId;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private final Runnable semanticsChangeChecker;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private int accessibilityCursorPosition;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private final List<t2> scrollObservationScopes;

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/u$a;", "", "<init>", "()V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Lu5/x;", "semanticsNode", "Ll30/j0;", "a", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Lu5/x;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4912a = new a();

        private a() {
        }

        public static final void a(AccessibilityNodeInfoCompat info, u5.x semanticsNode) {
            AccessibilityAction accessibilityAction;
            if (!v.n(semanticsNode) || (accessibilityAction = (AccessibilityAction) u5.r.a(semanticsNode.getUnmergedConfig(), u5.p.f75213a.y())) == null) {
                return;
            }
            info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionSetProgress, accessibilityAction.getLabel()));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/platform/u$b;", "", "<init>", "()V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "info", "Lu5/x;", "semanticsNode", "Ll30/j0;", "a", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Lu5/x;)V", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4913a = new b();

        private b() {
        }

        public static final void a(AccessibilityNodeInfoCompat info, u5.x semanticsNode) {
            u5.l lVar = (u5.l) u5.r.a(semanticsNode.getUnmergedConfig(), u5.d0.f75112a.E());
            if (v.n(semanticsNode)) {
                if (lVar == null ? false : u5.l.m(lVar.getValue(), u5.l.INSTANCE.b())) {
                    return;
                }
                u5.q unmergedConfig = semanticsNode.getUnmergedConfig();
                u5.p pVar = u5.p.f75213a;
                AccessibilityAction accessibilityAction = (AccessibilityAction) u5.r.a(unmergedConfig, pVar.s());
                if (accessibilityAction != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageUp, accessibilityAction.getLabel()));
                }
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) u5.r.a(semanticsNode.getUnmergedConfig(), pVar.p());
                if (accessibilityAction2 != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageDown, accessibilityAction2.getLabel()));
                }
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) u5.r.a(semanticsNode.getUnmergedConfig(), pVar.q());
                if (accessibilityAction3 != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageLeft, accessibilityAction3.getLabel()));
                }
                AccessibilityAction accessibilityAction4 = (AccessibilityAction) u5.r.a(semanticsNode.getUnmergedConfig(), pVar.r());
                if (accessibilityAction4 != null) {
                    info.b(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageRight, accessibilityAction4.getLabel()));
                }
            }
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/platform/u$d;", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "<init>", "(Landroidx/compose/ui/platform/u;)V", "", "virtualViewId", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "b", "(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "action", "Landroid/os/Bundle;", "arguments", "", "f", "(IILandroid/os/Bundle;)Z", "info", "", "extraDataKey", "Ll30/j0;", "a", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Ljava/lang/String;Landroid/os/Bundle;)V", "focus", "d", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private final class d extends AccessibilityNodeProviderCompat {
        public d() {
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public void a(int virtualViewId, AccessibilityNodeInfoCompat info, String extraDataKey, Bundle arguments) {
            u.this.s(virtualViewId, info, extraDataKey, arguments);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public AccessibilityNodeInfoCompat b(int virtualViewId) {
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA = u.this.A(virtualViewId);
            u uVar = u.this;
            if (uVar.sendingFocusAffectingEvent) {
                if (virtualViewId == uVar.accessibilityFocusedVirtualViewId) {
                    uVar.currentlyAccessibilityFocusedANI = accessibilityNodeInfoCompatA;
                }
                if (virtualViewId == uVar.focusedVirtualViewId) {
                    uVar.currentlyFocusedANI = accessibilityNodeInfoCompatA;
                }
            }
            return accessibilityNodeInfoCompatA;
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public AccessibilityNodeInfoCompat d(int focus) {
            if (focus == 1) {
                if (u.this.focusedVirtualViewId == Integer.MIN_VALUE) {
                    return null;
                }
                return b(u.this.focusedVirtualViewId);
            }
            if (focus == 2) {
                return b(u.this.accessibilityFocusedVirtualViewId);
            }
            throw new IllegalArgumentException("Unknown focus type: " + focus);
        }

        @Override // androidx.core.view.accessibility.AccessibilityNodeProviderCompat
        public boolean f(int virtualViewId, int action, Bundle arguments) {
            return u.this.c0(virtualViewId, action, arguments);
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\r\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/platform/u$e;", "", "Lu5/x;", "node", "", "action", "granularity", "fromIndex", "toIndex", "", "traverseTime", "<init>", "(Lu5/x;IIIIJ)V", "a", "Lu5/x;", "d", "()Lu5/x;", "b", "I", "()I", "c", "e", "f", "J", "()J", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    private static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final u5.x node;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private final int action;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private final int granularity;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        private final int fromIndex;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        private final int toIndex;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private final long traverseTime;

        public e(u5.x xVar, int i11, int i12, int i13, int i14, long j11) {
            this.node = xVar;
            this.action = i11;
            this.granularity = i12;
            this.fromIndex = i13;
            this.toIndex = i14;
            this.traverseTime = j11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getFromIndex() {
            return this.fromIndex;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getGranularity() {
            return this.granularity;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final u5.x getNode() {
            return this.node;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getToIndex() {
            return this.toIndex;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final long getTraverseTime() {
            return this.traverseTime;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @kotlin.coroutines.jvm.internal.f(c = "androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat", f = "AndroidComposeViewAccessibilityDelegateCompat.android.kt", l = {2196, 2231}, m = "boundsUpdatesEventLoop$ui", v = 1)
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    static final class f extends kotlin.coroutines.jvm.internal.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f4921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f4922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f4923c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f4925e;

        f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.a
        public final Object invokeSuspend(Object obj) {
            this.f4923c = obj;
            this.f4925e |= Integer.MIN_VALUE;
            return u.this.u(this);
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lu5/x;", "it", "", "a", "(Lu5/x;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class g extends kotlin.jvm.internal.u implements z30.l<u5.x, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g f4926b = new g();

        g() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(u5.x xVar) {
            return Boolean.valueOf(u5.a0.a(xVar));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\u0007\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR\"\u0010\u000f\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"androidx/compose/ui/platform/u$h", "Lu5/i0;", "T", "Lu5/h0;", "key", "value", "Ll30/j0;", "b", "(Lu5/h0;Ljava/lang/Object;)V", "", "a", "Z", "()Z", "setHasMatchedShape", "(Z)V", "hasMatchedShape", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class h implements u5.i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private boolean hasMatchedShape;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e4 f4928b;

        h(e4 e4Var) {
            this.f4928b = e4Var;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getHasMatchedShape() {
            return this.hasMatchedShape;
        }

        @Override // u5.i0
        public <T> void b(u5.h0<T> key, T value) {
            if (value == this.f4928b) {
                this.hasMatchedShape = true;
            }
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/view/accessibility/AccessibilityEvent;", "it", "", "a", "(Landroid/view/accessibility/AccessibilityEvent;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.l<AccessibilityEvent, Boolean> {
        i() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(u.this.getView().getParent().requestSendAccessibilityEvent(u.this.getView(), accessibilityEvent));
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ t2 f4930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u f4931c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(t2 t2Var, u uVar) {
            super(0);
            this.f4930b = t2Var;
            this.f4931c = uVar;
        }

        public final void a() {
            u5.x semanticsNode;
            n5.j0 layoutNode;
            ScrollAxisRange horizontalScrollAxisRange = this.f4930b.getHorizontalScrollAxisRange();
            ScrollAxisRange verticalScrollAxisRange = this.f4930b.getVerticalScrollAxisRange();
            Float oldXValue = this.f4930b.getOldXValue();
            Float oldYValue = this.f4930b.getOldYValue();
            float fFloatValue = (horizontalScrollAxisRange == null || oldXValue == null) ? 0.0f : horizontalScrollAxisRange.c().invoke().floatValue() - oldXValue.floatValue();
            float fFloatValue2 = (verticalScrollAxisRange == null || oldYValue == null) ? 0.0f : verticalScrollAxisRange.c().invoke().floatValue() - oldYValue.floatValue();
            if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                int iN0 = this.f4931c.n0(this.f4930b.getSemanticsNodeId());
                u5.z zVar = (u5.z) this.f4931c.I().b(this.f4931c.accessibilityFocusedVirtualViewId);
                if (zVar != null) {
                    u uVar = this.f4931c;
                    try {
                        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = uVar.currentlyAccessibilityFocusedANI;
                        if (accessibilityNodeInfoCompat != null) {
                            accessibilityNodeInfoCompat.q0(uVar.t(zVar));
                            l30.j0 j0Var = l30.j0.f45804a;
                        }
                    } catch (IllegalStateException unused) {
                        l30.j0 j0Var2 = l30.j0.f45804a;
                    }
                }
                u5.z zVar2 = (u5.z) this.f4931c.I().b(this.f4931c.focusedVirtualViewId);
                if (zVar2 != null) {
                    u uVar2 = this.f4931c;
                    try {
                        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat2 = uVar2.currentlyFocusedANI;
                        if (accessibilityNodeInfoCompat2 != null) {
                            accessibilityNodeInfoCompat2.q0(uVar2.t(zVar2));
                            l30.j0 j0Var3 = l30.j0.f45804a;
                        }
                    } catch (IllegalStateException unused2) {
                        l30.j0 j0Var4 = l30.j0.f45804a;
                    }
                }
                this.f4931c.getView().invalidate();
                u5.z zVar3 = (u5.z) this.f4931c.I().b(iN0);
                if (zVar3 != null && (semanticsNode = zVar3.getSemanticsNode()) != null && (layoutNode = semanticsNode.getLayoutNode()) != null) {
                    u uVar3 = this.f4931c;
                    if (horizontalScrollAxisRange != null) {
                        uVar3.pendingHorizontalScrollEvents.r(iN0, horizontalScrollAxisRange);
                    }
                    if (verticalScrollAxisRange != null) {
                        uVar3.pendingVerticalScrollEvents.r(iN0, verticalScrollAxisRange);
                    }
                    uVar3.Z(layoutNode);
                }
            }
            if (horizontalScrollAxisRange != null) {
                this.f4930b.g(horizontalScrollAxisRange.c().invoke());
            }
            if (verticalScrollAxisRange != null) {
                this.f4930b.h(verticalScrollAxisRange.c().invoke());
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/t2;", "it", "Ll30/j0;", "a", "(Landroidx/compose/ui/platform/t2;)V"}, k = 3, mv = {2, 0, 0})
    static final class k extends kotlin.jvm.internal.u implements z30.l<t2, l30.j0> {
        k() {
            super(1);
        }

        public final void a(t2 t2Var) {
            u.this.l0(t2Var);
        }

        @Override // z30.l
        public /* bridge */ /* synthetic */ l30.j0 invoke(t2 t2Var) {
            a(t2Var);
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/j0;", "it", "", "a", "(Ln5/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class l extends kotlin.jvm.internal.u implements z30.l<n5.j0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final l f4933b = new l();

        l() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(n5.j0 j0Var) {
            u5.q qVarI = j0Var.i();
            boolean z11 = false;
            if (qVarI != null && qVarI.getIsMergingSemanticsOfDescendants()) {
                z11 = true;
            }
            return Boolean.valueOf(z11);
        }
    }

    /* JADX INFO: compiled from: AndroidComposeViewAccessibilityDelegateCompat.android.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ln5/j0;", "it", "", "a", "(Ln5/j0;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class m extends kotlin.jvm.internal.u implements z30.l<n5.j0, Boolean> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final m f4934b = new m();

        m() {
            super(1);
        }

        @Override // z30.l
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(n5.j0 j0Var) {
            return Boolean.valueOf(j0Var.getNodes().p(n5.h1.a(8)));
        }
    }

    public u(r rVar) {
        this.view = rVar;
        Object systemService = rVar.getContext().getSystemService("accessibility");
        kotlin.jvm.internal.s.g(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.accessibilityManager = (AccessibilityManager) systemService;
        this.SendRecurringAccessibilityEventsIntervalMillis = 100L;
        this.handler = new Handler(Looper.getMainLooper());
        this.nodeProvider = new d();
        this.accessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
        this.focusedVirtualViewId = Integer.MIN_VALUE;
        this.pendingHorizontalScrollEvents = new f2.j0<>(0, 1, null);
        this.pendingVerticalScrollEvents = new f2.j0<>(0, 1, null);
        this.actionIdToLabel = new f2.m1<>(0, 1, null);
        this.labelToActionId = new f2.m1<>(0, 1, null);
        this.accessibilityCursorPosition = -1;
        this.subtreeChangedLayoutNodes = new f2.b<>(0, 1, null);
        this.boundsUpdateChannel = h70.j.b(1, null, null, 6, null);
        this.currentSemanticsNodesInvalidated = true;
        this.currentSemanticsNodes = f2.r.b();
        this.paneDisplayed = new f2.k0(0, 1, null);
        this.idToBeforeMap = new f2.h0(0, 1, null);
        this.idToAfterMap = new f2.h0(0, 1, null);
        this.ExtraDataTestTraversalBeforeVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ExtraDataTestTraversalAfterVal = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.urlSpanCache = new f6.w();
        this.previousSemanticsNodes = f2.r.c();
        this.previousSemanticsRoot = new u2(rVar.getSemanticsOwner().d(), f2.r.b());
        this.drawingOrder = f2.m.a();
        rVar.addOnAttachStateChangeListener(this);
        this.semanticsChangeChecker = new Runnable() { // from class: androidx.compose.ui.platform.t
            @Override // java.lang.Runnable
            public final void run() {
                u.m0(this.f4847a);
            }
        };
        this.scrollObservationScopes = new ArrayList();
        this.scheduleScrollEventIfNeededLambda = new k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final AccessibilityNodeInfoCompat A(int virtualViewId) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        r.c viewTreeOwners = this.view.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycleOwner = viewTreeOwners.getLifecycleOwner()) == null || (lifecycle = lifecycleOwner.getLifecycle()) == null) ? null : lifecycle.getState()) == Lifecycle.State.DESTROYED) {
            return E();
        }
        u5.z zVarB = I().b(virtualViewId);
        if (zVarB == null) {
            return E();
        }
        u5.x semanticsNode = zVarB.getSemanticsNode();
        boolean zE = kotlin.jvm.internal.s.e(u5.r.a(semanticsNode.p(), u5.d0.f75112a.v()), Boolean.TRUE);
        if (zE && !X()) {
            return null;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatF0 = AccessibilityNodeInfoCompat.f0();
        accessibilityNodeInfoCompatF0.l0(zE);
        if (virtualViewId == -1) {
            ViewParent parentForAccessibility = this.view.getParentForAccessibility();
            accessibilityNodeInfoCompatF0.R0(parentForAccessibility instanceof View ? (View) parentForAccessibility : null);
        } else {
            u5.x xVarT = semanticsNode.t();
            Integer numValueOf = xVarT != null ? Integer.valueOf(xVarT.getId()) : null;
            if (numValueOf == null) {
                k5.a.d("semanticsNode " + virtualViewId + " has null parent");
                throw new KotlinNothingValueException();
            }
            int iIntValue = numValueOf.intValue();
            accessibilityNodeInfoCompatF0.S0(this.view, iIntValue != this.view.getSemanticsOwner().d().getId() ? iIntValue : -1);
        }
        accessibilityNodeInfoCompatF0.a1(this.view, virtualViewId);
        accessibilityNodeInfoCompatF0.q0(t(zVarB));
        f0(virtualViewId, accessibilityNodeInfoCompatF0, semanticsNode);
        return accessibilityNodeInfoCompatF0;
    }

    private final void A0(u5.x node, AccessibilityNodeInfoCompat info) {
        x5.e eVarS = v.s(node);
        info.c1(eVarS != null ? J0(eVarS) : null);
    }

    private final v4.m3 B(e4 e4Var, long j11, l6.u uVar) {
        return e4Var.a(j11, uVar, this.view.getDensity());
    }

    private final Rect B0(u4.g gVar, float f11, float f12) {
        return new Rect((int) (gVar.getLeft() + f11), (int) (gVar.getTop() + f12), (int) (gVar.getRight() + f11), (int) (gVar.getBottom() + f12));
    }

    private final AccessibilityEvent C(int virtualViewId, Integer fromIndex, Integer toIndex, Integer itemCount, CharSequence text) {
        AccessibilityEvent accessibilityEventZ = z(virtualViewId, 8192);
        if (fromIndex != null) {
            accessibilityEventZ.setFromIndex(fromIndex.intValue());
        }
        if (toIndex != null) {
            accessibilityEventZ.setToIndex(toIndex.intValue());
        }
        if (itemCount != null) {
            accessibilityEventZ.setItemCount(itemCount.intValue());
        }
        if (text != null) {
            accessibilityEventZ.getText().add(text);
        }
        return accessibilityEventZ;
    }

    private final Rect C0(v4.m3 m3Var, float f11, float f12) {
        if ((m3Var instanceof m3.b) || (m3Var instanceof m3.c)) {
            return B0(m3Var.getRect(), f11, f12);
        }
        return null;
    }

    static /* synthetic */ Rect D0(u uVar, u4.g gVar, float f11, float f12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f12 = 0.0f;
        }
        return uVar.B0(gVar, f11, f12);
    }

    private final AccessibilityNodeInfoCompat E() {
        if (this.accessibilityManager.isEnabled()) {
            return null;
        }
        return AccessibilityNodeInfoCompat.f0();
    }

    private final Rect E0(float left, float top, float right, float bottom) {
        long jO = this.view.o(u4.e.e((((long) Float.floatToRawIntBits(top)) & 4294967295L) | (Float.floatToRawIntBits(left) << 32)));
        long jO2 = this.view.o(u4.e.e((((long) Float.floatToRawIntBits(bottom)) & 4294967295L) | (Float.floatToRawIntBits(right) << 32)));
        int i11 = (int) (jO >> 32);
        int i12 = (int) (jO2 >> 32);
        int i13 = (int) (jO & 4294967295L);
        int i14 = (int) (jO2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12))), (int) Math.floor(Math.min(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14))));
    }

    private final int F(u5.x node) {
        u5.q unmergedConfig = node.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        return (unmergedConfig.d(d0Var.d()) || !node.getUnmergedConfig().d(d0Var.L())) ? this.accessibilityCursorPosition : z3.i(((z3) node.getUnmergedConfig().h(d0Var.L())).getPackedValue());
    }

    private final u4.g F0(Rect rect, Rect rect2) {
        float f11 = rect.left - rect2.left;
        float f12 = rect.top - rect2.top;
        return new u4.g(f11, f12, rect.width() + f11, rect.height() + f12);
    }

    private final int G(u5.x node) {
        u5.q unmergedConfig = node.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        return (unmergedConfig.d(d0Var.d()) || !node.getUnmergedConfig().d(d0Var.L())) ? this.accessibilityCursorPosition : z3.n(((z3) node.getUnmergedConfig().h(d0Var.L())).getPackedValue());
    }

    private final float[] G0(v4.m3 m3Var) {
        if (!(m3Var instanceof m3.c)) {
            return null;
        }
        m3.c cVar = (m3.c) m3Var;
        return new float[]{Float.intBitsToFloat((int) (cVar.getRoundRect().getTopLeftCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getTopLeftCornerRadius() & 4294967295L)), Float.intBitsToFloat((int) (cVar.getRoundRect().getTopRightCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getTopRightCornerRadius() & 4294967295L)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomRightCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomRightCornerRadius() & 4294967295L)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomLeftCornerRadius() >> 32)), Float.intBitsToFloat((int) (cVar.getRoundRect().getBottomLeftCornerRadius() & 4294967295L))};
    }

    private final Rect H(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        Rect rect = new Rect();
        accessibilityNodeInfoCompat.n(rect);
        return rect;
    }

    private final Region H0(v4.m3 m3Var, float f11, float f12) {
        if (!(m3Var instanceof m3.a)) {
            return null;
        }
        m3.a aVar = (m3.a) m3Var;
        Region region = new Region(D0(this, aVar.getRect().q(f11, f12), 0.0f, 0.0f, 3, null));
        Region region2 = new Region();
        v4.q3 path = aVar.getPath();
        if (!(path instanceof v4.s0)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path internalPath = ((v4.s0) path).getInternalPath();
        internalPath.offset(f11, f12);
        region2.setPath(internalPath, region);
        return region2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f2.q<u5.z> I() {
        if (this.currentSemanticsNodesInvalidated) {
            this.currentSemanticsNodesInvalidated = false;
            this.currentSemanticsNodes = u5.c0.a(this.view.getSemanticsOwner(), -1, g.f4926b);
            if (W()) {
                v.w(this.currentSemanticsNodes, this.idToBeforeMap, this.idToAfterMap, this.view.getContext().getResources());
            }
        }
        return this.currentSemanticsNodes;
    }

    private final RectF I0(u5.x textNode, u4.g bounds) {
        if (textNode == null) {
            return null;
        }
        u4.g gVarR = bounds.r(textNode.u());
        u4.g gVarK = textNode.k();
        u4.g gVarN = gVarR.p(gVarK) ? gVarR.n(gVarK) : null;
        if (gVarN == null) {
            return null;
        }
        r rVar = this.view;
        float left = gVarN.getLeft();
        long jO = rVar.o(u4.e.e((((long) Float.floatToRawIntBits(gVarN.getTop())) & 4294967295L) | (((long) Float.floatToRawIntBits(left)) << 32)));
        long jO2 = this.view.o(u4.e.e((((long) Float.floatToRawIntBits(gVarN.getRight())) << 32) | (((long) Float.floatToRawIntBits(gVarN.getBottom())) & 4294967295L)));
        int i11 = (int) (jO >> 32);
        int i12 = (int) (jO2 >> 32);
        int i13 = (int) (jO & 4294967295L);
        int i14 = (int) (jO2 & 4294967295L);
        return new RectF(Math.min(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), Math.min(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14)), Math.max(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12)), Math.max(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14)));
    }

    private final List<AccessibilityServiceInfo> J() {
        List list = this._enabledServices;
        if (list != null) {
            return list;
        }
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = this.accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this._enabledServices = enabledAccessibilityServiceList;
        return enabledAccessibilityServiceList;
    }

    private final SpannableString J0(x5.e eVar) {
        return (SpannableString) L0(f6.a.b(eVar, this.view.getDensity(), this.view.getFontFamilyResolver(), this.urlSpanCache), 100000);
    }

    private final boolean K0(u5.x node, int granularity, boolean forward, boolean extendSelection) {
        int iG;
        int i11;
        int id2 = node.getId();
        Integer num = this.previousTraversedNode;
        if (num == null || id2 != num.intValue()) {
            this.accessibilityCursorPosition = -1;
            this.previousTraversedNode = Integer.valueOf(node.getId());
        }
        String strO = O(node);
        boolean z11 = false;
        if (strO != null && strO.length() != 0) {
            androidx.compose.ui.platform.g gVarP = P(node, granularity);
            if (gVarP == null) {
                return false;
            }
            int iF = F(node);
            if (iF == -1) {
                iF = forward ? 0 : strO.length();
            }
            int[] iArrA = forward ? gVarP.a(iF) : gVarP.b(iF);
            if (iArrA == null) {
                return false;
            }
            int i12 = iArrA[0];
            z11 = true;
            int i13 = iArrA[1];
            if (extendSelection && V(node)) {
                iG = G(node);
                if (iG == -1) {
                    iG = forward ? i12 : i13;
                }
                i11 = forward ? i13 : i12;
            } else {
                iG = forward ? i13 : i12;
                i11 = iG;
            }
            this.pendingTextTraversedEvent = new e(node, forward ? 256 : 512, granularity, i12, i13, SystemClock.uptimeMillis());
            x0(node, iG, i11, true);
        }
        return z11;
    }

    private final <T extends CharSequence> T L0(T text, int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size should be greater than 0");
        }
        if (text == null || text.length() == 0 || text.length() <= size) {
            return text;
        }
        int i11 = size - 1;
        if (Character.isHighSurrogate(text.charAt(i11)) && Character.isLowSurrogate(text.charAt(size))) {
            size = i11;
        }
        T t11 = (T) text.subSequence(0, size);
        kotlin.jvm.internal.s.g(t11, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
        return t11;
    }

    private final void M0(int virtualViewId) {
        int i11 = this.hoveredVirtualViewId;
        if (i11 == virtualViewId) {
            return;
        }
        this.hoveredVirtualViewId = virtualViewId;
        r0(this, virtualViewId, 128, null, null, 12, null);
        r0(this, i11, 256, null, null, 12, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void N0() {
        /*
            Method dump skipped, instruction units count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.N0():void");
    }

    private final String O(u5.x node) {
        x5.e eVar;
        if (node == null) {
            return null;
        }
        u5.q unmergedConfig = node.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        if (unmergedConfig.d(d0Var.d())) {
            return n6.b.e((List) node.getUnmergedConfig().h(d0Var.d()), ",", null, null, 0, null, null, 62, null);
        }
        if (node.getUnmergedConfig().d(d0Var.g())) {
            x5.e eVarR = R(node.getUnmergedConfig());
            if (eVarR != null) {
                return eVarR.getText();
            }
            return null;
        }
        List list = (List) u5.r.a(node.getUnmergedConfig(), d0Var.K());
        if (list == null || (eVar = (x5.e) kotlin.collections.u.u0(list)) == null) {
            return null;
        }
        return eVar.getText();
    }

    private final androidx.compose.ui.platform.g P(u5.x node, int granularity) {
        String strO;
        TextLayoutResult textLayoutResultC;
        if (node == null || (strO = O(node)) == null || strO.length() == 0) {
            return null;
        }
        if (granularity == 1) {
            c cVarA = c.INSTANCE.a(this.view.getContext().getResources().getConfiguration().locale);
            cVarA.e(strO);
            return cVarA;
        }
        if (granularity == 2) {
            androidx.compose.ui.platform.h hVarA = androidx.compose.ui.platform.h.INSTANCE.a(this.view.getContext().getResources().getConfiguration().locale);
            hVarA.e(strO);
            return hVarA;
        }
        if (granularity != 4) {
            if (granularity == 8) {
                androidx.compose.ui.platform.f fVarA = androidx.compose.ui.platform.f.INSTANCE.a();
                fVarA.e(strO);
                return fVarA;
            }
            if (granularity != 16) {
                return null;
            }
        }
        if (!node.getUnmergedConfig().d(u5.p.f75213a.i()) || (textLayoutResultC = v2.c(node.getUnmergedConfig())) == null) {
            return null;
        }
        if (granularity == 4) {
            androidx.compose.ui.platform.d dVarA = androidx.compose.ui.platform.d.INSTANCE.a();
            dVarA.j(strO, textLayoutResultC);
            return dVarA;
        }
        androidx.compose.ui.platform.e eVarA = androidx.compose.ui.platform.e.INSTANCE.a();
        eVarA.j(strO, textLayoutResultC, node);
        return eVarA;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008a A[LOOP:0: B:5:0x0021->B:37:0x008a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008f A[EDGE_INSN: B:50:0x008f->B:38:0x008f BREAK  A[LOOP:0: B:5:0x0021->B:37:0x008a], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final u4.g Q(u5.x r11, android.graphics.Rect r12, v4.e4 r13) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.Q(u5.x, android.graphics.Rect, v4.e4):u4.g");
    }

    private final x5.e R(u5.q qVar) {
        return (x5.e) u5.r.a(qVar, u5.d0.f75112a.g());
    }

    private final boolean U(int virtualViewId) {
        return this.accessibilityFocusedVirtualViewId == virtualViewId;
    }

    private final boolean V(u5.x node) {
        u5.q unmergedConfig = node.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        return !unmergedConfig.d(d0Var.d()) && node.getUnmergedConfig().d(d0Var.g());
    }

    private final boolean X() {
        Boolean bool = this.requestFromAccessibilityToolForTesting;
        if (kotlin.jvm.internal.s.e(bool, Boolean.TRUE)) {
            return true;
        }
        if (kotlin.jvm.internal.s.e(bool, Boolean.FALSE)) {
            return false;
        }
        return o7.c.a(this.accessibilityManager);
    }

    private final boolean Y() {
        if (this.accessibilityForceEnabledForTesting) {
            return true;
        }
        return this.accessibilityManager.isEnabled() && this.accessibilityManager.isTouchExplorationEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Z(n5.j0 layoutNode) {
        if (this.subtreeChangedLayoutNodes.add(layoutNode)) {
            this.boundsUpdateChannel.a(l30.j0.f45804a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:101:0x01d0 -> B:102:0x01d1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:102:0x01d1
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean c0(int r20, int r21, android.os.Bundle r22) {
        /*
            Method dump skipped, instruction units count: 1996
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.c0(int, int, android.os.Bundle):boolean");
    }

    private static final boolean d0(ScrollAxisRange scrollAxisRange, float f11) {
        if (f11 >= 0.0f || scrollAxisRange.c().invoke().floatValue() <= 0.0f) {
            return f11 > 0.0f && scrollAxisRange.c().invoke().floatValue() < scrollAxisRange.a().invoke().floatValue();
        }
        return true;
    }

    private static final float e0(float f11, float f12) {
        if (Math.signum(f11) == Math.signum(f12)) {
            return Math.abs(f11) < Math.abs(f12) ? f11 : f12;
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void f0(int r23, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r24, u5.x r25) {
        /*
            Method dump skipped, instruction units count: 2473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.f0(int, androidx.core.view.accessibility.AccessibilityNodeInfoCompat, u5.x):void");
    }

    private static final boolean g0(ScrollAxisRange scrollAxisRange) {
        if (scrollAxisRange.c().invoke().floatValue() <= 0.0f || scrollAxisRange.getReverseScrolling()) {
            return scrollAxisRange.c().invoke().floatValue() < scrollAxisRange.a().invoke().floatValue() && scrollAxisRange.getReverseScrolling();
        }
        return true;
    }

    private static final boolean h0(ScrollAxisRange scrollAxisRange) {
        if (scrollAxisRange.c().invoke().floatValue() >= scrollAxisRange.a().invoke().floatValue() || scrollAxisRange.getReverseScrolling()) {
            return scrollAxisRange.c().invoke().floatValue() > 0.0f && scrollAxisRange.getReverseScrolling();
        }
        return true;
    }

    private final boolean i0(int id2, List<t2> oldScrollObservationScopes) {
        boolean z11;
        t2 t2VarA = v2.a(oldScrollObservationScopes, id2);
        if (t2VarA != null) {
            z11 = false;
        } else {
            t2 t2Var = new t2(id2, this.scrollObservationScopes, null, null, null, null);
            z11 = true;
            t2VarA = t2Var;
        }
        this.scrollObservationScopes.add(t2VarA);
        return z11;
    }

    private final boolean j0(int virtualViewId) {
        if (!Y() || U(virtualViewId)) {
            return false;
        }
        int i11 = this.accessibilityFocusedVirtualViewId;
        if (i11 != Integer.MIN_VALUE) {
            r0(this, i11, WXMediaMessage.THUMB_LENGTH_LIMIT, null, null, 12, null);
        }
        this.accessibilityFocusedVirtualViewId = virtualViewId;
        this.view.invalidate();
        r0(this, virtualViewId, 32768, null, null, 12, null);
        return true;
    }

    private final void k0() {
        this._enabledServices = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l0(t2 scrollObservationScope) {
        if (scrollObservationScope.m1()) {
            n5.s1 snapshotObserver = this.view.getSnapshotObserver();
            snapshotObserver.observer.k(scrollObservationScope, this.scheduleScrollEventIfNeededLambda, new j(scrollObservationScope, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(u uVar) {
        Trace.beginSection("measureAndLayout");
        try {
            n5.q1.D(uVar.view, false, 1, null);
            l30.j0 j0Var = l30.j0.f45804a;
            Trace.endSection();
            Trace.beginSection("checkForSemanticsChanges");
            try {
                uVar.x();
                Trace.endSection();
                uVar.checkingForSemanticsChanges = false;
            } finally {
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int n0(int id2) {
        if (id2 == this.view.getSemanticsOwner().d().getId()) {
            return -1;
        }
        return id2;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void o0(u5.x r17, androidx.compose.ui.platform.u2 r18) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.o0(u5.x, androidx.compose.ui.platform.u2):void");
    }

    private final boolean p0(AccessibilityEvent event) {
        if (!W()) {
            return false;
        }
        if (event.getEventType() == 2048 || event.getEventType() == 32768) {
            this.sendingFocusAffectingEvent = true;
        }
        try {
            return this.onSendAccessibilityEvent.invoke(event).booleanValue();
        } finally {
            this.sendingFocusAffectingEvent = false;
        }
    }

    private final boolean q0(int virtualViewId, int eventType, Integer contentChangeType, List<String> contentDescription) {
        if (virtualViewId == Integer.MIN_VALUE || !W()) {
            return false;
        }
        AccessibilityEvent accessibilityEventZ = z(virtualViewId, eventType);
        if (contentChangeType != null) {
            accessibilityEventZ.setContentChangeTypes(contentChangeType.intValue());
        }
        if (contentDescription != null) {
            accessibilityEventZ.setContentDescription(n6.b.e(contentDescription, ",", null, null, 0, null, null, 62, null));
        }
        return p0(accessibilityEventZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean r0(u uVar, int i11, int i12, Integer num, List list, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            num = null;
        }
        if ((i13 & 8) != 0) {
            list = null;
        }
        return uVar.q0(i11, i12, num, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(int virtualViewId, AccessibilityNodeInfoCompat info, String extraDataKey, Bundle arguments) {
        u5.x semanticsNode;
        float[] fArrG0;
        u5.z zVarB = I().b(virtualViewId);
        if (zVarB == null || (semanticsNode = zVarB.getSemanticsNode()) == null) {
            return;
        }
        String strO = O(semanticsNode);
        if (kotlin.jvm.internal.s.e(extraDataKey, this.ExtraDataTestTraversalBeforeVal)) {
            int iE = this.idToBeforeMap.e(virtualViewId, -1);
            if (iE != -1) {
                info.z().putInt(extraDataKey, iE);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(extraDataKey, this.ExtraDataTestTraversalAfterVal)) {
            int iE2 = this.idToAfterMap.e(virtualViewId, -1);
            if (iE2 != -1) {
                info.z().putInt(extraDataKey, iE2);
                return;
            }
            return;
        }
        int i11 = 0;
        if (semanticsNode.getUnmergedConfig().d(u5.p.f75213a.i()) && arguments != null && kotlin.jvm.internal.s.e(extraDataKey, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i12 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i13 = arguments.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i13 > 0 && i12 >= 0) {
                if (i12 < (strO != null ? strO.length() : Integer.MAX_VALUE)) {
                    TextLayoutResult textLayoutResultC = v2.c(semanticsNode.getUnmergedConfig());
                    if (textLayoutResultC == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i14 = 0; i14 < i13; i14++) {
                        int i15 = i12 + i14;
                        if (i15 >= textLayoutResultC.getLayoutInput().getText().length()) {
                            arrayList.add(null);
                        } else {
                            arrayList.add(I0(semanticsNode, textLayoutResultC.d(i15)));
                        }
                    }
                    info.z().putParcelableArray(extraDataKey, (Parcelable[]) arrayList.toArray(new RectF[0]));
                    return;
                }
            }
            Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
            return;
        }
        u5.q unmergedConfig = semanticsNode.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        if (unmergedConfig.d(d0Var.J()) && arguments != null && kotlin.jvm.internal.s.e(extraDataKey, "androidx.compose.ui.semantics.testTag")) {
            String str = (String) u5.r.a(semanticsNode.getUnmergedConfig(), d0Var.J());
            if (str != null) {
                info.z().putCharSequence(extraDataKey, str);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(extraDataKey, "androidx.compose.ui.semantics.id")) {
            info.z().putInt(extraDataKey, semanticsNode.getId());
            return;
        }
        if (kotlin.jvm.internal.s.e(extraDataKey, "androidx.compose.ui.semantics.shapeType")) {
            e4 e4Var = (e4) u5.r.a(semanticsNode.getUnmergedConfig(), d0Var.H());
            if (e4Var != null) {
                u4.g gVarQ = Q(semanticsNode, H(info), e4Var);
                v4.m3 m3VarB = B(e4Var, gVarQ.j(), semanticsNode.r().getLayoutDirection());
                if (m3VarB instanceof m3.b) {
                    info.z().putInt("androidx.compose.ui.semantics.shapeType", 0);
                    info.z().putParcelable("androidx.compose.ui.semantics.shapeRect", C0(m3VarB, gVarQ.getLeft(), gVarQ.getTop()));
                    return;
                } else if (m3VarB instanceof m3.c) {
                    info.z().putInt("androidx.compose.ui.semantics.shapeType", 1);
                    info.z().putParcelable("androidx.compose.ui.semantics.shapeRect", C0(m3VarB, gVarQ.getLeft(), gVarQ.getTop()));
                    info.z().putFloatArray("androidx.compose.ui.semantics.shapeCorners", G0(m3VarB));
                    return;
                } else {
                    if (!(m3VarB instanceof m3.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    info.z().putInt("androidx.compose.ui.semantics.shapeType", 2);
                    info.z().putParcelable("androidx.compose.ui.semantics.shapeRegion", H0(m3VarB, gVarQ.getLeft(), gVarQ.getTop()));
                    return;
                }
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(extraDataKey, "androidx.compose.ui.semantics.shapeRect")) {
            e4 e4Var2 = (e4) u5.r.a(semanticsNode.getUnmergedConfig(), d0Var.H());
            if (e4Var2 != null) {
                u4.g gVarQ2 = Q(semanticsNode, H(info), e4Var2);
                Rect rectC0 = C0(B(e4Var2, gVarQ2.j(), semanticsNode.r().getLayoutDirection()), gVarQ2.getLeft(), gVarQ2.getTop());
                if (rectC0 != null) {
                    info.z().putParcelable("androidx.compose.ui.semantics.shapeRect", rectC0);
                    return;
                }
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.s.e(extraDataKey, "androidx.compose.ui.semantics.shapeCorners")) {
            e4 e4Var3 = (e4) u5.r.a(semanticsNode.getUnmergedConfig(), d0Var.H());
            if (e4Var3 == null || (fArrG0 = G0(B(e4Var3, Q(semanticsNode, H(info), e4Var3).j(), semanticsNode.r().getLayoutDirection()))) == null) {
                return;
            }
            info.z().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrG0);
            return;
        }
        if (kotlin.jvm.internal.s.e(extraDataKey, "androidx.compose.ui.semantics.shapeRegion")) {
            e4 e4Var4 = (e4) u5.r.a(semanticsNode.getUnmergedConfig(), d0Var.H());
            if (e4Var4 != null) {
                u4.g gVarQ3 = Q(semanticsNode, H(info), e4Var4);
                Region regionH0 = H0(B(e4Var4, gVarQ3.j(), semanticsNode.r().getLayoutDirection()), gVarQ3.getLeft(), gVarQ3.getTop());
                if (regionH0 != null) {
                    info.z().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionH0);
                    return;
                }
                return;
            }
            return;
        }
        f2.h1<u5.h0<?>> h1VarJ = semanticsNode.getUnmergedConfig().j();
        if (h1VarJ == null) {
            return;
        }
        Object[] objArr = h1VarJ.elements;
        long[] jArr = h1VarJ.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i16 = 0;
        while (true) {
            long j11 = jArr[i16];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i17 = 8 - ((~(i16 - length)) >>> 31);
                for (int i18 = i11; i18 < i17; i18++) {
                    if ((255 & j11) < 128) {
                        u5.h0 h0Var = (u5.h0) objArr[(i16 << 3) + i18];
                        String accessibilityExtraKey = h0Var.getAccessibilityExtraKey();
                        if (kotlin.jvm.internal.s.e(accessibilityExtraKey, extraDataKey)) {
                            Object objA = u5.r.a(semanticsNode.getUnmergedConfig(), h0Var);
                            if (objA instanceof Serializable) {
                                info.z().putSerializable(accessibilityExtraKey, (Serializable) objA);
                            } else {
                                if (!(objA instanceof Parcelable)) {
                                    throw new IllegalStateException("Accessibility extra values must be either Serializable or Parcelable.");
                                }
                                info.z().putParcelable(accessibilityExtraKey, (Parcelable) objA);
                            }
                        } else {
                            continue;
                        }
                    }
                    j11 >>= 8;
                }
                if (i17 != 8) {
                    return;
                }
            }
            if (i16 == length) {
                return;
            }
            i16++;
            i11 = 0;
        }
    }

    private final void s0(int semanticsNodeId, int contentChangeType, String title) {
        AccessibilityEvent accessibilityEventZ = z(n0(semanticsNodeId), 32);
        accessibilityEventZ.setContentChangeTypes(contentChangeType);
        if (title != null) {
            accessibilityEventZ.getText().add(title);
        }
        p0(accessibilityEventZ);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Rect t(u5.z node) {
        l6.q adjustedBounds = node.getAdjustedBounds();
        return E0(adjustedBounds.getLeft(), adjustedBounds.getTop(), adjustedBounds.getRight(), adjustedBounds.getBottom());
    }

    private final void t0(int semanticsNodeId) {
        e eVar = this.pendingTextTraversedEvent;
        if (eVar != null) {
            if (semanticsNodeId != eVar.getNode().getId()) {
                return;
            }
            if (SystemClock.uptimeMillis() - eVar.getTraverseTime() <= 1000) {
                AccessibilityEvent accessibilityEventZ = z(n0(eVar.getNode().getId()), WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT);
                accessibilityEventZ.setFromIndex(eVar.getFromIndex());
                accessibilityEventZ.setToIndex(eVar.getToIndex());
                accessibilityEventZ.setAction(eVar.getAction());
                accessibilityEventZ.setMovementGranularity(eVar.getGranularity());
                accessibilityEventZ.getText().add(O(eVar.getNode()));
                p0(accessibilityEventZ);
            }
        }
        this.pendingTextTraversedEvent = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0525  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void u0(f2.q<u5.z> r53) {
        /*
            Method dump skipped, instruction units count: 1727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.u0(f2.q):void");
    }

    private final void v0(n5.j0 layoutNode, f2.k0 subtreeChangedSemanticsNodesIds) {
        u5.q qVarI;
        n5.j0 j0VarP;
        if (layoutNode.d() && !this.view.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(layoutNode)) {
            if (!layoutNode.getNodes().p(n5.h1.a(8))) {
                layoutNode = v.p(layoutNode, m.f4934b);
            }
            if (layoutNode == null || (qVarI = layoutNode.i()) == null) {
                return;
            }
            if (!qVarI.getIsMergingSemanticsOfDescendants() && (j0VarP = v.p(layoutNode, l.f4933b)) != null) {
                layoutNode = j0VarP;
            }
            int semanticsId = layoutNode.getSemanticsId();
            if (subtreeChangedSemanticsNodesIds.g(semanticsId)) {
                r0(this, n0(semanticsId), 2048, 1, null, 8, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean w(f2.q<u5.z> r21, boolean r22, int r23, long r24) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.w(f2.q, boolean, int, long):boolean");
    }

    private final void w0(n5.j0 layoutNode) {
        if (layoutNode.d() && !this.view.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(layoutNode)) {
            int semanticsId = layoutNode.getSemanticsId();
            ScrollAxisRange scrollAxisRangeB = this.pendingHorizontalScrollEvents.b(semanticsId);
            ScrollAxisRange scrollAxisRangeB2 = this.pendingVerticalScrollEvents.b(semanticsId);
            if (scrollAxisRangeB == null && scrollAxisRangeB2 == null) {
                return;
            }
            AccessibilityEvent accessibilityEventZ = z(semanticsId, 4096);
            if (scrollAxisRangeB != null) {
                accessibilityEventZ.setScrollX((int) scrollAxisRangeB.c().invoke().floatValue());
                accessibilityEventZ.setMaxScrollX((int) scrollAxisRangeB.a().invoke().floatValue());
            }
            if (scrollAxisRangeB2 != null) {
                accessibilityEventZ.setScrollY((int) scrollAxisRangeB2.c().invoke().floatValue());
                accessibilityEventZ.setMaxScrollY((int) scrollAxisRangeB2.a().invoke().floatValue());
            }
            p0(accessibilityEventZ);
        }
    }

    private final void x() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (W()) {
                o0(this.view.getSemanticsOwner().d(), this.previousSemanticsRoot);
            }
            l30.j0 j0Var = l30.j0.f45804a;
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                u0(I());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    N0();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private final boolean x0(u5.x node, int start, int end, boolean traversalMode) {
        String strO;
        u5.q unmergedConfig = node.getUnmergedConfig();
        u5.p pVar = u5.p.f75213a;
        if (unmergedConfig.d(pVar.z()) && v.n(node)) {
            z30.q qVar = (z30.q) ((AccessibilityAction) node.getUnmergedConfig().h(pVar.z())).a();
            if (qVar != null) {
                return ((Boolean) qVar.invoke(Integer.valueOf(start), Integer.valueOf(end), Boolean.valueOf(traversalMode))).booleanValue();
            }
            return false;
        }
        if ((start == end && end == this.accessibilityCursorPosition) || (strO = O(node)) == null) {
            return false;
        }
        if (start < 0 || start != end || end > strO.length()) {
            start = -1;
        }
        this.accessibilityCursorPosition = start;
        boolean z11 = strO.length() > 0;
        p0(C(n0(node.getId()), z11 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z11 ? Integer.valueOf(this.accessibilityCursorPosition) : null, z11 ? Integer.valueOf(strO.length()) : null, strO));
        t0(node.getId());
        return true;
    }

    private final boolean y(int virtualViewId) {
        if (!U(virtualViewId)) {
            return false;
        }
        this.accessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
        this.currentlyAccessibilityFocusedANI = null;
        this.view.invalidate();
        r0(this, virtualViewId, WXMediaMessage.THUMB_LENGTH_LIMIT, null, null, 12, null);
        return true;
    }

    private final void y0(u5.x node, AccessibilityNodeInfoCompat info) {
        u5.q unmergedConfig = node.getUnmergedConfig();
        u5.d0 d0Var = u5.d0.f75112a;
        if (unmergedConfig.d(d0Var.h())) {
            info.y0(true);
            info.D0((CharSequence) u5.r.a(node.getUnmergedConfig(), d0Var.h()));
        }
    }

    private final AccessibilityEvent z(int virtualViewId, int eventType) {
        u5.z zVarB;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(eventType);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.view.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.view, virtualViewId);
        if (W() && (zVarB = I().b(virtualViewId)) != null) {
            u5.q unmergedConfig = zVarB.getSemanticsNode().getUnmergedConfig();
            u5.d0 d0Var = u5.d0.f75112a;
            accessibilityEventObtain.setPassword(unmergedConfig.d(d0Var.C()));
            o7.b.b(accessibilityEventObtain, kotlin.jvm.internal.s.e(u5.r.a(zVarB.getSemanticsNode().getUnmergedConfig(), d0Var.v()), Boolean.TRUE));
        }
        return accessibilityEventObtain;
    }

    public final boolean D(MotionEvent event) {
        if (!Y()) {
            return false;
        }
        int action = event.getAction();
        if (action == 7 || action == 9) {
            int iT = T(event.getX(), event.getY());
            boolean zDispatchGenericMotionEvent = this.view.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(event);
            M0(iT);
            if (iT == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.hoveredVirtualViewId == Integer.MIN_VALUE) {
            return this.view.getAndroidViewsHandler$ui().dispatchGenericMotionEvent(event);
        }
        M0(Integer.MIN_VALUE);
        return true;
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final String getExtraDataTestTraversalAfterVal() {
        return this.ExtraDataTestTraversalAfterVal;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final String getExtraDataTestTraversalBeforeVal() {
        return this.ExtraDataTestTraversalBeforeVal;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public final f2.h0 getIdToAfterMap() {
        return this.idToAfterMap;
    }

    /* JADX INFO: renamed from: N, reason: from getter */
    public final f2.h0 getIdToBeforeMap() {
        return this.idToBeforeMap;
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public final r getView() {
        return this.view;
    }

    public final int T(float x11, float y11) {
        int iN0;
        n5.q1.D(this.view, false, 1, null);
        n5.w wVar = new n5.w();
        n5.j0.O0(this.view.getRoot(), u4.e.e((((long) Float.floatToRawIntBits(y11)) & 4294967295L) | (Float.floatToRawIntBits(x11) << 32)), wVar, 0, false, 12, null);
        int iP = kotlin.collections.u.p(wVar);
        while (true) {
            iN0 = Integer.MIN_VALUE;
            if (-1 >= iP) {
                break;
            }
            n5.j0 j0VarQ = n5.k.q(wVar.get(iP));
            if (this.view.getAndroidViewsHandler$ui().getLayoutNodeToHolder().get(j0VarQ) != null) {
                return Integer.MIN_VALUE;
            }
            if (j0VarQ.getNodes().p(n5.h1.a(8))) {
                iN0 = n0(j0VarQ.getSemanticsId());
                u5.x xVarA = u5.y.a(j0VarQ, false);
                if (u5.c0.d(xVarA) && !u5.a0.a(xVarA)) {
                    break;
                }
            }
            iP--;
        }
        return iN0;
    }

    public final boolean W() {
        if (this.accessibilityForceEnabledForTesting) {
            return true;
        }
        return this.accessibilityManager.isEnabled() && !J().isEmpty();
    }

    public final void a0(n5.j0 layoutNode) {
        this.currentSemanticsNodesInvalidated = true;
        if (W()) {
            Z(layoutNode);
        }
    }

    public final void b0() {
        this.currentSemanticsNodesInvalidated = true;
        if (!W() || this.checkingForSemanticsChanges) {
            return;
        }
        this.checkingForSemanticsChanges = true;
        this.handler.post(this.semanticsChangeChecker);
    }

    @Override // androidx.core.view.a
    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View host) {
        return this.nodeProvider;
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean enabled) {
        k0();
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public void onTouchExplorationStateChanged(boolean enabled) {
        k0();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        if (this.accessibilityManager.isEnabled()) {
            k0();
        }
        this.accessibilityManager.addAccessibilityStateChangeListener(this);
        this.accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        this.handler.removeCallbacks(this.semanticsChangeChecker);
        this.accessibilityManager.removeAccessibilityStateChangeListener(this);
        this.accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c2, code lost:
    
        if (f70.y0.b(r7, r0) == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0031, B:24:0x005c, B:28:0x006c, B:30:0x0074, B:32:0x007d, B:34:0x0086, B:35:0x0097, B:37:0x009e, B:38:0x00a7, B:20:0x0049, B:23:0x0050), top: B:45:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00c2 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object u(kotlin.coroutines.Continuation<? super l30.j0> r11) {
        /*
            Method dump skipped, instruction units count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.u.u(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean v(boolean vertical, int direction, long position) {
        if (kotlin.jvm.internal.s.e(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return w(I(), vertical, direction, position);
        }
        return false;
    }

    public final void z0(long j11) {
        this.SendRecurringAccessibilityEventsIntervalMillis = j11;
    }
}
