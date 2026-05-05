package kotlin;

import com.adyen.threeds2.R;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;
import com.tom_roush.pdfbox.pdmodel.documentinterchange.taggedpdf.i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.s;
import m20.a;
import o3.SelectionColors;
import v4.r1;

/* JADX INFO: renamed from: v3.ob, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\bN\b\u0007\u0018\u00002\u00020\u0001Bß\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002\u0012\u0006\u0010\u0013\u001a\u00020\u0002\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\u0006\u0010\u0015\u001a\u00020\u0002\u0012\u0006\u0010\u0016\u001a\u00020\u0002\u0012\u0006\u0010\u0017\u001a\u00020\u0002\u0012\u0006\u0010\u0018\u001a\u00020\u0002\u0012\u0006\u0010\u0019\u001a\u00020\u0002\u0012\u0006\u0010\u001a\u001a\u00020\u0002\u0012\u0006\u0010\u001b\u001a\u00020\u0002\u0012\u0006\u0010\u001c\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u0002\u0012\u0006\u0010\u001e\u001a\u00020\u0002\u0012\u0006\u0010\u001f\u001a\u00020\u0002\u0012\u0006\u0010 \u001a\u00020\u0002\u0012\u0006\u0010!\u001a\u00020\u0002\u0012\u0006\u0010\"\u001a\u00020\u0002\u0012\u0006\u0010#\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0002\u0012\u0006\u0010)\u001a\u00020\u0002\u0012\u0006\u0010*\u001a\u00020\u0002\u0012\u0006\u0010+\u001a\u00020\u0002\u0012\u0006\u0010,\u001a\u00020\u0002\u0012\u0006\u0010-\u001a\u00020\u0002\u0012\u0006\u0010.\u001a\u00020\u0002¢\u0006\u0004\b/\u00100J½\u0003\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u00022\b\b\u0002\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00022\b\b\u0002\u0010\u001b\u001a\u00020\u00022\b\b\u0002\u0010\u001c\u001a\u00020\u00022\b\b\u0002\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010\u001f\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u00022\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010#\u001a\u00020\u00022\b\b\u0002\u0010$\u001a\u00020\u00022\b\b\u0002\u0010%\u001a\u00020\u00022\b\b\u0002\u0010&\u001a\u00020\u00022\b\b\u0002\u0010'\u001a\u00020\u00022\b\b\u0002\u0010(\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020\u00022\b\b\u0002\u0010*\u001a\u00020\u00022\b\b\u0002\u0010+\u001a\u00020\u00022\b\b\u0002\u0010,\u001a\u00020\u00022\b\b\u0002\u0010-\u001a\u00020\u00022\b\b\u0002\u0010.\u001a\u00020\u0002¢\u0006\u0004\b1\u00102J#\u00105\u001a\u00020\r*\u0004\u0018\u00010\r2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\r03H\u0000¢\u0006\u0004\b5\u00106J'\u0010;\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b;\u0010<J'\u0010=\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b=\u0010<J'\u0010>\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b>\u0010<J'\u0010?\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b?\u0010<J'\u0010@\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\b@\u0010<J'\u0010A\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bA\u0010<J'\u0010B\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bB\u0010<J'\u0010C\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bC\u0010<J'\u0010D\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bD\u0010<J'\u0010E\u001a\u00020\u00022\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u0002072\u0006\u0010:\u001a\u000207H\u0001¢\u0006\u0004\bE\u0010<J\u0017\u0010F\u001a\u00020\u00022\u0006\u00109\u001a\u000207H\u0001¢\u0006\u0004\bF\u0010GJ\u001a\u0010I\u001a\u0002072\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bL\u0010MR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010QR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b?\u0010O\u001a\u0004\bR\u0010QR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010O\u001a\u0004\bS\u0010QR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bT\u0010O\u001a\u0004\bU\u0010QR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bV\u0010O\u001a\u0004\bW\u0010QR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bF\u0010O\u001a\u0004\bX\u0010QR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bY\u0010O\u001a\u0004\bZ\u0010QR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010O\u001a\u0004\b[\u0010QR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bA\u0010O\u001a\u0004\b\\\u0010QR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b;\u0010O\u001a\u0004\b]\u0010QR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b@\u0010^\u001a\u0004\bY\u0010_R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bD\u0010O\u001a\u0004\b`\u0010QR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bE\u0010O\u001a\u0004\ba\u0010QR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010O\u001a\u0004\bb\u0010QR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u0010O\u001a\u0004\bc\u0010QR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bB\u0010O\u001a\u0004\bd\u0010QR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b=\u0010O\u001a\u0004\be\u0010QR\u0017\u0010\u0015\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bf\u0010O\u001a\u0004\bg\u0010QR\u0017\u0010\u0016\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bh\u0010O\u001a\u0004\bi\u0010QR\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bj\u0010O\u001a\u0004\bk\u0010QR\u0017\u0010\u0018\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bl\u0010O\u001a\u0004\bm\u0010QR\u0017\u0010\u0019\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bn\u0010O\u001a\u0004\bo\u0010QR\u0017\u0010\u001a\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bp\u0010O\u001a\u0004\bq\u0010QR\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\br\u0010O\u001a\u0004\bs\u0010QR\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bt\u0010O\u001a\u0004\bu\u0010QR\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bv\u0010O\u001a\u0004\bw\u0010QR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bx\u0010O\u001a\u0004\by\u0010QR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bz\u0010O\u001a\u0004\b{\u0010QR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b|\u0010O\u001a\u0004\b}\u0010QR\u0017\u0010!\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b~\u0010O\u001a\u0004\b\u007f\u0010QR\u0019\u0010\"\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0080\u0001\u0010O\u001a\u0005\b\u0081\u0001\u0010QR\u0019\u0010#\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010O\u001a\u0005\b\u0083\u0001\u0010QR\u0019\u0010$\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010O\u001a\u0005\b\u0085\u0001\u0010QR\u0019\u0010%\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010O\u001a\u0005\b\u0087\u0001\u0010QR\u0019\u0010&\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0088\u0001\u0010O\u001a\u0005\b\u0089\u0001\u0010QR\u0018\u0010'\u001a\u00020\u00028\u0006¢\u0006\r\n\u0004\bO\u0010O\u001a\u0005\b\u008a\u0001\u0010QR\u0019\u0010(\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010O\u001a\u0005\b\u008c\u0001\u0010QR\u0019\u0010)\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010O\u001a\u0005\b\u008e\u0001\u0010QR\u0019\u0010*\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010O\u001a\u0005\b\u0090\u0001\u0010QR\u0019\u0010+\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010O\u001a\u0005\b\u0092\u0001\u0010QR\u0019\u0010,\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010O\u001a\u0005\b\u0094\u0001\u0010QR\u0019\u0010-\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0095\u0001\u0010O\u001a\u0005\b\u0096\u0001\u0010QR\u0019\u0010.\u001a\u00020\u00028\u0006¢\u0006\u000e\n\u0005\b\u0097\u0001\u0010O\u001a\u0005\b\u0098\u0001\u0010Q¨\u0006\u0099\u0001"}, d2 = {"Lv3/ob;", "", "Lv4/r1;", "focusedTextColor", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "Lo3/i3;", "textSelectionColors", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "<init>", "(JJJJJJJJJJLo3/i3;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "c", "(JJJJJJJJJJLo3/i3;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJ)Lv3/ob;", "Lkotlin/Function0;", "block", "o", "(Lo3/i3;Lz30/a;)Lo3/i3;", "", "enabled", "isError", "focused", "j", "(ZZZ)J", "q", "h", "b", "k", "i", "p", "n", "l", "m", "f", "(Z)J", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "getFocusedTextColor-0d7_KjU", "()J", "getUnfocusedTextColor-0d7_KjU", "getDisabledTextColor-0d7_KjU", "d", "getErrorTextColor-0d7_KjU", "e", "getFocusedContainerColor-0d7_KjU", "getUnfocusedContainerColor-0d7_KjU", "g", "getDisabledContainerColor-0d7_KjU", "getErrorContainerColor-0d7_KjU", "getCursorColor-0d7_KjU", "getErrorCursorColor-0d7_KjU", "Lo3/i3;", "()Lo3/i3;", "getFocusedIndicatorColor-0d7_KjU", "getUnfocusedIndicatorColor-0d7_KjU", "getDisabledIndicatorColor-0d7_KjU", "getErrorIndicatorColor-0d7_KjU", "getFocusedLeadingIconColor-0d7_KjU", "getUnfocusedLeadingIconColor-0d7_KjU", "r", "getDisabledLeadingIconColor-0d7_KjU", "s", "getErrorLeadingIconColor-0d7_KjU", "t", "getFocusedTrailingIconColor-0d7_KjU", "u", "getUnfocusedTrailingIconColor-0d7_KjU", "v", "getDisabledTrailingIconColor-0d7_KjU", "w", "getErrorTrailingIconColor-0d7_KjU", "x", "getFocusedLabelColor-0d7_KjU", "y", "getUnfocusedLabelColor-0d7_KjU", "z", "getDisabledLabelColor-0d7_KjU", "A", "getErrorLabelColor-0d7_KjU", "B", "getFocusedPlaceholderColor-0d7_KjU", "C", "getUnfocusedPlaceholderColor-0d7_KjU", a.f49006c, "getDisabledPlaceholderColor-0d7_KjU", "E", "getErrorPlaceholderColor-0d7_KjU", "F", "getFocusedSupportingTextColor-0d7_KjU", "G", "getUnfocusedSupportingTextColor-0d7_KjU", i.f21753n, "getDisabledSupportingTextColor-0d7_KjU", "I", "getErrorSupportingTextColor-0d7_KjU", "getFocusedPrefixColor-0d7_KjU", "K", "getUnfocusedPrefixColor-0d7_KjU", i.f21760u, "getDisabledPrefixColor-0d7_KjU", "M", "getErrorPrefixColor-0d7_KjU", "N", "getFocusedSuffixColor-0d7_KjU", "O", "getUnfocusedSuffixColor-0d7_KjU", i.f21752m, "getDisabledSuffixColor-0d7_KjU", "Q", "getErrorSuffixColor-0d7_KjU", "material3"}, k = 1, mv = {2, 0, 0}, xi = R.styleable.AppCompatTheme_checkboxStyle)
public final class C3437ob {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final long errorLabelColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final long focusedPlaceholderColor;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final long unfocusedPlaceholderColor;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final long disabledPlaceholderColor;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final long errorPlaceholderColor;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final long focusedSupportingTextColor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final long unfocusedSupportingTextColor;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final long disabledSupportingTextColor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final long errorSupportingTextColor;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final long focusedPrefixColor;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final long unfocusedPrefixColor;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final long disabledPrefixColor;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final long errorPrefixColor;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final long focusedSuffixColor;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final long unfocusedSuffixColor;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final long disabledSuffixColor;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final long errorSuffixColor;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long focusedTextColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedTextColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long disabledTextColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long errorTextColor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long focusedContainerColor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedContainerColor;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final long disabledContainerColor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final long errorContainerColor;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final long cursorColor;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long errorCursorColor;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private final SelectionColors textSelectionColors;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final long focusedIndicatorColor;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedIndicatorColor;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private final long disabledIndicatorColor;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private final long errorIndicatorColor;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private final long focusedLeadingIconColor;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedLeadingIconColor;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private final long disabledLeadingIconColor;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private final long errorLeadingIconColor;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private final long focusedTrailingIconColor;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedTrailingIconColor;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final long disabledTrailingIconColor;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final long errorTrailingIconColor;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private final long focusedLabelColor;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private final long unfocusedLabelColor;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private final long disabledLabelColor;

    public /* synthetic */ C3437ob(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, SelectionColors selectionColors, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j51, long j52, long j53, long j54, long j55, long j56, DefaultConstructorMarker defaultConstructorMarker) {
        this(j11, j12, j13, j14, j15, j16, j17, j18, j19, j21, selectionColors, j22, j23, j24, j25, j26, j27, j28, j29, j31, j32, j33, j34, j35, j36, j37, j38, j39, j41, j42, j43, j44, j45, j46, j47, j48, j49, j51, j52, j53, j54, j55, j56);
    }

    public static /* synthetic */ C3437ob d(C3437ob c3437ob, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, SelectionColors selectionColors, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j51, long j52, long j53, long j54, long j55, long j56, int i11, int i12, Object obj) {
        long j57;
        long j58;
        long j59 = (i11 & 1) != 0 ? c3437ob.focusedTextColor : j11;
        long j61 = (i11 & 2) != 0 ? c3437ob.unfocusedTextColor : j12;
        long j62 = (i11 & 4) != 0 ? c3437ob.disabledTextColor : j13;
        long j63 = (i11 & 8) != 0 ? c3437ob.errorTextColor : j14;
        long j64 = (i11 & 16) != 0 ? c3437ob.focusedContainerColor : j15;
        long j65 = (i11 & 32) != 0 ? c3437ob.unfocusedContainerColor : j16;
        if ((i11 & 64) != 0) {
            j57 = j59;
            j58 = c3437ob.disabledContainerColor;
        } else {
            j57 = j59;
            j58 = j17;
        }
        return c3437ob.c(j57, j61, j62, j63, j64, j65, j58, (i11 & 128) != 0 ? c3437ob.errorContainerColor : j18, (i11 & 256) != 0 ? c3437ob.cursorColor : j19, (i11 & 512) != 0 ? c3437ob.errorCursorColor : j21, (i11 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? c3437ob.textSelectionColors : selectionColors, (i11 & 2048) != 0 ? c3437ob.focusedIndicatorColor : j22, (i11 & 4096) != 0 ? c3437ob.unfocusedIndicatorColor : j23, (i11 & 8192) != 0 ? c3437ob.disabledIndicatorColor : j24, (i11 & 16384) != 0 ? c3437ob.errorIndicatorColor : j25, (i11 & 32768) != 0 ? c3437ob.focusedLeadingIconColor : j26, (i11 & WXMediaMessage.THUMB_LENGTH_LIMIT) != 0 ? c3437ob.unfocusedLeadingIconColor : j27, (i11 & WXMediaMessage.MINI_PROGRAM__THUMB_LENGHT) != 0 ? c3437ob.disabledLeadingIconColor : j28, (i11 & 262144) != 0 ? c3437ob.errorLeadingIconColor : j29, (i11 & 524288) != 0 ? c3437ob.focusedTrailingIconColor : j31, (i11 & 1048576) != 0 ? c3437ob.unfocusedTrailingIconColor : j32, (i11 & 2097152) != 0 ? c3437ob.disabledTrailingIconColor : j33, (i11 & 4194304) != 0 ? c3437ob.errorTrailingIconColor : j34, (i11 & 8388608) != 0 ? c3437ob.focusedLabelColor : j35, (i11 & 16777216) != 0 ? c3437ob.unfocusedLabelColor : j36, (i11 & 33554432) != 0 ? c3437ob.disabledLabelColor : j37, (i11 & 67108864) != 0 ? c3437ob.errorLabelColor : j38, (i11 & 134217728) != 0 ? c3437ob.focusedPlaceholderColor : j39, (i11 & 268435456) != 0 ? c3437ob.unfocusedPlaceholderColor : j41, (i11 & 536870912) != 0 ? c3437ob.disabledPlaceholderColor : j42, (i11 & WXVideoFileObject.FILE_SIZE_LIMIT) != 0 ? c3437ob.errorPlaceholderColor : j43, (i11 & Integer.MIN_VALUE) != 0 ? c3437ob.focusedSupportingTextColor : j44, (i12 & 1) != 0 ? c3437ob.unfocusedSupportingTextColor : j45, (i12 & 2) != 0 ? c3437ob.disabledSupportingTextColor : j46, (i12 & 4) != 0 ? c3437ob.errorSupportingTextColor : j47, (i12 & 8) != 0 ? c3437ob.focusedPrefixColor : j48, (i12 & 16) != 0 ? c3437ob.unfocusedPrefixColor : j49, (i12 & 32) != 0 ? c3437ob.disabledPrefixColor : j51, (i12 & 64) != 0 ? c3437ob.errorPrefixColor : j52, (i12 & 128) != 0 ? c3437ob.focusedSuffixColor : j53, (i12 & 256) != 0 ? c3437ob.unfocusedSuffixColor : j54, (i12 & 512) != 0 ? c3437ob.disabledSuffixColor : j55, (i12 & WXMediaMessage.DESCRIPTION_LENGTH_LIMIT) != 0 ? c3437ob.errorSuffixColor : j56);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectionColors e(C3437ob c3437ob) {
        return c3437ob.textSelectionColors;
    }

    public final long b(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledContainerColor : isError ? this.errorContainerColor : focused ? this.focusedContainerColor : this.unfocusedContainerColor;
    }

    public final C3437ob c(long focusedTextColor, long unfocusedTextColor, long disabledTextColor, long errorTextColor, long focusedContainerColor, long unfocusedContainerColor, long disabledContainerColor, long errorContainerColor, long cursorColor, long errorCursorColor, SelectionColors textSelectionColors, long focusedIndicatorColor, long unfocusedIndicatorColor, long disabledIndicatorColor, long errorIndicatorColor, long focusedLeadingIconColor, long unfocusedLeadingIconColor, long disabledLeadingIconColor, long errorLeadingIconColor, long focusedTrailingIconColor, long unfocusedTrailingIconColor, long disabledTrailingIconColor, long errorTrailingIconColor, long focusedLabelColor, long unfocusedLabelColor, long disabledLabelColor, long errorLabelColor, long focusedPlaceholderColor, long unfocusedPlaceholderColor, long disabledPlaceholderColor, long errorPlaceholderColor, long focusedSupportingTextColor, long unfocusedSupportingTextColor, long disabledSupportingTextColor, long errorSupportingTextColor, long focusedPrefixColor, long unfocusedPrefixColor, long disabledPrefixColor, long errorPrefixColor, long focusedSuffixColor, long unfocusedSuffixColor, long disabledSuffixColor, long errorSuffixColor) {
        return new C3437ob(focusedTextColor != 16 ? focusedTextColor : this.focusedTextColor, unfocusedTextColor != 16 ? unfocusedTextColor : this.unfocusedTextColor, disabledTextColor != 16 ? disabledTextColor : this.disabledTextColor, errorTextColor != 16 ? errorTextColor : this.errorTextColor, focusedContainerColor != 16 ? focusedContainerColor : this.focusedContainerColor, unfocusedContainerColor != 16 ? unfocusedContainerColor : this.unfocusedContainerColor, disabledContainerColor != 16 ? disabledContainerColor : this.disabledContainerColor, errorContainerColor != 16 ? errorContainerColor : this.errorContainerColor, cursorColor != 16 ? cursorColor : this.cursorColor, errorCursorColor != 16 ? errorCursorColor : this.errorCursorColor, o(textSelectionColors, new z30.a() { // from class: v3.nb
            @Override // z30.a
            public final Object invoke() {
                return C3437ob.e(this.f78766a);
            }
        }), focusedIndicatorColor != 16 ? focusedIndicatorColor : this.focusedIndicatorColor, unfocusedIndicatorColor != 16 ? unfocusedIndicatorColor : this.unfocusedIndicatorColor, disabledIndicatorColor != 16 ? disabledIndicatorColor : this.disabledIndicatorColor, errorIndicatorColor != 16 ? errorIndicatorColor : this.errorIndicatorColor, focusedLeadingIconColor != 16 ? focusedLeadingIconColor : this.focusedLeadingIconColor, unfocusedLeadingIconColor != 16 ? unfocusedLeadingIconColor : this.unfocusedLeadingIconColor, disabledLeadingIconColor != 16 ? disabledLeadingIconColor : this.disabledLeadingIconColor, errorLeadingIconColor != 16 ? errorLeadingIconColor : this.errorLeadingIconColor, focusedTrailingIconColor != 16 ? focusedTrailingIconColor : this.focusedTrailingIconColor, unfocusedTrailingIconColor != 16 ? unfocusedTrailingIconColor : this.unfocusedTrailingIconColor, disabledTrailingIconColor != 16 ? disabledTrailingIconColor : this.disabledTrailingIconColor, errorTrailingIconColor != 16 ? errorTrailingIconColor : this.errorTrailingIconColor, focusedLabelColor != 16 ? focusedLabelColor : this.focusedLabelColor, unfocusedLabelColor != 16 ? unfocusedLabelColor : this.unfocusedLabelColor, disabledLabelColor != 16 ? disabledLabelColor : this.disabledLabelColor, errorLabelColor != 16 ? errorLabelColor : this.errorLabelColor, focusedPlaceholderColor != 16 ? focusedPlaceholderColor : this.focusedPlaceholderColor, unfocusedPlaceholderColor != 16 ? unfocusedPlaceholderColor : this.unfocusedPlaceholderColor, disabledPlaceholderColor != 16 ? disabledPlaceholderColor : this.disabledPlaceholderColor, errorPlaceholderColor != 16 ? errorPlaceholderColor : this.errorPlaceholderColor, focusedSupportingTextColor != 16 ? focusedSupportingTextColor : this.focusedSupportingTextColor, unfocusedSupportingTextColor != 16 ? unfocusedSupportingTextColor : this.unfocusedSupportingTextColor, disabledSupportingTextColor != 16 ? disabledSupportingTextColor : this.disabledSupportingTextColor, errorSupportingTextColor != 16 ? errorSupportingTextColor : this.errorSupportingTextColor, focusedPrefixColor != 16 ? focusedPrefixColor : this.focusedPrefixColor, unfocusedPrefixColor != 16 ? unfocusedPrefixColor : this.unfocusedPrefixColor, disabledPrefixColor != 16 ? disabledPrefixColor : this.disabledPrefixColor, errorPrefixColor != 16 ? errorPrefixColor : this.errorPrefixColor, focusedSuffixColor != 16 ? focusedSuffixColor : this.focusedSuffixColor, unfocusedSuffixColor != 16 ? unfocusedSuffixColor : this.unfocusedSuffixColor, disabledSuffixColor != 16 ? disabledSuffixColor : this.disabledSuffixColor, errorSuffixColor != 16 ? errorSuffixColor : this.errorSuffixColor, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof C3437ob)) {
            return false;
        }
        C3437ob c3437ob = (C3437ob) other;
        return r1.p(this.focusedTextColor, c3437ob.focusedTextColor) && r1.p(this.unfocusedTextColor, c3437ob.unfocusedTextColor) && r1.p(this.disabledTextColor, c3437ob.disabledTextColor) && r1.p(this.errorTextColor, c3437ob.errorTextColor) && r1.p(this.focusedContainerColor, c3437ob.focusedContainerColor) && r1.p(this.unfocusedContainerColor, c3437ob.unfocusedContainerColor) && r1.p(this.disabledContainerColor, c3437ob.disabledContainerColor) && r1.p(this.errorContainerColor, c3437ob.errorContainerColor) && r1.p(this.cursorColor, c3437ob.cursorColor) && r1.p(this.errorCursorColor, c3437ob.errorCursorColor) && s.e(this.textSelectionColors, c3437ob.textSelectionColors) && r1.p(this.focusedIndicatorColor, c3437ob.focusedIndicatorColor) && r1.p(this.unfocusedIndicatorColor, c3437ob.unfocusedIndicatorColor) && r1.p(this.disabledIndicatorColor, c3437ob.disabledIndicatorColor) && r1.p(this.errorIndicatorColor, c3437ob.errorIndicatorColor) && r1.p(this.focusedLeadingIconColor, c3437ob.focusedLeadingIconColor) && r1.p(this.unfocusedLeadingIconColor, c3437ob.unfocusedLeadingIconColor) && r1.p(this.disabledLeadingIconColor, c3437ob.disabledLeadingIconColor) && r1.p(this.errorLeadingIconColor, c3437ob.errorLeadingIconColor) && r1.p(this.focusedTrailingIconColor, c3437ob.focusedTrailingIconColor) && r1.p(this.unfocusedTrailingIconColor, c3437ob.unfocusedTrailingIconColor) && r1.p(this.disabledTrailingIconColor, c3437ob.disabledTrailingIconColor) && r1.p(this.errorTrailingIconColor, c3437ob.errorTrailingIconColor) && r1.p(this.focusedLabelColor, c3437ob.focusedLabelColor) && r1.p(this.unfocusedLabelColor, c3437ob.unfocusedLabelColor) && r1.p(this.disabledLabelColor, c3437ob.disabledLabelColor) && r1.p(this.errorLabelColor, c3437ob.errorLabelColor) && r1.p(this.focusedPlaceholderColor, c3437ob.focusedPlaceholderColor) && r1.p(this.unfocusedPlaceholderColor, c3437ob.unfocusedPlaceholderColor) && r1.p(this.disabledPlaceholderColor, c3437ob.disabledPlaceholderColor) && r1.p(this.errorPlaceholderColor, c3437ob.errorPlaceholderColor) && r1.p(this.focusedSupportingTextColor, c3437ob.focusedSupportingTextColor) && r1.p(this.unfocusedSupportingTextColor, c3437ob.unfocusedSupportingTextColor) && r1.p(this.disabledSupportingTextColor, c3437ob.disabledSupportingTextColor) && r1.p(this.errorSupportingTextColor, c3437ob.errorSupportingTextColor) && r1.p(this.focusedPrefixColor, c3437ob.focusedPrefixColor) && r1.p(this.unfocusedPrefixColor, c3437ob.unfocusedPrefixColor) && r1.p(this.disabledPrefixColor, c3437ob.disabledPrefixColor) && r1.p(this.errorPrefixColor, c3437ob.errorPrefixColor) && r1.p(this.focusedSuffixColor, c3437ob.focusedSuffixColor) && r1.p(this.unfocusedSuffixColor, c3437ob.unfocusedSuffixColor) && r1.p(this.disabledSuffixColor, c3437ob.disabledSuffixColor) && r1.p(this.errorSuffixColor, c3437ob.errorSuffixColor);
    }

    public final long f(boolean isError) {
        return isError ? this.errorCursorColor : this.cursorColor;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final SelectionColors getTextSelectionColors() {
        return this.textSelectionColors;
    }

    public final long h(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledIndicatorColor : isError ? this.errorIndicatorColor : focused ? this.focusedIndicatorColor : this.unfocusedIndicatorColor;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((((r1.v(this.focusedTextColor) * 31) + r1.v(this.unfocusedTextColor)) * 31) + r1.v(this.disabledTextColor)) * 31) + r1.v(this.errorTextColor)) * 31) + r1.v(this.focusedContainerColor)) * 31) + r1.v(this.unfocusedContainerColor)) * 31) + r1.v(this.disabledContainerColor)) * 31) + r1.v(this.errorContainerColor)) * 31) + r1.v(this.cursorColor)) * 31) + r1.v(this.errorCursorColor)) * 31) + this.textSelectionColors.hashCode()) * 31) + r1.v(this.focusedIndicatorColor)) * 31) + r1.v(this.unfocusedIndicatorColor)) * 31) + r1.v(this.disabledIndicatorColor)) * 31) + r1.v(this.errorIndicatorColor)) * 31) + r1.v(this.focusedLeadingIconColor)) * 31) + r1.v(this.unfocusedLeadingIconColor)) * 31) + r1.v(this.disabledLeadingIconColor)) * 31) + r1.v(this.errorLeadingIconColor)) * 31) + r1.v(this.focusedTrailingIconColor)) * 31) + r1.v(this.unfocusedTrailingIconColor)) * 31) + r1.v(this.disabledTrailingIconColor)) * 31) + r1.v(this.errorTrailingIconColor)) * 31) + r1.v(this.focusedLabelColor)) * 31) + r1.v(this.unfocusedLabelColor)) * 31) + r1.v(this.disabledLabelColor)) * 31) + r1.v(this.errorLabelColor)) * 31) + r1.v(this.focusedPlaceholderColor)) * 31) + r1.v(this.unfocusedPlaceholderColor)) * 31) + r1.v(this.disabledPlaceholderColor)) * 31) + r1.v(this.errorPlaceholderColor)) * 31) + r1.v(this.focusedSupportingTextColor)) * 31) + r1.v(this.unfocusedSupportingTextColor)) * 31) + r1.v(this.disabledSupportingTextColor)) * 31) + r1.v(this.errorSupportingTextColor)) * 31) + r1.v(this.focusedPrefixColor)) * 31) + r1.v(this.unfocusedPrefixColor)) * 31) + r1.v(this.disabledPrefixColor)) * 31) + r1.v(this.errorPrefixColor)) * 31) + r1.v(this.focusedSuffixColor)) * 31) + r1.v(this.unfocusedSuffixColor)) * 31) + r1.v(this.disabledSuffixColor)) * 31) + r1.v(this.errorSuffixColor);
    }

    public final long i(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledLabelColor : isError ? this.errorLabelColor : focused ? this.focusedLabelColor : this.unfocusedLabelColor;
    }

    public final long j(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledLeadingIconColor : isError ? this.errorLeadingIconColor : focused ? this.focusedLeadingIconColor : this.unfocusedLeadingIconColor;
    }

    public final long k(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledPlaceholderColor : isError ? this.errorPlaceholderColor : focused ? this.focusedPlaceholderColor : this.unfocusedPlaceholderColor;
    }

    public final long l(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledPrefixColor : isError ? this.errorPrefixColor : focused ? this.focusedPrefixColor : this.unfocusedPrefixColor;
    }

    public final long m(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledSuffixColor : isError ? this.errorSuffixColor : focused ? this.focusedSuffixColor : this.unfocusedSuffixColor;
    }

    public final long n(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledSupportingTextColor : isError ? this.errorSupportingTextColor : focused ? this.focusedSupportingTextColor : this.unfocusedSupportingTextColor;
    }

    public final SelectionColors o(SelectionColors selectionColors, z30.a<SelectionColors> aVar) {
        return selectionColors == null ? aVar.invoke() : selectionColors;
    }

    public final long p(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledTextColor : isError ? this.errorTextColor : focused ? this.focusedTextColor : this.unfocusedTextColor;
    }

    public final long q(boolean enabled, boolean isError, boolean focused) {
        return !enabled ? this.disabledTrailingIconColor : isError ? this.errorTrailingIconColor : focused ? this.focusedTrailingIconColor : this.unfocusedTrailingIconColor;
    }

    private C3437ob(long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j21, SelectionColors selectionColors, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j41, long j42, long j43, long j44, long j45, long j46, long j47, long j48, long j49, long j51, long j52, long j53, long j54, long j55, long j56) {
        this.focusedTextColor = j11;
        this.unfocusedTextColor = j12;
        this.disabledTextColor = j13;
        this.errorTextColor = j14;
        this.focusedContainerColor = j15;
        this.unfocusedContainerColor = j16;
        this.disabledContainerColor = j17;
        this.errorContainerColor = j18;
        this.cursorColor = j19;
        this.errorCursorColor = j21;
        this.textSelectionColors = selectionColors;
        this.focusedIndicatorColor = j22;
        this.unfocusedIndicatorColor = j23;
        this.disabledIndicatorColor = j24;
        this.errorIndicatorColor = j25;
        this.focusedLeadingIconColor = j26;
        this.unfocusedLeadingIconColor = j27;
        this.disabledLeadingIconColor = j28;
        this.errorLeadingIconColor = j29;
        this.focusedTrailingIconColor = j31;
        this.unfocusedTrailingIconColor = j32;
        this.disabledTrailingIconColor = j33;
        this.errorTrailingIconColor = j34;
        this.focusedLabelColor = j35;
        this.unfocusedLabelColor = j36;
        this.disabledLabelColor = j37;
        this.errorLabelColor = j38;
        this.focusedPlaceholderColor = j39;
        this.unfocusedPlaceholderColor = j41;
        this.disabledPlaceholderColor = j42;
        this.errorPlaceholderColor = j43;
        this.focusedSupportingTextColor = j44;
        this.unfocusedSupportingTextColor = j45;
        this.disabledSupportingTextColor = j46;
        this.errorSupportingTextColor = j47;
        this.focusedPrefixColor = j48;
        this.unfocusedPrefixColor = j49;
        this.disabledPrefixColor = j51;
        this.errorPrefixColor = j52;
        this.focusedSuffixColor = j53;
        this.unfocusedSuffixColor = j54;
        this.disabledSuffixColor = j55;
        this.errorSuffixColor = j56;
    }
}
