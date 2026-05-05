package n5;

import android.view.View;
import androidx.compose.ui.platform.h3;
import com.adyen.threeds2.R;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import java.util.Comparator;
import java.util.List;
import kotlin.AbstractC2444s1;
import kotlin.C2423n0;
import kotlin.InterfaceC2371a0;
import kotlin.InterfaceC2399h0;
import kotlin.InterfaceC2451u0;
import kotlin.InterfaceC2454v;
import kotlin.InterfaceC2455v0;
import kotlin.InterfaceC2457w;
import kotlin.InterfaceC2458w0;
import kotlin.InterfaceC2461x0;
import kotlin.InterfaceC2462x1;
import kotlin.InterfaceC3880n;
import kotlin.InterfaceC3888o0;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import l6.o;
import n5.q1;
import o4.m;

/* JADX INFO: compiled from: LayoutNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000ò\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u0000 \u0090\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b:\u0007¡\u0001\u0097\u0001R\u008a\u0001B\u001b\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001e\u001a\u00020\u00142\b\b\u0002\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000fH\u0002¢\u0006\u0004\b#\u0010\u0011J\u0017\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u000fH\u0002¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010)\u001a\u00020\u000fH\u0002¢\u0006\u0004\b)\u0010\u0011J\u000f\u0010*\u001a\u00020\u000fH\u0000¢\u0006\u0004\b*\u0010\u0011J\u0017\u0010-\u001a\n\u0018\u00010+j\u0004\u0018\u0001`,H\u0017¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u000fH\u0000¢\u0006\u0004\b2\u0010\u0011J\u001f\u00104\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000bH\u0000¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0000¢\u0006\u0004\b6\u0010\u0011J'\u00109\u001a\u00020\u000f2\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u000bH\u0000¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u000fH\u0000¢\u0006\u0004\b=\u0010\u0011J\u000f\u0010>\u001a\u00020\u000fH\u0000¢\u0006\u0004\b>\u0010\u0011J\u0017\u0010A\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020?H\u0000¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000fH\u0000¢\u0006\u0004\bC\u0010\u0011J\u000f\u0010D\u001a\u00020\u0014H\u0016¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000b¢\u0006\u0004\bJ\u0010HJ\u0015\u0010K\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b¢\u0006\u0004\bK\u0010HJ\u0015\u0010L\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000b¢\u0006\u0004\bL\u0010HJ\u0015\u0010M\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b¢\u0006\u0004\bM\u0010HJ\u0015\u0010N\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000b¢\u0006\u0004\bN\u0010HJ\u0015\u0010O\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u000b¢\u0006\u0004\bO\u0010HJ\u0015\u0010P\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u000b¢\u0006\u0004\bP\u0010HJ\u0015\u0010T\u001a\u00020S2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u000fH\u0000¢\u0006\u0004\bV\u0010\u0011J\u000f\u0010W\u001a\u00020\u000fH\u0000¢\u0006\u0004\bW\u0010\u0011J\u001f\u0010X\u001a\u00020\u000f2\u0006\u0010A\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000bH\u0000¢\u0006\u0004\bX\u00105J\u000f\u0010Y\u001a\u00020\u000fH\u0000¢\u0006\u0004\bY\u0010\u0011J\u000f\u0010Z\u001a\u00020\u000fH\u0000¢\u0006\u0004\bZ\u0010\u0011J!\u0010_\u001a\u00020\u000f2\u0006\u0010\\\u001a\u00020[2\b\u0010^\u001a\u0004\u0018\u00010]H\u0000¢\u0006\u0004\b_\u0010`J3\u0010h\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020a2\u0006\u0010d\u001a\u00020c2\b\b\u0002\u0010f\u001a\u00020e2\b\b\u0002\u0010g\u001a\u00020\tH\u0000¢\u0006\u0004\bh\u0010iJ3\u0010k\u001a\u00020\u000f2\u0006\u0010b\u001a\u00020a2\u0006\u0010j\u001a\u00020c2\b\b\u0002\u0010f\u001a\u00020e2\b\b\u0002\u0010g\u001a\u00020\tH\u0000¢\u0006\u0004\bk\u0010iJ\u0017\u0010m\u001a\u00020\u000f2\u0006\u0010l\u001a\u00020\u0000H\u0000¢\u0006\u0004\bm\u0010\u0019J-\u0010q\u001a\u00020\u000f2\b\b\u0002\u0010n\u001a\u00020\t2\b\b\u0002\u0010o\u001a\u00020\t2\b\b\u0002\u0010p\u001a\u00020\tH\u0000¢\u0006\u0004\bq\u0010rJ-\u0010s\u001a\u00020\u000f2\b\b\u0002\u0010n\u001a\u00020\t2\b\b\u0002\u0010o\u001a\u00020\t2\b\b\u0002\u0010p\u001a\u00020\tH\u0000¢\u0006\u0004\bs\u0010rJ\u000f\u0010t\u001a\u00020\u000fH\u0000¢\u0006\u0004\bt\u0010\u0011J\u000f\u0010u\u001a\u00020\u000fH\u0000¢\u0006\u0004\bu\u0010\u0011J\u000f\u0010v\u001a\u00020\u000fH\u0000¢\u0006\u0004\bv\u0010\u0011J\u0019\u0010w\u001a\u00020\u000f2\b\b\u0002\u0010n\u001a\u00020\tH\u0000¢\u0006\u0004\bw\u0010xJ\u0019\u0010y\u001a\u00020\u000f2\b\b\u0002\u0010n\u001a\u00020\tH\u0000¢\u0006\u0004\by\u0010xJ\u000f\u0010z\u001a\u00020\u000fH\u0000¢\u0006\u0004\bz\u0010\u0011J\u000f\u0010{\u001a\u00020\u000fH\u0000¢\u0006\u0004\b{\u0010\u0011J\u001b\u0010~\u001a\u00020\t2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010|H\u0000¢\u0006\u0004\b~\u0010\u007fJ\u001d\u0010\u0080\u0001\u001a\u00020\t2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010|H\u0000¢\u0006\u0005\b\u0080\u0001\u0010\u007fJ\u0011\u0010\u0081\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0081\u0001\u0010\u0011J\u0011\u0010\u0082\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0082\u0001\u0010\u0011J\u0011\u0010\u0083\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0083\u0001\u0010\u0011J\u0011\u0010\u0084\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0084\u0001\u0010\u0011J\u0011\u0010\u0085\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0085\u0001\u0010\u0011J\u0011\u0010\u0086\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0086\u0001\u0010\u0011J\u0011\u0010\u0087\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0087\u0001\u0010\u0011J\u0011\u0010\u0088\u0001\u001a\u00020\u000fH\u0000¢\u0006\u0005\b\u0088\u0001\u0010\u0011J\u0011\u0010\u0089\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u0089\u0001\u0010\u0011J\u0011\u0010\u008a\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u008a\u0001\u0010\u0011J\u0011\u0010\u008b\u0001\u001a\u00020\u000fH\u0016¢\u0006\u0005\b\u008b\u0001\u0010\u0011R\u0016\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R'\u0010\f\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b\u008d\u0001\u0010z\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R'\u0010\u0095\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0092\u0001\u0010\u008c\u0001\u001a\u0005\b\u0093\u0001\u0010<\"\u0005\b\u0094\u0001\u0010xR)\u0010\u009c\u0001\u001a\u00030\u0096\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u0097\u0001\u0010_\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R(\u0010 \u0001\u001a\u00030\u009d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bR\u0010_\u001a\u0006\b\u009e\u0001\u0010\u0099\u0001\"\u0006\b\u009f\u0001\u0010\u009b\u0001R)\u0010¤\u0001\u001a\u00030\u0096\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b¡\u0001\u0010_\u001a\u0006\b¢\u0001\u0010\u0099\u0001\"\u0006\b£\u0001\u0010\u009b\u0001R'\u0010§\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u008a\u0001\u0010\u008c\u0001\u001a\u0005\b¥\u0001\u0010<\"\u0005\b¦\u0001\u0010xR'\u0010ª\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u0085\u0001\u0010\u008c\u0001\u001a\u0005\b¨\u0001\u0010<\"\u0005\b©\u0001\u0010xR(\u0010\u00ad\u0001\u001a\u00020\u000b8\u0016@\u0016X\u0096\u000e¢\u0006\u0017\n\u0005\b«\u0001\u0010z\u001a\u0006\b¬\u0001\u0010\u008f\u0001\"\u0006\b¡\u0001\u0010\u0091\u0001R'\u0010±\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b®\u0001\u0010\u008c\u0001\u001a\u0005\b¯\u0001\u0010<\"\u0005\b°\u0001\u0010xR5\u0010¸\u0001\u001a\u0004\u0018\u00010\u00002\t\u0010²\u0001\u001a\u0004\u0018\u00010\u00008\u0000@BX\u0080\u000e¢\u0006\u0017\n\u0006\b³\u0001\u0010´\u0001\u001a\u0006\bµ\u0001\u0010¶\u0001\"\u0005\b·\u0001\u0010\u0019R\u0018\u0010¹\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010zR\u001e\u0010¼\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000º\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010»\u0001R\"\u0010À\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0000\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0019\u0010Â\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÁ\u0001\u0010\u008c\u0001R\u001b\u0010Ä\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010´\u0001R,\u0010@\u001a\u0004\u0018\u00010?2\t\u0010Å\u0001\u001a\u0004\u0018\u00010?8\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b;\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001R3\u0010Ñ\u0001\u001a\f\u0018\u00010É\u0001j\u0005\u0018\u0001`Ê\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bË\u0001\u0010Ì\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001\"\u0006\bÏ\u0001\u0010Ð\u0001R&\u0010\u001d\u001a\u00020\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0004\bA\u0010z\u001a\u0006\bÒ\u0001\u0010\u008f\u0001\"\u0006\bÓ\u0001\u0010\u0091\u0001R\u0018\u0010Ô\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001b\u0010\u008c\u0001R&\u0010×\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b)\u0010\u008c\u0001\u001a\u0005\bÕ\u0001\u0010<\"\u0005\bÖ\u0001\u0010xR\u001a\u0010Ù\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001e\u0010Ø\u0001R\u0019\u0010Û\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÚ\u0001\u0010\u008c\u0001R\u001e\u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020\u00000½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÜ\u0001\u0010¿\u0001R\u0019\u0010Þ\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001R4\u0010å\u0001\u001a\u00030ß\u00012\b\u0010Å\u0001\u001a\u00030ß\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bà\u0001\u0010á\u0001\u001a\u0006\bâ\u0001\u0010ã\u0001\"\u0006\b¾\u0001\u0010ä\u0001R\u001a\u0010ç\u0001\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bC\u0010æ\u0001R4\u0010í\u0001\u001a\u00030è\u00012\b\u0010Å\u0001\u001a\u00030è\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\b¨\u0001\u0010é\u0001\u001a\u0006\bê\u0001\u0010ë\u0001\"\u0006\b\u008d\u0001\u0010ì\u0001R4\u0010ô\u0001\u001a\u00030î\u00012\b\u0010Å\u0001\u001a\u00030î\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bï\u0001\u0010ð\u0001\u001a\u0006\bñ\u0001\u0010ò\u0001\"\u0006\b\u0092\u0001\u0010ó\u0001R4\u0010û\u0001\u001a\u00030õ\u00012\b\u0010Å\u0001\u001a\u00030õ\u00018\u0016@VX\u0096\u000e¢\u0006\u0018\n\u0006\bö\u0001\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\b³\u0001\u0010ú\u0001R3\u0010\u0082\u0002\u001a\u00030ü\u00012\b\u0010Å\u0001\u001a\u00030ü\u00018\u0016@VX\u0096\u000e¢\u0006\u0017\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002\"\u0005\bR\u0010\u0081\u0002R*\u0010\u008a\u0002\u001a\u00030\u0083\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0084\u0002\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002\"\u0006\b\u0088\u0002\u0010\u0089\u0002R\u001a\u0010\u008b\u0002\u001a\u00030\u0083\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0085\u0002R.\u0010\u008f\u0002\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u001d\n\u0006\b\u008c\u0001\u0010\u008c\u0001\u0012\u0005\b\u008e\u0002\u0010\u0011\u001a\u0005\b\u008c\u0002\u0010<\"\u0005\b\u008d\u0002\u0010xR \u0010\u0094\u0002\u001a\u00030\u0090\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u001f\u0010\u0099\u0002\u001a\u00030\u0095\u00028\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bv\u0010\u0096\u0002\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R,\u0010 \u0002\u001a\u0005\u0018\u00010\u009a\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u009b\u0002\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002\"\u0006\b\u009e\u0002\u0010\u009f\u0002R\u001c\u0010¤\u0002\u001a\u0005\u0018\u00010¡\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R'\u0010§\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b\u009a\u0001\u0010\u008c\u0001\u001a\u0005\b¥\u0002\u0010<\"\u0005\b¦\u0002\u0010xR\u0019\u0010©\u0002\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010¨\u0002R\u001b\u0010ª\u0002\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b·\u0001\u0010¨\u0002R8\u0010²\u0002\u001a\u0011\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u000f\u0018\u00010«\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b¬\u0002\u0010\u00ad\u0002\u001a\u0006\b®\u0002\u0010¯\u0002\"\u0006\b°\u0002\u0010±\u0002R8\u0010µ\u0002\u001a\u0011\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020\u000f\u0018\u00010«\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b°\u0002\u0010\u00ad\u0002\u001a\u0006\b³\u0002\u0010¯\u0002\"\u0006\b´\u0002\u0010±\u0002R'\u0010·\u0002\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0006\b´\u0002\u0010\u008c\u0001\u001a\u0005\b¶\u0002\u0010<\"\u0005\b¬\u0002\u0010xR1\u0010º\u0002\u001a\u00020\u000b2\u0007\u0010Å\u0001\u001a\u00020\u000b8\u0006@FX\u0086\u000e¢\u0006\u0017\n\u0005\b£\u0001\u0010z\u001a\u0006\b¸\u0002\u0010\u008f\u0001\"\u0006\b¹\u0002\u0010\u0091\u0001R)\u0010¼\u0002\u001a\u00020\t2\u0007\u0010Å\u0001\u001a\u00020\t8\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0006\b¦\u0001\u0010\u008c\u0001\u001a\u0005\b»\u0002\u0010<R\u001a\u0010À\u0002\u001a\u0005\u0018\u00010½\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\b¾\u0002\u0010¿\u0002R\u0018\u0010Ä\u0002\u001a\u00030Á\u00028BX\u0082\u0004¢\u0006\b\u001a\u0006\bÂ\u0002\u0010Ã\u0002R\u0016\u0010Ç\u0002\u001a\u0004\u0018\u00010\t8F¢\u0006\b\u001a\u0006\bÅ\u0002\u0010Æ\u0002R\u001e\u0010Ë\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000È\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÉ\u0002\u0010Ê\u0002R\u001f\u0010Í\u0002\u001a\n\u0012\u0005\u0012\u00030Ì\u00020È\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bý\u0001\u0010Ê\u0002R\u001f\u0010Ï\u0002\u001a\n\u0012\u0005\u0012\u00030Ì\u00020È\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÎ\u0002\u0010Ê\u0002R\u001e\u0010Ò\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000½\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\bÐ\u0002\u0010Ñ\u0002R\u001e\u0010Ô\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000È\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÓ\u0002\u0010Ê\u0002R\u0019\u0010Ö\u0002\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\bÕ\u0002\u0010¶\u0001R\u0016\u0010×\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0097\u0001\u0010<R\u0018\u0010Û\u0002\u001a\u00030Ø\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÙ\u0002\u0010Ú\u0002R\u001a\u0010ß\u0002\u001a\u0005\u0018\u00010Ü\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÝ\u0002\u0010Þ\u0002R\u0018\u0010ã\u0002\u001a\u00030à\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bá\u0002\u0010â\u0002R\u0018\u0010ä\u0002\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010\u001cR%\u0010ç\u0002\u001a\t\u0012\u0004\u0012\u00020\u00000½\u00018@X\u0081\u0004¢\u0006\u000f\u0012\u0005\bæ\u0002\u0010\u0011\u001a\u0006\bå\u0002\u0010Ñ\u0002R\u0016\u0010é\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bè\u0002\u0010<R\u0016\u0010ê\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0084\u0002\u0010<R\u0016\u0010I\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\b\u001a\u0006\bë\u0002\u0010\u008f\u0001R\u0016\u0010F\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008f\u0001R\u0016\u0010ì\u0002\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bï\u0001\u0010<R\u0018\u0010ð\u0002\u001a\u00030í\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bî\u0002\u0010ï\u0002R\u0016\u0010ñ\u0002\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bà\u0001\u0010<R\u0013\u0010ó\u0002\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\bò\u0002\u0010<R\u0017\u0010õ\u0002\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\b\u001a\u0006\bô\u0002\u0010\u008f\u0001R\u0018\u0010÷\u0002\u001a\u00030\u0083\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bö\u0002\u0010\u0087\u0002R\u0018\u0010ù\u0002\u001a\u00030\u0083\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bø\u0002\u0010\u0087\u0002R\u0018\u0010ü\u0002\u001a\u00030¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bú\u0002\u0010û\u0002R\u0018\u0010þ\u0002\u001a\u00030¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bý\u0002\u0010û\u0002R\u001a\u0010\u0080\u0003\u001a\u0005\u0018\u00010¡\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\bÿ\u0002\u0010û\u0002R\u0016\u0010\u0081\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bö\u0001\u0010<R(\u0010%\u001a\u00020$2\u0007\u0010Å\u0001\u001a\u00020$8V@VX\u0096\u000e¢\u0006\u000f\u001a\u0006\b\u0082\u0003\u0010\u0083\u0003\"\u0005\bÃ\u0001\u0010'R\u0018\u0010\u0086\u0003\u001a\u00030\u0084\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\bÜ\u0001\u0010\u0085\u0003R\u0016\u0010\u0088\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0003\u0010<R\u0016\u0010\u008a\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0003\u0010<R\u0016\u0010\u008c\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0003\u0010<R\u0016\u0010\u008e\u0003\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0003\u0010<R\u0019\u0010\u0090\u0003\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010\u008f\u0003R\u001e\u0010\u0091\u0003\u001a\t\u0012\u0004\u0012\u00020\u00050È\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010Ê\u0002¨\u0006\u0092\u0003"}, d2 = {"Ln5/j0;", "Lz3/n;", "Ll5/x1;", "Ln5/r1;", "Ll5/h0;", "Lu5/s;", "Ln5/g;", "", "Ln5/q1$b;", "", "isVirtual", "", "semanticsId", "<init>", "(ZI)V", "Ll30/j0;", "w1", "()V", "W0", "instance", "", "K", "(Ln5/j0;)Ljava/lang/String;", "child", "r1", "(Ln5/j0;)V", "Lu5/q;", "y", "()Lu5/q;", "depth", "B", "(I)Ljava/lang/String;", "Ln5/a0;", "x0", "()Ln5/a0;", "t1", "Lo4/m;", "modifier", "w", "(Lo4/m;)V", "M1", "A", "i2", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "c0", "()Landroid/view/View;", "index", "P0", "(ILn5/j0;)V", "u1", "count", "A1", "(II)V", "z1", "from", "to", "q1", "(III)V", "q", "()Z", "C1", "V0", "Ln5/q1;", "owner", "x", "(Ln5/q1;)V", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21753n, "toString", "()Ljava/lang/String;", OTUXParamsKeys.OT_UX_HEIGHT, "p1", "(I)I", OTUXParamsKeys.OT_UX_WIDTH, "o1", "k1", "j1", "n1", "l1", "i1", "h1", "", "e", "", "O1", "(Ljava/lang/Throwable;)Ljava/lang/Void;", "Q0", "U0", "v1", "B1", "c1", "Lv4/l1;", "canvas", "Ly4/c;", "graphicsLayer", "J", "(Lv4/l1;Ly4/c;)V", "Lu4/e;", "pointerPosition", "Ln5/w;", "hitTestResult", "Lh5/m0;", "pointerType", "isInLayer", "L0", "(JLn5/w;IZ)V", "hitSemanticsEntities", "N0", "it", "L1", "forceRequest", "scheduleMeasureAndLayout", "invalidateIntrinsics", "J1", "(ZZZ)V", "F1", "S0", "T0", "s1", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21754o, "(Z)V", "D1", "I", "R0", "Ll6/c;", "constraints", "a1", "(Ll6/c;)Z", "x1", "d1", "g1", "e1", "f1", "h", "m", "z", "N1", "l", "g", "a", "Z", "b", "E", "()I", "e2", "(I)V", "c", "Y", "S1", "hasPositionalLayerTransformationsInOffsetFromRoot", "Ll6/o;", "d", "f0", "()J", "W1", "(J)V", "lastOffsetFromParent", "Ll6/s;", "g0", "X1", "lastSize", "f", "z0", "c2", "outerToInnerOffset", "A0", "d2", "outerToInnerOffsetDirty", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21760u, "P1", "addedToRectList", "i", "getCompositeKeyHash", "compositeKeyHash", "j", "Z0", "h2", "isVirtualLookaheadRoot", "newRoot", "k", "Ln5/j0;", "n0", "()Ln5/j0;", "Y1", "lookaheadRoot", "virtualChildrenCount", "Ln5/b1;", "Ln5/b1;", "_foldedChildren", "Lb4/c;", "n", "Lb4/c;", "_unfoldedChildren", "o", "unfoldedVirtualChildrenListDirty", "p", "_foldedParent", "value", "Ln5/q1;", "B0", "()Ln5/q1;", "Landroidx/compose/ui/viewinterop/b;", "Landroidx/compose/ui/viewinterop/InteropViewFactoryHolder;", "r", "Landroidx/compose/ui/viewinterop/b;", "d0", "()Landroidx/compose/ui/viewinterop/b;", "U1", "(Landroidx/compose/ui/viewinterop/b;)V", "interopViewFactoryHolder", "U", "setDepth$ui", "ignoreRemeasureRequests", "isSemanticsInvalidated$ui", "f2", "isSemanticsInvalidated", "Lu5/q;", "_semanticsConfiguration", "C", "isCurrentlyCalculatingSemanticsConfiguration", m20.a.f49006c, "_zSortedChildren", "zSortedChildrenInvalidated", "Ll5/v0;", "F", "Ll5/v0;", "r0", "()Ll5/v0;", "(Ll5/v0;)V", "measurePolicy", "Ln5/a0;", "intrinsicsPolicy", "Ll6/e;", "Ll6/e;", "T", "()Ll6/e;", "(Ll6/e;)V", "density", "Ll6/u;", "M", "Ll6/u;", "getLayoutDirection", "()Ll6/u;", "(Ll6/u;)V", "layoutDirection", "Landroidx/compose/ui/platform/h3;", "N", "Landroidx/compose/ui/platform/h3;", "G0", "()Landroidx/compose/ui/platform/h3;", "(Landroidx/compose/ui/platform/h3;)V", "viewConfiguration", "Lz3/o0;", "Q", "Lz3/o0;", m20.a.f49005b, "()Lz3/o0;", "(Lz3/o0;)V", "compositionLocalMap", "Ln5/j0$g;", "X", "Ln5/j0$g;", "e0", "()Ln5/j0$g;", "V1", "(Ln5/j0$g;)V", "intrinsicsUsageByParent", "previousIntrinsicsUsageByParent", "O", "Q1", "getCanMultiMeasure$ui$annotations", "canMultiMeasure", "Ln5/d1;", "Ln5/d1;", "w0", "()Ln5/d1;", "nodes", "Ln5/o0;", "Ln5/o0;", "h0", "()Ln5/o0;", "layoutDelegate", "Ll5/n0;", "Ll5/n0;", "E0", "()Ll5/n0;", "g2", "(Ll5/n0;)V", "subcompositionsState", "Ln5/f1;", "y1", "Ln5/f1;", "_innerLayerCoordinator", "getInnerLayerCoordinatorIsDirty$ui", "T1", "innerLayerCoordinatorIsDirty", "Lo4/m;", "_modifier", "pendingModifier", "Lkotlin/Function1;", "Z1", "Lz30/l;", "getOnAttach$ui", "()Lz30/l;", "a2", "(Lz30/l;)V", "onAttach", "getOnDetach$ui", "b2", "onDetach", "v0", "needsOnGloballyPositionedDispatch", "W", "R1", "globallyPositionedObservers", "G", "isDeactivated", "Ln4/h;", "F0", "()Ln4/h;", "traceContext", "", "I0", "()F", "zIndex", "Y0", "()Ljava/lang/Boolean;", "isPlacedInLookahead", "", "V", "()Ljava/util/List;", "foldedChildren", "Ll5/u0;", "childMeasurables", com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i.f21752m, "childLookaheadMeasurables", "K0", "()Lb4/c;", "_children", "R", "children", "C0", "parent", "isAttached", "Ln5/j0$e;", "j0", "()Ln5/j0$e;", "layoutState", "Ln5/u0;", "m0", "()Ln5/u0;", "lookaheadPassDelegate", "Ln5/w0;", "p0", "()Ln5/w0;", "measurePassDelegate", "semanticsConfiguration", "J0", "getZSortedChildren$annotations", "zSortedChildren", "m1", "isValidOwnerScope", "hasFixedInnerContentConstraints", "H0", "alignmentLinesRequired", "Ln5/l0;", "o0", "()Ln5/l0;", "mDrawScope", "isPlaced", "X0", "isPlacedByParent", "D0", "placeOrder", "s0", "measuredByParent", "t0", "measuredByParentInLookahead", "a0", "()Ln5/f1;", "innerCoordinator", "y0", "outerCoordinator", "b0", "innerLayerCoordinator", "applyingModifierOnAttach", "u0", "()Lo4/m;", "Ll5/a0;", "()Ll5/a0;", "coordinates", "q0", "measurePending", "i0", "layoutPending", "l0", "lookaheadMeasurePending", "k0", "lookaheadLayoutPending", "()Lu5/s;", "parentInfo", "childrenInfo", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class j0 implements InterfaceC3880n, InterfaceC2462x1, r1, InterfaceC2399h0, u5.s, n5.g, q1.b {

    /* JADX INFO: renamed from: e2, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static final int f51233f2 = 8;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    private static final f f51234g2 = new c();

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    private static final z30.a<j0> f51235h2 = a.f51266b;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private static final h3 f51236i2 = new b();

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    private static final Comparator<j0> f51237j2 = new Comparator() { // from class: n5.i0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return j0.s((j0) obj, (j0) obj2);
        }
    };

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private boolean isSemanticsInvalidated;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private u5.q _semanticsConfiguration;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private boolean isCurrentlyCalculatingSemanticsConfiguration;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final b4.c<j0> _zSortedChildren;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean zSortedChildrenInvalidated;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private InterfaceC2455v0 measurePolicy;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private a0 intrinsicsPolicy;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private l6.e density;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private l6.u layoutDirection;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private h3 viewConfiguration;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private InterfaceC3888o0 compositionLocalMap;

    /* JADX INFO: renamed from: W1, reason: from kotlin metadata */
    private boolean innerLayerCoordinatorIsDirty;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    private g intrinsicsUsageByParent;

    /* JADX INFO: renamed from: X1, reason: from kotlin metadata */
    private o4.m _modifier;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    private g previousIntrinsicsUsageByParent;

    /* JADX INFO: renamed from: Y1, reason: from kotlin metadata */
    private o4.m pendingModifier;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private boolean canMultiMeasure;

    /* JADX INFO: renamed from: Z1, reason: from kotlin metadata */
    private z30.l<? super q1, l30.j0> onAttach;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final boolean isVirtual;

    /* JADX INFO: renamed from: a2, reason: collision with root package name and from kotlin metadata */
    private z30.l<? super q1, l30.j0> onDetach;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private int semanticsId;

    /* JADX INFO: renamed from: b2, reason: collision with root package name and from kotlin metadata */
    private boolean needsOnGloballyPositionedDispatch;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean hasPositionalLayerTransformationsInOffsetFromRoot;

    /* JADX INFO: renamed from: c2, reason: collision with root package name and from kotlin metadata */
    private int globallyPositionedObservers;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long lastOffsetFromParent;

    /* JADX INFO: renamed from: d1, reason: collision with root package name and from kotlin metadata */
    private final d1 nodes;

    /* JADX INFO: renamed from: d2, reason: collision with root package name and from kotlin metadata */
    private boolean isDeactivated;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long lastSize;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private long outerToInnerOffset;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean outerToInnerOffsetDirty;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean addedToRectList;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private int compositeKeyHash;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isVirtualLookaheadRoot;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private j0 lookaheadRoot;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private int virtualChildrenCount;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final b1<j0> _foldedChildren;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private b4.c<j0> _unfoldedChildren;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private boolean unfoldedVirtualChildrenListDirty;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private j0 _foldedParent;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private q1 owner;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private androidx.compose.ui.viewinterop.b interopViewFactoryHolder;

    /* JADX INFO: renamed from: s1, reason: collision with root package name and from kotlin metadata */
    private final o0 layoutDelegate;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private int depth;

    /* JADX INFO: renamed from: x1, reason: collision with root package name and from kotlin metadata */
    private C2423n0 subcompositionsState;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean ignoreRemeasureRequests;

    /* JADX INFO: renamed from: y1, reason: collision with root package name and from kotlin metadata */
    private f1 _innerLayerCoordinator;

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ln5/j0;", "a", "()Ln5/j0;"}, k = 3, mv = {2, 0, 0})
    static final class a extends kotlin.jvm.internal.u implements z30.a<j0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f51266b = new a();

        a() {
            super(0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // z30.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final j0 invoke() {
            return new j0(false, 0 == true ? 1 : 0, 3, null);
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0011"}, d2 = {"n5/j0$b", "Landroidx/compose/ui/platform/h3;", "", "c", "()J", "longPressTimeoutMillis", "a", "doubleTapTimeoutMillis", "b", "doubleTapMinTimeMillis", "", "g", "()F", "touchSlop", "Ll6/l;", "e", "minimumTouchTargetSize", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class b implements h3 {
        b() {
        }

        @Override // androidx.compose.ui.platform.h3
        public long a() {
            return 300L;
        }

        @Override // androidx.compose.ui.platform.h3
        public long b() {
            return 40L;
        }

        @Override // androidx.compose.ui.platform.h3
        public long c() {
            return 400L;
        }

        @Override // androidx.compose.ui.platform.h3
        public long e() {
            return l6.l.INSTANCE.b();
        }

        @Override // androidx.compose.ui.platform.h3
        public float g() {
            return 16.0f;
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"n5/j0$c", "Ln5/j0$f;", "Ll5/x0;", "", "Ll5/u0;", "measurables", "Ll6/c;", "constraints", "", "h", "(Ll5/x0;Ljava/util/List;J)Ljava/lang/Void;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class c extends f {
        c() {
            super("Undefined intrinsics block and it is required");
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ /* synthetic */ InterfaceC2458w0 f(InterfaceC2461x0 interfaceC2461x0, List list, long j11) {
            return (InterfaceC2458w0) h(interfaceC2461x0, list, j11);
        }

        public Void h(InterfaceC2461x0 interfaceC2461x0, List<? extends InterfaceC2451u0> list, long j11) {
            throw new IllegalStateException("Undefined measure and it is required");
        }
    }

    /* JADX INFO: renamed from: n5.j0$d, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR*\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00050\nj\b\u0012\u0004\u0012\u00020\u0005`\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Ln5/j0$d;", "", "<init>", "()V", "Lkotlin/Function0;", "Ln5/j0;", "Constructor", "Lz30/a;", "a", "()Lz30/a;", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "ZComparator", "Ljava/util/Comparator;", "b", "()Ljava/util/Comparator;", "Ln5/j0$f;", "ErrorMeasurePolicy", "Ln5/j0$f;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final z30.a<j0> a() {
            return j0.f51235h2;
        }

        public final Comparator<j0> b() {
            return j0.f51237j2;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Ln5/j0$e;", "", "<init>", "(Ljava/lang/String;I)V", "Measuring", "LookaheadMeasuring", "LayingOut", "LookaheadLayingOut", "Idle", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class e {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ e[] $VALUES;
        public static final e Measuring = new e("Measuring", 0);
        public static final e LookaheadMeasuring = new e("LookaheadMeasuring", 1);
        public static final e LayingOut = new e("LayingOut", 2);
        public static final e LookaheadLayingOut = new e("LookaheadLayingOut", 3);
        public static final e Idle = new e("Idle", 4);

        static {
            e[] eVarArrA = a();
            $VALUES = eVarArrA;
            $ENTRIES = r30.b.a(eVarArrA);
        }

        private e(String str, int i11) {
        }

        private static final /* synthetic */ e[] a() {
            return new e[]{Measuring, LookaheadMeasuring, LayingOut, LookaheadLayingOut, Idle};
        }

        public static e valueOf(String str) {
            return (e) Enum.valueOf(e.class, str);
        }

        public static e[] values() {
            return (e[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0002\b\t\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0010\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ)\u0010\u0011\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ)\u0010\u0012\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Ln5/j0$f;", "Ll5/v0;", "", "error", "<init>", "(Ljava/lang/String;)V", "Ll5/w;", "", "Ll5/v;", "measurables", "", OTUXParamsKeys.OT_UX_HEIGHT, "", "g", "(Ll5/w;Ljava/util/List;I)Ljava/lang/Void;", OTUXParamsKeys.OT_UX_WIDTH, "e", "c", "b", "a", "Ljava/lang/String;", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static abstract class f implements InterfaceC2455v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final String error;

        public f(String str) {
            this.error = str;
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ /* synthetic */ int a(InterfaceC2457w interfaceC2457w, List list, int i11) {
            return ((Number) g(interfaceC2457w, list, i11)).intValue();
        }

        public Void b(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            throw new IllegalStateException(this.error.toString());
        }

        public Void c(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ /* synthetic */ int d(InterfaceC2457w interfaceC2457w, List list, int i11) {
            return ((Number) c(interfaceC2457w, list, i11)).intValue();
        }

        public Void e(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            throw new IllegalStateException(this.error.toString());
        }

        public Void g(InterfaceC2457w interfaceC2457w, List<? extends InterfaceC2454v> list, int i11) {
            throw new IllegalStateException(this.error.toString());
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ /* synthetic */ int i(InterfaceC2457w interfaceC2457w, List list, int i11) {
            return ((Number) e(interfaceC2457w, list, i11)).intValue();
        }

        @Override // kotlin.InterfaceC2455v0
        public /* bridge */ /* synthetic */ int j(InterfaceC2457w interfaceC2457w, List list, int i11) {
            return ((Number) b(interfaceC2457w, list, i11)).intValue();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Ln5/j0$g;", "", "<init>", "(Ljava/lang/String;I)V", "InMeasureBlock", "InLayoutBlock", "NotUsed", "ui"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final class g {
        private static final /* synthetic */ r30.a $ENTRIES;
        private static final /* synthetic */ g[] $VALUES;
        public static final g InMeasureBlock = new g("InMeasureBlock", 0);
        public static final g InLayoutBlock = new g("InLayoutBlock", 1);
        public static final g NotUsed = new g("NotUsed", 2);

        static {
            g[] gVarArrA = a();
            $VALUES = gVarArrA;
            $ENTRIES = r30.b.a(gVarArrA);
        }

        private g(String str, int i11) {
        }

        private static final /* synthetic */ g[] a() {
            return new g[]{InMeasureBlock, InLayoutBlock, NotUsed};
        }

        public static g valueOf(String str) {
            return (g) Enum.valueOf(g.class, str);
        }

        public static g[] values() {
            return (g[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
    public static final /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f51268a;

        static {
            int[] iArr = new int[e.values().length];
            try {
                iArr[e.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f51268a = iArr;
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class i extends kotlin.jvm.internal.u implements z30.a<l30.j0> {
        i() {
            super(0);
        }

        public final void a() {
            j0.this.getLayoutDelegate().C();
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX INFO: compiled from: LayoutNode.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Ll30/j0;", "a", "()V"}, k = 3, mv = {2, 0, 0})
    static final class j extends kotlin.jvm.internal.u implements z30.a<l30.j0> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ kotlin.jvm.internal.n0<u5.q> f51271c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(kotlin.jvm.internal.n0<u5.q> n0Var) {
            super(0);
            this.f51271c = n0Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v6 */
        /* JADX WARN: Type inference failed for: r6v7, types: [T, u5.q] */
        public final void a() {
            d1 nodes = j0.this.getNodes();
            int iA = h1.a(8);
            kotlin.jvm.internal.n0<u5.q> n0Var = this.f51271c;
            if ((nodes.i() & iA) != 0) {
                for (m.c tail = nodes.getTail(); tail != null; tail = tail.getParent()) {
                    if ((tail.getKindSet() & iA) != 0) {
                        m.c cVarJ = tail;
                        b4.c cVar = null;
                        while (cVarJ != 0) {
                            if (cVarJ instanceof a2) {
                                a2 a2Var = (a2) cVarJ;
                                if (a2Var.getIsClearingSemantics()) {
                                    ?? qVar = new u5.q();
                                    n0Var.f45123a = qVar;
                                    qVar.r(true);
                                }
                                if (a2Var.getMergeDescendants()) {
                                    n0Var.f45123a.t(true);
                                }
                                a2Var.s2(n0Var.f45123a);
                            } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                                m.c cVarA3 = ((m) cVarJ).getDelegate();
                                int i11 = 0;
                                cVarJ = cVarJ;
                                while (cVarA3 != null) {
                                    if ((cVarA3.getKindSet() & iA) != 0) {
                                        i11++;
                                        if (i11 == 1) {
                                            cVarJ = cVarA3;
                                        } else {
                                            if (cVar == null) {
                                                cVar = new b4.c(new m.c[16], 0);
                                            }
                                            if (cVarJ != 0) {
                                                cVar.b(cVarJ);
                                                cVarJ = 0;
                                            }
                                            cVar.b(cVarA3);
                                        }
                                    }
                                    cVarA3 = cVarA3.getChild();
                                    cVarJ = cVarJ;
                                }
                                if (i11 == 1) {
                                }
                            }
                            cVarJ = k.j(cVar);
                        }
                    }
                }
            }
        }

        @Override // z30.a
        public /* bridge */ /* synthetic */ l30.j0 invoke() {
            a();
            return l30.j0.f45804a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j0() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }

    private final void A() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = g.NotUsed;
        b4.c<j0> cVarK0 = K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.intrinsicsUsageByParent == g.InLayoutBlock) {
                j0Var.A();
            }
        }
    }

    private final String B(int depth) {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < depth; i11++) {
            sb2.append("  ");
        }
        sb2.append("|-");
        sb2.append(toString());
        sb2.append('\n');
        b4.c<j0> cVarK0 = K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i12 = 0; i12 < iL; i12++) {
            sb2.append(j0VarArr[i12].B(depth + 1));
        }
        String string = sb2.toString();
        if (depth != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        kotlin.jvm.internal.s.h(strSubstring, "substring(...)");
        return strSubstring;
    }

    static /* synthetic */ String C(j0 j0Var, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 0;
        }
        return j0Var.B(i11);
    }

    public static /* synthetic */ void E1(j0 j0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        j0Var.D1(z11);
    }

    private final n4.h F0() {
        return (n4.h) getCompositionLocalMap().b(n4.l.c());
    }

    public static /* synthetic */ void G1(j0 j0Var, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        if ((i11 & 4) != 0) {
            z13 = true;
        }
        j0Var.F1(z11, z12, z13);
    }

    private final float I0() {
        return p0().L1();
    }

    public static /* synthetic */ void I1(j0 j0Var, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        j0Var.H1(z11);
    }

    private final String K(j0 instance) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Cannot insert ");
        sb2.append(instance);
        sb2.append(" because it already has a parent or an owner. This tree: ");
        sb2.append(C(this, 0, 1, null));
        sb2.append(" Other tree: ");
        j0 j0Var = instance._foldedParent;
        sb2.append(j0Var != null ? C(j0Var, 0, 1, null) : null);
        return sb2.toString();
    }

    public static /* synthetic */ void K1(j0 j0Var, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = true;
        }
        if ((i11 & 4) != 0) {
            z13 = true;
        }
        j0Var.J1(z11, z12, z13);
    }

    public static /* synthetic */ void M0(j0 j0Var, long j11, w wVar, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = h5.m0.INSTANCE.e();
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            z11 = true;
        }
        j0Var.L0(j11, wVar, i13, z11);
    }

    private final void M1() {
        this.nodes.x();
    }

    public static /* synthetic */ void O0(j0 j0Var, long j11, w wVar, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = h5.m0.INSTANCE.d();
        }
        int i13 = i11;
        if ((i12 & 8) != 0) {
            z11 = true;
        }
        j0Var.N0(j11, wVar, i13, z11);
    }

    private final void W0() {
        j0 j0Var;
        if (this.virtualChildrenCount > 0) {
            this.unfoldedVirtualChildrenListDirty = true;
        }
        if (!this.isVirtual || (j0Var = this._foldedParent) == null) {
            return;
        }
        j0Var.W0();
    }

    private final void Y1(j0 j0Var) {
        if (kotlin.jvm.internal.s.e(j0Var, this.lookaheadRoot)) {
            return;
        }
        this.lookaheadRoot = j0Var;
        if (j0Var != null) {
            this.layoutDelegate.a();
            f1 wrapped = a0().getWrapped();
            for (f1 f1VarY0 = y0(); !kotlin.jvm.internal.s.e(f1VarY0, wrapped) && f1VarY0 != null; f1VarY0 = f1VarY0.getWrapped()) {
                f1VarY0.G2();
            }
        } else {
            this.layoutDelegate.I();
        }
        S0();
    }

    public static /* synthetic */ boolean b1(j0 j0Var, l6.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cVar = j0Var.layoutDelegate.k();
        }
        return j0Var.a1(cVar);
    }

    private final void r1(j0 child) {
        if (child.layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            this.layoutDelegate.L(r0.getChildrenAccessingCoordinatesDuringPlacement() - 1);
        }
        if (this.owner != null) {
            child.H();
        }
        child._foldedParent = null;
        if (child.globallyPositionedObservers > 0) {
            R1(this.globallyPositionedObservers - 1);
        }
        child.y0().L3(null);
        if (child.isVirtual) {
            this.virtualChildrenCount--;
            b4.c<j0> cVarC = child._foldedChildren.c();
            j0[] j0VarArr = cVarC.content;
            int iL = cVarC.getSize();
            for (int i11 = 0; i11 < iL; i11++) {
                j0VarArr[i11].y0().L3(null);
            }
        }
        W0();
        u1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(j0 j0Var, j0 j0Var2) {
        return j0Var.I0() == j0Var2.I0() ? kotlin.jvm.internal.s.k(j0Var.D0(), j0Var2.D0()) : Float.compare(j0Var.I0(), j0Var2.I0());
    }

    private final void t1() {
        S0();
        j0 j0VarC0 = C0();
        if (j0VarC0 != null) {
            j0VarC0.Q0();
        }
        R0();
    }

    private final void w(o4.m modifier) {
        boolean zP = this.nodes.p(h1.a(16));
        boolean zP2 = this.nodes.p(h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT));
        this._modifier = modifier;
        this.nodes.E(modifier);
        boolean zP3 = this.nodes.p(h1.a(16));
        boolean zP4 = this.nodes.p(h1.a(WXMediaMessage.DESCRIPTION_LENGTH_LIMIT));
        this.layoutDelegate.Z();
        if (this.lookaheadRoot == null && this.nodes.p(h1.a(512))) {
            Y1(this);
        }
        if (zP == zP3 && zP2 == zP4) {
            return;
        }
        n0.b(this).getRectManager().u(this, zP4, zP3);
    }

    private final void w1() {
        if (this.unfoldedVirtualChildrenListDirty) {
            this.unfoldedVirtualChildrenListDirty = false;
            b4.c<j0> cVar = this._unfoldedChildren;
            if (cVar == null) {
                cVar = new b4.c<>(new j0[16], 0);
                this._unfoldedChildren = cVar;
            }
            cVar.h();
            b4.c<j0> cVarC = this._foldedChildren.c();
            j0[] j0VarArr = cVarC.content;
            int iL = cVarC.getSize();
            for (int i11 = 0; i11 < iL; i11++) {
                j0 j0Var = j0VarArr[i11];
                if (j0Var.isVirtual) {
                    cVar.c(cVar.getSize(), j0Var.K0());
                } else {
                    cVar.b(j0Var);
                }
            }
            this.layoutDelegate.C();
        }
    }

    private final a0 x0() {
        a0 a0Var = this.intrinsicsPolicy;
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(this, getMeasurePolicy());
        this.intrinsicsPolicy = a0Var2;
        return a0Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, u5.q] */
    private final u5.q y() {
        this.isCurrentlyCalculatingSemanticsConfiguration = true;
        kotlin.jvm.internal.n0 n0Var = new kotlin.jvm.internal.n0();
        n0Var.f45123a = new u5.q();
        s1 snapshotObserver = n0.b(this).getSnapshotObserver();
        j jVar = new j(n0Var);
        snapshotObserver.observer.k(this, snapshotObserver.onCommitAffectingSemantics, jVar);
        this.isCurrentlyCalculatingSemanticsConfiguration = false;
        return (u5.q) n0Var.f45123a;
    }

    public static /* synthetic */ boolean y1(j0 j0Var, l6.c cVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            cVar = j0Var.layoutDelegate.j();
        }
        return j0Var.x1(cVar);
    }

    /* JADX INFO: renamed from: A0, reason: from getter */
    public final boolean getOuterToInnerOffsetDirty() {
        return this.outerToInnerOffsetDirty;
    }

    public final void A1(int index, int count) {
        if (!(count >= 0)) {
            k5.a.a("count (" + count + ") must be greater than 0");
        }
        int i11 = (count + index) - 1;
        if (index > i11) {
            return;
        }
        while (true) {
            r1(this._foldedChildren.c().content[i11]);
            this._foldedChildren.d(i11);
            if (i11 == index) {
                return;
            } else {
                i11--;
            }
        }
    }

    /* JADX INFO: renamed from: B0, reason: from getter */
    public final q1 getOwner() {
        return this.owner;
    }

    public final void B1() {
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            A();
        }
        p0().w2();
    }

    public final j0 C0() {
        j0 j0Var = this._foldedParent;
        while (j0Var != null && j0Var.isVirtual) {
            j0Var = j0Var._foldedParent;
        }
        return j0Var;
    }

    public final void C1() {
        if (this.isCurrentlyCalculatingSemanticsConfiguration) {
            return;
        }
        n0.b(this).r(this);
    }

    @Override // kotlin.InterfaceC2399h0
    public InterfaceC2371a0 D() {
        return a0();
    }

    public final int D0() {
        return p0().l0();
    }

    public final void D1(boolean forceRequest) {
        q1 q1Var;
        if (this.isVirtual || (q1Var = this.owner) == null) {
            return;
        }
        q1Var.s(this, true, forceRequest);
    }

    @Override // kotlin.InterfaceC2399h0
    /* JADX INFO: renamed from: E, reason: from getter */
    public int getSemanticsId() {
        return this.semanticsId;
    }

    /* JADX INFO: renamed from: E0, reason: from getter */
    public final C2423n0 getSubcompositionsState() {
        return this.subcompositionsState;
    }

    @Override // kotlin.InterfaceC2399h0
    public boolean F() {
        return p0().R1();
    }

    public final void F1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        if (!(this.lookaheadRoot != null)) {
            k5.a.c("Lookahead measure cannot be requested on a node that is not a part of the LookaheadScope");
        }
        q1 q1Var = this.owner;
        if (q1Var == null || this.ignoreRemeasureRequests || this.isVirtual) {
            return;
        }
        q1Var.E(this, true, forceRequest, scheduleMeasureAndLayout);
        if (invalidateIntrinsics) {
            u0 u0VarM0 = m0();
            kotlin.jvm.internal.s.f(u0VarM0);
            u0VarM0.L1(forceRequest);
        }
    }

    @Override // kotlin.InterfaceC2399h0
    /* JADX INFO: renamed from: G, reason: from getter */
    public boolean getIsDeactivated() {
        return this.isDeactivated;
    }

    /* JADX INFO: renamed from: G0, reason: from getter */
    public h3 getViewConfiguration() {
        return this.viewConfiguration;
    }

    public final void H() {
        q1 q1Var = this.owner;
        if (q1Var == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Cannot detach node that is already detached!  Tree: ");
            j0 j0VarC0 = C0();
            sb2.append(j0VarC0 != null ? C(j0VarC0, 0, 1, null) : null);
            k5.a.d(sb2.toString());
            throw new KotlinNothingValueException();
        }
        j0 j0VarC02 = C0();
        if (j0VarC02 != null) {
            j0VarC02.Q0();
            j0VarC02.S0();
            w0 w0VarP0 = p0();
            g gVar = g.NotUsed;
            w0VarP0.z2(gVar);
            u0 u0VarM0 = m0();
            if (u0VarM0 != null) {
                u0VarM0.A2(gVar);
            }
        }
        this.layoutDelegate.K();
        f1 wrapped = a0().getWrapped();
        for (f1 f1VarY0 = y0(); !kotlin.jvm.internal.s.e(f1VarY0, wrapped) && f1VarY0 != null; f1VarY0 = f1VarY0.getWrapped()) {
            f1VarY0.q3();
        }
        z30.l<? super q1, l30.j0> lVar = this.onDetach;
        if (lVar != null) {
            lVar.invoke(q1Var);
        }
        if (!o4.i.isSemanticAutofillEnabled && this.nodes.p(h1.a(8))) {
            V0();
        }
        this.nodes.z();
        this.ignoreRemeasureRequests = true;
        b4.c<j0> cVarC = this._foldedChildren.c();
        j0[] j0VarArr = cVarC.content;
        int iL = cVarC.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0VarArr[i11].H();
        }
        l30.j0 j0Var = l30.j0.f45804a;
        this.ignoreRemeasureRequests = false;
        this.nodes.t();
        q1Var.M(this);
        q1Var.getRectManager().p(this);
        this.owner = null;
        Y1(null);
        this.depth = 0;
        p0().o2();
        u0 u0VarM02 = m0();
        if (u0VarM02 != null) {
            u0VarM02.m2();
        }
        if (o4.i.isSemanticAutofillEnabled && this.nodes.p(h1.a(8))) {
            u5.q qVar = this._semanticsConfiguration;
            this._semanticsConfiguration = null;
            this.isSemanticsInvalidated = false;
            q1Var.getSemanticsOwner().e(this, qVar);
            q1Var.G();
        }
    }

    public int H0() {
        return this.layoutDelegate.A();
    }

    public final void H1(boolean forceRequest) {
        q1 q1Var;
        if (this.isVirtual || (q1Var = this.owner) == null) {
            return;
        }
        q1.L(q1Var, this, false, forceRequest, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    public final void I() {
        if (j0() != e.Idle || i0() || q0() || getIsDeactivated() || !F()) {
            return;
        }
        d1 d1Var = this.nodes;
        int iA = h1.a(256);
        if ((d1Var.i() & iA) != 0) {
            for (m.c head = d1Var.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iA) != 0) {
                    m.c cVarJ = head;
                    b4.c cVar = null;
                    while (cVarJ != 0) {
                        if (cVarJ instanceof v) {
                            v vVar = (v) cVarJ;
                            vVar.s(k.l(vVar, h1.a(256)));
                        } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                            m.c cVarA3 = ((m) cVarJ).getDelegate();
                            int i11 = 0;
                            cVarJ = cVarJ;
                            while (cVarA3 != null) {
                                if ((cVarA3.getKindSet() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        cVarJ = cVarA3;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new b4.c(new m.c[16], 0);
                                        }
                                        if (cVarJ != 0) {
                                            cVar.b(cVarJ);
                                            cVarJ = 0;
                                        }
                                        cVar.b(cVarA3);
                                    }
                                }
                                cVarA3 = cVarA3.getChild();
                                cVarJ = cVarJ;
                            }
                            if (i11 == 1) {
                            }
                        }
                        cVarJ = k.j(cVar);
                    }
                }
                if ((head.getAggregateChildKindSet() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final void J(v4.l1 canvas, y4.c graphicsLayer) throws Throwable {
        try {
            y0().D2(canvas, graphicsLayer);
            l30.j0 j0Var = l30.j0.f45804a;
        } catch (Throwable th2) {
            O1(th2);
            throw new KotlinNothingValueException();
        }
    }

    public final b4.c<j0> J0() {
        if (this.zSortedChildrenInvalidated) {
            this._zSortedChildren.h();
            b4.c<j0> cVar = this._zSortedChildren;
            cVar.c(cVar.getSize(), K0());
            this._zSortedChildren.z(f51237j2);
            this.zSortedChildrenInvalidated = false;
        }
        return this._zSortedChildren;
    }

    public final void J1(boolean forceRequest, boolean scheduleMeasureAndLayout, boolean invalidateIntrinsics) {
        q1 q1Var;
        if (this.ignoreRemeasureRequests || this.isVirtual || (q1Var = this.owner) == null) {
            return;
        }
        q1.p(q1Var, this, false, forceRequest, scheduleMeasureAndLayout, 2, null);
        if (invalidateIntrinsics) {
            p0().M1(forceRequest);
        }
    }

    public final b4.c<j0> K0() {
        i2();
        if (this.virtualChildrenCount == 0) {
            return this._foldedChildren.c();
        }
        b4.c<j0> cVar = this._unfoldedChildren;
        kotlin.jvm.internal.s.f(cVar);
        return cVar;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public final boolean getAddedToRectList() {
        return this.addedToRectList;
    }

    public final void L0(long pointerPosition, w hitTestResult, int pointerType, boolean isInLayer) {
        y0().h3(f1.INSTANCE.a(), f1.J2(y0(), pointerPosition, false, 2, null), hitTestResult, pointerType, isInLayer);
    }

    public final void L1(j0 it) {
        if (h.f51268a[it.j0().ordinal()] != 1) {
            throw new IllegalStateException("Unexpected state " + it.j0());
        }
        if (it.l0()) {
            G1(it, true, false, false, 6, null);
            return;
        }
        if (it.k0()) {
            it.D1(true);
        }
        if (it.q0()) {
            K1(it, true, false, false, 6, null);
        } else if (it.i0()) {
            it.H1(true);
        }
    }

    public final boolean M() {
        n5.b bVarO;
        n5.a aVarL;
        o0 o0Var = this.layoutDelegate;
        return o0Var.b().l().k() || !((bVarO = o0Var.o()) == null || (aVarL = bVarO.l()) == null || !aVarL.k());
    }

    public final boolean N() {
        return this.pendingModifier != null;
    }

    public final void N0(long pointerPosition, w hitSemanticsEntities, int pointerType, boolean isInLayer) {
        y0().h3(f1.INSTANCE.b(), f1.J2(y0(), pointerPosition, false, 2, null), hitSemanticsEntities, h5.m0.INSTANCE.d(), isInLayer);
    }

    public final void N1() {
        b4.c<j0> cVarK0 = K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0 j0Var = j0VarArr[i11];
            g gVar = j0Var.previousIntrinsicsUsageByParent;
            j0Var.intrinsicsUsageByParent = gVar;
            if (gVar != g.NotUsed) {
                j0Var.N1();
            }
        }
    }

    /* JADX INFO: renamed from: O, reason: from getter */
    public final boolean getCanMultiMeasure() {
        return this.canMultiMeasure;
    }

    public final Void O1(Throwable e11) throws Throwable {
        n4.h hVarF0 = F0();
        if (hVarF0 == null) {
            throw e11;
        }
        hVarF0.a(e11, this);
        throw e11;
    }

    public final List<InterfaceC2451u0> P() {
        u0 u0VarM0 = m0();
        kotlin.jvm.internal.s.f(u0VarM0);
        return u0VarM0.u1();
    }

    public final void P0(int index, j0 instance) {
        if (!(instance._foldedParent == null || instance.owner == null)) {
            k5.a.c(K(instance));
        }
        instance._foldedParent = this;
        this._foldedChildren.a(index, instance);
        u1();
        if (instance.isVirtual) {
            this.virtualChildrenCount++;
        }
        W0();
        q1 q1Var = this.owner;
        if (q1Var != null) {
            instance.x(q1Var);
        }
        if (instance.layoutDelegate.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
            o0 o0Var = this.layoutDelegate;
            o0Var.L(o0Var.getChildrenAccessingCoordinatesDuringPlacement() + 1);
        }
        if (instance.globallyPositionedObservers > 0) {
            R1(this.globallyPositionedObservers + 1);
        }
    }

    public final void P1(boolean z11) {
        this.addedToRectList = z11;
    }

    public final List<InterfaceC2451u0> Q() {
        return p0().w1();
    }

    public final void Q0() {
        f1 f1VarB0 = b0();
        if (f1VarB0 != null) {
            f1VarB0.j3();
            return;
        }
        j0 j0VarC0 = C0();
        if (j0VarC0 != null) {
            j0VarC0.Q0();
        }
    }

    public final void Q1(boolean z11) {
        this.canMultiMeasure = z11;
    }

    public final List<j0> R() {
        return K0().g();
    }

    public final void R0() {
        f1 f1VarY0 = y0();
        f1 f1VarA0 = a0();
        while (f1VarY0 != f1VarA0) {
            kotlin.jvm.internal.s.g(f1VarY0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            f0 f0Var = (f0) f1VarY0;
            p1 layer = f0Var.getLayer();
            if (layer != null) {
                layer.invalidate();
            }
            f1VarY0 = f0Var.getWrapped();
        }
        p1 layer2 = a0().getLayer();
        if (layer2 != null) {
            layer2.invalidate();
        }
    }

    public final void R1(int i11) {
        j0 j0VarC0;
        j0 j0VarC02;
        int i12 = this.globallyPositionedObservers;
        if (i12 != i11) {
            if (i11 > 0 && i12 == 0 && (j0VarC02 = C0()) != null) {
                j0VarC02.R1(j0VarC02.globallyPositionedObservers + 1);
            }
            if (i11 == 0 && this.globallyPositionedObservers > 0 && (j0VarC0 = C0()) != null) {
                j0VarC0.R1(j0VarC0.globallyPositionedObservers - 1);
            }
            this.globallyPositionedObservers = i11;
        }
    }

    /* JADX INFO: renamed from: S, reason: from getter */
    public InterfaceC3888o0 getCompositionLocalMap() {
        return this.compositionLocalMap;
    }

    public final void S0() {
        if (this.isVirtual) {
            j0 j0VarC0 = C0();
            if (j0VarC0 != null) {
                j0VarC0.S0();
                return;
            }
            return;
        }
        if (this.lookaheadRoot != null) {
            G1(this, false, false, false, 7, null);
        } else {
            K1(this, false, false, false, 7, null);
        }
    }

    public final void S1(boolean z11) {
        this.hasPositionalLayerTransformationsInOffsetFromRoot = z11;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public l6.e getDensity() {
        return this.density;
    }

    public final void T0() {
        if (this.globallyPositionedObservers == 0 || i0() || q0() || this.needsOnGloballyPositionedDispatch) {
            return;
        }
        n0.b(this).I(this);
    }

    public final void T1(boolean z11) {
        this.innerLayerCoordinatorIsDirty = z11;
    }

    /* JADX INFO: renamed from: U, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    public final void U0() {
        this.layoutDelegate.B();
    }

    public final void U1(androidx.compose.ui.viewinterop.b bVar) {
        this.interopViewFactoryHolder = bVar;
    }

    public final List<j0> V() {
        return this._foldedChildren.c().g();
    }

    public final void V0() {
        if (this.isCurrentlyCalculatingSemanticsConfiguration) {
            return;
        }
        if (!o4.i.isSemanticAutofillEnabled) {
            this._semanticsConfiguration = null;
            n0.b(this).G();
        } else {
            if (this.nodes.r() || N()) {
                this.isSemanticsInvalidated = true;
                return;
            }
            u5.q qVar = this._semanticsConfiguration;
            this._semanticsConfiguration = y();
            this.isSemanticsInvalidated = false;
            q1 q1VarB = n0.b(this);
            q1VarB.getSemanticsOwner().e(this, qVar);
            q1VarB.G();
        }
    }

    public final void V1(g gVar) {
        this.intrinsicsUsageByParent = gVar;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    public final int getGloballyPositionedObservers() {
        return this.globallyPositionedObservers;
    }

    public final void W1(long j11) {
        this.lastOffsetFromParent = j11;
    }

    public final boolean X() {
        long jQ2 = a0().Q2();
        return l6.c.j(jQ2) && l6.c.i(jQ2);
    }

    public final boolean X0() {
        return p0().T1();
    }

    public final void X1(long j11) {
        this.lastSize = j11;
    }

    /* JADX INFO: renamed from: Y, reason: from getter */
    public final boolean getHasPositionalLayerTransformationsInOffsetFromRoot() {
        return this.hasPositionalLayerTransformationsInOffsetFromRoot;
    }

    public final Boolean Y0() {
        u0 u0VarM0 = m0();
        if (u0VarM0 != null) {
            return Boolean.valueOf(u0VarM0.P1());
        }
        return null;
    }

    public int Z() {
        return this.layoutDelegate.i();
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public final boolean getIsVirtualLookaheadRoot() {
        return this.isVirtualLookaheadRoot;
    }

    public final void Z1(boolean z11) {
        this.needsOnGloballyPositionedDispatch = z11;
    }

    @Override // kotlin.InterfaceC3880n
    public void a() {
        androidx.compose.ui.viewinterop.b bVar = this.interopViewFactoryHolder;
        if (bVar != null) {
            bVar.a();
        }
        C2423n0 c2423n0 = this.subcompositionsState;
        if (c2423n0 != null) {
            c2423n0.a();
        }
        f1 wrapped = a0().getWrapped();
        for (f1 f1VarY0 = y0(); !kotlin.jvm.internal.s.e(f1VarY0, wrapped) && f1VarY0 != null; f1VarY0 = f1VarY0.getWrapped()) {
            f1VarY0.u3();
        }
    }

    public final f1 a0() {
        return this.nodes.getInnerCoordinator();
    }

    public final boolean a1(l6.c constraints) {
        if (constraints == null || this.lookaheadRoot == null) {
            return false;
        }
        u0 u0VarM0 = m0();
        kotlin.jvm.internal.s.f(u0VarM0);
        return u0VarM0.s2(constraints.getValue());
    }

    public final void a2(z30.l<? super q1, l30.j0> lVar) {
        this.onAttach = lVar;
    }

    @Override // n5.g
    public void b(l6.e eVar) {
        if (kotlin.jvm.internal.s.e(this.density, eVar)) {
            return;
        }
        this.density = eVar;
        t1();
        for (m.c head = this.nodes.getHead(); head != null; head = head.getChild()) {
            head.H();
        }
    }

    public final f1 b0() {
        if (this.innerLayerCoordinatorIsDirty) {
            f1 f1VarA0 = a0();
            f1 wrappedBy = y0().getWrappedBy();
            this._innerLayerCoordinator = null;
            while (true) {
                if (kotlin.jvm.internal.s.e(f1VarA0, wrappedBy)) {
                    break;
                }
                if ((f1VarA0 != null ? f1VarA0.getLayer() : null) != null) {
                    this._innerLayerCoordinator = f1VarA0;
                    break;
                }
                f1VarA0 = f1VarA0 != null ? f1VarA0.getWrappedBy() : null;
            }
        }
        f1 f1Var = this._innerLayerCoordinator;
        if (f1Var == null || f1Var.getLayer() != null) {
            return f1Var;
        }
        k5.a.d("layer was not set");
        throw new KotlinNothingValueException();
    }

    public final void b2(z30.l<? super q1, l30.j0> lVar) {
        this.onDetach = lVar;
    }

    @Override // n5.g
    public void c(l6.u uVar) {
        if (this.layoutDirection != uVar) {
            this.layoutDirection = uVar;
            t1();
            for (m.c head = this.nodes.getHead(); head != null; head = head.getChild()) {
                head.v0();
            }
        }
    }

    public View c0() {
        androidx.compose.ui.viewinterop.b bVar = this.interopViewFactoryHolder;
        if (bVar != null) {
            return bVar.getInteropView();
        }
        return null;
    }

    public final void c1() {
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            A();
        }
        u0 u0VarM0 = m0();
        kotlin.jvm.internal.s.f(u0VarM0);
        u0VarM0.u2();
    }

    public final void c2(long j11) {
        this.outerToInnerOffset = j11;
    }

    @Override // kotlin.InterfaceC2399h0
    public boolean d() {
        return this.owner != null;
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final androidx.compose.ui.viewinterop.b getInteropViewFactoryHolder() {
        return this.interopViewFactoryHolder;
    }

    public final void d1() {
        this.layoutDelegate.D();
    }

    public final void d2(boolean z11) {
        this.outerToInnerOffsetDirty = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // n5.g
    public void e(InterfaceC3888o0 interfaceC3888o0) {
        this.compositionLocalMap = interfaceC3888o0;
        b((l6.e) interfaceC3888o0.b(androidx.compose.ui.platform.c1.h()));
        c((l6.u) interfaceC3888o0.b(androidx.compose.ui.platform.c1.n()));
        k((h3) interfaceC3888o0.b(androidx.compose.ui.platform.c1.u()));
        d1 d1Var = this.nodes;
        int iA = h1.a(32768);
        if ((d1Var.i() & iA) != 0) {
            for (m.c head = d1Var.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iA) != 0) {
                    m.c cVarJ = head;
                    b4.c cVar = null;
                    while (cVarJ != 0) {
                        if (cVarJ instanceof n5.h) {
                            m.c node = ((n5.h) cVarJ).getNode();
                            if (node.getIsAttached()) {
                                i1.e(node);
                            } else {
                                node.W2(true);
                            }
                        } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                            m.c cVarA3 = ((m) cVarJ).getDelegate();
                            int i11 = 0;
                            cVarJ = cVarJ;
                            while (cVarA3 != null) {
                                if ((cVarA3.getKindSet() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        cVarJ = cVarA3;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new b4.c(new m.c[16], 0);
                                        }
                                        if (cVarJ != 0) {
                                            cVar.b(cVarJ);
                                            cVarJ = 0;
                                        }
                                        cVar.b(cVarA3);
                                    }
                                }
                                cVarA3 = cVarA3.getChild();
                                cVarJ = cVarJ;
                            }
                            if (i11 == 1) {
                            }
                        }
                        cVarJ = k.j(cVar);
                    }
                }
                if ((head.getAggregateChildKindSet() & iA) == 0) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e0, reason: from getter */
    public final g getIntrinsicsUsageByParent() {
        return this.intrinsicsUsageByParent;
    }

    public final void e1() {
        this.layoutDelegate.E();
    }

    public void e2(int i11) {
        this.semanticsId = i11;
    }

    @Override // n5.g
    public void f(int i11) {
        this.compositeKeyHash = i11;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final long getLastOffsetFromParent() {
        return this.lastOffsetFromParent;
    }

    public final void f1() {
        this.layoutDelegate.F();
    }

    public final void f2(boolean z11) {
        this.isSemanticsInvalidated = z11;
    }

    @Override // kotlin.InterfaceC3880n
    public void g() {
        androidx.compose.ui.viewinterop.b bVar = this.interopViewFactoryHolder;
        if (bVar != null) {
            bVar.g();
        }
        C2423n0 c2423n0 = this.subcompositionsState;
        if (c2423n0 != null) {
            c2423n0.g();
        }
        this.isDeactivated = true;
        M1();
        if (d()) {
            if (o4.i.isSemanticAutofillEnabled) {
                this._semanticsConfiguration = null;
                this.isSemanticsInvalidated = false;
            } else {
                V0();
            }
        }
        q1 q1Var = this.owner;
        if (q1Var != null) {
            q1Var.z(this);
        }
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final long getLastSize() {
        return this.lastSize;
    }

    public final void g1() {
        this.layoutDelegate.G();
    }

    public final void g2(C2423n0 c2423n0) {
        this.subcompositionsState = c2423n0;
    }

    @Override // kotlin.InterfaceC2399h0
    public l6.u getLayoutDirection() {
        return this.layoutDirection;
    }

    @Override // kotlin.InterfaceC2462x1
    public void h() {
        j0 j0Var;
        if (this.lookaheadRoot != null) {
            j0Var = this;
            G1(j0Var, false, false, false, 5, null);
        } else {
            K1(this, false, false, false, 5, null);
            j0Var = this;
        }
        l6.c cVarJ = j0Var.layoutDelegate.j();
        if (cVarJ != null) {
            q1 q1Var = j0Var.owner;
            if (q1Var != null) {
                q1Var.C(this, cVarJ.getValue());
                return;
            }
            return;
        }
        q1 q1Var2 = j0Var.owner;
        if (q1Var2 != null) {
            q1.D(q1Var2, false, 1, null);
        }
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final o0 getLayoutDelegate() {
        return this.layoutDelegate;
    }

    public final int h1(int width) {
        return x0().b(width);
    }

    public final void h2(boolean z11) {
        this.isVirtualLookaheadRoot = z11;
    }

    @Override // u5.s
    public u5.q i() {
        if (!d() || getIsDeactivated() || !this.nodes.p(h1.a(8))) {
            return null;
        }
        if (!o4.i.isSemanticAutofillEnabled && this._semanticsConfiguration == null) {
            this._semanticsConfiguration = y();
        }
        return this._semanticsConfiguration;
    }

    public final boolean i0() {
        return this.layoutDelegate.m();
    }

    public final int i1(int height) {
        return x0().c(height);
    }

    public final void i2() {
        if (this.virtualChildrenCount > 0) {
            w1();
        }
    }

    @Override // u5.s
    public u5.s j() {
        return C0();
    }

    public final e j0() {
        return this.layoutDelegate.getLayoutState();
    }

    public final int j1(int width) {
        return x0().d(width);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // n5.g
    public void k(h3 h3Var) {
        if (kotlin.jvm.internal.s.e(this.viewConfiguration, h3Var)) {
            return;
        }
        this.viewConfiguration = h3Var;
        d1 d1Var = this.nodes;
        int iA = h1.a(16);
        if ((d1Var.i() & iA) != 0) {
            for (m.c head = d1Var.getHead(); head != null; head = head.getChild()) {
                if ((head.getKindSet() & iA) != 0) {
                    m.c cVarJ = head;
                    b4.c cVar = null;
                    while (cVarJ != 0) {
                        if (cVarJ instanceof w1) {
                            ((w1) cVarJ).k2();
                        } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                            m.c cVarA3 = ((m) cVarJ).getDelegate();
                            int i11 = 0;
                            cVarJ = cVarJ;
                            while (cVarA3 != null) {
                                if ((cVarA3.getKindSet() & iA) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        cVarJ = cVarA3;
                                    } else {
                                        if (cVar == null) {
                                            cVar = new b4.c(new m.c[16], 0);
                                        }
                                        if (cVarJ != 0) {
                                            cVar.b(cVarJ);
                                            cVarJ = 0;
                                        }
                                        cVar.b(cVarA3);
                                    }
                                }
                                cVarA3 = cVarA3.getChild();
                                cVarJ = cVarJ;
                            }
                            if (i11 == 1) {
                            }
                        }
                        cVarJ = k.j(cVar);
                    }
                }
                if ((head.getAggregateChildKindSet() & iA) == 0) {
                    return;
                }
            }
        }
    }

    public final boolean k0() {
        return this.layoutDelegate.getLookaheadLayoutPending();
    }

    public final int k1(int height) {
        return x0().e(height);
    }

    @Override // kotlin.InterfaceC3880n
    public void l() {
        v5.c rectManager;
        v5.c rectManager2;
        if (!d()) {
            k5.a.a("onReuse is only expected on attached node");
        }
        androidx.compose.ui.viewinterop.b bVar = this.interopViewFactoryHolder;
        if (bVar != null) {
            bVar.l();
        }
        C2423n0 c2423n0 = this.subcompositionsState;
        if (c2423n0 != null) {
            c2423n0.l();
        }
        this.isCurrentlyCalculatingSemanticsConfiguration = false;
        if (getIsDeactivated()) {
            this.isDeactivated = false;
            if (!o4.i.isSemanticAutofillEnabled) {
                V0();
            }
        } else {
            M1();
        }
        int semanticsId = getSemanticsId();
        q1 q1Var = this.owner;
        if (q1Var != null && (rectManager2 = q1Var.getRectManager()) != null) {
            rectManager2.p(this);
        }
        e2(u5.w.b());
        q1 q1Var2 = this.owner;
        if (q1Var2 != null) {
            q1Var2.k(this, semanticsId);
        }
        this.nodes.s();
        this.nodes.y();
        if (o4.i.isSemanticAutofillEnabled && this.nodes.p(h1.a(8))) {
            V0();
        }
        L1(this);
        q1 q1Var3 = this.owner;
        if (q1Var3 != null) {
            q1Var3.A(this, semanticsId);
        }
        q1 q1Var4 = this.owner;
        if (q1Var4 == null || (rectManager = q1Var4.getRectManager()) == null) {
            return;
        }
        rectManager.l(this, true);
    }

    public final boolean l0() {
        return this.layoutDelegate.getLookaheadMeasurePending();
    }

    public final int l1(int width) {
        return x0().f(width);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // n5.q1.b
    public void m() {
        f1 f1VarA0 = a0();
        int iA = h1.a(4194304);
        boolean zI = i1.i(iA);
        m.c cVarX2 = f1VarA0.X2();
        if (!zI && (cVarX2 = cVarX2.getParent()) == null) {
            return;
        }
        for (m.c cVarE3 = f1VarA0.e3(zI); cVarE3 != null && (cVarE3.getAggregateChildKindSet() & iA) != 0; cVarE3 = cVarE3.getChild()) {
            if ((cVarE3.getKindSet() & iA) != 0) {
                m.c cVarJ = cVarE3;
                b4.c cVar = null;
                while (cVarJ != 0) {
                    if (cVarJ instanceof d0) {
                        ((d0) cVarJ).o(a0());
                    } else if ((cVarJ.getKindSet() & iA) != 0 && (cVarJ instanceof m)) {
                        m.c cVarA3 = ((m) cVarJ).getDelegate();
                        int i11 = 0;
                        cVarJ = cVarJ;
                        while (cVarA3 != null) {
                            if ((cVarA3.getKindSet() & iA) != 0) {
                                i11++;
                                if (i11 == 1) {
                                    cVarJ = cVarA3;
                                } else {
                                    if (cVar == null) {
                                        cVar = new b4.c(new m.c[16], 0);
                                    }
                                    if (cVarJ != 0) {
                                        cVar.b(cVarJ);
                                        cVarJ = 0;
                                    }
                                    cVar.b(cVarA3);
                                }
                            }
                            cVarA3 = cVarA3.getChild();
                            cVarJ = cVarJ;
                        }
                        if (i11 == 1) {
                        }
                    }
                    cVarJ = k.j(cVar);
                }
            }
            if (cVarE3 == cVarX2) {
                return;
            }
        }
    }

    public final u0 m0() {
        return this.layoutDelegate.getLookaheadPassDelegate();
    }

    @Override // n5.r1
    public boolean m1() {
        return d();
    }

    @Override // n5.g
    public void n(InterfaceC2455v0 interfaceC2455v0) {
        if (kotlin.jvm.internal.s.e(this.measurePolicy, interfaceC2455v0)) {
            return;
        }
        this.measurePolicy = interfaceC2455v0;
        a0 a0Var = this.intrinsicsPolicy;
        if (a0Var != null) {
            a0Var.k(getMeasurePolicy());
        }
        S0();
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public final j0 getLookaheadRoot() {
        return this.lookaheadRoot;
    }

    public final int n1(int height) {
        return x0().g(height);
    }

    @Override // u5.s
    public List<u5.s> o() {
        return R();
    }

    public final l0 o0() {
        return n0.b(this).getSharedDrawScope();
    }

    public final int o1(int width) {
        return x0().h(width);
    }

    @Override // n5.g
    public void p(o4.m mVar) {
        if (!(!this.isVirtual || get_modifier() == o4.m.INSTANCE)) {
            k5.a.a("Modifiers are not supported on virtual LayoutNodes");
        }
        if (getIsDeactivated()) {
            k5.a.a("modifier is updated when deactivated");
        }
        if (!d()) {
            this.pendingModifier = mVar;
            return;
        }
        w(mVar);
        if (this.isSemanticsInvalidated) {
            V0();
        }
    }

    public final w0 p0() {
        return this.layoutDelegate.getMeasurePassDelegate();
    }

    public final int p1(int height) {
        return x0().i(height);
    }

    @Override // u5.s
    public boolean q() {
        return y0().m3();
    }

    public final boolean q0() {
        return this.layoutDelegate.w();
    }

    public final void q1(int from, int to2, int count) {
        if (from == to2) {
            return;
        }
        for (int i11 = 0; i11 < count; i11++) {
            this._foldedChildren.a(from > to2 ? to2 + i11 : (to2 + count) - 2, this._foldedChildren.d(from > to2 ? from + i11 : from));
        }
        u1();
        W0();
        S0();
    }

    /* JADX INFO: renamed from: r0, reason: from getter */
    public InterfaceC2455v0 getMeasurePolicy() {
        return this.measurePolicy;
    }

    public final g s0() {
        return p0().E1();
    }

    public final void s1() {
        v5.c rectManager;
        this.outerToInnerOffsetDirty = true;
        q1 q1Var = this.owner;
        if (q1Var == null || (rectManager = q1Var.getRectManager()) == null) {
            return;
        }
        rectManager.j(this);
    }

    public final g t0() {
        g gVarD1;
        u0 u0VarM0 = m0();
        return (u0VarM0 == null || (gVarD1 = u0VarM0.D1()) == null) ? g.NotUsed : gVarD1;
    }

    public String toString() {
        return androidx.compose.ui.platform.d2.a(this, null) + " children: " + R().size() + " measurePolicy: " + getMeasurePolicy() + " deactivated: " + getIsDeactivated();
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    public o4.m get_modifier() {
        return this._modifier;
    }

    public final void u1() {
        if (!this.isVirtual) {
            this.zSortedChildrenInvalidated = true;
            return;
        }
        j0 j0VarC0 = C0();
        if (j0VarC0 != null) {
            j0VarC0.u1();
        }
    }

    /* JADX INFO: renamed from: v0, reason: from getter */
    public final boolean getNeedsOnGloballyPositionedDispatch() {
        return this.needsOnGloballyPositionedDispatch;
    }

    public final void v1(int x11, int y11) {
        AbstractC2444s1.a placementScope;
        f1 f1VarA0;
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            A();
        }
        j0 j0VarC0 = C0();
        if (j0VarC0 == null || (f1VarA0 = j0VarC0.a0()) == null || (placementScope = f1VarA0.getPlacementScope()) == null) {
            placementScope = n0.b(this).getPlacementScope();
        }
        AbstractC2444s1.a.M(placementScope, p0(), x11, y11, 0.0f, 4, null);
    }

    /* JADX INFO: renamed from: w0, reason: from getter */
    public final d1 getNodes() {
        return this.nodes;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(n5.q1 r7) {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n5.j0.x(n5.q1):void");
    }

    public final boolean x1(l6.c constraints) {
        if (constraints == null) {
            return false;
        }
        if (this.intrinsicsUsageByParent == g.NotUsed) {
            z();
        }
        return p0().v2(constraints.getValue());
    }

    public final f1 y0() {
        return this.nodes.getOuterCoordinator();
    }

    public final void z() {
        this.previousIntrinsicsUsageByParent = this.intrinsicsUsageByParent;
        this.intrinsicsUsageByParent = g.NotUsed;
        b4.c<j0> cVarK0 = K0();
        j0[] j0VarArr = cVarK0.content;
        int iL = cVarK0.getSize();
        for (int i11 = 0; i11 < iL; i11++) {
            j0 j0Var = j0VarArr[i11];
            if (j0Var.intrinsicsUsageByParent != g.NotUsed) {
                j0Var.z();
            }
        }
    }

    /* JADX INFO: renamed from: z0, reason: from getter */
    public final long getOuterToInnerOffset() {
        return this.outerToInnerOffset;
    }

    public final void z1() {
        int iL = this._foldedChildren.c().getSize();
        while (true) {
            iL--;
            if (-1 >= iL) {
                this._foldedChildren.b();
                return;
            }
            r1(this._foldedChildren.c().content[iL]);
        }
    }

    public j0(boolean z11, int i11) {
        this.isVirtual = z11;
        this.semanticsId = i11;
        o.Companion companion = l6.o.INSTANCE;
        this.lastOffsetFromParent = companion.a();
        this.lastSize = l6.s.INSTANCE.a();
        this.outerToInnerOffset = companion.a();
        this.outerToInnerOffsetDirty = true;
        this._foldedChildren = new b1<>(new b4.c(new j0[16], 0), new i());
        this._zSortedChildren = new b4.c<>(new j0[16], 0);
        this.zSortedChildrenInvalidated = true;
        this.measurePolicy = f51234g2;
        this.density = n0.f51292a;
        this.layoutDirection = l6.u.Ltr;
        this.viewConfiguration = f51236i2;
        this.compositionLocalMap = InterfaceC3888o0.INSTANCE.a();
        g gVar = g.NotUsed;
        this.intrinsicsUsageByParent = gVar;
        this.previousIntrinsicsUsageByParent = gVar;
        this.nodes = new d1(this);
        this.layoutDelegate = new o0(this);
        this.innerLayerCoordinatorIsDirty = true;
        this._modifier = o4.m.INSTANCE;
    }

    public /* synthetic */ j0(boolean z11, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? false : z11, (i12 & 2) != 0 ? u5.w.b() : i11);
    }
}
